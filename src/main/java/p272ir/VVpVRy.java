package p272ir;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.CuakH3s9;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p696wr.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy extends O5Z56VT6 {
    public final AAnYcst gmzPK;
    public final p696wr.AAnYcst njNibPNp;
    public final AliKj1I vo5p9AUA;

    public VVpVRy(AliKj1I aliKj1I) {
        this.njNibPNp = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(0));
        int i10 = 1;
        if (aliKj1I.ceTXybVl(1) instanceof AfGFIA) {
            this.vo5p9AUA = AliKj1I.egsKh(AfGFIA.hOK23P5(aliKj1I.ceTXybVl(1)).sgXstV(true, 16));
            i10 = 2;
        } else {
            this.vo5p9AUA = null;
        }
        this.gmzPK = AAnYcst.egsKh(aliKj1I.ceTXybVl(i10));
    }

    public static VVpVRy ivfTYNl(Object obj) {
        if (obj instanceof VVpVRy) {
            return (VVpVRy) obj;
        }
        if (obj != null) {
            return new VVpVRy(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst dUI84() {
        return new CuakH3s9(this.gmzPK.wtGiK9b(), this.gmzPK.getPadBits());
    }

    public p696wr.AAnYcst qLLw0g() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        AliKj1I aliKj1I = this.vo5p9AUA;
        if (aliKj1I != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(0, aliKj1I));
        }
        w7Cnq5.eszJ2B0a(this.gmzPK);
        return new FjjWA4N(w7Cnq5);
    }

    public SFMiYa[] zDWsfFRp() {
        AliKj1I aliKj1I = this.vo5p9AUA;
        if (aliKj1I == null) {
            return null;
        }
        int size = aliKj1I.size();
        SFMiYa[] sFMiYaArr = new SFMiYa[size];
        for (int i10 = 0; i10 != size; i10++) {
            sFMiYaArr[i10] = SFMiYa.dUI84(this.vo5p9AUA.ceTXybVl(i10));
        }
        return sFMiYaArr;
    }
}
