package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Fr.AAnYcst;
import Gr.O0DWnU;
import Or.FtRxP0tp;
import Or.TPlO3;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.MY3jR;
import org.bouncycastle.crypto.PGzD6265;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import p184g0.JD.AKXHYEfN;
import p428ns.Gyx10a;
import p457os.RFQ3AA8;
import p486pr.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class CipherSpi extends BaseCipherSpi {
    private BaseCipherSpi.ErasableOutputStream bOut;
    private MY3jR cipher;
    private AlgorithmParameters engineParams;
    private final RFQ3AA8 helper;
    private JQAVH param;
    private AlgorithmParameterSpec paramSpec;
    private boolean privateKeyOnly;
    private boolean publicKeyOnly;
    private Gyx10a tlsRsaSpec;

    public static class ISO9796d1Padding extends CipherSpi {
        public ISO9796d1Padding() {
            super(new Fr.MY3jR(new O0DWnU()));
        }
    }

    public static class NoPadding extends CipherSpi {
        public NoPadding() {
            super(new O0DWnU());
        }
    }

    public static class OAEPPadding extends CipherSpi {
        public OAEPPadding() {
            super(OAEPParameterSpec.DEFAULT);
        }
    }

    public static class PKCS1v1_5Padding extends CipherSpi {
        public PKCS1v1_5Padding() {
            super(new CustomPKCS1Encoding(new O0DWnU()));
        }
    }

    public static class PKCS1v1_5Padding_PrivateOnly extends CipherSpi {
        public PKCS1v1_5Padding_PrivateOnly() {
            super(false, true, new CustomPKCS1Encoding(new O0DWnU()));
        }
    }

    public static class PKCS1v1_5Padding_PublicOnly extends CipherSpi {
        public PKCS1v1_5Padding_PublicOnly() {
            super(true, false, new CustomPKCS1Encoding(new O0DWnU()));
        }
    }

    public CipherSpi(OAEPParameterSpec oAEPParameterSpec) {
        this.helper = new p457os.MY3jR();
        this.publicKeyOnly = false;
        this.privateKeyOnly = false;
        this.bOut = new BaseCipherSpi.ErasableOutputStream();
        this.param = null;
        try {
            initFromSpec(oAEPParameterSpec);
        } catch (NoSuchPaddingException e10) {
            throw new IllegalArgumentException(e10.getMessage());
        }
    }

    private int getInputLimit() {
        MY3jR mY3jR = this.cipher;
        boolean z10 = mY3jR instanceof O0DWnU;
        int inputBlockSize = mY3jR.getInputBlockSize();
        return z10 ? inputBlockSize + 1 : inputBlockSize;
    }

    private byte[] getOutput() throws BadPaddingException {
        try {
            try {
                try {
                    byte[] bArrProcessBlock = this.cipher.processBlock(this.bOut.getBuf(), 0, this.bOut.size());
                    if (bArrProcessBlock == null) {
                        throw new BadBlockException("unable to decrypt block", null);
                    }
                    this.bOut.erase();
                    return bArrProcessBlock;
                } catch (PGzD6265 e10) {
                    throw new BadBlockException("unable to decrypt block", e10);
                }
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new BadBlockException("unable to decrypt block", e11);
            }
        } catch (Throwable th2) {
            this.bOut.erase();
            throw th2;
        }
    }

    private void initFromSpec(OAEPParameterSpec oAEPParameterSpec) throws NoSuchPaddingException {
        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
        LksRT6 digest = DigestFactory.getDigest(mGF1ParameterSpec.getDigestAlgorithm());
        if (digest != null) {
            this.cipher = new AAnYcst(new O0DWnU(), digest, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
            this.paramSpec = oAEPParameterSpec;
        } else {
            throw new NoSuchPaddingException("no match on OAEP constructor for digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        if (i12 > bArr2.length - engineGetOutputSize(bArr == null ? 0 : i11)) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i10, i11);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i12, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        try {
            return this.cipher.getInputBlockSize();
        } catch (NullPointerException unused) {
            throw new IllegalStateException("RSA Cipher not initialised");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public int engineGetKeySize(Key key) {
        RSAKey rSAKey;
        if (key instanceof RSAPrivateKey) {
            rSAKey = (RSAPrivateKey) key;
        } else {
            if (!(key instanceof RSAPublicKey)) {
                throw new IllegalArgumentException("not an RSA key!");
            }
            rSAKey = (RSAPublicKey) key;
        }
        return rSAKey.getModulus().bitLength();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public int engineGetOutputSize(int i10) {
        try {
            return this.cipher.getOutputBlockSize();
        } catch (NullPointerException unused) {
            throw new IllegalStateException("RSA Cipher not initialised");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
        if (this.engineParams == null && this.paramSpec != null) {
            try {
                AlgorithmParameters algorithmParametersAXYSYCVY = this.helper.aXYSYCVY("OAEP");
                this.engineParams = algorithmParametersAXYSYCVY;
                algorithmParametersAXYSYCVY.init(this.paramSpec);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.engineParams;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(OAEPParameterSpec.class);
            } catch (InvalidParameterSpecException e10) {
                throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + e10.toString(), e10);
            }
        } else {
            parameterSpec = null;
        }
        this.engineParams = algorithmParameters;
        engineInit(i10, key, parameterSpec, secureRandom);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        String strQ1ORKN = AXWzg4r.q1ORKN(str);
        if (strQ1ORKN.equals("NONE") || strQ1ORKN.equals("ECB")) {
            return;
        }
        if (strQ1ORKN.equals("1")) {
            this.privateKeyOnly = true;
            this.publicKeyOnly = false;
        } else if (strQ1ORKN.equals("2")) {
            this.privateKeyOnly = false;
            this.publicKeyOnly = true;
        } else {
            throw new NoSuchAlgorithmException("can't support mode " + str);
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        engineUpdate(bArr, i10, i11);
        return 0;
    }

    public CipherSpi(MY3jR mY3jR) {
        this.helper = new p457os.MY3jR();
        this.publicKeyOnly = false;
        this.privateKeyOnly = false;
        this.bOut = new BaseCipherSpi.ErasableOutputStream();
        this.param = null;
        this.cipher = mY3jR;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException, IOException {
        if (bArr != null) {
            engineUpdate(bArr, i10, i11);
        }
        return getOutput();
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException("Eeeek! " + e10.toString(), e10);
        }
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 > getInputLimit() - this.bOut.size()) {
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        }
        this.bOut.write(bArr, i10, i11);
        return null;
    }

    public CipherSpi(boolean z10, boolean z11, MY3jR mY3jR) {
        this.helper = new p457os.MY3jR();
        this.publicKeyOnly = false;
        this.privateKeyOnly = false;
        this.bOut = new BaseCipherSpi.ErasableOutputStream();
        this.param = null;
        this.publicKeyOnly = z10;
        this.privateKeyOnly = z11;
        this.cipher = mY3jR;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        FtRxP0tp ftRxP0tpGeneratePrivateKeyParameter;
        if (algorithmParameterSpec != null && !(algorithmParameterSpec instanceof OAEPParameterSpec)) {
            throw new InvalidAlgorithmParameterException("unknown parameter type: " + algorithmParameterSpec.getClass().getName());
        }
        if (key instanceof RSAPublicKey) {
            if (this.privateKeyOnly && i10 == 1) {
                throw new InvalidKeyException("mode 1 requires RSAPrivateKey");
            }
            ftRxP0tpGeneratePrivateKeyParameter = RSAUtil.generatePublicKeyParameter((RSAPublicKey) key);
        } else {
            if (!(key instanceof RSAPrivateKey)) {
                throw new InvalidKeyException("unknown key type passed to RSA");
            }
            if (this.publicKeyOnly && i10 == 1) {
                throw new InvalidKeyException("mode 2 requires RSAPublicKey");
            }
            ftRxP0tpGeneratePrivateKeyParameter = RSAUtil.generatePrivateKeyParameter((RSAPrivateKey) key);
        }
        this.param = ftRxP0tpGeneratePrivateKeyParameter;
        if (algorithmParameterSpec instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            this.paramSpec = algorithmParameterSpec;
            if (!oAEPParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1") && !oAEPParameterSpec.getMGFAlgorithm().equals(SFMiYa.myMyVU.d3penA())) {
                throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
            }
            if (!(oAEPParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec)) {
                throw new InvalidAlgorithmParameterException("unkown MGF parameters");
            }
            LksRT6 digest = DigestFactory.getDigest(oAEPParameterSpec.getDigestAlgorithm());
            if (digest == null) {
                throw new InvalidAlgorithmParameterException("no match on digest algorithm: " + oAEPParameterSpec.getDigestAlgorithm());
            }
            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
            LksRT6 digest2 = DigestFactory.getDigest(mGF1ParameterSpec.getDigestAlgorithm());
            if (digest2 == null) {
                throw new InvalidAlgorithmParameterException("no match on MGF digest algorithm: " + mGF1ParameterSpec.getDigestAlgorithm());
            }
            this.cipher = new AAnYcst(new O0DWnU(), digest, digest2, ((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue());
        }
        JQAVH jqavh = this.param;
        this.param = secureRandom != null ? new TPlO3(jqavh, secureRandom) : new TPlO3(jqavh, org.bouncycastle.crypto.Gyx10a.zDWsfFRp());
        this.bOut.reset();
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new InvalidParameterException("unknown opmode " + i10 + " passed to RSA");
                    }
                }
            }
            this.cipher.init(false, this.param);
            return;
        }
        this.cipher.init(true, this.param);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        String strQ1ORKN = AXWzg4r.q1ORKN(str);
        if (strQ1ORKN.equals("NOPADDING")) {
            this.cipher = new O0DWnU();
            return;
        }
        if (strQ1ORKN.equals("PKCS1PADDING")) {
            this.cipher = new CustomPKCS1Encoding(new O0DWnU());
            return;
        }
        if (strQ1ORKN.equals("ISO9796-1PADDING")) {
            this.cipher = new Fr.MY3jR(new O0DWnU());
            return;
        }
        if (strQ1ORKN.equals("OAEPWITHMD5ANDMGF1PADDING")) {
            initFromSpec(new OAEPParameterSpec("MD5", "MGF1", new MGF1ParameterSpec("MD5"), PSource.PSpecified.DEFAULT));
            return;
        }
        if (strQ1ORKN.equals(AKXHYEfN.DEMtvcqJMPpu)) {
            initFromSpec(OAEPParameterSpec.DEFAULT);
            return;
        }
        if (!strQ1ORKN.equals("OAEPWITHSHA1ANDMGF1PADDING") && !strQ1ORKN.equals("OAEPWITHSHA-1ANDMGF1PADDING")) {
            if (!strQ1ORKN.equals("OAEPWITHSHA224ANDMGF1PADDING") && !strQ1ORKN.equals("OAEPWITHSHA-224ANDMGF1PADDING")) {
                if (!strQ1ORKN.equals("OAEPWITHSHA256ANDMGF1PADDING") && !strQ1ORKN.equals("OAEPWITHSHA-256ANDMGF1PADDING")) {
                    if (!strQ1ORKN.equals("OAEPWITHSHA384ANDMGF1PADDING") && !strQ1ORKN.equals("OAEPWITHSHA-384ANDMGF1PADDING")) {
                        if (!strQ1ORKN.equals("OAEPWITHSHA512ANDMGF1PADDING") && !strQ1ORKN.equals("OAEPWITHSHA-512ANDMGF1PADDING")) {
                            if (strQ1ORKN.equals("OAEPWITHSHA3-224ANDMGF1PADDING")) {
                                initFromSpec(new OAEPParameterSpec("SHA3-224", "MGF1", new MGF1ParameterSpec("SHA3-224"), PSource.PSpecified.DEFAULT));
                                return;
                            }
                            if (strQ1ORKN.equals("OAEPWITHSHA3-256ANDMGF1PADDING")) {
                                initFromSpec(new OAEPParameterSpec("SHA3-256", "MGF1", new MGF1ParameterSpec("SHA3-256"), PSource.PSpecified.DEFAULT));
                                return;
                            }
                            if (strQ1ORKN.equals("OAEPWITHSHA3-384ANDMGF1PADDING")) {
                                initFromSpec(new OAEPParameterSpec("SHA3-384", "MGF1", new MGF1ParameterSpec("SHA3-384"), PSource.PSpecified.DEFAULT));
                                return;
                            } else {
                                if (strQ1ORKN.equals("OAEPWITHSHA3-512ANDMGF1PADDING")) {
                                    initFromSpec(new OAEPParameterSpec("SHA3-512", "MGF1", new MGF1ParameterSpec("SHA3-512"), PSource.PSpecified.DEFAULT));
                                    return;
                                }
                                throw new NoSuchPaddingException(str + " unavailable with RSA.");
                            }
                        }
                        initFromSpec(new OAEPParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, PSource.PSpecified.DEFAULT));
                        return;
                    }
                    initFromSpec(new OAEPParameterSpec("SHA-384", "MGF1", MGF1ParameterSpec.SHA384, PSource.PSpecified.DEFAULT));
                    return;
                }
                initFromSpec(new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
                return;
            }
            initFromSpec(new OAEPParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), PSource.PSpecified.DEFAULT));
            return;
        }
        initFromSpec(OAEPParameterSpec.DEFAULT);
    }
}
