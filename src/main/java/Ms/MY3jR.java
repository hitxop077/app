package Ms;

import easypay.manager.Constants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public AAnYcst eszJ2B0a;
    public final int ivfTYNl;
    public final W7Cnq5 jAM6dcNA;
    public final int mTWLV;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final int rJCQt16;
    public final int rjljd6i;
    public final int uTIfLNK0;
    public final int uYRSwDm;
    public final int yxejkub;
    public final int zDWsfFRp;
    public final int zPJpxWz;

    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    public MY3jR(int i10, boolean z10) {
        int i11;
        W7Cnq5 aAnYcst;
        this.aXYSYCVY = i10;
        if (i10 != 2) {
            if (i10 == 3) {
                this.osx7Pl0E = 2;
            } else {
                if (i10 != 4) {
                    throw new IllegalArgumentException("K: " + i10 + " is not supported for Crystals Kyber");
                }
                this.osx7Pl0E = 2;
                this.zDWsfFRp = Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
                i11 = i10 * SDKConstants.REQUEST_CODE_UPI_ONBOARDING;
            }
            this.ivfTYNl = i11;
            this.rJCQt16 = 32;
            int i12 = i10 * 384;
            this.eLbhX59K = i12;
            int i13 = i12 + 32;
            this.dUI84 = i13;
            this.oZ7qYn = i12;
            int i14 = this.ivfTYNl + this.zDWsfFRp;
            this.rjljd6i = i14;
            this.zPJpxWz = i13;
            int i15 = i12 + i13 + 64;
            this.qLLw0g = i15;
            this.q1ORKN = i14;
            this.uTIfLNK0 = 32;
            this.uYRSwDm = i15;
            this.yxejkub = i13;
            this.mTWLV = i14;
            if (z10) {
                aAnYcst = new W7Cnq5.MY3jR();
            } else {
                aAnYcst = new W7Cnq5.AAnYcst();
            }
            this.jAM6dcNA = aAnYcst;
            this.eszJ2B0a = new AAnYcst(this);
        }
        this.osx7Pl0E = 3;
        this.zDWsfFRp = 128;
        i11 = i10 * 320;
        this.ivfTYNl = i11;
        this.rJCQt16 = 32;
        int i16 = i10 * 384;
        this.eLbhX59K = i16;
        int i17 = i16 + 32;
        this.dUI84 = i17;
        this.oZ7qYn = i16;
        int i18 = this.ivfTYNl + this.zDWsfFRp;
        this.rjljd6i = i18;
        this.zPJpxWz = i17;
        int i19 = i16 + i17 + 64;
        this.qLLw0g = i19;
        this.q1ORKN = i18;
        this.uTIfLNK0 = 32;
        this.uYRSwDm = i19;
        this.yxejkub = i17;
        this.mTWLV = i18;
        if (z10) {
            aAnYcst = new W7Cnq5.MY3jR();
        } else {
            aAnYcst = new W7Cnq5.AAnYcst();
        }
        this.jAM6dcNA = aAnYcst;
        this.eszJ2B0a = new AAnYcst(this);
    }

    public int aXYSYCVY() {
        return this.rjljd6i;
    }

    public int dUI84() {
        return this.eLbhX59K;
    }

    public int eLbhX59K() {
        return this.dUI84;
    }

    public int eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public int oZ7qYn() {
        return this.ivfTYNl;
    }

    public int osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public int rjljd6i() {
        return this.zPJpxWz;
    }

    public int zDWsfFRp() {
        return this.oZ7qYn;
    }

    public W7Cnq5 zPJpxWz() {
        return this.jAM6dcNA;
    }
}
