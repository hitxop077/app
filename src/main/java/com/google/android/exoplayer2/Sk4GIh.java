package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Sk4GIh extends SiyNFU {
    public static final NUIvmoc.MY3jR gmzPK = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.Wl27nX2
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return Sk4GIh.ivfTYNl(bundle);
        }
    };
    public final float vo5p9AUA;

    public Sk4GIh() {
        this.vo5p9AUA = -1.0f;
    }

    private static String eLbhX59K(int i10) {
        return Integer.toString(i10, 36);
    }

    public static Sk4GIh ivfTYNl(Bundle bundle) {
        t3jmd7k.MY3jR.eszJ2B0a(bundle.getInt(eLbhX59K(0), -1) == 1);
        float f10 = bundle.getFloat(eLbhX59K(1), -1.0f);
        return f10 == -1.0f ? new Sk4GIh() : new Sk4GIh(f10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Sk4GIh) && this.vo5p9AUA == ((Sk4GIh) obj).vo5p9AUA;
    }

    public int hashCode() {
        return com.google.common.base.VVpVRy.aXYSYCVY(Float.valueOf(this.vo5p9AUA));
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(eLbhX59K(0), 1);
        bundle.putFloat(eLbhX59K(1), this.vo5p9AUA);
        return bundle;
    }

    public Sk4GIh(float f10) {
        t3jmd7k.MY3jR.aXYSYCVY(f10 >= 0.0f && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.vo5p9AUA = f10;
    }
}
