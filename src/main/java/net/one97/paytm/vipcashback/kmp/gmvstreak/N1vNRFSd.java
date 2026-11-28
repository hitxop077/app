package net.one97.paytm.vipcashback.kmp.gmvstreak;

import Db.Jg4Z0Io9;
import Xp.U080F;
import Xp.VVpVRy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Db.AAnYcst aXYSYCVY = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: net.one97.paytm.vipcashback.kmp.gmvstreak.LNd998w
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return N1vNRFSd.eLbhX59K((Db.N1vNRFSd) obj);
        }
    }, 1, null);

    public static final Unit eLbhX59K(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        return Unit.INSTANCE;
    }

    public final U080F aXYSYCVY(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            return (U080F) aXYSYCVY.zDWsfFRp(U080F.INSTANCE.serializer(), jsonStr);
        } catch (Exception unused) {
            return null;
        }
    }

    public final VVpVRy ivfTYNl(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                return (VVpVRy) aXYSYCVY.zDWsfFRp(VVpVRy.INSTANCE.serializer(), str);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final String osx7Pl0E(U080F data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return aXYSYCVY.aXYSYCVY(U080F.INSTANCE.serializer(), data);
        } catch (Exception unused) {
            return "{}";
        }
    }

    public final U080F zDWsfFRp(String responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        try {
            return (U080F) aXYSYCVY.zDWsfFRp(U080F.INSTANCE.serializer(), responseBody);
        } catch (Exception unused) {
            return null;
        }
    }
}
