
package com.pranto.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.LinearLayout;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.TextView;

public class BanglaKeyboardService extends InputMethodService {

    private final String[][] keys = {
        {"অ", "আ", "ই", "ঈ", "উ", "ঊ"},
        {"এ", "ঐ", "ও", "ঔ", "ক", "খ"},
        {"গ", "ঘ", "চ", "ছ", "জ", "ঝ"},
        {"ট", "ঠ", "ড", "ঢ", "ত", "থ"},
        {"দ", "ধ", "ন", "প", "ফ", "ব"},
        {"ম", "য", "র", "ল", "স", "হ"}
    };

    private final String[][] banglish = {
        {"o", "a", "i", "ii", "u", "uu"},
        {"e", "oi", "o", "ou", "k", "kh"},
        {"g", "gh", "ch", "chh", "j", "jh"},
        {"t", "th", "d", "dh", "t", "th"},
        {"d", "dh", "n", "p", "f", "b"},
        {"m", "j", "r", "l", "s", "h"}
    };

    @Override
    public View onCreateInputView() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(5, 5, 5, 5);
        root.setBackgroundColor(Color.rgb(225, 232, 245));

        TextView title = new TextView(this);
        title.setText("Pranto Keyboard");
        title.setTextSize(18);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        for (int r = 0; r < keys.length; r++) {
            LinearLayout row = new LinearLayout(this);

            for (int c = 0; c < keys[r].length; c++) {
                final String output = banglish[r][c];

                Button button = new Button(this);
                button.setText(keys[r][c]);
                button.setTextSize(18);
                button.setAllCaps(false);

                button.setOnClickListener(v -> {
                    InputConnection ic = getCurrentInputConnection();
                    if (ic != null) ic.commitText(output, 1);
                });

                row.addView(button, new LinearLayout.LayoutParams(
                    0, 55, 1
                ));
            }

            root.addView(row);
        }

        LinearLayout bottom = new LinearLayout(this);

        Button space = new Button(this);
        space.setText("Space");
        space.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.commitText(" ", 1);
        });

        Button delete = new Button(this);
        delete.setText("⌫");
        delete.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.deleteSurroundingText(1, 0);
        });

        Button enter = new Button(this);
        enter.setText("Enter");
        enter.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.commitText("\n", 1);
        });

        bottom.addView(space, new LinearLayout.LayoutParams(0, 55, 2));
        bottom.addView(delete, new LinearLayout.LayoutParams(0, 55, 1));
        bottom.addView(enter, new LinearLayout.LayoutParams(0, 55, 1));
        root.addView(bottom);

        return root;
    }
}
