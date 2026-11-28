package net.one97.paytm.dynamic.module.mall.communicator.util;

import com.google.gson.Gson;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class JsonSerializer {
    private JsonSerializer() {
    }

    public static String toJson(Object obj) {
        return new Gson().toJson(obj);
    }

    public static String toJson(Object obj, Class<?> cls) {
        return new Gson().toJson(obj, cls);
    }
}
