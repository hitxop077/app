package p742yf;

import Db.AAnYcst;
import Db.Jg4Z0Io9;
import Db.N1vNRFSd;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final AAnYcst aXYSYCVY = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: yf.AAnYcst
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RFQ3AA8.aXYSYCVY((N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int eLbhX59K = 8;

    public static final Unit aXYSYCVY(N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.zDWsfFRp(true);
        return Unit.INSTANCE;
    }

    public final NumpadGradientAnimationConfig eLbhX59K(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            AAnYcst aAnYcst = aXYSYCVY;
            aAnYcst.eszJ2B0a();
            return (NumpadGradientAnimationConfig) aAnYcst.zDWsfFRp(NumpadGradientAnimationConfig.INSTANCE.serializer(), jsonString);
        } catch (Exception unused) {
            return new NumpadGradientAnimationConfig((List) null, 0, 0, 0, 15, (DefaultConstructorMarker) null);
        }
    }
}
