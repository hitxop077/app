package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.io.IOException;
import java.security.SignatureException;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class SignatureSpiLe extends SignatureSpi {
    @Override // org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi, java.security.SignatureSpi
    public byte[] engineSign() throws SignatureException {
        byte[] bArrEgsKh = Jg4Z0Io9.fk0tr(super.engineSign()).egsKh();
        reverseBytes(bArrEgsKh);
        try {
            return new BcXKTU(bArrEgsKh).getEncoded();
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi, java.security.SignatureSpi
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        try {
            byte[] bArrEgsKh = ((Jg4Z0Io9) RkdvoZ.sMxPLer(bArr)).egsKh();
            reverseBytes(bArrEgsKh);
            try {
                return super.engineVerify(new BcXKTU(bArrEgsKh).getEncoded());
            } catch (SignatureException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new SignatureException(e11.toString());
            }
        } catch (IOException unused) {
            throw new SignatureException("error decoding signature bytes.");
        }
    }

    public void reverseBytes(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[(bArr.length - 1) - i10];
            bArr[(bArr.length - 1) - i10] = b10;
        }
    }
}
