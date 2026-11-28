package org.bouncycastle.jce.provider;

import Gr.Gyx10a;
import Gr.VI3TfJlk;
import Kr.IMpOqqn;
import Kr.JQAVH;
import Kr.RFQ3AA8;
import Or.D4KLUvX;
import Or.Db8eU7XV;
import Or.IJQvNt;
import Or.VX4rr;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.AXWzg4r;
import org.bouncycastle.crypto.N1vNRFSd;
import org.bouncycastle.crypto.PGzD6265;
import org.bouncycastle.crypto.W7Cnq5;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;

/* JADX INFO: loaded from: classes5.dex */
public class BrokenJCEBlockCipher implements BrokenPBE {
    private Class[] availableSpecs;
    private W7Cnq5 cipher;
    private AlgorithmParameters engineParams;
    private int ivLength;
    private Db8eU7XV ivParam;
    private int pbeHash;
    private int pbeIvSize;
    private int pbeKeySize;
    private int pbeType;

    public static class BrokePBEWithMD5AndDES extends BrokenJCEBlockCipher {
        public BrokePBEWithMD5AndDES() {
            super(new RFQ3AA8(new VI3TfJlk()), 0, 0, 64, 64);
        }
    }

    public static class BrokePBEWithSHA1AndDES extends BrokenJCEBlockCipher {
        public BrokePBEWithSHA1AndDES() {
            super(new RFQ3AA8(new VI3TfJlk()), 0, 1, 64, 64);
        }
    }

    public static class BrokePBEWithSHAAndDES2Key extends BrokenJCEBlockCipher {
        public BrokePBEWithSHAAndDES2Key() {
            super(new RFQ3AA8(new Gyx10a()), 2, 1, 128, 64);
        }
    }

    public static class BrokePBEWithSHAAndDES3Key extends BrokenJCEBlockCipher {
        public BrokePBEWithSHAAndDES3Key() {
            super(new RFQ3AA8(new Gyx10a()), 2, 1, 192, 64);
        }
    }

    public static class OldPBEWithSHAAndDES3Key extends BrokenJCEBlockCipher {
        public OldPBEWithSHAAndDES3Key() {
            super(new RFQ3AA8(new Gyx10a()), 3, 1, 192, 64);
        }
    }

    public static class OldPBEWithSHAAndTwofish extends BrokenJCEBlockCipher {
        public OldPBEWithSHAAndTwofish() {
            super(new RFQ3AA8(new Gr.Db8eU7XV()), 3, 1, 256, 128);
        }
    }

    public BrokenJCEBlockCipher(N1vNRFSd n1vNRFSd) {
        this.availableSpecs = new Class[]{IvParameterSpec.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class};
        this.pbeType = 2;
        this.pbeHash = 1;
        this.ivLength = 0;
        this.engineParams = null;
        this.cipher = new Nr.N1vNRFSd(n1vNRFSd);
    }

    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr3;
        int i13;
        int iOZ7qYn;
        if (i11 != 0) {
            bArr3 = bArr2;
            i13 = i12;
            iOZ7qYn = this.cipher.oZ7qYn(bArr, i10, i11, bArr3, i13);
        } else {
            bArr3 = bArr2;
            i13 = i12;
            iOZ7qYn = 0;
        }
        try {
            return iOZ7qYn + this.cipher.eszJ2B0a(bArr3, i13 + iOZ7qYn);
        } catch (AXWzg4r e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        } catch (PGzD6265 e11) {
            throw new BadPaddingException(e11.getMessage());
        }
    }

    public int engineGetBlockSize() {
        return this.cipher.aXYSYCVY();
    }

    public byte[] engineGetIV() {
        Db8eU7XV db8eU7XV = this.ivParam;
        if (db8eU7XV != null) {
            return db8eU7XV.eszJ2B0a();
        }
        return null;
    }

    public int engineGetKeySize(Key key) {
        return key.getEncoded().length;
    }

    public int engineGetOutputSize(int i10) {
        return this.cipher.eLbhX59K(i10);
    }

    public AlgorithmParameters engineGetParameters() {
        if (this.engineParams == null && this.ivParam != null) {
            String algorithmName = this.cipher.zDWsfFRp().getAlgorithmName();
            if (algorithmName.indexOf(47) >= 0) {
                algorithmName = algorithmName.substring(0, algorithmName.indexOf(47));
            }
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(algorithmName, BouncyCastleProvider.PROVIDER_NAME);
                this.engineParams = algorithmParameters;
                algorithmParameters.init(this.ivParam.eszJ2B0a());
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.engineParams;
    }

    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec = null;
        if (algorithmParameters != null) {
            int i11 = 0;
            while (true) {
                Class[] clsArr = this.availableSpecs;
                if (i11 == clsArr.length) {
                    break;
                }
                try {
                    parameterSpec = algorithmParameters.getParameterSpec(clsArr[i11]);
                    break;
                } catch (Exception unused) {
                    i11++;
                }
            }
            if (parameterSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        }
        this.engineParams = algorithmParameters;
        engineInit(i10, key, parameterSpec, secureRandom);
    }

    public void engineSetMode(String str) {
        String strQ1ORKN = wt.AXWzg4r.q1ORKN(str);
        if (strQ1ORKN.equals("ECB")) {
            this.ivLength = 0;
            this.cipher = new Nr.N1vNRFSd(this.cipher.zDWsfFRp());
            return;
        }
        if (strQ1ORKN.equals("CBC")) {
            this.ivLength = this.cipher.zDWsfFRp().eszJ2B0a();
            this.cipher = new Nr.N1vNRFSd(new RFQ3AA8(this.cipher.zDWsfFRp()));
            return;
        }
        if (strQ1ORKN.startsWith("OFB")) {
            this.ivLength = this.cipher.zDWsfFRp().eszJ2B0a();
            if (strQ1ORKN.length() == 3) {
                this.cipher = new Nr.N1vNRFSd(new IMpOqqn(this.cipher.zDWsfFRp(), this.cipher.aXYSYCVY() * 8));
                return;
            } else {
                this.cipher = new Nr.N1vNRFSd(new IMpOqqn(this.cipher.zDWsfFRp(), Integer.parseInt(strQ1ORKN.substring(3))));
                return;
            }
        }
        if (!strQ1ORKN.startsWith("CFB")) {
            throw new IllegalArgumentException("can't support mode " + str);
        }
        this.ivLength = this.cipher.zDWsfFRp().eszJ2B0a();
        if (strQ1ORKN.length() == 3) {
            this.cipher = new Nr.N1vNRFSd(new Kr.W7Cnq5(this.cipher.zDWsfFRp(), this.cipher.aXYSYCVY() * 8));
        } else {
            this.cipher = new Nr.N1vNRFSd(new Kr.W7Cnq5(this.cipher.zDWsfFRp(), Integer.parseInt(strQ1ORKN.substring(3))));
        }
    }

    public void engineSetPadding(String str) throws NoSuchPaddingException {
        W7Cnq5 n1vNRFSd;
        String strQ1ORKN = wt.AXWzg4r.q1ORKN(str);
        if (strQ1ORKN.equals("NOPADDING")) {
            n1vNRFSd = new W7Cnq5(this.cipher.zDWsfFRp());
        } else if (strQ1ORKN.equals("PKCS5PADDING") || strQ1ORKN.equals("PKCS7PADDING") || strQ1ORKN.equals("ISO10126PADDING")) {
            n1vNRFSd = new Nr.N1vNRFSd(this.cipher.zDWsfFRp());
        } else {
            if (!strQ1ORKN.equals("WITHCTS")) {
                throw new NoSuchPaddingException("Padding " + str + " unknown.");
            }
            n1vNRFSd = new JQAVH(this.cipher.zDWsfFRp());
        }
        this.cipher = n1vNRFSd;
    }

    public Key engineUnwrap(byte[] bArr, String str, int i10) throws InvalidKeyException {
        try {
            byte[] bArrEngineDoFinal = engineDoFinal(bArr, 0, bArr.length);
            if (i10 == 3) {
                return new SecretKeySpec(bArrEngineDoFinal, str);
            }
            try {
                KeyFactory keyFactory = KeyFactory.getInstance(str, BouncyCastleProvider.PROVIDER_NAME);
                if (i10 == 1) {
                    return keyFactory.generatePublic(new X509EncodedKeySpec(bArrEngineDoFinal));
                }
                if (i10 == 2) {
                    return keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrEngineDoFinal));
                }
                throw new InvalidKeyException("Unknown key type " + i10);
            } catch (NoSuchAlgorithmException e10) {
                throw new InvalidKeyException("Unknown key type " + e10.getMessage());
            } catch (NoSuchProviderException e11) {
                throw new InvalidKeyException("Unknown key type " + e11.getMessage());
            } catch (InvalidKeySpecException e12) {
                throw new InvalidKeyException("Unknown key type " + e12.getMessage());
            }
        } catch (BadPaddingException e13) {
            throw new InvalidKeyException(e13.getMessage());
        } catch (IllegalBlockSizeException e14) {
            throw new InvalidKeyException(e14.getMessage());
        }
    }

    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        return this.cipher.oZ7qYn(bArr, i10, i11, bArr2, i12);
    }

    public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] encoded = key.getEncoded();
        if (encoded == null) {
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        }
        try {
            return engineDoFinal(encoded, 0, encoded.length);
        } catch (BadPaddingException e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        }
    }

    public BrokenJCEBlockCipher(N1vNRFSd n1vNRFSd, int i10, int i11, int i12, int i13) {
        this.availableSpecs = new Class[]{IvParameterSpec.class, PBEParameterSpec.class, RC2ParameterSpec.class, RC5ParameterSpec.class};
        this.pbeType = 2;
        this.pbeHash = 1;
        this.ivLength = 0;
        this.engineParams = null;
        this.cipher = new Nr.N1vNRFSd(n1vNRFSd);
        this.pbeType = i10;
        this.pbeHash = i11;
        this.pbeKeySize = i12;
        this.pbeIvSize = i13;
    }

    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = new byte[engineGetOutputSize(i11)];
        int iOZ7qYn = i11 != 0 ? this.cipher.oZ7qYn(bArr, i10, i11, bArr2, 0) : 0;
        try {
            int iEszJ2B0a = iOZ7qYn + this.cipher.eszJ2B0a(bArr2, iOZ7qYn);
            byte[] bArr3 = new byte[iEszJ2B0a];
            System.arraycopy(bArr2, 0, bArr3, 0, iEszJ2B0a);
            return bArr3;
        } catch (AXWzg4r e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        } catch (PGzD6265 e11) {
            throw new BadPaddingException(e11.getMessage());
        }
    }

    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new IllegalArgumentException(e10.getMessage());
        }
    }

    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        int iIvfTYNl = this.cipher.ivfTYNl(i11);
        if (iIvfTYNl <= 0) {
            this.cipher.oZ7qYn(bArr, i10, i11, null, 0);
            return null;
        }
        byte[] bArr2 = new byte[iIvfTYNl];
        this.cipher.oZ7qYn(bArr, i10, i11, bArr2, 0);
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008c A[PHI: r0
  0x008c: PHI (r0v2 org.bouncycastle.crypto.JQAVH) = 
  (r0v1 org.bouncycastle.crypto.JQAVH)
  (r0v1 org.bouncycastle.crypto.JQAVH)
  (r0v3 org.bouncycastle.crypto.JQAVH)
  (r0v3 org.bouncycastle.crypto.JQAVH)
 binds: [B:31:0x00ae, B:33:0x00b2, B:20:0x007a, B:22:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        org.bouncycastle.crypto.JQAVH d4KLUvX;
        org.bouncycastle.crypto.JQAVH jqavh;
        Db8eU7XV db8eU7XV;
        org.bouncycastle.crypto.JQAVH vX4rr;
        if (key instanceof BCPBEKey) {
            org.bouncycastle.crypto.JQAVH jqavhMakePBEParameters = BrokenPBE.Util.makePBEParameters((BCPBEKey) key, algorithmParameterSpec, this.pbeType, this.pbeHash, this.cipher.zDWsfFRp().getAlgorithmName(), this.pbeKeySize, this.pbeIvSize);
            jqavh = jqavhMakePBEParameters;
            if (this.pbeIvSize != 0) {
                this.ivParam = (Db8eU7XV) jqavhMakePBEParameters;
                jqavh = jqavhMakePBEParameters;
            }
        } else {
            if (algorithmParameterSpec == null) {
                vX4rr = new VX4rr(key.getEncoded());
            } else if (algorithmParameterSpec instanceof IvParameterSpec) {
                if (this.ivLength != 0) {
                    Db8eU7XV db8eU7XV2 = new Db8eU7XV(new VX4rr(key.getEncoded()), ((IvParameterSpec) algorithmParameterSpec).getIV());
                    this.ivParam = db8eU7XV2;
                    vX4rr = db8eU7XV2;
                } else {
                    vX4rr = new VX4rr(key.getEncoded());
                }
            } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
                RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
                d4KLUvX = new IJQvNt(key.getEncoded(), rC2ParameterSpec.getEffectiveKeyBits());
                if (rC2ParameterSpec.getIV() == null || this.ivLength == 0) {
                    jqavh = d4KLUvX;
                } else {
                    db8eU7XV = new Db8eU7XV(d4KLUvX, rC2ParameterSpec.getIV());
                    this.ivParam = db8eU7XV;
                    jqavh = db8eU7XV;
                }
            } else {
                if (!(algorithmParameterSpec instanceof RC5ParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("unknown parameter type.");
                }
                RC5ParameterSpec rC5ParameterSpec = (RC5ParameterSpec) algorithmParameterSpec;
                d4KLUvX = new D4KLUvX(key.getEncoded(), rC5ParameterSpec.getRounds());
                if (rC5ParameterSpec.getWordSize() != 32) {
                    throw new IllegalArgumentException("can only accept RC5 word size 32 (at the moment...)");
                }
                if (rC5ParameterSpec.getIV() == null || this.ivLength == 0) {
                    jqavh = d4KLUvX;
                } else {
                    db8eU7XV = new Db8eU7XV(d4KLUvX, rC5ParameterSpec.getIV());
                    this.ivParam = db8eU7XV;
                    jqavh = db8eU7XV;
                }
            }
            jqavh = vX4rr;
        }
        org.bouncycastle.crypto.JQAVH jqavh2 = jqavh;
        if (this.ivLength != 0) {
            boolean z10 = jqavh instanceof Db8eU7XV;
            jqavh2 = jqavh;
            if (!z10) {
                if (secureRandom == null) {
                    secureRandom = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
                }
                if (i10 != 1 && i10 != 3) {
                    throw new InvalidAlgorithmParameterException("no IV set when one expected");
                }
                byte[] bArr = new byte[this.ivLength];
                secureRandom.nextBytes(bArr);
                Db8eU7XV db8eU7XV3 = new Db8eU7XV(jqavh, bArr);
                this.ivParam = db8eU7XV3;
                jqavh2 = db8eU7XV3;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalArgumentException("unknown opmode: " + i10);
                    }
                }
            }
            this.cipher.osx7Pl0E(false, jqavh2);
            return;
        }
        this.cipher.osx7Pl0E(true, jqavh2);
    }
}
