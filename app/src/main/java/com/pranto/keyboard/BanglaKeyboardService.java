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
        return (int) (n * getResources().getDisplayMetrics().density);
    }

    private void type(String value) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.commitText(value, 1);
    }

    private void backspace() {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            ic.deleteSurroundingText(1, 0);
        }
    }

    private GradientDrawable makeBackground(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(6));
        return d;
    }

    private Button makeButton(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextSize(15);
        b.setTextColor(Color.WHITE);
        b.setTypeface(null, Typeface.BOLD);
        b.setAllCaps(false);
        b.setPadding(0, 0, 0, 0);
        b.setMinHeight(0);
        b.setMinimumHeight(0);
        b.setBackground(makeBackground(0xFF303746));

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(0, dp(38), 1);

        lp.setMargins(dp(2), dp(2), dp(2), dp(2));
        b.setLayoutParams(lp);
        b.setOnClickListener(v -> action.run());

        return b;
    }

    private void addRow(String[][] keys) {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setGravity(Gravity.CENTER);

        for (String[] key : keys) {
            r.addView(makeButton(key[0], () -> type(key[1])));
        }

        root.addView(r);
    }

    private void addSimpleRow(String[] keys) {
        String[][] data = new String[keys.length][2];

        for (int i = 0; i < keys.length; i++) {
            data[i][0] = keys[i];
            data[i][1] = keys[i];
        }

        addRow(data);
    }

    private void addTabs() {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);

        String[] names = {
            "ব্যঞ্জন", "স্বর", "কার", "123", "😊"
        };

        String[] pages = {
            "consonants", "vowels", "signs", "numbers", "emoji"
        };

        for (int i = 0; i < names.length; i++) {
            final String selected = pages[i];

            Button b = makeButton(names[i], () -> {
                page = selected;
                refresh();
            });

            b.setTextSize(12);
            r.addView(b);
        }

        root.addView(r);
    }

    private void showConsonants() {
        addRow(new String[][]{
            {"ক","k"},{"খ","kh"},{"গ","g"},{"ঘ","gh"},{"ঙ","ng"}
        });

        addRow(new String[][]{
            {"চ","ch"},{"ছ","chh"},{"জ","j"},{"ঝ","jh"},{"ঞ","ny"}
        });

        addRow(new String[][]{
            {"ট","t"},{"ঠ","th"},{"ড","d"},{"ঢ","dh"},{"ণ","n"}
        });

        addRow(new String[][]{
            {"ত","t"},{"থ","th"},{"দ","d"},{"ধ","dh"},{"ন","n"}
        });

        addRow(new String[][]{
            {"প","p"},{"ফ","ph"},{"ব","b"},{"ভ","bh"},{"ম","m"}
        });

        addRow(new String[][]{
            {"য","j"},{"র","r"},{"ল","l"},{"শ","sh"},{"ষ","sh"}
        });

        addRow(new String[][]{
            {"স","s"},{"হ","h"},{"ড়","r"},{"ঢ়","rh"},{"য়","y"}
        });

        addRow(new String[][]{
            {"ৎ","t"},{"ং","ng"},{"ঃ","h"},{"ঁ","n"},{"্",""}
        });
    }

    private void showVowels() {
        addRow(new String[][]{
            {"অ","o"},{"আ","a"},{"ই","i"},{"ঈ","i"},{"উ","u"}
        });

        addRow(new String[][]{
            {"ঊ","u"},{"ঋ","ri"},{"এ","e"},{"ঐ","oi"},{"ও","o"}
        });

        addRow(new String[][]{
            {"ঔ","ou"}
        });

        addRow(new String[][]{
            {"।","।"},{",",","},{".","."},{"?","?"},{"!","!"}
        });
    }

    private void showSigns() {
        addRow(new String[][]{
            {"া","a"},{"ি","i"},{"ী","i"},{"ু","u"},{"ূ","u"}
        });

        addRow(new String[][]{
            {"ৃ","ri"},{"ে","e"},{"ৈ","oi"},{"ো","o"},{"ৌ","ou"}
        });

        addRow(new String[][]{
            {"্",""},{"ং","ng"},{"ঃ","h"},{"ঁ","n"}
        });

        addRow(new String[][]{
            {"।","।"},{",",","},{"?","?"},{"!","!"}
        });
    }

    private void showNumbers() {
        addSimpleRow(new String[]{
            "১","২","৩","৪","৫","৬","৭","৮","৯","০"
        });

        addSimpleRow(new String[]{
            "1","2","3","4","5","6","7","8","9","0"
        });

        addSimpleRow(new String[]{
            "@","#","$","%","&","*","-","+","(",")"
        });

        addSimpleRow(new String[]{
            "/",";",":","'","\"","?","!",".",",","="
        });
    }

    private void showEmoji() {
        addSimpleRow(new String[]{
            "😀","😁","😂","🤣","😊"
        });

        addSimpleRow(new String[]{
            "😍","🥰","😘","😎","😭"
        });

        addSimpleRow(new String[]{
            "😡","❤️","💕","👍","🙏"
        });

        addSimpleRow(new String[]{
            "🔥","🎉","🌹","💔","😴"
        });
    }

    private void showEnglish() {
        String a = shift ? "QWERTYUIOP" : "qwertyuiop";
        String b = shift ? "ASDFGHJKL" : "asdfghjkl";
        String c = shift ? "ZXCVBNM" : "zxcvbnm";

        addSimpleRow(a.split(""));
        addSimpleRow(b.split(""));
        addSimpleRow(c.split(""));
    }

    private void addControls() {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);

        r.addView(makeButton(
            englishMode ? "বাংলা" : "EN",
            () -> {
                englishMode = !englishMode;
                page = englishMode ? "english" : "consonants";
                refresh();
            }
        ));

        r.addView(makeButton("↑", () -> {
            shift = !shift;
            refresh();
        }));

        r.addView(makeButton("Space", () -> type(" ")));

        r.addView(makeButton("😊", () -> {
            page = "emoji";
            englishMode = false;
            refresh();
        }));

        r.addView(makeButton("⌫", this::backspace));

        r.addView(makeButton("↵", () -> type("\n")));

        root.addView(r);
    }

    private void refresh() {
        root.removeAllViews();

        TextView title = new TextView(this);
        title.setText("PRANTO KEYBOARD");
        title.setTextColor(0xFF55D6BE);
        title.setTextSize(13);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        if (englishMode) {
            showEnglish();
        } else {
            addTabs();

            switch (page) {
                case "vowels":
                    showVowels();
                    break;

                case "signs":
                    showSigns();
                    break;

                case "numbers":
                    showNumbers();
                    break;

                case "emoji":
                    showEmoji();
                    break;

                default:
                    showConsonants();
                    break;
            }
        }

        addControls();
    }

    @Override
    public View onCreateInputView() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(3), dp(3), dp(3), dp(3));
        root.setBackgroundColor(0xFF171D29);

        refresh();
        return root;
    }
}
