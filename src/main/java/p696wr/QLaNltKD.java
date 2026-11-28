package p696wr;

import java.util.Enumeration;
import java.util.NoSuchElementException;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.Bv3FS;
import p211gr.FjjWA4N;
import p211gr.I1KGSb0S;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class QLaNltKD extends O5Z56VT6 {
    public AliKj1I fdmP9GD;
    public p637ur.RFQ3AA8 gmzPK;
    public VI3TfJlk njNibPNp;
    public p696wr.AAnYcst vo5p9AUA;
    public XR9Xco vskcqLTQ;
    public FsJiNjAN xINpNt2d;
    public FsJiNjAN zYD7SXW6;

    public static class AAnYcst extends O5Z56VT6 {
        public AliKj1I njNibPNp;
        public XR9Xco vo5p9AUA;

        public AAnYcst(AliKj1I aliKj1I) {
            if (aliKj1I.size() >= 2 && aliKj1I.size() <= 3) {
                this.njNibPNp = aliKj1I;
                return;
            }
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }

        public static AAnYcst ivfTYNl(Object obj) {
            if (obj instanceof AAnYcst) {
                return (AAnYcst) obj;
            }
            if (obj != null) {
                return new AAnYcst(AliKj1I.egsKh(obj));
            }
            return null;
        }

        public FsJiNjAN dUI84() {
            return FsJiNjAN.ivfTYNl(this.njNibPNp.ceTXybVl(1));
        }

        public boolean q1ORKN() {
            return this.njNibPNp.size() == 3;
        }

        public VI3TfJlk qLLw0g() {
            return VI3TfJlk.fk0tr(this.njNibPNp.ceTXybVl(0));
        }

        @Override // p211gr.O5Z56VT6, p211gr.XbU7b
        public RkdvoZ toASN1Primitive() {
            return this.njNibPNp;
        }

        public XR9Xco zDWsfFRp() {
            if (this.vo5p9AUA == null && this.njNibPNp.size() == 3) {
                this.vo5p9AUA = XR9Xco.dUI84(this.njNibPNp.ceTXybVl(2));
            }
            return this.vo5p9AUA;
        }
    }

    public static class LNd998w implements Enumeration {
        public final Enumeration eszJ2B0a;

        public LNd998w(Enumeration enumeration) {
            this.eszJ2B0a = enumeration;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.eszJ2B0a.hasMoreElements();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return AAnYcst.ivfTYNl(this.eszJ2B0a.nextElement());
        }
    }

    public static class RFQ3AA8 implements Enumeration {
        public RFQ3AA8() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            throw new NoSuchElementException("Empty Enumeration");
        }
    }

    public QLaNltKD(AliKj1I aliKj1I) {
        if (aliKj1I.size() < 3 || aliKj1I.size() > 7) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        int i10 = 0;
        if (aliKj1I.ceTXybVl(0) instanceof VI3TfJlk) {
            this.njNibPNp = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0));
            i10 = 1;
        } else {
            this.njNibPNp = null;
        }
        this.vo5p9AUA = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(i10));
        this.gmzPK = p637ur.RFQ3AA8.ivfTYNl(aliKj1I.ceTXybVl(i10 + 1));
        int i11 = i10 + 3;
        this.zYD7SXW6 = FsJiNjAN.ivfTYNl(aliKj1I.ceTXybVl(i10 + 2));
        if (i11 < aliKj1I.size() && ((aliKj1I.ceTXybVl(i11) instanceof I1KGSb0S) || (aliKj1I.ceTXybVl(i11) instanceof Bv3FS) || (aliKj1I.ceTXybVl(i11) instanceof FsJiNjAN))) {
            this.xINpNt2d = FsJiNjAN.ivfTYNl(aliKj1I.ceTXybVl(i11));
            i11 = i10 + 4;
        }
        if (i11 < aliKj1I.size() && !(aliKj1I.ceTXybVl(i11) instanceof AfGFIA)) {
            this.fdmP9GD = AliKj1I.egsKh(aliKj1I.ceTXybVl(i11));
            i11++;
        }
        if (i11 >= aliKj1I.size() || !(aliKj1I.ceTXybVl(i11) instanceof AfGFIA)) {
            return;
        }
        this.vskcqLTQ = XR9Xco.dUI84(AliKj1I.fk0tr((AfGFIA) aliKj1I.ceTXybVl(i11), true));
    }

    public static QLaNltKD ivfTYNl(Object obj) {
        if (obj instanceof QLaNltKD) {
            return (QLaNltKD) obj;
        }
        if (obj != null) {
            return new QLaNltKD(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public p637ur.RFQ3AA8 dUI84() {
        return this.gmzPK;
    }

    public FsJiNjAN mTWLV() {
        return this.zYD7SXW6;
    }

    public Enumeration q1ORKN() {
        AliKj1I aliKj1I = this.fdmP9GD;
        return aliKj1I == null ? new RFQ3AA8() : new LNd998w(aliKj1I.d3penA());
    }

    public FsJiNjAN qLLw0g() {
        return this.xINpNt2d;
    }

    public int sMxPLer() {
        VI3TfJlk vI3TfJlk = this.njNibPNp;
        if (vI3TfJlk == null) {
            return 1;
        }
        return vI3TfJlk.aNB31q() + 1;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(7);
        VI3TfJlk vI3TfJlk = this.njNibPNp;
        if (vI3TfJlk != null) {
            w7Cnq5.eszJ2B0a(vI3TfJlk);
        }
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        FsJiNjAN fsJiNjAN = this.xINpNt2d;
        if (fsJiNjAN != null) {
            w7Cnq5.eszJ2B0a(fsJiNjAN);
        }
        AliKj1I aliKj1I = this.fdmP9GD;
        if (aliKj1I != null) {
            w7Cnq5.eszJ2B0a(aliKj1I);
        }
        XR9Xco xR9Xco = this.vskcqLTQ;
        if (xR9Xco != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(0, xR9Xco));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public p696wr.AAnYcst yxejkub() {
        return this.vo5p9AUA;
    }

    public XR9Xco zDWsfFRp() {
        return this.vskcqLTQ;
    }
}
