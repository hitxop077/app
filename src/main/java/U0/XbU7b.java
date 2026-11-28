package U0;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum XbU7b {
    ON,
    AUTO,
    OFF;

    private static XbU7b parse(String str) {
        return str == null ? OFF : valueOf(str);
    }

    public static XbU7b readPref(SharedPreferences sharedPreferences) {
        return parse(sharedPreferences.getString("preferences_front_light_mode", OFF.toString()));
    }
}
