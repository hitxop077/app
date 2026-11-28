package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Br.LNd998w;
import Gr.ItX6BnZf;
import Jr.W7Cnq5;
import Or.AAnYcst;
import Or.PGzD6265;
import Or.RkdvoZ;
import Or.XR9Xco;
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
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.ZKBAd;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.generators.U080F;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import p428ns.GU39Hcg;
import p457os.MY3jR;
import p457os.RFQ3AA8;
import p577ss.VI3TfJlk;
import p638us.HicDZW;
import p638us.N1vNRFSd;
import p725xr.VVpVRy;

/* JADX INFO: loaded from: classes5.dex */
public class IESKEMCipher extends BaseCipherSpi {
    private static final VVpVRy converter = new VVpVRy();
    private final LNd998w agreement;
    private ItX6BnZf engine;
    private GU39Hcg engineSpec;
    private final ZKBAd hMac;
    private int ivLength;
    private final U080F kdf;
    private AAnYcst key;
    private final int macKeyLength;
    private final int macLength;
    private SecureRandom random;
    private final RFQ3AA8 helper = new MY3jR();
    private int state = -1;
    private ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    private AlgorithmParameters engineParam = null;
    private boolean dhaesMode = false;
    private AAnYcst otherKeyParameter = null;

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.IESKEMCipher$1, reason: invalid class name */
    public class AnonymousClass1 implements AliKj1I {
        final /* synthetic */ boolean val$usePointCompression;

        public AnonymousClass1(boolean z10) {
            this.val$usePointCompression = z10;
        }

        @Override // org.bouncycastle.crypto.AliKj1I
        public byte[] getEncoded(AAnYcst aAnYcst) {
            return ((Or.AliKj1I) aAnYcst).eLbhX59K().q1ORKN(this.val$usePointCompression);
        }
    }

    public static class KEM extends IESKEMCipher {
        public KEM(LksRT6 lksRT6, LksRT6 lksRT7, int i10, int i11) {
            super(new LNd998w(), new U080F(lksRT6), new W7Cnq5(lksRT7), i10, i11);
        }
    }

    public static class KEMwithSHA256 extends KEM {
        public KEMwithSHA256() {
            super(Tr.MY3jR.dUI84(), Tr.MY3jR.dUI84(), 32, 16);
        }
    }

    public IESKEMCipher(LNd998w lNd998w, U080F u080f, ZKBAd zKBAd, int i10, int i11) {
        this.agreement = lNd998w;
        this.kdf = u080f;
        this.hMac = zKBAd;
        this.macKeyLength = i10;
        this.macLength = i11;
    }

    @Override // javax.crypto.CipherSpi
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        byte[] bArrEngineDoFinal = engineDoFinal(bArr, i10, i11);
        System.arraycopy(bArrEngineDoFinal, 0, bArr2, i12, bArrEngineDoFinal.length);
        return bArrEngineDoFinal.length;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public int engineGetBlockSize() {
        return 0;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public byte[] engineGetIV() {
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
        int iN84TFkA9 = this.otherKeyParameter == null ? ((((RkdvoZ) this.key).aXYSYCVY().eszJ2B0a().n84TFkA9() + 7) / 8) * 2 : 0;
        int size = this.buffer.size() + i10;
        if (this.engine.zDWsfFRp() != null) {
            int i11 = this.state;
            if (i11 == 1 || i11 == 3) {
                w7Cnq5ZDWsfFRp = this.engine.zDWsfFRp();
            } else {
                if (i11 != 2 && i11 != 4) {
                    throw new IllegalStateException("cipher not initialised");
                }
                w7Cnq5ZDWsfFRp = this.engine.zDWsfFRp();
                size = (size - macSize) - iN84TFkA9;
            }
            size = w7Cnq5ZDWsfFRp.eLbhX59K(size);
        }
        int i12 = this.state;
        if (i12 == 1 || i12 == 3) {
            return macSize + iN84TFkA9 + size;
        }
        if (i12 == 2 || i12 == 4) {
            return size;
        }
        throw new IllegalStateException("cipher not initialised");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public AlgorithmParameters engineGetParameters() {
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
        throw new NoSuchAlgorithmException("can't support mode " + str);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi, javax.crypto.CipherSpi
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        throw new NoSuchPaddingException("padding not available with IESCipher");
    }

    @Override // javax.crypto.CipherSpi
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        this.buffer.write(bArr, i10, i11);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException {
        if (i11 != 0) {
            this.buffer.write(bArr, i10, i11);
        }
        this.buffer.toByteArray();
        this.buffer.reset();
        XR9Xco xR9XcoAXYSYCVY = ((RkdvoZ) this.key).aXYSYCVY();
        int i12 = this.state;
        if (i12 == 1 || i12 == 3) {
            new ECKeyPairGenerator().eszJ2B0a(new Or.LksRT6(xR9XcoAXYSYCVY, this.random));
            throw null;
        }
        if (i12 != 2 && i12 != 4) {
            throw new IllegalStateException("cipher not initialised");
        }
        PGzD6265 pGzD6265 = (PGzD6265) this.key;
        N1vNRFSd n1vNRFSdEszJ2B0a = pGzD6265.aXYSYCVY().eszJ2B0a();
        int iN84TFkA9 = (n1vNRFSdEszJ2B0a.n84TFkA9() + 7) / 8;
        if (bArr[i10] == 4) {
            iN84TFkA9 *= 2;
        }
        int i13 = iN84TFkA9 + 1;
        int i14 = i11 - (this.macLength + i13);
        HicDZW hicDZWQLLw0g = n1vNRFSdEszJ2B0a.qLLw0g(wt.MY3jR.c1pvtY(bArr, i10, i13 + i10));
        this.agreement.init(this.key);
        VVpVRy vVpVRy = converter;
        vVpVRy.eLbhX59K(this.agreement.eszJ2B0a(new Or.AliKj1I(hicDZWQLLw0g, pGzD6265.aXYSYCVY())), vVpVRy.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a()));
        byte[] bArr2 = new byte[i14 + this.macKeyLength];
        throw null;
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
        AAnYcst aAnYcstGeneratePublicKeyParameter;
        this.otherKeyParameter = null;
        android.support.v4.media.MY3jR.eszJ2B0a(algorithmParameterSpec);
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
