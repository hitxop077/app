package Gb;

import java.util.HashSet;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public static Set eszJ2B0a(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return SetsKt.emptySet();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            HashSet hashSet = new HashSet(jSONArray.length());
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                hashSet.add(jSONArray.getString(i10));
            }
            return hashSet;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ScanCacheJsonHelper", "Failed to parse JSON set", e10);
            return SetsKt.emptySet();
        }
    }
}
