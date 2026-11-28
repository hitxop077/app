package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.security.cert.CRLException;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AAnYcst;
import p211gr.XbU7b;
import p457os.RFQ3AA8;
import p696wr.AliKj1I;
import p696wr.Jg4Z0Io9;
import p696wr.U080F;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
class X509CRLObject extends X509CRLImpl {
    private final Object cacheLock;
    private volatile int hashValue;
    private volatile boolean hashValueSet;
    private X509CRLInternal internalCRLValue;

    public static class X509CRLException extends CRLException {
        private final Throwable cause;

        public X509CRLException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        public X509CRLException(Throwable th2) {
            this.cause = th2;
        }
    }

    public X509CRLObject(RFQ3AA8 rfq3aa8, U080F u080f) throws CRLException {
        super(rfq3aa8, u080f, createSigAlgName(u080f), createSigAlgParams(u080f), isIndirectCRL(u080f));
        this.cacheLock = new Object();
    }

    private static String createSigAlgName(U080F u080f) throws CRLException {
        try {
            return X509SignatureUtil.getSignatureName(u080f.yxejkub());
        } catch (Exception e10) {
            throw new X509CRLException("CRL contents invalid: " + e10.getMessage(), e10);
        }
    }

    private static byte[] createSigAlgParams(U080F u080f) throws CRLException {
        try {
            XbU7b xbU7bQLLw0g = u080f.yxejkub().qLLw0g();
            if (xbU7bQLLw0g == null) {
                return null;
            }
            return xbU7bQLLw0g.toASN1Primitive().eLbhX59K(ASN1Encoding.DER);
        } catch (Exception e10) {
            throw new CRLException("CRL contents invalid: " + e10);
        }
    }

    private X509CRLInternal getInternalCRL() {
        byte[] bArrELbhX59K;
        X509CRLException x509CRLException;
        X509CRLInternal x509CRLInternal;
        synchronized (this.cacheLock) {
            try {
                X509CRLInternal x509CRLInternal2 = this.internalCRLValue;
                if (x509CRLInternal2 != null) {
                    return x509CRLInternal2;
                }
                try {
                    bArrELbhX59K = this.f4127c.eLbhX59K(ASN1Encoding.DER);
                    x509CRLException = null;
                } catch (IOException e10) {
                    bArrELbhX59K = null;
                    x509CRLException = new X509CRLException(e10);
                }
                X509CRLInternal x509CRLInternal3 = new X509CRLInternal(this.bcHelper, this.f4127c, this.sigAlgName, this.sigAlgParams, this.isIndirect, bArrELbhX59K, x509CRLException);
                synchronized (this.cacheLock) {
                    try {
                        if (this.internalCRLValue == null) {
                            this.internalCRLValue = x509CRLInternal3;
                        }
                        x509CRLInternal = this.internalCRLValue;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return x509CRLInternal;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private static boolean isIndirectCRL(U080F u080f) throws CRLException {
        try {
            byte[] extensionOctets = X509CRLImpl.getExtensionOctets(u080f, Jg4Z0Io9.sRtu3PUY.d3penA());
            if (extensionOctets == null) {
                return false;
            }
            return AliKj1I.qLLw0g(extensionOctets).yxejkub();
        } catch (Exception e10) {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", e10);
        }
    }

    @Override // java.security.cert.X509CRL
    public boolean equals(Object obj) {
        X509CRLInternal internalCRL;
        AAnYcst aAnYcstQ1ORKN;
        if (this == obj) {
            return true;
        }
        if (obj instanceof X509CRLObject) {
            X509CRLObject x509CRLObject = (X509CRLObject) obj;
            if (this.hashValueSet && x509CRLObject.hashValueSet) {
                if (this.hashValue != x509CRLObject.hashValue) {
                    return false;
                }
            } else if ((this.internalCRLValue == null || x509CRLObject.internalCRLValue == null) && (aAnYcstQ1ORKN = this.f4127c.q1ORKN()) != null && !aAnYcstQ1ORKN.mTWLV(x509CRLObject.f4127c.q1ORKN())) {
                return false;
            }
            internalCRL = getInternalCRL();
            obj = x509CRLObject.getInternalCRL();
        } else {
            internalCRL = getInternalCRL();
        }
        return internalCRL.equals(obj);
    }

    @Override // java.security.cert.X509CRL
    public byte[] getEncoded() throws CRLException {
        return MY3jR.oZ7qYn(getInternalCRL().getEncoded());
    }

    @Override // java.security.cert.X509CRL
    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = getInternalCRL().hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }
}
