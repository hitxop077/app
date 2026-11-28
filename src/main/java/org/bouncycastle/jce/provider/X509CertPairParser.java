package org.bouncycastle.jce.provider;

import At.JQAVH;
import At.SFMiYa;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collection;
import org.bouncycastle.x509.util.AAnYcst;
import p211gr.AliKj1I;
import p211gr.U080F;
import p696wr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class X509CertPairParser extends SFMiYa {
    private InputStream currentStream = null;

    private JQAVH readDERCrossCertificatePair(InputStream inputStream) throws CertificateParsingException, IOException {
        return new JQAVH(VI3TfJlk.ivfTYNl((AliKj1I) new U080F(inputStream).uTIfLNK0()));
    }

    public void engineInit(InputStream inputStream) {
        this.currentStream = inputStream;
        if (inputStream.markSupported()) {
            return;
        }
        this.currentStream = new BufferedInputStream(this.currentStream);
    }

    public Object engineRead() throws AAnYcst {
        try {
            this.currentStream.mark(10);
            if (this.currentStream.read() == -1) {
                return null;
            }
            this.currentStream.reset();
            return readDERCrossCertificatePair(this.currentStream);
        } catch (Exception e10) {
            throw new AAnYcst(e10.toString(), e10);
        }
    }

    public Collection engineReadAll() throws AAnYcst {
        ArrayList arrayList = new ArrayList();
        while (true) {
            JQAVH jqavh = (JQAVH) engineRead();
            if (jqavh == null) {
                return arrayList;
            }
            arrayList.add(jqavh);
        }
    }
}
