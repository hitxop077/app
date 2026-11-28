package net.one97.paytm.vipcashback.kmp.repository;

import Db.Jg4Z0Io9;
import Db.N1vNRFSd;
import Xp.W7Cnq5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Db.AAnYcst aXYSYCVY = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: net.one97.paytm.vipcashback.kmp.repository.MY3jR
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AAnYcst.eLbhX59K((N1vNRFSd) obj);
        }
    }, 1, null);

    public static final Unit eLbhX59K(N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        return Unit.INSTANCE;
    }

    public final Xp.RFQ3AA8 aXYSYCVY(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            Db.AAnYcst aAnYcst = aXYSYCVY;
            aAnYcst.eszJ2B0a();
            return (Xp.RFQ3AA8) aAnYcst.zDWsfFRp(Xp.RFQ3AA8.INSTANCE.serializer(), jsonStr);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String ivfTYNl(Xp.RFQ3AA8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return aXYSYCVY.aXYSYCVY(Xp.RFQ3AA8.INSTANCE.serializer(), data);
        } catch (Exception unused) {
            return "{}";
        }
    }

    public final W7Cnq5 zDWsfFRp(String responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        try {
            Db.AAnYcst aAnYcst = aXYSYCVY;
            aAnYcst.eszJ2B0a();
            return (W7Cnq5) aAnYcst.zDWsfFRp(W7Cnq5.INSTANCE.serializer(), responseBody);
        } catch (Exception unused) {
            return null;
        }
    }
}
