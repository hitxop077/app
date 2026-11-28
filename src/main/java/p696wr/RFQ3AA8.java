package p696wr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.MCUSO;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends O5Z56VT6 implements N1vNRFSd {
    public XbU7b njNibPNp;
    public RkdvoZ vo5p9AUA;

    public RFQ3AA8(LksRT6 lksRT6) {
        this.njNibPNp = lksRT6;
        this.vo5p9AUA = lksRT6.toASN1Primitive();
    }

    public static RFQ3AA8 zDWsfFRp(Object obj) {
        if (obj == null || (obj instanceof RFQ3AA8)) {
            return (RFQ3AA8) obj;
        }
        if (obj instanceof Kuh1mAB7) {
            return new RFQ3AA8(Kuh1mAB7.dUI84(obj));
        }
        if (obj instanceof LksRT6) {
            return new RFQ3AA8((LksRT6) obj);
        }
        if (obj instanceof AfGFIA) {
            return new RFQ3AA8(Kuh1mAB7.ivfTYNl((AfGFIA) obj, false));
        }
        if (obj instanceof AliKj1I) {
            return new RFQ3AA8(LksRT6.dUI84(obj));
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public XbU7b ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.vo5p9AUA;
    }

    public RFQ3AA8(Kuh1mAB7 kuh1mAB7) {
        this.njNibPNp = kuh1mAB7;
        this.vo5p9AUA = new MCUSO(false, 0, kuh1mAB7);
    }
}
