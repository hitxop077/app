package p456or;

import java.math.BigInteger;
import p211gr.GU39Hcg;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends O5Z56VT6 {
    public GU39Hcg njNibPNp;

    public W7Cnq5(GU39Hcg gU39Hcg) {
        this.njNibPNp = gU39Hcg;
    }

    public static W7Cnq5 zDWsfFRp(Object obj) {
        if (obj instanceof W7Cnq5) {
            return (W7Cnq5) obj;
        }
        if (obj != null) {
            return new W7Cnq5(GU39Hcg.fk0tr(obj));
        }
        return null;
    }

    public BigInteger dUI84() {
        return this.njNibPNp.egsKh();
    }

    public int ivfTYNl() {
        return this.njNibPNp.ceTXybVl();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }
}
