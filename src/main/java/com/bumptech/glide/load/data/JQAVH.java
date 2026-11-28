package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JQAVH implements LNd998w {
    public static final AAnYcst vskcqLTQ = new MY3jR();
    public volatile boolean fdmP9GD;
    public final AAnYcst gmzPK;
    public final wjevkne.AAnYcst njNibPNp;
    public final int vo5p9AUA;
    public InputStream xINpNt2d;
    public HttpURLConnection zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        HttpURLConnection eszJ2B0a(URL url);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements AAnYcst {
        @Override // com.bumptech.glide.load.data.JQAVH.AAnYcst
        public HttpURLConnection eszJ2B0a(URL url) {
            return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        }
    }

    public JQAVH(wjevkne.AAnYcst aAnYcst, int i10) {
        this(aAnYcst, i10, vskcqLTQ);
    }

    public static boolean dUI84(int i10) {
        return i10 / 100 == 2;
    }

    public static int ivfTYNl(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            Log.isLoggable("HttpUrlFetcher", 3);
            return -1;
        }
    }

    public static boolean oZ7qYn(int i10) {
        return i10 / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public wtq3v5k.MY3jR aXYSYCVY() {
        return wtq3v5k.MY3jR.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cancel() {
        this.fdmP9GD = true;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cleanup() {
        InputStream inputStream = this.xINpNt2d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.zYD7SXW6;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.zYD7SXW6 = null;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void eLbhX59K(com.bumptech.glide.GU39Hcg gU39Hcg, LNd998w.MY3jR mY3jR) {
        long jAXYSYCVY = wjvz9nzo.W7Cnq5.aXYSYCVY();
        try {
            mY3jR.zDWsfFRp(rjljd6i(this.njNibPNp.rjljd6i(), 0, null, this.njNibPNp.ivfTYNl()));
        } catch (IOException e10) {
            Log.isLoggable("HttpUrlFetcher", 3);
            mY3jR.ivfTYNl(e10);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                wjvz9nzo.W7Cnq5.eszJ2B0a(jAXYSYCVY);
            }
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return InputStream.class;
    }

    public final InputStream osx7Pl0E(HttpURLConnection httpURLConnection) throws wtq3v5k.N1vNRFSd {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.xINpNt2d = wjvz9nzo.RFQ3AA8.ivfTYNl(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    httpURLConnection.getContentEncoding();
                }
                this.xINpNt2d = httpURLConnection.getInputStream();
            }
            return this.xINpNt2d;
        } catch (IOException e10) {
            throw new wtq3v5k.N1vNRFSd("Failed to obtain InputStream", ivfTYNl(httpURLConnection), e10);
        }
    }

    public final InputStream rjljd6i(URL url, int i10, URL url2, Map map) throws wtq3v5k.N1vNRFSd {
        if (i10 >= 5) {
            throw new wtq3v5k.N1vNRFSd("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new wtq3v5k.N1vNRFSd("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionZDWsfFRp = zDWsfFRp(url, map);
        this.zYD7SXW6 = httpURLConnectionZDWsfFRp;
        try {
            httpURLConnectionZDWsfFRp.connect();
            this.xINpNt2d = this.zYD7SXW6.getInputStream();
            if (this.fdmP9GD) {
                return null;
            }
            int iIvfTYNl = ivfTYNl(this.zYD7SXW6);
            if (dUI84(iIvfTYNl)) {
                return osx7Pl0E(this.zYD7SXW6);
            }
            if (!oZ7qYn(iIvfTYNl)) {
                if (iIvfTYNl == -1) {
                    throw new wtq3v5k.N1vNRFSd(iIvfTYNl);
                }
                try {
                    throw new wtq3v5k.N1vNRFSd(this.zYD7SXW6.getResponseMessage(), iIvfTYNl);
                } catch (IOException e10) {
                    throw new wtq3v5k.N1vNRFSd("Failed to get a response message", iIvfTYNl, e10);
                }
            }
            String headerField = this.zYD7SXW6.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new wtq3v5k.N1vNRFSd("Received empty or null redirect url", iIvfTYNl);
            }
            try {
                URL url3 = new URL(url, headerField);
                cleanup();
                return rjljd6i(url3, i10 + 1, url, map);
            } catch (MalformedURLException e11) {
                throw new wtq3v5k.N1vNRFSd("Bad redirect url: " + headerField, iIvfTYNl, e11);
            }
        } catch (IOException e12) {
            throw new wtq3v5k.N1vNRFSd("Failed to connect or obtain data", ivfTYNl(this.zYD7SXW6), e12);
        }
    }

    public final HttpURLConnection zDWsfFRp(URL url, Map map) throws wtq3v5k.N1vNRFSd {
        try {
            HttpURLConnection httpURLConnectionEszJ2B0a = this.gmzPK.eszJ2B0a(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionEszJ2B0a.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionEszJ2B0a.setConnectTimeout(this.vo5p9AUA);
            httpURLConnectionEszJ2B0a.setReadTimeout(this.vo5p9AUA);
            httpURLConnectionEszJ2B0a.setUseCaches(false);
            httpURLConnectionEszJ2B0a.setDoInput(true);
            httpURLConnectionEszJ2B0a.setInstanceFollowRedirects(false);
            return httpURLConnectionEszJ2B0a;
        } catch (IOException e10) {
            throw new wtq3v5k.N1vNRFSd("URL.openConnection threw", 0, e10);
        }
    }

    public JQAVH(wjevkne.AAnYcst aAnYcst, int i10, AAnYcst aAnYcst2) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = i10;
        this.gmzPK = aAnYcst2;
    }
}
