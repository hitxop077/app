package Hs;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk extends O5Z56VT6 {
    public final byte[] fdmP9GD;
    public final byte[] gmzPK;
    public final int njNibPNp;
    public final byte[] pz7TsV;
    public final int vo5p9AUA;
    public final int vskcqLTQ;
    public final byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public VI3TfJlk(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.njNibPNp = 0;
        this.vo5p9AUA = i10;
        this.gmzPK = wt.MY3jR.oZ7qYn(bArr);
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr2);
        this.xINpNt2d = wt.MY3jR.oZ7qYn(bArr3);
        this.fdmP9GD = wt.MY3jR.oZ7qYn(bArr4);
        this.pz7TsV = wt.MY3jR.oZ7qYn(bArr5);
        this.vskcqLTQ = -1;
    }

    public static VI3TfJlk dUI84(Object obj) {
        if (obj instanceof VI3TfJlk) {
            return (VI3TfJlk) obj;
        }
        if (obj != null) {
            return new VI3TfJlk(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public int c1pvtY() {
        return this.njNibPNp;
    }

    public int ivfTYNl() {
        return this.vo5p9AUA;
    }

    public byte[] mTWLV() {
        return wt.MY3jR.oZ7qYn(this.zYD7SXW6);
    }

    public byte[] q1ORKN() {
        return wt.MY3jR.oZ7qYn(this.xINpNt2d);
    }

    public int qLLw0g() {
        return this.vskcqLTQ;
    }

    public byte[] sMxPLer() {
        return wt.MY3jR.oZ7qYn(this.gmzPK);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(this.vskcqLTQ >= 0 ? new p211gr.VI3TfJlk(1L) : new p211gr.VI3TfJlk(0L));
        p211gr.W7Cnq5 w7Cnq6 = new p211gr.W7Cnq5();
        w7Cnq6.eszJ2B0a(new p211gr.VI3TfJlk(this.vo5p9AUA));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.gmzPK));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.zYD7SXW6));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.xINpNt2d));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.fdmP9GD));
        if (this.vskcqLTQ >= 0) {
            w7Cnq6.eszJ2B0a(new MCUSO(false, 0, new p211gr.VI3TfJlk(this.vskcqLTQ)));
        }
        w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
        w7Cnq5.eszJ2B0a(new MCUSO(true, 0, new BcXKTU(this.pz7TsV)));
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] yxejkub() {
        return wt.MY3jR.oZ7qYn(this.fdmP9GD);
    }

    public byte[] zDWsfFRp() {
        return wt.MY3jR.oZ7qYn(this.pz7TsV);
    }

    public VI3TfJlk(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i11) {
        this.njNibPNp = 1;
        this.vo5p9AUA = i10;
        this.gmzPK = wt.MY3jR.oZ7qYn(bArr);
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr2);
        this.xINpNt2d = wt.MY3jR.oZ7qYn(bArr3);
        this.fdmP9GD = wt.MY3jR.oZ7qYn(bArr4);
        this.pz7TsV = wt.MY3jR.oZ7qYn(bArr5);
        this.vskcqLTQ = i11;
    }

    public VI3TfJlk(AliKj1I aliKj1I) {
        int iANB31q;
        p211gr.VI3TfJlk vI3TfJlkFk0tr = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0));
        if (!vI3TfJlkFk0tr.d3penA(0) && !vI3TfJlkFk0tr.d3penA(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.njNibPNp = vI3TfJlkFk0tr.aNB31q();
        if (aliKj1I.size() != 2 && aliKj1I.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(aliKj1I.ceTXybVl(1));
        this.vo5p9AUA = p211gr.VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(0)).aNB31q();
        this.gmzPK = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(1)).egsKh());
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(2)).egsKh());
        this.xINpNt2d = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(3)).egsKh());
        this.fdmP9GD = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(4)).egsKh());
        if (aliKj1IEgsKh.size() == 6) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1IEgsKh.ceTXybVl(5));
            if (afGFIAHOK23P5.kOOHmYh() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            iANB31q = p211gr.VI3TfJlk.wtGiK9b(afGFIAHOK23P5, false).aNB31q();
        } else {
            if (aliKj1IEgsKh.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            iANB31q = -1;
        }
        this.vskcqLTQ = iANB31q;
        if (aliKj1I.size() == 3) {
            this.pz7TsV = wt.MY3jR.oZ7qYn(Jg4Z0Io9.wtGiK9b(AfGFIA.hOK23P5(aliKj1I.ceTXybVl(2)), true).egsKh());
        } else {
            this.pz7TsV = null;
        }
    }
}
