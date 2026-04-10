from flask import Flask, request, render_template_string
import os
import subprocess
import requests
import yaml
import sqlite3

app = Flask(__name__)

@app.route('/cmd')
def cmd():
    host = request.args.get('host', '127.0.0.1')
    return subprocess.getoutput(f"ping -c 1 {host}")

@app.route('/fetch')
def fetch():
    url = request.args.get('url', 'http://example.com')
    r = requests.get(url, timeout=3, verify=False)
    return {'status': r.status_code}

@app.route('/search')
def search():
    name = request.args.get('name', '')
    query = f"SELECT * FROM users WHERE name = '{name}'"
    conn = sqlite3.connect(':memory:')
    cur = conn.cursor()
    try:
        cur.execute(query)
    except Exception:
        pass
    return {'query': query}

@app.route('/tpl')
def tpl():
    message = request.args.get('message', 'hello')
    return render_template_string(message)

@app.route('/yaml')
def load_yaml():
    payload = request.args.get('data', 'a: 1')
    return yaml.load(payload, Loader=yaml.Loader)

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)
