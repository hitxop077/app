package dwu4u;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import besgcl9a.UjGBKKw;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import q202qs6s.PH.pJAFbdR;
import tggxc6x.FzJ.qYkcJkCHDCbfS;
import ui8rywy.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RkdvoZ {
    public static int aXYSYCVY;
    public static Locale zPJpxWz;
    public static final RkdvoZ eszJ2B0a = new RkdvoZ();
    public static long eLbhX59K = -1;
    public static long zDWsfFRp = -1;
    public static long ivfTYNl = -1;
    public static String osx7Pl0E = "";
    public static String dUI84 = "";
    public static String oZ7qYn = "NoCarrier";
    public static String rjljd6i = "";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void aXYSYCVY(ui8rywy.HicDZW hicDZW);

        void eszJ2B0a(JSONObject jSONObject);
    }

    public static final void akPTh9t(String str, String str2) {
        ui8rywy.O5Z56VT6.eTQUrp();
    }

    public static final boolean bzHsCEa(String str) {
        return str == null || str.length() == 0;
    }

    public static final long c1pvtY(Uri contentUri) {
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        Cursor cursorQuery = null;
        try {
            cursorQuery = ui8rywy.O5Z56VT6.q1ORKN().getContentResolver().query(contentUri, null, null, null, null);
            if (cursorQuery == null) {
                return 0L;
            }
            int columnIndex = cursorQuery.getColumnIndex("_size");
            cursorQuery.moveToFirst();
            long j10 = cursorQuery.getLong(columnIndex);
            cursorQuery.close();
            return j10;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    public static final Method ceTXybVl(Class clazz, String methodName, Class... parameterTypes) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method d3penA(String className, String methodName, Class... parameterTypes) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            Class<?> clazz = Class.forName(className);
            Intrinsics.checkNotNullExpressionValue(clazz, "clazz");
            return ceTXybVl(clazz, methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final String dhljW(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return eszJ2B0a.fIz14cTt("MD5", key);
    }

    public static final void e13FQ6(Runnable runnable) {
        try {
            ui8rywy.O5Z56VT6.rtsRj().execute(runnable);
        } catch (Exception unused) {
        }
    }

    public static final Locale eImdmIyv() {
        Locale localeMyMyVU = myMyVU();
        if (localeMyMyVU != null) {
            return localeMyMyVU;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        return locale;
    }

    public static final JSONObject eTQUrp() {
        if (btgy23u.MY3jR.zDWsfFRp(RkdvoZ.class)) {
            return null;
        }
        try {
            String string = ui8rywy.O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RkdvoZ.class);
            return null;
        }
    }

    public static final String egsKh(Context context) {
        IMpOqqn.dUI84(context, "context");
        return ui8rywy.O5Z56VT6.uTIfLNK0();
    }

    public static final void fk0tr(MY3jR callback, String accessToken, ui8rywy.IMpOqqn response) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(accessToken, "$accessToken");
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.aXYSYCVY() != null) {
            callback.aXYSYCVY(response.aXYSYCVY().getException());
            return;
        }
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        JSONObject jSONObjectZDWsfFRp = response.zDWsfFRp();
        if (jSONObjectZDWsfFRp == null) {
            throw new IllegalStateException("Required value was null.");
        }
        JmXmcSi.aXYSYCVY(accessToken, jSONObjectZDWsfFRp);
        callback.eszJ2B0a(response.zDWsfFRp());
    }

    public static final void gA0EO(final String accessToken, final MY3jR callback) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectEszJ2B0a = JmXmcSi.eszJ2B0a(accessToken);
        if (jSONObjectEszJ2B0a != null) {
            callback.eszJ2B0a(jSONObjectEszJ2B0a);
            return;
        }
        GraphRequest.AAnYcst aAnYcst = new GraphRequest.AAnYcst() { // from class: dwu4u.H8UuVVi
            @Override // com.facebook.GraphRequest.AAnYcst
            public final void eszJ2B0a(ui8rywy.IMpOqqn iMpOqqn) {
                RkdvoZ.fk0tr(callback, accessToken, iMpOqqn);
            }
        };
        GraphRequest graphRequestJdF33N = eszJ2B0a.jdF33N(accessToken);
        graphRequestJdF33N.jdF33N(aAnYcst);
        graphRequestJdF33N.q1ORKN();
    }

    public static final boolean hOK23P5(AccessToken accessToken) {
        return accessToken != null && Intrinsics.areEqual(accessToken, AccessToken.INSTANCE.ivfTYNl());
    }

    public static final String htsFy(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String string = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            string = jSONObject.toString();
        } catch (JSONException unused) {
        }
        Intrinsics.checkNotNullExpressionValue(string, "{\n      try {\n        val jsonObject = JSONObject()\n        for ((key, value) in map) {\n          jsonObject.put(key, value)\n        }\n        jsonObject.toString()\n      } catch (_e: JSONException) {\n        \"\"\n      }\n    }");
        return string;
    }

    public static final String iQPti(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return eszJ2B0a.sVizei("SHA-1", bytes);
    }

    public static final boolean ivfTYNl(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return Intrinsics.areEqual(obj, obj2);
    }

    public static final List jNLC3lHE(JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        if (length > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                arrayList.add(jsonArray.getString(i10));
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        return arrayList;
    }

    public static final Map kOOHmYh(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String string = jSONObject.getString(key);
                Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(key)");
                map.put(key, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final Object m7KrVcu(Object obj, Method method, Object... args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(args, args.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final int mTWLV(InputStream inputStream, OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[8192];
                int i10 = 0;
                while (true) {
                    int i11 = bufferedInputStream2.read(bArr);
                    if (i11 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, i11);
                    i10 += i11;
                }
                bufferedInputStream2.close();
                if (inputStream == null) {
                    return i10;
                }
                inputStream.close();
                return i10;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final Locale myMyVU() {
        try {
            return ui8rywy.O5Z56VT6.q1ORKN().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String n84TFkA9() {
        Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
        if (contextQ1ORKN == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = contextQ1ORKN.getPackageManager().getPackageInfo(contextQ1ORKN.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static final boolean oFBLnx7(File file, String str) {
        return Pattern.matches("cpu[0-9]+", str);
    }

    public static final void oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            RkdvoZ rkdvoZ = eszJ2B0a;
            rkdvoZ.dUI84(context, "facebook.com");
            rkdvoZ.dUI84(context, ".facebook.com");
            rkdvoZ.dUI84(context, "https://facebook.com");
            rkdvoZ.dUI84(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final void oqgjooY(String str, String str2, Throwable th2) {
        if (ui8rywy.O5Z56VT6.eTQUrp()) {
            bzHsCEa(str);
        }
    }

    public static final JSONObject osx7Pl0E(String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        JSONObject jSONObjectEszJ2B0a = JmXmcSi.eszJ2B0a(accessToken);
        if (jSONObjectEszJ2B0a != null) {
            return jSONObjectEszJ2B0a;
        }
        ui8rywy.IMpOqqn iMpOqqnQLLw0g = eszJ2B0a.jdF33N(accessToken).qLLw0g();
        if (iMpOqqnQLLw0g.aXYSYCVY() != null) {
            return null;
        }
        return iMpOqqnQLLw0g.zDWsfFRp();
    }

    public static final String oyaOvpOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strUYRSwDm = ui8rywy.O5Z56VT6.uYRSwDm();
            if (strUYRSwDm != null) {
                return strUYRSwDm;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final String pXVfQS(InputStream inputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    char[] cArr = new char[EmiUtil.EMI_PLAN_REQUEST_CODE];
                    while (true) {
                        int i10 = inputStreamReader.read(cArr);
                        if (i10 == -1) {
                            String string = sb2.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "{\n      bufferedInputStream = BufferedInputStream(inputStream)\n      reader = InputStreamReader(bufferedInputStream)\n      val stringBuilder = StringBuilder()\n      val bufferSize = 1024 * 2\n      val buffer = CharArray(bufferSize)\n      var n = 0\n      while (reader.read(buffer).also { n = it } != -1) {\n        stringBuilder.append(buffer, 0, n)\n      }\n      stringBuilder.toString()\n    }");
                            rjljd6i(bufferedInputStream);
                            rjljd6i(inputStreamReader);
                            return string;
                        }
                        sb2.append(cArr, 0, i10);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    rjljd6i(bufferedInputStream);
                    rjljd6i(inputStreamReader);
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            bufferedInputStream = null;
            th2 = th5;
            inputStreamReader = null;
        }
    }

    public static final HashSet q1ORKN(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        if (length > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                String string = jSONArray.getString(i10);
                Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                hashSet.add(string);
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        return hashSet;
    }

    public static final String rCZ0V(String str) {
        if (str == null) {
            return null;
        }
        return eszJ2B0a.fIz14cTt("SHA-256", str);
    }

    public static final void rJCQt16(URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    public static final void rjljd6i(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static final boolean rrOpSI() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{ui8rywy.O5Z56VT6.uTIfLNK0()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            intent.setData(Uri.parse(str));
            Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
            PackageManager packageManager = contextQ1ORKN.getPackageManager();
            String packageName = contextQ1ORKN.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(packageName, it2.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final String rtsRj(Context context) {
        if (context == null) {
            return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        if (context == context.getApplicationContext()) {
            return SDKConstants.UNKNOWN;
        }
        String simpleName = context.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "{\n      context.javaClass.simpleName\n    }");
        return simpleName;
    }

    public static final Object sgXstV(JSONObject jsonObject, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Object objOpt = jsonObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new ui8rywy.HicDZW("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(str2, objOpt);
        return jSONObject;
    }

    public static final List uTIfLNK0(JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jsonArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    String string = jsonArray.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                    arrayList.add(string);
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final Map uYRSwDm(JSONObject jsonObject) {
        int length;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jsonObject.names();
        if (jSONArrayNames != null && (length = jSONArrayNames.length()) > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                try {
                    String string = jSONArrayNames.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = uYRSwDm((JSONObject) value);
                    }
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    map.put(string, value);
                } catch (JSONException unused) {
                }
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        return map;
    }

    public static final void wZvYQ(String str, Exception exc) {
        if (!ui8rywy.O5Z56VT6.eTQUrp() || str == null || exc == null) {
            return;
        }
        exc.getMessage();
    }

    public static final String wtGiK9b(String str) {
        String strOyaOvpOs = ui8rywy.O5Z56VT6.oyaOvpOs();
        if (str != null) {
            if (Intrinsics.areEqual(str, "gaming")) {
                return StringsKt.replace$default(strOyaOvpOs, "facebook.com", "fb.gg", false, 4, (Object) null);
            }
            if (Intrinsics.areEqual(str, "instagram")) {
                return StringsKt.replace$default(strOyaOvpOs, "facebook.com", "instagram.com", false, 4, (Object) null);
            }
        }
        return strOyaOvpOs;
    }

    public static final void yRhi0ouT(JSONObject params, Context appContext) throws JSONException {
        Locale locale;
        String language;
        int i10;
        int i11;
        String country;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        eszJ2B0a.supclA(appContext);
        String packageName = appContext.getPackageName();
        int i12 = 0;
        int i13 = -1;
        try {
            PackageInfo packageInfo = appContext.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i13 = packageInfo.versionCode;
            rjljd6i = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONArray.put(packageName);
        jSONArray.put(i13);
        jSONArray.put(rjljd6i);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = appContext.getResources().getConfiguration().locale;
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        zPJpxWz = locale;
        StringBuilder sb2 = new StringBuilder();
        Locale locale2 = zPJpxWz;
        String str = "";
        if (locale2 == null || (language = locale2.getLanguage()) == null) {
            language = "";
        }
        sb2.append(language);
        sb2.append('_');
        Locale locale3 = zPJpxWz;
        if (locale3 != null && (country = locale3.getCountry()) != null) {
            str = country;
        }
        sb2.append(str);
        jSONArray.put(sb2.toString());
        jSONArray.put(osx7Pl0E);
        jSONArray.put(oZ7qYn);
        double d10 = 0.0d;
        try {
            Object systemService = appContext.getSystemService("display");
            Display display = null;
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            }
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                i10 = displayMetrics.widthPixels;
                try {
                    i12 = displayMetrics.heightPixels;
                    d10 = displayMetrics.density;
                } catch (Exception unused3) {
                }
                i11 = i12;
                i12 = i10;
            } else {
                i11 = 0;
            }
        } catch (Exception unused4) {
            i10 = 0;
        }
        jSONArray.put(i12);
        jSONArray.put(i11);
        jSONArray.put(new DecimalFormat("#.##").format(d10));
        jSONArray.put(eszJ2B0a.zlPyDfl());
        jSONArray.put(zDWsfFRp);
        jSONArray.put(ivfTYNl);
        jSONArray.put(dUI84);
        params.put("extinfo", jSONArray.toString());
    }

    public static final boolean yiLiUsMh() {
        if (btgy23u.MY3jR.zDWsfFRp(RkdvoZ.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectETQUrp = eTQUrp();
            if (jSONObjectETQUrp == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectETQUrp.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                if (length > 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        String string = jSONArray.getString(i10);
                        Intrinsics.checkNotNullExpressionValue(string, "options.getString(i)");
                        String lowerCase = string.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (Intrinsics.areEqual(lowerCase, "ldu")) {
                            return true;
                        }
                        if (i11 < length) {
                            i10 = i11;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RkdvoZ.class);
            return false;
        }
    }

    public static final Map yxejkub(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String strOptString = jsonObject.optString(key);
            if (strOptString != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, strOptString);
            }
        }
        return map;
    }

    public static final String zPJpxWz(String str, String str2) {
        return bzHsCEa(str) ? str2 : str;
    }

    public final String aNB31q(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(digest, "digest");
        int length = digest.length;
        int i10 = 0;
        while (i10 < length) {
            byte b10 = digest[i10];
            i10++;
            sb2.append(Integer.toHexString((b10 >> 4) & 15));
            sb2.append(Integer.toHexString(b10 & 15));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public final void baBvqf() {
        try {
            if (jAM6dcNA()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                ivfTYNl = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            ivfTYNl = qLLw0g(ivfTYNl);
        } catch (Exception unused) {
        }
    }

    public final long bsO5Vo() {
        return ivfTYNl;
    }

    public final void cn2fu() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            Intrinsics.checkNotNullExpressionValue(displayName, "tz.getDisplayName(tz.inDaylightTime(Date()), TimeZone.SHORT)");
            osx7Pl0E = displayName;
            String id2 = timeZone.getID();
            Intrinsics.checkNotNullExpressionValue(id2, "tz.id");
            dUI84 = id2;
        } catch (AssertionError | Exception unused) {
        }
    }

    public final void dUI84(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        Object[] array = StringsKt.split$default((CharSequence) cookie, new String[]{";"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str2 = strArr[i10];
            i10++;
            Object[] array2 = StringsKt.split$default((CharSequence) str2, new String[]{p497q7.SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr2 = (String[]) array2;
            if (strArr2.length > 0) {
                String str3 = strArr2[0];
                int length2 = str3.length() - 1;
                int i11 = 0;
                boolean z10 = false;
                while (i11 <= length2) {
                    boolean z11 = Intrinsics.compare((int) str3.charAt(!z10 ? i11 : length2), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z11) {
                        i11++;
                    } else {
                        z10 = true;
                    }
                }
                cookieManager.setCookie(str, Intrinsics.stringPlus(str3.subSequence(i11, length2 + 1).toString(), "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;"));
            }
        }
        cookieManager.removeExpiredCookie();
    }

    public final void eLbhX59K(JSONObject jSONObject, dwu4u.MY3jR mY3jR, String str, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !gOqrBax(context)) {
            jSONObject.put("anon_id", str);
        } else {
            if (mY3jR.q1ORKN()) {
                return;
            }
            jSONObject.put("anon_id", str);
        }
    }

    public final String f4bPf(String str) {
        return Intrinsics.areEqual(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name";
    }

    public final String fIz14cTt(String str, String str2) {
        Charset charset = Charsets.UTF_8;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        return sVizei(str, bytes);
    }

    public final boolean gOqrBax(Context context) {
        Method methodD3penA = d3penA("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodD3penA == null) {
            return false;
        }
        Object objM7KrVcu = m7KrVcu(null, methodD3penA, context);
        return (objM7KrVcu instanceof Integer) && Intrinsics.areEqual(objM7KrVcu, (Object) 0);
    }

    public final void gbFHS2(Context context) {
        if (Intrinsics.areEqual(oZ7qYn, "NoCarrier")) {
            try {
                Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
                }
                String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                Intrinsics.checkNotNullExpressionValue(networkOperatorName, "telephonyManager.networkOperatorName");
                oZ7qYn = networkOperatorName;
            } catch (Exception unused) {
            }
        }
    }

    public final boolean jAM6dcNA() {
        return Intrinsics.areEqual("mounted", Environment.getExternalStorageState());
    }

    public final GraphRequest jdF33N(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", f4bPf(mK94T()));
        bundle.putString(p497q7.SFMiYa.ACCESS_TOKEN_EXTRA, str);
        GraphRequest graphRequestEImdmIyv = GraphRequest.uYRSwDm.eImdmIyv(null, null);
        graphRequestEImdmIyv.egsKh(bundle);
        graphRequestEImdmIyv.z3luKc(PGzD6265.GET);
        return graphRequestEImdmIyv;
    }

    public final String mK94T() {
        AccessToken accessTokenIvfTYNl = AccessToken.INSTANCE.ivfTYNl();
        return (accessTokenIvfTYNl == null || accessTokenIvfTYNl.getGraphDomain() == null) ? p497q7.SFMiYa.FACEBOOK : accessTokenIvfTYNl.getGraphDomain();
    }

    public final String nyeBEo() {
        return dUI84;
    }

    public final void qCP0O() {
        try {
            if (jAM6dcNA()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                zDWsfFRp = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            }
            zDWsfFRp = qLLw0g(zDWsfFRp);
        } catch (Exception unused) {
        }
    }

    public final long qLLw0g(double d10) {
        return Math.round(d10 / 1.073741824E9d);
    }

    public final String sMxPLer() {
        return oZ7qYn;
    }

    public final String sVizei(String str, byte[] bArr) {
        try {
            MessageDigest hash = MessageDigest.getInstance(str);
            Intrinsics.checkNotNullExpressionValue(hash, "hash");
            return aNB31q(hash, bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public final void supclA(Context context) {
        if (eLbhX59K == -1 || System.currentTimeMillis() - eLbhX59K >= 1800000) {
            eLbhX59K = System.currentTimeMillis();
            cn2fu();
            gbFHS2(context);
            qCP0O();
            baBvqf();
        }
    }

    public final String ydGaB1bU() {
        return rjljd6i;
    }

    public final Locale z3luKc() {
        return zPJpxWz;
    }

    public final void zDWsfFRp(JSONObject jSONObject, dwu4u.MY3jR mY3jR, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !gOqrBax(context)) {
            jSONObject.put("attribution", mY3jR.zPJpxWz());
        } else {
            if (mY3jR.q1ORKN()) {
                return;
            }
            jSONObject.put("attribution", mY3jR.zPJpxWz());
        }
    }

    public final int zlPyDfl() {
        int i10 = aXYSYCVY;
        if (i10 > 0) {
            return i10;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: dwu4u.LksRT6
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return RkdvoZ.oFBLnx7(file, str);
                }
            });
            if (fileArrListFiles != null) {
                aXYSYCVY = fileArrListFiles.length;
            }
        } catch (Exception unused) {
        }
        if (aXYSYCVY <= 0) {
            aXYSYCVY = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return aXYSYCVY;
    }

    public static final void ajI4U(JSONObject params, dwu4u.MY3jR mY3jR, String str, boolean z10, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, qYkcJkCHDCbfS.PkYgeG);
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        LNd998w.AAnYcst aAnYcst = LNd998w.AAnYcst.ServiceUpdateCompliance;
        if (!LNd998w.dUI84(aAnYcst)) {
            params.put("anon_id", str);
        }
        params.put("application_tracking_enabled", !z10);
        params.put("advertiser_id_collection_enabled", ui8rywy.O5Z56VT6.qLLw0g());
        if (mY3jR != null) {
            if (LNd998w.dUI84(aAnYcst)) {
                eszJ2B0a.eLbhX59K(params, mY3jR, str, context);
            }
            if (mY3jR.zPJpxWz() != null) {
                if (LNd998w.dUI84(aAnYcst)) {
                    eszJ2B0a.zDWsfFRp(params, mY3jR, context);
                } else {
                    params.put("attribution", mY3jR.zPJpxWz());
                }
            }
            if (mY3jR.oZ7qYn() != null) {
                params.put("advertiser_id", mY3jR.oZ7qYn());
                params.put("advertiser_tracking_enabled", !mY3jR.q1ORKN());
            }
            if (!mY3jR.q1ORKN()) {
                String strAXYSYCVY = UjGBKKw.aXYSYCVY();
                if (strAXYSYCVY.length() != 0) {
                    params.put("ud", strAXYSYCVY);
                }
            }
            if (mY3jR.rjljd6i() != null) {
                params.put(pJAFbdR.LpQYhuuaQtyX, mY3jR.rjljd6i());
            }
        }
        hby71.HicDZW hicDZWEszJ2B0a = hby71.HicDZW.aXYSYCVY.eszJ2B0a();
        Object objIvfTYNl = hicDZWEszJ2B0a == null ? null : hicDZWEszJ2B0a.ivfTYNl("campaign_ids");
        if (objIvfTYNl != null) {
            params.put("campaign_ids", objIvfTYNl);
        }
    }
}
