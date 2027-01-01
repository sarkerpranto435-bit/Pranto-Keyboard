private void addEnglishRow(String letters) {
    LinearLayout row = new LinearLayout(this);
    row.setGravity(Gravity.CENTER);

    for (char c : letters.toCharArray()) {
        final String s = caps
            ? String.valueOf(c).toUpperCase()
            : String.valueOf(c);

        Button b = button(s, KEY);

        row.addView(b, new LinearLayout.LayoutParams(
            0, dp(52), 1
        ));

        b.setOnClickListener(v -> type(s));
    }

    root.addView(row);
}
