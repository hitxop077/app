package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.IvVqPzQ;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends RFQ3AA8 {
    public static final MY3jR ivfTYNl = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Bv3FS(String str, int i10) {
        super(str, AAnYcst.eszJ2B0a.eszJ2B0a(), i10, null);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float eLbhX59K(int i10) {
        return i10 == 0 ? 100.0f : 128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long oZ7qYn(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 100.0f) {
            f10 = 100.0f;
        }
        if (f11 < -128.0f) {
            f11 = -128.0f;
        }
        if (f11 > 128.0f) {
            f11 = 128.0f;
        }
        float f13 = (f10 + 16.0f) / 116.0f;
        float f14 = (f11 * 0.002f) + f13;
        float f15 = f14 > 0.20689656f ? f14 * f14 * f14 : (f14 - 0.13793103f) * 0.12841855f;
        float f16 = f13 > 0.20689656f ? f13 * f13 * f13 : (f13 - 0.13793103f) * 0.12841855f;
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        return (((long) Float.floatToRawIntBits(f16 * lx1jI.eLbhX59K()[1])) & 4294967295L) | (((long) Float.floatToRawIntBits(f15 * lx1jI.eLbhX59K()[0])) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float rjljd6i(float f10, float f11, float f12) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 100.0f) {
            f10 = 100.0f;
        }
        if (f12 < -128.0f) {
            f12 = -128.0f;
        }
        if (f12 > 128.0f) {
            f12 = 128.0f;
        }
        float f13 = ((f10 + 16.0f) / 116.0f) - (f12 * 0.005f);
        return (f13 > 0.20689656f ? f13 * f13 * f13 : 0.12841855f * (f13 - 0.13793103f)) * Lx1jI.eszJ2B0a.eLbhX59K()[2];
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float zDWsfFRp(int i10) {
        return i10 == 0 ? 0.0f : -128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long zPJpxWz(float f10, float f11, float f12, float f13, RFQ3AA8 rfq3aa8) {
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        float f14 = f10 / lx1jI.eLbhX59K()[0];
        float f15 = f11 / lx1jI.eLbhX59K()[1];
        float f16 = f12 / lx1jI.eLbhX59K()[2];
        float fCbrt = f14 > 0.008856452f ? (float) Math.cbrt(f14) : (f14 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f15 > 0.008856452f ? (float) Math.cbrt(f15) : (f15 * 7.787037f) + 0.13793103f;
        float f17 = (116.0f * fCbrt2) - 16.0f;
        float f18 = (fCbrt - fCbrt2) * 500.0f;
        float fCbrt3 = (fCbrt2 - (f16 > 0.008856452f ? (float) Math.cbrt(f16) : (f16 * 7.787037f) + 0.13793103f)) * 200.0f;
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 100.0f) {
            f17 = 100.0f;
        }
        if (f18 < -128.0f) {
            f18 = -128.0f;
        }
        if (f18 > 128.0f) {
            f18 = 128.0f;
        }
        if (fCbrt3 < -128.0f) {
            fCbrt3 = -128.0f;
        }
        return IvVqPzQ.eszJ2B0a(f17, f18, fCbrt3 <= 128.0f ? fCbrt3 : 128.0f, f13, rfq3aa8);
    }
}
