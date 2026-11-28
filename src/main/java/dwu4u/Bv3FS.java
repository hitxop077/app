package dwu4u;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.GraphRequest;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS {
    public static boolean dUI84;
    public static JSONArray oZ7qYn;
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final String aXYSYCVY = Bv3FS.class.getSimpleName();
    public static final List eLbhX59K = CollectionsKt.listOf((Object[]) new String[]{"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled"});
    public static final Map zDWsfFRp = new ConcurrentHashMap();
    public static final AtomicReference ivfTYNl = new AtomicReference(MY3jR.NOT_LOADED);
    public static final ConcurrentLinkedQueue osx7Pl0E = new ConcurrentLinkedQueue();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eszJ2B0a(GU39Hcg gU39Hcg);

        void onError();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            return (MY3jR[]) Arrays.copyOf(mY3jRArrValuesCustom, mY3jRArrValuesCustom.length);
        }
    }

    public static final Map dUI84() {
        JSONObject jSONObject;
        Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
        String strUTIfLNK0 = ui8rywy.O5Z56VT6.uTIfLNK0();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strUTIfLNK0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        String string = contextQ1ORKN.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(str, null);
        if (!RkdvoZ.bzHsCEa(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                RkdvoZ.wZvYQ("FacebookSDK", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                return eszJ2B0a.q1ORKN(jSONObject);
            }
        }
        return null;
    }

    public static final void mTWLV(AAnYcst aAnYcst, GU39Hcg gU39Hcg) {
        aAnYcst.eszJ2B0a(gU39Hcg);
    }

    public static final void oZ7qYn() {
        final Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
        final String strUTIfLNK0 = ui8rywy.O5Z56VT6.uTIfLNK0();
        if (RkdvoZ.bzHsCEa(strUTIfLNK0)) {
            ivfTYNl.set(MY3jR.ERROR);
            eszJ2B0a.uYRSwDm();
            return;
        }
        if (zDWsfFRp.containsKey(strUTIfLNK0)) {
            ivfTYNl.set(MY3jR.SUCCESS);
            eszJ2B0a.uYRSwDm();
            return;
        }
        AtomicReference atomicReference = ivfTYNl;
        MY3jR mY3jR = MY3jR.NOT_LOADED;
        MY3jR mY3jR2 = MY3jR.LOADING;
        if (!androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference, mY3jR, mY3jR2) && !androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference, MY3jR.ERROR, mY3jR2)) {
            eszJ2B0a.uYRSwDm();
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        final String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strUTIfLNK0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        ui8rywy.O5Z56VT6.rtsRj().execute(new Runnable() { // from class: dwu4u.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.rjljd6i(contextQ1ORKN, str, strUTIfLNK0);
            }
        });
    }

    public static final GU39Hcg osx7Pl0E(String str) {
        if (str != null) {
            return (GU39Hcg) zDWsfFRp.get(str);
        }
        return null;
    }

    public static final GU39Hcg rJCQt16(String applicationId, boolean z10) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (!z10) {
            Map map = zDWsfFRp;
            if (map.containsKey(applicationId)) {
                return (GU39Hcg) map.get(applicationId);
            }
        }
        Bv3FS bv3FS = eszJ2B0a;
        JSONObject jSONObjectIvfTYNl = bv3FS.ivfTYNl(applicationId);
        if (jSONObjectIvfTYNl == null) {
            return null;
        }
        GU39Hcg gU39HcgZPJpxWz = bv3FS.zPJpxWz(applicationId, jSONObjectIvfTYNl);
        if (Intrinsics.areEqual(applicationId, ui8rywy.O5Z56VT6.uTIfLNK0())) {
            ivfTYNl.set(MY3jR.SUCCESS);
            bv3FS.uYRSwDm();
        }
        return gU39HcgZPJpxWz;
    }

    public static final void rjljd6i(Context context, String settingsKey, String applicationId) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(settingsKey, "$settingsKey");
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
        GU39Hcg gU39HcgZPJpxWz = null;
        String string = sharedPreferences.getString(settingsKey, null);
        if (!RkdvoZ.bzHsCEa(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                RkdvoZ.wZvYQ("FacebookSDK", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                gU39HcgZPJpxWz = eszJ2B0a.zPJpxWz(applicationId, jSONObject);
            }
        }
        Bv3FS bv3FS = eszJ2B0a;
        JSONObject jSONObjectIvfTYNl = bv3FS.ivfTYNl(applicationId);
        if (jSONObjectIvfTYNl != null) {
            bv3FS.zPJpxWz(applicationId, jSONObjectIvfTYNl);
            sharedPreferences.edit().putString(settingsKey, jSONObjectIvfTYNl.toString()).apply();
        }
        if (gU39HcgZPJpxWz != null) {
            String strQ1ORKN = gU39HcgZPJpxWz.q1ORKN();
            if (!dUI84 && strQ1ORKN != null && strQ1ORKN.length() > 0) {
                dUI84 = true;
            }
        }
        W7Cnq5.uTIfLNK0(applicationId, true);
        hby71.JQAVH.zDWsfFRp();
        ivfTYNl.set(zDWsfFRp.containsKey(applicationId) ? MY3jR.SUCCESS : MY3jR.ERROR);
        bv3FS.uYRSwDm();
    }

    public static final void yxejkub(AAnYcst aAnYcst) {
        aAnYcst.onError();
    }

    public static final void zDWsfFRp(AAnYcst callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        osx7Pl0E.add(callback);
        oZ7qYn();
    }

    public final JSONObject ivfTYNl(String str) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(eLbhX59K);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        GraphRequest graphRequestC1pvtY = GraphRequest.uYRSwDm.c1pvtY(null, CJRConstants.APP, null);
        graphRequestC1pvtY.gA0EO(true);
        graphRequestC1pvtY.egsKh(bundle);
        JSONObject jSONObjectZDWsfFRp = graphRequestC1pvtY.qLLw0g().zDWsfFRp();
        return jSONObjectZDWsfFRp == null ? new JSONObject() : jSONObjectZDWsfFRp;
    }

    public final Map q1ORKN(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException e10) {
                RkdvoZ.wZvYQ("FacebookSDK", e10);
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException e11) {
                RkdvoZ.wZvYQ("FacebookSDK", e11);
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public final Map qLLw0g(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        HashMap map = new HashMap();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                GU39Hcg.AAnYcst.MY3jR mY3jR = GU39Hcg.AAnYcst.ivfTYNl;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "dialogConfigData.optJSONObject(i)");
                GU39Hcg.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(jSONObjectOptJSONObject);
                if (aAnYcstEszJ2B0a != null) {
                    String strEszJ2B0a = aAnYcstEszJ2B0a.eszJ2B0a();
                    Map map2 = (Map) map.get(strEszJ2B0a);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(strEszJ2B0a, map2);
                    }
                    map2.put(aAnYcstEszJ2B0a.aXYSYCVY(), aAnYcstEszJ2B0a);
                }
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        return map;
    }

    public final JSONArray uTIfLNK0(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    public final synchronized void uYRSwDm() {
        MY3jR mY3jR = (MY3jR) ivfTYNl.get();
        if (MY3jR.NOT_LOADED != mY3jR && MY3jR.LOADING != mY3jR) {
            final GU39Hcg gU39Hcg = (GU39Hcg) zDWsfFRp.get(ui8rywy.O5Z56VT6.uTIfLNK0());
            Handler handler = new Handler(Looper.getMainLooper());
            if (MY3jR.ERROR == mY3jR) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = osx7Pl0E;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    final AAnYcst aAnYcst = (AAnYcst) concurrentLinkedQueue.poll();
                    handler.post(new Runnable() { // from class: dwu4u.JQAVH
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bv3FS.yxejkub(aAnYcst);
                        }
                    });
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = osx7Pl0E;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    }
                    final AAnYcst aAnYcst2 = (AAnYcst) concurrentLinkedQueue2.poll();
                    handler.post(new Runnable() { // from class: dwu4u.Lx1jI
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bv3FS.mTWLV(aAnYcst2, gU39Hcg);
                        }
                    });
                }
            }
        }
    }

    public final GU39Hcg zPJpxWz(String applicationId, JSONObject settingsJSON) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(settingsJSON, "settingsJSON");
        JSONArray jSONArrayOptJSONArray = settingsJSON.optJSONArray("android_sdk_error_categories");
        dwu4u.AAnYcst.MY3jR mY3jR = dwu4u.AAnYcst.dUI84;
        dwu4u.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(jSONArrayOptJSONArray);
        if (aAnYcstEszJ2B0a == null) {
            aAnYcstEszJ2B0a = mY3jR.aXYSYCVY();
        }
        dwu4u.AAnYcst aAnYcst = aAnYcstEszJ2B0a;
        int iOptInt = settingsJSON.optInt("app_events_feature_bitmask", 0);
        boolean z10 = (iOptInt & 8) != 0;
        boolean z11 = (iOptInt & 16) != 0;
        boolean z12 = (iOptInt & 32) != 0;
        boolean z13 = (iOptInt & 256) != 0;
        boolean z14 = (iOptInt & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0;
        JSONArray jSONArrayOptJSONArray2 = settingsJSON.optJSONArray("auto_event_mapping_android");
        oZ7qYn = jSONArrayOptJSONArray2;
        if (jSONArrayOptJSONArray2 != null && SFMiYa.aXYSYCVY()) {
            yowbxd6.N1vNRFSd n1vNRFSd = yowbxd6.N1vNRFSd.eszJ2B0a;
            yowbxd6.N1vNRFSd.eLbhX59K(jSONArrayOptJSONArray2 == null ? null : jSONArrayOptJSONArray2.toString());
        }
        boolean zOptBoolean = settingsJSON.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString = settingsJSON.optString("gdpv4_nux_content", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "settingsJSON.optString(APP_SETTING_NUX_CONTENT, \"\")");
        boolean zOptBoolean2 = settingsJSON.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = settingsJSON.optInt("app_events_session_timeout", hby71.Lx1jI.eszJ2B0a());
        EnumSet enumSetEszJ2B0a = XR9Xco.Companion.eszJ2B0a(settingsJSON.optLong("seamless_login"));
        Map mapQLLw0g = qLLw0g(settingsJSON.optJSONObject("android_dialog_configs"));
        String strOptString2 = settingsJSON.optString("smart_login_bookmark_icon_url");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "settingsJSON.optString(SMART_LOGIN_BOOKMARK_ICON_URL)");
        String strOptString3 = settingsJSON.optString("smart_login_menu_icon_url");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String strOptString4 = settingsJSON.optString("sdk_update_message");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        GU39Hcg gU39Hcg = new GU39Hcg(zOptBoolean, strOptString, zOptBoolean2, iOptInt2, enumSetEszJ2B0a, mapQLLw0g, z10, aAnYcst, strOptString2, strOptString3, z11, z12, jSONArrayOptJSONArray2, strOptString4, z13, z14, settingsJSON.optString("aam_rules"), settingsJSON.optString("suggested_events_setting"), settingsJSON.optString("restrictive_data_filter_params"), uTIfLNK0(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params"), uTIfLNK0(settingsJSON.optJSONObject("protected_mode_rules"), "maca_rules"), q1ORKN(settingsJSON), uTIfLNK0(settingsJSON.optJSONObject("protected_mode_rules"), "blocklist_events"), uTIfLNK0(settingsJSON.optJSONObject("protected_mode_rules"), "redacted_events"), uTIfLNK0(settingsJSON.optJSONObject("protected_mode_rules"), "sensitive_params"));
        zDWsfFRp.put(applicationId, gU39Hcg);
        return gU39Hcg;
    }
}
