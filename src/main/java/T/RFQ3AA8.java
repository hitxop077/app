package T;

import R.HicDZW;
import an89d.Lx1jI;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytm.network.utils.CommonRequestUtils;
import f5zilcb.VVpVRy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public final Q.AAnYcst aXYSYCVY;
    public final N1vNRFSd eLbhX59K = new N1vNRFSd();
    public final Context eszJ2B0a;
    public static final Pattern zDWsfFRp = Pattern.compile("[0-9]+s");
    public static final Charset ivfTYNl = Charset.forName("UTF-8");

    public RFQ3AA8(Context context, Q.AAnYcst aAnYcst) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = aAnYcst;
    }

    public static JSONObject aXYSYCVY(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            return jSONObject;
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static JSONObject eLbhX59K() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static String eszJ2B0a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    public static byte[] oZ7qYn(JSONObject jSONObject) {
        return jSONObject.toString().getBytes("UTF-8");
    }

    public static void qLLw0g(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        if (TextUtils.isEmpty(yxejkub(httpURLConnection))) {
            return;
        }
        eszJ2B0a(str, str2, str3);
    }

    public static boolean rjljd6i(int i10) {
        return i10 >= 200 && i10 < 300;
    }

    public static void rtsRj(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long uTIfLNK0(String str) {
        VVpVRy.aXYSYCVY(zDWsfFRp.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    public static String yxejkub(HttpURLConnection httpURLConnection) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, ivfTYNl));
        try {
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                    sb2.append('\n');
                    return null;
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb2);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
                bufferedReader.close();
                return null;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
                throw th2;
            }
        } catch (IOException unused4) {
        }
    }

    public final URL dUI84(String str) throws HicDZW {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e10) {
            throw new HicDZW(e10.getMessage(), HicDZW.MY3jR.UNAVAILABLE);
        }
    }

    public XbU7b ivfTYNl(String str, String str2, String str3, String str4) {
        XbU7b xbU7bMTWLV;
        if (!this.eLbhX59K.aXYSYCVY()) {
            throw new HicDZW("Firebase Installations Service is unavailable. Please try again later.", HicDZW.MY3jR.UNAVAILABLE);
        }
        URL urlDUI84 = dUI84(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i10 = 0; i10 <= 1; i10++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionQ1ORKN = q1ORKN(urlDUI84, str);
            try {
                try {
                    httpURLConnectionQ1ORKN.setRequestMethod("POST");
                    httpURLConnectionQ1ORKN.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionQ1ORKN.setDoOutput(true);
                    jAM6dcNA(httpURLConnectionQ1ORKN);
                    int responseCode = httpURLConnectionQ1ORKN.getResponseCode();
                    this.eLbhX59K.osx7Pl0E(responseCode);
                    if (rjljd6i(responseCode)) {
                        xbU7bMTWLV = mTWLV(httpURLConnectionQ1ORKN);
                    } else {
                        qLLw0g(httpURLConnectionQ1ORKN, null, str, str3);
                        if (responseCode == 401 || responseCode == 404) {
                            xbU7bMTWLV = XbU7b.eszJ2B0a().aXYSYCVY(XbU7b.AAnYcst.AUTH_ERROR).eszJ2B0a();
                        } else {
                            if (responseCode == 429) {
                                throw new HicDZW("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", HicDZW.MY3jR.TOO_MANY_REQUESTS);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                zPJpxWz();
                                xbU7bMTWLV = XbU7b.eszJ2B0a().aXYSYCVY(XbU7b.AAnYcst.BAD_CONFIG).eszJ2B0a();
                            }
                            httpURLConnectionQ1ORKN.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    httpURLConnectionQ1ORKN.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return xbU7bMTWLV;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th2) {
                httpURLConnectionQ1ORKN.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        throw new HicDZW("Firebase Installations Service is unavailable. Please try again later.", HicDZW.MY3jR.UNAVAILABLE);
    }

    public final void jAM6dcNA(HttpURLConnection httpURLConnection) throws IOException {
        rtsRj(httpURLConnection, oZ7qYn(eLbhX59K()));
    }

    public final XbU7b mTWLV(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, ivfTYNl));
        XbU7b.MY3jR mY3jREszJ2B0a = XbU7b.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                mY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                mY3jREszJ2B0a.zDWsfFRp(uTIfLNK0(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return mY3jREszJ2B0a.aXYSYCVY(XbU7b.AAnYcst.OK).eszJ2B0a();
    }

    public final String osx7Pl0E() {
        try {
            Context context = this.eszJ2B0a;
            byte[] bArrEszJ2B0a = an89d.MY3jR.eszJ2B0a(context, context.getPackageName());
            if (bArrEszJ2B0a != null) {
                return Lx1jI.aXYSYCVY(bArrEszJ2B0a, false);
            }
            this.eszJ2B0a.getPackageName();
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            this.eszJ2B0a.getPackageName();
            return null;
        }
    }

    public final HttpURLConnection q1ORKN(URL url, String str) throws HicDZW {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(ModuleDescriptor.MODULE_VERSION);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(ModuleDescriptor.MODULE_VERSION);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty(CommonRequestUtils.CACHE_CONTROL_HEADER, "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.eszJ2B0a.getPackageName());
            N.HicDZW hicDZW = (N.HicDZW) this.aXYSYCVY.get();
            if (hicDZW != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) a4dh7ol.Lx1jI.eszJ2B0a(hicDZW.aXYSYCVY()));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", osx7Pl0E());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused3) {
            throw new HicDZW("Firebase Installations Service is unavailable. Please try again later.", HicDZW.MY3jR.UNAVAILABLE);
        }
    }

    public final void rJCQt16(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        rtsRj(httpURLConnection, oZ7qYn(aXYSYCVY(str, str2)));
    }

    public final LNd998w uYRSwDm(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, ivfTYNl));
        XbU7b.MY3jR mY3jREszJ2B0a = XbU7b.eszJ2B0a();
        LNd998w.MY3jR mY3jREszJ2B0a2 = LNd998w.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                mY3jREszJ2B0a2.osx7Pl0E(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                mY3jREszJ2B0a2.eLbhX59K(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                mY3jREszJ2B0a2.zDWsfFRp(jsonReader.nextString());
            } else if (strNextName.equals(SDKConstants.POSTPAID_AUTH_TOKEN)) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        mY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        mY3jREszJ2B0a.zDWsfFRp(uTIfLNK0(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                mY3jREszJ2B0a2.aXYSYCVY(mY3jREszJ2B0a.eszJ2B0a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return mY3jREszJ2B0a2.ivfTYNl(LNd998w.AAnYcst.OK).eszJ2B0a();
    }

    public LNd998w zDWsfFRp(String str, String str2, String str3, String str4, String str5) {
        LNd998w lNd998wUYRSwDm;
        if (!this.eLbhX59K.aXYSYCVY()) {
            throw new HicDZW("Firebase Installations Service is unavailable. Please try again later.", HicDZW.MY3jR.UNAVAILABLE);
        }
        URL urlDUI84 = dUI84(String.format("projects/%s/installations", str3));
        for (int i10 = 0; i10 <= 1; i10++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionQ1ORKN = q1ORKN(urlDUI84, str);
            try {
                try {
                    httpURLConnectionQ1ORKN.setRequestMethod("POST");
                    httpURLConnectionQ1ORKN.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionQ1ORKN.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    rJCQt16(httpURLConnectionQ1ORKN, str2, str4);
                    int responseCode = httpURLConnectionQ1ORKN.getResponseCode();
                    this.eLbhX59K.osx7Pl0E(responseCode);
                    if (rjljd6i(responseCode)) {
                        lNd998wUYRSwDm = uYRSwDm(httpURLConnectionQ1ORKN);
                    } else {
                        qLLw0g(httpURLConnectionQ1ORKN, str4, str, str3);
                        if (responseCode == 429) {
                            throw new HicDZW("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", HicDZW.MY3jR.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            zPJpxWz();
                            lNd998wUYRSwDm = LNd998w.eszJ2B0a().ivfTYNl(LNd998w.AAnYcst.BAD_CONFIG).eszJ2B0a();
                        }
                        httpURLConnectionQ1ORKN.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    httpURLConnectionQ1ORKN.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return lNd998wUYRSwDm;
                } catch (Throwable th2) {
                    httpURLConnectionQ1ORKN.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th2;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        throw new HicDZW("Firebase Installations Service is unavailable. Please try again later.", HicDZW.MY3jR.UNAVAILABLE);
    }

    public static void zPJpxWz() {
    }
}
