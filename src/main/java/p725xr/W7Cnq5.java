package p725xr;

import java.math.BigInteger;
import p211gr.AliKj1I;
import p211gr.CuakH3s9;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p638us.N1vNRFSd;
import p638us.RFQ3AA8;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends O5Z56VT6 implements SFMiYa {
    public JmXmcSi gmzPK;
    public N1vNRFSd njNibPNp;
    public byte[] vo5p9AUA;

    public W7Cnq5(N1vNRFSd n1vNRFSd, byte[] bArr) {
        this.gmzPK = null;
        this.njNibPNp = n1vNRFSd;
        this.vo5p9AUA = MY3jR.oZ7qYn(bArr);
        dUI84();
    }

    public final void dUI84() {
        JmXmcSi jmXmcSi;
        if (RFQ3AA8.uYRSwDm(this.njNibPNp)) {
            jmXmcSi = SFMiYa.sgsBv;
        } else {
            if (!RFQ3AA8.q1ORKN(this.njNibPNp)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            jmXmcSi = SFMiYa.l7N8t;
        }
        this.gmzPK = jmXmcSi;
    }

    public byte[] ivfTYNl() {
        return MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5(3);
        if (this.gmzPK.mTWLV(SFMiYa.sgsBv) || this.gmzPK.mTWLV(SFMiYa.l7N8t)) {
            w7Cnq5.eszJ2B0a(new Lx1jI(this.njNibPNp.yxejkub()).toASN1Primitive());
            Lx1jI lx1jI = new Lx1jI(this.njNibPNp.mTWLV());
            w7Cnq5.eszJ2B0a(lx1jI.toASN1Primitive());
        }
        if (this.vo5p9AUA != null) {
            w7Cnq5.eszJ2B0a(new CuakH3s9(this.vo5p9AUA));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public N1vNRFSd zDWsfFRp() {
        return this.njNibPNp;
    }

    public W7Cnq5(Bv3FS bv3FS, BigInteger bigInteger, BigInteger bigInteger2, AliKj1I aliKj1I) {
        int iANB31q;
        int iANB31q2;
        int i10;
        this.gmzPK = null;
        JmXmcSi jmXmcSiZDWsfFRp = bv3FS.zDWsfFRp();
        this.gmzPK = jmXmcSiZDWsfFRp;
        if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.sgsBv)) {
            this.njNibPNp = new N1vNRFSd.XbU7b(((VI3TfJlk) bv3FS.dUI84()).ceTXybVl(), new BigInteger(1, Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(0)).egsKh()), new BigInteger(1, Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh()), bigInteger, bigInteger2);
        } else {
            if (!this.gmzPK.mTWLV(SFMiYa.l7N8t)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(bv3FS.dUI84());
            int iANB31q3 = ((VI3TfJlk) aliKj1IEgsKh.ceTXybVl(0)).aNB31q();
            JmXmcSi jmXmcSi = (JmXmcSi) aliKj1IEgsKh.ceTXybVl(1);
            if (jmXmcSi.mTWLV(SFMiYa.p9kPGd)) {
                iANB31q2 = VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(2)).aNB31q();
                i10 = 0;
                iANB31q = 0;
            } else {
                if (!jmXmcSi.mTWLV(SFMiYa.mVyDwN)) {
                    throw new IllegalArgumentException("This type of EC basis is not implemented");
                }
                AliKj1I aliKj1IEgsKh2 = AliKj1I.egsKh(aliKj1IEgsKh.ceTXybVl(2));
                int iANB31q4 = VI3TfJlk.fk0tr(aliKj1IEgsKh2.ceTXybVl(0)).aNB31q();
                int iANB31q5 = VI3TfJlk.fk0tr(aliKj1IEgsKh2.ceTXybVl(1)).aNB31q();
                iANB31q = VI3TfJlk.fk0tr(aliKj1IEgsKh2.ceTXybVl(2)).aNB31q();
                iANB31q2 = iANB31q4;
                i10 = iANB31q5;
            }
            this.njNibPNp = new N1vNRFSd.C2289N1vNRFSd(iANB31q3, iANB31q2, i10, iANB31q, new BigInteger(1, Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(0)).egsKh()), new BigInteger(1, Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(1)).egsKh()), bigInteger, bigInteger2);
        }
        if (aliKj1I.size() == 3) {
            this.vo5p9AUA = ((CuakH3s9) aliKj1I.ceTXybVl(2)).wtGiK9b();
        }
    }
}
