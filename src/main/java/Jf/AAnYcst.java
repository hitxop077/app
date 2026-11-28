package Jf;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final O0DWnU aXYSYCVY;
    public final ArrayDeque dUI84;
    public String eLbhX59K;
    public final p771zf.XbU7b eszJ2B0a;
    public boolean ivfTYNl;
    public String jAM6dcNA;
    public Long mTWLV;
    public long oZ7qYn;
    public final Object osx7Pl0E;
    public int oyaOvpOs;
    public Runnable q1ORKN;
    public Handler qLLw0g;
    public Boolean rJCQt16;
    public Long rjljd6i;
    public boolean rtsRj;
    public boolean uTIfLNK0;
    public boolean uYRSwDm;
    public boolean yxejkub;
    public SFMiYa zDWsfFRp;
    public Long zPJpxWz;
    public static final MY3jR n84TFkA9 = new MY3jR(null);
    public static final int bsO5Vo = 8;

    /* JADX INFO: renamed from: Jf.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0093AAnYcst {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        public C0093AAnYcst(String txnId, String status, String str, String str2) {
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            Intrinsics.checkNotNullParameter(status, "status");
            this.eszJ2B0a = txnId;
            this.aXYSYCVY = status;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0093AAnYcst)) {
                return false;
            }
            C0093AAnYcst c0093AAnYcst = (C0093AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0093AAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0093AAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, c0093AAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, c0093AAnYcst.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str = this.eLbhX59K;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zDWsfFRp;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "OrchestrationFields(txnId=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ", responseCode=" + this.eLbhX59K + ", message=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Af.MY3jR.values().length];
            try {
                iArr[Af.MY3jR.SSE_SUMMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Af.MY3jR.CHECK_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Af.MY3jR.SSE_FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public AAnYcst(p771zf.XbU7b orchestrator, O0DWnU sseSessionController) {
        Intrinsics.checkNotNullParameter(orchestrator, "orchestrator");
        Intrinsics.checkNotNullParameter(sseSessionController, "sseSessionController");
        this.eszJ2B0a = orchestrator;
        this.aXYSYCVY = sseSessionController;
        this.osx7Pl0E = new Object();
        this.dUI84 = new ArrayDeque(201);
        this.oyaOvpOs = -1;
    }

    public static /* synthetic */ boolean bzHsCEa(AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst2, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        return aAnYcst.gOqrBax(aAnYcst2, i10);
    }

    public static /* synthetic */ void nyeBEo(AAnYcst aAnYcst, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        aAnYcst.eTQUrp(str, str2);
    }

    public static /* synthetic */ void rjljd6i(AAnYcst aAnYcst, List list, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst2, Af.MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aAnYcst2 = null;
        }
        if ((i10 & 4) != 0) {
            mY3jR = null;
        }
        aAnYcst.oZ7qYn(list, aAnYcst2, mY3jR);
    }

    public static final void rrOpSI(AAnYcst aAnYcst) {
        aAnYcst.gA0EO();
    }

    public final void aNB31q(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Bv3FS.eszJ2B0a.hOK23P5(this);
        if (this.eszJ2B0a.aXYSYCVY().osx7Pl0E()) {
            this.aXYSYCVY.eszJ2B0a("reset:" + reason);
        }
        ivfTYNl();
        this.oZ7qYn = 0L;
        this.rjljd6i = null;
        this.zPJpxWz = null;
        this.uTIfLNK0 = false;
        this.uYRSwDm = false;
        this.yxejkub = false;
        this.mTWLV = null;
        this.rJCQt16 = null;
        this.jAM6dcNA = null;
        this.rtsRj = false;
        this.eszJ2B0a.eLbhX59K();
        this.eLbhX59K = null;
        osx7Pl0E();
        H8UuVVi.eszJ2B0a.aXYSYCVY();
    }

    public final void aXYSYCVY(String str, String str2) {
        if (this.ivfTYNl) {
            String str3 = "[" + System.currentTimeMillis() + "][" + str + "] " + str2;
            synchronized (this.osx7Pl0E) {
                while (this.dUI84.size() >= 200) {
                    try {
                        this.dUI84.removeFirst();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.dUI84.addLast(str3);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final Long akPTh9t() {
        Long l10 = this.rjljd6i;
        Long l11 = this.zPJpxWz;
        if (l10 == null || l11 == null) {
            return null;
        }
        return Long.valueOf(l11.longValue() - l10.longValue());
    }

    public final void bsO5Vo() {
        if (this.oZ7qYn <= 0 || this.mTWLV != null) {
            return;
        }
        this.mTWLV = Long.valueOf(System.currentTimeMillis());
    }

    public final void c1pvtY() {
        UjGBKKw.mTWLV(this.eLbhX59K, 0L, 2, null);
        if (jAM6dcNA()) {
            U080F.uTIfLNK0(this.eLbhX59K, "common_pay_initiated", null, 4, null);
            Gyx10a.aXYSYCVY(this.eLbhX59K, "Debit API starting — resetting poll/SSE snapshot state for this attempt.");
            rjljd6i(this, qLLw0g(p771zf.AAnYcst.C2398AAnYcst.eszJ2B0a), null, null, 6, null);
        }
    }

    public final p771zf.N1vNRFSd ceTXybVl() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public final String d3penA() {
        if (this.uTIfLNK0) {
            return "SSE summary";
        }
        if (this.yxejkub) {
            return "check_status";
        }
        return this.uYRSwDm ? "Full" : "Terminal only";
    }

    public final void dUI84(boolean z10) {
        this.rtsRj = z10;
    }

    public final void eImdmIyv(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Bv3FS.eszJ2B0a.hOK23P5(this);
        U080F.q1ORKN(this.eLbhX59K, "debit_aborted", MapsKt.mapOf(TuplesKt.to("reason", reason)));
        Gyx10a.aXYSYCVY(this.eLbhX59K, "Payment stopped before finish (" + reason + ").");
        rjljd6i(this, qLLw0g(new zf.AAnYcst.RFQ3AA8(reason)), null, null, 6, null);
    }

    public final String eLbhX59K(String str, String str2, boolean z10) {
        String str3;
        if (str2 != null) {
            str3 = " (code " + str2 + ")";
        } else {
            str3 = null;
        }
        if (str3 == null) {
            str3 = "";
        }
        if (z10) {
            return str + " received" + str3 + " — orchestration will paint PPS (see PPS_RENDER).";
        }
        return str + " received" + str3 + " — holding PPS update (orchestration chose not to show yet).";
    }

    public final void eTQUrp(String str, String str2) {
        Object objM429constructorimpl;
        String string;
        aNB31q("pay_clicked");
        String str3 = (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() <= 0) ? null : string;
        this.eLbhX59K = str3;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(VI3TfJlk.zDWsfFRp()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        boolean zBooleanValue = ((Boolean) objM429constructorimpl).booleanValue();
        this.oZ7qYn = zBooleanValue ? System.currentTimeMillis() : 0L;
        U080F.uTIfLNK0(str3, "pay_clicked", null, 4, null);
        Gyx10a.aXYSYCVY(str3, "User tapped Pay — orchestration started.");
        rjljd6i(this, qLLw0g(new zf.AAnYcst.LNd998w(str3, zBooleanValue)), null, null, 6, null);
        UjGBKKw.aXYSYCVY(str3, VI3TfJlk.ivfTYNl(), 0L, str2, 4, null);
    }

    public final void egsKh(String reason, boolean z10) {
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        U080F.q1ORKN(this.eLbhX59K, "sse_transport_failed", MapsKt.mapOf(TuplesKt.to("reason", reason), TuplesKt.to("retryable", Boolean.valueOf(z10))));
        String str2 = this.eLbhX59K;
        if (z10) {
            str = "SSE transport error (retryable): " + reason;
        } else {
            str = "SSE transport failed: " + reason;
        }
        Gyx10a.aXYSYCVY(str2, str);
        rjljd6i(this, qLLw0g(new zf.AAnYcst.Lx1jI(reason, z10)), null, null, 6, null);
        if (z10) {
            return;
        }
        UjGBKKw.bsO5Vo(this.eLbhX59K, reason, null, 4, null);
    }

    public final void f4bPf(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(str, "SSE_FULL")) {
            if (this.rjljd6i == null) {
                this.rjljd6i = Long.valueOf(jCurrentTimeMillis);
            }
        } else if (Intrinsics.areEqual(str, "CHECK_STATUS") && this.zPJpxWz == null) {
            this.zPJpxWz = Long.valueOf(jCurrentTimeMillis);
        }
    }

    public final boolean fIz14cTt(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Af.MY3jR mY3jR) {
        C0093AAnYcst c0093AAnYcstUTIfLNK0 = uTIfLNK0(aAnYcst, mY3jR);
        if (c0093AAnYcstUTIfLNK0 == null) {
            return !this.eszJ2B0a.aXYSYCVY().osx7Pl0E();
        }
        List listQLLw0g = qLLw0g(mY3jR == Af.MY3jR.SSE_SUMMARY ? new zf.AAnYcst.JQAVH(c0093AAnYcstUTIfLNK0.zDWsfFRp(), c0093AAnYcstUTIfLNK0.eLbhX59K(), c0093AAnYcstUTIfLNK0.aXYSYCVY(), c0093AAnYcstUTIfLNK0.eszJ2B0a()) : new zf.AAnYcst.GU39Hcg(c0093AAnYcstUTIfLNK0.zDWsfFRp(), c0093AAnYcstUTIfLNK0.eLbhX59K(), mY3jR, c0093AAnYcstUTIfLNK0.aXYSYCVY(), c0093AAnYcstUTIfLNK0.eszJ2B0a()));
        List<p771zf.MY3jR> list = listQLLw0g;
        boolean z10 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (p771zf.MY3jR mY3jR2 : list) {
                if ((mY3jR2 instanceof zf.MY3jR.N1vNRFSd) || (mY3jR2 instanceof zf.MY3jR.LNd998w) || (mY3jR2 instanceof zf.MY3jR.RFQ3AA8)) {
                    z10 = true;
                    break;
                }
            }
        }
        myMyVU(mY3jR, c0093AAnYcstUTIfLNK0);
        oZ7qYn(listQLLw0g, aAnYcst, mY3jR);
        if (!z10 && aAnYcst != null) {
            String strZDWsfFRp = this.eLbhX59K;
            if (strZDWsfFRp == null) {
                strZDWsfFRp = c0093AAnYcstUTIfLNK0.zDWsfFRp();
            }
            Gyx10a.zDWsfFRp(strZDWsfFRp, mY3jR.name(), RFQ3AA8.eszJ2B0a[mY3jR.ordinal()] == 1 ? "SUMMARY_SUCCESS" : "FULL_PENDING", c0093AAnYcstUTIfLNK0.eLbhX59K(), c0093AAnYcstUTIfLNK0.aXYSYCVY(), null, false, 32, null);
        }
        htsFy("shouldRender? source=" + mY3jR + " → " + z10);
        return z10;
    }

    public final void fk0tr(int i10) {
        U080F.q1ORKN(this.eLbhX59K, "sse_auth_failure", MapsKt.mapOf(TuplesKt.to("statusCode", Integer.valueOf(i10))));
        Gyx10a.aXYSYCVY(this.eLbhX59K, "SSE subscribe auth failure (HTTP " + i10 + ") — prompting re-login.");
        SFMiYa sFMiYa = this.zDWsfFRp;
        if (sFMiYa != null) {
            sFMiYa.ivfTYNl(i10);
        }
        egsKh("sse_auth_" + i10, false);
    }

    public final void gA0EO() {
        rjljd6i(this, qLLw0g(zf.AAnYcst.W7Cnq5.eszJ2B0a), null, null, 6, null);
    }

    public final boolean gOqrBax(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, int i10) {
        this.oyaOvpOs = i10;
        return jNLC3lHE(aAnYcst, Af.MY3jR.CHECK_STATUS, "Check-status poll");
    }

    public final void hOK23P5(SFMiYa sFMiYa) {
        this.zDWsfFRp = sFMiYa;
    }

    public final void htsFy(String str) {
        aXYSYCVY("MT", str);
    }

    public final void ivfTYNl() {
        Handler handler = this.qLLw0g;
        Runnable runnable = this.q1ORKN;
        if (handler != null && runnable != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                handler.removeCallbacks(runnable);
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
        this.qLLw0g = null;
        this.q1ORKN = null;
    }

    public final boolean jAM6dcNA() {
        if (!VI3TfJlk.ivfTYNl()) {
            return false;
        }
        p771zf.N1vNRFSd n1vNRFSdAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        return n1vNRFSdAXYSYCVY.osx7Pl0E() && !n1vNRFSdAXYSYCVY.ivfTYNl();
    }

    public final boolean jNLC3lHE(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Af.MY3jR mY3jR, String str) {
        boolean zFIz14cTt = fIz14cTt(aAnYcst, mY3jR);
        String seqNo = this.eLbhX59K;
        if (seqNo == null) {
            seqNo = aAnYcst != null ? aAnYcst.getSeqNo() : null;
        }
        Gyx10a.aXYSYCVY(seqNo, eLbhX59K(str, aAnYcst != null ? aAnYcst.getResponse() : null, zFIz14cTt));
        sgXstV(aAnYcst, mY3jR, zFIz14cTt);
        return zFIz14cTt;
    }

    public final void jdF33N() {
        U080F.uTIfLNK0(this.eLbhX59K, "polling_timeout", null, 4, null);
        Gyx10a.aXYSYCVY(this.eLbhX59K, "First check_status response timed out (~10s).");
        rjljd6i(this, qLLw0g(zf.AAnYcst.XbU7b.eszJ2B0a), null, null, 6, null);
    }

    public final boolean kOOHmYh(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        return jNLC3lHE(aAnYcst, Af.MY3jR.SSE_FULL, "SSE full screen");
    }

    public final void m7KrVcu(int i10) {
        ivfTYNl();
        if (i10 <= 0) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Handler handler = new Handler(Looper.getMainLooper());
            Runnable runnable = new Runnable() { // from class: Jf.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.rrOpSI(this.njNibPNp);
                }
            };
            this.qLLw0g = handler;
            this.q1ORKN = runnable;
            Result.m429constructorimpl(Boolean.valueOf(handler.postDelayed(runnable, ((long) i10) * 1000)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void mK94T(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        eImdmIyv(reason);
    }

    public final boolean mTWLV() {
        return this.aXYSYCVY != Jf.RFQ3AA8.eszJ2B0a;
    }

    public final void myMyVU(Af.MY3jR mY3jR, C0093AAnYcst c0093AAnYcst) {
        String strZPJpxWz = zPJpxWz();
        if (strZPJpxWz == null) {
            strZPJpxWz = c0093AAnYcst.zDWsfFRp();
        }
        int i10 = RFQ3AA8.eszJ2B0a[mY3jR.ordinal()];
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            UjGBKKw.oyaOvpOs(strZPJpxWz);
        } else if (AfGFIA.jdF33N.eszJ2B0a(c0093AAnYcst.eLbhX59K())) {
            Integer numValueOf = Integer.valueOf(this.oyaOvpOs);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            UjGBKKw.uTIfLNK0(strZPJpxWz, c0093AAnYcst.eLbhX59K(), numValueOf);
            this.oyaOvpOs = -1;
        }
    }

    public final Long n84TFkA9(String str) {
        if (Intrinsics.areEqual(str, "SSE_FULL")) {
            return this.rjljd6i;
        }
        if (Intrinsics.areEqual(str, "CHECK_STATUS")) {
            return this.zPJpxWz;
        }
        return null;
    }

    public final void oZ7qYn(List list, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Af.MY3jR mY3jR) {
        Long l10;
        Long lZDWsfFRp;
        oqgjooY(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            p771zf.MY3jR mY3jR2 = (p771zf.MY3jR) it2.next();
            if (mY3jR2 instanceof zf.MY3jR.N1vNRFSd) {
                bsO5Vo();
                p771zf.N1vNRFSd n1vNRFSdAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
                Af.MY3jR mY3jRYxejkub = n1vNRFSdAXYSYCVY.yxejkub();
                if (mY3jRYxejkub == null) {
                    mY3jRYxejkub = mY3jR == null ? Af.MY3jR.CHECK_STATUS : mY3jR;
                }
                String strELbhX59K = this.eLbhX59K;
                if (strELbhX59K == null) {
                    strELbhX59K = n1vNRFSdAXYSYCVY.eLbhX59K();
                }
                U080F.dUI84(strELbhX59K, "render_terminal_final", MapsKt.mapOf(TuplesKt.to("status", n1vNRFSdAXYSYCVY.mTWLV()), TuplesKt.to("source", mY3jRYxejkub.name())));
                if (aAnYcst != null) {
                    String strELbhX59K2 = this.eLbhX59K;
                    if (strELbhX59K2 == null) {
                        strELbhX59K2 = n1vNRFSdAXYSYCVY.eLbhX59K();
                    }
                    String str = strELbhX59K2;
                    String strName = mY3jRYxejkub.name();
                    String strMTWLV = n1vNRFSdAXYSYCVY.mTWLV();
                    if (strMTWLV == null) {
                        strMTWLV = uYRSwDm(aAnYcst);
                    }
                    Gyx10a.zDWsfFRp(str, strName, "TERMINAL_FINAL", strMTWLV, aAnYcst.getResponse(), null, false, 96, null);
                    SFMiYa sFMiYa = this.zDWsfFRp;
                    if (sFMiYa != null) {
                        sFMiYa.rjljd6i(LksRT6.eszJ2B0a.eszJ2B0a(aAnYcst, "TERMINAL_FINAL"), mY3jRYxejkub);
                    }
                }
            } else if (mY3jR2 instanceof zf.MY3jR.LNd998w) {
                bsO5Vo();
                this.uTIfLNK0 = true;
                zf.MY3jR.LNd998w lNd998w = (zf.MY3jR.LNd998w) mY3jR2;
                U080F.dUI84(this.eLbhX59K, "render_sse_summary_success", MapsKt.mapOf(TuplesKt.to("start_animation", Boolean.valueOf(lNd998w.eszJ2B0a()))));
                if (aAnYcst != null && mY3jR != Af.MY3jR.CHECK_STATUS) {
                    String strELbhX59K3 = this.eLbhX59K;
                    if (strELbhX59K3 == null) {
                        strELbhX59K3 = this.eszJ2B0a.aXYSYCVY().eLbhX59K();
                    }
                    Gyx10a.zDWsfFRp(strELbhX59K3, "SSE_SUMMARY", "SUMMARY_SUCCESS", uYRSwDm(aAnYcst), aAnYcst.getResponse(), Boolean.valueOf(lNd998w.eszJ2B0a()), false, 64, null);
                    SFMiYa sFMiYa2 = this.zDWsfFRp;
                    if (sFMiYa2 != null) {
                        sFMiYa2.zDWsfFRp(LksRT6.eszJ2B0a.eszJ2B0a(aAnYcst, "SUMMARY_SUCCESS"), lNd998w.eszJ2B0a(), Af.MY3jR.SSE_SUMMARY);
                    }
                }
            } else if (mY3jR2 instanceof zf.MY3jR.RFQ3AA8) {
                bsO5Vo();
                Af.MY3jR mY3jR3 = mY3jR == null ? Af.MY3jR.SSE_FULL : mY3jR;
                if (mY3jR3 == Af.MY3jR.CHECK_STATUS) {
                    this.yxejkub = true;
                } else {
                    this.uYRSwDm = true;
                }
                String strELbhX59K4 = this.eLbhX59K;
                if (strELbhX59K4 == null) {
                    strELbhX59K4 = this.eszJ2B0a.aXYSYCVY().eLbhX59K();
                }
                U080F.dUI84(strELbhX59K4, "render_sse_full_pending", MapsKt.mapOf(TuplesKt.to("source", mY3jR3.name())));
                if (aAnYcst != null) {
                    String strELbhX59K5 = this.eLbhX59K;
                    if (strELbhX59K5 == null) {
                        strELbhX59K5 = this.eszJ2B0a.aXYSYCVY().eLbhX59K();
                    }
                    Gyx10a.zDWsfFRp(strELbhX59K5, mY3jR3.name(), "FULL_PENDING", uYRSwDm(aAnYcst), aAnYcst.getResponse(), null, false, 96, null);
                    SFMiYa sFMiYa3 = this.zDWsfFRp;
                    if (sFMiYa3 != null) {
                        sFMiYa3.eszJ2B0a(LksRT6.eszJ2B0a.eszJ2B0a(aAnYcst, "FULL_PENDING"), mY3jR3);
                    }
                }
            } else if (mY3jR2 instanceof zf.MY3jR.JQAVH) {
                zf.MY3jR.JQAVH jqavh = (zf.MY3jR.JQAVH) mY3jR2;
                String strAXYSYCVY = jqavh.aXYSYCVY();
                if (strAXYSYCVY == null) {
                    strAXYSYCVY = this.eLbhX59K;
                }
                U080F.dUI84(strAXYSYCVY, "start_polling", MapsKt.mapOf(TuplesKt.to("reason", jqavh.eszJ2B0a())));
                U080F.mTWLV(strAXYSYCVY, "polling_started", MapsKt.mapOf(TuplesKt.to("allowed", Boolean.TRUE), TuplesKt.to("reason", jqavh.eszJ2B0a())));
                Gyx10a.aXYSYCVY(strAXYSYCVY, "Orchestration starting check-status polling (" + jqavh.eszJ2B0a() + ").");
                UjGBKKw.rJCQt16(strAXYSYCVY);
                SFMiYa sFMiYa4 = this.zDWsfFRp;
                if (sFMiYa4 != null) {
                    sFMiYa4.dUI84(jqavh.eszJ2B0a(), strAXYSYCVY);
                }
            } else if (mY3jR2 instanceof zf.MY3jR.Lx1jI) {
                zf.MY3jR.Lx1jI lx1jI = (zf.MY3jR.Lx1jI) mY3jR2;
                String strEszJ2B0a = lx1jI.eszJ2B0a();
                if (strEszJ2B0a == null) {
                    strEszJ2B0a = this.eLbhX59K;
                }
                this.eLbhX59K = strEszJ2B0a;
                U080F.oZ7qYn(strEszJ2B0a, "start_sse", null, 4, null);
                Gyx10a.aXYSYCVY(this.eLbhX59K, "Opening SSE stream for this payment.");
                htsFy("SseTxnSessionController.startSession(txnId=" + lx1jI.eszJ2B0a() + ")");
                Bv3FS.eszJ2B0a.d3penA(this);
                this.aXYSYCVY.aXYSYCVY(lx1jI.eszJ2B0a());
            } else if (mY3jR2 instanceof zf.MY3jR.VVpVRy) {
                zf.MY3jR.VVpVRy vVpVRy = (zf.MY3jR.VVpVRy) mY3jR2;
                String strAXYSYCVY2 = vVpVRy.aXYSYCVY();
                if (strAXYSYCVY2 == null) {
                    strAXYSYCVY2 = this.eLbhX59K;
                }
                U080F.dUI84(strAXYSYCVY2, "stop_sse", MapsKt.mapOf(TuplesKt.to("reason", vVpVRy.eszJ2B0a())));
                String strAXYSYCVY3 = vVpVRy.aXYSYCVY();
                if (strAXYSYCVY3 == null) {
                    strAXYSYCVY3 = this.eLbhX59K;
                }
                Gyx10a.aXYSYCVY(strAXYSYCVY3, "Closing SSE stream (" + vVpVRy.eszJ2B0a() + ").");
                htsFy("SseTxnSessionController.stopSession(" + vVpVRy.eszJ2B0a() + ", txnId=" + vVpVRy.aXYSYCVY() + ")");
                Bv3FS.eszJ2B0a.hOK23P5(this);
                this.aXYSYCVY.eszJ2B0a(vVpVRy.eszJ2B0a());
            } else if (mY3jR2 instanceof zf.MY3jR.HicDZW) {
                zf.MY3jR.HicDZW hicDZW = (zf.MY3jR.HicDZW) mY3jR2;
                String strEszJ2B0a2 = hicDZW.eszJ2B0a();
                if (strEszJ2B0a2 == null) {
                    strEszJ2B0a2 = this.eLbhX59K;
                }
                U080F.oZ7qYn(strEszJ2B0a2, "show_polling_timer", null, 4, null);
                SFMiYa sFMiYa5 = this.zDWsfFRp;
                if (sFMiYa5 != null) {
                    sFMiYa5.eLbhX59K(hicDZW.eszJ2B0a());
                }
            } else if (mY3jR2 instanceof p771zf.MY3jR.C2399MY3jR) {
                p771zf.MY3jR.C2399MY3jR c2399MY3jR = (p771zf.MY3jR.C2399MY3jR) mY3jR2;
                String strEszJ2B0a3 = c2399MY3jR.eszJ2B0a();
                if (strEszJ2B0a3 == null) {
                    strEszJ2B0a3 = this.eLbhX59K;
                }
                U080F.oZ7qYn(strEszJ2B0a3, "cancel_polling_timer", null, 4, null);
                SFMiYa sFMiYa6 = this.zDWsfFRp;
                if (sFMiYa6 != null) {
                    sFMiYa6.osx7Pl0E(c2399MY3jR.eszJ2B0a());
                }
            } else if (mY3jR2 instanceof zf.MY3jR.Bv3FS) {
                zf.MY3jR.Bv3FS bv3FS = (zf.MY3jR.Bv3FS) mY3jR2;
                String strAXYSYCVY4 = bv3FS.aXYSYCVY();
                if (strAXYSYCVY4 == null) {
                    strAXYSYCVY4 = this.eLbhX59K;
                }
                U080F.dUI84(strAXYSYCVY4, "stop_polling", MapsKt.mapOf(TuplesKt.to("reason", bv3FS.eszJ2B0a())));
                Bv3FS.eszJ2B0a.hOK23P5(this);
                SFMiYa sFMiYa7 = this.zDWsfFRp;
                if (sFMiYa7 != null) {
                    sFMiYa7.aXYSYCVY(bv3FS.eszJ2B0a(), bv3FS.aXYSYCVY());
                }
            } else if (mY3jR2 instanceof zf.MY3jR.GU39Hcg) {
                zf.MY3jR.GU39Hcg gU39Hcg = (zf.MY3jR.GU39Hcg) mY3jR2;
                String strELbhX59K6 = gU39Hcg.eLbhX59K();
                if (strELbhX59K6 == null) {
                    strELbhX59K6 = this.eLbhX59K;
                }
                U080F.dUI84(strELbhX59K6, "show_error", MapsKt.mapOf(TuplesKt.to("code", gU39Hcg.eszJ2B0a()), TuplesKt.to("message", gU39Hcg.aXYSYCVY())));
                SFMiYa sFMiYa8 = this.zDWsfFRp;
                if (sFMiYa8 != null) {
                    sFMiYa8.oZ7qYn(gU39Hcg.eszJ2B0a(), gU39Hcg.aXYSYCVY(), gU39Hcg.eLbhX59K());
                }
            } else if (mY3jR2 instanceof zf.MY3jR.XbU7b) {
                if (this.oZ7qYn > 0) {
                    f4bPf(((zf.MY3jR.XbU7b) mY3jR2).aXYSYCVY().name());
                }
                zf.MY3jR.XbU7b xbU7b = (zf.MY3jR.XbU7b) mY3jR2;
                String strEszJ2B0a4 = xbU7b.eszJ2B0a();
                if (strEszJ2B0a4 == null) {
                    strEszJ2B0a4 = this.eLbhX59K;
                }
                U080F.dUI84(strEszJ2B0a4, "shadow_lane_continue", MapsKt.mapOf(TuplesKt.to("winner", xbU7b.aXYSYCVY().name()), TuplesKt.to("winner_lane_offset_ms", oyaOvpOs(n84TFkA9(xbU7b.aXYSYCVY().name())))));
                String strEszJ2B0a5 = xbU7b.eszJ2B0a();
                if (strEszJ2B0a5 == null) {
                    strEszJ2B0a5 = this.eLbhX59K;
                }
                Gyx10a.aXYSYCVY(strEszJ2B0a5, "Benchmark: terminal from " + xbU7b.aXYSYCVY().name() + "; keeping loser lane alive.");
                m7KrVcu(VI3TfJlk.rjljd6i());
            } else if (mY3jR2 instanceof zf.MY3jR.W7Cnq5) {
                ivfTYNl();
                zf.MY3jR.W7Cnq5 w7Cnq5 = (zf.MY3jR.W7Cnq5) mY3jR2;
                if (w7Cnq5.eszJ2B0a() != null && this.oZ7qYn > 0) {
                    Af.MY3jR mY3jREszJ2B0a = w7Cnq5.eszJ2B0a();
                    f4bPf(mY3jREszJ2B0a != null ? mY3jREszJ2B0a.name() : null);
                }
                Af.MY3jR mY3jREszJ2B0a2 = w7Cnq5.eszJ2B0a();
                String strName2 = mY3jREszJ2B0a2 != null ? mY3jREszJ2B0a2.name() : null;
                String strELbhX59K7 = w7Cnq5.eLbhX59K();
                if (strELbhX59K7 == null) {
                    strELbhX59K7 = this.eLbhX59K;
                }
                Af.MY3jR mY3jRZDWsfFRp = w7Cnq5.zDWsfFRp();
                UvR31Td uvR31TdZDWsfFRp = zDWsfFRp(strELbhX59K7, mY3jRZDWsfFRp != null ? mY3jRZDWsfFRp.name() : null, strName2);
                if (Intrinsics.areEqual(strName2, "SSE_FULL")) {
                    lZDWsfFRp = uvR31TdZDWsfFRp.osx7Pl0E();
                } else {
                    if (Intrinsics.areEqual(strName2, "CHECK_STATUS")) {
                        lZDWsfFRp = uvR31TdZDWsfFRp.zDWsfFRp();
                    } else {
                        l10 = null;
                    }
                    U080F.eszJ2B0a.yxejkub(uvR31TdZDWsfFRp.rjljd6i(), uvR31TdZDWsfFRp.qLLw0g(), strName2, w7Cnq5.aXYSYCVY(), uvR31TdZDWsfFRp.zPJpxWz(), l10, uvR31TdZDWsfFRp.osx7Pl0E(), uvR31TdZDWsfFRp.zDWsfFRp(), uvR31TdZDWsfFRp.eszJ2B0a(), uvR31TdZDWsfFRp.eLbhX59K(), uvR31TdZDWsfFRp.ivfTYNl(), uvR31TdZDWsfFRp.aXYSYCVY(), uvR31TdZDWsfFRp.dUI84(), uvR31TdZDWsfFRp.oZ7qYn());
                    this.oZ7qYn = 0L;
                    this.rjljd6i = null;
                    this.zPJpxWz = null;
                    this.mTWLV = null;
                    this.rJCQt16 = null;
                    this.jAM6dcNA = null;
                }
                l10 = lZDWsfFRp;
                U080F.eszJ2B0a.yxejkub(uvR31TdZDWsfFRp.rjljd6i(), uvR31TdZDWsfFRp.qLLw0g(), strName2, w7Cnq5.aXYSYCVY(), uvR31TdZDWsfFRp.zPJpxWz(), l10, uvR31TdZDWsfFRp.osx7Pl0E(), uvR31TdZDWsfFRp.zDWsfFRp(), uvR31TdZDWsfFRp.eszJ2B0a(), uvR31TdZDWsfFRp.eLbhX59K(), uvR31TdZDWsfFRp.ivfTYNl(), uvR31TdZDWsfFRp.aXYSYCVY(), uvR31TdZDWsfFRp.dUI84(), uvR31TdZDWsfFRp.oZ7qYn());
                this.oZ7qYn = 0L;
                this.rjljd6i = null;
                this.zPJpxWz = null;
                this.mTWLV = null;
                this.rJCQt16 = null;
                this.jAM6dcNA = null;
            } else if (mY3jR2 instanceof zf.MY3jR.AAnYcst) {
                zf.MY3jR.AAnYcst aAnYcst2 = (zf.MY3jR.AAnYcst) mY3jR2;
                String strAXYSYCVY5 = aAnYcst2.aXYSYCVY();
                if (strAXYSYCVY5 == null) {
                    strAXYSYCVY5 = this.eLbhX59K;
                }
                U080F.dUI84(strAXYSYCVY5, "ignore", MapsKt.mapOf(TuplesKt.to("reason", aAnYcst2.eszJ2B0a())));
            }
        }
    }

    public final void oqgjooY(List list) {
        if (list.isEmpty()) {
            return;
        }
        aXYSYCVY("KMM→MT", CollectionsKt.joinToString$default(list, null, "effects: [", "]", 0, null, null, 57, null));
    }

    public final void osx7Pl0E() {
        synchronized (this.osx7Pl0E) {
            this.dUI84.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Long oyaOvpOs(Long l10) {
        Long l11;
        if (l10 == null || (l11 = this.mTWLV) == null) {
            return null;
        }
        return Long.valueOf(RangesKt.coerceAtLeast(l10.longValue() - l11.longValue(), 0L));
    }

    public final void q1ORKN(Context context, String txnId, AXWzg4r params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (VI3TfJlk.ivfTYNl()) {
            Bv3FS.eszJ2B0a.z3luKc(context, txnId, params);
        }
    }

    public final List qLLw0g(p771zf.AAnYcst aAnYcst) {
        htsFy("→ KMM dispatch: " + aAnYcst);
        return this.eszJ2B0a.eszJ2B0a(aAnYcst);
    }

    public final boolean rJCQt16() {
        return this.eszJ2B0a.aXYSYCVY().q1ORKN();
    }

    public final boolean rtsRj() {
        return this.eszJ2B0a.aXYSYCVY().uYRSwDm();
    }

    public final void sMxPLer(String str) {
        U080F.q1ORKN(this.eLbhX59K, "common_pay_ack", MapsKt.mapOf(TuplesKt.to("rc", str)));
        Gyx10a.aXYSYCVY(this.eLbhX59K, "Debit API responded with code " + (str == null ? SDKConstants.UNKNOWN : str) + " (payment may still be pending).");
        rjljd6i(this, qLLw0g(new zf.AAnYcst.MY3jR(str)), null, null, 6, null);
    }

    public final void sVizei() {
        String string;
        if (VI3TfJlk.ivfTYNl()) {
            p771zf.N1vNRFSd n1vNRFSdAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            if (!n1vNRFSdAXYSYCVY.osx7Pl0E() || n1vNRFSdAXYSYCVY.ivfTYNl() || n1vNRFSdAXYSYCVY.uYRSwDm()) {
                Gyx10a.aXYSYCVY(this.eLbhX59K, "Skip SSE restart after auth — orchestration session not eligible.");
                return;
            }
            String str = this.eLbhX59K;
            if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                Gyx10a.eszJ2B0a("Skip SSE restart after auth — transaction id is missing.");
                return;
            }
            U080F.uTIfLNK0(string, "sse_restart_after_auth", null, 4, null);
            Gyx10a.aXYSYCVY(string, "Re-opening SSE stream after successful re-login.");
            Bv3FS.eszJ2B0a.d3penA(this);
            this.aXYSYCVY.aXYSYCVY(string);
        }
    }

    public final void sgXstV(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Af.MY3jR mY3jR, boolean z10) {
        String str;
        String seqNo = this.eLbhX59K;
        if (seqNo != null) {
            str = seqNo;
        } else if (aAnYcst != null) {
            seqNo = aAnYcst.getSeqNo();
            str = seqNo;
        } else {
            str = null;
        }
        U080F.ivfTYNl(str, mY3jR, uYRSwDm(aAnYcst), aAnYcst != null ? aAnYcst.getResponse() : null, z10, rtsRj(), yiLiUsMh(), (128 & 128) != 0 ? null : null);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:109:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:111:0x0101  */
    /* JADX WARN: Code duplicated, block: B:116:0x010f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0028  */
    /* JADX WARN: Code duplicated, block: B:24:0x0035  */
    /* JADX WARN: Code duplicated, block: B:26:0x0038  */
    /* JADX WARN: Code duplicated, block: B:32:0x0047  */
    /* JADX WARN: Code duplicated, block: B:34:0x004a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0059  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:81:0x00bb  */
    public final C0093AAnYcst uTIfLNK0(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Af.MY3jR mY3jR) {
        String str;
        String status;
        String response;
        String message;
        String message2;
        List<net.one97.paytm.pluginupi.common.model.transaction.RNKsLmd> messageList;
        net.one97.paytm.pluginupi.common.model.transaction.RNKsLmd rNKsLmd;
        String message3;
        String str2 = null;
        if (aAnYcst == null) {
            return null;
        }
        Object mobileAppData = aAnYcst.getMobileAppData();
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        CWlPQz9u.MY3jR details = cWlPQz9u != null ? cWlPQz9u.getDetails() : null;
        String seqNo = aAnYcst.getSeqNo();
        if (seqNo == null) {
            seqNo = aAnYcst.getUpiTranlogId();
            if (seqNo != null || StringsKt.isBlank(seqNo)) {
                seqNo = null;
            }
            if (seqNo == null) {
                if (details != null || (seqNo = details.getTxnId()) == null || StringsKt.isBlank(seqNo)) {
                    seqNo = null;
                }
                if (seqNo == null) {
                    if (details != null || (seqNo = details.getRequestId()) == null || StringsKt.isBlank(seqNo)) {
                        seqNo = null;
                    }
                    if (seqNo == null && (mY3jR != Af.MY3jR.SSE_SUMMARY || (str = this.eLbhX59K) == null || (seqNo = StringsKt.trim((CharSequence) str).toString()) == null || seqNo.length() <= 0)) {
                        seqNo = null;
                    }
                }
            }
        } else {
            if (StringsKt.isBlank(seqNo)) {
                seqNo = null;
            }
            if (seqNo == null) {
                seqNo = aAnYcst.getUpiTranlogId();
                if (seqNo != null) {
                    seqNo = null;
                } else {
                    seqNo = null;
                }
                if (seqNo == null) {
                    if (details != null) {
                        seqNo = null;
                    } else {
                        seqNo = null;
                    }
                    if (seqNo == null) {
                        if (details != null) {
                            seqNo = null;
                        } else {
                            seqNo = null;
                        }
                        if (seqNo == null) {
                            seqNo = null;
                        }
                    }
                }
            }
        }
        if (details == null || (status = details.getStatus()) == null || StringsKt.isBlank(status)) {
            status = null;
        }
        if (seqNo == null || StringsKt.isBlank(seqNo) || status == null || StringsKt.isBlank(status)) {
            return null;
        }
        if (details == null || (response = details.getmRc()) == null) {
            if (details != null || (response = details.getRc()) == null || StringsKt.isBlank(response)) {
                response = null;
            }
            if (response == null && ((response = aAnYcst.getResponse()) == null || StringsKt.isBlank(response))) {
                response = null;
            }
        } else {
            if (StringsKt.isBlank(response)) {
                response = null;
            }
            if (response == null) {
                if (details != null) {
                    response = null;
                } else {
                    response = null;
                }
                if (response == null) {
                    response = null;
                }
            }
        }
        if (details == null || (messageList = details.getMessageList()) == null || (rNKsLmd = (net.one97.paytm.pluginupi.common.model.transaction.RNKsLmd) CollectionsKt.firstOrNull((List) messageList)) == null || (message3 = rNKsLmd.getMessage()) == null) {
            if (details != null || (message = details.getMessage()) == null || StringsKt.isBlank(message)) {
                message = null;
            }
            if (message == null) {
                message2 = aAnYcst.getMessage();
                if (message2 != null && !StringsKt.isBlank(message2)) {
                    str2 = message2;
                }
            } else {
                str2 = message;
            }
        } else {
            if (StringsKt.isBlank(message3)) {
                message3 = null;
            }
            if (message3 == null) {
                if (details != null) {
                    message = null;
                } else {
                    message = null;
                }
                if (message == null) {
                    message2 = aAnYcst.getMessage();
                    if (message2 != null) {
                        str2 = message2;
                    }
                } else {
                    str2 = message;
                }
            } else {
                str2 = message3;
            }
        }
        return new C0093AAnYcst(seqNo, status, response, str2);
    }

    public final String uYRSwDm(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        String status;
        Object mobileAppData = aAnYcst != null ? aAnYcst.getMobileAppData() : null;
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        CWlPQz9u.MY3jR details = cWlPQz9u != null ? cWlPQz9u.getDetails() : null;
        if (details == null || (status = details.getStatus()) == null || StringsKt.isBlank(status)) {
            return null;
        }
        return status;
    }

    public final boolean wZvYQ(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        if (!this.rtsRj) {
            return jNLC3lHE(aAnYcst, Af.MY3jR.SSE_SUMMARY, "SSE summary");
        }
        String seqNo = this.eLbhX59K;
        if (seqNo == null) {
            seqNo = aAnYcst != null ? aAnYcst.getSeqNo() : null;
        }
        Gyx10a.aXYSYCVY(seqNo, "SSE summary suppressed (international or convenience-fee txn) — waiting for FULL or check_status.");
        sgXstV(aAnYcst, Af.MY3jR.SSE_SUMMARY, false);
        return false;
    }

    public final void wtGiK9b(String str) {
        U080F.q1ORKN(this.eLbhX59K, "polling_error", MapsKt.mapOf(TuplesKt.to("code", str)));
        rjljd6i(this, qLLw0g(new zf.AAnYcst.N1vNRFSd(str)), null, null, 6, null);
    }

    public final void ydGaB1bU(boolean z10, String str) {
        if (this.oZ7qYn <= 0) {
            return;
        }
        this.rJCQt16 = Boolean.valueOf(z10);
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        this.jAM6dcNA = str;
    }

    public final boolean yiLiUsMh() {
        p771zf.N1vNRFSd n1vNRFSdAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        if (!n1vNRFSdAXYSYCVY.osx7Pl0E()) {
            return true;
        }
        if (n1vNRFSdAXYSYCVY.ivfTYNl()) {
            return false;
        }
        if (n1vNRFSdAXYSYCVY.q1ORKN()) {
            return true;
        }
        if (n1vNRFSdAXYSYCVY.uYRSwDm()) {
            return false;
        }
        return n1vNRFSdAXYSYCVY.zPJpxWz();
    }

    public final Long yxejkub() {
        Long l10 = this.mTWLV;
        if (l10 == null) {
            return null;
        }
        long jLongValue = l10.longValue();
        long j10 = this.oZ7qYn;
        if (j10 <= 0) {
            return null;
        }
        return Long.valueOf(RangesKt.coerceAtLeast(jLongValue - j10, 0L));
    }

    public final void z3luKc() {
        U080F.uTIfLNK0(this.eLbhX59K, "sse_received", null, 4, null);
        Gyx10a.aXYSYCVY(this.eLbhX59K, "SSE connection is live — waiting for summary and full updates from server.");
        rjljd6i(this, qLLw0g(zf.AAnYcst.HicDZW.eszJ2B0a), null, null, 6, null);
    }

    public final UvR31Td zDWsfFRp(String str, String str2, String str3) {
        Long l10;
        Long l11 = this.rjljd6i;
        Long lOyaOvpOs = l11 != null ? oyaOvpOs(Long.valueOf(l11.longValue())) : null;
        Long l12 = this.zPJpxWz;
        Long lOyaOvpOs2 = l12 != null ? oyaOvpOs(Long.valueOf(l12.longValue())) : null;
        Long lAkPTh9t = akPTh9t();
        if (Intrinsics.areEqual(str2, "SSE_FULL")) {
            l10 = lOyaOvpOs;
        } else {
            l10 = Intrinsics.areEqual(str2, "CHECK_STATUS") ? lOyaOvpOs2 : null;
        }
        return new UvR31Td(str, str2, l10, lOyaOvpOs, lOyaOvpOs2, lAkPTh9t, str3 == null, d3penA(), yxejkub(), this.uTIfLNK0 ? l10 : null, this.rJCQt16, this.jAM6dcNA);
    }

    public final String zPJpxWz() {
        String string;
        String string2;
        String str = this.eLbhX59K;
        if (str != null && (string2 = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        String strELbhX59K = this.eszJ2B0a.aXYSYCVY().eLbhX59K();
        if (strELbhX59K == null || (string = StringsKt.trim((CharSequence) strELbhX59K).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public /* synthetic */ AAnYcst(p771zf.XbU7b xbU7b, O0DWnU o0DWnU, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new p771zf.XbU7b(null, 1, 0 == true ? 1 : 0) : xbU7b, (i10 & 2) != 0 ? Jf.RFQ3AA8.eszJ2B0a : o0DWnU);
    }
}
