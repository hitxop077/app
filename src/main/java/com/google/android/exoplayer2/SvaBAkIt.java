package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SvaBAkIt extends SiyNFU {
    public static final NUIvmoc.MY3jR zYD7SXW6 = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.KeEzd6Yp
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return SvaBAkIt.ivfTYNl(bundle);
        }
    };
    public final float gmzPK;
    public final int vo5p9AUA;

    public SvaBAkIt(int i10) {
        t3jmd7k.MY3jR.aXYSYCVY(i10 > 0, "maxStars must be a positive integer");
        this.vo5p9AUA = i10;
        this.gmzPK = -1.0f;
    }

    private static String eLbhX59K(int i10) {
        return Integer.toString(i10, 36);
    }

    public static SvaBAkIt ivfTYNl(Bundle bundle) {
        t3jmd7k.MY3jR.eszJ2B0a(bundle.getInt(eLbhX59K(0), -1) == 2);
        int i10 = bundle.getInt(eLbhX59K(1), 5);
        float f10 = bundle.getFloat(eLbhX59K(2), -1.0f);
        return f10 == -1.0f ? new SvaBAkIt(i10) : new SvaBAkIt(i10, f10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SvaBAkIt)) {
            return false;
        }
        SvaBAkIt svaBAkIt = (SvaBAkIt) obj;
        return this.vo5p9AUA == svaBAkIt.vo5p9AUA && this.gmzPK == svaBAkIt.gmzPK;
    }

    public int hashCode() {
        return com.google.common.base.VVpVRy.aXYSYCVY(Integer.valueOf(this.vo5p9AUA), Float.valueOf(this.gmzPK));
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(eLbhX59K(0), 2);
        bundle.putInt(eLbhX59K(1), this.vo5p9AUA);
        bundle.putFloat(eLbhX59K(2), this.gmzPK);
        return bundle;
    }

    public SvaBAkIt(int i10, float f10) {
        boolean z10 = false;
        t3jmd7k.MY3jR.aXYSYCVY(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        t3jmd7k.MY3jR.aXYSYCVY(z10, "starRating is out of range [0, maxStars]");
        this.vo5p9AUA = i10;
        this.gmzPK = f10;
    }
}
