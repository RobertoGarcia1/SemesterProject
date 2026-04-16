import requests
from bs4 import BeautifulSoup
import re
import json

BASE_URL = "https://www.smogon.com/forums/threads/battle-maison-discussion-records.3492706/page-{}"

headers = {
    "User-Agent": "Mozilla/5.0 (compatible; BattleMaisonScraper/1.0)"
}



def fetch_first_post():
    print("Fetching first post...")
    url = BASE_URL.format(1)
    r = requests.get(url, headers=headers)
    r.raise_for_status()
    soup = BeautifulSoup(r.text, "html.parser")
    post = soup.select_one("article.message .message-body .bbWrapper")
    text = post.get_text("\n", strip=True)
    print("✔ First post fetched. Length:", len(text))
    return text



def build_header_pattern(header: str) -> str:
    words = header.split()
    return r"\s*".join(re.escape(w) for w in words)



def extract_block(text, header):
    print(f"\n=== Extracting block for: {header} ===")
    header_pattern = build_header_pattern(header)

    # Allow either underline separator or end-of-string
    pattern = re.compile(
        header_pattern + r"\s*(.*?)(?:\n_{5,}|$)",
        re.DOTALL | re.IGNORECASE
    )

    m = pattern.search(text)
    if not m:
        print(f"❌ Block NOT found for: {header}")
        return None

    block = m.group(1).strip()
    print(f"✔ Block found for {header}. Length:", len(block))
    return block



record_pattern = re.compile(
    r"""
    (?P<rank>\#\d+\.?)?                     
    \s*
    (?P<user>[A-Za-z0-9_,\-\s]+?)?          
    \s*
    \(\s*(?P<streak>\d+)[^)]*\)             
    [^-\n]*?                                
    -\s*
    (?P<team>[A-Za-z0-9\s\/\.\-\+

\[\]

>]+?)  # team list
    (?:,\s*(?P<notes>.*?))?                 
    (?=(\(\s*\d+[^)]*\)|\#\d+\.|$))         
    """,
    re.VERBOSE | re.IGNORECASE | re.DOTALL
)



def parse_records(block):
    print("\n=== Parsing records ===")
    records = []

    text = " ".join(block.split())
    print("Collapsed block length:", len(text))

    for i, m in enumerate(record_pattern.finditer(text), start=1):
        print(f"\nMatch {i}: {m.group(0)[:80]!r}...")

        team_list = [t.strip() for t in m.group("team").split("/")]

        record = {
            "rank": m.group("rank"),
            "user": m.group("user").strip(" ,") if m.group("user") else None,
            "streak": int(m.group("streak")),
            "team": team_list,
            "notes": m.group("notes")
        }

        print("Parsed record:", record)
        records.append(record)

    print("\n✔ Total parsed records:", len(records))
    return records


# NORMALIZE TO FIREBASE SCHEMA
def normalize_record(r):
    if r["rank"]:
        rank = int(r["rank"].lstrip("#").rstrip("."))
    else:
        rank = None
    teams = [r["team"]]
    return {
        "rank": rank,
        "user": r["user"],
        "streak": r["streak"],
        "teams": teams,
        "notes": r["notes"]
    }

def make_doc_id(r):
    user = r["user"] or "unknown"
    rank = r["rank"] or "nr"
    return f"{rank}_{user}_{r['streak']}".replace(" ", "_").lower()

def convert_to_firebase(parsed):
    firebase_ready = {}

    for category, records in parsed.items():
        firebase_ready[category] = {"records": {}}

        for r in records:
            doc_id = make_doc_id(r)
            firebase_ready[category]["records"][doc_id] = normalize_record(r)

    return firebase_ready



text = fetch_first_post()
categories = {
    "super_singles":
        extract_block(text, "Battle Maison Super Single Records:"),
    "super_doubles":
        extract_block(text, "Battle Maison Super Double Records:"),
    "super_triples":
        extract_block(text, "Battle Maison Super Triple Records:"),
    "super_rotation":
        extract_block(text, "Battle Maison Super Rotation Records:"),
    "xy_super_multi_ai":
        extract_block(text, "XY Battle Maison Super Multi Records with Artificial Intelligence:"),
    "oras_super_multi_ai":
        extract_block(text, "ORAS Battle Maison Super Multi Records with Artificial Intelligence:")
}

parsed = {}
for name, block in categories.items():
    print(f"\n=== Category: {name} ===")
    if block:
        parsed[name] = parse_records(block)
    else:
        print(f"Skipping {name} (not found).")

firebase_json = convert_to_firebase(parsed)

print("\nWriting maison_firebase.json...")
with open("maison_firebase.json", "w", encoding="utf-8") as f:
    json.dump(firebase_json, f, ensure_ascii=False, indent=2)

print("Firebase JSON created.")
