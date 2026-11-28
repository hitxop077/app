package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;
import p457os.RFQ3AA8;
import p696wr.U080F;

/* JADX INFO: loaded from: classes5.dex */
class X509CRLInternal extends X509CRLImpl {
    private final byte[] encoding;
    private final CRLException exception;

    public X509CRLInternal(RFQ3AA8 rfq3aa8, U080F u080f, String str, byte[] bArr, boolean z10, byte[] bArr2, CRLException cRLException) {
        super(rfq3aa8, u080f, str, bArr, z10);
        this.encoding = bArr2;
        this.exception = cRLException;
    }

    @Override // java.security.cert.X509CRL
    public byte[] getEncoded() throws CRLException {
        CRLException cRLException = this.exception;
        if (cRLException != null) {
            throw cRLException;
        }
        byte[] bArr = this.encoding;
        if (bArr != null) {
            return bArr;
        }
        throw new CRLException();
    }
}
