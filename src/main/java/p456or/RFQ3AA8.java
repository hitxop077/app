package p456or;

import p211gr.AfGFIA;
import p211gr.Gyx10a;
import p211gr.MCUSO;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.QLaNltKD;
import p211gr.RkdvoZ;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends O5Z56VT6 implements N1vNRFSd {
    public int njNibPNp;
    public XbU7b vo5p9AUA;

    public RFQ3AA8(AfGFIA afGFIA) {
        XbU7b xbU7bWtGiK9b;
        int iKOOHmYh = afGFIA.kOOHmYh();
        if (iKOOHmYh == 0) {
            xbU7bWtGiK9b = Gyx10a.wtGiK9b(afGFIA, false);
        } else if (iKOOHmYh != 1) {
            if (iKOOHmYh != 2) {
                throw new IllegalArgumentException("Unknown tag encountered: " + QLaNltKD.oZ7qYn(afGFIA));
            }
            xbU7bWtGiK9b = Gyx10a.wtGiK9b(afGFIA, false);
        } else {
            xbU7bWtGiK9b = Bv3FS.zDWsfFRp(afGFIA, false);
        }
        this.vo5p9AUA = xbU7bWtGiK9b;
        this.njNibPNp = iKOOHmYh;
    }

    public static RFQ3AA8 zDWsfFRp(Object obj) {
        if (obj == null || (obj instanceof RFQ3AA8)) {
            return (RFQ3AA8) obj;
        }
        if (obj instanceof AfGFIA) {
            return new RFQ3AA8((AfGFIA) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public int dUI84() {
        return this.njNibPNp;
    }

    public XbU7b ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return new MCUSO(false, this.njNibPNp, this.vo5p9AUA);
    }
}
