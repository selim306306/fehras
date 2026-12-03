# فهرس: نظام الألوان ومعايير التصميم (المرجع الوحيد)

Source of truth for every screen (version 1.77). Appearance only: nothing here moves a control, changes a label or reorders content. Tokens live in `w76/05-tokens.js` as CSS variables; the app-wide colour pass lives in `w76/70-quality.js`.

## 1. Rules
1. No component references a raw hex. Only tokens: `var(--teal-7)`, `var(--white)`.
2. Each hue has 9 steps, 1 lightest to 9 darkest. Steps are generated from one fixed lightness curve (L 96, 90, 81, 70, 58, 46, 35, 25, 15) so step N means the same lightness in every hue.
3. Separation rule: an element on a coloured surface must sit at least 2 steps away on the ramp from that surface (blue on blue is a defect). Where two ramps meet, the contrast ratio is recorded too.
4. Text on a surface: at least 4.5:1 (WCAG AA). Large text (18px+, or 14px+ bold), icons and control edges: at least 3:1. Recorded below, measured, not asserted.
5. One palette: teal, neutral gray, and red for genuine alerts only (overdue, missing, delete, warnings). One accent: gold, only on the «مجاني مدى الحياة» badge (gold-4). No blue, purple, orange, green or pink anywhere in the app UI. Printed official documents keep their own colours and are out of scope. The second library (lib2) keeps its own header colour until decided.
6. Section colours do not exist: every section uses the same teal pair. Ink (headings, labels, numbers) is neutral gray-9, secondary text gray-7.
7. Dark mode is an inversion filter on `html.dk`: write pre-inversion tokens; add an `html.dk` override where a rule uses `!important` on a background.

## 2. Ramps
| Hue | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
|---|---|---|---|---|---|---|---|---|---|
| teal (سطح العلامة) | #f1f6f8 | #d9ebf2 | #b1dded | #83c9e2 | #51b3d6 | #2d97be | #227391 | #185267 | #0f313e |
| navy (الحبر والأسطح العميقة) | #f2f4f8 | #dbe4f0 | #b5cbe8 | #8badda | #5c8ccc | #386db2 | #2b5388 | #1f3b61 | #12243a |
| gold (اللمسة الوحيدة) | #f8f6f2 | #f1eada | #ebdab2 | #dfc486 | #d2ad56 | #b99131 | #8d6e25 | #654f1b | #3c2f10 |
| gray (المحايد والأسطح) | #f4f5f6 | #e3e5e8 | #c8ced5 | #a8b1bd | #8592a3 | #657386 | #4d5866 | #373f49 | #21262c |
| red (التأخر فقط) | #f8f2f1 | #f2dbd9 | #edb6b1 | #e28b83 | #d65d51 | #be392d | #912b22 | #671f18 | #3e120f |
| green (الحالة الجيدة فقط) | #f2f7f5 | #ddeee6 | #bae3cf | #92d3b2 | #67c194 | #44a775 | #347f59 | #255b40 | #163626 |

Plus `--white` #ffffff for card and chip surfaces.

## 3. Home screen mapping
Header: flat teal-7 shifting to teal-6 only in the bottom band, no noise or added texture. Brand «فهرس» 17/900 flush right on its own line above the school name, descriptor 12px under it. Stat cards: three white cards, the overdue number red-7, labels gray-7. Chips: white with navy-8 text. Badge: gold-4 with gray-9 text. Version chip: gray-9 with teal-1 text. Search field: white with a 1.5px gray-5 border; search and mic buttons teal-7, barcode teal-1 with a teal-7 border and teal-8 text; all four 40px with radius 12. Side column: AI button teal-8 above the + button. Banner «بياناتك محفوظة»: teal-1 surface, teal-8 text. Bottom nav: 60px, inactive icons and labels gray-6, active teal-7 on teal-1 with a 3px teal-7 top edge. Inputs everywhere: white, 1.5px gray-5 border, teal-7 focus ring.

## 4. Measured contrast (text and controls)
| Pair | Foreground | Background | Ratio | Needs | Result |
|---|---|---|---|---|---|
| اسم المدرسة/فهرس على الترويسة | white | teal-7 | 5.34 | 4.5 | PASS |
| الوصف تحت فهرس | teal-1 | teal-7 | 4.91 | 4.5 | PASS |
| نص الترويسة عند أسفلها | white | teal-6 | 3.34 | 3.0 | PASS |
| الشارات البيضاء (نص navy-8) | navy-8 | white | 11.31 | 4.5 | PASS |
| شارة مجاني مدى الحياة | gray-9 | gold-4 | 8.98 | 4.5 | PASS |
| شارة الإصدار | white | gray-9 | 15.24 | 4.5 | PASS |
| بطاقات الإحصاء: رقم المعارة والإجمالي | gray-9 | white | 15.24 | 4.5 | PASS |
| بطاقة المتأخرة: رقم | red-7 | white | 8.16 | 4.5 | PASS |
| عناوين البطاقات | gray-7 | white | 7.23 | 4.5 | PASS |
| حد حقل الإدخال | gray-5 | white | 3.16 | 3.0 | PASS |
| نص بديل الحقل | gray-6 | white | 4.83 | 4.5 | PASS |
| زر البحث والميكروفون | white | teal-7 | 5.34 | 3.0 | PASS |
| زر الباركود | teal-8 | teal-1 | 7.90 | 4.5 | PASS |
| زر AI | white | teal-8 | 8.60 | 4.5 | PASS |
| شريط بياناتك محفوظة | teal-8 | teal-1 | 7.90 | 4.5 | PASS |
| الشريط السفلي: غير نشط | gray-6 | white | 4.83 | 4.5 | PASS |
| الشريط السفلي: نشط | teal-7 | teal-1 | 4.91 | 4.5 | PASS |

Known fails to avoid: white on gold-4 or gold-5 (below 3), teal-1 on teal-6 or lighter.

## 5. Surface separation (home)
| Element | Surface | Result |
|---|---|---|
| gray-9 version chip | header teal-7 | clear, dark on mid |
| gold badge gold-4 | header teal-7 | 3.15 |
| white chips and cards | header teal-7 | 5.34 |

## 6. Shape, shadow, space, type, icons
- Radius 12 / 16 / 24 only (tokens --r1..--r3). Pills for chips.
- Shadows: --sh1 (cards) and --sh2 (raised), each a contact layer plus a soft layer from one light above, tinted from navy-9. No borders on cards.
- Spacing 8pt: 8, 16, 24, 32 (4 inside chips). Card gap 16. [applied on home: card gap only; other screens TARGET]
- Type (Cairo): brand 17/900 (header only, settled with the owner), 30/900 elsewhere, title 20/800, section 17/700, body 15/500, label 13/600, caption 12/500. Letter-spacing always 0. Line-height at least 1.6, 1.7 in cards. [type scale is a proposed standard, not measured from every screen]
- Icons: line, stroke 1.8, round caps, 20 and 24. No emoji.

## 7. Per-screen check
Tokens only; 2-step separation; every pair measured and listed; light and dark screenshots at 320 and 360 with and without a school name; nothing moved or relabeled.
