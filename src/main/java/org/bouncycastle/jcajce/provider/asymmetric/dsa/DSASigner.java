package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Er.Jg4Z0Io9;
import Or.TPlO3;
import Sr.AAnYcst;
import Sr.AXWzg4r;
import Sr.Bv3FS;
import Sr.LNd998w;
import Tr.MY3jR;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.O5Z56VT6;
import p486pr.SFMiYa;
import p696wr.AL02fFI;

/* JADX INFO: loaded from: classes5.dex */
public class DSASigner extends SignatureSpi implements SFMiYa, AL02fFI {
    private LksRT6 digest;
    private AAnYcst encoding = AXWzg4r.eszJ2B0a;
    private SecureRandom random;
    private O5Z56VT6 signer;

    public static class detDSA extends DSASigner {
        public detDSA() {
            super(MY3jR.eLbhX59K(), new LNd998w(new Bv3FS(MY3jR.eLbhX59K())));
        }
    }

    public static class detDSA224 extends DSASigner {
        public detDSA224() {
            super(MY3jR.ivfTYNl(), new LNd998w(new Bv3FS(MY3jR.ivfTYNl())));
        }
    }

    public static class detDSA256 extends DSASigner {
        public detDSA256() {
            super(MY3jR.dUI84(), new LNd998w(new Bv3FS(MY3jR.dUI84())));
        }
    }

    public static class detDSA384 extends DSASigner {
        public detDSA384() {
            super(MY3jR.rjljd6i(), new LNd998w(new Bv3FS(MY3jR.rjljd6i())));
        }
    }

    public static class detDSA512 extends DSASigner {
        public detDSA512() {
            super(MY3jR.rtsRj(), new LNd998w(new Bv3FS(MY3jR.rtsRj())));
        }
    }

    public static class detDSASha3_224 extends DSASigner {
        public detDSASha3_224() {
            super(MY3jR.qLLw0g(), new LNd998w(new Bv3FS(MY3jR.qLLw0g())));
        }
    }

    public static class detDSASha3_256 extends DSASigner {
        public detDSASha3_256() {
            super(MY3jR.uTIfLNK0(), new LNd998w(new Bv3FS(MY3jR.uTIfLNK0())));
        }
    }

    public static class detDSASha3_384 extends DSASigner {
        public detDSASha3_384() {
            super(MY3jR.yxejkub(), new LNd998w(new Bv3FS(MY3jR.yxejkub())));
        }
    }

    public static class detDSASha3_512 extends DSASigner {
        public detDSASha3_512() {
            super(MY3jR.rJCQt16(), new LNd998w(new Bv3FS(MY3jR.rJCQt16())));
        }
    }

    public static class dsa224 extends DSASigner {
        public dsa224() {
            super(MY3jR.ivfTYNl(), new LNd998w());
        }
    }

    public static class dsa256 extends DSASigner {
        public dsa256() {
            super(MY3jR.dUI84(), new LNd998w());
        }
    }

    public static class dsa384 extends DSASigner {
        public dsa384() {
            super(MY3jR.rjljd6i(), new LNd998w());
        }
    }

    public static class dsa512 extends DSASigner {
        public dsa512() {
            super(MY3jR.rtsRj(), new LNd998w());
        }
    }

    public static class dsaRMD160 extends DSASigner {
        public dsaRMD160() {
            super(new Jg4Z0Io9(), new LNd998w());
        }
    }

    public static class dsaSha3_224 extends DSASigner {
        public dsaSha3_224() {
            super(MY3jR.qLLw0g(), new LNd998w());
        }
    }

    public static class dsaSha3_256 extends DSASigner {
        public dsaSha3_256() {
            super(MY3jR.uTIfLNK0(), new LNd998w());
        }
    }

    public static class dsaSha3_384 extends DSASigner {
        public dsaSha3_384() {
            super(MY3jR.yxejkub(), new LNd998w());
        }
    }

    public static class dsaSha3_512 extends DSASigner {
        public dsaSha3_512() {
            super(MY3jR.rJCQt16(), new LNd998w());
        }
    }

    public static class noneDSA extends DSASigner {
        public noneDSA() {
            super(new Er.O5Z56VT6(), new LNd998w());
        }
    }

    public static class stdDSA extends DSASigner {
        public stdDSA() {
            super(MY3jR.eLbhX59K(), new LNd998w());
        }
    }

    public DSASigner(LksRT6 lksRT6, O5Z56VT6 o5z56vt6) {
        this.digest = lksRT6;
        this.signer = o5z56vt6;
    }

    @Override // java.security.SignatureSpi
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        JQAVH jqavhGeneratePrivateKeyParameter = DSAUtil.generatePrivateKeyParameter(privateKey);
        SecureRandom secureRandom = this.random;
        if (secureRandom != null) {
            jqavhGeneratePrivateKeyParameter = new TPlO3(jqavhGeneratePrivateKeyParameter, secureRandom);
        }
        this.digest.reset();
        this.signer.init(true, jqavhGeneratePrivateKeyParameter);
    }

    @Override // java.security.SignatureSpi
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        Or.AAnYcst aAnYcstGeneratePublicKeyParameter = DSAUtil.generatePublicKeyParameter(publicKey);
        this.digest.reset();
        this.signer.init(false, aAnYcstGeneratePublicKeyParameter);
    }

    @Override // java.security.SignatureSpi
    public void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public byte[] engineSign() throws SignatureException {
        byte[] bArr = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(bArr, 0);
        try {
            BigInteger[] bigIntegerArrEszJ2B0a = this.signer.eszJ2B0a(bArr);
            return this.encoding.aXYSYCVY(this.signer.getOrder(), bigIntegerArrEszJ2B0a[0], bigIntegerArrEszJ2B0a[1]);
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public void engineUpdate(byte b10) throws SignatureException {
        this.digest.update(b10);
    }

    @Override // java.security.SignatureSpi
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(bArr2, 0);
        try {
            BigInteger[] bigIntegerArrEszJ2B0a = this.encoding.eszJ2B0a(this.signer.getOrder(), bArr);
            return this.signer.aXYSYCVY(bArr2, bigIntegerArrEszJ2B0a[0], bigIntegerArrEszJ2B0a[1]);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    @Override // java.security.SignatureSpi
    public void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.random = secureRandom;
        engineInitSign(privateKey);
    }

    @Override // java.security.SignatureSpi
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.digest.update(bArr, i10, i11);
    }
}
