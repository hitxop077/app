package S0;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {
    public static final Collection eszJ2B0a = new HashSet(Arrays.asList("amzn.to", "bit.ly", "bitly.com", "fb.me", "goo.gl", "is.gd", "j.mp", "lnkd.in", "ow.ly", "R.BEETAGG.COM", "r.beetagg.com", "SCN.BY", "su.pr", "t.co", "tinyurl.com", "tr.im"));

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        HTML,
        JSON,
        XML,
        TEXT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AAnYcst.HTML.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[AAnYcst.JSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[AAnYcst.XML.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[AAnYcst.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static CharSequence aXYSYCVY(String str, AAnYcst aAnYcst) {
        return eLbhX59K(str, aAnYcst, IntCompanionObject.MAX_VALUE);
    }

    public static HttpURLConnection dUI84(URL url) throws IOException {
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
            if (uRLConnection instanceof HttpURLConnection) {
                return (HttpURLConnection) uRLConnection;
            }
            throw new IOException();
        } catch (NullPointerException e10) {
            Objects.toString(url);
            throw new IOException(e10);
        }
    }

    public static CharSequence eLbhX59K(String str, AAnYcst aAnYcst, int i10) {
        String str2;
        int i11 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i11 == 1) {
            str2 = "application/xhtml+xml,text/html,text/*,*/*";
        } else if (i11 != 2) {
            str2 = i11 != 3 ? "text/*,*/*" : "application/xml,text/*,*/*";
        } else {
            str2 = "application/json,text/*,*/*";
        }
        return zDWsfFRp(str, str2, i10);
    }

    public static CharSequence eszJ2B0a(URLConnection uRLConnection, int i10) throws Throwable {
        int i11;
        String strIvfTYNl = ivfTYNl(uRLConnection);
        StringBuilder sb2 = new StringBuilder();
        InputStreamReader inputStreamReader = null;
        try {
            InputStreamReader inputStreamReader2 = new InputStreamReader(uRLConnection.getInputStream(), strIvfTYNl);
            try {
                char[] cArr = new char[RedirectTrail.MAX_SERIALIZED_LEN];
                while (sb2.length() < i10 && (i11 = inputStreamReader2.read(cArr)) > 0) {
                    sb2.append(cArr, 0, i11);
                }
                try {
                    inputStreamReader2.close();
                } catch (IOException | NullPointerException unused) {
                }
                return sb2;
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = inputStreamReader2;
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (IOException | NullPointerException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String ivfTYNl(URLConnection uRLConnection) {
        int iIndexOf;
        String headerField = uRLConnection.getHeaderField("Content-Type");
        return (headerField == null || (iIndexOf = headerField.indexOf("charset=")) < 0) ? "UTF-8" : headerField.substring(iIndexOf + 8);
    }

    public static int osx7Pl0E(HttpURLConnection httpURLConnection) throws IOException {
        try {
            httpURLConnection.connect();
            try {
                return httpURLConnection.getResponseCode();
            } catch (IllegalArgumentException | NullPointerException | StringIndexOutOfBoundsException e10) {
                throw new IOException(e10);
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException | NullPointerException | SecurityException e11) {
            throw new IOException(e11);
        }
    }

    public static CharSequence zDWsfFRp(String str, String str2, int i10) throws IOException {
        int i11 = 0;
        while (i11 < 5) {
            HttpURLConnection httpURLConnectionDUI84 = dUI84(new URL(str));
            httpURLConnectionDUI84.setInstanceFollowRedirects(true);
            httpURLConnectionDUI84.setRequestProperty("Accept", str2);
            httpURLConnectionDUI84.setRequestProperty("Accept-Charset", "utf-8,*");
            httpURLConnectionDUI84.setRequestProperty("User-Agent", "ZXing (Android)");
            try {
                int iOsx7Pl0E = osx7Pl0E(httpURLConnectionDUI84);
                if (iOsx7Pl0E == 200) {
                    CharSequence charSequenceEszJ2B0a = eszJ2B0a(httpURLConnectionDUI84, i10);
                    httpURLConnectionDUI84.disconnect();
                    return charSequenceEszJ2B0a;
                }
                if (iOsx7Pl0E != 302) {
                    throw new IOException("Bad HTTP response: " + iOsx7Pl0E);
                }
                String headerField = httpURLConnectionDUI84.getHeaderField("Location");
                if (headerField == null) {
                    throw new IOException("No Location");
                }
                i11++;
                httpURLConnectionDUI84.disconnect();
                str = headerField;
            } catch (Throwable th2) {
                httpURLConnectionDUI84.disconnect();
                throw th2;
            }
        }
        throw new IOException("Too many redirects");
    }
}
