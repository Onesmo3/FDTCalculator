#!/usr/bin/env bash
# Bump patch version: 1.0 -> 1.0.1 -> 1.0.2 ...
set -euo pipefail
FILE="$(dirname "$0")/app/build.gradle.kts"
python3 - "$FILE" <<'PY'
import re, sys
p = sys.argv[1]
s = open(p, encoding='utf-8').read()
m = re.search(r'versionName\s*=\s*"(\d+)\.(\d+)\.(\d+)"', s)
if not m:
    raise SystemExit('versionName not found')
major, minor, patch = map(int, m.groups())
patch += 1
name = f"{major}.{minor}.{patch}"
s = re.sub(r'versionCode\s*=\s*\d+', lambda x: x.group(0).replace(x.group(0).split('=')[1].strip(), str(int(re.search(r'\d+', x.group(0)).group())+1)), s, count=1)
s = re.sub(r'versionName\s*=\s*"[^"]+"', f'versionName = "{name}"', s, count=1)
open(p, 'w', encoding='utf-8').write(s)
print(f"version bumped to {name}")
PY
