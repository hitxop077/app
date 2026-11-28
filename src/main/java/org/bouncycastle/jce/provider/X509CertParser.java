package org.bouncycastle.jce.provider;

import At.SFMiYa;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.x509.util.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p211gr.U080F;
import p211gr.XbU7b;
import p486pr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class X509CertParser extends SFMiYa {
    private static final PEMUtil PEM_PARSER = new PEMUtil("CERTIFICATE");
    private ItX6BnZf sData = null;
    private int sDataObjectCount = 0;
    private InputStream currentStream = null;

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
                return new X509CertificateObject(p696wr.SFMiYa.dUI84(xbU7bEgsKh));
            }
        }
        return null;
    }

    private Certificate readDERCertificate(InputStream inputStream) throws CertificateParsingException, IOException {
        AliKj1I aliKj1I = (AliKj1I) new U080F(inputStream).uTIfLNK0();
        if (aliKj1I.size() <= 1 || !(aliKj1I.ceTXybVl(0) instanceof JmXmcSi) || !aliKj1I.ceTXybVl(0).equals(p486pr.SFMiYa.cNOKsX)) {
            return new X509CertificateObject(p696wr.SFMiYa.dUI84(aliKj1I));
        }
        this.sData = new XR9Xco(AliKj1I.fk0tr((AfGFIA) aliKj1I.ceTXybVl(1), true)).ivfTYNl();
        return getCertificate();
    }

    private Certificate readPEMCertificate(InputStream inputStream) throws CertificateParsingException, IOException {
        AliKj1I pEMObject = PEM_PARSER.readPEMObject(inputStream);
        if (pEMObject != null) {
            return new X509CertificateObject(p696wr.SFMiYa.dUI84(pEMObject));
        }
        return null;
    }

    public void engineInit(InputStream inputStream) {
        this.currentStream = inputStream;
        this.sData = null;
        this.sDataObjectCount = 0;
        if (inputStream.markSupported()) {
            return;
        }
        this.currentStream = new BufferedInputStream(this.currentStream);
    }

    public Object engineRead() throws AAnYcst {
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
            this.currentStream.mark(10);
            int i10 = this.currentStream.read();
            if (i10 == -1) {
                return null;
            }
            if (i10 != 48) {
                this.currentStream.reset();
                return readPEMCertificate(this.currentStream);
            }
            this.currentStream.reset();
            return readDERCertificate(this.currentStream);
        } catch (Exception e10) {
            throw new AAnYcst(e10.toString(), e10);
        }
    }

    public Collection engineReadAll() throws AAnYcst {
        ArrayList arrayList = new ArrayList();
        while (true) {
            Certificate certificate = (Certificate) engineRead();
            if (certificate == null) {
                return arrayList;
            }
            arrayList.add(certificate);
        }
    }
}
