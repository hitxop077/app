package Tr;

import Or.CPitRVD;
import Or.GMtmhHQ;
import Or.Gyx10a;
import Or.H8UuVVi;
import Or.IMpOqqn;
import Or.NUIvmoc;
import Or.PGzD6265;
import Or.PNhZ1c;
import Or.QChIE25g;
import Or.Qq2TyU2J;
import Or.UjGBKKw;
import Or.Wg91SLQ;
import Or.XR9Xco;
import java.math.BigInteger;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import p211gr.AliKj1I;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p486pr.O5Z56VT6;
import p486pr.SFMiYa;
import p486pr.VI3TfJlk;
import p696wr.AL02fFI;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static Or.AAnYcst aXYSYCVY(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("privateKeyInfoData array null");
        }
        if (bArr.length != 0) {
            return eszJ2B0a(VI3TfJlk.ivfTYNl(RkdvoZ.sMxPLer(bArr)));
        }
        throw new IllegalArgumentException("privateKeyInfoData array empty");
    }

    public static byte[] eLbhX59K(VI3TfJlk vI3TfJlk) {
        return Jg4Z0Io9.fk0tr(vI3TfJlk.c1pvtY()).egsKh();
    }

    public static Or.AAnYcst eszJ2B0a(VI3TfJlk vI3TfJlk) {
        BigInteger bigIntegerCeTXybVl;
        H8UuVVi h8UuVVi;
        BigInteger bigInteger;
        XR9Xco xR9Xco;
        if (vI3TfJlk == null) {
            throw new IllegalArgumentException("keyInfo argument null");
        }
        p696wr.AAnYcst aAnYcstQLLw0g = vI3TfJlk.qLLw0g();
        JmXmcSi jmXmcSiZDWsfFRp = aAnYcstQLLw0g.zDWsfFRp();
        if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gA0EO) || jmXmcSiZDWsfFRp.mTWLV(SFMiYa.ydGaB1bU) || jmXmcSiZDWsfFRp.mTWLV(AL02fFI.nMgzJAb)) {
            O5Z56VT6 o5z56vt6QLLw0g = O5Z56VT6.qLLw0g(vI3TfJlk.c1pvtY());
            return new PNhZ1c(o5z56vt6QLLw0g.q1ORKN(), o5z56vt6QLLw0g.c1pvtY(), o5z56vt6QLLw0g.sMxPLer(), o5z56vt6QLLw0g.yxejkub(), o5z56vt6QLLw0g.mTWLV(), o5z56vt6QLLw0g.ivfTYNl(), o5z56vt6QLLw0g.dUI84(), o5z56vt6QLLw0g.zDWsfFRp());
        }
        H8UuVVi h8UuVVi2 = null;
        Gyx10a gyx10a = null;
        if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gOqrBax)) {
            p486pr.LNd998w lNd998wIvfTYNl = p486pr.LNd998w.ivfTYNl(aAnYcstQLLw0g.qLLw0g());
            p211gr.VI3TfJlk vI3TfJlk2 = (p211gr.VI3TfJlk) vI3TfJlk.c1pvtY();
            BigInteger bigIntegerDUI84 = lNd998wIvfTYNl.dUI84();
            return new Or.Lx1jI(vI3TfJlk2.ceTXybVl(), new Or.JQAVH(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp(), null, bigIntegerDUI84 == null ? 0 : bigIntegerDUI84.intValue()));
        }
        if (jmXmcSiZDWsfFRp.mTWLV(p273is.AAnYcst.q1ORKN)) {
            p273is.MY3jR mY3jRIvfTYNl = p273is.MY3jR.ivfTYNl(aAnYcstQLLw0g.qLLw0g());
            return new QChIE25g(((p211gr.VI3TfJlk) vI3TfJlk.c1pvtY()).ceTXybVl(), new UjGBKKw(mY3jRIvfTYNl.dUI84(), mY3jRIvfTYNl.zDWsfFRp()));
        }
        if (jmXmcSiZDWsfFRp.mTWLV(p725xr.SFMiYa.pVONR3)) {
            p211gr.VI3TfJlk vI3TfJlk3 = (p211gr.VI3TfJlk) vI3TfJlk.c1pvtY();
            p211gr.XbU7b xbU7bQLLw0g = aAnYcstQLLw0g.qLLw0g();
            if (xbU7bQLLw0g != null) {
                p696wr.Gyx10a gyx10aIvfTYNl = p696wr.Gyx10a.ivfTYNl(xbU7bQLLw0g.toASN1Primitive());
                gyx10a = new Gyx10a(gyx10aIvfTYNl.dUI84(), gyx10aIvfTYNl.qLLw0g(), gyx10aIvfTYNl.zDWsfFRp());
            }
            return new NUIvmoc(vI3TfJlk3.ceTXybVl(), gyx10a);
        }
        if (jmXmcSiZDWsfFRp.mTWLV(p725xr.SFMiYa.eeLOeo0r)) {
            p725xr.XbU7b xbU7bZDWsfFRp = p725xr.XbU7b.zDWsfFRp(aAnYcstQLLw0g.qLLw0g());
            boolean zQLLw0g = xbU7bZDWsfFRp.qLLw0g();
            RkdvoZ rkdvoZIvfTYNl = xbU7bZDWsfFRp.ivfTYNl();
            if (zQLLw0g) {
                JmXmcSi jmXmcSi = (JmXmcSi) rkdvoZIvfTYNl;
                p725xr.GU39Hcg byOID = CustomNamedCurves.getByOID(jmXmcSi);
                if (byOID == null) {
                    byOID = p725xr.RFQ3AA8.zDWsfFRp(jmXmcSi);
                }
                xR9Xco = new IMpOqqn(jmXmcSi, byOID);
            } else {
                p725xr.GU39Hcg gU39HcgQLLw0g = p725xr.GU39Hcg.qLLw0g(rkdvoZIvfTYNl);
                xR9Xco = new XR9Xco(gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.ivfTYNl(), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84(), gU39HcgQLLw0g.yxejkub());
            }
            return new PGzD6265(p516qr.MY3jR.zDWsfFRp(vI3TfJlk.c1pvtY()).ivfTYNl(), xR9Xco);
        }
        if (jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.aXYSYCVY)) {
            return 32 == vI3TfJlk.q1ORKN() ? new CPitRVD(vI3TfJlk.dUI84().egsKh()) : new CPitRVD(eLbhX59K(vI3TfJlk));
        }
        if (jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.eLbhX59K)) {
            return 56 == vI3TfJlk.q1ORKN() ? new Wg91SLQ(vI3TfJlk.dUI84().egsKh()) : new Wg91SLQ(eLbhX59K(vI3TfJlk));
        }
        if (jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.zDWsfFRp)) {
            return new GMtmhHQ(eLbhX59K(vI3TfJlk));
        }
        if (jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.ivfTYNl)) {
            return new Qq2TyU2J(eLbhX59K(vI3TfJlk));
        }
        if (!jmXmcSiZDWsfFRp.mTWLV(p334kr.MY3jR.uTIfLNK0) && !jmXmcSiZDWsfFRp.mTWLV(p304js.MY3jR.oZ7qYn) && !jmXmcSiZDWsfFRp.mTWLV(p304js.MY3jR.dUI84)) {
            throw new RuntimeException("algorithm identifier in private key not recognised");
        }
        p211gr.XbU7b xbU7bQLLw0g2 = aAnYcstQLLw0g.qLLw0g();
        p334kr.XbU7b xbU7bDUI84 = p334kr.XbU7b.dUI84(xbU7bQLLw0g2);
        RkdvoZ aSN1Primitive = xbU7bQLLw0g2.toASN1Primitive();
        if ((aSN1Primitive instanceof AliKj1I) && (AliKj1I.egsKh(aSN1Primitive).size() == 2 || AliKj1I.egsKh(aSN1Primitive).size() == 3)) {
            h8UuVVi = new H8UuVVi(new IMpOqqn(xbU7bDUI84.qLLw0g(), p334kr.AAnYcst.qLLw0g(xbU7bDUI84.qLLw0g())), xbU7bDUI84.qLLw0g(), xbU7bDUI84.zDWsfFRp(), xbU7bDUI84.ivfTYNl());
            int iQ1ORKN = vI3TfJlk.q1ORKN();
            if (iQ1ORKN == 32 || iQ1ORKN == 64) {
                bigInteger = new BigInteger(1, wt.MY3jR.sVizei(vI3TfJlk.dUI84().egsKh()));
            } else {
                p211gr.XbU7b xbU7bC1pvtY = vI3TfJlk.c1pvtY();
                if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
                    bigIntegerCeTXybVl = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).egsKh();
                } else {
                    bigInteger = new BigInteger(1, wt.MY3jR.sVizei(Jg4Z0Io9.fk0tr(xbU7bC1pvtY).egsKh()));
                }
            }
            bigIntegerCeTXybVl = bigInteger;
        } else {
            p725xr.XbU7b xbU7bZDWsfFRp2 = p725xr.XbU7b.zDWsfFRp(aAnYcstQLLw0g.qLLw0g());
            if (xbU7bZDWsfFRp2.qLLw0g()) {
                JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7bZDWsfFRp2.ivfTYNl());
                h8UuVVi2 = new H8UuVVi(new IMpOqqn(jmXmcSiSgXstV, p725xr.RFQ3AA8.zDWsfFRp(jmXmcSiSgXstV)), xbU7bDUI84.qLLw0g(), xbU7bDUI84.zDWsfFRp(), xbU7bDUI84.ivfTYNl());
            } else if (!xbU7bZDWsfFRp2.dUI84()) {
                h8UuVVi2 = new H8UuVVi(new IMpOqqn(jmXmcSiZDWsfFRp, p725xr.GU39Hcg.qLLw0g(xbU7bZDWsfFRp2.ivfTYNl())), xbU7bDUI84.qLLw0g(), xbU7bDUI84.zDWsfFRp(), xbU7bDUI84.ivfTYNl());
            }
            p211gr.XbU7b xbU7bC1pvtY2 = vI3TfJlk.c1pvtY();
            bigIntegerCeTXybVl = xbU7bC1pvtY2 instanceof p211gr.VI3TfJlk ? p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY2).ceTXybVl() : p516qr.MY3jR.zDWsfFRp(xbU7bC1pvtY2).ivfTYNl();
            h8UuVVi = h8UuVVi2;
        }
        return new PGzD6265(bigIntegerCeTXybVl, new H8UuVVi(h8UuVVi, xbU7bDUI84.qLLw0g(), xbU7bDUI84.zDWsfFRp(), xbU7bDUI84.ivfTYNl()));
    }
}
