package org.bouncycastle.jce.provider;

import At.SFMiYa;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.x509.util.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p486pr.XR9Xco;
import p696wr.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class X509CRLParser extends SFMiYa {
    private static final PEMUtil PEM_PARSER = new PEMUtil("CRL");
    private ItX6BnZf sData = null;
    private int sDataObjectCount = 0;
    private InputStream currentStream = null;

    private CRL getCRL() throws CRLException {
        ItX6BnZf itX6BnZf = this.sData;
        if (itX6BnZf == null || this.sDataObjectCount >= itX6BnZf.size()) {
            return null;
        }
        ItX6BnZf itX6BnZf2 = this.sData;
        int i10 = this.sDataObjectCount;
        this.sDataObjectCount = i10 + 1;
        return new X509CRLObject(U080F.zDWsfFRp(itX6BnZf2.egsKh(i10)));
    }

    private CRL readDERCRL(InputStream inputStream) throws IOException, CRLException {
        AliKj1I aliKj1I = (AliKj1I) new p211gr.U080F(inputStream).uTIfLNK0();
        if (aliKj1I.size() <= 1 || !(aliKj1I.ceTXybVl(0) instanceof JmXmcSi) || !aliKj1I.ceTXybVl(0).equals(p486pr.SFMiYa.cNOKsX)) {
            return new X509CRLObject(U080F.zDWsfFRp(aliKj1I));
        }
        this.sData = new XR9Xco(AliKj1I.fk0tr((AfGFIA) aliKj1I.ceTXybVl(1), true)).zDWsfFRp();
        return getCRL();
    }

    private CRL readPEMCRL(InputStream inputStream) throws IOException, CRLException {
        AliKj1I pEMObject = PEM_PARSER.readPEMObject(inputStream);
        if (pEMObject != null) {
            return new X509CRLObject(U080F.zDWsfFRp(pEMObject));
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
                    return getCRL();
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
                return readPEMCRL(this.currentStream);
            }
            this.currentStream.reset();
            return readDERCRL(this.currentStream);
        } catch (Exception e10) {
            throw new AAnYcst(e10.toString(), e10);
        }
    }

    public Collection engineReadAll() throws AAnYcst {
        ArrayList arrayList = new ArrayList();
        while (true) {
            CRL crl = (CRL) engineRead();
            if (crl == null) {
                return arrayList;
            }
            arrayList.add(crl);
        }
    }
}
