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
public class SFMiYa extends O5Z56VT6 {
    public final byte[] fdmP9GD;
    public final long gmzPK;
    public final int njNibPNp;
    public final byte[] pz7TsV;
    public final long vo5p9AUA;
    public final byte[] vskcqLTQ;
    public final byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public SFMiYa(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.njNibPNp = 0;
        this.vo5p9AUA = j10;
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr);
        this.xINpNt2d = wt.MY3jR.oZ7qYn(bArr2);
        this.fdmP9GD = wt.MY3jR.oZ7qYn(bArr3);
        this.vskcqLTQ = wt.MY3jR.oZ7qYn(bArr4);
        this.pz7TsV = wt.MY3jR.oZ7qYn(bArr5);
        this.gmzPK = -1L;
    }

    public static SFMiYa dUI84(Object obj) {
        if (obj instanceof SFMiYa) {
            return (SFMiYa) obj;
        }
        if (obj != null) {
            return new SFMiYa(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public int c1pvtY() {
        return this.njNibPNp;
    }

    public long ivfTYNl() {
        return this.vo5p9AUA;
    }

    public byte[] mTWLV() {
        return wt.MY3jR.oZ7qYn(this.xINpNt2d);
    }

    public byte[] q1ORKN() {
        return wt.MY3jR.oZ7qYn(this.fdmP9GD);
    }

    public long qLLw0g() {
        return this.gmzPK;
    }

    public byte[] sMxPLer() {
        return wt.MY3jR.oZ7qYn(this.zYD7SXW6);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(this.gmzPK >= 0 ? new p211gr.VI3TfJlk(1L) : new p211gr.VI3TfJlk(0L));
        p211gr.W7Cnq5 w7Cnq6 = new p211gr.W7Cnq5();
        w7Cnq6.eszJ2B0a(new p211gr.VI3TfJlk(this.vo5p9AUA));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.zYD7SXW6));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.xINpNt2d));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.fdmP9GD));
        w7Cnq6.eszJ2B0a(new BcXKTU(this.vskcqLTQ));
        if (this.gmzPK >= 0) {
            w7Cnq6.eszJ2B0a(new MCUSO(false, 0, new p211gr.VI3TfJlk(this.gmzPK)));
        }
        w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
        w7Cnq5.eszJ2B0a(new MCUSO(true, 0, new BcXKTU(this.pz7TsV)));
        return new FjjWA4N(w7Cnq5);
    }

    public byte[] yxejkub() {
        return wt.MY3jR.oZ7qYn(this.vskcqLTQ);
    }

    public byte[] zDWsfFRp() {
        return wt.MY3jR.oZ7qYn(this.pz7TsV);
    }

    public SFMiYa(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j11) {
        this.njNibPNp = 1;
        this.vo5p9AUA = j10;
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr);
        this.xINpNt2d = wt.MY3jR.oZ7qYn(bArr2);
        this.fdmP9GD = wt.MY3jR.oZ7qYn(bArr3);
        this.vskcqLTQ = wt.MY3jR.oZ7qYn(bArr4);
        this.pz7TsV = wt.MY3jR.oZ7qYn(bArr5);
        this.gmzPK = j11;
    }

    public SFMiYa(AliKj1I aliKj1I) {
        long jHOK23P5;
        p211gr.VI3TfJlk vI3TfJlkFk0tr = p211gr.VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0));
        if (!vI3TfJlkFk0tr.d3penA(0) && !vI3TfJlkFk0tr.d3penA(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.njNibPNp = vI3TfJlkFk0tr.aNB31q();
        if (aliKj1I.size() != 2 && aliKj1I.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(aliKj1I.ceTXybVl(1));
        this.vo5p9AUA = p211gr.VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(0)).hOK23P5();
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(1)).egsKh());
        this.xINpNt2d = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(2)).egsKh());
        this.fdmP9GD = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(3)).egsKh());
        this.vskcqLTQ = wt.MY3jR.oZ7qYn(Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(4)).egsKh());
        if (aliKj1IEgsKh.size() == 6) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(aliKj1IEgsKh.ceTXybVl(5));
            if (afGFIAHOK23P5.kOOHmYh() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            jHOK23P5 = p211gr.VI3TfJlk.wtGiK9b(afGFIAHOK23P5, false).hOK23P5();
        } else {
            if (aliKj1IEgsKh.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            jHOK23P5 = -1;
        }
        this.gmzPK = jHOK23P5;
        if (aliKj1I.size() == 3) {
            this.pz7TsV = wt.MY3jR.oZ7qYn(Jg4Z0Io9.wtGiK9b(AfGFIA.hOK23P5(aliKj1I.ceTXybVl(2)), true).egsKh());
        } else {
            this.pz7TsV = null;
        }
    }
}
