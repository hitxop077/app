package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 implements NUIvmoc {
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public static final LksRT6 zYD7SXW6 = new LksRT6(0, 0, 0);
    public static final NUIvmoc.MY3jR xINpNt2d = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.H8UuVVi
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return LksRT6.eszJ2B0a(bundle);
        }
    };

    public LksRT6(int i10, int i11, int i12) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
    }

    private static String aXYSYCVY(int i10) {
        return Integer.toString(i10, 36);
    }

    public static /* synthetic */ LksRT6 eszJ2B0a(Bundle bundle) {
        return new LksRT6(bundle.getInt(aXYSYCVY(0), 0), bundle.getInt(aXYSYCVY(1), 0), bundle.getInt(aXYSYCVY(2), 0));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return this.njNibPNp == lksRT6.njNibPNp && this.vo5p9AUA == lksRT6.vo5p9AUA && this.gmzPK == lksRT6.gmzPK;
    }

    public int hashCode() {
        return ((((527 + this.njNibPNp) * 31) + this.vo5p9AUA) * 31) + this.gmzPK;
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(aXYSYCVY(0), this.njNibPNp);
        bundle.putInt(aXYSYCVY(1), this.vo5p9AUA);
        bundle.putInt(aXYSYCVY(2), this.gmzPK);
        return bundle;
    }
}
