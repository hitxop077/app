package net.one97.paytm.utils;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class HicDZW {
    public static final Map aXYSYCVY;
    public static final int eLbhX59K;
    public static final HicDZW eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function2 {
        public MY3jR(Object obj) {
            super(2, obj, HicDZW.class, "handleFmcgFlow", "handleFmcgFlow(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final String invoke(Map<?, ?> p10, String p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            return ((HicDZW) this.receiver).aXYSYCVY(p10, p11);
        }
    }

    static {
        HicDZW hicDZW = new HicDZW();
        eszJ2B0a = hicDZW;
        aXYSYCVY = MapsKt.mapOf(TuplesKt.to("FMCG", new MY3jR(hicDZW)));
        eLbhX59K = 8;
    }

    public final String aXYSYCVY(Map map, String str) {
        Object obj = map.get("code");
        String string = obj != null ? obj.toString() : null;
        if (string == null || string.length() == 0) {
            return str;
        }
        return str + "&code=" + string;
    }

    public final boolean eLbhX59K(Map map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("paytm_custom_flow");
        return Intrinsics.areEqual(obj != null ? obj.toString() : null, "true");
    }

    public final String zDWsfFRp(Map map, String str) {
        String str2;
        Object obj;
        if (str != null && str.length() != 0 && eLbhX59K(map)) {
            String string = (map == null || (obj = map.get("flow_type")) == null) ? null : obj.toString();
            Function2 function2 = string != null ? (Function2) aXYSYCVY.get(string) : null;
            if (function2 != null && (str2 = (String) function2.invoke(map, str)) != null) {
                return str2;
            }
        }
        return str;
    }
}
