# فهرس: نظام الألوان ومعايير التصميم (المرجع الوحيد)

Source of truth for every screen. Appearance only: nothing here moves a control, changes a label or reorders content. Tokens live in `w76/05-tokens.js` as CSS variables.

## 1. Rules
1. No component references a raw hex. Only tokens: `var(--teal-7)`, `var(--white)`.
2. Each hue has 9 steps, 1 lightest to 9 darkest. Steps are generated from one fixed lightness curve (L 96, 90, 81, 70, 58, 46, 35, 25, 15) so step N means the same lightness in every hue.
3. Separation rule: an element on a coloured surface must sit at least 2 steps away on the ramp from that surface (blue on blue is a defect). Where two ramps meet, the contrast ratio is recorded too.
4. Text on a surface: at least 4.5:1 (WCAG AA). Large text (18px+, or 14px+ bold), icons and control edges: at least 3:1. Recorded below, measured, not asserted.
5. One accent: gold. Allowed only for the «مجاني مدى الحياة» badge (gold-4) and the write-bar ring (gold-5). Never on card borders, chip borders, icons, links or text.
6. Red only for overdue and errors. Green only for ok state. Never decoration.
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
Header: teal-7, shifting to teal-6 only in the bottom band below all text. Write-bar frame navy-9, bar white with gold-5 ring. Stat cards: total navy-9, loaned white, overdue red-1 with red-7 text. Chips: white with navy-8 text. Badge: gold-4 with navy-9 text. Version chip: navy-9 with teal-1 text. Search button teal-7, barcode navy-7, mic teal-8. Secondary labels gray-7.

## 4. Measured contrast (text and controls)
| Pair | Foreground | Background | Ratio | Needs | Result |
|---|---|---|---|---|---|
| اسم المدرسة/فهرس على الترويسة | white | teal-7 | 5.34 | 4.5 | PASS |
| الوصف تحت فهرس | teal-1 | teal-7 | 4.91 | 4.5 | PASS |
| نص الترويسة عند أسفلها | white | teal-6 | 3.34 | 3.0 | PASS |
| الشارات البيضاء (نص navy-8) | navy-8 | white | 11.31 | 4.5 | PASS |
| شارة مجاني مدى الحياة | navy-9 | gold-4 | 9.24 | 4.5 | PASS |
| شارة الإصدار | teal-1 | navy-9 | 14.40 | 4.5 | PASS |
| شريط الكتابة (نص) | navy-8 | white | 11.31 | 4.5 | PASS |
| بطاقة الإجمالي: رقم | white | navy-9 | 15.68 | 4.5 | PASS |
| بطاقة الإجمالي: عنوان | navy-2 | navy-9 | 12.22 | 4.5 | PASS |
| بطاقة المعارة: رقم | navy-8 | white | 11.31 | 4.5 | PASS |
| بطاقة المعارة: عنوان | gray-7 | white | 7.23 | 4.5 | PASS |
| بطاقة المتأخرة: نص | red-7 | red-1 | 7.37 | 4.5 | PASS |
| زر البحث (أيقونة) | white | teal-7 | 5.34 | 3.0 | PASS |
| زر الباركود (نص) | white | navy-7 | 7.79 | 4.5 | PASS |
| زر الميكروفون | white | teal-8 | 8.60 | 3.0 | PASS |
| سطر الذكاء الاصطناعي في الإعدادات | gray-7 | white | 7.23 | 4.5 | PASS |

Known fails to avoid: white on gold-4 or gold-5 (below 3), teal-1 on teal-6 or lighter.

## 5. Surface separation (home)
| Element | Surface | Steps apart | Contrast |
|---|---|---|---|
| write-bar frame navy-9 | header top teal-7 | 2 | 2.93 |
| total card navy-9 | header bottom teal-6 | 3 | 4.69 |
| version chip navy-9 | header teal-7 | 2 | 2.93 |
| gold badge gold-4 | header teal-7 | 3 | 3.15 |
| white chips | header teal-7 | white | 5.34 |

## 6. Shape, shadow, space, type, icons
- Radius 12 / 16 / 24 only (tokens --r1..--r3). Pills for chips.
- Shadows: --sh1 (cards) and --sh2 (raised), each a contact layer plus a soft layer from one light above, tinted from navy-9. No borders on cards.
- Spacing 8pt: 8, 16, 24, 32 (4 inside chips). Card gap 16. [applied on home: card gap only; other screens TARGET]
- Type (Cairo): brand 30/900, title 20/800, section 17/700, body 15/500, label 13/600, caption 12/500. Letter-spacing always 0. Line-height at least 1.6, 1.7 in cards. [type scale is a proposed standard, not measured from every screen]
- Icons: line, stroke 1.8, round caps, 20 and 24. No emoji.

## 7. Per-screen check
Tokens only; 2-step separation; every pair measured and listed; light and dark screenshots at 320 and 360 with and without a school name; nothing moved or relabeled.
