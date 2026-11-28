package p456or;

import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p696wr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends O5Z56VT6 {
    public AAnYcst njNibPNp;
    public XR9Xco vo5p9AUA;

    public GU39Hcg(AAnYcst aAnYcst, XR9Xco xR9Xco) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = xR9Xco;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        XR9Xco xR9Xco = this.vo5p9AUA;
        if (xR9Xco != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(true, 0, xR9Xco));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
