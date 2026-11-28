package p335ks;

import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStore;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.Collection;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements VI3TfJlk {
    public final boolean fdmP9GD;
    public final boolean gmzPK;
    public final CRLSelector njNibPNp;
    public final boolean vo5p9AUA;
    public final byte[] xINpNt2d;
    public final BigInteger zYD7SXW6;

    public static class AAnYcst {
        public final CRLSelector eszJ2B0a;
        public boolean aXYSYCVY = false;
        public boolean eLbhX59K = false;
        public BigInteger zDWsfFRp = null;
        public byte[] ivfTYNl = null;
        public boolean osx7Pl0E = false;

        public AAnYcst(CRLSelector cRLSelector) {
            this.eszJ2B0a = (CRLSelector) cRLSelector.clone();
        }

        public VVpVRy dUI84() {
            return new VVpVRy(this);
        }

        public AAnYcst oZ7qYn(boolean z10) {
            this.eLbhX59K = z10;
            return this;
        }

        public void qLLw0g(BigInteger bigInteger) {
            this.zDWsfFRp = bigInteger;
        }

        public void rjljd6i(byte[] bArr) {
            this.ivfTYNl = wt.MY3jR.oZ7qYn(bArr);
        }

        public void zPJpxWz(boolean z10) {
            this.osx7Pl0E = z10;
        }
    }

    public static class RFQ3AA8 extends X509CRLSelector {
        public final VVpVRy njNibPNp;

        public RFQ3AA8(VVpVRy vVpVRy) {
            this.njNibPNp = vVpVRy;
            if (vVpVRy.njNibPNp instanceof X509CRLSelector) {
                X509CRLSelector x509CRLSelector = (X509CRLSelector) vVpVRy.njNibPNp;
                setCertificateChecking(x509CRLSelector.getCertificateChecking());
                setDateAndTime(x509CRLSelector.getDateAndTime());
                setIssuers(x509CRLSelector.getIssuers());
                setMinCRLNumber(x509CRLSelector.getMinCRL());
                setMaxCRLNumber(x509CRLSelector.getMaxCRL());
            }
        }

        @Override // java.security.cert.X509CRLSelector, java.security.cert.CRLSelector
        public boolean match(CRL crl) {
            VVpVRy vVpVRy = this.njNibPNp;
            if (vVpVRy == null) {
                return crl != null;
            }
            return vVpVRy.match(crl);
        }
    }

    public VVpVRy(AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst.eszJ2B0a;
        this.vo5p9AUA = aAnYcst.aXYSYCVY;
        this.gmzPK = aAnYcst.eLbhX59K;
        this.zYD7SXW6 = aAnYcst.zDWsfFRp;
        this.xINpNt2d = aAnYcst.ivfTYNl;
        this.fdmP9GD = aAnYcst.osx7Pl0E;
    }

    public static Collection aXYSYCVY(VVpVRy vVpVRy, CertStore certStore) {
        return certStore.getCRLs(new RFQ3AA8(vVpVRy));
    }

    public X509Certificate eLbhX59K() {
        CRLSelector cRLSelector = this.njNibPNp;
        if (cRLSelector instanceof X509CRLSelector) {
            return ((X509CRLSelector) cRLSelector).getCertificateChecking();
        }
        return null;
    }

    public boolean ivfTYNl() {
        return this.vo5p9AUA;
    }

    public boolean zDWsfFRp() {
        return this.gmzPK;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        if (wt.MY3jR.eLbhX59K(r0, r2) == false) goto L34;
     */
    @Override // wt.VI3TfJlk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean match(java.security.cert.CRL r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof java.security.cert.X509CRL
            if (r0 != 0) goto Lb
        L4:
            java.security.cert.CRLSelector r0 = r4.njNibPNp
            boolean r5 = r0.match(r5)
            return r5
        Lb:
            r0 = r5
            java.security.cert.X509CRL r0 = (java.security.cert.X509CRL) r0
            r1 = 0
            gr.JmXmcSi r2 = p696wr.Jg4Z0Io9.cOkM2     // Catch: java.lang.Exception -> L6a
            java.lang.String r2 = r2.d3penA()     // Catch: java.lang.Exception -> L6a
            byte[] r2 = r0.getExtensionValue(r2)     // Catch: java.lang.Exception -> L6a
            if (r2 == 0) goto L28
            gr.Jg4Z0Io9 r2 = p211gr.Jg4Z0Io9.fk0tr(r2)     // Catch: java.lang.Exception -> L6a
            byte[] r2 = r2.egsKh()     // Catch: java.lang.Exception -> L6a
            gr.VI3TfJlk r2 = p211gr.VI3TfJlk.fk0tr(r2)     // Catch: java.lang.Exception -> L6a
            goto L29
        L28:
            r2 = 0
        L29:
            boolean r3 = r4.ivfTYNl()
            if (r3 == 0) goto L32
            if (r2 != 0) goto L32
            return r1
        L32:
            boolean r3 = r4.zDWsfFRp()
            if (r3 == 0) goto L3b
            if (r2 == 0) goto L3b
            return r1
        L3b:
            if (r2 == 0) goto L4f
            java.math.BigInteger r3 = r4.zYD7SXW6
            if (r3 == 0) goto L4f
            java.math.BigInteger r2 = r2.egsKh()
            java.math.BigInteger r3 = r4.zYD7SXW6
            int r2 = r2.compareTo(r3)
            r3 = 1
            if (r2 != r3) goto L4f
            return r1
        L4f:
            boolean r2 = r4.fdmP9GD
            if (r2 == 0) goto L4
            gr.JmXmcSi r2 = p696wr.Jg4Z0Io9.sRtu3PUY
            java.lang.String r2 = r2.d3penA()
            byte[] r0 = r0.getExtensionValue(r2)
            byte[] r2 = r4.xINpNt2d
            if (r2 != 0) goto L64
            if (r0 == 0) goto L4
            return r1
        L64:
            boolean r0 = wt.MY3jR.eLbhX59K(r0, r2)
            if (r0 != 0) goto L4
        L6a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p335ks.VVpVRy.match(java.security.cert.CRL):boolean");
    }

    public Object clone() {
        return this;
    }
}
