package p486pr;

import p211gr.AliKj1I;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.ZQB7k;

/* JADX INFO: loaded from: classes5.dex */
public class U080F extends O5Z56VT6 implements SFMiYa {
    public RFQ3AA8 njNibPNp;
    public HicDZW vo5p9AUA;

    public U080F(AliKj1I aliKj1I) {
        this.vo5p9AUA = null;
        if (!VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).d3penA(3)) {
            throw new IllegalArgumentException("wrong version for PFX PDU");
        }
        this.njNibPNp = RFQ3AA8.dUI84(aliKj1I.ceTXybVl(1));
        if (aliKj1I.size() == 3) {
            this.vo5p9AUA = HicDZW.zDWsfFRp(aliKj1I.ceTXybVl(2));
        }
    }

    public static U080F ivfTYNl(Object obj) {
        if (obj instanceof U080F) {
            return (U080F) obj;
        }
        if (obj != null) {
            return new U080F(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public HicDZW dUI84() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(3L));
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        HicDZW hicDZW = this.vo5p9AUA;
        if (hicDZW != null) {
            w7Cnq5.eszJ2B0a(hicDZW);
        }
        return new ZQB7k(w7Cnq5);
    }

    public RFQ3AA8 zDWsfFRp() {
        return this.njNibPNp;
    }

    public U080F(RFQ3AA8 rfq3aa8, HicDZW hicDZW) {
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = hicDZW;
    }
}
