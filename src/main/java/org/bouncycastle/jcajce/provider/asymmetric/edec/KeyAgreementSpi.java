package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Br.JQAVH;
import Br.Lx1jI;
import Br.VVpVRy;
import Cr.MY3jR;
import Or.AAnYcst;
import Or.CPitRVD;
import Or.Wg91SLQ;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.UjGBKKw;
import org.bouncycastle.crypto.XR9Xco;
import org.bouncycastle.crypto.generators.SFMiYa;
import org.bouncycastle.crypto.generators.U080F;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import p428ns.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {
    private UjGBKKw agreement;
    private RFQ3AA8 dhuSpec;
    private byte[] result;

    public static final class X25519 extends KeyAgreementSpi {
        public X25519() {
            super("X25519");
        }
    }

    public static class X25519UwithSHA256CKDF extends KeyAgreementSpi {
        public X25519UwithSHA256CKDF() {
            super("X25519UwithSHA256CKDF", new MY3jR(Tr.MY3jR.dUI84()));
        }
    }

    public static class X25519UwithSHA256KDF extends KeyAgreementSpi {
        public X25519UwithSHA256KDF() {
            super("X25519UwithSHA256KDF", new U080F(Tr.MY3jR.dUI84()));
        }
    }

    public static final class X25519withSHA256CKDF extends KeyAgreementSpi {
        public X25519withSHA256CKDF() {
            super("X25519withSHA256CKDF", new MY3jR(Tr.MY3jR.dUI84()));
        }
    }

    public static final class X25519withSHA256HKDF extends KeyAgreementSpi {
        public X25519withSHA256HKDF() {
            super("X25519withSHA256HKDF", new SFMiYa(Tr.MY3jR.dUI84()));
        }
    }

    public static final class X25519withSHA256KDF extends KeyAgreementSpi {
        public X25519withSHA256KDF() {
            super("X25519withSHA256KDF", new U080F(Tr.MY3jR.dUI84()));
        }
    }

    public static class X25519withSHA384CKDF extends KeyAgreementSpi {
        public X25519withSHA384CKDF() {
            super("X25519withSHA384CKDF", new MY3jR(Tr.MY3jR.rjljd6i()));
        }
    }

    public static class X25519withSHA512CKDF extends KeyAgreementSpi {
        public X25519withSHA512CKDF() {
            super("X25519withSHA512CKDF", new MY3jR(Tr.MY3jR.rtsRj()));
        }
    }

    public static final class X448 extends KeyAgreementSpi {
        public X448() {
            super("X448");
        }
    }

    public static class X448UwithSHA512CKDF extends KeyAgreementSpi {
        public X448UwithSHA512CKDF() {
            super("X448UwithSHA512CKDF", new MY3jR(Tr.MY3jR.rtsRj()));
        }
    }

    public static class X448UwithSHA512KDF extends KeyAgreementSpi {
        public X448UwithSHA512KDF() {
            super("X448UwithSHA512KDF", new U080F(Tr.MY3jR.rtsRj()));
        }
    }

    public static final class X448withSHA256CKDF extends KeyAgreementSpi {
        public X448withSHA256CKDF() {
            super("X448withSHA256CKDF", new MY3jR(Tr.MY3jR.dUI84()));
        }
    }

    public static class X448withSHA384CKDF extends KeyAgreementSpi {
        public X448withSHA384CKDF() {
            super("X448withSHA384CKDF", new MY3jR(Tr.MY3jR.rjljd6i()));
        }
    }

    public static final class X448withSHA512CKDF extends KeyAgreementSpi {
        public X448withSHA512CKDF() {
            super("X448withSHA512CKDF", new MY3jR(Tr.MY3jR.rtsRj()));
        }
    }

    public static final class X448withSHA512HKDF extends KeyAgreementSpi {
        public X448withSHA512HKDF() {
            super("X448withSHA512HKDF", new SFMiYa(Tr.MY3jR.rtsRj()));
        }
    }

    public static final class X448withSHA512KDF extends KeyAgreementSpi {
        public X448withSHA512KDF() {
            super("X448withSHA512KDF", new U080F(Tr.MY3jR.rtsRj()));
        }
    }

    public static final class XDH extends KeyAgreementSpi {
        public XDH() {
            super("XDH");
        }
    }

    public KeyAgreementSpi(String str) {
        super(wt.U080F.zDWsfFRp("org.bouncycastle.emulate.oracle") ? "XDH" : str, null);
    }

    private UjGBKKw getAgreement(String str) throws InvalidKeyException {
        if (!this.kaAlgorithm.equals("XDH") && !this.kaAlgorithm.startsWith(str)) {
            throw new InvalidKeyException("inappropriate key for " + this.kaAlgorithm);
        }
        int iIndexOf = this.kaAlgorithm.indexOf(85);
        boolean zStartsWith = str.startsWith("X448");
        if (iIndexOf > 0) {
            return zStartsWith ? new VVpVRy(new Lx1jI()) : new VVpVRy(new JQAVH());
        }
        return zStartsWith ? new Lx1jI() : new JQAVH();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] doCalcSecret() {
        return this.result;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public void doInitFromKey(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        if (!(key instanceof PrivateKey)) {
            throw new InvalidKeyException("private XDH key required");
        }
        AAnYcst aAnYcstGeneratePrivateKeyParameter = EdECUtil.generatePrivateKeyParameter((PrivateKey) key);
        if (aAnYcstGeneratePrivateKeyParameter instanceof CPitRVD) {
            str = "X25519";
        } else {
            if (!(aAnYcstGeneratePrivateKeyParameter instanceof Wg91SLQ)) {
                throw new InvalidKeyException("unsupported private key type");
            }
            str = "X448";
        }
        this.agreement = getAgreement(str);
        this.ukmParameters = null;
        this.ukmParametersSalt = null;
        if (algorithmParameterSpec != null) {
            this.agreement.init(aAnYcstGeneratePrivateKeyParameter);
            throw new InvalidAlgorithmParameterException("unknown ParameterSpec");
        }
        this.agreement.init(aAnYcstGeneratePrivateKeyParameter);
        if (this.kdf == null || this.ukmParameters != null) {
            return;
        }
        this.ukmParameters = new byte[0];
    }

    @Override // javax.crypto.KeyAgreementSpi
    public Key engineDoPhase(Key key, boolean z10) throws IllegalStateException, InvalidKeyException {
        if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException("public XDH key required");
        }
        if (this.agreement == null) {
            throw new IllegalStateException(this.kaAlgorithm + " not initialised.");
        }
        if (!z10) {
            throw new IllegalStateException(this.kaAlgorithm + " can only be between two parties.");
        }
        AAnYcst aAnYcstGeneratePublicKeyParameter = EdECUtil.generatePublicKeyParameter((PublicKey) key);
        byte[] bArr = new byte[this.agreement.aXYSYCVY()];
        this.result = bArr;
        this.agreement.eszJ2B0a(aAnYcstGeneratePublicKeyParameter, bArr, 0);
        return null;
    }

    public KeyAgreementSpi(String str, XR9Xco xR9Xco) {
        super(wt.U080F.zDWsfFRp("org.bouncycastle.emulate.oracle") ? "XDH" : str, xR9Xco);
    }
}
