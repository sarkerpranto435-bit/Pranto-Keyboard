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
        if (ic != null && !value.isEmpty()) {
            ic.commitText(value, 1);
        }
    }

    private Button makeKey(String label, String output) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextSize(18);
        b.setTextColor(Color.rgb(30, 40, 60));
        b.setAllCaps(false);
        b.setPadding(0, 0, 0, 0);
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
                new LinearLayout.LayoutParams(0, dp(45), 1);

            p.setMargins(dp(2), dp(2), dp(2), dp(2));
            row.addView(b, p);
        }

        root.addView(row);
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
            -1, dp(32)));

        addRow(root,
            new String[]{"অ","আ","ই","ঈ","উ","ঊ","এ"},
            new String[]{"o","a","i","ii","u","uu","e"});

        addRow(root,
            new String[]{"ঐ","ও","ঔ","া","ি","ী","ু"},
            new String[]{"oi","o","ou","a","i","ii","u"});

        addRow(root,
            new String[]{"ূ","ে","ৈ","ো","ৌ","ং","ঃ"},
            new String[]{"uu","e","oi","o","ou","ng","h"});

        addRow(root,
            new String[]{"ক","খ","গ","ঘ","ঙ","চ","ছ"},
            new String[]{"k","kh","g","gh","ng","ch","chh"});

        addRow(root,
            new String[]{"জ","ঝ","ঞ","ট","ঠ","ড","ঢ"},
            new String[]{"j","jh","ny","t","th","d","dh"});

        addRow(root,
            new String[]{"ণ","ত","থ","দ","ধ","ন","প"},
            new String[]{"n","t","th","d","dh","n","p"});

        addRow(root,
            new String[]{"ফ","ব","ভ","ম","য","র","ল"},
            new String[]{"ph","b","bh","m","j","r","l"});

        addRow(root,
            new String[]{"শ","ষ","স","হ","য়","ড়","ঢ়"},
            new String[]{"sh","sh","s","h","y","r","rh"});

        addRow(root,
            new String[]{"০","১","২","৩","৪","৫","৬"},
            new String[]{"0","1","2","3","4","5","6"});

        LinearLayout bottom = new LinearLayout(this);

        Button space = makeKey("SPACE", " ");

        Button delete = makeKey("⌫", "");
        delete.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) {
                ic.deleteSurroundingText(1, 0);
            }
        });

        Button enter = makeKey("ENTER", "\n");

        bottom.addView(space,
            new LinearLayout.LayoutParams(0, dp(45), 2));

        bottom.addView(delete,
            new LinearLayout.LayoutParams(0, dp(45), 1));

        bottom.addView(enter,
            new LinearLayout.LayoutParams(0, dp(45), 1));

        root.addView(bottom);

        return root;
    }
}
