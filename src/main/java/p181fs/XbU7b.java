package p181fs;

import java.math.BigInteger;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends O5Z56VT6 {
    public final BigInteger gmzPK;
    public final byte[] njNibPNp;
    public final BigInteger vo5p9AUA;
    public final BigInteger xINpNt2d;
    public final BigInteger zYD7SXW6;

    public XbU7b(AliKj1I aliKj1I) {
        if (aliKj1I.size() != 4 && aliKj1I.size() != 5) {
            throw new IllegalArgumentException("invalid sequence: size = " + aliKj1I.size());
        }
        this.njNibPNp = MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(0)).egsKh());
        this.vo5p9AUA = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(1)).ceTXybVl();
        this.gmzPK = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(2)).ceTXybVl();
        this.zYD7SXW6 = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(3)).ceTXybVl();
        this.xINpNt2d = aliKj1I.size() == 5 ? VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(4)).ceTXybVl() : null;
    }

    public static XbU7b dUI84(Object obj) {
        if (obj instanceof XbU7b) {
            return (XbU7b) obj;
        }
        if (obj != null) {
            return new XbU7b(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public BigInteger ivfTYNl() {
        return this.vo5p9AUA;
    }

    public BigInteger q1ORKN() {
        return this.zYD7SXW6;
    }

    public BigInteger qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(5);
        w7Cnq5.eszJ2B0a(new BcXKTU(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.vo5p9AUA));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.gmzPK));
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.zYD7SXW6));
        if (this.xINpNt2d != null) {
            w7Cnq5.eszJ2B0a(new VI3TfJlk(this.xINpNt2d));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] yxejkub() {
        return MY3jR.oZ7qYn(this.njNibPNp);
    }

    public BigInteger zDWsfFRp() {
        return this.gmzPK;
    }

    public XbU7b(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.njNibPNp = MY3jR.oZ7qYn(bArr);
        this.vo5p9AUA = bigInteger;
        this.gmzPK = bigInteger2;
        this.zYD7SXW6 = bigInteger3;
        this.xINpNt2d = bigInteger4;
    }
}
