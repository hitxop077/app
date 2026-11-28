package p696wr;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p637ur.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends O5Z56VT6 {
    public AAnYcst gmzPK;
    public AliKj1I njNibPNp;
    public YcaGN vo5p9AUA;
    public AAnYcst zYD7SXW6;

    public SFMiYa(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
        if (aliKj1I.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for a certificate");
        }
        this.vo5p9AUA = YcaGN.dUI84(aliKj1I.ceTXybVl(0));
        this.gmzPK = AAnYcst.dUI84(aliKj1I.ceTXybVl(1));
        this.zYD7SXW6 = AAnYcst.egsKh(aliKj1I.ceTXybVl(2));
    }

    public static SFMiYa dUI84(Object obj) {
        if (obj instanceof SFMiYa) {
            return (SFMiYa) obj;
        }
        if (obj != null) {
            return new SFMiYa(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static SFMiYa ivfTYNl(AfGFIA afGFIA, boolean z10) {
        return dUI84(AliKj1I.fk0tr(afGFIA, z10));
    }

    public RFQ3AA8 c1pvtY() {
        return this.vo5p9AUA.c1pvtY();
    }

    public O0DWnU eImdmIyv() {
        return this.vo5p9AUA.eImdmIyv();
    }

    public AAnYcst mTWLV() {
        return this.gmzPK;
    }

    public YcaGN nyeBEo() {
        return this.vo5p9AUA;
    }

    public VI3TfJlk q1ORKN() {
        return this.vo5p9AUA.yxejkub();
    }

    public RFQ3AA8 qLLw0g() {
        return this.vo5p9AUA.qLLw0g();
    }

    public FsJiNjAN sMxPLer() {
        return this.vo5p9AUA.sMxPLer();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public int wtGiK9b() {
        return this.vo5p9AUA.wtGiK9b();
    }

    public AAnYcst yxejkub() {
        return this.zYD7SXW6;
    }

    public FsJiNjAN zDWsfFRp() {
        return this.vo5p9AUA.zDWsfFRp();
    }
}
