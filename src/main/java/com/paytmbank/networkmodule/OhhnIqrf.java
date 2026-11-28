package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class OhhnIqrf {
    public static boolean aXYSYCVY(PBNetworkCustomError pBNetworkCustomError) {
        if (pBNetworkCustomError.getNetworkResponse() == null || pBNetworkCustomError.getNetworkResponse().headers == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : pBNetworkCustomError.getNetworkResponse().headers.entrySet()) {
            entry.getKey();
            entry.getValue();
            if (entry.getKey().equalsIgnoreCase("akamai-corelationId") && !entry.getValue().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static String eszJ2B0a(PBNetworkCustomError pBNetworkCustomError) {
        if (pBNetworkCustomError.getNetworkResponse() == null || pBNetworkCustomError.getNetworkResponse().headers == null) {
            return null;
        }
        for (Map.Entry<String, String> entry : pBNetworkCustomError.getNetworkResponse().headers.entrySet()) {
            entry.getKey();
            entry.getValue();
            if (entry.getKey().equalsIgnoreCase("akamai-corelationId") && !entry.getValue().isEmpty()) {
                return entry.getValue();
            }
        }
        return null;
    }
}
