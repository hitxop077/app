package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import Er.XbU7b;
import Or.AAnYcst;
import Or.TPlO3;
import Sr.N1vNRFSd;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.O5Z56VT6;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.RkdvoZ;
import p486pr.SFMiYa;
import p547rs.MY3jR;
import p576sr.LNd998w;
import p696wr.AL02fFI;

/* JADX INFO: loaded from: classes5.dex */
public class SignatureSpi extends java.security.SignatureSpi implements SFMiYa, AL02fFI {
    private LksRT6 digest;
    private O5Z56VT6 signer = new N1vNRFSd();

    @Override // java.security.SignatureSpi
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        AAnYcst aAnYcstGeneratePrivateKeyParameter;
        if ((privateKey instanceof BCDSTU4145PrivateKey) || (privateKey instanceof MY3jR)) {
            aAnYcstGeneratePrivateKeyParameter = ECUtil.generatePrivateKeyParameter(privateKey);
            XbU7b xbU7b = new XbU7b(expandSbox(LNd998w.ivfTYNl()));
            this.digest = xbU7b;
        } else {
            aAnYcstGeneratePrivateKeyParameter = null;
        }
        SecureRandom secureRandom = ((java.security.SignatureSpi) this).appRandom;
        if (secureRandom != null) {
            this.signer.init(true, new TPlO3(aAnYcstGeneratePrivateKeyParameter, secureRandom));
        } else {
            this.signer.init(true, aAnYcstGeneratePrivateKeyParameter);
        }
    }

    @Override // java.security.SignatureSpi
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        JQAVH jqavhGeneratePublicKeyParameter;
        if (publicKey instanceof BCDSTU4145PublicKey) {
            BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) publicKey;
            jqavhGeneratePublicKeyParameter = bCDSTU4145PublicKey.engineGetKeyParameters();
            this.digest = new XbU7b(expandSbox(bCDSTU4145PublicKey.getSbox()));
        } else {
            jqavhGeneratePublicKeyParameter = ECUtil.generatePublicKeyParameter(publicKey);
            this.digest = new XbU7b(expandSbox(LNd998w.ivfTYNl()));
        }
        this.signer.init(false, jqavhGeneratePublicKeyParameter);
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
            byte[] byteArray = bigIntegerArrEszJ2B0a[0].toByteArray();
            byte[] byteArray2 = bigIntegerArrEszJ2B0a[1].toByteArray();
            int length = (byteArray.length > byteArray2.length ? byteArray.length : byteArray2.length) * 2;
            byte[] bArr2 = new byte[length];
            System.arraycopy(byteArray2, 0, bArr2, (length / 2) - byteArray2.length, byteArray2.length);
            System.arraycopy(byteArray, 0, bArr2, length - byteArray.length, byteArray.length);
            return new BcXKTU(bArr2).getEncoded();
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
            byte[] bArrEgsKh = ((Jg4Z0Io9) RkdvoZ.sMxPLer(bArr)).egsKh();
            byte[] bArr3 = new byte[bArrEgsKh.length / 2];
            byte[] bArr4 = new byte[bArrEgsKh.length / 2];
            System.arraycopy(bArrEgsKh, 0, bArr4, 0, bArrEgsKh.length / 2);
            System.arraycopy(bArrEgsKh, bArrEgsKh.length / 2, bArr3, 0, bArrEgsKh.length / 2);
            BigInteger[] bigIntegerArr = {new BigInteger(1, bArr3), new BigInteger(1, bArr4)};
            return this.signer.aXYSYCVY(bArr2, bigIntegerArr[0], bigIntegerArr[1]);
        } catch (Exception unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    public byte[] expandSbox(byte[] bArr) {
        byte[] bArr2 = new byte[128];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = i10 * 2;
            bArr2[i11] = (byte) ((bArr[i10] >> 4) & 15);
            bArr2[i11 + 1] = (byte) (bArr[i10] & 15);
        }
        return bArr2;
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
