package com.google.firebase.sessions;

import android.util.Base64;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco {
    public static final String aXYSYCVY;
    public static final String eLbhX59K;
    public static final XR9Xco eszJ2B0a = new XR9Xco();
    public static final String zDWsfFRp;

    static {
        String strEncodeToString = Base64.encodeToString(StringsKt.encodeToByteArray(Jg4Z0Io9.eszJ2B0a.ivfTYNl()), 10);
        aXYSYCVY = strEncodeToString;
        eLbhX59K = "firebase_session_" + strEncodeToString + "_data";
        zDWsfFRp = "firebase_session_" + strEncodeToString + "_settings";
    }

    public final String aXYSYCVY() {
        return zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return eLbhX59K;
    }
}
