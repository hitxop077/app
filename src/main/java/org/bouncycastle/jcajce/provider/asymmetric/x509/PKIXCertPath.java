package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchProviderException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.security.auth.x500.X500Principal;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.Ctz0A;
import p211gr.FjjWA4N;
import p211gr.RkdvoZ;
import p211gr.U080F;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p457os.MY3jR;
import p457os.RFQ3AA8;
import p486pr.SFMiYa;
import p486pr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXCertPath extends CertPath {
    static final List certPathEncodings;
    private List certificates;
    private final RFQ3AA8 helper;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        certPathEncodings = Collections.unmodifiableList(arrayList);
    }

    public PKIXCertPath(InputStream inputStream, String str) throws CertificateException {
        super("X.509");
        MY3jR mY3jR = new MY3jR();
        this.helper = mY3jR;
        try {
            if (!str.equalsIgnoreCase("PkiPath")) {
                if (!str.equalsIgnoreCase("PKCS7") && !str.equalsIgnoreCase("PEM")) {
                    throw new CertificateException("unsupported encoding: " + str);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                this.certificates = new ArrayList();
                java.security.cert.CertificateFactory certificateFactoryZDWsfFRp = mY3jR.zDWsfFRp("X.509");
                while (true) {
                    Certificate certificateGenerateCertificate = certificateFactoryZDWsfFRp.generateCertificate(bufferedInputStream);
                    if (certificateGenerateCertificate == null) {
                        break;
                    } else {
                        this.certificates.add(certificateGenerateCertificate);
                    }
                }
            } else {
                RkdvoZ rkdvoZUTIfLNK0 = new U080F(inputStream).uTIfLNK0();
                if (!(rkdvoZUTIfLNK0 instanceof AliKj1I)) {
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                }
                Enumeration enumerationD3penA = ((AliKj1I) rkdvoZUTIfLNK0).d3penA();
                this.certificates = new ArrayList();
                java.security.cert.CertificateFactory certificateFactoryZDWsfFRp2 = mY3jR.zDWsfFRp("X.509");
                while (enumerationD3penA.hasMoreElements()) {
                    this.certificates.add(0, certificateFactoryZDWsfFRp2.generateCertificate(new ByteArrayInputStream(((XbU7b) enumerationD3penA.nextElement()).toASN1Primitive().eLbhX59K(ASN1Encoding.DER))));
                }
            }
            this.certificates = sortCerts(this.certificates);
        } catch (IOException e10) {
            throw new CertificateException("IOException throw while decoding CertPath:\n" + e10.toString());
        } catch (NoSuchProviderException e11) {
            throw new CertificateException("BouncyCastle provider not found while trying to get a CertificateFactory:\n" + e11.toString());
        }
    }

    private List sortCerts(List list) {
        if (list.size() >= 2) {
            X500Principal issuerX500Principal = ((X509Certificate) list.get(0)).getIssuerX500Principal();
            for (int i10 = 1; i10 != list.size(); i10++) {
                if (!issuerX500Principal.equals(((X509Certificate) list.get(i10)).getSubjectX500Principal())) {
                    ArrayList arrayList = new ArrayList(list.size());
                    ArrayList arrayList2 = new ArrayList(list);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        X509Certificate x509Certificate = (X509Certificate) list.get(i11);
                        X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                        int i12 = 0;
                        while (true) {
                            if (i12 == list.size()) {
                                arrayList.add(x509Certificate);
                                list.remove(i11);
                                break;
                            }
                            if (((X509Certificate) list.get(i12)).getIssuerX500Principal().equals(subjectX500Principal)) {
                                break;
                            }
                            i12++;
                        }
                    }
                    if (arrayList.size() <= 1) {
                        for (int i13 = 0; i13 != arrayList.size(); i13++) {
                            X500Principal issuerX500Principal2 = ((X509Certificate) arrayList.get(i13)).getIssuerX500Principal();
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                X509Certificate x509Certificate2 = (X509Certificate) list.get(i14);
                                if (issuerX500Principal2.equals(x509Certificate2.getSubjectX500Principal())) {
                                    arrayList.add(x509Certificate2);
                                    list.remove(i14);
                                    break;
                                }
                            }
                        }
                        if (list.size() <= 0) {
                            return arrayList;
                        }
                    }
                    return arrayList2;
                }
                issuerX500Principal = ((X509Certificate) list.get(i10)).getIssuerX500Principal();
            }
        }
        return list;
    }

    private RkdvoZ toASN1Object(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new U080F(x509Certificate.getEncoded()).uTIfLNK0();
        } catch (Exception e10) {
            throw new CertificateEncodingException("Exception while encoding certificate: " + e10.toString());
        }
    }

    private byte[] toDEREncoded(XbU7b xbU7b) throws CertificateEncodingException {
        try {
            return xbU7b.toASN1Primitive().eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CertificateEncodingException("Exception thrown: " + e10);
        }
    }

    @Override // java.security.cert.CertPath
    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.certificates));
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded() throws CertificateEncodingException {
        Iterator encodings = getEncodings();
        if (!encodings.hasNext()) {
            return null;
        }
        Object next = encodings.next();
        if (next instanceof String) {
            return getEncoded((String) next);
        }
        return null;
    }

    @Override // java.security.cert.CertPath
    public Iterator getEncodings() {
        return certPathEncodings.iterator();
    }

    public PKIXCertPath(List list) {
        super("X.509");
        this.helper = new MY3jR();
        this.certificates = sortCerts(new ArrayList(list));
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded(String str) throws CertificateEncodingException {
        if (str.equalsIgnoreCase("PkiPath")) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            List list = this.certificates;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                w7Cnq5.eszJ2B0a(toASN1Object((X509Certificate) listIterator.previous()));
            }
            return toDEREncoded(new FjjWA4N(w7Cnq5));
        }
        int i10 = 0;
        if (str.equalsIgnoreCase("PKCS7")) {
            p486pr.RFQ3AA8 rfq3aa8 = new p486pr.RFQ3AA8(SFMiYa.pIeOLUO0, null);
            W7Cnq5 w7Cnq6 = new W7Cnq5();
            while (i10 != this.certificates.size()) {
                w7Cnq6.eszJ2B0a(toASN1Object((X509Certificate) this.certificates.get(i10)));
                i10++;
            }
            return toDEREncoded(new p486pr.RFQ3AA8(SFMiYa.cNOKsX, new XR9Xco(new VI3TfJlk(1L), new Ctz0A(), rfq3aa8, new Ctz0A(w7Cnq6), null, new Ctz0A())));
        }
        if (!str.equalsIgnoreCase("PEM")) {
            throw new CertificateEncodingException("unsupported encoding: " + str);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zt.RFQ3AA8 rfq3aa9 = new zt.RFQ3AA8(new OutputStreamWriter(byteArrayOutputStream));
        while (i10 != this.certificates.size()) {
            try {
                rfq3aa9.ivfTYNl(new zt.MY3jR("CERTIFICATE", ((X509Certificate) this.certificates.get(i10)).getEncoded()));
                i10++;
            } catch (Exception unused) {
                throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
            }
        }
        rfq3aa9.close();
        return byteArrayOutputStream.toByteArray();
    }
}
