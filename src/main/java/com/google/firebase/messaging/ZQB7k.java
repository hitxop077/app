package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ZQB7k {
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

        public static MY3jR eLbhX59K(String str) {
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
                e10.toString();
                return null;
            }
        }

        public static String eszJ2B0a(String str, String str2, long j10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j10);
                return jSONObject.toString();
            } catch (JSONException e10) {
                e10.toString();
                return null;
            }
        }

        public boolean aXYSYCVY(String str) {
            return System.currentTimeMillis() > this.eLbhX59K + zDWsfFRp || !str.equals(this.aXYSYCVY);
        }
    }

    public ZQB7k(Context context) {
        this.eszJ2B0a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        eszJ2B0a(context, "com.google.android.gms.appid-no-backup");
    }

    public final String aXYSYCVY(String str, String str2) {
        return str + "|T|" + str2 + "|" + ku.XbU7b.ANY_MARKER;
    }

    public synchronized void eLbhX59K() {
        this.eszJ2B0a.edit().clear().commit();
    }

    public final void eszJ2B0a(Context context, String str) {
        File file = new File(fc6oya3h.RFQ3AA8.zPJpxWz(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || ivfTYNl()) {
                return;
            }
            eLbhX59K();
        } catch (IOException e10) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                e10.getMessage();
            }
        }
    }

    public synchronized boolean ivfTYNl() {
        return this.eszJ2B0a.getAll().isEmpty();
    }

    public synchronized void osx7Pl0E(String str, String str2, String str3, String str4) {
        String strEszJ2B0a = MY3jR.eszJ2B0a(str3, str4, System.currentTimeMillis());
        if (strEszJ2B0a == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.eszJ2B0a.edit();
        editorEdit.putString(aXYSYCVY(str, str2), strEszJ2B0a);
        editorEdit.commit();
    }

    public synchronized MY3jR zDWsfFRp(String str, String str2) {
        return MY3jR.eLbhX59K(this.eszJ2B0a.getString(aXYSYCVY(str, str2), null));
    }
}
