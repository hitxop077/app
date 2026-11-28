package p669w;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p579t.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public final boolean aXYSYCVY;
    public final Float eszJ2B0a;

    public N1vNRFSd(Float f10, boolean z10) {
        this.aXYSYCVY = z10;
        this.eszJ2B0a = f10;
    }

    public static N1vNRFSd eszJ2B0a(Context context) {
        boolean zIvfTYNl = false;
        Float fZDWsfFRp = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zIvfTYNl = ivfTYNl(intentRegisterReceiver);
                fZDWsfFRp = zDWsfFRp(intentRegisterReceiver);
            }
        } catch (IllegalStateException e10) {
            W7Cnq5.osx7Pl0E().ivfTYNl("An error occurred getting battery state.", e10);
        }
        return new N1vNRFSd(fZDWsfFRp, zIvfTYNl);
    }

    public static boolean ivfTYNl(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    public static Float zDWsfFRp(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    public Float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public int eLbhX59K() {
        Float f10;
        if (!this.aXYSYCVY || (f10 = this.eszJ2B0a) == null) {
            return 1;
        }
        return ((double) f10.floatValue()) < 0.99d ? 2 : 3;
    }
}
