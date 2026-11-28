package Hs;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy extends O5Z56VT6 {
    public final int gmzPK;
    public final p211gr.VI3TfJlk njNibPNp;
    public final int vo5p9AUA;
    public final p696wr.AAnYcst zYD7SXW6;

    public VVpVRy(int i10, int i11, p696wr.AAnYcst aAnYcst) {
        this.njNibPNp = new p211gr.VI3TfJlk(0L);
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = aAnYcst;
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

    public int dUI84() {
        return this.gmzPK;
    }

    public p696wr.AAnYcst qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.vo5p9AUA));
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.gmzPK));
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        return new FjjWA4N(w7Cnq5);
    }

    public int zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public VVpVRy(AliKj1I aliKj1I) {
        this.njNibPNp = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0));
        this.vo5p9AUA = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(1)).aNB31q();
        this.gmzPK = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(2)).aNB31q();
        this.zYD7SXW6 = p696wr.AAnYcst.dUI84(aliKj1I.ceTXybVl(3));
    }
}
