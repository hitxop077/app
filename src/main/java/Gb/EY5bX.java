package Gb;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EY5bX extends Lambda implements Function0 {
    public final /* synthetic */ RkdvoZ ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY5bX(RkdvoZ rkdvoZ) {
        super(0);
        this.ihueSqAL = rkdvoZ;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RkdvoZ rkdvoZ = this.ihueSqAL;
        rkdvoZ.getClass();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            rkdvoZ.eszJ2B0a.getClass();
            String string = vu.U080F.aXYSYCVY("", "app_protectt_i4c_hash_cache").toString();
            if (!StringsKt.isBlank(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    String strOptString = obj instanceof JSONObject ? ((JSONObject) obj).optString("h") : obj.toString();
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        Intrinsics.checkNotNull(next);
                        concurrentHashMap.put(next, strOptString);
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ApkHashCache", "Failed to load hash cache, starting fresh", e10);
        }
        return concurrentHashMap;
    }
}
