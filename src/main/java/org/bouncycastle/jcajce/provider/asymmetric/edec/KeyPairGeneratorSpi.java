package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Or.AjKBk;
import Or.EY5bX;
import Or.ItX6BnZf;
import Or.ROakya;
import Yr.MY3jR;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.RFQ3AA8;
import org.bouncycastle.crypto.generators.GU39Hcg;
import org.bouncycastle.crypto.generators.H8UuVVi;
import org.bouncycastle.crypto.generators.W7Cnq5;
import org.bouncycastle.crypto.generators.XR9Xco;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import p577ss.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends java.security.KeyPairGeneratorSpi {
    private static final int Ed25519 = 1;
    private static final int Ed448 = 2;
    private static final int EdDSA = -1;
    private static final int X25519 = 3;
    private static final int X448 = 4;
    private static final int XDH = -2;
    private final int algorithmDeclared;
    private int algorithmInitialized;
    private RFQ3AA8 generator;
    private SecureRandom secureRandom;

    public static final class Ed25519 extends KeyPairGeneratorSpi {
        public Ed25519() {
            super(1);
        }
    }

    public static final class Ed448 extends KeyPairGeneratorSpi {
        public Ed448() {
            super(2);
        }
    }

    public static final class EdDSA extends KeyPairGeneratorSpi {
        public EdDSA() {
            super(-1);
        }
    }

    public static final class X25519 extends KeyPairGeneratorSpi {
        public X25519() {
            super(3);
        }
    }

    public static final class X448 extends KeyPairGeneratorSpi {
        public X448() {
            super(4);
        }
    }

    public static final class XDH extends KeyPairGeneratorSpi {
        public XDH() {
            super(-2);
        }
    }

    public KeyPairGeneratorSpi(int i10) {
        this.algorithmDeclared = i10;
        if (getAlgorithmFamily(i10) != i10) {
            this.algorithmInitialized = i10;
        }
    }

    private static int getAlgorithmFamily(int i10) {
        if (i10 == 1 || i10 == 2) {
            return -1;
        }
        if (i10 == 3 || i10 == 4) {
            return -2;
        }
        return i10;
    }

    private static int getAlgorithmForName(String str) throws InvalidAlgorithmParameterException {
        if (str.equalsIgnoreCase("X25519") || str.equals(MY3jR.aXYSYCVY.d3penA())) {
            return 3;
        }
        if (str.equalsIgnoreCase("Ed25519") || str.equals(MY3jR.zDWsfFRp.d3penA())) {
            return 1;
        }
        if (str.equalsIgnoreCase("X448") || str.equals(MY3jR.eLbhX59K.d3penA())) {
            return 4;
        }
        if (str.equalsIgnoreCase("Ed448") || str.equals(MY3jR.ivfTYNl.d3penA())) {
            return 2;
        }
        throw new InvalidAlgorithmParameterException("invalid parameterSpec name: " + str);
    }

    private int getAlgorithmForStrength(int i10) {
        if (i10 == 255 || i10 == 256) {
            int i11 = this.algorithmDeclared;
            if (i11 != -2) {
                if (i11 == -1 || i11 == 1) {
                    return 1;
                }
                if (i11 != 3) {
                    throw new InvalidParameterException("key size not configurable");
                }
            }
            return 3;
        }
        if (i10 != 448) {
            throw new InvalidParameterException("unknown key size");
        }
        int i12 = this.algorithmDeclared;
        if (i12 != -2) {
            if (i12 == -1 || i12 == 2) {
                return 2;
            }
            if (i12 != 4) {
                throw new InvalidParameterException("key size not configurable");
            }
        }
        return 4;
    }

    private static String getNameFromParams(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof ECGenParameterSpec) {
            return ((ECGenParameterSpec) algorithmParameterSpec).getName();
        }
        return algorithmParameterSpec instanceof AAnYcst ? ((AAnYcst) algorithmParameterSpec).eszJ2B0a() : ECUtil.getNameFrom(algorithmParameterSpec);
    }

    private RFQ3AA8 setupGenerator() {
        if (this.secureRandom == null) {
            this.secureRandom = Gyx10a.zDWsfFRp();
        }
        int i10 = this.algorithmInitialized;
        if (i10 == 1) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            w7Cnq5.eszJ2B0a(new ItX6BnZf(this.secureRandom));
            return w7Cnq5;
        }
        if (i10 == 2) {
            GU39Hcg gU39Hcg = new GU39Hcg();
            gU39Hcg.eszJ2B0a(new EY5bX(this.secureRandom));
            return gU39Hcg;
        }
        if (i10 == 3) {
            XR9Xco xR9Xco = new XR9Xco();
            xR9Xco.eszJ2B0a(new ROakya(this.secureRandom));
            return xR9Xco;
        }
        if (i10 != 4) {
            throw new IllegalStateException("generator not correctly initialized");
        }
        H8UuVVi h8UuVVi = new H8UuVVi();
        h8UuVVi.eszJ2B0a(new AjKBk(this.secureRandom));
        return h8UuVVi;
    }

    @Override // java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        if (this.algorithmInitialized == 0) {
            throw new IllegalStateException("generator not correctly initialized");
        }
        if (this.generator == null) {
            this.generator = setupGenerator();
        }
        org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair = this.generator.generateKeyPair();
        int i10 = this.algorithmInitialized;
        if (i10 == 1 || i10 == 2) {
            return new KeyPair(new BCEdDSAPublicKey(aAnYcstGenerateKeyPair.aXYSYCVY()), new BCEdDSAPrivateKey(aAnYcstGenerateKeyPair.eszJ2B0a()));
        }
        if (i10 == 3 || i10 == 4) {
            return new KeyPair(new BCXDHPublicKey(aAnYcstGenerateKeyPair.aXYSYCVY()), new BCXDHPrivateKey(aAnYcstGenerateKeyPair.eszJ2B0a()));
        }
        throw new IllegalStateException("generator not correctly initialized");
    }

    @Override // java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        this.algorithmInitialized = getAlgorithmForStrength(i10);
        this.secureRandom = secureRandom;
        this.generator = null;
    }

    @Override // java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String nameFromParams = getNameFromParams(algorithmParameterSpec);
        if (nameFromParams == null) {
            throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + algorithmParameterSpec);
        }
        int algorithmForName = getAlgorithmForName(nameFromParams);
        int i10 = this.algorithmDeclared;
        if (i10 != algorithmForName && i10 != getAlgorithmFamily(algorithmForName)) {
            throw new InvalidAlgorithmParameterException("parameterSpec for wrong curve type");
        }
        this.algorithmInitialized = algorithmForName;
        this.secureRandom = secureRandom;
        this.generator = null;
    }
}
