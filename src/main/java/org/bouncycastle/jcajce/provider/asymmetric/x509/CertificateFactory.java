package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p211gr.U080F;
import p211gr.XbU7b;
import p457os.MY3jR;
import p457os.RFQ3AA8;
import p486pr.XR9Xco;
import p696wr.SFMiYa;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class CertificateFactory extends CertificateFactorySpi {
    private static final PEMUtil PEM_CERT_PARSER = new PEMUtil("CERTIFICATE");
    private static final PEMUtil PEM_CRL_PARSER = new PEMUtil("CRL");
    private static final PEMUtil PEM_PKCS7_PARSER = new PEMUtil("PKCS7");
    private final RFQ3AA8 bcHelper = new MY3jR();
    private ItX6BnZf sData = null;
    private int sDataObjectCount = 0;
    private InputStream currentStream = null;
    private ItX6BnZf sCrlData = null;
    private int sCrlDataObjectCount = 0;
    private InputStream currentCrlStream = null;

    public static class ExCertificateException extends CertificateException {
        private Throwable cause;

        public ExCertificateException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        public ExCertificateException(Throwable th2) {
            this.cause = th2;
        }
    }

    private CRL doGenerateCRL(InputStream inputStream, boolean z10) throws CRLException {
        InputStream inputStream2 = this.currentCrlStream;
        if (inputStream2 == null || inputStream2 != inputStream) {
            this.currentCrlStream = inputStream;
            this.sCrlData = null;
            this.sCrlDataObjectCount = 0;
        }
        try {
            ItX6BnZf itX6BnZf = this.sCrlData;
            if (itX6BnZf != null) {
                if (this.sCrlDataObjectCount != itX6BnZf.size()) {
                    return getCRL();
                }
                this.sCrlData = null;
                this.sCrlDataObjectCount = 0;
                return null;
            }
            if (!inputStream.markSupported()) {
                inputStream = new ByteArrayInputStream(AAnYcst.zDWsfFRp(inputStream));
            }
            inputStream.mark(1);
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            inputStream.reset();
            return i10 != 48 ? readPEMCRL(inputStream, z10) : readDERCRL(new U080F(inputStream, true));
        } catch (CRLException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new CRLException(e11.toString());
        }
    }

    private Certificate doGenerateCertificate(InputStream inputStream, boolean z10) throws CertificateException {
        InputStream inputStream2 = this.currentStream;
        if (inputStream2 == null || inputStream2 != inputStream) {
            this.currentStream = inputStream;
            this.sData = null;
            this.sDataObjectCount = 0;
        }
        try {
            ItX6BnZf itX6BnZf = this.sData;
            if (itX6BnZf != null) {
                if (this.sDataObjectCount != itX6BnZf.size()) {
                    return getCertificate();
                }
                this.sData = null;
                this.sDataObjectCount = 0;
                return null;
            }
            if (!inputStream.markSupported()) {
                inputStream = new ByteArrayInputStream(AAnYcst.zDWsfFRp(inputStream));
            }
            inputStream.mark(1);
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            inputStream.reset();
            return i10 != 48 ? readPEMCertificate(inputStream, z10) : readDERCertificate(new U080F(inputStream));
        } catch (Exception e10) {
            throw new ExCertificateException("parsing issue: " + e10.getMessage(), e10);
        }
    }

    private CRL getCRL() throws CRLException {
        ItX6BnZf itX6BnZf = this.sCrlData;
        if (itX6BnZf == null || this.sCrlDataObjectCount >= itX6BnZf.size()) {
            return null;
        }
        ItX6BnZf itX6BnZf2 = this.sCrlData;
        int i10 = this.sCrlDataObjectCount;
        this.sCrlDataObjectCount = i10 + 1;
        return createCRL(p696wr.U080F.zDWsfFRp(itX6BnZf2.egsKh(i10)));
    }

    private Certificate getCertificate() throws CertificateParsingException {
        if (this.sData == null) {
            return null;
        }
        while (this.sDataObjectCount < this.sData.size()) {
            ItX6BnZf itX6BnZf = this.sData;
            int i10 = this.sDataObjectCount;
            this.sDataObjectCount = i10 + 1;
            XbU7b xbU7bEgsKh = itX6BnZf.egsKh(i10);
            if (xbU7bEgsKh instanceof AliKj1I) {
                return new X509CertificateObject(this.bcHelper, SFMiYa.dUI84(xbU7bEgsKh));
            }
        }
        return null;
    }

    private CRL readDERCRL(U080F u080f) throws IOException, CRLException {
        return getCRL(AliKj1I.egsKh(u080f.uTIfLNK0()));
    }

    private Certificate readDERCertificate(U080F u080f) throws CertificateParsingException, IOException {
        return getCertificate(AliKj1I.egsKh(u080f.uTIfLNK0()));
    }

    private CRL readPEMCRL(InputStream inputStream, boolean z10) throws IOException, CRLException {
        return getCRL(PEM_CRL_PARSER.readPEMObject(inputStream, z10));
    }

    private Certificate readPEMCertificate(InputStream inputStream, boolean z10) throws CertificateParsingException, IOException {
        return getCertificate(PEM_CERT_PARSER.readPEMObject(inputStream, z10));
    }

    public CRL createCRL(p696wr.U080F u080f) throws CRLException {
        return new X509CRLObject(this.bcHelper, u080f);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CRL engineGenerateCRL(InputStream inputStream) throws CRLException {
        return doGenerateCRL(inputStream, true);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Collection engineGenerateCRLs(InputStream inputStream) throws CRLException {
        ArrayList arrayList = new ArrayList();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        while (true) {
            CRL crlDoGenerateCRL = doGenerateCRL(bufferedInputStream, arrayList.isEmpty());
            if (crlDoGenerateCRL == null) {
                return arrayList;
            }
            arrayList.add(crlDoGenerateCRL);
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(InputStream inputStream) throws CertificateException {
        return engineGenerateCertPath(inputStream, "PkiPath");
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Certificate engineGenerateCertificate(InputStream inputStream) throws CertificateException {
        return doGenerateCertificate(inputStream, true);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Collection engineGenerateCertificates(InputStream inputStream) throws CertificateException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ArrayList arrayList = new ArrayList();
        while (true) {
            Certificate certificateDoGenerateCertificate = doGenerateCertificate(bufferedInputStream, arrayList.isEmpty());
            if (certificateDoGenerateCertificate == null) {
                return arrayList;
            }
            arrayList.add(certificateDoGenerateCertificate);
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public Iterator engineGetCertPathEncodings() {
        return PKIXCertPath.certPathEncodings.iterator();
    }

    private CRL getCRL(AliKj1I aliKj1I) throws CRLException {
        if (aliKj1I == null) {
            return null;
        }
        if (aliKj1I.size() <= 1 || !(aliKj1I.ceTXybVl(0) instanceof JmXmcSi) || !aliKj1I.ceTXybVl(0).equals(p486pr.SFMiYa.cNOKsX)) {
            return createCRL(p696wr.U080F.zDWsfFRp(aliKj1I));
        }
        this.sCrlData = XR9Xco.dUI84(AliKj1I.fk0tr((AfGFIA) aliKj1I.ceTXybVl(1), true)).zDWsfFRp();
        return getCRL();
    }

    private Certificate getCertificate(AliKj1I aliKj1I) throws CertificateParsingException {
        if (aliKj1I == null) {
            return null;
        }
        if (aliKj1I.size() <= 1 || !(aliKj1I.ceTXybVl(0) instanceof JmXmcSi) || !aliKj1I.ceTXybVl(0).equals(p486pr.SFMiYa.cNOKsX)) {
            return new X509CertificateObject(this.bcHelper, SFMiYa.dUI84(aliKj1I));
        }
        this.sData = XR9Xco.dUI84(AliKj1I.fk0tr((AfGFIA) aliKj1I.ceTXybVl(1), true)).ivfTYNl();
        return getCertificate();
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(InputStream inputStream, String str) throws CertificateException {
        return new PKIXCertPath(inputStream, str);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(List list) throws CertificateException {
        for (Object obj : list) {
            if (obj != null && !(obj instanceof X509Certificate)) {
                throw new CertificateException("list contains non X509Certificate object while creating CertPath\n" + obj.toString());
            }
        }
        return new PKIXCertPath(list);
    }
}
