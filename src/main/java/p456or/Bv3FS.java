package p456or;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.GU39Hcg;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p696wr.VVpVRy;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends O5Z56VT6 {
    public p211gr.Bv3FS njNibPNp;
    public VVpVRy vo5p9AUA;

    public Bv3FS(AliKj1I aliKj1I) {
        this.njNibPNp = p211gr.Bv3FS.myMyVU(aliKj1I.ceTXybVl(0));
        if (aliKj1I.size() > 1) {
            this.vo5p9AUA = VVpVRy.zDWsfFRp(GU39Hcg.wtGiK9b((AfGFIA) aliKj1I.ceTXybVl(1), true));
        }
    }

    public static Bv3FS ivfTYNl(Object obj) {
        if (obj instanceof Bv3FS) {
            return (Bv3FS) obj;
        }
        if (obj != null) {
            return new Bv3FS(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static Bv3FS zDWsfFRp(AfGFIA afGFIA, boolean z10) {
        return ivfTYNl(AliKj1I.fk0tr(afGFIA, z10));
    }

    public VVpVRy dUI84() {
        return this.vo5p9AUA;
    }

    public p211gr.Bv3FS qLLw0g() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        VVpVRy vVpVRy = this.vo5p9AUA;
        if (vVpVRy != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, vVpVRy));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
