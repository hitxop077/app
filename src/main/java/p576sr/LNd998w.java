package p576sr;

import kotlin.jvm.internal.ByteCompanionObject;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends O5Z56VT6 {
    public static final byte[] zYD7SXW6 = {-87, -42, -21, 69, -15, 60, 112, -126, ByteCompanionObject.MIN_VALUE, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, 29, 56, -39, 107, -16, 37, -54, 78, 23, -8, -23, 114, 13, -58, 21, -76, 58, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, 44, 23, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4};
    public byte[] gmzPK = zYD7SXW6;
    public JmXmcSi njNibPNp;
    public AAnYcst vo5p9AUA;

    public LNd998w(JmXmcSi jmXmcSi) {
        this.njNibPNp = jmXmcSi;
    }

    public static byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(zYD7SXW6);
    }

    public static LNd998w qLLw0g(Object obj) {
        if (obj instanceof LNd998w) {
            return (LNd998w) obj;
        }
        if (obj == null) {
            throw new IllegalArgumentException("object parse error");
        }
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(obj);
        LNd998w lNd998w = aliKj1IEgsKh.ceTXybVl(0) instanceof JmXmcSi ? new LNd998w(JmXmcSi.sgXstV(aliKj1IEgsKh.ceTXybVl(0))) : new LNd998w(AAnYcst.q1ORKN(aliKj1IEgsKh.ceTXybVl(0)));
        if (aliKj1IEgsKh.size() == 2) {
            byte[] bArrEgsKh = Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(1)).egsKh();
            lNd998w.gmzPK = bArrEgsKh;
            if (bArrEgsKh.length != zYD7SXW6.length) {
                throw new IllegalArgumentException("object parse error");
            }
        }
        return lNd998w;
    }

    public AAnYcst dUI84() {
        return this.vo5p9AUA;
    }

    public JmXmcSi q1ORKN() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b == null) {
            xbU7b = this.vo5p9AUA;
        }
        w7Cnq5.eszJ2B0a(xbU7b);
        if (!MY3jR.eLbhX59K(this.gmzPK, zYD7SXW6)) {
            w7Cnq5.eszJ2B0a(new BcXKTU(this.gmzPK));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public boolean yxejkub() {
        return this.njNibPNp != null;
    }

    public byte[] zDWsfFRp() {
        return MY3jR.oZ7qYn(this.gmzPK);
    }

    public LNd998w(AAnYcst aAnYcst) {
        this.vo5p9AUA = aAnYcst;
    }
}
