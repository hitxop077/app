package org.bouncycastle.jce.provider;

import At.SFMiYa;
import At.U080F;
import At.XbU7b;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.x509.util.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p486pr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class X509AttrCertParser extends SFMiYa {
    private static final PEMUtil PEM_PARSER = new PEMUtil("ATTRIBUTE CERTIFICATE");
    private ItX6BnZf sData = null;
    private int sDataObjectCount = 0;
    private InputStream currentStream = null;

    private XbU7b getCertificate() throws IOException {
        if (this.sData == null) {
            return null;
        }
        while (this.sDataObjectCount < this.sData.size()) {
            ItX6BnZf itX6BnZf = this.sData;
            int i10 = this.sDataObjectCount;
            this.sDataObjectCount = i10 + 1;
            p211gr.XbU7b xbU7bEgsKh = itX6BnZf.egsKh(i10);
            if (xbU7bEgsKh instanceof AfGFIA) {
                AfGFIA afGFIA = (AfGFIA) xbU7bEgsKh;
                if (afGFIA.kOOHmYh() == 2) {
                    return new U080F(AliKj1I.fk0tr(afGFIA, false).getEncoded());
                }
            }
        }
        return null;
    }

    private XbU7b readDERCertificate(InputStream inputStream) throws IOException {
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(new p211gr.U080F(inputStream).uTIfLNK0());
        if (aliKj1IEgsKh.size() <= 1 || !(aliKj1IEgsKh.ceTXybVl(0) instanceof JmXmcSi) || !aliKj1IEgsKh.ceTXybVl(0).equals(p486pr.SFMiYa.cNOKsX)) {
            return new U080F(aliKj1IEgsKh.getEncoded());
        }
        this.sData = new XR9Xco(AliKj1I.fk0tr((AfGFIA) aliKj1IEgsKh.ceTXybVl(1), true)).ivfTYNl();
        return getCertificate();
    }

    private XbU7b readPEMCertificate(InputStream inputStream) throws IOException {
        AliKj1I pEMObject = PEM_PARSER.readPEMObject(inputStream);
        if (pEMObject != null) {
            return new U080F(pEMObject.getEncoded());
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
            XbU7b xbU7b = (XbU7b) engineRead();
            if (xbU7b == null) {
                return arrayList;
            }
            arrayList.add(xbU7b);
        }
    }
}
