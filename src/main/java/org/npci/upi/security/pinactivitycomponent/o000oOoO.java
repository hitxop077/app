package org.npci.upi.security.pinactivitycomponent;

import android.content.BroadcastReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o000oOoO extends BroadcastReceiver {
    public static int OooO00o = -1;
    public static String OooO0O0 = "";
    public static boolean OooO0OO = false;
    public static boolean OooO0Oo = false;
    public static boolean OooO0o0 = false;

    public static String OooO00o() {
        return OooO0O0;
    }

    public static int OooO0O0() {
        int i10 = OooO00o;
        if (i10 != -1 || !OooO0OO || !OooO0o0 || !OooO0Oo) {
            return i10;
        }
        OooO00o = 1;
        return 1;
    }
}
