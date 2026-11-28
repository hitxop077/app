package Cu;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.FormBody;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR {

    public enum AAnYcst {
        NONE(ConstantsKt.MINIMUM_BLOCK_SIZE, "Something went wrong please retry"),
        SUCCESS(200, "Success"),
        ERROR(201, "Api Error"),
        SESSION_OUT(401, "Session time out"),
        NO_INTERNET(516, "No internet connection"),
        SSL_HANDSHAKE(515, "SSL issue"),
        SOCKET_TIME_OUT(SFMiYa.GET_ADDRESS_REQUEST, "Timed out please retry"),
        CONNECTION_TIME_OUT(408, "Connection timeout retry again"),
        CONNECTION_REFUSED(408, "Connection refused please retry"),
        UNEXPECTED_END_OF_STREAM(408, "Something went wrong please retry"),
        PARSING_ERROR(SFMiYa.SIGN_IN_SIGN_UP_EMI, "Data parsing error"),
        URL_NOT_FOUND(404, "URL not valid");


        /* JADX INFO: renamed from: ż, reason: contains not printable characters */
        public final int f13;

        AAnYcst(int i10, String str) {
            this.f13 = i10;
        }
    }

    public class LNd998w extends EventListener {
        public long eszJ2B0a;

        public LNd998w(MY3jR mY3jR, String str) {
            MY3jR.osx7Pl0E("response_log", str);
        }

        @Override // okhttp3.EventListener
        public void callEnd(Call call) {
            eszJ2B0a("callEnd");
        }

        @Override // okhttp3.EventListener
        public void callFailed(Call call, IOException iOException) {
            eszJ2B0a("callFailed  Eception :" + iOException.getMessage());
        }

        @Override // okhttp3.EventListener
        public void callStart(Call call) {
            eszJ2B0a("callStart");
        }

        @Override // okhttp3.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            eszJ2B0a("connectEnd");
        }

        @Override // okhttp3.EventListener
        public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
            eszJ2B0a("connectFailed");
        }

        @Override // okhttp3.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            eszJ2B0a("connectStart");
        }

        @Override // okhttp3.EventListener
        public void connectionAcquired(Call call, Connection connection) {
            eszJ2B0a("connectionAcquired");
        }

        @Override // okhttp3.EventListener
        public void connectionReleased(Call call, Connection connection) {
            eszJ2B0a("connectionReleased");
        }

        @Override // okhttp3.EventListener
        public void dnsEnd(Call call, String str, List list) {
            eszJ2B0a("dnsEnd");
        }

        @Override // okhttp3.EventListener
        public void dnsStart(Call call, String str) {
            eszJ2B0a("dnsStart");
        }

        public final void eszJ2B0a(String str) {
            long jNanoTime = System.nanoTime();
            if (str.equals("callStart")) {
                this.eszJ2B0a = jNanoTime;
            }
            double d10 = (jNanoTime - this.eszJ2B0a) / 1.0E9d;
            MY3jR.osx7Pl0E("response_log", String.format("%.3f %s", Double.valueOf(d10), str));
            System.out.printf("%.3f %s%n", Double.valueOf(d10), str);
        }

        @Override // okhttp3.EventListener
        public void proxySelectEnd(Call call, HttpUrl httpUrl, List list) {
            eszJ2B0a("proxySelectEnd");
        }

        @Override // okhttp3.EventListener
        public void proxySelectStart(Call call, HttpUrl httpUrl) {
            eszJ2B0a("proxySelectStart");
        }

        @Override // okhttp3.EventListener
        public void requestBodyEnd(Call call, long j10) {
            eszJ2B0a("requestBodyEnd");
        }

        @Override // okhttp3.EventListener
        public void requestBodyStart(Call call) {
            eszJ2B0a("requestBodyStart");
        }

        @Override // okhttp3.EventListener
        public void requestFailed(Call call, IOException iOException) {
            eszJ2B0a("requestFailed");
        }

        @Override // okhttp3.EventListener
        public void requestHeadersEnd(Call call, Request request) {
            eszJ2B0a("requestHeadersEnd");
        }

        @Override // okhttp3.EventListener
        public void requestHeadersStart(Call call) {
            eszJ2B0a("requestHeadersStart");
        }

        @Override // okhttp3.EventListener
        public void responseBodyEnd(Call call, long j10) {
            eszJ2B0a("responseBodyEnd");
        }

        @Override // okhttp3.EventListener
        public void responseBodyStart(Call call) {
            eszJ2B0a("responseBodyStart");
        }

        @Override // okhttp3.EventListener
        public void responseFailed(Call call, IOException iOException) {
            eszJ2B0a("responseFailed  Eception :" + iOException.getMessage());
        }

        @Override // okhttp3.EventListener
        public void responseHeadersEnd(Call call, Response response) {
            eszJ2B0a("responseHeadersEnd");
        }

        @Override // okhttp3.EventListener
        public void responseHeadersStart(Call call) {
            eszJ2B0a("responseHeadersStart");
        }

        @Override // okhttp3.EventListener
        public void secureConnectEnd(Call call, Handshake handshake) {
            eszJ2B0a("secureConnectEnd");
        }

        @Override // okhttp3.EventListener
        public void secureConnectStart(Call call) {
            eszJ2B0a("secureConnectStart");
        }
    }

    /* JADX INFO: renamed from: Cu.MY3jR$MY3jR, reason: collision with other inner class name */
    public class RunnableC0026MY3jR implements Runnable {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public RunnableC0026MY3jR(String str, String str2) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                File file = new File(Environment.getExternalStorageDirectory() + "/" + this.njNibPNp + "_KLOG.txt");
                if (!file.exists()) {
                    file.createNewFile();
                }
                FileWriter fileWriter = new FileWriter(file, true);
                fileWriter.append((CharSequence) ("\n" + new SimpleDateFormat(CJRConstants.BANK_TIME_FORMAT_GENERIC).format(new Date(System.currentTimeMillis())) + " : " + this.vo5p9AUA));
                fileWriter.flush();
                fileWriter.close();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public class RFQ3AA8 implements Interceptor {
        public RFQ3AA8(MY3jR mY3jR) {
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            Request request = chain.request();
            long jNanoTime = System.nanoTime();
            String.format("Request %s on %s%n%s", request.url(), chain.connection(), request.headers());
            Response responseProceed = chain.proceed(request);
            double dNanoTime = (System.nanoTime() - jNanoTime) / 1000000.0d;
            MY3jR.osx7Pl0E("response_log", String.format("Response for %s in %.1fms", responseProceed.request().url(), Double.valueOf(dNanoTime)));
            String.format("Response for %s in %.1fms%n%s", responseProceed.request().url(), Double.valueOf(dNanoTime), responseProceed.headers());
            return responseProceed;
        }
    }

    public static void osx7Pl0E(String str, String str2) {
        new Thread(new RunnableC0026MY3jR(str, str2)).start();
    }

    public final AAnYcst aXYSYCVY(Throwable th2) {
        AAnYcst aAnYcst = AAnYcst.NONE;
        if (th2 instanceof UnknownHostException) {
            return AAnYcst.NO_INTERNET;
        }
        if (th2 instanceof SocketTimeoutException) {
            return AAnYcst.SOCKET_TIME_OUT;
        }
        if (th2 instanceof ConnectTimeoutException) {
            return AAnYcst.CONNECTION_TIME_OUT;
        }
        if (th2 instanceof SSLHandshakeException) {
            return AAnYcst.SSL_HANDSHAKE;
        }
        if (th2 instanceof IOException) {
            return AAnYcst.CONNECTION_TIME_OUT;
        }
        return th2 instanceof JSONException ? AAnYcst.PARSING_ERROR : aAnYcst;
    }

    @JavascriptInterface
    public int androidVersion() {
        return Build.VERSION.SDK_INT;
    }

    @JavascriptInterface
    public void customAjax(String str, String str2) {
        throw null;
    }

    public final Headers dUI84(JSONObject jSONObject) {
        Headers.Builder builder = new Headers.Builder();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            builder.add(next, (String) jSONObject.get(next));
        }
        return builder.build();
    }

    public final Request eLbhX59K(String str, JSONObject jSONObject) {
        Headers headersDUI84;
        RequestBody requestBodyBuild;
        Request.Builder builder;
        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
        FormBody.Builder builder2 = new FormBody.Builder();
        try {
            headersDUI84 = jSONObject.has("headers") ? dUI84(jSONObject.getJSONObject("headers")) : new Headers.Builder().build();
        } catch (Exception e10) {
            e10.printStackTrace();
            headersDUI84 = null;
        }
        if (jSONObject.has("formBody")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("formBody");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        builder2.add(next, (String) jSONObject2.get(next));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            requestBodyBuild = builder2.build();
            builder = new Request.Builder();
        } else if (jSONObject.has("jsonBody")) {
            try {
                return new Request.Builder().url(str).headers(headersDUI84).post(RequestBody.create(jSONObject.getJSONObject("jsonBody").toString(), mediaType)).build();
            } catch (Exception unused) {
                requestBodyBuild = RequestBody.create((MediaType) null, new byte[0]);
                builder = new Request.Builder();
            }
        } else {
            requestBodyBuild = RequestBody.create((MediaType) null, new byte[0]);
            builder = new Request.Builder();
        }
        return builder.url(str).headers(headersDUI84).post(requestBodyBuild).build();
    }

    public final int eszJ2B0a(JSONObject jSONObject) {
        if (jSONObject.has("requestTimeout")) {
            try {
                return jSONObject.getInt("requestTimeout");
            } catch (JSONException unused) {
            }
        }
        return SDKConstants.DEFAULT_TIMEOUT;
    }

    @JavascriptInterface
    public String get(String str, String str2) {
        int iCode = -1;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Request requestBuild = new Request.Builder().url(str).headers(jSONObject.has("headers") ? dUI84(jSONObject.getJSONObject("headers")) : new Headers.Builder().build()).build();
            OkHttpClient.Builder builderEventListener = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).addNetworkInterceptor(new RFQ3AA8(this)).eventListener(new LNd998w(this, str));
            long jEszJ2B0a = eszJ2B0a(jSONObject);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Response responseExecute = builderEventListener.connectTimeout(jEszJ2B0a, timeUnit).writeTimeout(eszJ2B0a(jSONObject), timeUnit).readTimeout(eszJ2B0a(jSONObject), timeUnit).callTimeout(eszJ2B0a(jSONObject), timeUnit).build().newCall(requestBuild).execute();
            iCode = responseExecute.code();
            JSONObject jSONObjectIvfTYNl = ivfTYNl(responseExecute);
            jSONObjectIvfTYNl.put("statusCode", responseExecute.code());
            return jSONObjectIvfTYNl.toString();
        } catch (Exception e10) {
            AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(e10);
            osx7Pl0E("response_log", String.format("Exception for :%s is %s", str, e10.getMessage()));
            e10.getMessage();
            aAnYcstAXYSYCVY.name();
            return zDWsfFRp(aAnYcstAXYSYCVY, e10.getMessage(), iCode).toString();
        }
    }

    public final JSONObject ivfTYNl(Response response) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            jSONObject.put(ScanNPayPaymentsConstants.BODY, new String(Base64.encode(responseBodyBody.bytes(), 2)));
        }
        Headers headers = response.headers();
        JSONObject jSONObject2 = new JSONObject();
        Map<String, List<String>> multimap = headers.toMultimap();
        for (String str : headers.names()) {
            jSONObject2.put(str, TextUtils.join("|", multimap.get(str)));
        }
        jSONObject.putOpt("headers", jSONObject2);
        return jSONObject;
    }

    public final JSONObject oZ7qYn(Response response) {
        JSONObject jSONObject = new JSONObject();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            try {
                try {
                    jSONObject.put(ScanNPayPaymentsConstants.BODY, new String(Base64.encode(responseBodyBody.bytes(), 2)));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        try {
            if (response.headers() != null) {
                Headers headers = response.headers();
                JSONObject jSONObject2 = new JSONObject();
                Map<String, List<String>> multimap = headers.toMultimap();
                for (String str : headers.names()) {
                    try {
                        jSONObject2.put(str, TextUtils.join("|", multimap.get(str)));
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                jSONObject.putOpt("headers", jSONObject2);
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
        jSONObject.toString();
        return jSONObject;
    }

    @JavascriptInterface
    public String post(String str, String str2) {
        new Throwable().getStackTrace()[0].getMethodName();
        int iCode = -1;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Request requestELbhX59K = eLbhX59K(str, jSONObject);
            OkHttpClient.Builder builderEventListener = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).addNetworkInterceptor(new RFQ3AA8(this)).eventListener(new LNd998w(this, str));
            long jEszJ2B0a = eszJ2B0a(jSONObject);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Response responseExecute = builderEventListener.connectTimeout(jEszJ2B0a, timeUnit).writeTimeout(eszJ2B0a(jSONObject), timeUnit).readTimeout(eszJ2B0a(jSONObject), timeUnit).callTimeout(eszJ2B0a(jSONObject), timeUnit).build().newCall(requestELbhX59K).execute();
            iCode = responseExecute.code();
            JSONObject jSONObjectOZ7qYn = oZ7qYn(responseExecute);
            jSONObjectOZ7qYn.put("statusCode", responseExecute.code());
            return jSONObjectOZ7qYn.toString();
        } catch (Exception e10) {
            AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(e10);
            osx7Pl0E("response_log", String.format("Exception for :%s is %s", str, e10.getMessage()));
            e10.getMessage();
            aAnYcstAXYSYCVY.name();
            return zDWsfFRp(aAnYcstAXYSYCVY, e10.getMessage(), iCode).toString();
        }
    }

    public final JSONObject zDWsfFRp(AAnYcst aAnYcst, String str, int i10) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("message", str);
            jSONObject2.put("code", aAnYcst.f13);
            if (i10 == -1) {
                i10 = aAnYcst.f13;
            }
            jSONObject.put("statusCode", i10);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
