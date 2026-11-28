package Tr;

import Or.AfGFIA;
import Or.AliKj1I;
import Or.BcXKTU;
import Or.FtRxP0tp;
import Or.Gyx10a;
import Or.H8UuVVi;
import Or.IMpOqqn;
import Or.O5Z56VT6;
import Or.UjGBKKw;
import Or.UvR31Td;
import Or.XR9Xco;
import Or.ZIAa4n;
import Or.ZKBAd;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p486pr.AXWzg4r;
import p696wr.AL02fFI;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public abstract class W7Cnq5 {
    public static Map eszJ2B0a;

    public static class AAnYcst extends VVpVRy {
        public AAnYcst() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            p486pr.LNd998w lNd998wIvfTYNl = p486pr.LNd998w.ivfTYNl(o0DWnU.zDWsfFRp().qLLw0g());
            VI3TfJlk vI3TfJlk = (VI3TfJlk) o0DWnU.qLLw0g();
            BigInteger bigIntegerDUI84 = lNd998wIvfTYNl.dUI84();
            return new Or.Bv3FS(vI3TfJlk.ceTXybVl(), new Or.JQAVH(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp(), null, bigIntegerDUI84 == null ? 0 : bigIntegerDUI84.intValue()));
        }
    }

    public static class Bv3FS extends VVpVRy {
        public Bv3FS() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            AXWzg4r aXWzg4rZDWsfFRp = AXWzg4r.zDWsfFRp(o0DWnU.qLLw0g());
            return new FtRxP0tp(false, aXWzg4rZDWsfFRp.ivfTYNl(), aXWzg4rZDWsfFRp.dUI84());
        }
    }

    public static class GU39Hcg extends VVpVRy {
        public GU39Hcg() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            return new AfGFIA(W7Cnq5.ivfTYNl(o0DWnU, obj));
        }
    }

    public static class HicDZW extends VVpVRy {
        public HicDZW() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            p273is.MY3jR mY3jRIvfTYNl = p273is.MY3jR.ivfTYNl(o0DWnU.zDWsfFRp().qLLw0g());
            return new UvR31Td(((VI3TfJlk) o0DWnU.qLLw0g()).ceTXybVl(), new UjGBKKw(mY3jRIvfTYNl.dUI84(), mY3jRIvfTYNl.zDWsfFRp()));
        }
    }

    public static class JQAVH extends VVpVRy {
        public JQAVH() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            p334kr.XbU7b xbU7bDUI84 = p334kr.XbU7b.dUI84(o0DWnU.zDWsfFRp().qLLw0g());
            JmXmcSi jmXmcSiQLLw0g = xbU7bDUI84.qLLw0g();
            H8UuVVi h8UuVVi = new H8UuVVi(new IMpOqqn(jmXmcSiQLLw0g, p334kr.AAnYcst.qLLw0g(jmXmcSiQLLw0g)), jmXmcSiQLLw0g, xbU7bDUI84.zDWsfFRp(), xbU7bDUI84.ivfTYNl());
            try {
                byte[] bArrEgsKh = ((Jg4Z0Io9) o0DWnU.qLLw0g()).egsKh();
                if (bArrEgsKh.length != 64) {
                    throw new IllegalArgumentException("invalid length for GOST3410_2001 public key");
                }
                byte[] bArr = new byte[65];
                bArr[0] = 4;
                for (int i10 = 1; i10 <= 32; i10++) {
                    bArr[i10] = bArrEgsKh[32 - i10];
                    bArr[i10 + 32] = bArrEgsKh[64 - i10];
                }
                return new AliKj1I(h8UuVVi.eszJ2B0a().qLLw0g(bArr), h8UuVVi);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering GOST3410_2001 public key");
            }
        }
    }

    public static class LNd998w extends VVpVRy {
        public LNd998w() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            Gyx10a gyx10a;
            VI3TfJlk vI3TfJlk = (VI3TfJlk) o0DWnU.qLLw0g();
            p211gr.XbU7b xbU7bQLLw0g = o0DWnU.zDWsfFRp().qLLw0g();
            if (xbU7bQLLw0g != null) {
                p696wr.Gyx10a gyx10aIvfTYNl = p696wr.Gyx10a.ivfTYNl(xbU7bQLLw0g.toASN1Primitive());
                gyx10a = new Gyx10a(gyx10aIvfTYNl.dUI84(), gyx10aIvfTYNl.qLLw0g(), gyx10aIvfTYNl.zDWsfFRp());
            } else {
                gyx10a = null;
            }
            return new O5Z56VT6(vI3TfJlk.ceTXybVl(), gyx10a);
        }
    }

    public static class Lx1jI extends VVpVRy {
        public Lx1jI() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            p696wr.AAnYcst aAnYcstZDWsfFRp = o0DWnU.zDWsfFRp();
            JmXmcSi jmXmcSiZDWsfFRp = aAnYcstZDWsfFRp.zDWsfFRp();
            p334kr.XbU7b xbU7bDUI84 = p334kr.XbU7b.dUI84(aAnYcstZDWsfFRp.qLLw0g());
            JmXmcSi jmXmcSiQLLw0g = xbU7bDUI84.qLLw0g();
            H8UuVVi h8UuVVi = new H8UuVVi(new IMpOqqn(jmXmcSiQLLw0g, p334kr.AAnYcst.qLLw0g(jmXmcSiQLLw0g)), jmXmcSiQLLw0g, xbU7bDUI84.zDWsfFRp(), xbU7bDUI84.ivfTYNl());
            try {
                Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) o0DWnU.qLLw0g();
                int i10 = jmXmcSiZDWsfFRp.mTWLV(p304js.MY3jR.oZ7qYn) ? 64 : 32;
                int i11 = i10 * 2;
                byte[] bArrEgsKh = jg4Z0Io9.egsKh();
                if (bArrEgsKh.length != i11) {
                    throw new IllegalArgumentException("invalid length for GOST3410_2012 public key");
                }
                byte[] bArr = new byte[i11 + 1];
                bArr[0] = 4;
                for (int i12 = 1; i12 <= i10; i12++) {
                    bArr[i12] = bArrEgsKh[i10 - i12];
                    bArr[i12 + i10] = bArrEgsKh[i11 - i12];
                }
                return new AliKj1I(h8UuVVi.eszJ2B0a().qLLw0g(bArr), h8UuVVi);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering GOST3410_2012 public key");
            }
        }
    }

    public static class N1vNRFSd extends VVpVRy {
        public N1vNRFSd() {
            super();
        }

        public final void aXYSYCVY(byte[] bArr) {
            for (int i10 = 0; i10 < bArr.length / 2; i10++) {
                byte b10 = bArr[i10];
                bArr[i10] = bArr[(bArr.length - 1) - i10];
                bArr[(bArr.length - 1) - i10] = b10;
            }
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            XR9Xco xR9Xco;
            p696wr.AAnYcst aAnYcstZDWsfFRp = o0DWnU.zDWsfFRp();
            JmXmcSi jmXmcSiZDWsfFRp = aAnYcstZDWsfFRp.zDWsfFRp();
            p576sr.LNd998w lNd998wQLLw0g = p576sr.LNd998w.qLLw0g(aAnYcstZDWsfFRp.qLLw0g());
            try {
                byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(((Jg4Z0Io9) o0DWnU.qLLw0g()).egsKh());
                JmXmcSi jmXmcSi = p576sr.XbU7b.aXYSYCVY;
                if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi)) {
                    aXYSYCVY(bArrOZ7qYn);
                }
                if (lNd998wQLLw0g.yxejkub()) {
                    xR9Xco = p576sr.RFQ3AA8.eszJ2B0a(lNd998wQLLw0g.q1ORKN());
                } else {
                    p576sr.AAnYcst aAnYcstDUI84 = lNd998wQLLw0g.dUI84();
                    byte[] bArrIvfTYNl = aAnYcstDUI84.ivfTYNl();
                    if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi)) {
                        aXYSYCVY(bArrIvfTYNl);
                    }
                    BigInteger bigInteger = new BigInteger(1, bArrIvfTYNl);
                    p576sr.MY3jR mY3jRDUI84 = aAnYcstDUI84.dUI84();
                    p638us.N1vNRFSd.C2289N1vNRFSd c2289N1vNRFSd = new p638us.N1vNRFSd.C2289N1vNRFSd(mY3jRDUI84.q1ORKN(), mY3jRDUI84.ivfTYNl(), mY3jRDUI84.dUI84(), mY3jRDUI84.qLLw0g(), aAnYcstDUI84.zDWsfFRp(), bigInteger, (BigInteger) null, (BigInteger) null);
                    byte[] bArrQLLw0g = aAnYcstDUI84.qLLw0g();
                    if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi)) {
                        aXYSYCVY(bArrQLLw0g);
                    }
                    xR9Xco = new XR9Xco(c2289N1vNRFSd, p576sr.N1vNRFSd.eszJ2B0a(c2289N1vNRFSd, bArrQLLw0g), aAnYcstDUI84.yxejkub());
                }
                return new AliKj1I(p576sr.N1vNRFSd.eszJ2B0a(xR9Xco.eszJ2B0a(), bArrOZ7qYn), xR9Xco);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering DSTU public key");
            }
        }
    }

    public static class RFQ3AA8 extends VVpVRy {
        public RFQ3AA8() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            BigInteger bigIntegerIvfTYNl = p725xr.MY3jR.zDWsfFRp(o0DWnU.qLLw0g()).ivfTYNl();
            p725xr.AAnYcst aAnYcstIvfTYNl = p725xr.AAnYcst.ivfTYNl(o0DWnU.zDWsfFRp().qLLw0g());
            BigInteger bigIntegerQ1ORKN = aAnYcstIvfTYNl.q1ORKN();
            BigInteger bigIntegerZDWsfFRp = aAnYcstIvfTYNl.zDWsfFRp();
            BigInteger bigIntegerYxejkub = aAnYcstIvfTYNl.yxejkub();
            BigInteger bigIntegerDUI84 = aAnYcstIvfTYNl.dUI84() != null ? aAnYcstIvfTYNl.dUI84() : null;
            p725xr.LNd998w lNd998wMTWLV = aAnYcstIvfTYNl.mTWLV();
            return new Or.Bv3FS(bigIntegerIvfTYNl, new Or.JQAVH(bigIntegerQ1ORKN, bigIntegerZDWsfFRp, bigIntegerYxejkub, bigIntegerDUI84, lNd998wMTWLV != null ? new Or.VVpVRy(lNd998wMTWLV.dUI84(), lNd998wMTWLV.ivfTYNl().intValue()) : null));
        }
    }

    public static class SFMiYa extends VVpVRy {
        public SFMiYa() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            return new BcXKTU(W7Cnq5.ivfTYNl(o0DWnU, obj));
        }
    }

    public static class U080F extends VVpVRy {
        public U080F() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            return new ZIAa4n(W7Cnq5.ivfTYNl(o0DWnU, obj));
        }
    }

    public static abstract class VVpVRy {
        public VVpVRy() {
        }

        public abstract Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj);
    }

    /* JADX INFO: renamed from: Tr.W7Cnq5$W7Cnq5, reason: collision with other inner class name */
    public static class C0195W7Cnq5 extends VVpVRy {
        public C0195W7Cnq5() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            return new ZKBAd(W7Cnq5.ivfTYNl(o0DWnU, obj));
        }
    }

    public static class XbU7b extends VVpVRy {
        public XbU7b() {
            super();
        }

        @Override // Tr.W7Cnq5.VVpVRy
        public Or.AAnYcst eszJ2B0a(O0DWnU o0DWnU, Object obj) {
            XR9Xco xR9Xco;
            byte b10;
            p725xr.XbU7b xbU7bZDWsfFRp = p725xr.XbU7b.zDWsfFRp(o0DWnU.zDWsfFRp().qLLw0g());
            if (xbU7bZDWsfFRp.qLLw0g()) {
                JmXmcSi jmXmcSi = (JmXmcSi) xbU7bZDWsfFRp.ivfTYNl();
                p725xr.GU39Hcg byOID = CustomNamedCurves.getByOID(jmXmcSi);
                if (byOID == null) {
                    byOID = p725xr.RFQ3AA8.zDWsfFRp(jmXmcSi);
                }
                xR9Xco = new IMpOqqn(jmXmcSi, byOID);
            } else {
                xR9Xco = xbU7bZDWsfFRp.dUI84() ? (XR9Xco) obj : new XR9Xco(p725xr.GU39Hcg.qLLw0g(xbU7bZDWsfFRp.ivfTYNl()));
            }
            byte[] bArrWtGiK9b = o0DWnU.dUI84().wtGiK9b();
            Jg4Z0Io9 bcXKTU = new p211gr.BcXKTU(bArrWtGiK9b);
            if (bArrWtGiK9b[0] == 4 && bArrWtGiK9b[1] == bArrWtGiK9b.length - 2 && (((b10 = bArrWtGiK9b[2]) == 2 || b10 == 3) && new p725xr.VVpVRy().eszJ2B0a(xR9Xco.eszJ2B0a()) >= bArrWtGiK9b.length - 3)) {
                try {
                    bcXKTU = (Jg4Z0Io9) RkdvoZ.sMxPLer(bArrWtGiK9b);
                } catch (IOException unused) {
                    throw new IllegalArgumentException("error recovering public key");
                }
            }
            return new AliKj1I(new p725xr.JQAVH(xR9Xco.eszJ2B0a(), bcXKTU).zDWsfFRp(), xR9Xco);
        }
    }

    static {
        HashMap map = new HashMap();
        eszJ2B0a = map;
        map.put(p486pr.SFMiYa.gA0EO, new Bv3FS());
        eszJ2B0a.put(p486pr.SFMiYa.ydGaB1bU, new Bv3FS());
        eszJ2B0a.put(AL02fFI.nMgzJAb, new Bv3FS());
        eszJ2B0a.put(p725xr.SFMiYa.csdTuPIG, new RFQ3AA8());
        eszJ2B0a.put(p486pr.SFMiYa.gOqrBax, new AAnYcst());
        eszJ2B0a.put(p725xr.SFMiYa.pVONR3, new LNd998w());
        eszJ2B0a.put(p273is.AAnYcst.zPJpxWz, new LNd998w());
        eszJ2B0a.put(p273is.AAnYcst.q1ORKN, new HicDZW());
        eszJ2B0a.put(p725xr.SFMiYa.eeLOeo0r, new XbU7b());
        eszJ2B0a.put(p334kr.MY3jR.uTIfLNK0, new JQAVH());
        eszJ2B0a.put(p304js.MY3jR.dUI84, new Lx1jI());
        eszJ2B0a.put(p304js.MY3jR.oZ7qYn, new Lx1jI());
        eszJ2B0a.put(p576sr.XbU7b.eLbhX59K, new N1vNRFSd());
        eszJ2B0a.put(p576sr.XbU7b.aXYSYCVY, new N1vNRFSd());
        eszJ2B0a.put(Yr.MY3jR.aXYSYCVY, new SFMiYa());
        eszJ2B0a.put(Yr.MY3jR.eLbhX59K, new U080F());
        eszJ2B0a.put(Yr.MY3jR.zDWsfFRp, new C0195W7Cnq5());
        eszJ2B0a.put(Yr.MY3jR.ivfTYNl, new GU39Hcg());
    }

    public static Or.AAnYcst aXYSYCVY(O0DWnU o0DWnU) {
        if (o0DWnU != null) {
            return eLbhX59K(o0DWnU, null);
        }
        throw new IllegalArgumentException("keyInfo argument null");
    }

    public static Or.AAnYcst eLbhX59K(O0DWnU o0DWnU, Object obj) throws IOException {
        if (o0DWnU == null) {
            throw new IllegalArgumentException("keyInfo argument null");
        }
        p696wr.AAnYcst aAnYcstZDWsfFRp = o0DWnU.zDWsfFRp();
        VVpVRy vVpVRy = (VVpVRy) eszJ2B0a.get(aAnYcstZDWsfFRp.zDWsfFRp());
        if (vVpVRy != null) {
            return vVpVRy.eszJ2B0a(o0DWnU, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + aAnYcstZDWsfFRp.zDWsfFRp());
    }

    public static byte[] ivfTYNl(O0DWnU o0DWnU, Object obj) {
        return o0DWnU.dUI84().ceTXybVl();
    }

    public static Or.AAnYcst zDWsfFRp(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("keyInfoData array null");
        }
        if (bArr.length != 0) {
            return aXYSYCVY(O0DWnU.ivfTYNl(RkdvoZ.sMxPLer(bArr)));
        }
        throw new IllegalArgumentException("keyInfoData array empty");
    }
}
