import sqlite3

def get_user_by_name(name: str):
    conn = sqlite3.connect(':memory:')
    cur = conn.cursor()
    cur.execute("SELECT * FROM users WHERE name = :name", {"name": name})
    return []
