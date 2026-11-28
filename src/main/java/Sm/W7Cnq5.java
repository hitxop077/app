package Sm;

import Ac.HicDZW;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.fastscan.H8UuVVi;
import net.one97.paytm.scanner.utils.Jg4Z0Io9;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class W7Cnq5 {
    public static final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: Sm.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(W7Cnq5.rJCQt16());
        }
    });
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: Sm.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(W7Cnq5.uYRSwDm());
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: Sm.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(W7Cnq5.uTIfLNK0());
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Sm.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(W7Cnq5.rtsRj());
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: Sm.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(W7Cnq5.oZ7qYn());
        }
    });

    public static final boolean dUI84(boolean z10, Function0 onProductionPath) {
        Intrinsics.checkNotNullParameter(onProductionPath, "onProductionPath");
        if (z10) {
            return true;
        }
        return ((Boolean) onProductionPath.invoke()).booleanValue();
    }

    public static final boolean jAM6dcNA(String rangeString, String str) {
        int i10;
        int i11;
        String strTakeLast;
        Integer intOrNull;
        int iIntValue;
        Intrinsics.checkNotNullParameter(rangeString, "rangeString");
        try {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("^(\\d{1,2})-(\\d{1,2})$"), rangeString, 0, 2, null);
            return (matchResultFind$default == null || (i10 = Integer.parseInt(matchResultFind$default.getGroupValues().get(1))) >= (i11 = Integer.parseInt(matchResultFind$default.getGroupValues().get(2))) || str == null || (strTakeLast = StringsKt.takeLast(str, 2)) == null || (intOrNull = StringsKt.toIntOrNull(strTakeLast)) == null || i10 > (iIntValue = intOrNull.intValue()) || iIntValue > i11) ? false : true;
        } catch (Exception unused) {
        }
    }

    public static final boolean mTWLV() {
        return ((Boolean) eszJ2B0a.getValue()).booleanValue();
    }

    public static final boolean oZ7qYn() {
        return Boolean.parseBoolean(Ec.MY3jR.eszJ2B0a().getStringFromGTM("enablePreInflate", "true"));
    }

    public static final Object oyaOvpOs(Function0 onNonCoreRevampedFlow, Function0 onCoreRevampedFlow) {
        Intrinsics.checkNotNullParameter(onNonCoreRevampedFlow, "onNonCoreRevampedFlow");
        Intrinsics.checkNotNullParameter(onCoreRevampedFlow, "onCoreRevampedFlow");
        return qLLw0g() ? onCoreRevampedFlow.invoke() : onNonCoreRevampedFlow.invoke();
    }

    public static final boolean q1ORKN() {
        return ((Boolean) eLbhX59K.getValue()).booleanValue();
    }

    public static final boolean qLLw0g() {
        return ((Boolean) aXYSYCVY.getValue()).booleanValue();
    }

    public static final boolean rJCQt16() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(Ec.MY3jR.eszJ2B0a().getBooleanFromGTM("strictNewScanner", true)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    public static final boolean rjljd6i() {
        return ((Boolean) ivfTYNl.getValue()).booleanValue();
    }

    public static final boolean rtsRj() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z10 = true;
            if (H8UuVVi.osx7Pl0E()) {
                Context context = Ec.MY3jR.eszJ2B0a().getContext();
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                String strELbhX59K = jg4Z0Io9.eLbhX59K();
                Intrinsics.checkNotNull(context);
                String strZDWsfFRp = jg4Z0Io9.zDWsfFRp(context);
                if (Intrinsics.areEqual(strELbhX59K, "H") || Intrinsics.areEqual(strZDWsfFRp, "H")) {
                    z10 = false;
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    public static final boolean uTIfLNK0() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strOptString = new JSONObject(Ec.MY3jR.eszJ2B0a().getStringFromGTM("restrictToOldScanner", "{\"oldScanRollout\":\"0-99\"}")).optString("oldScanRollout", "");
            String strGOqrBax = p497q7.LNd998w.gOqrBax(Ec.MY3jR.eszJ2B0a().getContext());
            Intrinsics.checkNotNull(strOptString);
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(jAM6dcNA(strOptString, strGOqrBax)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    public static final boolean uYRSwDm() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(dUI84(mTWLV(), new Function0() { // from class: Sm.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(W7Cnq5.yxejkub());
                }
            })));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    public static final boolean yxejkub() {
        String strOptString = new JSONObject(Ec.MY3jR.eszJ2B0a().getStringFromGTM("newScanRollout_And_v2", "{}")).optString("newScanRollout", "");
        Intrinsics.checkNotNull(strOptString);
        boolean zJAM6dcNA = jAM6dcNA(strOptString, p497q7.LNd998w.gOqrBax(Ec.MY3jR.eszJ2B0a().getContext()));
        if (!zJAM6dcNA || !q1ORKN()) {
            return zJAM6dcNA;
        }
        boolean z10 = !zPJpxWz();
        q1ORKN();
        return z10;
    }

    public static final boolean zPJpxWz() {
        return ((Boolean) zDWsfFRp.getValue()).booleanValue();
    }
}
