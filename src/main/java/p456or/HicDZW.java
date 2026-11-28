package p456or;

import p211gr.AfGFIA;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.MCUSO;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;
import p637ur.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends O5Z56VT6 implements N1vNRFSd {
    public XbU7b njNibPNp;

    public HicDZW(Jg4Z0Io9 jg4Z0Io9) {
        this.njNibPNp = jg4Z0Io9;
    }

    public static HicDZW zDWsfFRp(Object obj) {
        if (obj instanceof HicDZW) {
            return (HicDZW) obj;
        }
        if (obj instanceof BcXKTU) {
            return new HicDZW((BcXKTU) obj);
        }
        if (!(obj instanceof AfGFIA)) {
            return new HicDZW(RFQ3AA8.ivfTYNl(obj));
        }
        AfGFIA afGFIA = (AfGFIA) obj;
        return afGFIA.kOOHmYh() == 1 ? new HicDZW(RFQ3AA8.zDWsfFRp(afGFIA, true)) : new HicDZW(Jg4Z0Io9.wtGiK9b(afGFIA, true));
    }

    public RFQ3AA8 dUI84() {
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b instanceof Jg4Z0Io9) {
            return null;
        }
        return RFQ3AA8.ivfTYNl(xbU7b);
    }

    public byte[] ivfTYNl() {
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b instanceof Jg4Z0Io9) {
            return ((Jg4Z0Io9) xbU7b).egsKh();
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        XbU7b xbU7b = this.njNibPNp;
        return xbU7b instanceof Jg4Z0Io9 ? new MCUSO(true, 2, xbU7b) : new MCUSO(true, 1, xbU7b);
    }

    public HicDZW(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
    }
}
