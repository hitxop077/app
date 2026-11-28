package vu;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.SessionDetails;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class U080F {
    public static ChannelDetails aXYSYCVY;
    public static final U080F eszJ2B0a = new U080F();

    public static Object aXYSYCVY(Object obj, String str) {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        String strDUI84 = XbU7b.dUI84("main:" + str);
        return (strDUI84 == null || strDUI84.length() == 0 || Intrinsics.areEqual(strDUI84, obj.toString())) ? obj : strDUI84;
    }

    public static void dUI84(List list) {
        try {
            String json = new Gson().toJson(list);
            Intrinsics.checkNotNull(json);
            uTIfLNK0(json, "app_protectt_listMobileSessionID");
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SharedPreferenceHelper", e10.toString(), null, 4, null);
        }
    }

    public static String eLbhX59K(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        String strDUI84 = XbU7b.dUI84("alert:" + id2);
        return strDUI84 == null ? "" : strDUI84;
    }

    public static AttestationResponse eszJ2B0a() {
        try {
            return (AttestationResponse) new Gson().fromJson(aXYSYCVY("", "app_protectt_Device_Total_Info").toString(), AttestationResponse.class);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SharedPreferenceHelper", e10.toString(), null, 4, null);
            return null;
        }
    }

    public static void ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File("/data/data/" + context.getPackageName() + "/shared_prefs/secretkey.xml");
        if (file.exists()) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("secretkey", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            Map<String, ?> all = sharedPreferences.getAll();
            if (all == null || all.isEmpty()) {
                return;
            }
            Intrinsics.checkNotNull(all);
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null) {
                    int iHashCode = key.hashCode();
                    if (iHashCode != -1903835493) {
                        if (iHashCode != -1054103339) {
                            if (iHashCode != 179240059) {
                                if (iHashCode == 557813156 && key.equals("client_secret") && String.valueOf(value).length() > 0) {
                                    uTIfLNK0(String.valueOf(value), key);
                                }
                            } else if (key.equals("app_protectt_custRefIdAPI") && String.valueOf(value).length() > 0) {
                                String strValueOf = String.valueOf(value);
                                Intrinsics.checkNotNull(strValueOf);
                                uTIfLNK0(strValueOf, "app_protectt_custRefIdAPI");
                            }
                        } else if (key.equals("app_protectt_listMobileSessionID") && String.valueOf(value).length() > 0) {
                            SessionDetails[] sessionDetailsArr = (SessionDetails[]) new Gson().fromJson(String.valueOf(value), SessionDetails[].class);
                            Intrinsics.checkNotNull(sessionDetailsArr);
                            dUI84(ArraysKt.toMutableList(sessionDetailsArr));
                        }
                    } else if (key.equals("app_protectt_handshake")) {
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(value, bool)) {
                            uTIfLNK0(bool, "app_protectt_handshake");
                        }
                    }
                }
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            if (file.delete()) {
                return;
            }
            LogUtil.error$default(LogUtil.INSTANCE, "SharedPreferenceHelper", "Failed to delete SharedPreferences file: " + file.getAbsolutePath(), null, 4, null);
        }
    }

    public static void oZ7qYn(boolean z10) {
        try {
            uTIfLNK0(String.valueOf(z10), "accessibility_require_in_ui");
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SharedPreferenceHelper", "Failed: " + e10, null, 4, null);
        }
    }

    public static void osx7Pl0E(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        XbU7b.q1ORKN("alert:" + key, value);
    }

    public static String q1ORKN() {
        return aXYSYCVY("", "app_protectt_Device_Info").toString();
    }

    public static void qLLw0g(String langCode) {
        Intrinsics.checkNotNullParameter(langCode, "langCode");
        LogUtil.INSTANCE.getClass();
        uTIfLNK0(langCode, "app_protectt_Knwon_User_Language");
    }

    public static List rjljd6i() {
        ArrayList arrayList = new ArrayList();
        try {
            String json = new Gson().toJson(arrayList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            SessionDetails[] sessionDetailsArr = (SessionDetails[]) new Gson().fromJson(aXYSYCVY(json, "app_protectt_listMobileSessionID").toString(), SessionDetails[].class);
            Intrinsics.checkNotNull(sessionDetailsArr);
            return ArraysKt.toMutableList(sessionDetailsArr);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SharedPreferenceHelper", e10.toString(), null, 4, null);
            return arrayList;
        }
    }

    public static void uTIfLNK0(Object obj, String str) {
        try {
            boolean z10 = true;
            if (!(obj instanceof String ? true : obj instanceof Integer ? true : obj instanceof Boolean)) {
                z10 = obj instanceof Long;
            }
            if (z10) {
                XbU7b xbU7b = XbU7b.eszJ2B0a;
                XbU7b.q1ORKN("main:" + str, obj.toString());
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SharedPreferenceHelper", e10.toString(), null, 4, null);
        }
    }

    public static void uYRSwDm(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        uTIfLNK0(json, "app_protectt_i4c_bad_pkg_names");
    }

    public static void zDWsfFRp(AttestationResponse attestationResponse) {
        LogUtil logUtil = LogUtil.INSTANCE;
        new Gson().toJson(attestationResponse);
        logUtil.getClass();
        if (attestationResponse != null) {
            String json = new Gson().toJson(attestationResponse);
            Intrinsics.checkNotNull(json);
            uTIfLNK0(json, "app_protectt_Device_Total_Info");
        }
    }

    public static String zPJpxWz() {
        return aXYSYCVY("", (String) KPH7ZX6.zDWsfFRp.getValue()).toString();
    }
}
