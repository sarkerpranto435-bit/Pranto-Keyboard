package com.pranto.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class BanglaKeyboardService extends InputMethodService {

    private LinearLayout root;
    private boolean englishMode = false;

    private int dp(int n) {
        return (int) (n * getResources()
                .getDisplayMetrics().density);
    }

    private String convert(String input) {
        Map<Character, String> map = new HashMap<>();

        String[] keys = {
            "অ","আ","ই","ঈ","উ","ঊ","ঋ","এ","ঐ","ও","ঔ",
            "ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ","ঞ",
            "ট","ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন",
            "প","ফ","ব","ভ","ম","য","র","ল","শ","ষ","স","হ",
            "ড়","ঢ়","য়",
            "া","ি","ী","ু","ূ","ৃ","ে","ৈ","ো","ৌ",
            "ং","ঃ","ঁ"
        };

        String[] values = {
            "o","a","i","i","u","u","ri","e","oi","o","ou",
            "k","kh","g","gh","ng","ch","chh","j","jh","ny",
            "t","th","d","dh","n","t","th","d","dh","n",
            "p","ph","b","bh","m","j","r","l","sh","sh","s","h",
            "r","rh","y",
            "a","i","i","u","u","ri","e","oi","o","ou",
            "ng","h","n"
        };

        for (int i = 0; i < keys.length; i++) {
            map.put(keys[i].charAt(0), values[i]);
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            result.append(map.containsKey(c)
                    ? map.get(c) : String.valueOf(c));
        }

        return result.toString();
    }

    private void type(String value) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;

        String output = englishMode ? value : convert(value);
        ic.commitText(output, 1);
    }

    private GradientDrawable background(int color) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(9));
        return bg;
    }

    private Button makeButton(String label, Runnable action) {
        Button button = new Button(this);
        button.setText(label);
        button.setTextSize(17);
        button.setTextColor(Color.WHITE);
        button.setTypeface(null, Typeface.BOLD);
        button.setAllCaps(false);
        button.setPadding(dp(2), 0, dp(2), 0);
        button.setBackground(background(0xFF303746));

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(0, dp(48), 1);
        lp.setMargins(dp(2), dp(3), dp(2), dp(3));
        button.setLayoutParams(lp);

        button.setOnClickListener(v -> action.run());
        return button;
    }

    private void addRow(String[] keys) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER);

        for (String key : keys) {
            Button b = makeButton(key, () -> type(key));
            row.addView(b);
        }

        root.addView(row);
    }

    @Override
    public View onCreateInputView() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(4), dp(5), dp(4), dp(5));
        root.setBackgroundColor(0xFF171D29);

        TextView title = new TextView(this);
        title.setText("PRANTO KEYBOARD");
        title.setTextColor(0xFF55D6BE);
        title.setTextSize(17);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(5), 0, dp(8));
        root.addView(title);

        addRow(new String[]{"অ","আ","ই","ঈ","উ","এ","ও"});
        addRow(new String[]{"ক","খ","গ","ঘ","চ","জ","ট"});
        addRow(new String[]{"ত","দ","ন","প","ব","ম","র"});
        addRow(new String[]{"ল","স","হ","শ","য","ফ","ভ"});

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        Button mode = makeButton("বাংলা/EN", () -> {
            englishMode = !englishMode;
        });
        row.addView(mode);

        Button space = makeButton("Space", () -> type(" "));
        row.addView(space);

        Button emoji = makeButton("😊", () -> type("😊"));
        row.addView(emoji);

        Button back = makeButton("⌫", () -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) {
                ic.deleteSurroundingText(1, 0);
            }
        });
        row.addView(back);

        Button enter = makeButton("↵", () -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) {
                ic.commitText("\n", 1);
            }
        });
        row.addView(enter);

        root.addView(row);

        return root;
    }
}
