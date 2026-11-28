package Jf;

import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.content.Context;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RkdvoZ {
    public static final RkdvoZ eszJ2B0a = new RkdvoZ();

    public final void aXYSYCVY(AfGFIA.AAnYcst aAnYcst, String str, String str2, PGzD6265.MY3jR mY3jR) {
        Object objM429constructorimpl;
        Context contextEszJ2B0a = eszJ2B0a();
        if (contextEszJ2B0a == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PGzD6265.eszJ2B0a.eszJ2B0a(new AnalyticsEventBuilder(str2).action(str).category(aAnYcst.eLbhX59K()).screenName(GlDZha1l.eszJ2B0a.akPTh9t()).verticalId("TPAP_UPI"), mY3jR).logMoneyTransferEvent(contextEszJ2B0a);
            String strOyaOvpOs = aAnYcst.oyaOvpOs();
            String strELbhX59K = aAnYcst.eLbhX59K();
            boolean zEszJ2B0a = aAnYcst.eszJ2B0a();
            Map mapEszJ2B0a = mY3jR.eszJ2B0a();
            String strAXYSYCVY = mY3jR.aXYSYCVY();
            String strELbhX59K2 = mY3jR.eLbhX59K();
            String strZDWsfFRp = mY3jR.zDWsfFRp();
            Long lMTWLV = aAnYcst.mTWLV();
            I1KGSb0S.zDWsfFRp(strOyaOvpOs, str, strELbhX59K, zEszJ2B0a, mapEszJ2B0a, strAXYSYCVY, strELbhX59K2, strZDWsfFRp, null, Long.valueOf(lMTWLV != null ? lMTWLV.longValue() : aAnYcst.ivfTYNl()), 256, null);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
    }

    public final void dUI84(AfGFIA.AAnYcst session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.eszJ2B0a()) {
            aXYSYCVY(session, ZbNvtLI.eszJ2B0a.rtRdDa(), "SSE event summary", PGzD6265.eszJ2B0a.zPJpxWz(session));
        }
    }

    public final void eLbhX59K(AfGFIA.AAnYcst session, Long l10) {
        Intrinsics.checkNotNullParameter(session, "session");
        aXYSYCVY(session, ZbNvtLI.eszJ2B0a.sVOtr9(), "Check status polling started", PGzD6265.eszJ2B0a.aXYSYCVY(session, l10));
    }

    public final Context eszJ2B0a() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        return (Context) objM429constructorimpl;
    }

    public final void ivfTYNl(AfGFIA.AAnYcst session) {
        Intrinsics.checkNotNullParameter(session, "session");
        aXYSYCVY(session, ZbNvtLI.eszJ2B0a.aHNr8zNe(), "PPS enrich outcome", PGzD6265.eszJ2B0a.oZ7qYn(session));
    }

    public final void oZ7qYn(AfGFIA.AAnYcst session, Long l10, Long l11) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.eszJ2B0a()) {
            aXYSYCVY(session, ZbNvtLI.eszJ2B0a.ivaHUWn(), "SSE perf data", PGzD6265.eszJ2B0a.qLLw0g(session, l10, l11));
        }
    }

    public final void osx7Pl0E(AfGFIA.AAnYcst session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.eszJ2B0a()) {
            aXYSYCVY(session, ZbNvtLI.eszJ2B0a.wYeeGE(), "SSE event enrich", PGzD6265.eszJ2B0a.rjljd6i(session));
        }
    }

    public final void q1ORKN(AfGFIA.AAnYcst session) {
        Intrinsics.checkNotNullParameter(session, "session");
        aXYSYCVY(session, ZbNvtLI.eszJ2B0a.wly6k(), "PPS SSE txn initiated", PGzD6265.eszJ2B0a.yxejkub(session));
    }

    public final void qLLw0g(AfGFIA.AAnYcst session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.eszJ2B0a()) {
            aXYSYCVY(session, ZbNvtLI.eszJ2B0a.bRXGY6SL(), "PPS SSE status delivery outcome", PGzD6265.eszJ2B0a.uYRSwDm(session));
        }
    }

    public final void rjljd6i(AfGFIA.AAnYcst session, String str, String str2) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.eszJ2B0a()) {
            aXYSYCVY(session, ZbNvtLI.eszJ2B0a.isNjW(), "SSE stream open failed", PGzD6265.eszJ2B0a.q1ORKN(session, str, str2));
        }
    }

    public final void zDWsfFRp(AfGFIA.AAnYcst session, Long l10, Long l11, String sseAlreadyDelivered) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(sseAlreadyDelivered, "sseAlreadyDelivered");
        aXYSYCVY(session, ZbNvtLI.eszJ2B0a.tjR0mDC(), "Check status terminal received", PGzD6265.eszJ2B0a.eLbhX59K(session, l10, l11, sseAlreadyDelivered));
    }

    public final void zPJpxWz(AfGFIA.AAnYcst session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.eszJ2B0a()) {
            aXYSYCVY(session, ZbNvtLI.eszJ2B0a.h4ken(), "SSE stream open success", PGzD6265.eszJ2B0a.uTIfLNK0(session));
        }
    }
}
