package org.bouncycastle.jce.provider;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Extension;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p211gr.AliKj1I;
import p211gr.Bv3FS;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.W7Cnq5;
import p335ks.U080F;
import p456or.AAnYcst;
import p456or.GU39Hcg;
import p456or.JQAVH;
import p456or.LNd998w;
import p456or.Lx1jI;
import p456or.MY3jR;
import p456or.N1vNRFSd;
import p456or.SFMiYa;
import p456or.XbU7b;
import p457os.RFQ3AA8;
import p696wr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
class OcspCache {
    private static final int DEFAULT_MAX_RESPONSE_SIZE = 32768;
    private static final int DEFAULT_TIMEOUT = 15000;
    private static Map<URI, WeakReference<Map<AAnYcst, XbU7b>>> cache = Collections.synchronizedMap(new WeakHashMap());

    /* JADX WARN: Multi-variable type inference failed */
    public static XbU7b getOcspResponse(AAnYcst aAnYcst, U080F u080f, URI uri, X509Certificate x509Certificate, List<Extension> list, RFQ3AA8 rfq3aa8) throws CertPathValidatorException {
        U080F u080f2;
        U080F u080f3;
        boolean zValidatedOcspResponse;
        XbU7b xbU7b;
        Bv3FS bv3FSQLLw0g;
        WeakReference<Map<AAnYcst, XbU7b>> weakReference = cache.get(uri);
        Map<AAnYcst, XbU7b> map = weakReference != null ? weakReference.get() : null;
        if (map != null && (xbU7b = map.get(aAnYcst)) != null) {
            AliKj1I aliKj1IQLLw0g = Lx1jI.zDWsfFRp(MY3jR.ivfTYNl(Jg4Z0Io9.fk0tr(xbU7b.ivfTYNl().dUI84()).egsKh()).q1ORKN()).qLLw0g();
            for (int i10 = 0; i10 != aliKj1IQLLw0g.size(); i10++) {
                SFMiYa sFMiYaDUI84 = SFMiYa.dUI84(aliKj1IQLLw0g.ceTXybVl(i10));
                if (aAnYcst.equals(sFMiYaDUI84.zDWsfFRp()) && (bv3FSQLLw0g = sFMiYaDUI84.qLLw0g()) != null) {
                    try {
                        if (u080f.ivfTYNl().after(bv3FSQLLw0g.ceTXybVl())) {
                            map.remove(aAnYcst);
                            xbU7b = null;
                        }
                    } catch (ParseException unused) {
                        map.remove(aAnYcst);
                    }
                }
            }
            if (xbU7b != null) {
                return xbU7b;
            }
        }
        try {
            URL url = uri.toURL();
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            w7Cnq5.eszJ2B0a(new GU39Hcg(aAnYcst, null));
            W7Cnq5 w7Cnq6 = new W7Cnq5();
            byte[] bArr = null;
            for (int i11 = 0; i11 != list.size(); i11++) {
                Extension extension = list.get(i11);
                byte[] value = extension.getValue();
                if (LNd998w.eLbhX59K.d3penA().equals(extension.getId())) {
                    bArr = value;
                }
                w7Cnq6.eszJ2B0a(new p696wr.Jg4Z0Io9(new JmXmcSi(extension.getId()), extension.isCritical(), value));
            }
            try {
                byte[] encoded = new N1vNRFSd(w7Cnq6.osx7Pl0E() != 0 ? new p456or.U080F(null, new FjjWA4N(w7Cnq5), XR9Xco.dUI84(new FjjWA4N(w7Cnq6))) : new p456or.U080F(null, new FjjWA4N(w7Cnq5), null), null).getEncoded();
                HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-type", "application/ocsp-request");
                httpURLConnection.setRequestProperty("Content-length", String.valueOf(encoded.length));
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(encoded);
                outputStream.flush();
                InputStream inputStream = httpURLConnection.getInputStream();
                int contentLength = httpURLConnection.getContentLength();
                if (contentLength < 0) {
                    contentLength = 32768;
                }
                XbU7b xbU7bZDWsfFRp = XbU7b.zDWsfFRp(yt.AAnYcst.ivfTYNl(inputStream, contentLength));
                try {
                    if (xbU7bZDWsfFRp.dUI84().ivfTYNl() != 0) {
                        throw new CertPathValidatorException("OCSP responder failed: " + xbU7bZDWsfFRp.dUI84().dUI84(), null, u080f.eszJ2B0a(), u080f.aXYSYCVY());
                    }
                    JQAVH jqavhIvfTYNl = JQAVH.ivfTYNl(xbU7bZDWsfFRp.ivfTYNl());
                    if (jqavhIvfTYNl.qLLw0g().mTWLV(LNd998w.aXYSYCVY)) {
                        u080f3 = u080f;
                        zValidatedOcspResponse = ProvOcspRevocationChecker.validatedOcspResponse(MY3jR.ivfTYNl(jqavhIvfTYNl.dUI84().egsKh()), u080f3, bArr, x509Certificate, rfq3aa8);
                    } else {
                        u080f3 = u080f;
                        zValidatedOcspResponse = false;
                    }
                    if (!zValidatedOcspResponse) {
                        throw new CertPathValidatorException("OCSP response failed to validate", null, u080f3.eszJ2B0a(), u080f3.aXYSYCVY());
                    }
                    WeakReference<Map<AAnYcst, XbU7b>> weakReference2 = cache.get(uri);
                    if (weakReference2 != null) {
                        map = weakReference2.get();
                    }
                    if (map != null) {
                        map.put(aAnYcst, xbU7bZDWsfFRp);
                    } else {
                        HashMap map2 = new HashMap();
                        map2.put(aAnYcst, xbU7bZDWsfFRp);
                        cache.put(uri, new WeakReference<>(map2));
                    }
                    return xbU7bZDWsfFRp;
                } catch (IOException e10) {
                    e = e10;
                    u080f2 = outputStream;
                }
            } catch (IOException e11) {
                e = e11;
                u080f2 = u080f;
            }
            throw new CertPathValidatorException("configuration error: " + e.getMessage(), e, u080f2.eszJ2B0a(), u080f2.aXYSYCVY());
        } catch (MalformedURLException e12) {
            throw new CertPathValidatorException("configuration error: " + e12.getMessage(), e12, u080f.eszJ2B0a(), u080f.aXYSYCVY());
        }
    }
}
