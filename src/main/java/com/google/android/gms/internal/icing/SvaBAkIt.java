package com.google.android.gms.internal.icing;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SvaBAkIt {
    public String aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;
    public final List ivfTYNl = new ArrayList();
    public String osx7Pl0E;
    public boolean zDWsfFRp;

    public SvaBAkIt(String str) {
        this.eszJ2B0a = str;
    }

    public final SvaBAkIt aXYSYCVY(boolean z10) {
        this.eLbhX59K = true;
        return this;
    }

    public final zzs eLbhX59K() {
        String str = this.eszJ2B0a;
        String str2 = this.aXYSYCVY;
        boolean z10 = this.eLbhX59K;
        boolean z11 = this.zDWsfFRp;
        List list = this.ivfTYNl;
        return new zzs(str, str2, z10, 1, z11, null, (zzm[]) list.toArray(new zzm[list.size()]), this.osx7Pl0E, null);
    }

    public final SvaBAkIt eszJ2B0a(String str) {
        this.aXYSYCVY = "blob";
        return this;
    }
}
