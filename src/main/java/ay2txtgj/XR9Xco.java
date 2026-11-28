package ay2txtgj;

import android.net.Uri;
import com.google.common.collect.MNBnd;
import com.google.common.collect.NrgHOGN;
import com.google.common.collect.QeEV5ji;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XR9Xco extends XbU7b implements PGzD6265 {
    public final int dUI84;
    public final boolean ivfTYNl;
    public long jAM6dcNA;
    public boolean mTWLV;
    public final String oZ7qYn;
    public final int osx7Pl0E;
    public com.google.common.base.AXWzg4r q1ORKN;
    public final boolean qLLw0g;
    public int rJCQt16;
    public final PGzD6265.XbU7b rjljd6i;
    public long rtsRj;
    public NUIvmoc uTIfLNK0;
    public HttpURLConnection uYRSwDm;
    public InputStream yxejkub;
    public final PGzD6265.XbU7b zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PGzD6265.AAnYcst {
        public I1KGSb0S aXYSYCVY;
        public boolean dUI84;
        public com.google.common.base.AXWzg4r eLbhX59K;
        public boolean oZ7qYn;
        public String zDWsfFRp;
        public final PGzD6265.XbU7b eszJ2B0a = new PGzD6265.XbU7b();
        public int ivfTYNl = 8000;
        public int osx7Pl0E = 8000;

        @Override // ay2txtgj.SFMiYa.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public XR9Xco eszJ2B0a() {
            XR9Xco xR9Xco = new XR9Xco(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.eszJ2B0a, this.eLbhX59K, this.oZ7qYn);
            I1KGSb0S i1KGSb0S = this.aXYSYCVY;
            if (i1KGSb0S != null) {
                xR9Xco.zDWsfFRp(i1KGSb0S);
            }
            return xR9Xco;
        }

        public AAnYcst eLbhX59K(String str) {
            this.zDWsfFRp = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends MNBnd {
        public final Map njNibPNp;

        public RFQ3AA8(Map map) {
            this.njNibPNp = map;
        }

        public static /* synthetic */ boolean dUI84(String str) {
            return str != null;
        }

        public static /* synthetic */ boolean qLLw0g(Map.Entry entry) {
            return entry.getKey() != null;
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public boolean containsValue(Object obj) {
            return super.standardContainsValue(obj);
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public Set entrySet() {
            return NrgHOGN.aXYSYCVY(super.entrySet(), new com.google.common.base.AXWzg4r() { // from class: ay2txtgj.LksRT6
                @Override // com.google.common.base.AXWzg4r
                public final boolean apply(Object obj) {
                    return XR9Xco.RFQ3AA8.qLLw0g((Map.Entry) obj);
                }
            });
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public int hashCode() {
            return super.standardHashCode();
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public Set keySet() {
            return NrgHOGN.aXYSYCVY(super.keySet(), new com.google.common.base.AXWzg4r() { // from class: ay2txtgj.H8UuVVi
                @Override // com.google.common.base.AXWzg4r
                public final boolean apply(Object obj) {
                    return XR9Xco.RFQ3AA8.dUI84((String) obj);
                }
            });
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // com.google.common.collect.MNBnd, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        @Override // com.google.common.collect.XaeRKn
        public Map delegate() {
            return this.njNibPNp;
        }
    }

    public static void c1pvtY(HttpURLConnection httpURLConnection, long j10) {
        int i10;
        if (httpURLConnection == null || (i10 = YcaGN.eszJ2B0a) < 19 || i10 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) t3jmd7k.MY3jR.ivfTYNl(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    public static boolean n84TFkA9(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) throws PGzD6265.RFQ3AA8 {
        byte[] bArrO2Yc6s8;
        this.uTIfLNK0 = nUIvmoc;
        long j10 = 0;
        this.rtsRj = 0L;
        this.jAM6dcNA = 0L;
        rJCQt16(nUIvmoc);
        try {
            HttpURLConnection httpURLConnectionBsO5Vo = bsO5Vo(nUIvmoc);
            this.uYRSwDm = httpURLConnectionBsO5Vo;
            this.rJCQt16 = httpURLConnectionBsO5Vo.getResponseCode();
            String responseMessage = httpURLConnectionBsO5Vo.getResponseMessage();
            int i10 = this.rJCQt16;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionBsO5Vo.getHeaderFields();
                if (this.rJCQt16 == 416) {
                    if (nUIvmoc.dUI84 == AliKj1I.eLbhX59K(httpURLConnectionBsO5Vo.getHeaderField("Content-Range"))) {
                        this.mTWLV = true;
                        jAM6dcNA(nUIvmoc);
                        long j11 = nUIvmoc.oZ7qYn;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionBsO5Vo.getErrorStream();
                try {
                    bArrO2Yc6s8 = errorStream != null ? YcaGN.o2Yc6s8(errorStream) : YcaGN.osx7Pl0E;
                } catch (IOException unused) {
                    bArrO2Yc6s8 = YcaGN.osx7Pl0E;
                }
                byte[] bArr = bArrO2Yc6s8;
                rtsRj();
                throw new PGzD6265.N1vNRFSd(this.rJCQt16, responseMessage, this.rJCQt16 == 416 ? new U080F(2008) : null, headerFields, nUIvmoc, bArr);
            }
            String contentType = httpURLConnectionBsO5Vo.getContentType();
            com.google.common.base.AXWzg4r aXWzg4r = this.q1ORKN;
            if (aXWzg4r != null && !aXWzg4r.apply(contentType)) {
                rtsRj();
                throw new PGzD6265.LNd998w(contentType, nUIvmoc);
            }
            if (this.rJCQt16 == 200) {
                long j12 = nUIvmoc.dUI84;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zN84TFkA9 = n84TFkA9(httpURLConnectionBsO5Vo);
            if (zN84TFkA9) {
                this.jAM6dcNA = nUIvmoc.oZ7qYn;
            } else {
                long j13 = nUIvmoc.oZ7qYn;
                if (j13 != -1) {
                    this.jAM6dcNA = j13;
                } else {
                    long jAXYSYCVY = AliKj1I.aXYSYCVY(httpURLConnectionBsO5Vo.getHeaderField("Content-Length"), httpURLConnectionBsO5Vo.getHeaderField("Content-Range"));
                    this.jAM6dcNA = jAXYSYCVY != -1 ? jAXYSYCVY - j10 : -1L;
                }
            }
            try {
                this.yxejkub = httpURLConnectionBsO5Vo.getInputStream();
                if (zN84TFkA9) {
                    this.yxejkub = new GZIPInputStream(this.yxejkub);
                }
                this.mTWLV = true;
                jAM6dcNA(nUIvmoc);
                try {
                    eTQUrp(j10, nUIvmoc);
                    return this.jAM6dcNA;
                } catch (IOException e10) {
                    rtsRj();
                    if (e10 instanceof PGzD6265.RFQ3AA8) {
                        throw ((PGzD6265.RFQ3AA8) e10);
                    }
                    throw new PGzD6265.RFQ3AA8(e10, nUIvmoc, 2000, 1);
                }
            } catch (IOException e11) {
                rtsRj();
                throw new PGzD6265.RFQ3AA8(e11, nUIvmoc, 2000, 1);
            }
        } catch (IOException e12) {
            rtsRj();
            throw PGzD6265.RFQ3AA8.createForIOException(e12, nUIvmoc, 1);
        }
    }

    public final HttpURLConnection bsO5Vo(NUIvmoc nUIvmoc) throws IOException {
        URL url = new URL(nUIvmoc.eszJ2B0a.toString());
        int i10 = nUIvmoc.eLbhX59K;
        byte[] bArr = nUIvmoc.zDWsfFRp;
        long j10 = nUIvmoc.dUI84;
        long j11 = nUIvmoc.oZ7qYn;
        int i11 = 1;
        boolean zZDWsfFRp = nUIvmoc.zDWsfFRp(1);
        if (!this.ivfTYNl && !this.qLLw0g) {
            return sMxPLer(url, i10, bArr, j10, j11, zZDWsfFRp, true, nUIvmoc.ivfTYNl);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Too many redirects: ");
                sb2.append(i13);
                throw new PGzD6265.RFQ3AA8(new NoRouteToHostException(sb2.toString()), nUIvmoc, 2001, 1);
            }
            HttpURLConnection httpURLConnectionSMxPLer = sMxPLer(url, i10, bArr, j10, j11, zZDWsfFRp, false, nUIvmoc.ivfTYNl);
            int responseCode = httpURLConnectionSMxPLer.getResponseCode();
            String headerField = httpURLConnectionSMxPLer.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionSMxPLer.disconnect();
                url = oyaOvpOs(url, headerField, nUIvmoc);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionSMxPLer;
                }
                httpURLConnectionSMxPLer.disconnect();
                if (!this.qLLw0g || responseCode != 302) {
                    bArr = null;
                    i10 = 1;
                }
                url = oyaOvpOs(url, headerField, nUIvmoc);
            }
            i12 = i13;
            i11 = 1;
        }
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        try {
            InputStream inputStream = this.yxejkub;
            if (inputStream != null) {
                long j10 = this.jAM6dcNA;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.rtsRj;
                }
                c1pvtY(this.uYRSwDm, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new PGzD6265.RFQ3AA8(e10, (NUIvmoc) YcaGN.zPJpxWz(this.uTIfLNK0), 2000, 3);
                }
            }
            this.yxejkub = null;
            rtsRj();
            if (this.mTWLV) {
                this.mTWLV = false;
                mTWLV();
            }
        } catch (Throwable th2) {
            this.yxejkub = null;
            rtsRj();
            if (this.mTWLV) {
                this.mTWLV = false;
                mTWLV();
            }
            throw th2;
        }
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        HttpURLConnection httpURLConnection = this.uYRSwDm;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public HttpURLConnection eImdmIyv(URL url) {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
    }

    @Override // ay2txtgj.SFMiYa
    public Map eLbhX59K() {
        HttpURLConnection httpURLConnection = this.uYRSwDm;
        return httpURLConnection == null ? QeEV5ji.of() : new RFQ3AA8(httpURLConnection.getHeaderFields());
    }

    public final void eTQUrp(long j10, NUIvmoc nUIvmoc) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) YcaGN.zPJpxWz(this.yxejkub)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new PGzD6265.RFQ3AA8(new InterruptedIOException(), nUIvmoc, 2000, 1);
            }
            if (i10 == -1) {
                throw new PGzD6265.RFQ3AA8(nUIvmoc, 2008, 1);
            }
            j10 -= (long) i10;
            yxejkub(i10);
        }
    }

    public final int mK94T(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.jAM6dcNA;
        if (j10 != -1) {
            long j11 = j10 - this.rtsRj;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) YcaGN.zPJpxWz(this.yxejkub)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.rtsRj += (long) i12;
        yxejkub(i12);
        return i12;
    }

    public final URL oyaOvpOs(URL url, String str, NUIvmoc nUIvmoc) throws PGzD6265.RFQ3AA8 {
        if (str == null) {
            throw new PGzD6265.RFQ3AA8("Null location redirect", nUIvmoc, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                String strValueOf = String.valueOf(protocol);
                throw new PGzD6265.RFQ3AA8(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "), nUIvmoc, 2001, 1);
            }
            if (this.ivfTYNl || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb2 = new StringBuilder(String.valueOf(protocol2).length() + 41 + protocol.length());
            sb2.append("Disallowed cross-protocol redirect (");
            sb2.append(protocol2);
            sb2.append(" to ");
            sb2.append(protocol);
            sb2.append(")");
            throw new PGzD6265.RFQ3AA8(sb2.toString(), nUIvmoc, 2001, 1);
        } catch (MalformedURLException e10) {
            throw new PGzD6265.RFQ3AA8(e10, nUIvmoc, 2001, 1);
        }
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) throws PGzD6265.RFQ3AA8 {
        try {
            return mK94T(bArr, i10, i11);
        } catch (IOException e10) {
            throw PGzD6265.RFQ3AA8.createForIOException(e10, (NUIvmoc) YcaGN.zPJpxWz(this.uTIfLNK0), 2);
        }
    }

    public final void rtsRj() {
        HttpURLConnection httpURLConnection = this.uYRSwDm;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                t3jmd7k.O5Z56VT6.zDWsfFRp("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.uYRSwDm = null;
        }
    }

    public final HttpURLConnection sMxPLer(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map map) throws IOException {
        HttpURLConnection httpURLConnectionEImdmIyv = eImdmIyv(url);
        httpURLConnectionEImdmIyv.setConnectTimeout(this.osx7Pl0E);
        httpURLConnectionEImdmIyv.setReadTimeout(this.dUI84);
        HashMap map2 = new HashMap();
        PGzD6265.XbU7b xbU7b = this.rjljd6i;
        if (xbU7b != null) {
            map2.putAll(xbU7b.eszJ2B0a());
        }
        map2.putAll(this.zPJpxWz.eszJ2B0a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionEImdmIyv.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strEszJ2B0a = AliKj1I.eszJ2B0a(j10, j11);
        if (strEszJ2B0a != null) {
            httpURLConnectionEImdmIyv.setRequestProperty("Range", strEszJ2B0a);
        }
        String str = this.oZ7qYn;
        if (str != null) {
            httpURLConnectionEImdmIyv.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionEImdmIyv.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionEImdmIyv.setInstanceFollowRedirects(z11);
        httpURLConnectionEImdmIyv.setDoOutput(bArr != null);
        httpURLConnectionEImdmIyv.setRequestMethod(NUIvmoc.eLbhX59K(i10));
        if (bArr == null) {
            httpURLConnectionEImdmIyv.connect();
            return httpURLConnectionEImdmIyv;
        }
        httpURLConnectionEImdmIyv.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionEImdmIyv.connect();
        OutputStream outputStream = httpURLConnectionEImdmIyv.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionEImdmIyv;
    }

    public XR9Xco(String str, int i10, int i11, boolean z10, PGzD6265.XbU7b xbU7b, com.google.common.base.AXWzg4r aXWzg4r, boolean z11) {
        super(true);
        this.oZ7qYn = str;
        this.osx7Pl0E = i10;
        this.dUI84 = i11;
        this.ivfTYNl = z10;
        this.rjljd6i = xbU7b;
        this.q1ORKN = aXWzg4r;
        this.zPJpxWz = new PGzD6265.XbU7b();
        this.qLLw0g = z11;
    }
}
