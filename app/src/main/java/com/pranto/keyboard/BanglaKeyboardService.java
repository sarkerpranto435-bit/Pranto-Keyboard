package com.pranto.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;

public class BanglaKeyboardService extends InputMethodService {

    private boolean shifted = false;

    private int dp(int n) {
        return (int)(n * getResources().getDisplayMetrics().density);
    }

    private void type(String value) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.commitText(value, 1);
    }

    private Button key(String label, String output, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextSize(14);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setPadding(0, 0, 0, 0);
        b.setMinHeight(0);
        b.setMinimumHeight(0);
        b.setIncludeFontPadding(false);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(48, 52, 60));
        bg.setCornerRadius(dp(5));
        bg.setStroke(dp(1), Color.rgb(75, 80, 90));
        b.setBackground(bg);

        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void addRow(LinearLayout root,
                        String[] normal,
                        String[] upper,
                        String[] normalOut,
                        String[] upperOut) {

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        for (int i = 0; i < normal.length; i++) {
            final int index = i;

            String label = shifted ? upper[i] : normal[i];
            String output = shifted ? upperOut[i] : normalOut[i];

            Button b = key(label, output, () -> {
                type(output);
                shifted = false;
                setInputView(onCreateInputView());
            });

            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(0, dp(40), 1);

            p.setMargins(dp(1), dp(2), dp(1), dp(2));
            row.addView(b, p);
        }

        root.addView(row);
    }

    @Override
    public View onCreateInputView() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(3), dp(3), dp(3), dp(3));
        root.setBackgroundColor(Color.rgb(25, 27, 32));

        TextView title = new TextView(this);
        title.setText("Pranto Keyboard ❤️");
        title.setTextColor(Color.WHITE);
        title.setTextSize(15);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, Typeface.BOLD);

        root.addView(title,
            new LinearLayout.LayoutParams(-1, dp(25)));

        addRow(root,
            new String[]{"১","২","৩","৪","৫","৬","৭","৮","৯","০"},
            new String[]{"!","@","#","৳","%","^","&","*","(",")"},
            new String[]{"1","2","3","4","5","6","7","8","9","0"},
            new String[]{"!","@","#","৳","%","^","&","*","(",")"});

        addRow(root,
            new String[]{"ঙ","য","ড","প","ট","চ","জ","হ","গ","ড়"},
            new String[]{"ং","য়","ঢ","ফ","ঠ","ছ","ঝ","ঞ","ঘ","ঢ়"},
            new String[]{"ng","j","d","p","t","ch","j","h","g","r"},
            new String[]{"ng","y","dh","ph","th","chh","jh","ny","gh","rh"});

        addRow(root,
            new String[]{"ৗ","ু","ি","ব","্","া","ক","ত","দ"},
            new String[]{"ৃ","ূ","ী","ভ","।","অ","খ","থ","ধ"},
            new String[]{"ou","u","i","b","","a","k","t","d"},
            new String[]{"ri","uu","ii","bh","।","o","kh","th","dh"});

        addRow(root,
            new String[]{"ঁ","ো","ে","র","ন","স","ম"},
            new String[]{"ঃ","ৌ","ৈ","ল","ণ","ষ","শ"},
            new String[]{"n","o","e","r","n","s","m"},
            new String[]{"h","ou","oi","l","n","sh","sh"});

        LinearLayout bottom = new LinearLayout(this);

        Button shift = key("⇧", "", () -> {
            shifted = !shifted;
            setInputView(onCreateInputView());
        });

        Button space = key("SPACE", " ", () -> type(" "));

        Button delete = key("⌫", "", () -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.deleteSurroundingText(1, 0);
        });

        Button enter = key("ENTER", "", () -> type("\n"));

        bottom.addView(shift,
            new LinearLayout.LayoutParams(0, dp(42), 1));

        bottom.addView(space,
            new LinearLayout.LayoutParams(0, dp(42), 4));

        bottom.addView(delete,
            new LinearLayout.LayoutParams(0, dp(42), 1));

        bottom.addView(enter,
            new LinearLayout.LayoutParams(0, dp(42), 1));

        root.addView(bottom);
        return root;
    }
}
