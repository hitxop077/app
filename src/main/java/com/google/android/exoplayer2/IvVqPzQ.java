package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IvVqPzQ extends SiyNFU {
    public static final NUIvmoc.MY3jR zYD7SXW6 = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.CpUzy
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return IvVqPzQ.ivfTYNl(bundle);
        }
    };
    public final boolean gmzPK;
    public final boolean vo5p9AUA;

    public IvVqPzQ() {
        this.vo5p9AUA = false;
        this.gmzPK = false;
    }

    private static String eLbhX59K(int i10) {
        return Integer.toString(i10, 36);
    }

    public static IvVqPzQ ivfTYNl(Bundle bundle) {
        t3jmd7k.MY3jR.eszJ2B0a(bundle.getInt(eLbhX59K(0), -1) == 0);
        return bundle.getBoolean(eLbhX59K(1), false) ? new IvVqPzQ(bundle.getBoolean(eLbhX59K(2), false)) : new IvVqPzQ();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IvVqPzQ)) {
            return false;
        }
        IvVqPzQ ivVqPzQ = (IvVqPzQ) obj;
        return this.gmzPK == ivVqPzQ.gmzPK && this.vo5p9AUA == ivVqPzQ.vo5p9AUA;
    }

    public int hashCode() {
        return com.google.common.base.VVpVRy.aXYSYCVY(Boolean.valueOf(this.vo5p9AUA), Boolean.valueOf(this.gmzPK));
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(eLbhX59K(0), 0);
        bundle.putBoolean(eLbhX59K(1), this.vo5p9AUA);
        bundle.putBoolean(eLbhX59K(2), this.gmzPK);
        return bundle;
    }

    public IvVqPzQ(boolean z10) {
        this.vo5p9AUA = true;
        this.gmzPK = z10;
    }
}
