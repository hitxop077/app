package p456or;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p696wr.H8UuVVi;
import p696wr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class U080F extends O5Z56VT6 {
    public static final VI3TfJlk fdmP9GD = new VI3TfJlk(0);
    public AliKj1I gmzPK;
    public VI3TfJlk njNibPNp = fdmP9GD;
    public H8UuVVi vo5p9AUA;
    public boolean xINpNt2d;
    public XR9Xco zYD7SXW6;

    public U080F(H8UuVVi h8UuVVi, AliKj1I aliKj1I, XR9Xco xR9Xco) {
        this.vo5p9AUA = h8UuVVi;
        this.gmzPK = aliKj1I;
        this.zYD7SXW6 = xR9Xco;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        if (!this.njNibPNp.mTWLV(fdmP9GD) || this.xINpNt2d) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, this.njNibPNp));
        }
        H8UuVVi h8UuVVi = this.vo5p9AUA;
        if (h8UuVVi != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 1, h8UuVVi));
        }
        w7Cnq5.eszJ2B0a(this.gmzPK);
        XR9Xco xR9Xco = this.zYD7SXW6;
        if (xR9Xco != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 2, xR9Xco));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
