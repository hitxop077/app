package p696wr;

import java.util.Enumeration;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class EY5bX extends O5Z56VT6 {
    public RkdvoZ[] njNibPNp;
    public RkdvoZ[] vo5p9AUA;

    public EY5bX(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(enumerationD3penA.nextElement());
            int iKOOHmYh = afGFIAHOK23P5.kOOHmYh();
            if (iKOOHmYh == 0) {
                this.njNibPNp = ivfTYNl(AliKj1I.fk0tr(afGFIAHOK23P5, false));
            } else {
                if (iKOOHmYh != 1) {
                    throw new IllegalArgumentException("Unknown tag encountered: " + afGFIAHOK23P5.kOOHmYh());
                }
                this.vo5p9AUA = ivfTYNl(AliKj1I.fk0tr(afGFIAHOK23P5, false));
            }
        }
    }

    public static EY5bX qLLw0g(Object obj) {
        if (obj instanceof EY5bX) {
            return (EY5bX) obj;
        }
        if (obj != null) {
            return new EY5bX(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static RkdvoZ[] zDWsfFRp(RkdvoZ[] rkdvoZArr) {
        if (rkdvoZArr == null) {
            return null;
        }
        int length = rkdvoZArr.length;
        RkdvoZ[] rkdvoZArr2 = new RkdvoZ[length];
        System.arraycopy(rkdvoZArr, 0, rkdvoZArr2, 0, length);
        return rkdvoZArr2;
    }

    public RkdvoZ[] dUI84() {
        return zDWsfFRp(this.vo5p9AUA);
    }

    public final RkdvoZ[] ivfTYNl(AliKj1I aliKj1I) {
        int size = aliKj1I.size();
        RkdvoZ[] rkdvoZArr = new RkdvoZ[size];
        for (int i10 = 0; i10 != size; i10++) {
            rkdvoZArr[i10] = RkdvoZ.ivfTYNl(aliKj1I.ceTXybVl(i10));
        }
        return rkdvoZArr;
    }

    public RkdvoZ[] q1ORKN() {
        return zDWsfFRp(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        if (this.njNibPNp != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 0, new FjjWA4N(this.njNibPNp)));
        }
        if (this.vo5p9AUA != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(false, 1, new FjjWA4N(this.vo5p9AUA)));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
