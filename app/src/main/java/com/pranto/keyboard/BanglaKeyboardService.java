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
import android.widget.FrameLayout;
import android.widget.TextView;
import android.view.ViewGroup;
import java.util.ArrayList;

public class BanglaKeyboardService extends InputMethodService {

    private LinearLayout keyboard;
    private LinearLayout suggestionBar;
    private boolean english = false;
    private boolean numbers = false;
    private boolean caps = false;

    private int dp(int n) {
        return (int)(n * getResources()
            .getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(6));
        d.setStroke(dp(1), Color.rgb(48,48,52));
        return d;
    }

    @Override
    public View onCreateInputView() {
        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setPadding(dp(3),dp(4),dp(3),dp(5));
        keyboard.setBackgroundColor(Color.BLACK);
        buildKeyboard();
        return keyboard;
    }

    private void buildKeyboard() {
        keyboard.removeAllViews();

        suggestionBar = new LinearLayout(this);
        suggestionBar.setGravity(Gravity.CENTER);
        suggestionBar.setOrientation(LinearLayout.HORIZONTAL);
        keyboard.addView(suggestionBar,
            new LinearLayout.LayoutParams(-1,dp(43)));

        showSuggestions();

        if (numbers) {
            numberLayout();
        } else if (english) {
            englishLayout();
        } else {
            banglaLayout();
        }

        bottomBar();
    }

    private void showSuggestions() {
        String[] words = english
            ? new String[]{"The","I","You"}
            : new String[]{"আমি","তুমি","ভালো"};

        for (String word : words) {
            TextView t = new TextView(this);
            t.setText(word);
            t.setTextColor(Color.WHITE);
            t.setTextSize(17);
            t.setGravity(Gravity.CENTER);
            suggestionBar.addView(t,
                new LinearLayout.LayoutParams(0,-1,1));

            t.setOnClickListener(v -> {
                InputConnection ic = getCurrentInputConnection();
                if (ic != null) ic.commitText(word,1);
            });
        }
    }

    private void addRow(String[] labels,
                        String[] outputs,
                        String[] small,
                        String[] smallOutputs) {

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setOrientation(LinearLayout.HORIZONTAL);

        keyboard.addView(row,
            new LinearLayout.LayoutParams(-1,dp(64)));

        for (int i=0; i<labels.length; i++) {
            final String output = outputs[i];
            final String smallOutput = smallOutputs[i];

            FrameLayout key = new FrameLayout(this);
            key.setBackground(bg(Color.rgb(27,27,30)));

            LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(0,-1,1);
            p.setMargins(dp(2),dp(3),dp(2),dp(3));
            row.addView(key,p);

            TextView main = new TextView(this);
            main.setText(labels[i]);
            main.setTextColor(Color.WHITE);
            main.setTextSize(27);
            main.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
            main.setGravity(Gravity.CENTER);

            key.addView(main,new FrameLayout.LayoutParams(
                -1,-1));

            TextView sub = new TextView(this);
            sub.setText(small[i]);
            sub.setTextColor(Color.LTGRAY);
            sub.setTextSize(11);
            sub.setGravity(Gravity.TOP|Gravity.END);

            FrameLayout.LayoutParams sp =
                new FrameLayout.LayoutParams(-1,-1);
            sp.setMargins(dp(3),dp(2),dp(4),0);
            key.addView(sub,sp);

            main.setOnClickListener(v -> type(output));
            sub.setOnClickListener(v -> {
                if (!smallOutput.isEmpty()) type(smallOutput);
            });
        }
    }

    private void banglaLayout() {

        addRow(
            new String[]{"ঊ","য়","ড","প","ট","চ","জ","হ","গ","ড়"},
            new String[]{"u","y","d","p","t","ch","j","h","g","r"},
            new String[]{"ূ","র","ঢ","ফ","ঠ","ছ","ঝ","ঃ","ঘ","ঢ়"},
            new String[]{"u","r","dh","ph","th","chh","jh","h","gh","rh"}
        );

        addRow(
            new String[]{"এ","উ","ি","ব","ী","া","ক","ত","দ"},
            new String[]{"e","u","i","b","i","a","k","t","d"},
            new String[]{"ৈ","ঊ","ী","ভ","ু","অ","খ","থ","ধ"},
            new String[]{"oi","uu","ii","bh","u","o","kh","th","dh"}
        );

        addRow(
            new String[]{"ঔ","ৃ","র","ন","স","ম"},
            new String[]{"ou","ri","r","n","s","m"},
            new String[]{"ং","ঃ","ল","ণ","শ","য"},
            new String[]{"ng","h","l","n","sh","j"}
        );

        addRow(
            new String[]{"য়","ল","ড়","ব","হ","ষ","ফ","য়"},
            new String[]{"y","l","r","b","h","sh","f","y"},
            new String[]{"ৎ","ং","ঢ়","ভ","ঘ","স","ম","ণ"},
            new String[]{"t","ng","rh","bh","gh","s","m","n"}
        );
    }

    private void englishLayout() {
        String[] a = caps
            ? new String[]{"Q","W","E","R","T","Y","U","I","O","P"}
            : new String[]{"q","w","e","r","t","y","u","i","o","p"};

        String[] b = caps
            ? new String[]{"A","S","D","F","G","H","J","K","L"}
            : new String[]{"a","s","d","f","g","h","j","k","l"};

        String[] c = caps
            ? new String[]{"Z","X","C","V","B","N","M"}
            : new String[]{"z","x","c","v","b","n","m"};

        addSimpleRow(a);
        addSimpleRow(b);
        addSimpleRow(c);
    }

    private void addSimpleRow(String[] keys) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        keyboard.addView(row,
            new LinearLayout.LayoutParams(-1,dp(64)));

        for (String s : keys) {
            Button btn = makeButton(s,Color.rgb(27,27,30));
            row.addView(btn,new LinearLayout.LayoutParams(
                0,-1,1));
            btn.setOnClickListener(v -> type(s));
        }
    }

    private void numberLayout() {
        addSimpleRow(new String[]{"1","2","3","4","5",
            "6","7","8","9","0"});
        addSimpleRow(new String[]{"@","#","$","%","&",
            "-","+","(",")","/"});
        addSimpleRow(new String[]{"*","!","?",":",";",
            "'", "\"","="});
    }

    private Button makeButton(String text,int color) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.WHITE);
        b.setTextSize(20);
        b.setPadding(0,0,0,0);
        b.setBackground(bg(color));
        return b;
    }

    private void type(String value) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            ic.commitText(value,1);
        }
    }

    private void bottomBar() {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        keyboard.addView(row,
            new LinearLayout.LayoutParams(-1,dp(54)));

        addAction(row,"?123",()->{
            numbers = !numbers;
            buildKeyboard();
        },1);

        addAction(row,"☺",()->type("😊"),1);

        addAction(row,",",()->type(","),1);

        addAction(row,english?"English":"জাতীয়",()->{
            english = !english;
            numbers = false;
            buildKeyboard();
        },3);

        addAction(row,"⌫",()->{
            InputConnection ic = getCurrentInputConnection();
            if(ic != null) ic.deleteSurroundingText(1,0);
        },1);

        addAction(row,"↵",()->{
            InputConnection ic = getCurrentInputConnection();
            if(ic != null) ic.commitText("\n",1);
        },1);
    }

    private void addAction(LinearLayout row,
                           String label,Runnable action,
                           int weight) {
        Button b = makeButton(label,Color.rgb(35,35,39));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(0,-1,weight);
        p.setMargins(dp(2),dp(2),dp(2),dp(2));
        row.addView(b,p);
        b.setOnClickListener(v->action.run());
    }
}