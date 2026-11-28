package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.IvVqPzQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn extends RFQ3AA8 {
    public IMpOqqn(String str, int i10) {
        super(str, AAnYcst.eszJ2B0a.eLbhX59K(), i10, null);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float eLbhX59K(int i10) {
        return 2.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long oZ7qYn(float f10, float f11, float f12) {
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11 <= 2.0f ? f11 : 2.0f)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float rjljd6i(float f10, float f11, float f12) {
        if (f12 < -2.0f) {
            f12 = -2.0f;
        }
        if (f12 > 2.0f) {
            return 2.0f;
        }
        return f12;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public float zDWsfFRp(int i10) {
        return -2.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.RFQ3AA8
    public long zPJpxWz(float f10, float f11, float f12, float f13, RFQ3AA8 rfq3aa8) {
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        if (f11 > 2.0f) {
            f11 = 2.0f;
        }
        if (f12 < -2.0f) {
            f12 = -2.0f;
        }
        return IvVqPzQ.eszJ2B0a(f10, f11, f12 <= 2.0f ? f12 : 2.0f, f13, rfq3aa8);
    }
}
