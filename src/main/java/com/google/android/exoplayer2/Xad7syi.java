package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Xad7syi implements NUIvmoc {
    public final int gmzPK;
    public final float njNibPNp;
    public final float vo5p9AUA;
    public static final Xad7syi zYD7SXW6 = new Xad7syi(1.0f);
    public static final NUIvmoc.MY3jR xINpNt2d = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.S104V
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return Xad7syi.eszJ2B0a(bundle);
        }
    };

    public Xad7syi(float f10) {
        this(f10, 1.0f);
    }

    private static String eLbhX59K(int i10) {
        return Integer.toString(i10, 36);
    }

    public static /* synthetic */ Xad7syi eszJ2B0a(Bundle bundle) {
        return new Xad7syi(bundle.getFloat(eLbhX59K(0), 1.0f), bundle.getFloat(eLbhX59K(1), 1.0f));
    }

    public long aXYSYCVY(long j10) {
        return j10 * ((long) this.gmzPK);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Xad7syi.class == obj.getClass()) {
            Xad7syi xad7syi = (Xad7syi) obj;
            if (this.njNibPNp == xad7syi.njNibPNp && this.vo5p9AUA == xad7syi.vo5p9AUA) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.njNibPNp)) * 31) + Float.floatToRawIntBits(this.vo5p9AUA);
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(eLbhX59K(0), this.njNibPNp);
        bundle.putFloat(eLbhX59K(1), this.vo5p9AUA);
        return bundle;
    }

    public String toString() {
        return t3jmd7k.YcaGN.mK94T("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.njNibPNp), Float.valueOf(this.vo5p9AUA));
    }

    public Xad7syi zDWsfFRp(float f10) {
        return new Xad7syi(f10, this.vo5p9AUA);
    }

    public Xad7syi(float f10, float f11) {
        t3jmd7k.MY3jR.eszJ2B0a(f10 > 0.0f);
        t3jmd7k.MY3jR.eszJ2B0a(f11 > 0.0f);
        this.njNibPNp = f10;
        this.vo5p9AUA = f11;
        this.gmzPK = Math.round(f10 * 1000.0f);
    }
}
