package gvghbx0k;

import com.airbnb.lottie.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AXWzg4r implements RFQ3AA8 {
    public final MY3jR aXYSYCVY;
    public final ue0wz.AAnYcst eLbhX59K;
    public final String eszJ2B0a;
    public final ue0wz.AAnYcst ivfTYNl;
    public final boolean osx7Pl0E;
    public final ue0wz.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static MY3jR forId(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public AXWzg4r(String str, MY3jR mY3jR, ue0wz.AAnYcst aAnYcst, ue0wz.AAnYcst aAnYcst2, ue0wz.AAnYcst aAnYcst3, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = aAnYcst2;
        this.ivfTYNl = aAnYcst3;
        this.osx7Pl0E = z10;
    }

    public ue0wz.AAnYcst aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public boolean dUI84() {
        return this.osx7Pl0E;
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // gvghbx0k.RFQ3AA8
    public f3xyot.RFQ3AA8 eszJ2B0a(QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW, qj7xas.AAnYcst aAnYcst) {
        return new f3xyot.JmXmcSi(aAnYcst, this);
    }

    public ue0wz.AAnYcst ivfTYNl() {
        return this.eLbhX59K;
    }

    public MY3jR osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "Trim Path: {start: " + this.eLbhX59K + ", end: " + this.zDWsfFRp + ", offset: " + this.ivfTYNl + "}";
    }

    public ue0wz.AAnYcst zDWsfFRp() {
        return this.ivfTYNl;
    }
}
