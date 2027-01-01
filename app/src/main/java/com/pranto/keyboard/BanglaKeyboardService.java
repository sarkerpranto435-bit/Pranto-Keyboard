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
import android.widget.FrameLayout;
import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

public class BanglaKeyboardService extends InputMethodService {

    private LinearLayout root, toolbar;
    private boolean english = false;
    private boolean numbers = false;
    private boolean emojiMode = false;
    private boolean caps = false;

    private final int BLACK = Color.rgb(20,20,23);
    private final int KEY = Color.rgb(43,43,48);
    private final int SPECIAL = Color.rgb(65,65,73);
    private final int WHITE = Color.WHITE;

    private final Map<String,String> banglish = new LinkedHashMap<>();

    private int dp(int n) {
        return (int)(n * getResources()
            .getDisplayMetrics().density + 0.5f);
    }

    private void setupMap() {
        String[][] pairs = {
            {"অ","o"},{"আ","a"},{"ই","i"},{"ঈ","ii"},
            {"উ","u"},{"ঊ","uu"},{"ঋ","ri"},{"এ","e"},
            {"ঐ","oi"},{"ও","oo"},{"ঔ","ou"},
            {"ক","k"},{"খ","kh"},{"গ","g"},{"ঘ","gh"},
            {"ঙ","ng"},{"চ","ch"},{"ছ","chh"},
            {"জ","j"},{"ঝ","jh"},{"ঞ","ny"},
            {"ট","t"},{"ঠ","th"},{"ড","d"},{"ঢ","dh"},
            {"ণ","n"},{"ত","t"},{"থ","th"},{"দ","d"},
            {"ধ","dh"},{"ন","n"},{"প","p"},{"ফ","ph"},
            {"ব","b"},{"ভ","bh"},{"ম","m"},{"য","j"},
            {"র","r"},{"ল","l"},{"শ","sh"},{"ষ","sh"},
            {"স","s"},{"হ","h"},{"ড়","r"},{"ঢ়","rh"},
            {"য়","y"},{"ং","ng"},{"ঃ","h"},{"ঁ","n"},
            {"া","a"},{"ি","i"},{"ী","ii"},{"ু","u"},
            {"ূ","uu"},{"ে","e"},{"ৈ","oi"},{"ো","o"},
            {"ৌ","ou"},{"্",""},{"ৃ","ri"}
        };
        for (String[] p : pairs) banglish.put(p[0],p[1]);
    }

    @Override
    public View onCreateInputView() {
        setupMap();
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(3),dp(5),dp(3),dp(5));
        root.setBackgroundColor(BLACK);
        build();
        return root;
    }

    private GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(7));
        return d;
    }

    private Button button(String label, int color) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(WHITE);
        b.setTextSize(20);
        b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        b.setPadding(0,0,0,0);
        b.setMinHeight(0);
        b.setMinimumHeight(0);
        b.setBackground(shape(color));
        return b;
    }

    private void build() {
        root.removeAllViews();
        makeToolbar();

        if (emojiMode) {
            showEmojis();
        } else if (numbers) {
            showNumbers();
        } else if (english) {
            showEnglish();
        } else {
            showBangla();
        }

        makeBottom();
    }

    private void makeToolbar() {
        toolbar = new LinearLayout(this);
        toolbar.setGravity(Gravity.CENTER);
        toolbar.setOrientation(LinearLayout.HORIZONTAL);

        String[] tools = {"☷","☺","GIF","🎙","⚙","⋯"};

        for (String item : tools) {
            Button b = button(item,BLACK);
            toolbar.addView(b,new LinearLayout.LayoutParams(
                0,dp(43),1));

            b.setOnClickListener(v -> {
                if (item.equals("☺")) {
                    emojiMode = !emojiMode;
                    numbers = false;
                    build();
                } else if (item.equals("GIF")) {
                    type(" ");
                } else if (item.equals("🎙")) {
                    type("");
                }
            });
        }

        root.addView(toolbar);
    }

    private void showBangla() {
        addBanglaRow(
            new String[]{"ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ","ঞ"},
            new String[]{"ট","ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন"},
            new String[]{"প","ফ","ব","ভ","ম","য","র","ল","শ"},
            new String[]{"ষ","স","হ","ড়","ঢ়","য়"}
        );

        addBanglaRow(
            new String[]{"অ","আ","ই","ঈ","উ","ঊ","এ","ঐ","ও","ঔ"},
            new String[]{"া","ি","ী","ু","ূ","ে","ৈ","ো","ৌ","্"}
        );
    }

    private void addBanglaRow(String[]... rows) {
        for (String[] keys : rows) {
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER);
            for (String key : keys) {
                Button b = button(key,KEY);
                LinearLayout.LayoutParams p =
                    new LinearLayout.LayoutParams(0,dp(52),1);
                p.setMargins(dp(1),dp(2),dp(1),dp(2));
                row.addView(b,p);
                b.setOnClickListener(v -> typeBangla(key));
            }
            root.addView(row);
        }
    }

    private void typeBangla(String key) {
        String output = banglish.get(key);
        if (output == null) output = key;
        type(output);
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
            String s = String.valueOf(c);
            if (caps) s = s.toUpperCase();

            Button b = button(s,KEY);
            row.addView(b,new LinearLayout.LayoutParams(
                0,dp(52),1));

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
            "🤣","😇","🥳","😋","🤩","🙄","😢",
            "😅","😆","😁","😃","😄","😉","😌"
        };

        LinearLayout row = null;
        int count = 0;

        for (String emoji : emojis) {
            if (count % 7 == 0) {
                row = new LinearLayout(this);
                row.setGravity(Gravity.CENTER);
                root.addView(row);
            }

            Button b = button(emoji,KEY);
            row.addView(b,new LinearLayout.LayoutParams(
                0,dp(48),1));
            b.setOnClickListener(v -> type(emoji));
            count++;
        }
    }

    private void makeBottom() {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);

        addBottom(row,"?123",2,()->{
            numbers = !numbers;
            emojiMode = false;
            build();
        });

        addBottom(row,"☺",1,()->{
            emojiMode = !emojiMode;
            numbers = false;
            build();
        });

        addBottom(row,",",1,()->type(","));

        addBottom(row,english ? "বাংলা" : "English",3,()->{
            english = !english;
            numbers = false;
            emojiMode = false;
            build();
        });

        addBottom(row,"🌐",1,()->{
            english = !english;
            build();
        });

        addBottom(row,"⌫",2,()->{
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.deleteSurroundingText(1,0);
        });

        addBottom(row,"↵",2,()->{
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.commitText("\n",1);
        });

        root.addView(row,new LinearLayout.LayoutParams(
            -1,dp(48)));
    }

    private void addBottom(LinearLayout row,String label,
                           int weight,Runnable action) {
        Button b = button(label,SPECIAL);
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(0,-1,weight);
        p.setMargins(dp(2),dp(2),dp(2),dp(2));
        row.addView(b,p);
        b.setOnClickListener(v -> action.run());
    }

    private void type(String value) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.commitText(value,1);
    }
}
