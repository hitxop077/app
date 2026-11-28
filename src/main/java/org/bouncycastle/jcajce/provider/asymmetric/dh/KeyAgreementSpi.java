package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Br.AAnYcst;
import Br.GU39Hcg;
import Cr.MY3jR;
import Or.Bv3FS;
import Or.JQAVH;
import Or.Lx1jI;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.LNd998w;
import org.bouncycastle.crypto.XR9Xco;
import org.bouncycastle.crypto.generators.U080F;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import p428ns.HicDZW;
import p428ns.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private RFQ3AA8 dheParameters;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f4112g;
    private final LNd998w mqvAgreement;
    private HicDZW mqvParameters;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f4113p;
    private byte[] result;
    private final AAnYcst unifiedAgreement;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f4114x;

    public static class DHUwithSHA1CKDF extends KeyAgreementSpi {
        public DHUwithSHA1CKDF() {
            super("DHUwithSHA1CKDF", new AAnYcst(), new MY3jR(Tr.MY3jR.eLbhX59K()));
        }
    }

    public static class DHUwithSHA1KDF extends KeyAgreementSpi {
        public DHUwithSHA1KDF() {
            super("DHUwithSHA1KDF", new AAnYcst(), new U080F(Tr.MY3jR.eLbhX59K()));
        }
    }

    public static class DHUwithSHA224CKDF extends KeyAgreementSpi {
        public DHUwithSHA224CKDF() {
            super("DHUwithSHA224CKDF", new AAnYcst(), new MY3jR(Tr.MY3jR.ivfTYNl()));
        }
    }

    public static class DHUwithSHA224KDF extends KeyAgreementSpi {
        public DHUwithSHA224KDF() {
            super("DHUwithSHA224KDF", new AAnYcst(), new U080F(Tr.MY3jR.ivfTYNl()));
        }
    }

    public static class DHUwithSHA256CKDF extends KeyAgreementSpi {
        public DHUwithSHA256CKDF() {
            super("DHUwithSHA256CKDF", new AAnYcst(), new MY3jR(Tr.MY3jR.dUI84()));
        }
    }

    public static class DHUwithSHA256KDF extends KeyAgreementSpi {
        public DHUwithSHA256KDF() {
            super("DHUwithSHA256KDF", new AAnYcst(), new U080F(Tr.MY3jR.dUI84()));
        }
    }

    public static class DHUwithSHA384CKDF extends KeyAgreementSpi {
        public DHUwithSHA384CKDF() {
            super("DHUwithSHA384CKDF", new AAnYcst(), new MY3jR(Tr.MY3jR.rjljd6i()));
        }
    }

    public static class DHUwithSHA384KDF extends KeyAgreementSpi {
        public DHUwithSHA384KDF() {
            super("DHUwithSHA384KDF", new AAnYcst(), new U080F(Tr.MY3jR.rjljd6i()));
        }
    }

    public static class DHUwithSHA512CKDF extends KeyAgreementSpi {
        public DHUwithSHA512CKDF() {
            super("DHUwithSHA512CKDF", new AAnYcst(), new MY3jR(Tr.MY3jR.rtsRj()));
        }
    }

    public static class DHUwithSHA512KDF extends KeyAgreementSpi {
        public DHUwithSHA512KDF() {
            super("DHUwithSHA512KDF", new AAnYcst(), new U080F(Tr.MY3jR.rtsRj()));
        }
    }

    public static class DHwithRFC2631KDF extends KeyAgreementSpi {
        public DHwithRFC2631KDF() {
            super("DHwithRFC2631KDF", new Cr.RFQ3AA8(Tr.MY3jR.eLbhX59K()));
        }
    }

    public static class DHwithSHA1CKDF extends KeyAgreementSpi {
        public DHwithSHA1CKDF() {
            super("DHwithSHA1CKDF", new MY3jR(Tr.MY3jR.eLbhX59K()));
        }
    }

    public static class DHwithSHA1KDF extends KeyAgreementSpi {
        public DHwithSHA1KDF() {
            super("DHwithSHA1CKDF", new U080F(Tr.MY3jR.eLbhX59K()));
        }
    }

    public static class DHwithSHA224CKDF extends KeyAgreementSpi {
        public DHwithSHA224CKDF() {
            super("DHwithSHA224CKDF", new MY3jR(Tr.MY3jR.ivfTYNl()));
        }
    }

    public static class DHwithSHA224KDF extends KeyAgreementSpi {
        public DHwithSHA224KDF() {
            super("DHwithSHA224CKDF", new U080F(Tr.MY3jR.ivfTYNl()));
        }
    }

    public static class DHwithSHA256CKDF extends KeyAgreementSpi {
        public DHwithSHA256CKDF() {
            super("DHwithSHA256CKDF", new MY3jR(Tr.MY3jR.dUI84()));
        }
    }

    public static class DHwithSHA256KDF extends KeyAgreementSpi {
        public DHwithSHA256KDF() {
            super("DHwithSHA256CKDF", new U080F(Tr.MY3jR.dUI84()));
        }
    }

    public static class DHwithSHA384CKDF extends KeyAgreementSpi {
        public DHwithSHA384CKDF() {
            super("DHwithSHA384CKDF", new MY3jR(Tr.MY3jR.rjljd6i()));
        }
    }

    public static class DHwithSHA384KDF extends KeyAgreementSpi {
        public DHwithSHA384KDF() {
            super("DHwithSHA384KDF", new U080F(Tr.MY3jR.rjljd6i()));
        }
    }

    public static class DHwithSHA512CKDF extends KeyAgreementSpi {
        public DHwithSHA512CKDF() {
            super("DHwithSHA512CKDF", new MY3jR(Tr.MY3jR.rtsRj()));
        }
    }

    public static class DHwithSHA512KDF extends KeyAgreementSpi {
        public DHwithSHA512KDF() {
            super("DHwithSHA512KDF", new U080F(Tr.MY3jR.rtsRj()));
        }
    }

    public static class MQVwithSHA1CKDF extends KeyAgreementSpi {
        public MQVwithSHA1CKDF() {
            super("MQVwithSHA1CKDF", new GU39Hcg(), new MY3jR(Tr.MY3jR.eLbhX59K()));
        }
    }

    public static class MQVwithSHA1KDF extends KeyAgreementSpi {
        public MQVwithSHA1KDF() {
            super("MQVwithSHA1KDF", new GU39Hcg(), new U080F(Tr.MY3jR.eLbhX59K()));
        }
    }

    public static class MQVwithSHA224CKDF extends KeyAgreementSpi {
        public MQVwithSHA224CKDF() {
            super("MQVwithSHA224CKDF", new GU39Hcg(), new MY3jR(Tr.MY3jR.ivfTYNl()));
        }
    }

    public static class MQVwithSHA224KDF extends KeyAgreementSpi {
        public MQVwithSHA224KDF() {
            super("MQVwithSHA224KDF", new GU39Hcg(), new U080F(Tr.MY3jR.ivfTYNl()));
        }
    }

    public static class MQVwithSHA256CKDF extends KeyAgreementSpi {
        public MQVwithSHA256CKDF() {
            super("MQVwithSHA256CKDF", new GU39Hcg(), new MY3jR(Tr.MY3jR.dUI84()));
        }
    }

    public static class MQVwithSHA256KDF extends KeyAgreementSpi {
        public MQVwithSHA256KDF() {
            super("MQVwithSHA256KDF", new GU39Hcg(), new U080F(Tr.MY3jR.dUI84()));
        }
    }

    public static class MQVwithSHA384CKDF extends KeyAgreementSpi {
        public MQVwithSHA384CKDF() {
            super("MQVwithSHA384CKDF", new GU39Hcg(), new MY3jR(Tr.MY3jR.rjljd6i()));
        }
    }

    public static class MQVwithSHA384KDF extends KeyAgreementSpi {
        public MQVwithSHA384KDF() {
            super("MQVwithSHA384KDF", new GU39Hcg(), new U080F(Tr.MY3jR.rjljd6i()));
        }
    }

    public static class MQVwithSHA512CKDF extends KeyAgreementSpi {
        public MQVwithSHA512CKDF() {
            super("MQVwithSHA512CKDF", new GU39Hcg(), new MY3jR(Tr.MY3jR.rtsRj()));
        }
    }

    public static class MQVwithSHA512KDF extends KeyAgreementSpi {
        public MQVwithSHA512KDF() {
            super("MQVwithSHA512KDF", new GU39Hcg(), new U080F(Tr.MY3jR.rtsRj()));
        }
    }

    public KeyAgreementSpi() {
        this("Diffie-Hellman", null);
    }

    private Lx1jI generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof DHPrivateKey)) {
            throw new InvalidKeyException("private key not a DHPrivateKey");
        }
        if (privateKey instanceof BCDHPrivateKey) {
            return ((BCDHPrivateKey) privateKey).engineGetKeyParameters();
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) privateKey;
        DHParameterSpec params = dHPrivateKey.getParams();
        return new Lx1jI(dHPrivateKey.getX(), new JQAVH(params.getP(), params.getG(), null, params.getL()));
    }

    private Bv3FS generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof DHPublicKey)) {
            throw new InvalidKeyException("public key not a DHPublicKey");
        }
        if (publicKey instanceof BCDHPublicKey) {
            return ((BCDHPublicKey) publicKey).engineGetKeyParameters();
        }
        DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
        DHParameterSpec params = dHPublicKey.getParams();
        return params instanceof p428ns.AAnYcst ? new Bv3FS(dHPublicKey.getY(), ((p428ns.AAnYcst) params).eszJ2B0a()) : new Bv3FS(dHPublicKey.getY(), new JQAVH(params.getP(), params.getG(), null, params.getL()));
    }

    public byte[] bigIntToBytes(BigInteger bigInteger) {
        return wt.AAnYcst.aXYSYCVY((this.f4113p.bitLength() + 7) / 8, bigInteger);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] doCalcSecret() {
        return this.result;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public void doInitFromKey(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (!(key instanceof DHPrivateKey)) {
            throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey for initialisation");
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
        if (algorithmParameterSpec == null) {
            this.f4113p = dHPrivateKey.getParams().getP();
            this.f4112g = dHPrivateKey.getParams().getG();
        } else {
            if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
                throw new InvalidAlgorithmParameterException("DHKeyAgreement only accepts DHParameterSpec");
            }
            DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
            this.f4113p = dHParameterSpec.getP();
            this.f4112g = dHParameterSpec.getG();
            this.ukmParameters = null;
        }
        BigInteger x10 = dHPrivateKey.getX();
        this.f4114x = x10;
        this.result = bigIntToBytes(x10);
    }

    @Override // javax.crypto.KeyAgreementSpi
    public Key engineDoPhase(Key key, boolean z10) throws IllegalStateException, InvalidKeyException {
        if (this.f4114x == null) {
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        }
        if (!(key instanceof DHPublicKey)) {
            throw new InvalidKeyException("DHKeyAgreement doPhase requires DHPublicKey");
        }
        DHPublicKey dHPublicKey = (DHPublicKey) key;
        if (!dHPublicKey.getParams().getG().equals(this.f4112g) || !dHPublicKey.getParams().getP().equals(this.f4113p)) {
            throw new InvalidKeyException("DHPublicKey not for this KeyAgreement!");
        }
        BigInteger y10 = dHPublicKey.getY();
        if (y10 != null && y10.compareTo(TWO) >= 0) {
            BigInteger bigInteger = this.f4113p;
            BigInteger bigInteger2 = ONE;
            if (y10.compareTo(bigInteger.subtract(bigInteger2)) < 0) {
                if (this.unifiedAgreement != null) {
                    if (!z10) {
                        throw new IllegalStateException("unified Diffie-Hellman can use only two key pairs");
                    }
                    generatePublicKeyParameter((PublicKey) key);
                    throw null;
                }
                if (this.mqvAgreement != null) {
                    if (!z10) {
                        throw new IllegalStateException("MQV Diffie-Hellman can use only two key pairs");
                    }
                    generatePublicKeyParameter((PublicKey) key);
                    throw null;
                }
                BigInteger bigIntegerModPow = y10.modPow(this.f4114x, this.f4113p);
                if (bigIntegerModPow.compareTo(bigInteger2) == 0) {
                    throw new InvalidKeyException("Shared key can't be 1");
                }
                this.result = bigIntToBytes(bigIntegerModPow);
                if (z10) {
                    return null;
                }
                return new BCDHPublicKey(bigIntegerModPow, dHPublicKey.getParams());
            }
        }
        throw new InvalidKeyException("Invalid DH PublicKey");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public int engineGenerateSecret(byte[] bArr, int i10) throws IllegalStateException, ShortBufferException {
        if (this.f4114x != null) {
            return super.engineGenerateSecret(bArr, i10);
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        if (!(key instanceof DHPrivateKey)) {
            throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey");
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
        this.f4113p = dHPrivateKey.getParams().getP();
        this.f4112g = dHPrivateKey.getParams().getG();
        BigInteger x10 = dHPrivateKey.getX();
        this.f4114x = x10;
        this.result = bigIntToBytes(x10);
    }

    public KeyAgreementSpi(String str, AAnYcst aAnYcst, XR9Xco xR9Xco) {
        super(str, xR9Xco);
        this.unifiedAgreement = aAnYcst;
        this.mqvAgreement = null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public SecretKey engineGenerateSecret(String str) throws NoSuchAlgorithmException {
        if (this.f4114x != null) {
            return str.equals("TlsPremasterSecret") ? new SecretKeySpec(BaseAgreementSpi.trimZeroes(this.result), str) : super.engineGenerateSecret(str);
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }

    public KeyAgreementSpi(String str, LNd998w lNd998w, XR9Xco xR9Xco) {
        super(str, xR9Xco);
        this.unifiedAgreement = null;
        this.mqvAgreement = lNd998w;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public byte[] engineGenerateSecret() throws IllegalStateException {
        if (this.f4114x != null) {
            return super.engineGenerateSecret();
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }

    public KeyAgreementSpi(String str, XR9Xco xR9Xco) {
        super(str, xR9Xco);
        this.unifiedAgreement = null;
        this.mqvAgreement = null;
    }
}
