package com.paytmbank.networkmodule;

import android.os.CancellationSignal;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w extends UrlRequest.Callback {
    public final PBNetworkRetryPolicy aXYSYCVY;
    public Timer dUI84;
    public final PBCommonNetworkCall.MethodType eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public final long ivfTYNl;
    public ByteArrayOutputStream oZ7qYn;
    public boolean osx7Pl0E;
    public WritableByteChannel rjljd6i;
    public final CancellationSignal.OnCancelListener zDWsfFRp;
    public boolean zPJpxWz;

    public LNd998w(N1vNRFSd listener, PBNetworkRetryPolicy pBNetworkRetryPolicy, PBCommonNetworkCall.MethodType mtype, CancellationSignal.OnCancelListener cancelListener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mtype, "mtype");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        this.eszJ2B0a = listener;
        this.aXYSYCVY = pBNetworkRetryPolicy;
        this.eLbhX59K = mtype;
        this.zDWsfFRp = cancelListener;
        this.ivfTYNl = System.currentTimeMillis();
    }

    public final void aXYSYCVY() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.oZ7qYn = byteArrayOutputStream;
        this.rjljd6i = Channels.newChannel(byteArrayOutputStream);
        this.zPJpxWz = false;
        this.osx7Pl0E = false;
        PBNetworkRetryPolicy pBNetworkRetryPolicy = this.aXYSYCVY;
        long connectTimeout = pBNetworkRetryPolicy != null ? pBNetworkRetryPolicy.getConnectTimeout() : 60000L;
        PBNetworkRetryPolicy pBNetworkRetryPolicy2 = this.aXYSYCVY;
        long readTimeout = connectTimeout + (pBNetworkRetryPolicy2 != null ? pBNetworkRetryPolicy2.getReadTimeout() : 60000L);
        PBNetworkRetryPolicy pBNetworkRetryPolicy3 = this.aXYSYCVY;
        long writeTimeout = readTimeout + (pBNetworkRetryPolicy3 != null ? pBNetworkRetryPolicy3.getWriteTimeout() : 60000L);
        Timer timer = new Timer();
        this.dUI84 = timer;
        timer.schedule(new RFQ3AA8(this), writeTimeout);
    }

    public final void eszJ2B0a() {
        Timer timer = this.dUI84;
        if (timer != null) {
            timer.cancel();
        }
        this.zDWsfFRp.onCancel();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        byte[] bArr;
        long jCurrentTimeMillis;
        super.onCanceled(urlRequest, urlResponseInfo);
        Timer timer = this.dUI84;
        if (timer != null) {
            timer.cancel();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.ivfTYNl;
        if (urlResponseInfo != null) {
            ByteArrayOutputStream byteArrayOutputStream = this.oZ7qYn;
            byte[] byteArray = byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null;
            if (byteArray != null) {
                new String(byteArray, Charsets.UTF_8);
            }
            bArr = byteArray;
            jCurrentTimeMillis = System.currentTimeMillis() - this.ivfTYNl;
        } else {
            bArr = null;
            jCurrentTimeMillis = jCurrentTimeMillis2;
        }
        String url = urlResponseInfo != null ? urlResponseInfo.getUrl() : null;
        Integer numValueOf = urlResponseInfo != null ? Integer.valueOf(urlResponseInfo.getHttpStatusCode()) : null;
        String negotiatedProtocol = urlResponseInfo != null ? urlResponseInfo.getNegotiatedProtocol() : null;
        Map<String, List<String>> allHeaders = urlResponseInfo != null ? urlResponseInfo.getAllHeaders() : null;
        Boolean boolValueOf = urlResponseInfo != null ? Boolean.valueOf(urlResponseInfo.wasCached()) : null;
        StringsKt.trimIndent("\n            {\n              \"url\":\"" + url + "\",\n              \"statusCode\": \"" + numValueOf + "\",\n              \"protocol\": \"" + negotiatedProtocol + "\",\n              \"time\": \"" + jCurrentTimeMillis + "\",\n              \"headers\": \"" + allHeaders + "\",\n              \"wasCached\": \"" + boolValueOf + "\",\n              \"isRequestSent\": \"" + this.zPJpxWz + "\"\n            }\n        ");
        if (this.osx7Pl0E) {
            N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            Integer numValueOf2 = urlResponseInfo != null ? Integer.valueOf(urlResponseInfo.getHttpStatusCode()) : null;
            Gson gson = XbU7b.eszJ2B0a;
            ((FtzTzIH2) n1vNRFSd).eszJ2B0a(new QChIE25g(1, numValueOf2, bArr, jCurrentTimeMillis, XbU7b.eLbhX59K(urlResponseInfo != null ? urlResponseInfo.getAllHeaders() : null), XbU7b.aXYSYCVY(urlResponseInfo != null ? urlResponseInfo.getAllHeaders() : null), new PBNetworkCustomError(PBNetworkCustomError.ErrorType.TimeOutError, "socket timeout", !Kuh1mAB7.eLbhX59K(this.eLbhX59K)), urlResponseInfo != null ? urlResponseInfo.getNegotiatedProtocol() : null, urlResponseInfo != null ? urlResponseInfo.wasCached() : false, this.zPJpxWz));
        }
        WritableByteChannel writableByteChannel = this.rjljd6i;
        if (writableByteChannel != null) {
            Intrinsics.checkNotNullParameter(writableByteChannel, "<this>");
            try {
                writableByteChannel.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
        ByteArrayOutputStream byteArrayOutputStream2 = this.oZ7qYn;
        if (byteArrayOutputStream2 != null) {
            Intrinsics.checkNotNullParameter(byteArrayOutputStream2, "<this>");
            try {
                byteArrayOutputStream2.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused2) {
            }
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        byte[] bArr;
        long jCurrentTimeMillis;
        Timer timer = this.dUI84;
        if (timer != null) {
            timer.cancel();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.ivfTYNl;
        if (urlResponseInfo != null) {
            ByteArrayOutputStream byteArrayOutputStream = this.oZ7qYn;
            byte[] byteArray = byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null;
            if (byteArray != null) {
                new String(byteArray, Charsets.UTF_8);
            }
            bArr = byteArray;
            jCurrentTimeMillis = System.currentTimeMillis() - this.ivfTYNl;
        } else {
            bArr = null;
            jCurrentTimeMillis = jCurrentTimeMillis2;
        }
        String url = urlResponseInfo != null ? urlResponseInfo.getUrl() : null;
        Integer numValueOf = urlResponseInfo != null ? Integer.valueOf(urlResponseInfo.getHttpStatusCode()) : null;
        String negotiatedProtocol = urlResponseInfo != null ? urlResponseInfo.getNegotiatedProtocol() : null;
        Map<String, List<String>> allHeaders = urlResponseInfo != null ? urlResponseInfo.getAllHeaders() : null;
        Boolean boolValueOf = urlResponseInfo != null ? Boolean.valueOf(urlResponseInfo.wasCached()) : null;
        StringsKt.trimIndent("\n            {\n              \"url\":\"" + url + "\",\n              \"statusCode\": \"" + numValueOf + "\",\n              \"protocol\": \"" + negotiatedProtocol + "\",\n              \"time\": \"" + jCurrentTimeMillis + "\",\n              \"headers\": \"" + allHeaders + "\",\n              \"wasCached\": \"" + boolValueOf + "\",\n              \"isRequestSent\": \"" + this.zPJpxWz + "\"\n            }\n        ");
        if (cronetException != null) {
            cronetException.getMessage();
        }
        N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        Integer numValueOf2 = urlResponseInfo != null ? Integer.valueOf(urlResponseInfo.getHttpStatusCode()) : null;
        Gson gson = XbU7b.eszJ2B0a;
        ((FtzTzIH2) n1vNRFSd).eszJ2B0a(new QChIE25g(1, numValueOf2, bArr, jCurrentTimeMillis, XbU7b.eLbhX59K(urlResponseInfo != null ? urlResponseInfo.getAllHeaders() : null), XbU7b.aXYSYCVY(urlResponseInfo != null ? urlResponseInfo.getAllHeaders() : null), cronetException, urlResponseInfo != null ? urlResponseInfo.getNegotiatedProtocol() : null, urlResponseInfo != null ? urlResponseInfo.wasCached() : false, this.zPJpxWz));
        WritableByteChannel writableByteChannel = this.rjljd6i;
        if (writableByteChannel != null) {
            Intrinsics.checkNotNullParameter(writableByteChannel, "<this>");
            try {
                writableByteChannel.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
        ByteArrayOutputStream byteArrayOutputStream2 = this.oZ7qYn;
        if (byteArrayOutputStream2 != null) {
            Intrinsics.checkNotNullParameter(byteArrayOutputStream2, "<this>");
            try {
                byteArrayOutputStream2.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused2) {
            }
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        try {
            WritableByteChannel writableByteChannel = this.rjljd6i;
            if (writableByteChannel != null) {
                writableByteChannel.write(byteBuffer);
            }
        } catch (IOException unused) {
        }
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        if (this.osx7Pl0E) {
            eszJ2B0a();
        } else if (urlRequest != null) {
            urlRequest.read(byteBuffer);
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        if (urlRequest != null) {
            urlRequest.followRedirect();
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.zPJpxWz = true;
        if (urlRequest != null) {
            urlRequest.read(ByteBuffer.allocateDirect(10240));
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        Timer timer = this.dUI84;
        if (timer != null) {
            timer.cancel();
        }
        if (urlResponseInfo != null) {
            ByteArrayOutputStream byteArrayOutputStream = this.oZ7qYn;
            byte[] byteArray = byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null;
            Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
            if (byteArray != null) {
                new String(byteArray, Charsets.UTF_8);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.ivfTYNl;
            StringsKt.trimIndent("\n            {\n              \"url\":\"" + urlResponseInfo.getUrl() + "\",\n              \"statusCode\": \"" + urlResponseInfo.getHttpStatusCode() + "\",\n              \"protocol\": \"" + urlResponseInfo.getNegotiatedProtocol() + "\",\n              \"time\": \"" + jCurrentTimeMillis + "\",\n              \"headers\": \"" + urlResponseInfo.getAllHeaders() + "\",\n              \"wasCached\": \"" + urlResponseInfo.wasCached() + "\",\n              \"isRequestSent\": \"" + this.zPJpxWz + "\"\n            }\n        ");
            ((FtzTzIH2) this.eszJ2B0a).eszJ2B0a(new QChIE25g(0, Integer.valueOf(urlResponseInfo.getHttpStatusCode()), byteArray, jCurrentTimeMillis, XbU7b.eLbhX59K(allHeaders), XbU7b.aXYSYCVY(allHeaders), null, urlResponseInfo.getNegotiatedProtocol(), urlResponseInfo.wasCached(), this.zPJpxWz));
        }
        WritableByteChannel writableByteChannel = this.rjljd6i;
        if (writableByteChannel != null) {
            Intrinsics.checkNotNullParameter(writableByteChannel, "<this>");
            try {
                writableByteChannel.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
        ByteArrayOutputStream byteArrayOutputStream2 = this.oZ7qYn;
        if (byteArrayOutputStream2 != null) {
            Intrinsics.checkNotNullParameter(byteArrayOutputStream2, "<this>");
            try {
                byteArrayOutputStream2.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused2) {
            }
        }
    }
}
