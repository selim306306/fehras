# فهرس: معايير التصميم (المرجع الوحيد لكل شاشة)

Design standards for Fehras. Every screen is checked against this file before it ships. Appearance only: these rules never move a control, change a label or reorder content.
Status key: [APPLIED] on the home screen in 1.76. [TARGET] the rule, not yet applied to other screens.

## 1. Palette (one accent)
| Role | Value | Use |
|---|---|---|
| Teal (brand surface) | #13627a to #0f4d68 | header, write bar frame, primary buttons |
| Navy (ink, deep surface) | #173c63 | headings, numbers, dark card |
| Text secondary | #5d6b7e | labels, helper text |
| Surface | #ffffff on app background | cards, chips |
| Accent: gold | #c8a24a | ONLY: the «مجاني مدى الحياة» badge and the thin ring of the write bar |
Rules: gold is never used for card borders, chip borders, icons, links or body text. Status colours (red/green/amber) appear only for state (overdue, available, warning), never decoration. No new hue without a written reason here. Dark mode is an inversion on `html.dk`: write colours pre-inversion and add an `html.dk` override wherever a rule uses `!important` on a background.

## 2. Radius scale
12 (small: buttons, chips, inputs, dark wrapper), 16 (cards), 24 (header bottom corners, sheets). Pill shapes (999) only for chips and badges. No other values.

## 3. Elevation: two shadows, one light from above
- Level 1 (cards): `0 1px 2px rgba(15,40,70,.08), 0 4px 12px rgba(15,40,70,.07)`
- Level 2 (raised: write bar, floating buttons, sheets): `0 1px 3px rgba(15,40,70,.10), 0 10px 24px rgba(15,40,70,.12)`
Each shadow is a tight contact layer plus a soft spread layer. Cards have no border. Never mix a border and a shadow on the same card. Shadows always fall down, never sideways.

## 4. Spacing: 8pt rhythm
Allowed values: 4 (inside a chip only), 8, 16, 24, 32. Gap between stacked cards 16. Card inner padding 16. Screen side margin 16 (10 only for the write bar frame, which is already settled). [APPLIED: card gap 16. TARGET: padding and margins on other screens.]

## 5. Type (Cairo)
| Level | Size / weight | Line-height | Use |
|---|---|---|---|
| Brand | 30 / 900 | 1.3 | «فهرس» in header |
| Title | 20 / 800 | 1.4 | school name, screen titles |
| Section | 17 / 700 | 1.5 | card headings |
| Body | 15 / 500 | 1.7 | paragraphs, list rows |
| Label | 13 / 600 | 1.7 | stat labels, chips, helper text |
| Caption | 12 / 500 | 1.6 | footnotes, version |
Numbers in stat cards: weight 800, line-height 1.3.
Arabic rules: letter-spacing is always 0 (spacing breaks letter joins); line-height at least 1.6, 1.7 inside cards; never bold-italic or faux-italic; no all-caps tricks; no text under 12px; right aligned with `dir=rtl`. Use only the weights above.

## 6. Icons
Line icons, stroke 1.8, round caps and joins, no fill unless the icon is a solid state mark. Sizes 20 (inline) and 24 (buttons). One icon style per screen. No emoji anywhere in UI or print (phones show squares).

## 7. Contrast floor
Measured WCAG ratios, computed from the values above.
- Normal text (under 18px or under 14px bold): at least 4.5:1. Large text: at least 3:1. Icons and control edges: at least 3:1.
- Chips on the teal header: white fill, navy text. Navy #173c63 on white = 11.3. White chip against teal #13627a = 6.9 (edge visibility). Pass.
- Badge: navy text on gold. #173c63 on #c8a24a = 4.7 (pass); prefer #0b2a4a = 6.0. White on gold = 2.4 FAIL, never use. Gold text on teal = 3.8 FAIL for body text, large decorative only.
- White text on teal #0f4d68 = 9.2, on #13627a = 6.9. Pass.
- Secondary text #5d6b7e on white = 5.4. Pass. Anything lighter than #5d6b7e on white fails.
- Check dark mode separately after inversion.

## 8. Per-screen checklist
1. Palette: gold appears only where section 1 permits.
2. Only radii 12/16/24.
3. Cards use the two shadows, no borders.
4. Spacing values from the 8pt list.
5. Type from the scale, letter-spacing 0, card line-height 1.7.
6. Icons stroke 1.8, one style.
7. Every chip, badge and label clears section 7 in light and dark.
8. Screenshot light and dark at 320 and 360, with and without a school name. Nothing moved, nothing relabeled.
9. No emoji, no hardcoded names (names come from Settings, empty shows dots).
