package Jf;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class U080F {
    public static String dUI84;
    public static Boolean eLbhX59K;
    public static boolean oZ7qYn;
    public static String osx7Pl0E;
    public static boolean rjljd6i;
    public static final U080F eszJ2B0a = new U080F();
    public static final Gson aXYSYCVY = new Gson();
    public static final AtomicInteger zDWsfFRp = new AtomicInteger(0);
    public static final AtomicLong ivfTYNl = new AtomicLong(0);
    public static final int zPJpxWz = 8;

    public static final void dUI84(String str, String effect, Map extra) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(extra, "extra");
        eszJ2B0a.eszJ2B0a(new MY3jR(0, 0L, "EFFECT", str, effect, null, null, null, null, null, null, null, null, extra, 8163, null));
    }

    public static final boolean eLbhX59K() {
        Object objM429constructorimpl;
        Boolean bool = eLbhX59K;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf((SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext().getApplicationInfo().flags & 2) != 0));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool2;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    public static final void ivfTYNl(String str, Af.MY3jR mY3jR, String str2, String str3, boolean z10, boolean z11, boolean z12, String str4) {
        String str5;
        String strName = mY3jR != null ? mY3jR.name() : null;
        if (mY3jR == Af.MY3jR.SSE_SUMMARY && StringsKt.equals(str2, "SUCCESS", true)) {
            oZ7qYn = true;
        }
        if (mY3jR == Af.MY3jR.CHECK_STATUS && StringsKt.equals(str2, "SUCCESS", true)) {
            rjljd6i = true;
        }
        if (z10 && z11 && dUI84 == null) {
            dUI84 = strName;
            str5 = str;
            eszJ2B0a.uYRSwDm(str5, strName);
        } else {
            str5 = str;
        }
        eszJ2B0a.eszJ2B0a(new MY3jR(0, 0L, "DECISION", str5, "render_gate", strName, str2, str3, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12), null, str4, null, 10243, null));
    }

    public static final File jAM6dcNA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "post_payment_orchestration_trace.jsonl");
    }

    public static final void mTWLV(String str, String event, Map extra) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        eszJ2B0a.eszJ2B0a(new MY3jR(0, 0L, "STATE", str, event, null, null, null, null, null, null, null, null, extra, 8163, null));
    }

    public static /* synthetic */ void oZ7qYn(String str, String str2, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        dUI84(str, str2, map);
    }

    public static final void q1ORKN(String str, String event, Map extra) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        U080F u080f = eszJ2B0a;
        u080f.zDWsfFRp(event);
        u080f.eszJ2B0a(new MY3jR(0, 0L, "INPUT", str, event, null, null, null, null, null, null, null, null, extra, 8163, null));
    }

    public static /* synthetic */ void qLLw0g(String str, boolean z10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        zPJpxWz(str, z10, str2, str3);
    }

    public static final void rjljd6i(String site, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(site, "site");
        qLLw0g(site, z10, str, null, 8, null);
    }

    public static /* synthetic */ void uTIfLNK0(String str, String str2, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        q1ORKN(str, str2, map);
    }

    public static final void zPJpxWz(String site, boolean z10, String str, String str2) {
        Intrinsics.checkNotNullParameter(site, "site");
        eszJ2B0a.eszJ2B0a(new MY3jR(0, 0L, "GTM", str2, "gate_check", null, null, null, null, null, null, null, "mt_sse_4", MapsKt.mapOf(TuplesKt.to("site", site), TuplesKt.to(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, Boolean.valueOf(z10)), TuplesKt.to("action", str)), 4067, null));
    }

    public final void aXYSYCVY(String str, String str2, Long l10, Long l11, Long l12, Long l13, boolean z10) {
        Object objM429constructorimpl;
        String str3 = str == null ? "na" : str;
        boolean zIvfTYNl = VI3TfJlk.ivfTYNl();
        try {
            Result.Companion companion = Result.INSTANCE;
            new AnalyticsEventBuilder("post payment sse shadow benchmark").action("post_payment_sse_shadow_benchmark").category("money_transfer").screenName("post_payment").verticalId("TPAP_MONEYTRANSFER").label(1, str2).label(2, String.valueOf(l10 != null ? l10.longValue() : -1L)).label(3, String.valueOf(l11 != null ? l11.longValue() : -1L)).label(4, String.valueOf(l12 != null ? l12.longValue() : -1L)).label(5, String.valueOf(l13 != null ? l13.longValue() : 0L)).label(6, str3).value(String.valueOf(l13 != null ? l13.longValue() : 0L)).logMoneyTransferEvent(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext());
            I1KGSb0S.zDWsfFRp(str3, "post_payment_sse_shadow_benchmark", "money_transfer", zIvfTYNl, MapsKt.mapOf(TuplesKt.to(1, str2), TuplesKt.to(2, String.valueOf(l10 != null ? l10.longValue() : -1L)), TuplesKt.to(3, String.valueOf(l11 != null ? l11.longValue() : -1L)), TuplesKt.to(4, String.valueOf(l12 != null ? l12.longValue() : -1L)), TuplesKt.to(5, String.valueOf(l13 != null ? l13.longValue() : 0L)), TuplesKt.to(6, z10 ? "1" : "0")), l13 != null ? l13.toString() : null, l11 != null ? l11.toString() : null, l12 != null ? l12.toString() : null, null, null, 768, null);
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

    public final void eszJ2B0a(MY3jR mY3jR) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        if (eLbhX59K()) {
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
            Context context = (Context) objM429constructorimpl;
            if (context == null) {
                return;
            }
            MY3jR mY3jRAXYSYCVY = MY3jR.aXYSYCVY(mY3jR, zDWsfFRp.incrementAndGet(), System.currentTimeMillis(), null, null, null, null, null, null, null, null, null, null, null, null, 16380, null);
            String json = aXYSYCVY.toJson(mY3jRAXYSYCVY);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(jAM6dcNA(context), true));
                try {
                    bufferedWriter.write(json);
                    bufferedWriter.newLine();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedWriter, null);
                    mY3jRAXYSYCVY.zDWsfFRp();
                    mY3jRAXYSYCVY.eLbhX59K();
                    objM429constructorimpl2 = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(bufferedWriter, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th5));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl2);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
            }
        }
    }

    public final void rJCQt16() {
        osx7Pl0E = null;
        dUI84 = null;
        oZ7qYn = false;
        rjljd6i = false;
        ivfTYNl.set(System.currentTimeMillis());
    }

    public final void uYRSwDm(String str, String str2) {
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis() - ivfTYNl.get();
        boolean zAreEqual = Intrinsics.areEqual(str2, "SSE_FULL");
        boolean zAreEqual2 = Intrinsics.areEqual(str2, "CHECK_STATUS");
        if (zAreEqual && !rjljd6i) {
            str3 = "terminal_via_sse_before_check_status_success";
        } else if (zAreEqual2 && oZ7qYn) {
            str3 = "terminal_via_poll_after_sse_summary_progress";
        } else if (!zAreEqual2 || oZ7qYn) {
            str3 = (zAreEqual && rjljd6i) ? "terminal_via_sse_after_poll_success" : "terminal_other";
        } else {
            str3 = "terminal_via_poll_only";
        }
        eszJ2B0a(new MY3jR(0, 0L, "METRIC", str, "session_outcome", str2, null, null, null, null, null, Long.valueOf(jCurrentTimeMillis), str3, MapsKt.mapOf(TuplesKt.to("first_input", osx7Pl0E), TuplesKt.to("sse_summary_seen", Boolean.valueOf(oZ7qYn)), TuplesKt.to("check_status_success_seen", Boolean.valueOf(rjljd6i))), 1987, null));
    }

    public final void yxejkub(String str, String str2, String str3, String str4, Long l10, Long l11, Long l12, Long l13, Long l14, boolean z10, String str5, Long l15, Boolean bool, String str6) {
        String str7 = str2 == null ? "NONE" : str2;
        eszJ2B0a(new MY3jR(0, 0L, "METRIC", str, "shadow_benchmark", str2, null, null, null, null, null, l10, z10 ? "loser_timeout" : "loser_terminal", MapsKt.mapOf(TuplesKt.to("winner_lane_offset_ms", l10), TuplesKt.to("loser_lane_offset_ms", l11), TuplesKt.to("sse_terminal_ms", l12), TuplesKt.to("poll_terminal_ms", l13), TuplesKt.to("winner", str7), TuplesKt.to("delta_ms", l14), TuplesKt.to("delta_anchor", "lane_terminal_wall_clock"), TuplesKt.to("loser_source", str3), TuplesKt.to("loser_status", str4), TuplesKt.to("pps_display_mode", str5), TuplesKt.to("interim_to_terminal_ms", l15), TuplesKt.to("terminal_ui_enriched", bool), TuplesKt.to("terminal_ui_skip_reason", str6)), 1987, null));
        aXYSYCVY(str, str7, l10, l12, l13, l14, z10);
    }

    public final void zDWsfFRp(String str) {
        if (Intrinsics.areEqual(str, "gate_check")) {
            return;
        }
        if (osx7Pl0E == null) {
            osx7Pl0E = str;
            ivfTYNl.set(System.currentTimeMillis());
        }
        if (Intrinsics.areEqual(str, "pay_clicked")) {
            rJCQt16();
            osx7Pl0E = str;
            ivfTYNl.set(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final long aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final int eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final Long q1ORKN;
        public final Boolean qLLw0g;
        public final Boolean rjljd6i;
        public final String uTIfLNK0;
        public final Map uYRSwDm;
        public final String zDWsfFRp;
        public final Boolean zPJpxWz;

        public MY3jR(int i10, long j10, String leg, String str, String event, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, Long l10, String str5, Map map) {
            Intrinsics.checkNotNullParameter(leg, "leg");
            Intrinsics.checkNotNullParameter(event, "event");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
            this.eLbhX59K = leg;
            this.zDWsfFRp = str;
            this.ivfTYNl = event;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = str4;
            this.rjljd6i = bool;
            this.zPJpxWz = bool2;
            this.qLLw0g = bool3;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str5;
            this.uYRSwDm = map;
        }

        public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, int i10, long j10, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, Boolean bool3, Long l10, String str7, Map map, int i11, Object obj) {
            return mY3jR.eszJ2B0a((i11 & 1) != 0 ? mY3jR.eszJ2B0a : i10, (i11 & 2) != 0 ? mY3jR.aXYSYCVY : j10, (i11 & 4) != 0 ? mY3jR.eLbhX59K : str, (i11 & 8) != 0 ? mY3jR.zDWsfFRp : str2, (i11 & 16) != 0 ? mY3jR.ivfTYNl : str3, (i11 & 32) != 0 ? mY3jR.osx7Pl0E : str4, (i11 & 64) != 0 ? mY3jR.dUI84 : str5, (i11 & 128) != 0 ? mY3jR.oZ7qYn : str6, (i11 & 256) != 0 ? mY3jR.rjljd6i : bool, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mY3jR.zPJpxWz : bool2, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mY3jR.qLLw0g : bool3, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mY3jR.q1ORKN : l10, (i11 & 4096) != 0 ? mY3jR.uTIfLNK0 : str7, (i11 & 8192) != 0 ? mY3jR.uYRSwDm : map);
        }

        public final String eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, mY3jR.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, mY3jR.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, mY3jR.uYRSwDm);
        }

        public final MY3jR eszJ2B0a(int i10, long j10, String leg, String str, String event, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, Long l10, String str5, Map map) {
            Intrinsics.checkNotNullParameter(leg, "leg");
            Intrinsics.checkNotNullParameter(event, "event");
            return new MY3jR(i10, j10, leg, str, event, str2, str3, str4, bool, bool2, bool3, l10, str5, map);
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31;
            String str = this.zDWsfFRp;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31;
            String str2 = this.osx7Pl0E;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.dUI84;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.oZ7qYn;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Boolean bool = this.rjljd6i;
            int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.zPJpxWz;
            int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.qLLw0g;
            int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode9 = (iHashCode8 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str5 = this.uTIfLNK0;
            int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Map map = this.uYRSwDm;
            return iHashCode10 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "OrchestrationTraceLine(seq=" + this.eszJ2B0a + ", timestampMs=" + this.aXYSYCVY + ", leg=" + this.eLbhX59K + ", txnId=" + this.zDWsfFRp + ", event=" + this.ivfTYNl + ", source=" + this.osx7Pl0E + ", status=" + this.dUI84 + ", rc=" + this.oZ7qYn + ", rendered=" + this.rjljd6i + ", terminalLocked=" + this.zPJpxWz + ", pollingAllowed=" + this.qLLw0g + ", elapsedMs=" + this.q1ORKN + ", note=" + this.uTIfLNK0 + ", extra=" + this.uYRSwDm + ")";
        }

        public final String zDWsfFRp() {
            return this.eLbhX59K;
        }

        public /* synthetic */ MY3jR(int i10, long j10, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, Boolean bool3, Long l10, String str7, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0L : j10, str, (i11 & 8) != 0 ? null : str2, str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : bool, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool2, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool3, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : l10, (i11 & 4096) != 0 ? null : str7, (i11 & 8192) != 0 ? null : map);
        }
    }
}
