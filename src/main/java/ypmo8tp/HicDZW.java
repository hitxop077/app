package ypmo8tp;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static void aXYSYCVY(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }

    public static IBinder eszJ2B0a(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }
}
