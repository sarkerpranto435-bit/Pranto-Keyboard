public class BanglaKeyboardService extends InputMethodService {private String toBanglish(String bangla) {
    String result = bangla;

    String[][] words = {
        {"আমি", "Ami"},
        {"তুমি", "Tumi"},
        {"ভালো", "Bhalo"},
        {"আছি", "Achi"},
        {"বাংলাদেশ", "Bangladesh"},
        {"আমার", "Amar"},
        {"তোমার", "Tomar"},
        {"কেমন", "Kemon"},
        {"কি", "Ki"},
        {"হ্যাঁ", "Hya"},
        {"না", "Na"},
        {"ধন্যবাদ", "Dhonnobad"}
    };

    for (String[] word : words) {
        result = result.replace(word[0], word[1]);
    }

    return result;
}
    Map<Character, String> map = new HashMap<>();

    String[] keys = {
        "অ","আ","ই","ঈ","উ","ঊ","ঋ","এ","ঐ","ও","ঔ",
        "ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ","ঞ",
        "ট","ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন",
        "প","ফ","ব","ভ","ম","য","র","ল","শ","ষ","স","হ",
        "ড়","ঢ়","য়",
        "া","ি","ী","ু","ূ","ৃ","ে","ৈ","ো","ৌ",
        "ং","ঃ","ঁ","্"
    };

    String[] values = {
        "o","a","i","i","u","u","ri","e","oi","o","ou",
        "k","kh","g","gh","ng","ch","chh","j","jh","ny",
        "t","th","d","dh","n","t","th","d","dh","n",
        "p","ph","b","bh","m","j","r","l","sh","sh","s","h",
        "r","rh","y",
        "a","i","i","u","u","ri","e","oi","o","ou",
        "ng","h","n",""
    };

    for (int i = 0; i < keys.length; i++) {
        map.put(keys[i].charAt(0), values[i]);
    }

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < bangla.length(); i++) {
        char c = bangla.charAt(i);
        result.append(map.containsKey(c) ? map.get(c) : c);
    }

    return result.toString();
}
