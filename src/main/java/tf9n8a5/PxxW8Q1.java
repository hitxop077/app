package tf9n8a5;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PxxW8Q1 {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static final Object eszJ2B0a = new Object();
    public static final LinkedHashMap zDWsfFRp = new LinkedHashMap();

    public static String aXYSYCVY(String str, String str2, long j10) {
        return str + "|" + str2 + "|" + j10;
    }

    public static void eLbhX59K(Context context) {
        if (aXYSYCVY) {
            return;
        }
        aXYSYCVY = true;
        try {
            HashMap map = vu.MY3jR.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            vu.XbU7b.zDWsfFRp(context);
            String string = vu.U080F.aXYSYCVY("", "app_protectt_package_scan_cache").toString();
            if (StringsKt.isBlank(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                LinkedHashMap linkedHashMap = zDWsfFRp;
                Intrinsics.checkNotNull(next);
                String string2 = jSONObject.getString(next);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                linkedHashMap.put(next, string2);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("PackageScanCache", "Failed to load package scan cache, starting fresh", e10);
        }
    }

    public static String eszJ2B0a(Context context, String namespace, String packageName, long j10) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (eszJ2B0a) {
            eLbhX59K(context);
            str = (String) zDWsfFRp.get(aXYSYCVY(namespace, packageName, j10));
        }
        return str;
    }

    public static void ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (eszJ2B0a) {
            if (eLbhX59K) {
                eLbhX59K = false;
                LinkedHashMap linkedHashMap = zDWsfFRp;
                Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                String json = new JSONObject(linkedHashMap).toString();
                Intrinsics.checkNotNullExpressionValue(json, "synchronized(...)");
                try {
                    HashMap map = vu.MY3jR.eszJ2B0a;
                    Intrinsics.checkNotNullParameter(context, "context");
                    vu.XbU7b.zDWsfFRp(context);
                    Intrinsics.checkNotNullParameter(json, "json");
                    vu.U080F.uTIfLNK0(json, "app_protectt_package_scan_cache");
                } catch (Exception e10) {
                    LogUtil.INSTANCE.error("PackageScanCache", "Failed to persist package scan cache", e10);
                }
            }
        }
    }

    public static void zDWsfFRp(Context context, String namespace, String packageName, long j10, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (eszJ2B0a) {
            try {
                eLbhX59K(context);
                String strAXYSYCVY = aXYSYCVY(namespace, packageName, j10);
                LinkedHashMap linkedHashMap = zDWsfFRp;
                if (Intrinsics.areEqual(linkedHashMap.get(strAXYSYCVY), value)) {
                    return;
                }
                linkedHashMap.remove(strAXYSYCVY);
                linkedHashMap.put(strAXYSYCVY, value);
                while (true) {
                    LinkedHashMap linkedHashMap2 = zDWsfFRp;
                    if (linkedHashMap2.size() <= 3000) {
                        eLbhX59K = true;
                        Unit unit = Unit.INSTANCE;
                        return;
                    } else {
                        Set setKeySet = linkedHashMap2.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        linkedHashMap2.remove(CollectionsKt.first(setKeySet));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
