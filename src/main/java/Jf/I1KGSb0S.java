package Jf;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class I1KGSb0S {
    public static Boolean eLbhX59K;
    public static final I1KGSb0S eszJ2B0a = new I1KGSb0S();
    public static final Gson aXYSYCVY = new Gson();
    public static final AtomicInteger zDWsfFRp = new AtomicInteger(0);
    public static final int ivfTYNl = 8;

    public static final boolean aXYSYCVY() {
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

    public static final void eLbhX59K(String txnId, String action, String category, boolean z10, Map labels, String str, String str2, String str3, String str4, Long l10) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(labels, "labels");
        if (aXYSYCVY()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lValueOf = null;
            if (l10 != null) {
                long jLongValue = l10.longValue();
                if (jLongValue > 0) {
                    lValueOf = Long.valueOf(RangesKt.coerceAtLeast(jCurrentTimeMillis - jLongValue, 0L));
                }
            }
            Long l11 = lValueOf;
            I1KGSb0S i1KGSb0S = eszJ2B0a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(labels.size()));
            for (Map.Entry entry : labels.entrySet()) {
                linkedHashMap.put(String.valueOf(((Number) entry.getKey()).intValue()), entry.getValue());
            }
            i1KGSb0S.eszJ2B0a(new MY3jR(0, 0L, txnId, action, category, z10, linkedHashMap, str, str2, str3, str4, l10, l11, 3, null));
        }
    }

    public static final File ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "pps_sse_pulse_trace.jsonl");
    }

    public static /* synthetic */ void zDWsfFRp(String str, String str2, String str3, boolean z10, Map map, String str4, String str5, String str6, String str7, Long l10, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            str4 = null;
        }
        if ((i10 & 64) != 0) {
            str5 = null;
        }
        if ((i10 & 128) != 0) {
            str6 = null;
        }
        if ((i10 & 256) != 0) {
            str7 = null;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            l10 = null;
        }
        eLbhX59K(str, str2, str3, z10, map, str4, str5, str6, str7, l10);
    }

    public final void eszJ2B0a(MY3jR mY3jR) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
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
        MY3jR mY3jRAXYSYCVY = MY3jR.aXYSYCVY(mY3jR, zDWsfFRp.incrementAndGet(), System.currentTimeMillis(), null, null, null, false, null, null, null, null, null, null, null, 8188, null);
        String json = aXYSYCVY.toJson(mY3jRAXYSYCVY);
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(ivfTYNl(context), true));
            try {
                bufferedWriter.write(json);
                bufferedWriter.newLine();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
                mY3jRAXYSYCVY.eLbhX59K();
                mY3jRAXYSYCVY.osx7Pl0E();
                mY3jRAXYSYCVY.ivfTYNl();
                Objects.toString(mY3jRAXYSYCVY.zDWsfFRp());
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final long aXYSYCVY;
        public final Map dUI84;
        public final String eLbhX59K;
        public final int eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final boolean osx7Pl0E;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rjljd6i;
        public final Long uTIfLNK0;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public MY3jR(int i10, long j10, String txnId, String action, String category, boolean z10, Map labels, String str, String str2, String str3, String str4, Long l10, Long l11) {
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
            this.eLbhX59K = txnId;
            this.zDWsfFRp = action;
            this.ivfTYNl = category;
            this.osx7Pl0E = z10;
            this.dUI84 = labels;
            this.oZ7qYn = str;
            this.rjljd6i = str2;
            this.zPJpxWz = str3;
            this.qLLw0g = str4;
            this.q1ORKN = l10;
            this.uTIfLNK0 = l11;
        }

        public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, int i10, long j10, String str, String str2, String str3, boolean z10, Map map, String str4, String str5, String str6, String str7, Long l10, Long l11, int i11, Object obj) {
            return mY3jR.eszJ2B0a((i11 & 1) != 0 ? mY3jR.eszJ2B0a : i10, (i11 & 2) != 0 ? mY3jR.aXYSYCVY : j10, (i11 & 4) != 0 ? mY3jR.eLbhX59K : str, (i11 & 8) != 0 ? mY3jR.zDWsfFRp : str2, (i11 & 16) != 0 ? mY3jR.ivfTYNl : str3, (i11 & 32) != 0 ? mY3jR.osx7Pl0E : z10, (i11 & 64) != 0 ? mY3jR.dUI84 : map, (i11 & 128) != 0 ? mY3jR.oZ7qYn : str4, (i11 & 256) != 0 ? mY3jR.rjljd6i : str5, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mY3jR.zPJpxWz : str6, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mY3jR.qLLw0g : str7, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mY3jR.q1ORKN : l10, (i11 & 4096) != 0 ? mY3jR.uTIfLNK0 : l11);
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && this.osx7Pl0E == mY3jR.osx7Pl0E && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, mY3jR.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, mY3jR.uTIfLNK0);
        }

        public final MY3jR eszJ2B0a(int i10, long j10, String txnId, String action, String category, boolean z10, Map labels, String str, String str2, String str3, String str4, Long l10, Long l11) {
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(labels, "labels");
            return new MY3jR(i10, j10, txnId, action, category, z10, labels, str, str2, str3, str4, l10, l11);
        }

        public int hashCode() {
            int iHashCode = ((((((((((((Integer.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31;
            String str = this.oZ7qYn;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.rjljd6i;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.zPJpxWz;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.qLLw0g;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
            Long l11 = this.uTIfLNK0;
            return iHashCode6 + (l11 != null ? l11.hashCode() : 0);
        }

        public final Long ivfTYNl() {
            return this.uTIfLNK0;
        }

        public final String osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "PulseTraceLine(seq=" + this.eszJ2B0a + ", timestampMs=" + this.aXYSYCVY + ", txnId=" + this.eLbhX59K + ", action=" + this.zDWsfFRp + ", category=" + this.ivfTYNl + ", abCohortSse=" + this.osx7Pl0E + ", labels=" + this.dUI84 + ", value=" + this.oZ7qYn + ", value2=" + this.rjljd6i + ", value3=" + this.zPJpxWz + ", value4=" + this.qLLw0g + ", anchorEpochMs=" + this.q1ORKN + ", offsetFromAnchorMs=" + this.uTIfLNK0 + ")";
        }

        public final Map zDWsfFRp() {
            return this.dUI84;
        }

        public /* synthetic */ MY3jR(int i10, long j10, String str, String str2, String str3, boolean z10, Map map, String str4, String str5, String str6, String str7, Long l10, Long l11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0L : j10, str, str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? false : z10, (i11 & 64) != 0 ? MapsKt.emptyMap() : map, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : str5, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : l10, (i11 & 4096) != 0 ? null : l11);
        }
    }
}
