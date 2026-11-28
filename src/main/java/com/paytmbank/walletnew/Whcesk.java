package com.paytmbank.walletnew;

import com.google.gson.Gson;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Whcesk {
    public static volatile Whcesk eszJ2B0a;

    public static Whcesk eszJ2B0a() {
        if (eszJ2B0a == null) {
            synchronized (Whcesk.class) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new Whcesk();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public JSONObject aXYSYCVY(Ih1fpx ih1fpx) {
        try {
            return new JSONObject(new Gson().toJson(ih1fpx));
        } catch (Exception unused) {
            return new JSONObject();
        }
    }
}
