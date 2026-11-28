package com.paytmbank.networkmodule.utils;

import java.net.URLEncoder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static final String[] eszJ2B0a = {"trust.paytmbank.in", "https://catalog.paytmbank.com/v1/mobile/product/"};

    public static String eszJ2B0a(String str) {
        if (!str.contains("&site_id=")) {
            try {
                String str2 = PBNetworkModule.CHILD_SITE_ID;
                String str3 = PBNetworkModule.SITE_ID;
                if (str2 != null) {
                    if (str.contains("?")) {
                        str = str + "&child_site_id=" + URLEncoder.encode(str2, "UTF-8");
                    } else {
                        str = str + "&child_site_id=".replace("&", "?") + URLEncoder.encode(str2, "UTF-8");
                    }
                }
                if (str3 == null) {
                    return str;
                }
                return str + "&site_id=" + URLEncoder.encode(str3, "UTF-8");
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return str;
    }
}
