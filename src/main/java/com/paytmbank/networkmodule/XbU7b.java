package com.paytmbank.networkmodule;

import android.content.Context;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkHeader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.CronetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class XbU7b {
    public static final Gson eszJ2B0a = new Gson();

    public static LinkedHashMap aXYSYCVY(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                int size = ((List) entry.getValue()).size();
                Object value = entry.getValue();
                linkedHashMap.put(key, size == 1 ? (String) ((List) value).get(0) : value.toString());
            }
        }
        return linkedHashMap;
    }

    public static ArrayList eLbhX59K(Map map) {
        if (map == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            int size = ((List) entry.getValue()).size();
            Object value = entry.getValue();
            arrayList.add(new PBNetworkHeader(str, size == 1 ? (String) ((List) value).get(0) : value.toString()));
        }
        return arrayList;
    }

    public static String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        for (CronetProvider cronetProvider : CronetProvider.getAllProviders(context)) {
            str = str + "{" + cronetProvider.getName() + "|" + cronetProvider.getVersion() + "|" + cronetProvider.isEnabled() + "}";
            cronetProvider.getName();
            cronetProvider.getVersion();
            cronetProvider.isEnabled();
        }
        return str;
    }
}
