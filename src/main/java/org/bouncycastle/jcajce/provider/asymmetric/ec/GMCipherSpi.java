package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Er.IMpOqqn;
import Er.ItX6BnZf;
import Er.Jg4Z0Io9;
import Er.LksRT6;
import Er.NUIvmoc;
import Er.PGzD6265;
import Er.QChIE25g;
import Er.RkdvoZ;
import Gr.FsJiNjAN;
import Or.AAnYcst;
import Or.TPlO3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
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
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import kotlin.io.ConstantsKt;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import p457os.MY3jR;
import p457os.RFQ3AA8;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class GMCipherSpi extends CipherSpi {
    private FsJiNjAN engine;
    private AAnYcst key;
    private SecureRandom random;
    private final RFQ3AA8 helper = new MY3jR();
    private int state = -1;
    private ErasableOutputStream buffer = new ErasableOutputStream();

    public static final class ErasableOutputStream extends ByteArrayOutputStream {
        public void erase() {
            wt.MY3jR.mK94T(((ByteArrayOutputStream) this).buf, (byte) 0);
            reset();
        }

        public byte[] getBuf() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public static class SM2 extends GMCipherSpi {
        public SM2() {
            super(new FsJiNjAN());
        }
    }

    public static class SM2withBlake2b extends GMCipherSpi {
        public SM2withBlake2b() {
            super(new FsJiNjAN(new Er.MY3jR(ConstantsKt.MINIMUM_BLOCK_SIZE)));
        }
    }

    public static class SM2withBlake2s extends GMCipherSpi {
        public SM2withBlake2s() {
            super(new FsJiNjAN(new Er.AAnYcst(256)));
        }
    }

    public static class SM2withMD5 extends GMCipherSpi {
        public SM2withMD5() {
            super(new FsJiNjAN(new NUIvmoc()));
        }
    }

    public static class SM2withRMD extends GMCipherSpi {
        public SM2withRMD() {
            super(new FsJiNjAN(new Jg4Z0Io9()));
        }
    }

    public static class SM2withSha1 extends GMCipherSpi {
        public SM2withSha1() {
            super(new FsJiNjAN(new LksRT6()));
        }
    }

    public static class SM2withSha224 extends GMCipherSpi {
        public SM2withSha224() {
            super(new FsJiNjAN(new RkdvoZ()));
        }
    }

    public static class SM2withSha256 extends GMCipherSpi {
        public SM2withSha256() {
            super(new FsJiNjAN(IMpOqqn.mTWLV()));
        }
    }

    public static class SM2withSha384 extends GMCipherSpi {
        public SM2withSha384() {
            super(new FsJiNjAN(new PGzD6265()));
        }
    }

    public static class SM2withSha512 extends GMCipherSpi {
        public SM2withSha512() {
            super(new FsJiNjAN(new ItX6BnZf()));
        }
    }

    public static class SM2withWhirlpool extends GMCipherSpi {
        public SM2withWhirlpool() {
            super(new FsJiNjAN(new QChIE25g()));
        }
    }

    public GMCipherSpi(FsJiNjAN fsJiNjAN) {
        this.engine = fsJiNjAN;
    }

    @Override // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i10, i11);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i12, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineGetIV() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetKeySize(Key key) {
        if (key instanceof p547rs.MY3jR) {
            return ((p547rs.MY3jR) key).getParameters().eszJ2B0a().n84TFkA9();
        }
        throw new IllegalArgumentException("not an EC key");
    }

    @Override // javax.crypto.CipherSpi
    public int engineGetOutputSize(int i10) {
        int i11 = this.state;
        if (i11 == 1 || i11 == 3 || i11 == 2 || i11 == 4) {
            return this.engine.ivfTYNl(i10);
        }
        throw new IllegalStateException("cipher not initialised");
    }

    @Override // javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameters == null) {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
            return;
        }
        throw new InvalidAlgorithmParameterException("cannot recognise parameters: " + algorithmParameters.getClass().getName());
    }

    @Override // javax.crypto.CipherSpi
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        if (AXWzg4r.q1ORKN(str).equals("NONE")) {
            return;
        }
        throw new IllegalArgumentException("can't support mode " + str);
    }

    @Override // javax.crypto.CipherSpi
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        if (!AXWzg4r.q1ORKN(str).equals("NOPADDING")) {
            throw new NoSuchPaddingException("padding not available with IESCipher");
        }
    }

    @Override // javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        this.buffer.write(bArr, i10, i11);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException, IOException {
        byte[] bArrZPJpxWz;
        if (i11 != 0) {
            this.buffer.write(bArr, i10, i11);
        }
        try {
            int i12 = this.state;
            if (i12 == 1 || i12 == 3) {
                try {
                    this.engine.osx7Pl0E(true, new TPlO3(this.key, this.random));
                    bArrZPJpxWz = this.engine.zPJpxWz(this.buffer.getBuf(), 0, this.buffer.size());
                } catch (Exception e10) {
                    throw new BadBlockException("unable to process block", e10);
                }
            } else {
                if (i12 != 2 && i12 != 4) {
                    throw new IllegalStateException("cipher not initialised");
                }
                try {
                    this.engine.osx7Pl0E(false, this.key);
                    bArrZPJpxWz = this.engine.zPJpxWz(this.buffer.getBuf(), 0, this.buffer.size());
                } catch (Exception e11) {
                    throw new BadBlockException("unable to process block", e11);
                }
            }
            this.buffer.erase();
            return bArrZPJpxWz;
        } catch (Throwable th2) {
            this.buffer.erase();
            throw th2;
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
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) throws IOException {
        this.buffer.write(bArr, i10, i11);
        return null;
    }

    @Override // javax.crypto.CipherSpi
    public void engineInit(int i10, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AAnYcst aAnYcstGeneratePublicKeyParameter;
        if (i10 == 1 || i10 == 3) {
            if (!(key instanceof PublicKey)) {
                throw new InvalidKeyException("must be passed public EC key for encryption");
            }
            aAnYcstGeneratePublicKeyParameter = ECUtils.generatePublicKeyParameter((PublicKey) key);
        } else {
            if (i10 != 2 && i10 != 4) {
                throw new InvalidKeyException("must be passed EC key");
            }
            if (!(key instanceof PrivateKey)) {
                throw new InvalidKeyException("must be passed private EC key for decryption");
            }
            aAnYcstGeneratePublicKeyParameter = ECUtil.generatePrivateKeyParameter((PrivateKey) key);
        }
        this.key = aAnYcstGeneratePublicKeyParameter;
        if (secureRandom != null) {
            this.random = secureRandom;
        } else {
            this.random = Gyx10a.zDWsfFRp();
        }
        this.state = i10;
        this.buffer.reset();
    }
}
