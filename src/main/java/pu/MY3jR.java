package pu;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;
import zu.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR {
    public static MY3jR eLbhX59K;
    public HashMap eszJ2B0a = new HashMap();
    public List aXYSYCVY = new ArrayList();

    public static BlackListAppInfo eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "packageName");
        try {
            if (!N5ObrQe.ewJcJR || N5ObrQe.fih7CMk == null) {
                return null;
            }
            Intrinsics.checkNotNullParameter(key, "key");
            return vu.MY3jR.eszJ2B0a(key);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SharePrefSingleton", e10.toString(), null, 4, null);
            return null;
        }
    }

    public final List aXYSYCVY() {
        try {
            if (!N5ObrQe.ewJcJR) {
                List list = N5ObrQe.jSq7;
                if (list != null && !list.isEmpty()) {
                    List list2 = N5ObrQe.jSq7;
                    Intrinsics.checkNotNull(list2);
                    return list2;
                }
                return CollectionsKt.emptyList();
            }
            if (this.eszJ2B0a.isEmpty()) {
                D4KLUvX d4KLUvX = N5ObrQe.fih7CMk;
                HashMap mapEszJ2B0a = d4KLUvX != null ? d4KLUvX.eszJ2B0a() : null;
                if (mapEszJ2B0a != null && !mapEszJ2B0a.isEmpty()) {
                    this.eszJ2B0a = mapEszJ2B0a;
                }
            }
            Collection collectionValues = this.eszJ2B0a.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return CollectionsKt.toMutableList(collectionValues);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("SharePrefSingleton", e10.toString(), e10);
            return CollectionsKt.emptyList();
        }
    }
}
