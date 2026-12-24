from pathlib import Path
import json, sys
rows=Path('zh.tsv').read_text(encoding='utf8').splitlines()
with open(sys.argv[1],'w',encoding='utf8') as out:
    print('package io.github.bestoko.azaharcn; class Words { static String get(String key) { switch(key) {',file=out)
    seen=set()
    for line in rows:
        key,value=line.split('\t')
        assert key not in seen and value
        seen.add(key)
        print('case '+json.dumps(key)+': return '+json.dumps(value.replace('\\n','\n'),ensure_ascii=False)+';',file=out)
    print('default: return null; } } }',file=out)
print(len(rows))
