package net.one97.paytm.utils;

import com.google.gson.Gson;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Ctz0A {
    public static Object eszJ2B0a(String str, Type type) {
        try {
            return new Gson().fromJson(str, type);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
