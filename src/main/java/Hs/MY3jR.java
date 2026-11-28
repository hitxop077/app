package Hs;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public byte[] fdmP9GD;
    public byte[] gmzPK;
    public int njNibPNp;
    public byte[] vo5p9AUA;
    public AAnYcst vskcqLTQ;
    public byte[] xINpNt2d;
    public byte[] zYD7SXW6;

    public MY3jR(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, AAnYcst aAnYcst) {
        this.njNibPNp = i10;
        if (i10 != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(bArr);
        this.gmzPK = wt.MY3jR.oZ7qYn(bArr2);
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr3);
        this.xINpNt2d = wt.MY3jR.oZ7qYn(bArr4);
        this.fdmP9GD = wt.MY3jR.oZ7qYn(bArr5);
        this.vskcqLTQ = aAnYcst;
    }

    public static MY3jR q1ORKN(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] dUI84() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public byte[] ivfTYNl() {
        return wt.MY3jR.oZ7qYn(this.gmzPK);
    }

    public byte[] qLLw0g() {
        return wt.MY3jR.oZ7qYn(this.zYD7SXW6);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.vo5p9AUA));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.gmzPK));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.zYD7SXW6));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.xINpNt2d));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.fdmP9GD));
        AAnYcst aAnYcst = this.vskcqLTQ;
        if (aAnYcst != null) {
            w7Cnq5.eszJ2B0a(new AAnYcst(aAnYcst.ivfTYNl()));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] yxejkub() {
        return wt.MY3jR.oZ7qYn(this.fdmP9GD);
    }

    public byte[] zDWsfFRp() {
        return wt.MY3jR.oZ7qYn(this.xINpNt2d);
    }

    public MY3jR(AliKj1I aliKj1I) {
        int iANB31q = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).aNB31q();
        this.njNibPNp = iANB31q;
        if (iANB31q != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh());
        this.gmzPK = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(2)).egsKh());
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(3)).egsKh());
        this.xINpNt2d = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(4)).egsKh());
        this.fdmP9GD = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(5)).egsKh());
        if (aliKj1I.size() == 7) {
            this.vskcqLTQ = AAnYcst.zDWsfFRp(aliKj1I.ceTXybVl(6));
        }
    }
}
