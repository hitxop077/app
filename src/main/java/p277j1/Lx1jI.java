package p277j1;

import com.google.zxing.XbU7b;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Lx1jI {
    public static final Lx1jI[] rjljd6i;
    public static Lx1jI[] zPJpxWz;
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    static {
        Lx1jI[] lx1jIArr = {new Lx1jI(false, 3, 5, 8, 8, 1), new Lx1jI(false, 5, 7, 10, 10, 1), new Lx1jI(true, 5, 7, 16, 6, 1), new Lx1jI(false, 8, 10, 12, 12, 1), new Lx1jI(true, 10, 11, 14, 6, 2), new Lx1jI(false, 12, 12, 14, 14, 1), new Lx1jI(true, 16, 14, 24, 10, 1), new Lx1jI(false, 18, 14, 16, 16, 1), new Lx1jI(false, 22, 18, 18, 18, 1), new Lx1jI(true, 22, 18, 16, 10, 2), new Lx1jI(false, 30, 20, 20, 20, 1), new Lx1jI(true, 32, 24, 16, 14, 2), new Lx1jI(false, 36, 24, 22, 22, 1), new Lx1jI(false, 44, 28, 24, 24, 1), new Lx1jI(true, 49, 28, 22, 14, 2), new Lx1jI(false, 62, 36, 14, 14, 4), new Lx1jI(false, 86, 42, 16, 16, 4), new Lx1jI(false, 114, 48, 18, 18, 4), new Lx1jI(false, 144, 56, 20, 20, 4), new Lx1jI(false, 174, 68, 22, 22, 4), new Lx1jI(false, 204, 84, 24, 24, 4, 102, 42), new Lx1jI(false, 280, 112, 14, 14, 16, BR.viewModel, 56), new Lx1jI(false, 368, 144, 16, 16, 16, 92, 36), new Lx1jI(false, JourneyWidgetV2.MESSAGE_KEY_TIMER, 192, 18, 18, 16, 114, 48), new Lx1jI(false, 576, 224, 20, 20, 16, 144, 56), new Lx1jI(false, 696, 272, 22, 22, 16, 174, 68), new Lx1jI(false, 816, 336, 24, 24, 16, 136, 56), new Lx1jI(false, 1050, 408, 18, 18, 36, 175, 68), new Lx1jI(false, 1304, 496, 20, 20, 36, SFConstants.STATIC_COMBO_48_RATIO_WIDTH, 62), new LNd998w()};
        rjljd6i = lx1jIArr;
        zPJpxWz = lx1jIArr;
    }

    public Lx1jI(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this(z10, i10, i11, i12, i13, i14, i10, i11);
    }

    public static Lx1jI q1ORKN(int i10, Bv3FS bv3FS, XbU7b xbU7b, XbU7b xbU7b2, boolean z10) {
        for (Lx1jI lx1jI : zPJpxWz) {
            if (!(bv3FS == Bv3FS.FORCE_SQUARE && lx1jI.eszJ2B0a) && ((bv3FS != Bv3FS.FORCE_RECTANGLE || lx1jI.eszJ2B0a) && i10 <= lx1jI.aXYSYCVY)) {
                return lx1jI;
            }
        }
        if (z10) {
            throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i10)));
        }
        return null;
    }

    public int aXYSYCVY(int i10) {
        return this.dUI84;
    }

    public final int dUI84() {
        return qLLw0g() * this.ivfTYNl;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int ivfTYNl() {
        int i10 = this.osx7Pl0E;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 4) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i11;
    }

    public final int oZ7qYn() {
        return ivfTYNl() * this.zDWsfFRp;
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY / this.dUI84;
    }

    public final int qLLw0g() {
        int i10 = this.osx7Pl0E;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final int rjljd6i() {
        return dUI84() + (qLLw0g() << 1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.eszJ2B0a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.zDWsfFRp);
        sb2.append('x');
        sb2.append(this.ivfTYNl);
        sb2.append(", symbol size ");
        sb2.append(zPJpxWz());
        sb2.append('x');
        sb2.append(rjljd6i());
        sb2.append(", symbol data size ");
        sb2.append(oZ7qYn());
        sb2.append('x');
        sb2.append(dUI84());
        sb2.append(", codewords ");
        sb2.append(this.aXYSYCVY);
        sb2.append('+');
        sb2.append(this.eLbhX59K);
        return sb2.toString();
    }

    public final int zDWsfFRp(int i10) {
        return this.oZ7qYn;
    }

    public final int zPJpxWz() {
        return oZ7qYn() + (ivfTYNl() << 1);
    }

    public Lx1jI(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = i13;
        this.osx7Pl0E = i14;
        this.dUI84 = i15;
        this.oZ7qYn = i16;
    }
}
