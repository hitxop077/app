package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public final Context aXYSYCVY;
    public final Map eLbhX59K = new androidx.collection.MY3jR();
    public final SharedPreferences eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static final long zDWsfFRp = TimeUnit.DAYS.toMillis(7);
        public final String aXYSYCVY;
        public final long eLbhX59K;
        public final String eszJ2B0a;

        public MY3jR(String str, String str2, long j10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = j10;
        }

        public static String aXYSYCVY(MY3jR mY3jR) {
            if (mY3jR == null) {
                return null;
            }
            return mY3jR.eszJ2B0a;
        }

        public static String eszJ2B0a(String str, String str2, long j10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j10);
                return jSONObject.toString();
            } catch (JSONException e10) {
                new StringBuilder(String.valueOf(e10).length() + 24);
                return null;
            }
        }

        public static MY3jR zDWsfFRp(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new MY3jR(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new MY3jR(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e10) {
                new StringBuilder(String.valueOf(e10).length() + 23);
                return null;
            }
        }

        public boolean eLbhX59K(String str) {
            return System.currentTimeMillis() > this.eLbhX59K + zDWsfFRp || !str.equals(this.aXYSYCVY);
        }
    }

    public AAnYcst(Context context) {
        this.aXYSYCVY = context;
        this.eszJ2B0a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        eszJ2B0a("com.google.android.gms.appid-no-backup");
    }

    public static String aXYSYCVY(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6);
        sb2.append(str);
        sb2.append("|S|cre");
        return sb2.toString();
    }

    public synchronized boolean dUI84() {
        return this.eszJ2B0a.getAll().isEmpty();
    }

    public final String eLbhX59K(String str, String str2, String str3) {
        int length = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(length + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append("|T|");
        sb2.append(str2);
        sb2.append("|");
        sb2.append(str3);
        return sb2.toString();
    }

    public final void eszJ2B0a(String str) {
        File file = new File(fc6oya3h.RFQ3AA8.zPJpxWz(this.aXYSYCVY), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || dUI84()) {
                return;
            }
            zDWsfFRp();
        } catch (IOException e10) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e10.getMessage());
                if (strValueOf.length() != 0) {
                    "Error creating file in no backup dir: ".concat(strValueOf);
                }
            }
        }
    }

    public final long ivfTYNl(String str) {
        String string = this.eszJ2B0a.getString(aXYSYCVY(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public synchronized void oZ7qYn(String str, String str2, String str3, String str4, String str5) {
        String strEszJ2B0a = MY3jR.eszJ2B0a(str4, str5, System.currentTimeMillis());
        if (strEszJ2B0a == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.eszJ2B0a.edit();
        editorEdit.putString(eLbhX59K(str, str2, str3), strEszJ2B0a);
        editorEdit.commit();
    }

    public synchronized MY3jR osx7Pl0E(String str, String str2, String str3) {
        return MY3jR.zDWsfFRp(this.eszJ2B0a.getString(eLbhX59K(str, str2, str3), null));
    }

    public synchronized long rjljd6i(String str) {
        long jZPJpxWz;
        jZPJpxWz = zPJpxWz(str);
        this.eLbhX59K.put(str, Long.valueOf(jZPJpxWz));
        return jZPJpxWz;
    }

    public synchronized void zDWsfFRp() {
        this.eLbhX59K.clear();
        this.eszJ2B0a.edit().clear().commit();
    }

    public final long zPJpxWz(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.eszJ2B0a.contains(aXYSYCVY(str, "cre"))) {
            return ivfTYNl(str);
        }
        SharedPreferences.Editor editorEdit = this.eszJ2B0a.edit();
        editorEdit.putString(aXYSYCVY(str, "cre"), String.valueOf(jCurrentTimeMillis));
        editorEdit.commit();
        return jCurrentTimeMillis;
    }
}
