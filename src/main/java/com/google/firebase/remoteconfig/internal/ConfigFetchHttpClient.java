package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p369m0.Bv3FS;
import p369m0.Lx1jI;
import p369m0.U080F;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ConfigFetchHttpClient {
    public static final Pattern oZ7qYn = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    public final String aXYSYCVY;
    public final long dUI84;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final long osx7Pl0E;
    public final String zDWsfFRp;

    public ConfigFetchHttpClient(Context context, String str, String str2, String str3, long j10, long j11) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = osx7Pl0E(str);
        this.ivfTYNl = str3;
        this.osx7Pl0E = j10;
        this.dUI84 = j11;
    }

    public static AAnYcst ivfTYNl(JSONObject jSONObject, Date date) throws Lx1jI {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONObject jSONObject3;
        try {
            AAnYcst.C0887AAnYcst c0887AAnYcstZDWsfFRp = AAnYcst.q1ORKN().zDWsfFRp(date);
            JSONArray jSONArray2 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("entries");
            } catch (JSONException unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                c0887AAnYcstZDWsfFRp = c0887AAnYcstZDWsfFRp.aXYSYCVY(jSONObject2);
            }
            try {
                jSONArray = jSONObject.getJSONArray("experimentDescriptions");
            } catch (JSONException unused2) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                c0887AAnYcstZDWsfFRp = c0887AAnYcstZDWsfFRp.eLbhX59K(jSONArray);
            }
            try {
                jSONObject3 = jSONObject.getJSONObject("personalizationMetadata");
            } catch (JSONException unused3) {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                c0887AAnYcstZDWsfFRp = c0887AAnYcstZDWsfFRp.ivfTYNl(jSONObject3);
            }
            String string = jSONObject.has("templateVersion") ? jSONObject.getString("templateVersion") : null;
            if (string != null) {
                c0887AAnYcstZDWsfFRp.dUI84(Long.parseLong(string));
            }
            try {
                jSONArray2 = jSONObject.getJSONArray("rolloutMetadata");
            } catch (JSONException unused4) {
            }
            if (jSONArray2 != null) {
                c0887AAnYcstZDWsfFRp = c0887AAnYcstZDWsfFRp.osx7Pl0E(jSONArray2);
            }
            return c0887AAnYcstZDWsfFRp.eszJ2B0a();
        } catch (JSONException e10) {
            throw new Lx1jI("Fetch failed: fetch response could not be parsed.", e10);
        }
    }

    public static String osx7Pl0E(String str) {
        Matcher matcher = oZ7qYn.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    public final String aXYSYCVY(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        return simpleDateFormat.format(Long.valueOf(j10));
    }

    public final JSONObject dUI84(URLConnection uRLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), Constants.PROTOCOL_CHARSET));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i10 = bufferedReader.read();
            if (i10 == -1) {
                return new JSONObject(sb2.toString());
            }
            sb2.append((char) i10);
        }
    }

    public final JSONObject eLbhX59K(String str, String str2, Map map, Long l10) throws Lx1jI {
        HashMap map2 = new HashMap();
        if (str == null) {
            throw new Lx1jI("Fetch failed: Firebase installation id is null.");
        }
        map2.put("appInstanceId", str);
        map2.put("appInstanceIdToken", str2);
        map2.put("appId", this.aXYSYCVY);
        Locale locale = this.eszJ2B0a.getResources().getConfiguration().locale;
        map2.put("countryCode", locale.getCountry());
        int i10 = Build.VERSION.SDK_INT;
        map2.put("languageCode", locale.toLanguageTag());
        map2.put("platformVersion", Integer.toString(i10));
        map2.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = this.eszJ2B0a.getPackageManager().getPackageInfo(this.eszJ2B0a.getPackageName(), 0);
            if (packageInfo != null) {
                map2.put("appVersion", packageInfo.versionName);
                map2.put("appBuild", Long.toString(jjawpar2.MY3jR.eszJ2B0a(packageInfo)));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        map2.put("packageName", this.eszJ2B0a.getPackageName());
        map2.put("sdkVersion", "22.0.0");
        map2.put("analyticsUserProperties", new JSONObject(map));
        if (l10 != null) {
            map2.put("firstOpenTime", aXYSYCVY(l10.longValue()));
        }
        return new JSONObject(map2);
    }

    public final boolean eszJ2B0a(JSONObject jSONObject) {
        try {
            return !jSONObject.get("state").equals("NO_CHANGE");
        } catch (JSONException unused) {
            return true;
        }
    }

    public RFQ3AA8.MY3jR fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Long l10, Date date) throws Bv3FS {
        uTIfLNK0(httpURLConnection, str3, str2, map2);
        try {
            try {
                q1ORKN(httpURLConnection, eLbhX59K(str, str2, map, l10).toString().getBytes(Constants.PROTOCOL_CHARSET));
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    throw new U080F(responseCode, httpURLConnection.getResponseMessage());
                }
                String headerField = httpURLConnection.getHeaderField("ETag");
                JSONObject jSONObjectDUI84 = dUI84(httpURLConnection);
                httpURLConnection.disconnect();
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException unused) {
                }
                AAnYcst aAnYcstIvfTYNl = ivfTYNl(jSONObjectDUI84, date);
                return !eszJ2B0a(jSONObjectDUI84) ? RFQ3AA8.MY3jR.eszJ2B0a(date, aAnYcstIvfTYNl) : RFQ3AA8.MY3jR.aXYSYCVY(aAnYcstIvfTYNl, headerField);
            } catch (IOException | JSONException e10) {
                throw new Lx1jI("The client had an error while calling the backend!", e10);
            }
        } catch (Throwable th2) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    public final String oZ7qYn(String str, String str2) {
        return String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", str, str2);
    }

    public final void q1ORKN(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final void qLLw0g(HttpURLConnection httpURLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final String rjljd6i() {
        try {
            Context context = this.eszJ2B0a;
            byte[] bArrEszJ2B0a = an89d.MY3jR.eszJ2B0a(context, context.getPackageName());
            if (bArrEszJ2B0a != null) {
                return an89d.Lx1jI.aXYSYCVY(bArrEszJ2B0a, false);
            }
            this.eszJ2B0a.getPackageName();
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            this.eszJ2B0a.getPackageName();
            return null;
        }
    }

    public final void uTIfLNK0(HttpURLConnection httpURLConnection, String str, String str2, Map map) {
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(this.osx7Pl0E));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(this.dUI84));
        httpURLConnection.setRequestProperty("If-None-Match", str);
        zPJpxWz(httpURLConnection, str2);
        qLLw0g(httpURLConnection, map);
    }

    public HttpURLConnection zDWsfFRp() {
        try {
            return (HttpURLConnection) new URL(oZ7qYn(this.zDWsfFRp, this.ivfTYNl)).openConnection();
        } catch (IOException e10) {
            throw new Bv3FS(e10.getMessage());
        }
    }

    public final void zPJpxWz(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.eLbhX59K);
        httpURLConnection.setRequestProperty("X-Android-Package", this.eszJ2B0a.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", rjljd6i());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
    }
}
