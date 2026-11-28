package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O0DWnU {
    public final JQAVH eszJ2B0a;

    public O0DWnU(zzk zzkVar) {
        this.eszJ2B0a = new JQAVH(zzkVar.q1ORKN(), zzkVar.qLLw0g());
    }

    public final XR9Xco eszJ2B0a(int i10) {
        if (i10 == 1) {
            return this.eszJ2B0a;
        }
        throw new IllegalArgumentException(String.format("Unknown ticker type: %d. Use one of the values defined at ParcelableTicks.TickerType", 0));
    }

    public final String toString() {
        return "TickerFactory";
    }
}
