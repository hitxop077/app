package retrofit2;

import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import kotlin.UByte;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class ItX6BnZf {
    public static final char[] q1ORKN = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern uTIfLNK0 = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final HttpUrl aXYSYCVY;
    public MediaType dUI84;
    public String eLbhX59K;
    public final String eszJ2B0a;
    public final Request.Builder ivfTYNl = new Request.Builder();
    public final boolean oZ7qYn;
    public final Headers.Builder osx7Pl0E;
    public RequestBody qLLw0g;
    public MultipartBody.Builder rjljd6i;
    public HttpUrl.Builder zDWsfFRp;
    public FormBody.Builder zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends RequestBody {
        public final MediaType aXYSYCVY;
        public final RequestBody eszJ2B0a;

        public MY3jR(RequestBody requestBody, MediaType mediaType) {
            this.eszJ2B0a = requestBody;
            this.aXYSYCVY = mediaType;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.eszJ2B0a.contentLength();
        }

        @Override // okhttp3.RequestBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            return this.aXYSYCVY;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(p090cr.XbU7b xbU7b) throws IOException {
            this.eszJ2B0a.writeTo(xbU7b);
        }
    }

    public ItX6BnZf(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z10, boolean z11, boolean z12) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = httpUrl;
        this.eLbhX59K = str2;
        this.dUI84 = mediaType;
        this.oZ7qYn = z10;
        if (headers != null) {
            this.osx7Pl0E = headers.newBuilder();
        } else {
            this.osx7Pl0E = new Headers.Builder();
        }
        if (z11) {
            this.zPJpxWz = new FormBody.Builder();
        } else if (z12) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.rjljd6i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    public static String rjljd6i(String str, boolean z10) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
                n1vNRFSd.supclA(str, 0, iCharCount);
                zPJpxWz(n1vNRFSd, str, iCharCount, length, z10);
                return n1vNRFSd.jdF33N();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    public static void zPJpxWz(p090cr.N1vNRFSd n1vNRFSd, String str, int i10, int i11, boolean z10) throws EOFException {
        p090cr.N1vNRFSd n1vNRFSd2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (n1vNRFSd2 == null) {
                        n1vNRFSd2 = new p090cr.N1vNRFSd();
                    }
                    n1vNRFSd2.tLvuDX9(iCodePointAt);
                    long size = n1vNRFSd2.size();
                    for (long j10 = 0; j10 < size; j10++) {
                        byte bUYRSwDm = n1vNRFSd2.uYRSwDm(j10);
                        int i12 = bUYRSwDm & UByte.MAX_VALUE;
                        n1vNRFSd.bJd1xA(37);
                        char[] cArr = q1ORKN;
                        n1vNRFSd.bJd1xA(cArr[(i12 >> 4) & 15]);
                        n1vNRFSd.bJd1xA(cArr[bUYRSwDm & 15]);
                    }
                    n1vNRFSd2.eszJ2B0a();
                } else {
                    n1vNRFSd.tLvuDX9(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    public void aXYSYCVY(String str, String str2, boolean z10) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            if (z10) {
                this.osx7Pl0E.addUnsafeNonAscii(str, str2);
                return;
            } else {
                this.osx7Pl0E.add(str, str2);
                return;
            }
        }
        try {
            this.dUI84 = MediaType.get(str2);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e10);
        }
    }

    public void dUI84(String str, String str2, boolean z10) {
        String str3 = this.eLbhX59K;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.aXYSYCVY.newBuilder(str3);
            this.zDWsfFRp = builderNewBuilder;
            if (builderNewBuilder == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.aXYSYCVY + ", Relative: " + this.eLbhX59K);
            }
            this.eLbhX59K = null;
        }
        if (z10) {
            this.zDWsfFRp.addEncodedQueryParameter(str, str2);
        } else {
            this.zDWsfFRp.addQueryParameter(str, str2);
        }
    }

    public void eLbhX59K(Headers headers) {
        this.osx7Pl0E.addAll(headers);
    }

    public void eszJ2B0a(String str, String str2, boolean z10) {
        if (z10) {
            this.zPJpxWz.addEncoded(str, str2);
        } else {
            this.zPJpxWz.add(str, str2);
        }
    }

    public void ivfTYNl(MultipartBody.Part part) {
        this.rjljd6i.addPart(part);
    }

    public void oZ7qYn(Class cls, Object obj) {
        this.ivfTYNl.tag((Class<? super Object>) cls, obj);
    }

    public void osx7Pl0E(String str, String str2, boolean z10) {
        if (this.eLbhX59K == null) {
            throw new AssertionError();
        }
        String strRjljd6i = rjljd6i(str2, z10);
        String strReplace = this.eLbhX59K.replace("{" + str + "}", strRjljd6i);
        if (!uTIfLNK0.matcher(strReplace).matches()) {
            this.eLbhX59K = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    public void q1ORKN(RequestBody requestBody) {
        this.qLLw0g = requestBody;
    }

    public Request.Builder qLLw0g() {
        HttpUrl httpUrlResolve;
        HttpUrl.Builder builder = this.zDWsfFRp;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            httpUrlResolve = this.aXYSYCVY.resolve(this.eLbhX59K);
            if (httpUrlResolve == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.aXYSYCVY + ", Relative: " + this.eLbhX59K);
            }
        }
        RequestBody mY3jR = this.qLLw0g;
        if (mY3jR == null) {
            FormBody.Builder builder2 = this.zPJpxWz;
            if (builder2 != null) {
                mY3jR = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.rjljd6i;
                if (builder3 != null) {
                    mY3jR = builder3.build();
                } else if (this.oZ7qYn) {
                    mY3jR = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.dUI84;
        if (mediaType != null) {
            if (mY3jR != null) {
                mY3jR = new MY3jR(mY3jR, mediaType);
            } else {
                this.osx7Pl0E.add("Content-Type", mediaType.toString());
            }
        }
        return this.ivfTYNl.url(httpUrlResolve).headers(this.osx7Pl0E.build()).method(this.eszJ2B0a, mY3jR);
    }

    public void uTIfLNK0(Object obj) {
        this.eLbhX59K = obj.toString();
    }

    public void zDWsfFRp(Headers headers, RequestBody requestBody) {
        this.rjljd6i.addPart(headers, requestBody);
    }
}
