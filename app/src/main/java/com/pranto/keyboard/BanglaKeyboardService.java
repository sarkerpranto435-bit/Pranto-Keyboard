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
import java.util.HashMap;
import java.util.Map;

public class BanglaKeyboardService extends InputMethodService {

    private LinearLayout root;
    private boolean english = false;
    private boolean numbers = false;
    private boolean emojiMode = false;
    private boolean caps = false;

    private final int BLACK = Color.rgb(20,20,23);
    private final int KEY = Color.rgb(43,43,48);
    private final int SPECIAL = Color.rgb(65,65,73);

    private final Map<String,String> trans = new HashMap<>();

    private int dp(int n) {
        return (int)(n * getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(7));
        return d;
    }

    private Button makeKey(String s, int color) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextColor(Color.WHITE);
        b.setTextSize(19);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setPadding(0,0,0,0);
        b.setMinHeight(0);
        b.setMinimumHeight(0);
        b.setBackground(shape(color));
        return b;
    }

    private void setupTrans() {
        String[][] data = {
            {"অ","o"},{"আ","a"},{"ই","i"},{"ঈ","ii"},
            {"উ","u"},{"ঊ","uu"},{"এ","e"},{"ঐ","oi"},
            {"ও","o"},{"ঔ","ou"},{"ক","k"},{"খ","kh"},
            {"গ","g"},{"ঘ","gh"},{"ঙ","ng"},{"চ","ch"},
            {"ছ","chh"},{"জ","j"},{"ঝ","jh"},{"ট","t"},
            {"ঠ","th"},{"ড","d"},{"ঢ","dh"},{"ণ","n"},
            {"ত","t"},{"থ","th"},{"দ","d"},{"ধ","dh"},
            {"ন","n"},{"প","p"},{"ফ","ph"},{"ব","b"},
            {"ভ","bh"},{"ম","m"},{"য","j"},{"র","r"},
            {"ল","l"},{"শ","sh"},{"ষ","sh"},{"স","s"},
            {"হ","h"},{"ড়","r"},{"ঢ়","rh"},{"য়","y"},
            {"া","a"},{"ি","i"},{"ী","ii"},{"ু","u"},
            {"ূ","uu"},{"ে","e"},{"ৈ","oi"},{"ো","o"},
            {"ৌ","ou"},{"ং","ng"},{"ঃ","h"},{"ঁ","n"}
        };
        for (String[] p : data) trans.put(p[0],p[1]);
    }

    @Override
    public View onCreateInputView() {
        setupTrans();
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(3),dp(5),dp(3),dp(5));
        root.setBackgroundColor(BLACK);
        build();
        return root;
    }

    private void build() {
        root.removeAllViews();
        toolbar();

        if (emojiMode) {
            showEmojis();
        } else if (numbers) {
            showNumbers();
        } else if (english) {
            showEnglish();
        } else {
            showBangla();
        }

        bottom();
    }

    private void toolbar() {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);

        String[] items = {"☷","☺","GIF","🎙","⚙","⋯"};

        for (String item : items) {
            Button b = makeKey(item,BLACK);
            row.addView(b,new LinearLayout.LayoutParams(0,dp(43),1));

            b.setOnClickListener(v -> {
                if (item.equals("☺")) {
                    emojiMode = !emojiMode;
                    numbers = false;
                    build();
                } else if (item.equals("🎙")) {
                    type("");
                }
            });
        }
        root.addView(row);
    }

    private void showBangla() {
        addBanglaRow("ক খ গ ঘ ঙ চ ছ জ ঝ ঞ");
        addBanglaRow("ট ঠ ড ঢ ণ ত থ দ ধ ন");
        addBanglaRow("প ফ ব ভ ম য র ল শ ষ");
        addBanglaRow("স হ ড় ঢ় য়");
        addBanglaRow("অ আ ই ঈ উ ঊ এ ঐ ও ঔ");
        addBanglaRow("া ি ী ু ূ ে ৈ ো ৌ");
    }

    private void addBanglaRow(String letters) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);

        for (String s : letters.split(" ")) {
            Button b = makeKey(s,KEY);
            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(0,dp(48),1);
            p.setMargins(dp(1),dp(2),dp(1),dp(2));
            row.addView(b,p);
            b.setOnClickListener(v -> type(trans.containsKey(s) ? trans.get(s) : s));
        }
        root.addView(row);
    }

    private void showEnglish() {
        addEnglishRow("qwertyuiop");
        addEnglishRow("asdfghjkl");
        addEnglishRow("zxcvbnm");
    }

    private void addEnglishRow(String letters) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);

        for (char c : letters.toCharArray()) {
            final String s = caps
                ? String.valueOf(c).toUpperCase()
                : String.valueOf(c);

            Button b = makeKey(s,KEY);
            row.addView(b,new LinearLayout.LayoutParams(0,dp(48),1));
            b.setOnClickListener(v -> type(s));
        }

        root.addView(row);
    }

    private void showNumbers() {
        addEnglishRow("1234567890");
        addEnglishRow("@#$%&-+()");
        addEnglishRow("*!?:;=");
    }

    private void showEmojis() {
        String[] emojis = {
            "😀","😂","🥰","😍","😘","😊","😎",
            "😭","😡","🥺","❤️","💕","💖","💔",
            "👍","👎","👏","🙏","🔥","🎉","🌹",
            "🌸","🌺","💯","🤝","🤗","😴","🤔",
            "🤣","😇","🥳","😋","🤩","🙄","😢"
        };

        LinearLayout row = null;
        int count = 0;

        for (String emoji : emojis) {
            if (count % 7 == 0) {
                row = new LinearLayout(this);
                row.setGravity(Gravity.CENTER);
                root.addView(row);
            }

            Button b = makeKey(emoji,KEY);
            row.addView(b,new LinearLayout.LayoutParams(0,dp(45),1));
            b.setOnClickListener(v -> type(emoji));
            count++;
        }
    }

    private void bottom() {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);

        action(row,"?123",2,()->{
            numbers = !numbers;
            emojiMode = false;
            build();
        });

        action(row,"☺",1,()->{
            emojiMode = !emojiMode;
            numbers = false;
            build();
        });

        action(row,",",1,()->type(","));

        action(row,english ? "বাংলা" : "English",3,()->{
            english = !english;
            numbers = false;
            emojiMode = false;
            build();
        });

        action(row,"⇧",1,()->{
            caps = !caps;
            build();
        });

        action(row,"⌫",2,()->{
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.deleteSurroundingText(1,0);
        });

        action(row,"↵",2,()->{
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.commitText("\n",1);
        });

        root.addView(row,new LinearLayout.LayoutParams(-1,dp(48)));
    }

    private void action(LinearLayout row,String label,
                        int weight,Runnable task) {
        Button b = makeKey(label,SPECIAL);
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(0,-1,weight);
        p.setMargins(dp(1),dp(2),dp(1),dp(2));
        row.addView(b,p);
        b.setOnClickListener(v -> task.run());
    }

    private void type(String s) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.commitText(s,1);
    }
}
