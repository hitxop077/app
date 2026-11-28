package Tr;

import Or.CPitRVD;
import Or.FtRxP0tp;
import Or.GMtmhHQ;
import Or.Gyx10a;
import Or.H8UuVVi;
import Or.IMpOqqn;
import Or.NUIvmoc;
import Or.PGzD6265;
import Or.PNhZ1c;
import Or.Qq2TyU2J;
import Or.Wg91SLQ;
import Or.XR9Xco;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import p211gr.BcXKTU;
import p211gr.CuakH3s9;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p486pr.O5Z56VT6;
import p486pr.SFMiYa;
import p486pr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b {
    public static Set eszJ2B0a;

    static {
        HashSet hashSet = new HashSet(5);
        eszJ2B0a = hashSet;
        hashSet.add(p334kr.MY3jR.c1pvtY);
        eszJ2B0a.add(p334kr.MY3jR.eImdmIyv);
        eszJ2B0a.add(p334kr.MY3jR.mK94T);
        eszJ2B0a.add(p334kr.MY3jR.eTQUrp);
        eszJ2B0a.add(p334kr.MY3jR.nyeBEo);
    }

    public static VI3TfJlk aXYSYCVY(Or.AAnYcst aAnYcst, ItX6BnZf itX6BnZf) {
        p725xr.XbU7b xbU7b;
        BigInteger bigIntegerIvfTYNl;
        JmXmcSi jmXmcSi;
        if (aAnYcst instanceof FtRxP0tp) {
            PNhZ1c pNhZ1c = (PNhZ1c) aAnYcst;
            return new VI3TfJlk(new p696wr.AAnYcst(SFMiYa.gA0EO, ROakya.vo5p9AUA), new O5Z56VT6(pNhZ1c.zDWsfFRp(), pNhZ1c.zPJpxWz(), pNhZ1c.aXYSYCVY(), pNhZ1c.rjljd6i(), pNhZ1c.qLLw0g(), pNhZ1c.dUI84(), pNhZ1c.oZ7qYn(), pNhZ1c.q1ORKN()), itX6BnZf);
        }
        if (aAnYcst instanceof NUIvmoc) {
            NUIvmoc nUIvmoc = (NUIvmoc) aAnYcst;
            Gyx10a gyx10aAXYSYCVY = nUIvmoc.aXYSYCVY();
            return new VI3TfJlk(new p696wr.AAnYcst(p725xr.SFMiYa.pVONR3, new p696wr.Gyx10a(gyx10aAXYSYCVY.aXYSYCVY(), gyx10aAXYSYCVY.eLbhX59K(), gyx10aAXYSYCVY.eszJ2B0a())), new p211gr.VI3TfJlk(nUIvmoc.eLbhX59K()), itX6BnZf);
        }
        if (!(aAnYcst instanceof PGzD6265)) {
            if (aAnYcst instanceof Wg91SLQ) {
                Wg91SLQ wg91SLQ = (Wg91SLQ) aAnYcst;
                return new VI3TfJlk(new p696wr.AAnYcst(Yr.MY3jR.eLbhX59K), new BcXKTU(wg91SLQ.getEncoded()), itX6BnZf, wg91SLQ.aXYSYCVY().getEncoded());
            }
            if (aAnYcst instanceof CPitRVD) {
                CPitRVD cPitRVD = (CPitRVD) aAnYcst;
                return new VI3TfJlk(new p696wr.AAnYcst(Yr.MY3jR.aXYSYCVY), new BcXKTU(cPitRVD.getEncoded()), itX6BnZf, cPitRVD.aXYSYCVY().getEncoded());
            }
            if (aAnYcst instanceof Qq2TyU2J) {
                Qq2TyU2J qq2TyU2J = (Qq2TyU2J) aAnYcst;
                return new VI3TfJlk(new p696wr.AAnYcst(Yr.MY3jR.ivfTYNl), new BcXKTU(qq2TyU2J.getEncoded()), itX6BnZf, qq2TyU2J.aXYSYCVY().getEncoded());
            }
            if (!(aAnYcst instanceof GMtmhHQ)) {
                throw new IOException("key parameters not recognized");
            }
            GMtmhHQ gMtmhHQ = (GMtmhHQ) aAnYcst;
            return new VI3TfJlk(new p696wr.AAnYcst(Yr.MY3jR.zDWsfFRp), new BcXKTU(gMtmhHQ.getEncoded()), itX6BnZf, gMtmhHQ.aXYSYCVY().getEncoded());
        }
        PGzD6265 pGzD6265 = (PGzD6265) aAnYcst;
        XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
        if (xR9XcoAXYSYCVY == null) {
            xbU7b = new p725xr.XbU7b((p211gr.Gyx10a) ROakya.vo5p9AUA);
            bigIntegerIvfTYNl = pGzD6265.eLbhX59K();
        } else {
            if (xR9XcoAXYSYCVY instanceof H8UuVVi) {
                H8UuVVi h8UuVVi = (H8UuVVi) xR9XcoAXYSYCVY;
                p334kr.XbU7b xbU7b2 = new p334kr.XbU7b(h8UuVVi.uTIfLNK0(), h8UuVVi.qLLw0g(), h8UuVVi.q1ORKN());
                int i10 = 32;
                if (eszJ2B0a.contains(xbU7b2.qLLw0g())) {
                    jmXmcSi = p334kr.MY3jR.uTIfLNK0;
                } else {
                    boolean z10 = pGzD6265.eLbhX59K().bitLength() > 256;
                    JmXmcSi jmXmcSi2 = z10 ? p304js.MY3jR.oZ7qYn : p304js.MY3jR.dUI84;
                    i10 = z10 ? 64 : 32;
                    jmXmcSi = jmXmcSi2;
                }
                byte[] bArr = new byte[i10];
                eLbhX59K(bArr, i10, 0, pGzD6265.eLbhX59K());
                return new VI3TfJlk(new p696wr.AAnYcst(jmXmcSi, xbU7b2), new BcXKTU(bArr));
            }
            xbU7b = xR9XcoAXYSYCVY instanceof IMpOqqn ? new p725xr.XbU7b(((IMpOqqn) xR9XcoAXYSYCVY).zPJpxWz()) : new p725xr.XbU7b(new p725xr.GU39Hcg(xR9XcoAXYSYCVY.eszJ2B0a(), new p725xr.JQAVH(xR9XcoAXYSYCVY.aXYSYCVY(), false), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K(), xR9XcoAXYSYCVY.osx7Pl0E()));
            bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
        }
        return new VI3TfJlk(new p696wr.AAnYcst(p725xr.SFMiYa.eeLOeo0r, xbU7b), new p516qr.MY3jR(bigIntegerIvfTYNl.bitLength(), pGzD6265.eLbhX59K(), new CuakH3s9(new p638us.Lx1jI().eszJ2B0a(xR9XcoAXYSYCVY.aXYSYCVY(), pGzD6265.eLbhX59K()).q1ORKN(false)), xbU7b), itX6BnZf);
    }

    public static void eLbhX59K(byte[] bArr, int i10, int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(byteArray, 0, bArr2, i10 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i12 = 0; i12 != i10; i12++) {
            bArr[i11 + i12] = byteArray[(byteArray.length - 1) - i12];
        }
    }

    public static VI3TfJlk eszJ2B0a(Or.AAnYcst aAnYcst) {
        return aXYSYCVY(aAnYcst, null);
    }
}
