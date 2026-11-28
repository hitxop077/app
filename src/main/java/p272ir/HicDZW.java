package p272ir;

import java.math.BigInteger;
import java.util.Date;
import p211gr.AliKj1I;
import p211gr.Bv3FS;
import p211gr.FjjWA4N;
import p211gr.FtRxP0tp;
import p211gr.HUwff;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.UjGBKKw;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends O5Z56VT6 {
    public final String fdmP9GD;
    public final Bv3FS gmzPK;
    public final BigInteger njNibPNp;
    public final AAnYcst vo5p9AUA;
    public final W7Cnq5 xINpNt2d;
    public final Bv3FS zYD7SXW6;

    public HicDZW(AliKj1I aliKj1I) {
        this.njNibPNp = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).ceTXybVl();
        this.vo5p9AUA = AAnYcst.dUI84(aliKj1I.ceTXybVl(1));
        this.gmzPK = Bv3FS.myMyVU(aliKj1I.ceTXybVl(2));
        this.zYD7SXW6 = Bv3FS.myMyVU(aliKj1I.ceTXybVl(3));
        this.xINpNt2d = W7Cnq5.zDWsfFRp(aliKj1I.ceTXybVl(4));
        this.fdmP9GD = aliKj1I.size() == 6 ? UjGBKKw.wtGiK9b(aliKj1I.ceTXybVl(5)).getString() : null;
    }

    public static HicDZW ivfTYNl(Object obj) {
        if (obj instanceof HicDZW) {
            return (HicDZW) obj;
        }
        if (obj != null) {
            return new HicDZW(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public AAnYcst dUI84() {
        return this.vo5p9AUA;
    }

    public W7Cnq5 q1ORKN() {
        return this.xINpNt2d;
    }

    public Bv3FS qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(6);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        w7Cnq5.eszJ2B0a(this.gmzPK);
        w7Cnq5.eszJ2B0a(this.zYD7SXW6);
        w7Cnq5.eszJ2B0a(this.xINpNt2d);
        if (this.fdmP9GD != null) {
            w7Cnq5.eszJ2B0a(new HUwff(this.fdmP9GD));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public Bv3FS zDWsfFRp() {
        return this.gmzPK;
    }

    public HicDZW(AAnYcst aAnYcst, Date date, Date date2, W7Cnq5 w7Cnq5, String str) {
        this.njNibPNp = BigInteger.valueOf(1L);
        this.vo5p9AUA = aAnYcst;
        this.gmzPK = new FtRxP0tp(date);
        this.zYD7SXW6 = new FtRxP0tp(date2);
        this.xINpNt2d = w7Cnq5;
        this.fdmP9GD = str;
    }
}
