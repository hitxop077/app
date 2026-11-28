package Fs;

import Or.FtRxP0tp;
import Or.Gyx10a;
import Or.IMpOqqn;
import Or.O5Z56VT6;
import Or.PGzD6265;
import Or.PNhZ1c;
import Or.QChIE25g;
import Or.UjGBKKw;
import Or.UvR31Td;
import org.bouncycastle.openpgp.NUIvmoc;
import p211gr.BcXKTU;
import p211gr.JmXmcSi;
import p696wr.O0DWnU;
import p754yr.AliKj1I;
import p754yr.GMtmhHQ;
import p754yr.U080F;
import p754yr.VI3TfJlk;
import p754yr.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg {
    public static final org.bouncycastle.openpgp.W7Cnq5 eszJ2B0a = new org.bouncycastle.openpgp.W7Cnq5(8, 7);

    public Or.AAnYcst aXYSYCVY(NUIvmoc nUIvmoc) throws org.bouncycastle.openpgp.XbU7b {
        O0DWnU o0DWnU;
        p754yr.SFMiYa sFMiYa;
        AliKj1I aliKj1IELbhX59K = nUIvmoc.eLbhX59K();
        try {
            int iAXYSYCVY = aliKj1IELbhX59K.aXYSYCVY();
            if (iAXYSYCVY == 1 || iAXYSYCVY == 2 || iAXYSYCVY == 3) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) aliKj1IELbhX59K.zDWsfFRp();
                return new FtRxP0tp(false, gMtmhHQ.aXYSYCVY(), gMtmhHQ.eLbhX59K());
            }
            if (iAXYSYCVY != 22) {
                switch (iAXYSYCVY) {
                    case 16:
                    case 20:
                        p754yr.NUIvmoc nUIvmoc2 = (p754yr.NUIvmoc) aliKj1IELbhX59K.zDWsfFRp();
                        return new UvR31Td(nUIvmoc2.zDWsfFRp(), new UjGBKKw(nUIvmoc2.eLbhX59K(), nUIvmoc2.aXYSYCVY()));
                    case 17:
                        p754yr.JQAVH jqavh = (p754yr.JQAVH) aliKj1IELbhX59K.zDWsfFRp();
                        return new O5Z56VT6(jqavh.ivfTYNl(), new Gyx10a(jqavh.eLbhX59K(), jqavh.zDWsfFRp(), jqavh.aXYSYCVY()));
                    case 18:
                        sFMiYa = (p754yr.Bv3FS) aliKj1IELbhX59K.zDWsfFRp();
                        if (sFMiYa.aXYSYCVY().mTWLV(p303jr.MY3jR.eLbhX59K)) {
                            byte[] bArrELbhX59K = wt.AAnYcst.eLbhX59K(sFMiYa.eLbhX59K());
                            if (bArrELbhX59K.length < 1 || 64 != bArrELbhX59K[0]) {
                                throw new IllegalArgumentException("Invalid Curve25519 public key");
                            }
                            o0DWnU = new O0DWnU(new p696wr.AAnYcst(p365lr.MY3jR.aXYSYCVY), wt.MY3jR.c1pvtY(bArrELbhX59K, 1, bArrELbhX59K.length));
                            break;
                        }
                        return osx7Pl0E(sFMiYa);
                    case 19:
                        sFMiYa = (p754yr.VVpVRy) aliKj1IELbhX59K.zDWsfFRp();
                        return osx7Pl0E(sFMiYa);
                    default:
                        throw new org.bouncycastle.openpgp.XbU7b("unknown public key algorithm encountered");
                }
            }
            byte[] bArrELbhX59K2 = wt.AAnYcst.eLbhX59K(((VI3TfJlk) aliKj1IELbhX59K.zDWsfFRp()).eLbhX59K());
            if (bArrELbhX59K2.length < 1 || 64 != bArrELbhX59K2[0]) {
                throw new IllegalArgumentException("Invalid Ed25519 public key");
            }
            o0DWnU = new O0DWnU(new p696wr.AAnYcst(p365lr.MY3jR.zDWsfFRp), wt.MY3jR.c1pvtY(bArrELbhX59K2, 1, bArrELbhX59K2.length));
            return dUI84(o0DWnU);
        } catch (org.bouncycastle.openpgp.XbU7b e10) {
            throw e10;
        } catch (Exception e11) {
            throw new org.bouncycastle.openpgp.XbU7b("exception constructing public key", e11);
        }
    }

    public final Or.AAnYcst dUI84(O0DWnU o0DWnU) {
        return Tr.W7Cnq5.aXYSYCVY(o0DWnU);
    }

    public final IMpOqqn eLbhX59K(p754yr.SFMiYa sFMiYa) {
        JmXmcSi jmXmcSiAXYSYCVY = sFMiYa.aXYSYCVY();
        p725xr.GU39Hcg gU39HcgIvfTYNl = Lx1jI.ivfTYNl(jmXmcSiAXYSYCVY);
        return new IMpOqqn(jmXmcSiAXYSYCVY, gU39HcgIvfTYNl.zDWsfFRp(), gU39HcgIvfTYNl.ivfTYNl(), gU39HcgIvfTYNl.q1ORKN(), gU39HcgIvfTYNl.dUI84());
    }

    public Or.AAnYcst eszJ2B0a(org.bouncycastle.openpgp.Gyx10a gyx10a) throws org.bouncycastle.openpgp.XbU7b {
        p486pr.VI3TfJlk vI3TfJlk;
        p754yr.SFMiYa sFMiYa;
        U080F u080f;
        AliKj1I aliKj1IELbhX59K = gyx10a.eLbhX59K();
        p754yr.LNd998w lNd998wAXYSYCVY = gyx10a.aXYSYCVY();
        try {
            int iAXYSYCVY = aliKj1IELbhX59K.aXYSYCVY();
            if (iAXYSYCVY == 1 || iAXYSYCVY == 2 || iAXYSYCVY == 3) {
                ZKBAd zKBAd = (ZKBAd) lNd998wAXYSYCVY;
                return new PNhZ1c(zKBAd.eLbhX59K(), ((GMtmhHQ) aliKj1IELbhX59K.zDWsfFRp()).eLbhX59K(), zKBAd.oZ7qYn(), zKBAd.osx7Pl0E(), zKBAd.dUI84(), zKBAd.zDWsfFRp(), zKBAd.ivfTYNl(), zKBAd.aXYSYCVY());
            }
            if (iAXYSYCVY != 22) {
                switch (iAXYSYCVY) {
                    case 16:
                    case 20:
                        p754yr.NUIvmoc nUIvmoc = (p754yr.NUIvmoc) aliKj1IELbhX59K.zDWsfFRp();
                        return new QChIE25g(((p754yr.O5Z56VT6) lNd998wAXYSYCVY).aXYSYCVY(), new UjGBKKw(nUIvmoc.eLbhX59K(), nUIvmoc.aXYSYCVY()));
                    case 17:
                        p754yr.JQAVH jqavh = (p754yr.JQAVH) aliKj1IELbhX59K.zDWsfFRp();
                        return new Or.NUIvmoc(((p754yr.Lx1jI) lNd998wAXYSYCVY).aXYSYCVY(), new Gyx10a(jqavh.eLbhX59K(), jqavh.zDWsfFRp(), jqavh.aXYSYCVY()));
                    case 18:
                        sFMiYa = (p754yr.Bv3FS) aliKj1IELbhX59K.zDWsfFRp();
                        u080f = (U080F) lNd998wAXYSYCVY;
                        if (p303jr.MY3jR.eLbhX59K.mTWLV(sFMiYa.aXYSYCVY())) {
                            vI3TfJlk = new p486pr.VI3TfJlk(new p696wr.AAnYcst(p365lr.MY3jR.aXYSYCVY), new BcXKTU(wt.MY3jR.sVizei(wt.AAnYcst.eLbhX59K(u080f.aXYSYCVY()))));
                            break;
                        }
                        return zDWsfFRp(sFMiYa, u080f);
                    case 19:
                        sFMiYa = (p754yr.VVpVRy) aliKj1IELbhX59K.zDWsfFRp();
                        u080f = (U080F) lNd998wAXYSYCVY;
                        return zDWsfFRp(sFMiYa, u080f);
                    default:
                        throw new org.bouncycastle.openpgp.XbU7b("unknown public key algorithm encountered");
                }
            }
            vI3TfJlk = new p486pr.VI3TfJlk(new p696wr.AAnYcst(p365lr.MY3jR.zDWsfFRp), new BcXKTU(wt.AAnYcst.eLbhX59K(((p754yr.Gyx10a) lNd998wAXYSYCVY).aXYSYCVY())));
            return ivfTYNl(vI3TfJlk);
        } catch (org.bouncycastle.openpgp.XbU7b e10) {
            throw e10;
        } catch (Exception e11) {
            throw new org.bouncycastle.openpgp.XbU7b("Exception constructing key", e11);
        }
    }

    public final Or.AAnYcst ivfTYNl(p486pr.VI3TfJlk vI3TfJlk) {
        return Tr.N1vNRFSd.eszJ2B0a(vI3TfJlk);
    }

    public final Or.AAnYcst osx7Pl0E(p754yr.SFMiYa sFMiYa) {
        IMpOqqn iMpOqqnELbhX59K = eLbhX59K(sFMiYa);
        return new Or.AliKj1I(Lx1jI.zDWsfFRp(sFMiYa.eLbhX59K(), iMpOqqnELbhX59K.eszJ2B0a()), iMpOqqnELbhX59K);
    }

    public final Or.AAnYcst zDWsfFRp(p754yr.SFMiYa sFMiYa, U080F u080f) {
        return new PGzD6265(u080f.aXYSYCVY(), eLbhX59K(sFMiYa));
    }
}
