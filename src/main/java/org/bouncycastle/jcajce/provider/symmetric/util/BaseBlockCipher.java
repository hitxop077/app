package org.bouncycastle.jcajce.provider.symmetric.util;

import Gr.O5Z56VT6;
import Kr.AAnYcst;
import Kr.AliKj1I;
import Kr.Bv3FS;
import Kr.Gyx10a;
import Kr.H8UuVVi;
import Kr.IMpOqqn;
import Kr.ItX6BnZf;
import Kr.LksRT6;
import Kr.NUIvmoc;
import Kr.RkdvoZ;
import Kr.XR9Xco;
import Nr.GU39Hcg;
import Nr.XbU7b;
import Or.D4KLUvX;
import Or.Db8eU7XV;
import Or.IJQvNt;
import Or.MY3jR;
import Or.Q5YIo;
import Or.TPlO3;
import Or.VX4rr;
import Vr.RFQ3AA8;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import kotlin.concurrent.internal.IXFl.pdEt;
import n6gcj6.sMYe.vCeOCsg;
import org.bouncycastle.crypto.AXWzg4r;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.JmXmcSi;
import org.bouncycastle.crypto.N1vNRFSd;
import org.bouncycastle.crypto.PGzD6265;
import org.bouncycastle.crypto.W7Cnq5;
import p211gr.BcXKTU;
import p335ks.HicDZW;
import p428ns.LNd998w;
import p486pr.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class BaseBlockCipher extends BaseWrapCipher implements PBE {
    private static final int BUF_SIZE = 512;
    private static final Class[] availableSpecs = {RC2ParameterSpec.class, RC5ParameterSpec.class, GcmSpecUtil.gcmSpecClass, LNd998w.class, IvParameterSpec.class, PBEParameterSpec.class};
    private MY3jR aeadParams;
    private N1vNRFSd baseEngine;
    private GenericBlockCipher cipher;
    private int digest;
    private BlockCipherProvider engineProvider;
    private boolean fixedIv;
    private int ivLength;
    private Db8eU7XV ivParam;
    private int keySizeInBits;
    private String modeName;
    private boolean padded;
    private String pbeAlgorithm;
    private PBEParameterSpec pbeSpec;
    private int scheme;

    public static class AEADGenericBlockCipher implements GenericBlockCipher {
        private static final Constructor aeadBadTagConstructor;
        private AAnYcst cipher;

        static {
            Class clsLoadClass = ClassUtil.loadClass(BaseBlockCipher.class, "javax.crypto.AEADBadTagException");
            aeadBadTagConstructor = clsLoadClass != null ? findExceptionConstructor(clsLoadClass) : null;
        }

        public AEADGenericBlockCipher(AAnYcst aAnYcst) {
            this.cipher = aAnYcst;
        }

        private static Constructor findExceptionConstructor(Class cls) {
            try {
                return cls.getConstructor(String.class);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException {
            BadPaddingException badPaddingException;
            try {
                return this.cipher.doFinal(bArr, i10);
            } catch (PGzD6265 e10) {
                Constructor constructor = aeadBadTagConstructor;
                if (constructor != null) {
                    try {
                        badPaddingException = (BadPaddingException) constructor.newInstance(e10.getMessage());
                    } catch (Exception unused) {
                        badPaddingException = null;
                    }
                    if (badPaddingException != null) {
                        throw badPaddingException;
                    }
                }
                throw new BadPaddingException(e10.getMessage());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public String getAlgorithmName() {
            AAnYcst aAnYcst = this.cipher;
            return aAnYcst instanceof Kr.MY3jR ? ((Kr.MY3jR) aAnYcst).getUnderlyingCipher().getAlgorithmName() : aAnYcst.getAlgorithmName();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getOutputSize(int i10) {
            return this.cipher.getOutputSize(i10);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public N1vNRFSd getUnderlyingCipher() {
            AAnYcst aAnYcst = this.cipher;
            if (aAnYcst instanceof Kr.MY3jR) {
                return ((Kr.MY3jR) aAnYcst).getUnderlyingCipher();
            }
            return null;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getUpdateOutputSize(int i10) {
            return this.cipher.getUpdateOutputSize(i10);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void init(boolean z10, JQAVH jqavh) throws IllegalArgumentException {
            this.cipher.init(z10, jqavh);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processByte(byte b10, byte[] bArr, int i10) throws AXWzg4r {
            return this.cipher.processByte(b10, bArr, i10);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws AXWzg4r {
            return this.cipher.processBytes(bArr, i10, i11, bArr2, i12);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void updateAAD(byte[] bArr, int i10, int i11) {
            this.cipher.aXYSYCVY(bArr, i10, i11);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public boolean wrapOnNoPadding() {
            return false;
        }
    }

    public static class BufferedFPEBlockCipher implements GenericBlockCipher {
        private Hr.MY3jR cipher;
        private BaseWrapCipher.ErasableOutputStream eOut = new BaseWrapCipher.ErasableOutputStream();

        public BufferedFPEBlockCipher(Hr.MY3jR mY3jR) {
            this.cipher = mY3jR;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException {
            try {
                return this.cipher.ivfTYNl(this.eOut.getBuf(), 0, this.eOut.size(), bArr, i10);
            } finally {
                this.eOut.erase();
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public String getAlgorithmName() {
            return this.cipher.eLbhX59K();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getOutputSize(int i10) {
            return this.eOut.size() + i10;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public N1vNRFSd getUnderlyingCipher() {
            throw new IllegalStateException("not applicable for FPE");
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getUpdateOutputSize(int i10) {
            return 0;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void init(boolean z10, JQAVH jqavh) throws IllegalArgumentException {
            this.cipher.zDWsfFRp(z10, jqavh);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processByte(byte b10, byte[] bArr, int i10) throws AXWzg4r, IOException {
            this.eOut.write(b10);
            return 0;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws AXWzg4r, IOException {
            this.eOut.write(bArr, i10, i11);
            return 0;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void updateAAD(byte[] bArr, int i10, int i11) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public boolean wrapOnNoPadding() {
            return false;
        }
    }

    public static class BufferedGenericBlockCipher implements GenericBlockCipher {
        private W7Cnq5 cipher;

        public BufferedGenericBlockCipher(N1vNRFSd n1vNRFSd) {
            this(n1vNRFSd, new Nr.LNd998w());
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException {
            try {
                return this.cipher.eszJ2B0a(bArr, i10);
            } catch (PGzD6265 e10) {
                throw new BadPaddingException(e10.getMessage());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public String getAlgorithmName() {
            return this.cipher.zDWsfFRp().getAlgorithmName();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getOutputSize(int i10) {
            return this.cipher.eLbhX59K(i10);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public N1vNRFSd getUnderlyingCipher() {
            return this.cipher.zDWsfFRp();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int getUpdateOutputSize(int i10) {
            return this.cipher.ivfTYNl(i10);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void init(boolean z10, JQAVH jqavh) throws IllegalArgumentException {
            this.cipher.osx7Pl0E(z10, jqavh);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processByte(byte b10, byte[] bArr, int i10) throws AXWzg4r {
            return this.cipher.dUI84(b10, bArr, i10);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws AXWzg4r {
            return this.cipher.oZ7qYn(bArr, i10, i11, bArr2, i12);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public void updateAAD(byte[] bArr, int i10, int i11) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher.GenericBlockCipher
        public boolean wrapOnNoPadding() {
            return !(this.cipher instanceof Kr.JQAVH);
        }

        public BufferedGenericBlockCipher(N1vNRFSd n1vNRFSd, Nr.MY3jR mY3jR) {
            this.cipher = new Nr.N1vNRFSd(n1vNRFSd, mY3jR);
        }

        public BufferedGenericBlockCipher(W7Cnq5 w7Cnq5) {
            this.cipher = w7Cnq5;
        }
    }

    public interface GenericBlockCipher {
        int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException;

        String getAlgorithmName();

        int getOutputSize(int i10);

        N1vNRFSd getUnderlyingCipher();

        int getUpdateOutputSize(int i10);

        void init(boolean z10, JQAVH jqavh) throws IllegalArgumentException;

        int processByte(byte b10, byte[] bArr, int i10) throws AXWzg4r;

        int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws AXWzg4r;

        void updateAAD(byte[] bArr, int i10, int i11);

        boolean wrapOnNoPadding();
    }

    public BaseBlockCipher(Kr.MY3jR mY3jR) {
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = mY3jR.getUnderlyingCipher();
        this.ivLength = mY3jR.getAlgorithmName().indexOf("GCM") >= 0 ? 12 : this.baseEngine.eszJ2B0a();
        this.cipher = new AEADGenericBlockCipher(mY3jR);
    }

    private JQAVH adjustParameters(AlgorithmParameterSpec algorithmParameterSpec, JQAVH jqavh) {
        if (jqavh instanceof Db8eU7XV) {
            JQAVH jqavhAXYSYCVY = ((Db8eU7XV) jqavh).aXYSYCVY();
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                Db8eU7XV db8eU7XV = new Db8eU7XV(jqavhAXYSYCVY, ((IvParameterSpec) algorithmParameterSpec).getIV());
                this.ivParam = db8eU7XV;
                return db8eU7XV;
            }
            if (algorithmParameterSpec instanceof LNd998w) {
                LNd998w lNd998w = (LNd998w) algorithmParameterSpec;
                Q5YIo q5YIo = new Q5YIo(jqavh, lNd998w.eLbhX59K());
                if (lNd998w.eszJ2B0a() == null || this.ivLength == 0) {
                    return q5YIo;
                }
                Db8eU7XV db8eU7XV2 = new Db8eU7XV(jqavhAXYSYCVY, lNd998w.eszJ2B0a());
                this.ivParam = db8eU7XV2;
                return db8eU7XV2;
            }
        } else {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                Db8eU7XV db8eU7XV3 = new Db8eU7XV(jqavh, ((IvParameterSpec) algorithmParameterSpec).getIV());
                this.ivParam = db8eU7XV3;
                return db8eU7XV3;
            }
            if (algorithmParameterSpec instanceof LNd998w) {
                LNd998w lNd998w2 = (LNd998w) algorithmParameterSpec;
                Q5YIo q5YIo2 = new Q5YIo(jqavh, lNd998w2.eLbhX59K());
                return (lNd998w2.eszJ2B0a() == null || this.ivLength == 0) ? q5YIo2 : new Db8eU7XV(q5YIo2, lNd998w2.eszJ2B0a());
            }
        }
        return jqavh;
    }

    private boolean isAEADModeName(String str) {
        return "CCM".equals(str) || "EAX".equals(str) || "GCM".equals(str) || "GCM-SIV".equals(str) || "OCB".equals(str);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        byte[] bArr3;
        int i13;
        int iProcessBytes;
        if (engineGetOutputSize(i11) + i12 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        if (i11 != 0) {
            try {
                bArr3 = bArr2;
                i13 = i12;
                iProcessBytes = this.cipher.processBytes(bArr, i10, i11, bArr3, i13);
            } catch (AfGFIA e10) {
                throw new IllegalBlockSizeException(e10.getMessage());
            } catch (AXWzg4r e11) {
                throw new IllegalBlockSizeException(e11.getMessage());
            }
        } else {
            bArr3 = bArr2;
            i13 = i12;
            iProcessBytes = 0;
        }
        return iProcessBytes + this.cipher.doFinal(bArr3, i13 + iProcessBytes);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        N1vNRFSd n1vNRFSd = this.baseEngine;
        if (n1vNRFSd == null) {
            return -1;
        }
        return n1vNRFSd.eszJ2B0a();
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public byte[] engineGetIV() {
        MY3jR mY3jR = this.aeadParams;
        if (mY3jR != null) {
            return mY3jR.zDWsfFRp();
        }
        Db8eU7XV db8eU7XV = this.ivParam;
        if (db8eU7XV != null) {
            return db8eU7XV.eszJ2B0a();
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineGetOutputSize(int i10) {
        return this.cipher.getOutputSize(i10);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
        if (this.engineParams == null) {
            if (this.pbeSpec != null) {
                try {
                    AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance(this.pbeAlgorithm);
                    this.engineParams = algorithmParametersCreateParametersInstance;
                    algorithmParametersCreateParametersInstance.init(this.pbeSpec);
                } catch (Exception unused) {
                    return null;
                }
            } else if (this.aeadParams != null) {
                if (this.baseEngine == null) {
                    try {
                        AlgorithmParameters algorithmParametersCreateParametersInstance2 = createParametersInstance(SFMiYa.qTUhfZ.d3penA());
                        this.engineParams = algorithmParametersCreateParametersInstance2;
                        algorithmParametersCreateParametersInstance2.init(new BcXKTU(this.aeadParams.zDWsfFRp()).getEncoded());
                    } catch (Exception e10) {
                        throw new RuntimeException(e10.toString());
                    }
                } else {
                    try {
                        AlgorithmParameters algorithmParametersCreateParametersInstance3 = createParametersInstance("GCM");
                        this.engineParams = algorithmParametersCreateParametersInstance3;
                        algorithmParametersCreateParametersInstance3.init(new RFQ3AA8(this.aeadParams.zDWsfFRp(), this.aeadParams.eLbhX59K() / 8).getEncoded());
                    } catch (Exception e11) {
                        throw new RuntimeException(e11.toString());
                    }
                }
            } else if (this.ivParam != null) {
                String algorithmName = this.cipher.getUnderlyingCipher().getAlgorithmName();
                if (algorithmName.indexOf(47) >= 0) {
                    algorithmName = algorithmName.substring(0, algorithmName.indexOf(47));
                }
                try {
                    AlgorithmParameters algorithmParametersCreateParametersInstance4 = createParametersInstance(algorithmName);
                    this.engineParams = algorithmParametersCreateParametersInstance4;
                    algorithmParametersCreateParametersInstance4.init(new IvParameterSpec(this.ivParam.eszJ2B0a()));
                } catch (Exception e12) {
                    throw new RuntimeException(e12.toString());
                }
            }
        }
        return this.engineParams;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpecExtractSpec;
        if (algorithmParameters != null) {
            algorithmParameterSpecExtractSpec = SpecUtil.extractSpec(algorithmParameters, availableSpecs);
            if (algorithmParameterSpecExtractSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            algorithmParameterSpecExtractSpec = null;
        }
        engineInit(i10, key, algorithmParameterSpecExtractSpec, secureRandom);
        this.engineParams = algorithmParameters;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        if (this.baseEngine == null) {
            throw new NoSuchAlgorithmException("no mode supported for this algorithm");
        }
        String strQ1ORKN = wt.AXWzg4r.q1ORKN(str);
        this.modeName = strQ1ORKN;
        if (strQ1ORKN.equals("ECB")) {
            this.ivLength = 0;
            this.cipher = new BufferedGenericBlockCipher(this.baseEngine);
            return;
        }
        if (this.modeName.equals("CBC")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            this.cipher = new BufferedGenericBlockCipher(Kr.RFQ3AA8.oZ7qYn(this.baseEngine));
            return;
        }
        if (this.modeName.startsWith("OFB")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            if (this.modeName.length() != 3) {
                this.cipher = new BufferedGenericBlockCipher(new IMpOqqn(this.baseEngine, Integer.parseInt(this.modeName.substring(3))));
                return;
            } else {
                N1vNRFSd n1vNRFSd = this.baseEngine;
                this.cipher = new BufferedGenericBlockCipher(new IMpOqqn(n1vNRFSd, n1vNRFSd.eszJ2B0a() * 8));
                return;
            }
        }
        if (this.modeName.startsWith("CFB")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            if (this.modeName.length() != 3) {
                this.cipher = new BufferedGenericBlockCipher(Kr.W7Cnq5.qLLw0g(this.baseEngine, Integer.parseInt(this.modeName.substring(3))));
                return;
            } else {
                N1vNRFSd n1vNRFSd2 = this.baseEngine;
                this.cipher = new BufferedGenericBlockCipher(Kr.W7Cnq5.qLLw0g(n1vNRFSd2, n1vNRFSd2.eszJ2B0a() * 8));
                return;
            }
        }
        if (this.modeName.startsWith("PGPCFB")) {
            boolean zEquals = this.modeName.equals("PGPCFBWITHIV");
            if (zEquals || this.modeName.length() == 6) {
                this.ivLength = this.baseEngine.eszJ2B0a();
                this.cipher = new BufferedGenericBlockCipher(new AliKj1I(this.baseEngine, zEquals));
                return;
            } else {
                throw new NoSuchAlgorithmException("no mode support for " + this.modeName);
            }
        }
        if (this.modeName.equals("OPENPGPCFB")) {
            this.ivLength = 0;
            this.cipher = new BufferedGenericBlockCipher(new Kr.PGzD6265(this.baseEngine));
            return;
        }
        if (this.modeName.equals("FF1")) {
            this.ivLength = 0;
            this.cipher = new BufferedFPEBlockCipher(new Hr.AAnYcst(this.baseEngine));
            return;
        }
        if (this.modeName.equals("FF3-1")) {
            this.ivLength = 0;
            this.cipher = new BufferedFPEBlockCipher(new Hr.RFQ3AA8(this.baseEngine));
            return;
        }
        if (this.modeName.equals("SIC")) {
            int iEszJ2B0a = this.baseEngine.eszJ2B0a();
            this.ivLength = iEszJ2B0a;
            if (iEszJ2B0a < 16) {
                throw new IllegalArgumentException("Warning: SIC-Mode can become a twotime-pad if the blocksize of the cipher is too small. Use a cipher with a block size of at least 128 bits (e.g. AES)");
            }
            this.fixedIv = false;
            this.cipher = new BufferedGenericBlockCipher(new JmXmcSi(ItX6BnZf.yxejkub(this.baseEngine)));
            return;
        }
        if (this.modeName.equals("CTR")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            this.fixedIv = false;
            N1vNRFSd n1vNRFSd3 = this.baseEngine;
            if (n1vNRFSd3 instanceof O5Z56VT6) {
                this.cipher = new BufferedGenericBlockCipher(new JmXmcSi(new H8UuVVi(n1vNRFSd3)));
                return;
            } else {
                this.cipher = new BufferedGenericBlockCipher(new JmXmcSi(ItX6BnZf.yxejkub(n1vNRFSd3)));
                return;
            }
        }
        if (this.modeName.equals("GOFB")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            this.cipher = new BufferedGenericBlockCipher(new JmXmcSi(new Kr.JmXmcSi(this.baseEngine)));
            return;
        }
        if (this.modeName.equals("GCFB")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            this.cipher = new BufferedGenericBlockCipher(new JmXmcSi(new Gyx10a(this.baseEngine)));
            return;
        }
        if (this.modeName.equals("CTS")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            this.cipher = new BufferedGenericBlockCipher(new Kr.JQAVH(Kr.RFQ3AA8.oZ7qYn(this.baseEngine)));
            return;
        }
        if (this.modeName.equals("CCM")) {
            this.ivLength = 12;
            if (this.baseEngine instanceof O5Z56VT6) {
                this.cipher = new AEADGenericBlockCipher(new XR9Xco(this.baseEngine));
                return;
            } else {
                this.cipher = new AEADGenericBlockCipher(Kr.N1vNRFSd.oZ7qYn(this.baseEngine));
                return;
            }
        }
        if (this.modeName.equals("OCB")) {
            if (this.engineProvider != null) {
                this.ivLength = 15;
                this.cipher = new AEADGenericBlockCipher(new RkdvoZ(this.baseEngine, this.engineProvider.get()));
                return;
            } else {
                throw new NoSuchAlgorithmException("can't support mode " + str);
            }
        }
        if (this.modeName.equals("EAX")) {
            this.ivLength = this.baseEngine.eszJ2B0a();
            this.cipher = new AEADGenericBlockCipher(new Bv3FS(this.baseEngine));
            return;
        }
        if (this.modeName.equals("GCM-SIV")) {
            this.ivLength = 12;
            this.cipher = new AEADGenericBlockCipher(new Kr.AXWzg4r(this.baseEngine));
            return;
        }
        if (!this.modeName.equals("GCM")) {
            throw new NoSuchAlgorithmException("can't support mode " + str);
        }
        N1vNRFSd n1vNRFSd4 = this.baseEngine;
        if (n1vNRFSd4 instanceof O5Z56VT6) {
            this.ivLength = n1vNRFSd4.eszJ2B0a();
            this.cipher = new AEADGenericBlockCipher(new LksRT6(this.baseEngine));
        } else {
            this.ivLength = 12;
            this.cipher = new AEADGenericBlockCipher(NUIvmoc.uTIfLNK0(this.baseEngine));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException {
        if (this.cipher.getUpdateOutputSize(i11) + i12 > bArr2.length) {
            throw new ShortBufferException("output buffer too short for input.");
        }
        try {
            return this.cipher.processBytes(bArr, i10, i11, bArr2, i12);
        } catch (AXWzg4r e10) {
            throw new IllegalStateException(e10.toString());
        }
    }

    @Override // javax.crypto.CipherSpi
    public void engineUpdateAAD(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining < 1) {
            return;
        }
        if (byteBuffer.hasArray()) {
            engineUpdateAAD(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), iRemaining);
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        if (iRemaining <= 512) {
            byte[] bArr = new byte[iRemaining];
            byteBuffer.get(bArr);
            engineUpdateAAD(bArr, 0, iRemaining);
            wt.MY3jR.mK94T(bArr, (byte) 0);
            return;
        }
        byte[] bArr2 = new byte[512];
        do {
            int iMin = Math.min(512, iRemaining);
            byteBuffer.get(bArr2, 0, iMin);
            engineUpdateAAD(bArr2, 0, iMin);
            iRemaining -= iMin;
        } while (iRemaining > 0);
        wt.MY3jR.mK94T(bArr2, (byte) 0);
    }

    public BaseBlockCipher(Kr.MY3jR mY3jR, boolean z10, int i10) {
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = mY3jR.getUnderlyingCipher();
        this.fixedIv = z10;
        this.ivLength = i10;
        this.cipher = new AEADGenericBlockCipher(mY3jR);
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException {
        int iEngineGetOutputSize = engineGetOutputSize(i11);
        byte[] bArr2 = new byte[iEngineGetOutputSize];
        int iProcessBytes = i11 != 0 ? this.cipher.processBytes(bArr, i10, i11, bArr2, 0) : 0;
        try {
            int iDoFinal = iProcessBytes + this.cipher.doFinal(bArr2, iProcessBytes);
            if (iDoFinal == iEngineGetOutputSize) {
                return bArr2;
            }
            if (iDoFinal > iEngineGetOutputSize) {
                throw new IllegalBlockSizeException("internal buffer overflow");
            }
            byte[] bArr3 = new byte[iDoFinal];
            System.arraycopy(bArr2, 0, bArr3, 0, iDoFinal);
            return bArr3;
        } catch (AXWzg4r e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException(e10.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        BufferedGenericBlockCipher bufferedGenericBlockCipher;
        if (this.baseEngine == null) {
            throw new NoSuchPaddingException(pdEt.RmhC);
        }
        String strQ1ORKN = wt.AXWzg4r.q1ORKN(str);
        if (strQ1ORKN.equals(vCeOCsg.IjNTogJrpPF)) {
            if (!this.cipher.wrapOnNoPadding()) {
                return;
            } else {
                bufferedGenericBlockCipher = new BufferedGenericBlockCipher(new JmXmcSi(this.cipher.getUnderlyingCipher()));
            }
        } else if (strQ1ORKN.equals("WITHCTS") || strQ1ORKN.equals("CTSPADDING") || strQ1ORKN.equals("CS3PADDING")) {
            bufferedGenericBlockCipher = new BufferedGenericBlockCipher(new Kr.JQAVH(this.cipher.getUnderlyingCipher()));
        } else {
            this.padded = true;
            if (isAEADModeName(this.modeName)) {
                throw new NoSuchPaddingException("Only NoPadding can be used with AEAD modes.");
            }
            if (strQ1ORKN.equals("PKCS5PADDING") || strQ1ORKN.equals("PKCS7PADDING")) {
                bufferedGenericBlockCipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher());
            } else if (strQ1ORKN.equals("ZEROBYTEPADDING")) {
                bufferedGenericBlockCipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new GU39Hcg());
            } else if (strQ1ORKN.equals("ISO10126PADDING") || strQ1ORKN.equals("ISO10126-2PADDING")) {
                bufferedGenericBlockCipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new Nr.AAnYcst());
            } else if (strQ1ORKN.equals("X9.23PADDING") || strQ1ORKN.equals("X923PADDING")) {
                bufferedGenericBlockCipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new Nr.W7Cnq5());
            } else if (strQ1ORKN.equals("ISO7816-4PADDING") || strQ1ORKN.equals("ISO9797-1PADDING")) {
                bufferedGenericBlockCipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new Nr.RFQ3AA8());
            } else {
                if (!strQ1ORKN.equals("TBCPADDING")) {
                    throw new NoSuchPaddingException("Padding " + str + " unknown.");
                }
                bufferedGenericBlockCipher = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new XbU7b());
            }
        }
        this.cipher = bufferedGenericBlockCipher;
    }

    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        int updateOutputSize = this.cipher.getUpdateOutputSize(i11);
        if (updateOutputSize <= 0) {
            this.cipher.processBytes(bArr, i10, i11, null, 0);
            return null;
        }
        byte[] bArr2 = new byte[updateOutputSize];
        int iProcessBytes = this.cipher.processBytes(bArr, i10, i11, bArr2, 0);
        if (iProcessBytes == 0) {
            return null;
        }
        if (iProcessBytes == updateOutputSize) {
            return bArr2;
        }
        byte[] bArr3 = new byte[iProcessBytes];
        System.arraycopy(bArr2, 0, bArr3, 0, iProcessBytes);
        return bArr3;
    }

    @Override // javax.crypto.CipherSpi
    public void engineUpdateAAD(byte[] bArr, int i10, int i11) {
        this.cipher.updateAAD(bArr, i10, i11);
    }

    public BaseBlockCipher(AAnYcst aAnYcst, boolean z10, int i10) {
        this.scheme = -1;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = null;
        this.fixedIv = z10;
        this.ivLength = i10;
        this.cipher = new AEADGenericBlockCipher(aAnYcst);
    }

    /* JADX WARN: Code duplicated, block: B:209:0x0401  */
    /* JADX WARN: Code duplicated, block: B:211:0x0405  */
    /* JADX WARN: Code duplicated, block: B:213:0x0409 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x040b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0410  */
    /* JADX WARN: Code duplicated, block: B:224:0x0431  */
    /* JADX WARN: Code duplicated, block: B:230:0x044e  */
    /* JADX WARN: Code duplicated, block: B:231:0x0450 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0455 A[Catch: Exception -> 0x0471, IllegalArgumentException -> 0x0473, TRY_ENTER, TryCatch #3 {IllegalArgumentException -> 0x0473, Exception -> 0x0471, blocks: (B:234:0x0455, B:235:0x0470, B:240:0x0475, B:242:0x0481, B:244:0x0487, B:246:0x048b, B:241:0x047c), top: B:256:0x044c }] */
    /* JADX WARN: Code duplicated, block: B:241:0x047c A[Catch: Exception -> 0x0471, IllegalArgumentException -> 0x0473, TryCatch #3 {IllegalArgumentException -> 0x0473, Exception -> 0x0471, blocks: (B:234:0x0455, B:235:0x0470, B:240:0x0475, B:242:0x0481, B:244:0x0487, B:246:0x048b, B:241:0x047c), top: B:256:0x044c }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[PHI: r5
  0x00ae: PHI (r5v28 org.bouncycastle.crypto.JQAVH) = 
  (r5v48 org.bouncycastle.crypto.JQAVH)
  (r5v49 org.bouncycastle.crypto.JQAVH)
  (r5v50 org.bouncycastle.crypto.JQAVH)
  (r5v51 org.bouncycastle.crypto.JQAVH)
 binds: [B:104:0x01fe, B:61:0x0146, B:50:0x00fa, B:34:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:234:0x0455, please report this as an issue */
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
    @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher, javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        JQAVH jqavhMakePBEParameters;
        Db8eU7XV db8eU7XV;
        JQAVH jqavh;
        JQAVH tPlO3;
        GenericBlockCipher genericBlockCipher;
        boolean z10;
        boolean z11;
        SecureRandom secureRandomZDWsfFRp;
        MY3jR mY3jRExtractAeadParameters;
        JQAVH jqavh2;
        JQAVH jqavhMakePBEParameters2;
        N1vNRFSd n1vNRFSd;
        JQAVH vX4rr = null;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.engineParams = null;
        this.aeadParams = null;
        if (!(key instanceof SecretKey)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Key for algorithm ");
            sb2.append(key != null ? key.getAlgorithm() : null);
            sb2.append(" not suitable for symmetric enryption.");
            throw new InvalidKeyException(sb2.toString());
        }
        if (algorithmParameterSpec == null && (n1vNRFSd = this.baseEngine) != null && n1vNRFSd.getAlgorithmName().startsWith("RC5-64")) {
            throw new InvalidAlgorithmParameterException("RC5 requires an RC5ParametersSpec to be passed in.");
        }
        int i11 = this.scheme;
        if (i11 == 2 || (key instanceof HicDZW)) {
            try {
                SecretKey secretKey = (SecretKey) key;
                if (algorithmParameterSpec instanceof PBEParameterSpec) {
                    this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
                }
                boolean z12 = secretKey instanceof PBEKey;
                if (z12 && this.pbeSpec == null) {
                    PBEKey pBEKey = (PBEKey) secretKey;
                    if (pBEKey.getSalt() == null) {
                        throw new InvalidAlgorithmParameterException("PBEKey requires parameters to specify salt");
                    }
                    this.pbeSpec = new PBEParameterSpec(pBEKey.getSalt(), pBEKey.getIterationCount());
                }
                if (this.pbeSpec == null && !z12) {
                    throw new InvalidKeyException("Algorithm requires a PBE key");
                }
                if (key instanceof BCPBEKey) {
                    JQAVH param = ((BCPBEKey) key).getParam();
                    if (!(param instanceof Db8eU7XV)) {
                        if (param != null) {
                            throw new InvalidKeyException("Algorithm requires a PBE key suitable for PKCS12");
                        }
                        param = PBE.Util.makePBEParameters(secretKey.getEncoded(), 2, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
                    }
                    jqavhMakePBEParameters = param;
                } else {
                    jqavhMakePBEParameters = PBE.Util.makePBEParameters(secretKey.getEncoded(), 2, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
                }
                boolean z13 = jqavhMakePBEParameters instanceof Db8eU7XV;
                jqavh2 = jqavhMakePBEParameters;
                vX4rr = jqavhMakePBEParameters;
                if (z13) {
                    this.ivParam = (Db8eU7XV) jqavh2;
                    vX4rr = jqavh2;
                }
            } catch (Exception unused) {
                throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
            }
        } else if (key instanceof p335ks.XbU7b) {
            p335ks.XbU7b xbU7b = (p335ks.XbU7b) key;
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
            }
            if ((xbU7b instanceof p335ks.W7Cnq5) && this.pbeSpec == null) {
                p335ks.W7Cnq5 w7Cnq5 = (p335ks.W7Cnq5) xbU7b;
                this.pbeSpec = new PBEParameterSpec(w7Cnq5.getSalt(), w7Cnq5.getIterationCount());
            }
            JQAVH jqavhMakePBEParameters3 = PBE.Util.makePBEParameters(xbU7b.getEncoded(), 0, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
            boolean z14 = jqavhMakePBEParameters3 instanceof Db8eU7XV;
            jqavh2 = jqavhMakePBEParameters3;
            vX4rr = jqavhMakePBEParameters3;
            if (z14) {
                this.ivParam = (Db8eU7XV) jqavh2;
                vX4rr = jqavh2;
            }
        } else if (key instanceof BCPBEKey) {
            BCPBEKey bCPBEKey = (BCPBEKey) key;
            this.pbeAlgorithm = bCPBEKey.getOID() != null ? bCPBEKey.getOID().d3penA() : bCPBEKey.getAlgorithm();
            if (bCPBEKey.getParam() != null) {
                jqavhMakePBEParameters2 = adjustParameters(algorithmParameterSpec, bCPBEKey.getParam());
            } else {
                if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
                this.pbeSpec = (PBEParameterSpec) algorithmParameterSpec;
                jqavhMakePBEParameters2 = PBE.Util.makePBEParameters(bCPBEKey, algorithmParameterSpec, this.cipher.getUnderlyingCipher().getAlgorithmName());
            }
            boolean z15 = jqavhMakePBEParameters2 instanceof Db8eU7XV;
            jqavh2 = jqavhMakePBEParameters2;
            vX4rr = jqavhMakePBEParameters2;
            if (z15) {
                this.ivParam = (Db8eU7XV) jqavh2;
                vX4rr = jqavh2;
            }
        } else if (key instanceof PBEKey) {
            PBEKey pBEKey2 = (PBEKey) key;
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            this.pbeSpec = pBEParameterSpec;
            if ((pBEKey2 instanceof p335ks.JQAVH) && pBEParameterSpec == null) {
                this.pbeSpec = new PBEParameterSpec(pBEKey2.getSalt(), pBEKey2.getIterationCount());
            }
            JQAVH jqavhMakePBEParameters4 = PBE.Util.makePBEParameters(pBEKey2.getEncoded(), this.scheme, this.digest, this.keySizeInBits, this.ivLength * 8, this.pbeSpec, this.cipher.getAlgorithmName());
            boolean z16 = jqavhMakePBEParameters4 instanceof Db8eU7XV;
            jqavh2 = jqavhMakePBEParameters4;
            vX4rr = jqavhMakePBEParameters4;
            if (z16) {
                this.ivParam = (Db8eU7XV) jqavh2;
                vX4rr = jqavh2;
            }
        } else if (!(key instanceof p428ns.SFMiYa)) {
            if (i11 == 0 || i11 == 4 || i11 == 1 || i11 == 5) {
                throw new InvalidKeyException("Algorithm requires a PBE key");
            }
            vX4rr = new VX4rr(key.getEncoded());
        }
        try {
            if (algorithmParameterSpec instanceof p428ns.MY3jR) {
                if (!isAEADModeName(this.modeName) && !(this.cipher instanceof AEADGenericBlockCipher)) {
                    throw new InvalidAlgorithmParameterException("AEADParameterSpec can only be used with AEAD modes.");
                }
                p428ns.MY3jR mY3jR = (p428ns.MY3jR) algorithmParameterSpec;
                mY3jRExtractAeadParameters = new MY3jR(vX4rr instanceof Db8eU7XV ? (VX4rr) ((Db8eU7XV) vX4rr).aXYSYCVY() : (VX4rr) vX4rr, mY3jR.aXYSYCVY(), mY3jR.eLbhX59K(), mY3jR.eszJ2B0a());
            } else {
                if (algorithmParameterSpec instanceof IvParameterSpec) {
                    if (this.ivLength != 0) {
                        IvParameterSpec ivParameterSpec = (IvParameterSpec) algorithmParameterSpec;
                        if (ivParameterSpec.getIV().length == this.ivLength || (this.cipher instanceof AEADGenericBlockCipher) || !this.fixedIv) {
                            Db8eU7XV db8eU7XV2 = vX4rr instanceof Db8eU7XV ? new Db8eU7XV(((Db8eU7XV) vX4rr).aXYSYCVY(), ivParameterSpec.getIV()) : new Db8eU7XV(vX4rr, ivParameterSpec.getIV());
                            this.ivParam = db8eU7XV2;
                            jqavh = db8eU7XV2;
                        } else {
                            throw new InvalidAlgorithmParameterException("IV must be " + this.ivLength + " bytes long.");
                        }
                    } else {
                        String str = this.modeName;
                        jqavh = vX4rr;
                        if (str != null) {
                            jqavh = vX4rr;
                            if (str.equals("ECB")) {
                                throw new InvalidAlgorithmParameterException("ECB mode does not use an IV");
                            }
                        }
                    }
                } else if (algorithmParameterSpec instanceof LNd998w) {
                    LNd998w lNd998w = (LNd998w) algorithmParameterSpec;
                    Q5YIo q5YIo = new Q5YIo(new VX4rr(key.getEncoded()), lNd998w.eLbhX59K());
                    jqavh = q5YIo;
                    if (lNd998w.eszJ2B0a() != null) {
                        jqavh = q5YIo;
                        if (this.ivLength != 0) {
                            db8eU7XV = new Db8eU7XV(q5YIo, lNd998w.eszJ2B0a());
                            this.ivParam = db8eU7XV;
                            jqavh = db8eU7XV;
                        }
                    }
                } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
                    RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
                    IJQvNt iJQvNt = new IJQvNt(key.getEncoded(), rC2ParameterSpec.getEffectiveKeyBits());
                    jqavh = iJQvNt;
                    if (rC2ParameterSpec.getIV() != null) {
                        jqavh = iJQvNt;
                        if (this.ivLength != 0) {
                            db8eU7XV = new Db8eU7XV(iJQvNt, rC2ParameterSpec.getIV());
                            this.ivParam = db8eU7XV;
                            jqavh = db8eU7XV;
                        }
                    }
                } else if (algorithmParameterSpec instanceof RC5ParameterSpec) {
                    RC5ParameterSpec rC5ParameterSpec = (RC5ParameterSpec) algorithmParameterSpec;
                    D4KLUvX d4KLUvX = new D4KLUvX(key.getEncoded(), rC5ParameterSpec.getRounds());
                    if (!this.baseEngine.getAlgorithmName().startsWith("RC5")) {
                        throw new InvalidAlgorithmParameterException("RC5 parameters passed to a cipher that is not RC5.");
                    }
                    if (this.baseEngine.getAlgorithmName().equals("RC5-32")) {
                        if (rC5ParameterSpec.getWordSize() != 32) {
                            throw new InvalidAlgorithmParameterException("RC5 already set up for a word size of 32 not " + rC5ParameterSpec.getWordSize() + ".");
                        }
                    } else if (this.baseEngine.getAlgorithmName().equals("RC5-64") && rC5ParameterSpec.getWordSize() != 64) {
                        throw new InvalidAlgorithmParameterException("RC5 already set up for a word size of 64 not " + rC5ParameterSpec.getWordSize() + ".");
                    }
                    jqavh = d4KLUvX;
                    if (rC5ParameterSpec.getIV() != null) {
                        jqavh = d4KLUvX;
                        if (this.ivLength != 0) {
                            db8eU7XV = new Db8eU7XV(d4KLUvX, rC5ParameterSpec.getIV());
                            this.ivParam = db8eU7XV;
                            jqavh = db8eU7XV;
                        }
                    }
                } else {
                    jqavh = vX4rr;
                    if (GcmSpecUtil.isGcmSpec(algorithmParameterSpec)) {
                        if (!isAEADModeName(this.modeName) && !(this.cipher instanceof AEADGenericBlockCipher)) {
                            throw new InvalidAlgorithmParameterException("GCMParameterSpec can only be used with AEAD modes.");
                        }
                        mY3jRExtractAeadParameters = GcmSpecUtil.extractAeadParameters(vX4rr instanceof Db8eU7XV ? (VX4rr) ((Db8eU7XV) vX4rr).aXYSYCVY() : (VX4rr) vX4rr, algorithmParameterSpec);
                    } else if (algorithmParameterSpec != null) {
                        jqavh = vX4rr;
                        if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                            throw new InvalidAlgorithmParameterException("unknown parameter type.");
                        }
                    }
                }
                tPlO3 = jqavh;
                if (this.ivLength != 0) {
                    z10 = jqavh instanceof Db8eU7XV;
                    tPlO3 = jqavh;
                    if (!z10) {
                        z11 = jqavh instanceof MY3jR;
                        tPlO3 = jqavh;
                        if (!z11) {
                            if (secureRandom == null) {
                                secureRandomZDWsfFRp = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
                            } else {
                                secureRandomZDWsfFRp = secureRandom;
                            }
                            if (i10 != 1 || i10 == 3) {
                                byte[] bArr = new byte[this.ivLength];
                                secureRandomZDWsfFRp.nextBytes(bArr);
                                Db8eU7XV db8eU7XV3 = new Db8eU7XV(jqavh, bArr);
                                this.ivParam = db8eU7XV3;
                                tPlO3 = db8eU7XV3;
                            } else {
                                tPlO3 = jqavh;
                                if (this.cipher.getUnderlyingCipher().getAlgorithmName().indexOf("PGPCFB") < 0) {
                                    throw new InvalidAlgorithmParameterException("no IV set when one expected");
                                }
                            }
                        }
                    }
                }
                if (secureRandom != null && this.padded) {
                    tPlO3 = new TPlO3(tPlO3, secureRandom);
                }
                if (i10 == 1) {
                    this.cipher.init(true, tPlO3);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            this.cipher.init(true, tPlO3);
                        } else if (i10 != 4) {
                            throw new InvalidParameterException("unknown opmode " + i10 + " passed");
                        }
                    }
                    this.cipher.init(false, tPlO3);
                }
                genericBlockCipher = this.cipher;
                if ((genericBlockCipher instanceof AEADGenericBlockCipher) || this.aeadParams != null) {
                    return;
                }
                this.aeadParams = new MY3jR((VX4rr) this.ivParam.aXYSYCVY(), ((AEADGenericBlockCipher) genericBlockCipher).cipher.eszJ2B0a().length * 8, this.ivParam.eszJ2B0a());
                return;
            }
            if (i10 == 1) {
                this.cipher.init(true, tPlO3);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        this.cipher.init(true, tPlO3);
                    } else if (i10 != 4) {
                        throw new InvalidParameterException("unknown opmode " + i10 + " passed");
                    }
                }
                this.cipher.init(false, tPlO3);
            }
            genericBlockCipher = this.cipher;
            if (genericBlockCipher instanceof AEADGenericBlockCipher) {
                return;
            } else {
                return;
            }
        } catch (IllegalArgumentException e10) {
            throw new InvalidAlgorithmParameterException(e10.getMessage(), e10);
        } catch (Exception e11) {
            throw new BaseWrapCipher.InvalidKeyOrParametersException(e11.getMessage(), e11);
        }
        this.aeadParams = mY3jRExtractAeadParameters;
        jqavh = mY3jRExtractAeadParameters;
        tPlO3 = jqavh;
        if (this.ivLength != 0) {
            z10 = jqavh instanceof Db8eU7XV;
            tPlO3 = jqavh;
            if (!z10) {
                z11 = jqavh instanceof MY3jR;
                tPlO3 = jqavh;
                if (!z11) {
                    if (secureRandom == null) {
                        secureRandomZDWsfFRp = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
                    } else {
                        secureRandomZDWsfFRp = secureRandom;
                    }
                    if (i10 != 1) {
                        byte[] bArr2 = new byte[this.ivLength];
                        secureRandomZDWsfFRp.nextBytes(bArr2);
                        Db8eU7XV db8eU7XV4 = new Db8eU7XV(jqavh, bArr2);
                        this.ivParam = db8eU7XV4;
                        tPlO3 = db8eU7XV4;
                    } else {
                        byte[] bArr3 = new byte[this.ivLength];
                        secureRandomZDWsfFRp.nextBytes(bArr3);
                        Db8eU7XV db8eU7XV5 = new Db8eU7XV(jqavh, bArr3);
                        this.ivParam = db8eU7XV5;
                        tPlO3 = db8eU7XV5;
                    }
                }
            }
        }
        if (secureRandom != null) {
            tPlO3 = new TPlO3(tPlO3, secureRandom);
        }
    }

    public BaseBlockCipher(N1vNRFSd n1vNRFSd) {
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = n1vNRFSd;
        this.cipher = new BufferedGenericBlockCipher(n1vNRFSd);
    }

    public BaseBlockCipher(N1vNRFSd n1vNRFSd, int i10) {
        this(n1vNRFSd, true, i10);
    }

    public BaseBlockCipher(N1vNRFSd n1vNRFSd, int i10, int i11, int i12, int i13) {
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = n1vNRFSd;
        this.scheme = i10;
        this.digest = i11;
        this.keySizeInBits = i12;
        this.ivLength = i13;
        this.cipher = new BufferedGenericBlockCipher(n1vNRFSd);
    }

    public BaseBlockCipher(N1vNRFSd n1vNRFSd, boolean z10, int i10) {
        this.scheme = -1;
        this.ivLength = 0;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = n1vNRFSd;
        this.fixedIv = z10;
        this.cipher = new BufferedGenericBlockCipher(n1vNRFSd);
        this.ivLength = i10 / 8;
    }

    public BaseBlockCipher(W7Cnq5 w7Cnq5, int i10) {
        this(w7Cnq5, true, i10);
    }

    public BaseBlockCipher(W7Cnq5 w7Cnq5, boolean z10, int i10) {
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = w7Cnq5.zDWsfFRp();
        this.cipher = new BufferedGenericBlockCipher(w7Cnq5);
        this.fixedIv = z10;
        this.ivLength = i10 / 8;
    }

    public BaseBlockCipher(BlockCipherProvider blockCipherProvider) {
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = blockCipherProvider.get();
        this.engineProvider = blockCipherProvider;
        this.cipher = new BufferedGenericBlockCipher(blockCipherProvider.get());
    }
}
