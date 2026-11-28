package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Er.Gyx10a;
import Er.Jg4Z0Io9;
import Er.JmXmcSi;
import Er.O5Z56VT6;
import Er.VI3TfJlk;
import Er.XR9Xco;
import Fr.RFQ3AA8;
import Gr.O0DWnU;
import Or.FtRxP0tp;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.MY3jR;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.ROakya;
import p486pr.SFMiYa;
import p696wr.AAnYcst;
import p696wr.NUIvmoc;

/* JADX INFO: loaded from: classes5.dex */
public class DigestSignatureSpi extends SignatureSpi {
    private AAnYcst algId;
    private MY3jR cipher;
    private LksRT6 digest;

    public static class MD2 extends DigestSignatureSpi {
        public MD2() {
            super(SFMiYa.qCP0O, new VI3TfJlk(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class MD4 extends DigestSignatureSpi {
        public MD4() {
            super(SFMiYa.e13FQ6, new Gyx10a(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class MD5 extends DigestSignatureSpi {
        public MD5() {
            super(SFMiYa.ajI4U, Tr.MY3jR.eszJ2B0a(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class RIPEMD128 extends DigestSignatureSpi {
        public RIPEMD128() {
            super(p546rr.AAnYcst.eLbhX59K, new JmXmcSi(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class RIPEMD160 extends DigestSignatureSpi {
        public RIPEMD160() {
            super(p546rr.AAnYcst.aXYSYCVY, new Jg4Z0Io9(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class RIPEMD256 extends DigestSignatureSpi {
        public RIPEMD256() {
            super(p546rr.AAnYcst.zDWsfFRp, new XR9Xco(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA1 extends DigestSignatureSpi {
        public SHA1() {
            super(p273is.AAnYcst.rjljd6i, Tr.MY3jR.eLbhX59K(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA224 extends DigestSignatureSpi {
        public SHA224() {
            super(p427nr.AAnYcst.osx7Pl0E, Tr.MY3jR.ivfTYNl(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA256 extends DigestSignatureSpi {
        public SHA256() {
            super(p427nr.AAnYcst.eLbhX59K, Tr.MY3jR.dUI84(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA384 extends DigestSignatureSpi {
        public SHA384() {
            super(p427nr.AAnYcst.zDWsfFRp, Tr.MY3jR.rjljd6i(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA3_224 extends DigestSignatureSpi {
        public SHA3_224() {
            super(p427nr.AAnYcst.rjljd6i, Tr.MY3jR.qLLw0g(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA3_256 extends DigestSignatureSpi {
        public SHA3_256() {
            super(p427nr.AAnYcst.zPJpxWz, Tr.MY3jR.uTIfLNK0(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA3_384 extends DigestSignatureSpi {
        public SHA3_384() {
            super(p427nr.AAnYcst.qLLw0g, Tr.MY3jR.yxejkub(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA3_512 extends DigestSignatureSpi {
        public SHA3_512() {
            super(p427nr.AAnYcst.q1ORKN, Tr.MY3jR.rJCQt16(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA512 extends DigestSignatureSpi {
        public SHA512() {
            super(p427nr.AAnYcst.ivfTYNl, Tr.MY3jR.rtsRj(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA512_224 extends DigestSignatureSpi {
        public SHA512_224() {
            super(p427nr.AAnYcst.dUI84, Tr.MY3jR.n84TFkA9(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class SHA512_256 extends DigestSignatureSpi {
        public SHA512_256() {
            super(p427nr.AAnYcst.oZ7qYn, Tr.MY3jR.bsO5Vo(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public static class noneRSA extends DigestSignatureSpi {
        public noneRSA() {
            super(new O5Z56VT6(), new RFQ3AA8(new O0DWnU()));
        }
    }

    public DigestSignatureSpi(p211gr.JmXmcSi jmXmcSi, LksRT6 lksRT6, MY3jR mY3jR) {
        this.digest = lksRT6;
        this.cipher = mY3jR;
        this.algId = new AAnYcst(jmXmcSi, ROakya.vo5p9AUA);
    }

    private byte[] derEncode(byte[] bArr) throws IOException {
        AAnYcst aAnYcst = this.algId;
        return aAnYcst == null ? bArr : new NUIvmoc(aAnYcst, bArr).eLbhX59K(ASN1Encoding.DER);
    }

    private String getType(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass().getName();
    }

    @Override // java.security.SignatureSpi
    public Object engineGetParameter(String str) {
        return null;
    }

    @Override // java.security.SignatureSpi
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof RSAPrivateKey) {
            FtRxP0tp ftRxP0tpGeneratePrivateKeyParameter = RSAUtil.generatePrivateKeyParameter((RSAPrivateKey) privateKey);
            this.digest.reset();
            this.cipher.init(true, ftRxP0tpGeneratePrivateKeyParameter);
        } else {
            throw new InvalidKeyException("Supplied key (" + getType(privateKey) + ") is not a RSAPrivateKey instance");
        }
    }

    @Override // java.security.SignatureSpi
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof RSAPublicKey) {
            FtRxP0tp ftRxP0tpGeneratePublicKeyParameter = RSAUtil.generatePublicKeyParameter((RSAPublicKey) publicKey);
            this.digest.reset();
            this.cipher.init(false, ftRxP0tpGeneratePublicKeyParameter);
        } else {
            throw new InvalidKeyException("Supplied key (" + getType(publicKey) + ") is not a RSAPublicKey instance");
        }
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
            byte[] bArrDerEncode = derEncode(bArr);
            return this.cipher.processBlock(bArrDerEncode, 0, bArrDerEncode.length);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new SignatureException("key too small for signature type");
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
            byte[] bArrProcessBlock = this.cipher.processBlock(bArr, 0, bArr.length);
            byte[] bArrDerEncode = derEncode(bArr2);
            if (bArrProcessBlock.length == bArrDerEncode.length) {
                return wt.MY3jR.n84TFkA9(bArrProcessBlock, bArrDerEncode);
            }
            if (bArrProcessBlock.length != bArrDerEncode.length - 2) {
                wt.MY3jR.n84TFkA9(bArrDerEncode, bArrDerEncode);
                return false;
            }
            bArrDerEncode[1] = (byte) (bArrDerEncode[1] - 2);
            byte b10 = (byte) (bArrDerEncode[3] - 2);
            bArrDerEncode[3] = b10;
            int i10 = b10 + 4;
            int i11 = b10 + 6;
            int i12 = 0;
            for (int i13 = 0; i13 < bArrDerEncode.length - i11; i13++) {
                i12 |= bArrProcessBlock[i10 + i13] ^ bArrDerEncode[i11 + i13];
            }
            for (int i14 = 0; i14 < i10; i14++) {
                i12 |= bArrProcessBlock[i14] ^ bArrDerEncode[i14];
            }
            return i12 == 0;
        } catch (Exception unused) {
        }
    }

    public DigestSignatureSpi(LksRT6 lksRT6, MY3jR mY3jR) {
        this.digest = lksRT6;
        this.cipher = mY3jR;
        this.algId = null;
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
