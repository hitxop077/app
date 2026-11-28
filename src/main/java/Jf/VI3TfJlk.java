package Jf;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VI3TfJlk {
    public static volatile Boolean aXYSYCVY;
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();
    public static final int eLbhX59K = 8;

    public static final AAnYcst dUI84() {
        return new AAnYcst(null, RFQ3AA8.eszJ2B0a, 1, null);
    }

    public static final int eLbhX59K() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(UpiGTMLoader.pv6OM().hk3cm()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = 0;
        }
        return ((Number) objM429constructorimpl).intValue();
    }

    public static final void eszJ2B0a(String str, Jg4Z0Io9 surface) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (ivfTYNl()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Bv3FS.eszJ2B0a.rtsRj(str, surface);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                Gyx10a.aXYSYCVY(str, "Could not attach post-payment screen to SSE.");
            }
        }
    }

    public static final boolean ivfTYNl() {
        Object objM429constructorimpl;
        Boolean bool = aXYSYCVY;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(UpiGTMLoader.pv6OM().rq4qoQ()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            Gyx10a.eszJ2B0a("Could not read SSE feature flag — live updates stay off.");
            objM429constructorimpl = Boolean.FALSE;
        }
        Boolean bool2 = (Boolean) objM429constructorimpl;
        boolean zBooleanValue = bool2.booleanValue();
        U080F.qLLw0g("sse_host_gateway_read", zBooleanValue, zBooleanValue ? "sse_transport_allowed" : "legacy_production_path_only", null, 8, null);
        aXYSYCVY = bool2;
        return zBooleanValue;
    }

    public static final int oZ7qYn(int i10, boolean z10) {
        if (i10 != 0) {
            return i10;
        }
        if (ivfTYNl() && z10) {
            return eLbhX59K() * 1000;
        }
        return 0;
    }

    public static final AAnYcst osx7Pl0E() {
        if (ivfTYNl()) {
            return new AAnYcst(null, eszJ2B0a.aXYSYCVY(), 1, null);
        }
        Gyx10a.eszJ2B0a("Live payment updates are off — orchestration will not open SSE.");
        return dUI84();
    }

    public static final void qLLw0g(Jg4Z0Io9 surface) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(surface, "surface");
        try {
            Result.Companion companion = Result.INSTANCE;
            Bv3FS.eszJ2B0a.rrOpSI(surface);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            Gyx10a.eszJ2B0a("Could not detach post-payment screen from SSE.");
        }
    }

    public static final int rjljd6i() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(UpiGTMLoader.pv6OM().mO2eijT()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = 30;
        }
        return ((Number) objM429constructorimpl).intValue();
    }

    public static final boolean zDWsfFRp() {
        return ivfTYNl();
    }

    public static final int zPJpxWz() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(UpiGTMLoader.pv6OM().znIff()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = 15;
        }
        return ((Number) objM429constructorimpl).intValue();
    }

    public final O0DWnU aXYSYCVY() {
        Object objM429constructorimpl;
        if (!ivfTYNl()) {
            return RFQ3AA8.eszJ2B0a;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Bv3FS.eszJ2B0a.eImdmIyv(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            Gyx10a.eszJ2B0a("SSE transport unavailable — payment will use polling only.");
            objM429constructorimpl = RFQ3AA8.eszJ2B0a;
        }
        return (O0DWnU) objM429constructorimpl;
    }
}
