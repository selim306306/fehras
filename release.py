#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
مصدر واحد لرقم الإصدار: يزوّد رقم البرنامج (V39) واسم كاش عامل الخدمة (BUILD)
و version.json من رقم واحد.

    python3 release.py 92            # يعرض اللي هيتغيّر من غير ما يكتب
    python3 release.py 92 --write    # يكتب
    python3 release.py 92 --write --force   # يتجاهل تحذير اختلاف نسخة ملف

القاعدة: كل ملف لازم يكون على نفس رقم version.json قبل التزويد. لو ملف متأخر
السكربت بيقف ويقولك، عشان مايتكتبش رقم جديد على كود قديم.
ملاحظات النسخة (notes) في version.json بتتكتب بإيدك.
"""
import json, re, sys, os

ROOT = os.path.dirname(os.path.abspath(__file__))
HTML = ['3-3-fehras-pc.html']  # 4-fehras-pc2.html بقى ملف تحويل صغير لـ 3-3-fehras-pc.html?lib=2
SW, VJ = '1-fehras-sw.js', 'version.json'
V39 = re.compile(r'code:(\d+),ver:"([\d.]+)"')

def main():
    args = [a for a in sys.argv[1:] if not a.startswith('--')]
    write = '--write' in sys.argv
    force = '--force' in sys.argv
    if len(args) != 1 or not re.fullmatch(r'\d+', args[0]):
        print('usage: python3 release.py <code> [--write] [--force]'); return 2
    new_code = int(args[0])

    vj_path = os.path.join(ROOT, VJ)
    vj = json.load(open(vj_path, encoding='utf-8'))
    old_code, old_ver = int(vj.get('code') or 0), str(vj.get('version') or '')
    if not old_code or not old_ver:
        print('FAIL: version.json مالوش code/version'); return 1
    if new_code <= old_code:
        print('FAIL: الرقم الجديد لازم يكون أكبر من %d' % old_code); return 1
    new_ver = '1.%d' % new_code
    print('من %s (رقم %d) إلى %s (رقم %d)\n' % (old_ver, old_code, new_ver, new_code))

    files, bad = [], []
    for f in HTML:
        p = os.path.join(ROOT, f)
        if not os.path.exists(p):
            print('%-24s مش موجود - تخطي' % f); continue
        s = open(p, encoding='utf-8').read()
        m = V39.findall(s)
        if len(m) != 1:
            bad.append('%s: لقيت %d علامة V39 (لازم واحدة)' % (f, len(m))); continue
        code, ver = int(m[0][0]), m[0][1]
        n_chip = s.count('v33chip">الإصدار ' + ver)
        n_ver = s.count('$("ver").textContent="الإصدار ' + ver)
        n_all = s.count(ver)
        print('%-24s رقم %-3d نسخة %-5s بادج:%d سطر:%d ذكر النسخة كله:%d'
              % (f, code, ver, n_chip, n_ver, n_all))
        if ver != old_ver:
            bad.append('%s على %s و version.json على %s - الملف ده ماوصلوش آخر إصدار' % (f, ver, old_ver))
        if n_chip != 1 or n_ver != 1:
            bad.append('%s: علامات البادج/سطر الإصدار مش مطابقة (بادج %d، سطر %d)' % (f, n_chip, n_ver))
        if n_all != 3:
            print('  تنبيه: رقم النسخة متكرر %d مرة جوه الملف - راجعه' % n_all)
        files.append((p, ver, code))

    swp = os.path.join(ROOT, SW)
    sw = open(swp, encoding='utf-8').read()
    n_build = sw.count("const BUILD='%s';" % old_ver)
    print('%-24s BUILD:%d' % (SW, n_build))
    if n_build != 1:
        bad.append('%s: لازم BUILD مرة واحدة (لقيت %d)' % (SW, n_build))

    if bad:
        print('\nوقفت:')
        for b in bad: print('  -', b)
        if not force:
            print('\n(لو متأكد، زوّد --force)'); return 1
        print('\n(--force: هكمّل على مسؤوليتك)')

    if not write:
        print('\nعرض بس - زوّد --write عشان يتكتب'); return 0

    vj['code'], vj['version'] = new_code, new_ver
    open(vj_path, 'w', encoding='utf-8').write(json.dumps(vj, ensure_ascii=False, indent=1) + '\n')
    for p, ver, code in files:
        s = open(p, encoding='utf-8').read()
        # التلات علامات بس - التعليقات اللي فيها رقم النسخة بتفضل زي ما هي
        s = s.replace('code:%d,ver:"%s"' % (code, ver), 'code:%d,ver:"%s"' % (new_code, new_ver), 1)
        s = s.replace('v33chip">الإصدار ' + ver, 'v33chip">الإصدار ' + new_ver, 1)
        s = s.replace('$("ver").textContent="الإصدار ' + ver, '$("ver").textContent="الإصدار ' + new_ver, 1)
        open(p, 'w', encoding='utf-8').write(s)
        print('اتكتب:', os.path.basename(p))
    open(swp, 'w', encoding='utf-8').write(sw.replace("const BUILD='%s';" % old_ver, "const BUILD='%s';" % new_ver))
    print('اتكتب:', SW)

    # تحقّق: التلات علامات بقت على الرقم الجديد، والتعليقات القديمة ما اتلمستش
    bad2 = []
    for p, ver, code in files:
        s = open(p, encoding='utf-8').read()
        if ('code:%d,ver:"%s"' % (new_code, new_ver)) not in s: bad2.append(p + ': V39 ما اتغيّرش')
        if ('v33chip">الإصدار ' + new_ver) not in s: bad2.append(p + ': البادج ما اتغيّرش')
        if ('$("ver").textContent="الإصدار ' + new_ver) not in s: bad2.append(p + ': سطر الإصدار ما اتغيّرش')
    if bad2:
        print('\nFAIL بعد الكتابة:'); [print('  -', b) for b in bad2]; return 1
    print('\nتمام: التلات علامات في كل ملف بقت على', new_ver)
    return 0

sys.exit(main())
