package androidx.camera.core.impl;

import android.util.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w extends LzHtV {
    public final UjGBKKw aXYSYCVY;
    public boolean eLbhX59K;
    public final GMtmhHQ ivfTYNl;
    public androidx.lifecycle.ZKBAd osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements nuw20tz.RNKsLmd {
        public MY3jR() {
        }

        @Override // nuw20tz.RNKsLmd
        public Range aXYSYCVY() {
            return new Range(0, 0);
        }

        @Override // nuw20tz.RNKsLmd
        public boolean eszJ2B0a() {
            return false;
        }
    }

    public LNd998w(UjGBKKw ujGBKKw, GMtmhHQ gMtmhHQ) {
        super(ujGBKKw);
        this.eLbhX59K = false;
        this.zDWsfFRp = false;
        this.osx7Pl0E = null;
        this.aXYSYCVY = ujGBKKw;
        this.ivfTYNl = gMtmhHQ;
        gMtmhHQ.ceTXybVl(null);
        egsKh(gMtmhHQ.nyeBEo());
        z3luKc(gMtmhHQ.akPTh9t());
    }

    public static float fk0tr(float f10, float f11, float f12) {
        if (f10 == 1.0f) {
            return f12;
        }
        if (f10 == 0.0f) {
            return f11;
        }
        double d10 = 1.0f / f11;
        return (float) znp7wap.MY3jR.eszJ2B0a(1.0d / (d10 + ((((double) (1.0f / f12)) - d10) * ((double) f10))), f11, f12);
    }

    public static float jdF33N(float f10, float f11, float f12) {
        if (f12 == f11) {
            return 0.0f;
        }
        if (f10 == f12) {
            return 1.0f;
        }
        if (f10 == f11) {
            return 0.0f;
        }
        float f13 = 1.0f / f11;
        return ((1.0f / f10) - f13) / ((1.0f / f12) - f13);
    }

    @Override // androidx.camera.core.impl.LzHtV, androidx.camera.core.impl.UjGBKKw
    public boolean bsO5Vo() {
        return super.bsO5Vo();
    }

    @Override // androidx.camera.core.impl.LzHtV, androidx.camera.core.impl.UjGBKKw
    public UjGBKKw c1pvtY() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.LzHtV, nuw20tz.AXWzg4r
    public nuw20tz.RNKsLmd eImdmIyv() {
        return !irvr1b.XR9Xco.aXYSYCVY(null, 7) ? new MY3jR() : this.aXYSYCVY.eImdmIyv();
    }

    public void egsKh(boolean z10) {
        this.eLbhX59K = z10;
    }

    public SiyNFU gA0EO() {
        return null;
    }

    @Override // androidx.camera.core.impl.LzHtV, nuw20tz.AXWzg4r
    public androidx.lifecycle.ZKBAd sMxPLer() {
        return !irvr1b.XR9Xco.aXYSYCVY(null, 6) ? new androidx.lifecycle.AfGFIA(0) : this.aXYSYCVY.sMxPLer();
    }

    @Override // androidx.camera.core.impl.LzHtV, nuw20tz.AXWzg4r
    public androidx.lifecycle.ZKBAd uYRSwDm() {
        return !irvr1b.XR9Xco.aXYSYCVY(null, 0) ? new androidx.lifecycle.AfGFIA(o6e1e5.GU39Hcg.ivfTYNl(1.0f, 1.0f, 1.0f, 0.0f)) : this.aXYSYCVY.uYRSwDm();
    }

    public GMtmhHQ wtGiK9b() {
        return this.ivfTYNl;
    }

    public void z3luKc(boolean z10) {
        this.zDWsfFRp = z10;
    }
}
