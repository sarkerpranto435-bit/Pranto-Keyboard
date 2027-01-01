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

public class BanglaKeyboardService extends InputMethodService {

    private LinearLayout root;
    private boolean englishMode = false;
    private boolean shift = false;
    private String page = "consonants";

    private int dp(int n) {
        return (int) (n * getResources()
                .getDisplayMetrics().density);
    }

    private void type(String value) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.commitText(value, 1);
    }

    private void backspace() {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.deleteSurroundingText(1, 0);
    }

    private GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(7));
        return d;
    }

    private Button button(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextSize(16);
        b.setTextColor(Color.WHITE);
        b.setTypeface(null, Typeface.BOLD);
        b.setAllCaps(false);
        b.setPadding(0, 0, 0, 0);
        b.setMinHeight(0);
        b.setMinimumHeight(0);
        b.setBackground(bg(0xFF303746));

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(0, dp(39), 1);
        lp.setMargins(dp(2), dp(2), dp(2), dp(2));
        b.setLayoutParams(lp);
        b.setOnClickListener(v -> action.run());

        return b;
    }

    private void row(String[][] keys) {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setGravity(Gravity.CENTER);

        for (String[] key : keys) {
            r.addView(button(key[0], () -> type(key[1])));
        }

        root.addView(r);
    }

    private void simpleRow(String[] keys) {
        String[][] data = new String[keys.length][2];

        for (int i = 0; i < keys.length; i++) {
            data[i][0] = keys[i];
            data[i][1] = keys[i];
        }

        row(data);
    }

    private void tabRow() {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);

        String[] names = {
                "ব্যঞ্জন", "স্বর", "কার", "123", "😊"
        };

        String[] pages = {
                "consonants", "vowels", "signs", "numbers", "emoji"
        };

        for (int i = 0; i < names.length; i++) {
            final String p = pages[i];
            Button b = button(names[i], () -> {
                page = p;
                refresh();
            });
            b.setTextSize(12);
            r.addView(b);
        }

        root.addView(r);
    }

    private void showConsonants() {
        row(new String[][]{
                {"ক","k"},{"খ","kh"},{"গ","g"},{"ঘ","gh"},{"ঙ","ng"}
        });

        row(new String[][]{
                {"চ","ch"},{"ছ","chh"},{"জ","j"},{"ঝ","jh"},{"ঞ","ny"}
        });

        row(new String[][]{
                {"ট","t"},{"ঠ","th"},{"ড","d"},{"ঢ","dh"},{"ণ","n"}
        });

        row(new String[][]{
                {"ত","t"},{"থ","th"},{"দ","d"},{"ধ","dh"},{"ন","n"}
        });

        row(new String[][]{
                {"প","p"},{"ফ","ph"},{"ব","b"},{"ভ","bh"},{"ম","m"}
        });

        row(new String[][]{
                {"য","j"},{"র","r"},{"ল","l"},{"শ","sh"},{"ষ","sh"}
        });

        row(new String[][]{
                {"স","s"},{"হ","h"},{"ড়","r"},{"ঢ়","rh"},{"য়","y"}
        });

        row(new String[][]{
                {"ৎ","t"},{"ং","ng"},{"ঃ","h"},{"ঁ","n"},{"্",""}
        });
    }

    private void showVowels() {
        row(new String[][]{
                {"অ","o"},{"আ","a"},{"ই","i"},{"ঈ","i"},{"উ","u"}
        });

        row(new String[][]{
                {"ঊ","u"},{"ঋ","ri"},{"এ","e"},{"ঐ","oi"},{"ও","o"}
        });

        row(new String[][]{
                {"ঔ","ou"},{"ৠ","ri"},{"ঌ","li"},{"ৡ","li"}
        });

        row(new String[][]{
                {"।","।"},{",",","},{".","."},{"?","?"},{"!","!"}
        });
    }

    private void showSigns() {
        row(new String[][]{
                {"া","a"},{"ি","i"},{"ী","i"},{"ু","u"},{"ূ","u"}
        });

        row(new String[][]{
                {"ৃ","ri"},{"ে","e"},{"ৈ","oi"},{"ো","o"},{"ৌ","ou"}
        });

        row(new String[][]{
                {"্",""},{"ং","ng"},{"ঃ","h"},{"ঁ","n"},{"ৗ",""}
        });

        row(new String[][]{
                {"।","।"},{",",","},{"?","?"},{"!","!"}
        });
    }

    private void showNumbers() {
        simpleRow(new String[]{
                "১
