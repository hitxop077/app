package net.one97.paytm.pluginupi.common.utils;

import android.util.Base64;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class FsJiNjAN {
    public static String eszJ2B0a(String str, String str2, String str3, String str4, byte[] bArr) {
        O0DWnU.eszJ2B0a("CLService", "createTrust " + str);
        O0DWnU.eszJ2B0a("CLService", "createTrustToken " + str2);
        O0DWnU.eszJ2B0a("CLService", "Trust random " + str3);
        O0DWnU.eszJ2B0a("CLService", "Trust credType " + str4);
        byte[] bArrAXYSYCVY = O5Z56VT6.aXYSYCVY(str2);
        O0DWnU.eszJ2B0a("CLService", "Trust tokenBytes " + bArrAXYSYCVY);
        try {
            return Base64.encodeToString(O5Z56VT6.eszJ2B0a(O5Z56VT6.zDWsfFRp(str, str3), bArrAXYSYCVY, bArr), 0);
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("CLService", "Exception " + e10);
            return null;
        }
    }
}
