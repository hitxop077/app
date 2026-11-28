package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Gr.Gyx10a;
import Gr.ItX6BnZf;
import Jr.W7Cnq5;
import Or.AAnYcst;
import Or.Db8eU7XV;
import Or.RkdvoZ;
import Or.XR9Xco;
import Or.ZQB7k;
import Tr.MY3jR;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import org.bouncycastle.crypto.AliKj1I;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.N1vNRFSd;
import org.bouncycastle.crypto.PGzD6265;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.generators.Lx1jI;
import org.bouncycastle.crypto.generators.U080F;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.IESUtil;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import p457os.RFQ3AA8;
import p577ss.VI3TfJlk;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class IESCipher extends BaseCipherSpi {
    private ByteArrayOutputStream buffer;
    private boolean dhaesMode;
    private ItX6BnZf engine;
    private AlgorithmParameters engineParam;
    private VI3TfJlk engineSpec;
    private final RFQ3AA8 helper;
    private int ivLength;
    private AAnYcst key;
    private AAnYcst otherKeyParameter;
    private SecureRandom random;
    private int state;

    public static class ECIES extends IESCipher {
        public ECIES() {
            this(MY3jR.eLbhX59K(), MY3jR.eLbhX59K());
        }

        public ECIES(LksRT6 lksRT6, LksRT6 lksRT7) {
            super(new ItX6BnZf(new Br.RFQ3AA8(), new U080F(lksRT6), new W7Cnq5(lksRT7)));
        }
    }

    public static class ECIESwithAESCBC extends ECIESwithCipher {
        public ECIESwithAESCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(Gr.MY3jR.uYRSwDm()), 16);
        }
    }

    public static class ECIESwithCipher extends IESCipher {
        public ECIESwithCipher(N1vNRFSd n1vNRFSd, int i10) {
            this(n1vNRFSd, i10, MY3jR.eLbhX59K(), MY3jR.eLbhX59K());
        }

        public ECIESwithCipher(N1vNRFSd n1vNRFSd, int i10, LksRT6 lksRT6, LksRT6 lksRT7) {
            super(new ItX6BnZf(new Br.RFQ3AA8(), new U080F(lksRT6), new W7Cnq5(lksRT7), new Nr.N1vNRFSd(n1vNRFSd)), i10);
        }
    }

    public static class ECIESwithDESedeCBC extends ECIESwithCipher {
        public ECIESwithDESedeCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(new Gyx10a()), 8);
        }
    }

    public static class ECIESwithSHA256 extends ECIES {
        public ECIESwithSHA256() {
            super(MY3jR.dUI84(), MY3jR.dUI84());
        }
    }

    public static class ECIESwithSHA256andAESCBC extends ECIESwithCipher {
        public ECIESwithSHA256andAESCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(Gr.MY3jR.uYRSwDm()), 16, MY3jR.dUI84(), MY3jR.dUI84());
        }
    }

    public static class ECIESwithSHA256andDESedeCBC extends ECIESwithCipher {
        public ECIESwithSHA256andDESedeCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(new Gyx10a()), 8, MY3jR.dUI84(), MY3jR.dUI84());
        }
    }

    public static class ECIESwithSHA384 extends ECIES {
        public ECIESwithSHA384() {
            super(MY3jR.rjljd6i(), MY3jR.rjljd6i());
        }
    }

    public static class ECIESwithSHA384andAESCBC extends ECIESwithCipher {
        public ECIESwithSHA384andAESCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(Gr.MY3jR.uYRSwDm()), 16, MY3jR.rjljd6i(), MY3jR.rjljd6i());
        }
    }

    public static class ECIESwithSHA384andDESedeCBC extends ECIESwithCipher {
        public ECIESwithSHA384andDESedeCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(new Gyx10a()), 8, MY3jR.rjljd6i(), MY3jR.rjljd6i());
        }
    }

    public static class ECIESwithSHA512 extends ECIES {
        public ECIESwithSHA512() {
            super(MY3jR.rtsRj(), MY3jR.rtsRj());
        }
    }

    public static class ECIESwithSHA512andAESCBC extends ECIESwithCipher {
        public ECIESwithSHA512andAESCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(Gr.MY3jR.uYRSwDm()), 16, MY3jR.rtsRj(), MY3jR.rtsRj());
        }
    }

    public static class ECIESwithSHA512andDESedeCBC extends ECIESwithCipher {
        public ECIESwithSHA512andDESedeCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(new Gyx10a()), 8, MY3jR.rtsRj(), MY3jR.rtsRj());
        }
    }

    public IESCipher(ItX6BnZf itX6BnZf) {
        this.helper = new p457os.MY3jR();
        this.state = -1;
        this.buffer = new ByteArrayOutputStream();
        this.engineParam = null;
        this.engineSpec = null;
        this.dhaesMode = false;
        this.otherKeyParameter = null;
        this.engine = itX6BnZf;
        this.ivLength = 0;
    }

    @Override // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i10, i11);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i12, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        org.bouncycastle.crypto.W7Cnq5 w7Cnq5ZDWsfFRp = this.engine.zDWsfFRp();
        if (w7Cnq5ZDWsfFRp == null) {
            return 0;
        }
        return w7Cnq5ZDWsfFRp.aXYSYCVY();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public byte[] engineGetIV() {
        VI3TfJlk vI3TfJlk = this.engineSpec;
        if (vI3TfJlk != null) {
            return vI3TfJlk.ivfTYNl();
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public int engineGetKeySize(Key key) {
        if (key instanceof p547rs.MY3jR) {
            return ((p547rs.MY3jR) key).getParameters().eszJ2B0a().n84TFkA9();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public int engineGetOutputSize(int i10) {
        org.bouncycastle.crypto.W7Cnq5 w7Cnq5ZDWsfFRp;
        if (this.key == null) {
            throw new IllegalStateException("cipher not initialised");
        }
        int macSize = this.engine.osx7Pl0E().getMacSize();
        int iN84TFkA9 = this.otherKeyParameter == null ? (((((RkdvoZ) this.key).aXYSYCVY().eszJ2B0a().n84TFkA9() + 7) / 8) * 2) + 1 : 0;
        int size = this.buffer.size() + i10;
        if (this.engine.zDWsfFRp() == null) {
            int i11 = this.state;
            if (i11 == 2 || i11 == 4) {
                size = (size - macSize) - iN84TFkA9;
            }
        } else {
            int i12 = this.state;
            if (i12 == 1 || i12 == 3) {
                w7Cnq5ZDWsfFRp = this.engine.zDWsfFRp();
            } else {
                if (i12 != 2 && i12 != 4) {
                    throw new IllegalStateException("cipher not initialised");
                }
                w7Cnq5ZDWsfFRp = this.engine.zDWsfFRp();
                size = (size - macSize) - iN84TFkA9;
            }
            size = w7Cnq5ZDWsfFRp.eLbhX59K(size);
        }
        int i13 = this.state;
        if (i13 == 1 || i13 == 3) {
            return macSize + iN84TFkA9 + size;
        }
        if (i13 == 2 || i13 == 4) {
            return size;
        }
        throw new IllegalStateException("cipher not initialised");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
        if (this.engineParam == null && this.engineSpec != null) {
            try {
                AlgorithmParameters algorithmParametersAXYSYCVY = this.helper.aXYSYCVY("IES");
                this.engineParam = algorithmParametersAXYSYCVY;
                algorithmParametersAXYSYCVY.init(this.engineSpec);
            } catch (Exception e10) {
                throw new RuntimeException(e10.toString());
            }
        }
        return this.engineParam;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(VI3TfJlk.class);
            } catch (Exception e10) {
                throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + e10.toString());
            }
        } else {
            parameterSpec = null;
        }
        this.engineParam = algorithmParameters;
        engineInit(i10, key, parameterSpec, secureRandom);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        boolean z10;
        String strQ1ORKN = AXWzg4r.q1ORKN(str);
        if (strQ1ORKN.equals("NONE")) {
            z10 = false;
        } else {
            if (!strQ1ORKN.equals("DHAES")) {
                throw new IllegalArgumentException("can't support mode " + str);
            }
            z10 = true;
        }
        this.dhaesMode = z10;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        String strQ1ORKN = AXWzg4r.q1ORKN(str);
        if (!strQ1ORKN.equals("NOPADDING") && !strQ1ORKN.equals("PKCS5PADDING") && !strQ1ORKN.equals("PKCS7PADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.buffer.write(bArr, i10, i11);
        return 0;
    }

    public IESCipher(ItX6BnZf itX6BnZf, int i10) {
        this.helper = new p457os.MY3jR();
        this.state = -1;
        this.buffer = new ByteArrayOutputStream();
        this.engineParam = null;
        this.engineSpec = null;
        this.dhaesMode = false;
        this.otherKeyParameter = null;
        this.engine = itX6BnZf;
        this.ivLength = i10;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException {
        if (i11 != 0) {
            this.buffer.write(bArr, i10, i11);
        }
        byte[] byteArray = this.buffer.toByteArray();
        this.buffer.reset();
        JQAVH zQB7k = new ZQB7k(this.engineSpec.aXYSYCVY(), this.engineSpec.eLbhX59K(), this.engineSpec.zDWsfFRp(), this.engineSpec.eszJ2B0a());
        byte[] bArrIvfTYNl = this.engineSpec.ivfTYNl();
        if (bArrIvfTYNl != null) {
            zQB7k = new Db8eU7XV(zQB7k, bArrIvfTYNl);
        }
        XR9Xco xR9XcoAXYSYCVY = ((RkdvoZ) this.key).aXYSYCVY();
        AAnYcst aAnYcst = this.otherKeyParameter;
        if (aAnYcst != null) {
            try {
                int i12 = this.state;
                if (i12 == 1 || i12 == 3) {
                    this.engine.rjljd6i(true, aAnYcst, this.key, zQB7k);
                } else {
                    this.engine.rjljd6i(false, this.key, aAnYcst, zQB7k);
                }
                return this.engine.zPJpxWz(byteArray, 0, byteArray.length);
            } catch (Exception e10) {
                throw new BadBlockException("unable to process block", e10);
            }
        }
        int i13 = this.state;
        if (i13 != 1 && i13 != 3) {
            if (i13 != 2 && i13 != 4) {
                throw new IllegalStateException("cipher not initialised");
            }
            try {
                this.engine.dUI84(this.key, zQB7k, new Pr.AAnYcst(xR9XcoAXYSYCVY));
                return this.engine.zPJpxWz(byteArray, 0, byteArray.length);
            } catch (PGzD6265 e11) {
                throw new BadBlockException("unable to process block", e11);
            }
        }
        ECKeyPairGenerator eCKeyPairGenerator = new ECKeyPairGenerator();
        eCKeyPairGenerator.eszJ2B0a(new Or.LksRT6(xR9XcoAXYSYCVY, this.random));
        final boolean zOsx7Pl0E = this.engineSpec.osx7Pl0E();
        try {
            this.engine.oZ7qYn(this.key, zQB7k, new Lx1jI(eCKeyPairGenerator, new AliKj1I() { // from class: org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher.1
                @Override // org.bouncycastle.crypto.AliKj1I
                public byte[] getEncoded(AAnYcst aAnYcst2) {
                    return ((Or.AliKj1I) aAnYcst2).eLbhX59K().q1ORKN(zOsx7Pl0E);
                }
            }));
            return this.engine.zPJpxWz(byteArray, 0, byteArray.length);
        } catch (Exception e12) {
            throw new BadBlockException("unable to process block", e12);
        }
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new IllegalArgumentException("cannot handle supplied parameter spec: " + e10.getMessage());
        }
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        this.buffer.write(bArr, i10, i11);
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        VI3TfJlk vI3TfJlkGuessParameterSpec;
        AAnYcst aAnYcstGeneratePublicKeyParameter;
        this.otherKeyParameter = null;
        if (algorithmParameterSpec == null && this.ivLength == 0) {
            vI3TfJlkGuessParameterSpec = IESUtil.guessParameterSpec(this.engine.zDWsfFRp(), null);
        } else {
            if (!(algorithmParameterSpec instanceof VI3TfJlk)) {
                throw new InvalidAlgorithmParameterException("must be passed IES parameters");
            }
            vI3TfJlkGuessParameterSpec = (VI3TfJlk) algorithmParameterSpec;
        }
        this.engineSpec = vI3TfJlkGuessParameterSpec;
        byte[] bArrIvfTYNl = this.engineSpec.ivfTYNl();
        int i11 = this.ivLength;
        if (i11 != 0 && (bArrIvfTYNl == null || bArrIvfTYNl.length != i11)) {
            throw new InvalidAlgorithmParameterException("NONCE in IES Parameters needs to be " + this.ivLength + " bytes long");
        }
        if (i10 == 1 || i10 == 3) {
            if (!(key instanceof PublicKey)) {
                throw new InvalidKeyException("must be passed recipient's public EC key for encryption");
            }
            aAnYcstGeneratePublicKeyParameter = ECUtils.generatePublicKeyParameter((PublicKey) key);
        } else {
            if (i10 != 2 && i10 != 4) {
                throw new InvalidKeyException("must be passed EC key");
            }
            if (!(key instanceof PrivateKey)) {
                throw new InvalidKeyException("must be passed recipient's private EC key for decryption");
            }
            aAnYcstGeneratePublicKeyParameter = ECUtils.generatePrivateKeyParameter((PrivateKey) key);
        }
        this.key = aAnYcstGeneratePublicKeyParameter;
        this.random = secureRandom;
        this.state = i10;
        this.buffer.reset();
    }
}
