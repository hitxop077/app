package net.one97.paytm.home.threePWebView;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public int aXYSYCVY;
    public int eszJ2B0a;

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int dUI84(int i10) {
        int i11 = this.eszJ2B0a;
        if (i11 <= 0) {
            return 0;
        }
        if (i10 <= 0) {
            if (i10 < 0) {
                return 0;
            }
            int i12 = this.aXYSYCVY;
            if (i12 == 0 || i12 == i11) {
                return i12;
            }
            if (i12 * 2 < i11) {
                return 0;
            }
        }
        return i11;
    }

    public final int eLbhX59K(int i10, int i11) {
        int i12 = this.eszJ2B0a;
        if (i12 <= 0) {
            return 0;
        }
        if (i11 <= 0 && i10 <= 0) {
            this.aXYSYCVY = 0;
            return 0;
        }
        int iCoerceIn = RangesKt.coerceIn(this.aXYSYCVY + i10, 0, i12);
        this.aXYSYCVY = iCoerceIn;
        return iCoerceIn;
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final void ivfTYNl(int i10) {
        this.eszJ2B0a = i10;
    }

    public final int osx7Pl0E(int i10) {
        int i11 = this.eszJ2B0a;
        int iCoerceIn = i11 > 0 ? RangesKt.coerceIn(i10, 0, i11) : 0;
        this.aXYSYCVY = iCoerceIn;
        return iCoerceIn;
    }

    public final int zDWsfFRp() {
        this.aXYSYCVY = 0;
        return 0;
    }
}
