package gvghbx0k;

import com.airbnb.lottie.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Lx1jI implements RFQ3AA8 {
    public final MY3jR aXYSYCVY;
    public final ue0wz.AAnYcst dUI84;
    public final ue0wz.AAnYcst eLbhX59K;
    public final String eszJ2B0a;
    public final ue0wz.AAnYcst ivfTYNl;
    public final ue0wz.AAnYcst oZ7qYn;
    public final ue0wz.AAnYcst osx7Pl0E;
    public final boolean qLLw0g;
    public final ue0wz.AAnYcst rjljd6i;
    public final ue0wz.U080F zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        STAR(1),
        POLYGON(2);

        private final int value;

        MY3jR(int i10) {
            this.value = i10;
        }

        public static MY3jR forValue(int i10) {
            for (MY3jR mY3jR : values()) {
                if (mY3jR.value == i10) {
                    return mY3jR;
                }
            }
            return null;
        }
    }

    public Lx1jI(String str, MY3jR mY3jR, ue0wz.AAnYcst aAnYcst, ue0wz.U080F u080f, ue0wz.AAnYcst aAnYcst2, ue0wz.AAnYcst aAnYcst3, ue0wz.AAnYcst aAnYcst4, ue0wz.AAnYcst aAnYcst5, ue0wz.AAnYcst aAnYcst6, boolean z10, boolean z11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = u080f;
        this.ivfTYNl = aAnYcst2;
        this.osx7Pl0E = aAnYcst3;
        this.dUI84 = aAnYcst4;
        this.oZ7qYn = aAnYcst5;
        this.rjljd6i = aAnYcst6;
        this.zPJpxWz = z10;
        this.qLLw0g = z11;
    }

    public ue0wz.AAnYcst aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public ue0wz.AAnYcst dUI84() {
        return this.eLbhX59K;
    }

    public ue0wz.AAnYcst eLbhX59K() {
        return this.oZ7qYn;
    }

    @Override // gvghbx0k.RFQ3AA8
    public f3xyot.RFQ3AA8 eszJ2B0a(QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW, qj7xas.AAnYcst aAnYcst) {
        return new f3xyot.SFMiYa(qChIE25g, aAnYcst, this);
    }

    public ue0wz.AAnYcst ivfTYNl() {
        return this.dUI84;
    }

    public ue0wz.U080F oZ7qYn() {
        return this.zDWsfFRp;
    }

    public ue0wz.AAnYcst osx7Pl0E() {
        return this.rjljd6i;
    }

    public boolean q1ORKN() {
        return this.qLLw0g;
    }

    public boolean qLLw0g() {
        return this.zPJpxWz;
    }

    public ue0wz.AAnYcst rjljd6i() {
        return this.ivfTYNl;
    }

    public String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public MY3jR zPJpxWz() {
        return this.aXYSYCVY;
    }
}
