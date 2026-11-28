package dwu4u;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public static j9m0e.AAnYcst dUI84;
    public static Long osx7Pl0E;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final String aXYSYCVY = Reflection.getOrCreateKotlinClass(W7Cnq5.class).getSimpleName();
    public static final AtomicBoolean eLbhX59K = new AtomicBoolean(false);
    public static final ConcurrentLinkedQueue zDWsfFRp = new ConcurrentLinkedQueue();
    public static final Map ivfTYNl = new ConcurrentHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void onCompleted();
    }

    public static final synchronized void oZ7qYn(MY3jR mY3jR) {
        if (mY3jR != null) {
            try {
                zDWsfFRp.add(mY3jR);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        final String strUTIfLNK0 = ui8rywy.O5Z56VT6.uTIfLNK0();
        W7Cnq5 w7Cnq5 = eszJ2B0a;
        if (w7Cnq5.osx7Pl0E(osx7Pl0E) && ivfTYNl.containsKey(strUTIfLNK0)) {
            w7Cnq5.qLLw0g();
            return;
        }
        final Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        final String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strUTIfLNK0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        if (contextQ1ORKN == null) {
            return;
        }
        JSONObject jSONObject = null;
        String string = contextQ1ORKN.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!RkdvoZ.bzHsCEa(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                RkdvoZ.wZvYQ("FacebookSDK", e10);
            }
            if (jSONObject != null) {
                zPJpxWz(strUTIfLNK0, jSONObject);
            }
        }
        Executor executorRtsRj = ui8rywy.O5Z56VT6.rtsRj();
        if (executorRtsRj == null) {
            return;
        }
        if (eLbhX59K.compareAndSet(false, true)) {
            executorRtsRj.execute(new Runnable() { // from class: dwu4u.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.rjljd6i(strUTIfLNK0, contextQ1ORKN, str);
                }
            });
        }
    }

    public static final void q1ORKN(MY3jR mY3jR) {
        mY3jR.onCompleted();
    }

    public static final void rjljd6i(String applicationId, Context context, String gateKeepersKey) {
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(gateKeepersKey, "$gateKeepersKey");
        W7Cnq5 w7Cnq5 = eszJ2B0a;
        JSONObject jSONObjectELbhX59K = w7Cnq5.eLbhX59K(applicationId);
        if (jSONObjectELbhX59K.length() != 0) {
            zPJpxWz(applicationId, jSONObjectELbhX59K);
            context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(gateKeepersKey, jSONObjectELbhX59K.toString()).apply();
            osx7Pl0E = Long.valueOf(System.currentTimeMillis());
        }
        w7Cnq5.qLLw0g();
        eLbhX59K.set(false);
    }

    public static final JSONObject uTIfLNK0(String applicationId, boolean z10) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (!z10) {
            Map map = ivfTYNl;
            if (map.containsKey(applicationId)) {
                JSONObject jSONObject = (JSONObject) map.get(applicationId);
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        }
        JSONObject jSONObjectELbhX59K = eszJ2B0a.eLbhX59K(applicationId);
        Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{applicationId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        contextQ1ORKN.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectELbhX59K.toString()).apply();
        return zPJpxWz(applicationId, jSONObjectELbhX59K);
    }

    public static final boolean zDWsfFRp(String name, String str, boolean z10) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(name, "name");
        Map mapIvfTYNl = eszJ2B0a.ivfTYNl(str);
        return (mapIvfTYNl.containsKey(name) && (bool = (Boolean) mapIvfTYNl.get(name)) != null) ? bool.booleanValue() : z10;
    }

    public static final synchronized JSONObject zPJpxWz(String applicationId, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            jSONObject2 = (JSONObject) ivfTYNl.get(applicationId);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            int i10 = 0;
            JSONObject jSONObjectOptJSONObject = null;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
                jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
            }
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            if (length > 0) {
                while (true) {
                    int i11 = i10 + 1;
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i10);
                        jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                    } catch (JSONException e10) {
                        RkdvoZ.wZvYQ("FacebookSDK", e10);
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            ivfTYNl.put(applicationId, jSONObject2);
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject2;
    }

    public final void dUI84() {
        oZ7qYn(null);
    }

    public final JSONObject eLbhX59K(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(PayUtility.PLATFORM, "android");
        bundle.putString("sdk_version", ui8rywy.O5Z56VT6.eImdmIyv());
        bundle.putString("fields", "gatekeepers");
        GraphRequest.RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
        GraphRequest graphRequestC1pvtY = rfq3aa8.c1pvtY(null, str2, null);
        graphRequestC1pvtY.egsKh(bundle);
        JSONObject jSONObjectZDWsfFRp = graphRequestC1pvtY.qLLw0g().zDWsfFRp();
        return jSONObjectZDWsfFRp == null ? new JSONObject() : jSONObjectZDWsfFRp;
    }

    public final Map ivfTYNl(String str) {
        dUI84();
        if (str != null) {
            Map map = ivfTYNl;
            if (map.containsKey(str)) {
                j9m0e.AAnYcst aAnYcst = dUI84;
                List<j9m0e.MY3jR> listEszJ2B0a = aAnYcst == null ? null : aAnYcst.eszJ2B0a(str);
                if (listEszJ2B0a != null) {
                    HashMap map2 = new HashMap();
                    for (j9m0e.MY3jR mY3jR : listEszJ2B0a) {
                        map2.put(mY3jR.eszJ2B0a(), Boolean.valueOf(mY3jR.aXYSYCVY()));
                    }
                    return map2;
                }
                HashMap map3 = new HashMap();
                JSONObject jSONObject = (JSONObject) map.get(str);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map3.put(key, Boolean.valueOf(jSONObject.optBoolean(key)));
                }
                j9m0e.AAnYcst aAnYcst2 = dUI84;
                if (aAnYcst2 == null) {
                    aAnYcst2 = new j9m0e.AAnYcst();
                }
                ArrayList arrayList = new ArrayList(map3.size());
                for (Map.Entry entry : map3.entrySet()) {
                    arrayList.add(new j9m0e.MY3jR((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                aAnYcst2.aXYSYCVY(str, arrayList);
                dUI84 = aAnYcst2;
                return map3;
            }
        }
        return new HashMap();
    }

    public final boolean osx7Pl0E(Long l10) {
        return l10 != null && System.currentTimeMillis() - l10.longValue() < BonusExtensionDefaults.MILLIS_PER_HOUR;
    }

    public final void qLLw0g() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = zDWsfFRp;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            final MY3jR mY3jR = (MY3jR) concurrentLinkedQueue.poll();
            if (mY3jR != null) {
                handler.post(new Runnable() { // from class: dwu4u.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.q1ORKN(mY3jR);
                    }
                });
            }
        }
    }
}
