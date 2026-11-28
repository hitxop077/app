package com.google.android.play.core.appupdate;

import a9xhjro.ZKBAd;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static N1vNRFSd eszJ2B0a;

    public static synchronized N1vNRFSd eszJ2B0a(Context context) {
        try {
            if (eszJ2B0a == null) {
                W7Cnq5 w7Cnq5 = new W7Cnq5(null);
                w7Cnq5.aXYSYCVY(new SFMiYa(ZKBAd.eszJ2B0a(context)));
                eszJ2B0a = w7Cnq5.eszJ2B0a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }
}
