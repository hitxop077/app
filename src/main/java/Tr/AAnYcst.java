package Tr;

import Or.GMtmhHQ;
import Or.Gyx10a;
import Or.IMpOqqn;
import Or.NUIvmoc;
import Or.PGzD6265;
import Or.PNhZ1c;
import Or.ZKBAd;
import java.math.BigInteger;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.VI3TfJlk;
import p486pr.O5Z56VT6;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final byte[] eszJ2B0a = AXWzg4r.dUI84("openssh-key-v1\u0000");

    public static byte[] aXYSYCVY(Or.AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            throw new IllegalArgumentException("param is null");
        }
        if (aAnYcst instanceof PNhZ1c) {
            return XbU7b.eszJ2B0a(aAnYcst).c1pvtY().toASN1Primitive().getEncoded();
        }
        if (aAnYcst instanceof PGzD6265) {
            return XbU7b.eszJ2B0a(aAnYcst).c1pvtY().toASN1Primitive().getEncoded();
        }
        if (aAnYcst instanceof NUIvmoc) {
            NUIvmoc nUIvmoc = (NUIvmoc) aAnYcst;
            Gyx10a gyx10aAXYSYCVY = nUIvmoc.aXYSYCVY();
            p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
            w7Cnq5.eszJ2B0a(new VI3TfJlk(0L));
            w7Cnq5.eszJ2B0a(new VI3TfJlk(gyx10aAXYSYCVY.aXYSYCVY()));
            w7Cnq5.eszJ2B0a(new VI3TfJlk(gyx10aAXYSYCVY.eLbhX59K()));
            w7Cnq5.eszJ2B0a(new VI3TfJlk(gyx10aAXYSYCVY.eszJ2B0a()));
            w7Cnq5.eszJ2B0a(new VI3TfJlk(gyx10aAXYSYCVY.eszJ2B0a().modPow(nUIvmoc.eLbhX59K(), gyx10aAXYSYCVY.aXYSYCVY())));
            w7Cnq5.eszJ2B0a(new VI3TfJlk(nUIvmoc.eLbhX59K()));
            try {
                return new FjjWA4N(w7Cnq5).getEncoded();
            } catch (Exception e10) {
                throw new IllegalStateException("unable to encode DSAPrivateKeyParameters " + e10.getMessage());
            }
        }
        if (!(aAnYcst instanceof GMtmhHQ)) {
            throw new IllegalArgumentException("unable to convert " + aAnYcst.getClass().getName() + " to openssh private key");
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) aAnYcst;
        ZKBAd zKBAdAXYSYCVY = gMtmhHQ.aXYSYCVY();
        JQAVH jqavh = new JQAVH();
        jqavh.dUI84(eszJ2B0a);
        jqavh.oZ7qYn("none");
        jqavh.oZ7qYn("none");
        jqavh.oZ7qYn("");
        jqavh.zDWsfFRp(1);
        jqavh.osx7Pl0E(RFQ3AA8.eszJ2B0a(zKBAdAXYSYCVY));
        JQAVH jqavh2 = new JQAVH();
        int iNextInt = org.bouncycastle.crypto.Gyx10a.zDWsfFRp().nextInt();
        jqavh2.zDWsfFRp(iNextInt);
        jqavh2.zDWsfFRp(iNextInt);
        jqavh2.oZ7qYn("ssh-ed25519");
        byte[] encoded = zKBAdAXYSYCVY.getEncoded();
        jqavh2.osx7Pl0E(encoded);
        jqavh2.osx7Pl0E(wt.MY3jR.mTWLV(gMtmhHQ.getEncoded(), encoded));
        jqavh2.oZ7qYn("");
        jqavh.osx7Pl0E(jqavh2.aXYSYCVY());
        return jqavh.eszJ2B0a();
    }

    public static Or.AAnYcst eLbhX59K(byte[] bArr) {
        Or.AAnYcst pNhZ1c = null;
        if (bArr[0] == 48) {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(bArr);
            if (aliKj1IEgsKh.size() == 6) {
                if (eszJ2B0a(aliKj1IEgsKh) && ((VI3TfJlk) aliKj1IEgsKh.ceTXybVl(0)).egsKh().equals(wt.AAnYcst.eszJ2B0a)) {
                    pNhZ1c = new NUIvmoc(((VI3TfJlk) aliKj1IEgsKh.ceTXybVl(5)).egsKh(), new Gyx10a(((VI3TfJlk) aliKj1IEgsKh.ceTXybVl(1)).egsKh(), ((VI3TfJlk) aliKj1IEgsKh.ceTXybVl(2)).egsKh(), ((VI3TfJlk) aliKj1IEgsKh.ceTXybVl(3)).egsKh()));
                }
            } else if (aliKj1IEgsKh.size() == 9) {
                if (eszJ2B0a(aliKj1IEgsKh) && ((VI3TfJlk) aliKj1IEgsKh.ceTXybVl(0)).egsKh().equals(wt.AAnYcst.eszJ2B0a)) {
                    O5Z56VT6 o5z56vt6QLLw0g = O5Z56VT6.qLLw0g(aliKj1IEgsKh);
                    pNhZ1c = new PNhZ1c(o5z56vt6QLLw0g.q1ORKN(), o5z56vt6QLLw0g.c1pvtY(), o5z56vt6QLLw0g.sMxPLer(), o5z56vt6QLLw0g.yxejkub(), o5z56vt6QLLw0g.mTWLV(), o5z56vt6QLLw0g.ivfTYNl(), o5z56vt6QLLw0g.dUI84(), o5z56vt6QLLw0g.zDWsfFRp());
                }
            } else if (aliKj1IEgsKh.size() == 4 && (aliKj1IEgsKh.ceTXybVl(3) instanceof AfGFIA) && (aliKj1IEgsKh.ceTXybVl(2) instanceof AfGFIA)) {
                p516qr.MY3jR mY3jRZDWsfFRp = p516qr.MY3jR.zDWsfFRp(aliKj1IEgsKh);
                JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(mY3jRZDWsfFRp.qLLw0g());
                pNhZ1c = new PGzD6265(mY3jRZDWsfFRp.ivfTYNl(), new IMpOqqn(jmXmcSiSgXstV, p725xr.RFQ3AA8.zDWsfFRp(jmXmcSiSgXstV)));
            }
        } else {
            HicDZW hicDZW = new HicDZW(eszJ2B0a, bArr);
            if (!"none".equals(hicDZW.osx7Pl0E())) {
                throw new IllegalStateException("encrypted keys not supported");
            }
            hicDZW.oZ7qYn();
            hicDZW.oZ7qYn();
            if (hicDZW.dUI84() != 1) {
                throw new IllegalStateException("multiple keys not supported");
            }
            RFQ3AA8.eLbhX59K(hicDZW.eLbhX59K());
            byte[] bArrZDWsfFRp = hicDZW.zDWsfFRp();
            if (hicDZW.eszJ2B0a()) {
                throw new IllegalArgumentException("decoded key has trailing data");
            }
            HicDZW hicDZW2 = new HicDZW(bArrZDWsfFRp);
            if (hicDZW2.dUI84() != hicDZW2.dUI84()) {
                throw new IllegalStateException("private key check values are not the same");
            }
            String strOsx7Pl0E = hicDZW2.osx7Pl0E();
            if ("ssh-ed25519".equals(strOsx7Pl0E)) {
                hicDZW2.eLbhX59K();
                byte[] bArrELbhX59K = hicDZW2.eLbhX59K();
                if (bArrELbhX59K.length != 64) {
                    throw new IllegalStateException("private key value of wrong length");
                }
                pNhZ1c = new GMtmhHQ(bArrELbhX59K, 0);
            } else if (strOsx7Pl0E.startsWith("ecdsa")) {
                JmXmcSi jmXmcSiAXYSYCVY = Lx1jI.aXYSYCVY(AXWzg4r.aXYSYCVY(hicDZW2.eLbhX59K()));
                if (jmXmcSiAXYSYCVY == null) {
                    throw new IllegalStateException("OID not found for: " + strOsx7Pl0E);
                }
                p725xr.GU39Hcg gU39HcgZDWsfFRp = p427nr.MY3jR.zDWsfFRp(jmXmcSiAXYSYCVY);
                if (gU39HcgZDWsfFRp == null) {
                    throw new IllegalStateException("Curve not found for: " + jmXmcSiAXYSYCVY);
                }
                hicDZW2.eLbhX59K();
                pNhZ1c = new PGzD6265(new BigInteger(1, hicDZW2.eLbhX59K()), new IMpOqqn(jmXmcSiAXYSYCVY, gU39HcgZDWsfFRp));
            } else if (strOsx7Pl0E.startsWith("ssh-rsa")) {
                BigInteger bigInteger = new BigInteger(1, hicDZW2.eLbhX59K());
                BigInteger bigInteger2 = new BigInteger(1, hicDZW2.eLbhX59K());
                BigInteger bigInteger3 = new BigInteger(1, hicDZW2.eLbhX59K());
                BigInteger bigInteger4 = new BigInteger(1, hicDZW2.eLbhX59K());
                BigInteger bigInteger5 = new BigInteger(1, hicDZW2.eLbhX59K());
                BigInteger bigInteger6 = new BigInteger(1, hicDZW2.eLbhX59K());
                BigInteger bigInteger7 = wt.AAnYcst.aXYSYCVY;
                pNhZ1c = new PNhZ1c(bigInteger, bigInteger2, bigInteger3, bigInteger5, bigInteger6, bigInteger3.remainder(bigInteger5.subtract(bigInteger7)), bigInteger3.remainder(bigInteger6.subtract(bigInteger7)), bigInteger4);
            }
            hicDZW2.oZ7qYn();
            if (hicDZW2.eszJ2B0a()) {
                throw new IllegalArgumentException("private key block has trailing data");
            }
        }
        if (pNhZ1c != null) {
            return pNhZ1c;
        }
        throw new IllegalArgumentException("unable to parse key");
    }

    public static boolean eszJ2B0a(AliKj1I aliKj1I) {
        for (int i10 = 0; i10 < aliKj1I.size(); i10++) {
            if (!(aliKj1I.ceTXybVl(i10) instanceof VI3TfJlk)) {
                return false;
            }
        }
        return true;
    }
}
