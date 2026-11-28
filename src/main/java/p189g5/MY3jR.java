package p189g5;

import com.google.gson.Gson;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static Gson eszJ2B0a = new Gson();

    public static synchronized String eszJ2B0a(Object obj) {
        if (obj == null) {
            return null;
        }
        return eszJ2B0a.toJson(obj);
    }
}
