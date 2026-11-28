package p272ir;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p486pr.XbU7b;
import p696wr.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends O5Z56VT6 {
    public final XbU7b njNibPNp;
    public final SFMiYa[] vo5p9AUA;

    public RFQ3AA8(AliKj1I aliKj1I) {
        int i10 = 0;
        this.njNibPNp = XbU7b.dUI84(aliKj1I.ceTXybVl(0));
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(aliKj1I.ceTXybVl(1));
        this.vo5p9AUA = new SFMiYa[aliKj1IEgsKh.size()];
        while (true) {
            SFMiYa[] sFMiYaArr = this.vo5p9AUA;
            if (i10 == sFMiYaArr.length) {
                return;
            }
            sFMiYaArr[i10] = SFMiYa.dUI84(aliKj1IEgsKh.ceTXybVl(i10));
            i10++;
        }
    }

    public static RFQ3AA8 dUI84(Object obj) {
        if (obj instanceof RFQ3AA8) {
            return (RFQ3AA8) obj;
        }
        if (obj != null) {
            return new RFQ3AA8(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public XbU7b ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(new FjjWA4N(this.vo5p9AUA));
        return new FjjWA4N(w7Cnq5);
    }

    public SFMiYa[] zDWsfFRp() {
        SFMiYa[] sFMiYaArr = this.vo5p9AUA;
        SFMiYa[] sFMiYaArr2 = new SFMiYa[sFMiYaArr.length];
        System.arraycopy(sFMiYaArr, 0, sFMiYaArr2, 0, sFMiYaArr.length);
        return sFMiYaArr2;
    }

    public RFQ3AA8(XbU7b xbU7b, SFMiYa[] sFMiYaArr) {
        this.njNibPNp = xbU7b;
        SFMiYa[] sFMiYaArr2 = new SFMiYa[sFMiYaArr.length];
        this.vo5p9AUA = sFMiYaArr2;
        System.arraycopy(sFMiYaArr, 0, sFMiYaArr2, 0, sFMiYaArr.length);
    }
}
