package com.paytmbank.networkmodule;

import com.android.volley.Request;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class VaiTyLF {
    public static final HashMap eszJ2B0a;

    static {
        HashMap map = new HashMap(10);
        eszJ2B0a = map;
        map.put("https://accounts-analyticsapp.paytmbank.com/appdebuganalytics/triggers/save", Request.Priority.LOW);
        Request.Priority priority = Request.Priority.HIGH;
        map.put("https://storefront.paytmbank.com/v2/h/paytmbank-homepage", priority);
        map.put("https://api.paytmbank.com/storefront/v2/h/paytmbank-homepage", priority);
        map.put("https://api.paytmbank.com/storefront/v2/h/paytmbank-homepage-bottom-tabs", priority);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public static final Request.Priority eszJ2B0a(String url, String requestVerticalId, Request.Priority priority) {
        Object obj;
        Intrinsics.checkNotNullParameter(url, "url");
        Object obj2 = eszJ2B0a.get(url);
        if (obj2 != null) {
            obj = obj2;
        } else if (requestVerticalId == null || priority == null) {
            obj = Request.Priority.NORMAL;
        } else {
            Intrinsics.checkNotNullParameter(requestVerticalId, "requestVerticalId");
            if (FtRxP0tp.values().length == 0) {
                obj = Request.Priority.NORMAL;
            } else {
                for (FtRxP0tp ftRxP0tp : FtRxP0tp.values()) {
                    if (ftRxP0tp.name().contentEquals(requestVerticalId)) {
                        boolean zContentEquals = priority.name().contentEquals("IMMEDIATE");
                        obj = priority;
                        if (zContentEquals) {
                            obj = Request.Priority.HIGH;
                        }
                    }
                }
                obj = Request.Priority.NORMAL;
            }
        }
        return (Request.Priority) obj;
    }
}
