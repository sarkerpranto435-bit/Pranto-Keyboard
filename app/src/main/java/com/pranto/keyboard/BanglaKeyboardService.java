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

    private int dp(int n) {
        return (int)(n * getResources().getDisplayMetrics().density);
    }

    private void type(String value) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.commitText(value, 1);
    }

    private Button makeKey(String label, String output) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextSize(19);
        b.setTextColor(Color.rgb(30, 40, 60));
        b.setAllCaps(false);
        b.setPadding(1, 1, 1, 1);
        b.setMinHeight(0);
        b.setMinimumHeight(0);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.WHITE);
        bg.setCornerRadius(dp(7));
        bg.setStroke(dp(1), Color.LTGRAY);
        b.setBackground(bg);

        b.setOnClickListener(v -> type(output));
        return b;
    }

    private void addRow(LinearLayout root,
                        String[] labels, String[] outputs) {

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        for (int i = 0; i < labels.length; i++) {
            Button b = makeKey(labels[i], outputs[i]);
            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(0, dp(48), 1);
            p.setMargins(dp(2), dp(2), dp(2), dp(2));
            row.addView(b, p);
        }

        root.addView(row, new LinearLayout.LayoutParams(
            -1, dp(52)));
    }

    @Override
    public View onCreateInputView() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(4), dp(4), dp(4), dp(4));
        root.setBackgroundColor(Color.rgb(220, 230, 245));

        TextView title = new TextView(this);
        title.setText("Pranto Keyboard ❤️");
        title.setTextSize(18);
        title.setTextColor(Color.rgb(20, 50, 120));
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        root.addView(title, new LinearLayout.LayoutParams(
            -1, dp(35)));

        addRow(root,
            new String[]{"অ","আ","ই","ঈ","উ","এ","ও"},
            new String[]{"o","a","i","ii","u","e","o"});

        addRow(root,
            new String[]{"ক","খ","গ","ঘ","চ","ছ","জ"},
            new String[]{"k","kh","g","gh","ch","chh","j"});

        addRow(root,
            new String[]{"ট","ঠ","ড","ঢ","ত","থ","দ"},
            new String[]{"t","th","d","dh","t","th","d"});

        addRow(root,
            new String[]{"ধ","ন","প","ফ","ব","ভ","ম"},
            new String[]{"dh","n","p","ph","b","bh","m"});

        addRow(root,
            new String[]{"য","র","ল","শ","স","হ","য়"},
            new String[]{"j","r","l","sh","s","h","y"});

        LinearLayout bottom = new LinearLayout(this);

        Button space = makeKey("SPACE", " ");
        Button delete = makeKey("⌫", "");
        delete.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.deleteSurroundingText(1, 0);
        });

        Button enter = makeKey("ENTER", "\n");

        bottom.addView(space, new LinearLayout.LayoutParams(0, dp(48), 2));
        bottom.addView(delete, new LinearLayout.LayoutParams(0, dp(48), 1));
        bottom.addView(enter, new LinearLayout.LayoutParams(0, dp(48), 1));

        root.addView(bottom);

        return root;
    }
}
