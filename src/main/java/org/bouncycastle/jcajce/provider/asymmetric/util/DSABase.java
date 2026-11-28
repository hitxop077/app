package org.bouncycastle.jcajce.provider.asymmetric.util;

import Sr.AAnYcst;
import java.math.BigInteger;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.O5Z56VT6;
import p486pr.SFMiYa;
import p696wr.AL02fFI;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DSABase extends SignatureSpi implements SFMiYa, AL02fFI {
    protected LksRT6 digest;
    protected AAnYcst encoding;
    protected O5Z56VT6 signer;

    public DSABase(LksRT6 lksRT6, O5Z56VT6 o5z56vt6, AAnYcst aAnYcst) {
        this.digest = lksRT6;
        this.signer = o5z56vt6;
        this.encoding = aAnYcst;
    }

    @Override // java.security.SignatureSpi
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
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
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.digest.update(bArr, i10, i11);
    }
}
