package Tr;

import Or.AliKj1I;
import Or.FtRxP0tp;
import Or.Gyx10a;
import Or.IMpOqqn;
import Or.O5Z56VT6;
import Or.ZKBAd;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {
    public static Or.AAnYcst aXYSYCVY(HicDZW hicDZW) {
        Or.AAnYcst zKBAd;
        Or.AAnYcst aliKj1I;
        String strOsx7Pl0E = hicDZW.osx7Pl0E();
        if ("ssh-rsa".equals(strOsx7Pl0E)) {
            zKBAd = new FtRxP0tp(false, hicDZW.aXYSYCVY(), hicDZW.aXYSYCVY());
        } else {
            if ("ssh-dss".equals(strOsx7Pl0E)) {
                aliKj1I = new O5Z56VT6(hicDZW.aXYSYCVY(), new Gyx10a(hicDZW.aXYSYCVY(), hicDZW.aXYSYCVY(), hicDZW.aXYSYCVY()));
            } else if (strOsx7Pl0E.startsWith("ecdsa")) {
                String strOsx7Pl0E2 = hicDZW.osx7Pl0E();
                JmXmcSi jmXmcSiAXYSYCVY = Lx1jI.aXYSYCVY(strOsx7Pl0E2);
                p725xr.GU39Hcg gU39HcgOsx7Pl0E = Lx1jI.osx7Pl0E(jmXmcSiAXYSYCVY);
                if (gU39HcgOsx7Pl0E == null) {
                    throw new IllegalStateException("unable to find curve for " + strOsx7Pl0E + " using curve name " + strOsx7Pl0E2);
                }
                aliKj1I = new AliKj1I(gU39HcgOsx7Pl0E.zDWsfFRp().qLLw0g(hicDZW.eLbhX59K()), new IMpOqqn(jmXmcSiAXYSYCVY, gU39HcgOsx7Pl0E));
            } else if ("ssh-ed25519".equals(strOsx7Pl0E)) {
                byte[] bArrELbhX59K = hicDZW.eLbhX59K();
                if (bArrELbhX59K.length != 32) {
                    throw new IllegalStateException("public key value of wrong length");
                }
                zKBAd = new ZKBAd(bArrELbhX59K, 0);
            } else {
                zKBAd = null;
            }
            zKBAd = aliKj1I;
        }
        if (zKBAd == null) {
            throw new IllegalArgumentException("unable to parse key");
        }
        if (hicDZW.eszJ2B0a()) {
            throw new IllegalArgumentException("decoded key has trailing data");
        }
        return zKBAd;
    }

    public static Or.AAnYcst eLbhX59K(byte[] bArr) {
        return aXYSYCVY(new HicDZW(bArr));
    }

    public static byte[] eszJ2B0a(Or.AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            throw new IllegalArgumentException("cipherParameters was null.");
        }
        if (aAnYcst instanceof FtRxP0tp) {
            if (aAnYcst.eszJ2B0a()) {
                throw new IllegalArgumentException("RSAKeyParamaters was for encryption");
            }
            FtRxP0tp ftRxP0tp = (FtRxP0tp) aAnYcst;
            JQAVH jqavh = new JQAVH();
            jqavh.oZ7qYn("ssh-rsa");
            jqavh.ivfTYNl(ftRxP0tp.aXYSYCVY());
            jqavh.ivfTYNl(ftRxP0tp.zDWsfFRp());
            return jqavh.eszJ2B0a();
        }
        if (aAnYcst instanceof AliKj1I) {
            JQAVH jqavh2 = new JQAVH();
            AliKj1I aliKj1I = (AliKj1I) aAnYcst;
            String strZDWsfFRp = Lx1jI.zDWsfFRp(aliKj1I.aXYSYCVY());
            if (strZDWsfFRp == null) {
                throw new IllegalArgumentException("unable to derive ssh curve name for " + aliKj1I.aXYSYCVY().eszJ2B0a().getClass().getName());
            }
            jqavh2.oZ7qYn("ecdsa-sha2-" + strZDWsfFRp);
            jqavh2.oZ7qYn(strZDWsfFRp);
            jqavh2.osx7Pl0E(aliKj1I.eLbhX59K().q1ORKN(false));
            return jqavh2.eszJ2B0a();
        }
        if (aAnYcst instanceof O5Z56VT6) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) aAnYcst;
            Gyx10a gyx10aAXYSYCVY = o5z56vt6.aXYSYCVY();
            JQAVH jqavh3 = new JQAVH();
            jqavh3.oZ7qYn("ssh-dss");
            jqavh3.ivfTYNl(gyx10aAXYSYCVY.aXYSYCVY());
            jqavh3.ivfTYNl(gyx10aAXYSYCVY.eLbhX59K());
            jqavh3.ivfTYNl(gyx10aAXYSYCVY.eszJ2B0a());
            jqavh3.ivfTYNl(o5z56vt6.eLbhX59K());
            return jqavh3.eszJ2B0a();
        }
        if (aAnYcst instanceof ZKBAd) {
            JQAVH jqavh4 = new JQAVH();
            jqavh4.oZ7qYn("ssh-ed25519");
            jqavh4.osx7Pl0E(((ZKBAd) aAnYcst).getEncoded());
            return jqavh4.eszJ2B0a();
        }
        throw new IllegalArgumentException("unable to convert " + aAnYcst.getClass().getName() + " to public key");
    }
}
