package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Or.AAnYcst;
import Or.AfGFIA;
import Or.BcXKTU;
import Or.GMtmhHQ;
import Or.ZIAa4n;
import Or.ZKBAd;
import Tr.RFQ3AA8;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p428ns.JQAVH;
import p428ns.Lx1jI;
import p428ns.VVpVRy;
import p486pr.VI3TfJlk;
import p696wr.O0DWnU;
import wt.MY3jR;
import xt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi implements AsymmetricKeyInfoConverter {
    private static final byte Ed25519_type = 112;
    private static final byte Ed448_type = 113;
    private static final byte x25519_type = 110;
    private static final byte x448_type = 111;
    String algorithm;
    private final boolean isXdh;
    private final int specificBase;
    static final byte[] x448Prefix = XbU7b.eszJ2B0a("3042300506032b656f033900");
    static final byte[] x25519Prefix = XbU7b.eszJ2B0a("302a300506032b656e032100");
    static final byte[] Ed448Prefix = XbU7b.eszJ2B0a("3043300506032b6571033a00");
    static final byte[] Ed25519Prefix = XbU7b.eszJ2B0a("302a300506032b6570032100");

    public static class Ed25519 extends KeyFactorySpi {
        public Ed25519() {
            super("Ed25519", false, 112);
        }
    }

    public static class Ed448 extends KeyFactorySpi {
        public Ed448() {
            super("Ed448", false, 113);
        }
    }

    public static class EdDSA extends KeyFactorySpi {
        public EdDSA() {
            super("EdDSA", false, 0);
        }
    }

    public static class X25519 extends KeyFactorySpi {
        public X25519() {
            super("X25519", true, 110);
        }
    }

    public static class X448 extends KeyFactorySpi {
        public X448() {
            super("X448", true, 111);
        }
    }

    public static class XDH extends KeyFactorySpi {
        public XDH() {
            super("XDH", true, 0);
        }
    }

    public KeyFactorySpi(String str, boolean z10, int i10) {
        this.algorithm = str;
        this.isXdh = z10;
        this.specificBase = i10;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof JQAVH)) {
            return super.engineGeneratePrivate(keySpec);
        }
        AAnYcst aAnYcstELbhX59K = Tr.AAnYcst.eLbhX59K(((JQAVH) keySpec).getEncoded());
        if (aAnYcstELbhX59K instanceof GMtmhHQ) {
            return new BCEdDSAPrivateKey((GMtmhHQ) aAnYcstELbhX59K);
        }
        throw new IllegalStateException("openssh private key not Ed25519 private key");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            byte[] encoded = ((X509EncodedKeySpec) keySpec).getEncoded();
            int i10 = this.specificBase;
            if (i10 == 0 || i10 == encoded[8]) {
                if (encoded[9] == 5 && encoded[10] == 0) {
                    O0DWnU o0DWnUIvfTYNl = O0DWnU.ivfTYNl(encoded);
                    try {
                        encoded = new O0DWnU(new p696wr.AAnYcst(o0DWnUIvfTYNl.zDWsfFRp().zDWsfFRp()), o0DWnUIvfTYNl.dUI84().wtGiK9b()).eLbhX59K(ASN1Encoding.DER);
                    } catch (IOException e10) {
                        throw new InvalidKeySpecException("attempt to reconstruct key failed: " + e10.getMessage());
                    }
                }
                switch (encoded[8]) {
                    case 110:
                        return new BCXDHPublicKey(x25519Prefix, encoded);
                    case 111:
                        return new BCXDHPublicKey(x448Prefix, encoded);
                    case 112:
                        return new BCEdDSAPublicKey(Ed25519Prefix, encoded);
                    case 113:
                        return new BCEdDSAPublicKey(Ed448Prefix, encoded);
                    default:
                        return super.engineGeneratePublic(keySpec);
                }
            }
        } else {
            if (keySpec instanceof VVpVRy) {
                byte[] encoded2 = ((VVpVRy) keySpec).getEncoded();
                switch (this.specificBase) {
                    case 110:
                        return new BCXDHPublicKey(new BcXKTU(encoded2));
                    case 111:
                        return new BCXDHPublicKey(new ZIAa4n(encoded2));
                    case 112:
                        return new BCEdDSAPublicKey(new ZKBAd(encoded2));
                    case 113:
                        return new BCEdDSAPublicKey(new AfGFIA(encoded2));
                    default:
                        throw new InvalidKeySpecException("factory not a specific type, cannot recognise raw encoding");
                }
            }
            if (keySpec instanceof Lx1jI) {
                AAnYcst aAnYcstELbhX59K = RFQ3AA8.eLbhX59K(((Lx1jI) keySpec).getEncoded());
                if (aAnYcstELbhX59K instanceof ZKBAd) {
                    return new BCEdDSAPublicKey(new byte[0], ((ZKBAd) aAnYcstELbhX59K).getEncoded());
                }
                throw new IllegalStateException("openssh public key not Ed25519 public key");
            }
        }
        return super.engineGeneratePublic(keySpec);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(JQAVH.class) && (key instanceof BCEdDSAPrivateKey)) {
            try {
                return new JQAVH(Tr.AAnYcst.aXYSYCVY(new GMtmhHQ(Jg4Z0Io9.fk0tr(RkdvoZ.sMxPLer(Jg4Z0Io9.fk0tr(AliKj1I.egsKh(key.getEncoded()).ceTXybVl(2)).egsKh())).egsKh())));
            } catch (IOException e10) {
                throw new InvalidKeySpecException(e10.getMessage(), e10.getCause());
            }
        }
        if (!cls.isAssignableFrom(Lx1jI.class) || !(key instanceof BCEdDSAPublicKey)) {
            if (cls.isAssignableFrom(VVpVRy.class)) {
                if (key instanceof p366ls.XbU7b) {
                    return new VVpVRy(((p366ls.XbU7b) key).getUEncoding());
                }
                if (key instanceof p366ls.RFQ3AA8) {
                    return new VVpVRy(((p366ls.RFQ3AA8) key).getPointEncoding());
                }
            }
            return super.engineGetKeySpec(key, cls);
        }
        try {
            byte[] encoded = key.getEncoded();
            byte[] bArr = Ed25519Prefix;
            if (MY3jR.aXYSYCVY(bArr, 0, bArr.length, encoded, 0, encoded.length - 32)) {
                return new Lx1jI(RFQ3AA8.eszJ2B0a(new ZKBAd(encoded, bArr.length)));
            }
            throw new InvalidKeySpecException("Invalid Ed25519 public key encoding");
        } catch (IOException e11) {
            throw new InvalidKeySpecException(e11.getMessage(), e11.getCause());
        }
    }

    @Override // java.security.KeyFactorySpi
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        throw new InvalidKeyException("key type unknown");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
        if (this.isXdh) {
            int i10 = this.specificBase;
            if ((i10 == 0 || i10 == 111) && jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.eLbhX59K)) {
                return new BCXDHPrivateKey(vI3TfJlk);
            }
            int i11 = this.specificBase;
            if ((i11 == 0 || i11 == 110) && jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.aXYSYCVY)) {
                return new BCXDHPrivateKey(vI3TfJlk);
            }
        } else {
            JmXmcSi jmXmcSi = Yr.MY3jR.ivfTYNl;
            if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi) || jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.zDWsfFRp)) {
                int i12 = this.specificBase;
                if ((i12 == 0 || i12 == 113) && jmXmcSiZDWsfFRp.mTWLV(jmXmcSi)) {
                    return new BCEdDSAPrivateKey(vI3TfJlk);
                }
                int i13 = this.specificBase;
                if ((i13 == 0 || i13 == 112) && jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.zDWsfFRp)) {
                    return new BCEdDSAPrivateKey(vI3TfJlk);
                }
            }
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognized");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(O0DWnU o0DWnU) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
        if (this.isXdh) {
            int i10 = this.specificBase;
            if ((i10 == 0 || i10 == 111) && jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.eLbhX59K)) {
                return new BCXDHPublicKey(o0DWnU);
            }
            int i11 = this.specificBase;
            if ((i11 == 0 || i11 == 110) && jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.aXYSYCVY)) {
                return new BCXDHPublicKey(o0DWnU);
            }
        } else {
            JmXmcSi jmXmcSi = Yr.MY3jR.ivfTYNl;
            if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi) || jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.zDWsfFRp)) {
                int i12 = this.specificBase;
                if ((i12 == 0 || i12 == 113) && jmXmcSiZDWsfFRp.mTWLV(jmXmcSi)) {
                    return new BCEdDSAPublicKey(o0DWnU);
                }
                int i13 = this.specificBase;
                if ((i13 == 0 || i13 == 112) && jmXmcSiZDWsfFRp.mTWLV(Yr.MY3jR.zDWsfFRp)) {
                    return new BCEdDSAPublicKey(o0DWnU);
                }
            }
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognized");
    }
}
