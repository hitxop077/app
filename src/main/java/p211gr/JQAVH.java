package p211gr;

import java.io.IOException;
import wt.VVpVRy;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JQAVH extends RkdvoZ {
    public static final UvR31Td fdmP9GD = new MY3jR(JQAVH.class, 8);
    public RkdvoZ gmzPK;
    public JmXmcSi njNibPNp;
    public VI3TfJlk vo5p9AUA;
    public RkdvoZ xINpNt2d;
    public int zYD7SXW6;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ eLbhX59K(AliKj1I aliKj1I) {
            return aliKj1I.sgXstV();
        }
    }

    public JQAVH(JmXmcSi jmXmcSi, VI3TfJlk vI3TfJlk, RkdvoZ rkdvoZ, int i10, RkdvoZ rkdvoZ2) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = vI3TfJlk;
        this.gmzPK = rkdvoZ;
        this.zYD7SXW6 = wtGiK9b(i10);
        this.xINpNt2d = fk0tr(i10, rkdvoZ2);
    }

    public static RkdvoZ aNB31q(AliKj1I aliKj1I, int i10) {
        if (aliKj1I.size() > i10) {
            return aliKj1I.ceTXybVl(i10).toASN1Primitive();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    public static RkdvoZ fk0tr(int i10, RkdvoZ rkdvoZ) {
        UvR31Td uvR31Td;
        if (i10 == 1) {
            uvR31Td = Jg4Z0Io9.vo5p9AUA;
        } else {
            if (i10 != 2) {
                return rkdvoZ;
            }
            uvR31Td = AAnYcst.vo5p9AUA;
        }
        return uvR31Td.eszJ2B0a(rkdvoZ);
    }

    public static RkdvoZ sgXstV(AfGFIA afGFIA) {
        QLaNltKD.eszJ2B0a(afGFIA);
        int iKOOHmYh = afGFIA.kOOHmYh();
        if (iKOOHmYh == 0) {
            return afGFIA.aNB31q().toASN1Primitive();
        }
        if (iKOOHmYh == 1) {
            return Jg4Z0Io9.wtGiK9b(afGFIA, false);
        }
        if (iKOOHmYh == 2) {
            return AAnYcst.fk0tr(afGFIA, false);
        }
        throw new IllegalArgumentException("invalid tag: " + QLaNltKD.oZ7qYn(afGFIA));
    }

    public static int wtGiK9b(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            return i10;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i10);
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return new IJQvNt(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    public JmXmcSi ceTXybVl() {
        return this.njNibPNp;
    }

    public int d3penA() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return true;
    }

    public RkdvoZ egsKh() {
        return this.gmzPK;
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return (((VVpVRy.aXYSYCVY(this.njNibPNp) ^ VVpVRy.aXYSYCVY(this.vo5p9AUA)) ^ VVpVRy.aXYSYCVY(this.gmzPK)) ^ this.zYD7SXW6) ^ this.xINpNt2d.hashCode();
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        h8UuVVi.rtsRj(z10, 40);
        nyeBEo().ivfTYNl(h8UuVVi, false);
    }

    public RkdvoZ myMyVU() {
        return this.xINpNt2d;
    }

    public abstract AliKj1I nyeBEo();

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return nyeBEo().q1ORKN(z10);
    }

    public VI3TfJlk ydGaB1bU() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (this == rkdvoZ) {
            return true;
        }
        if (!(rkdvoZ instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) rkdvoZ;
        return VVpVRy.eszJ2B0a(this.njNibPNp, jqavh.njNibPNp) && VVpVRy.eszJ2B0a(this.vo5p9AUA, jqavh.vo5p9AUA) && VVpVRy.eszJ2B0a(this.gmzPK, jqavh.gmzPK) && this.zYD7SXW6 == jqavh.zYD7SXW6 && this.xINpNt2d.mTWLV(jqavh.xINpNt2d);
    }

    public JQAVH(AliKj1I aliKj1I) {
        int i10 = 0;
        RkdvoZ rkdvoZANB31q = aNB31q(aliKj1I, 0);
        if (rkdvoZANB31q instanceof JmXmcSi) {
            this.njNibPNp = (JmXmcSi) rkdvoZANB31q;
            rkdvoZANB31q = aNB31q(aliKj1I, 1);
            i10 = 1;
        }
        if (rkdvoZANB31q instanceof VI3TfJlk) {
            this.vo5p9AUA = (VI3TfJlk) rkdvoZANB31q;
            i10++;
            rkdvoZANB31q = aNB31q(aliKj1I, i10);
        }
        if (!(rkdvoZANB31q instanceof AfGFIA)) {
            this.gmzPK = rkdvoZANB31q;
            i10++;
            rkdvoZANB31q = aNB31q(aliKj1I, i10);
        }
        if (aliKj1I.size() != i10 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        }
        if (!(rkdvoZANB31q instanceof AfGFIA)) {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
        AfGFIA afGFIA = (AfGFIA) rkdvoZANB31q;
        this.zYD7SXW6 = wtGiK9b(afGFIA.kOOHmYh());
        this.xINpNt2d = sgXstV(afGFIA);
    }
}
