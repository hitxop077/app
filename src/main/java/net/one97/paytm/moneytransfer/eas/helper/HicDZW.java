package net.one97.paytm.moneytransfer.eas.helper;

import android.os.Bundle;
import android.os.SystemClock;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class HicDZW {
    public static Ge.MY3jR aXYSYCVY;
    public static long dUI84;
    public static Bundle eLbhX59K;
    public static long ivfTYNl;
    public static long mTWLV;
    public static long oZ7qYn;
    public static long osx7Pl0E;
    public static long q1ORKN;
    public static String qLLw0g;
    public static long rJCQt16;
    public static String rjljd6i;
    public static String uYRSwDm;
    public static String yxejkub;
    public static long zDWsfFRp;
    public static long zPJpxWz;
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final List uTIfLNK0 = Collections.synchronizedList(new ArrayList());
    public static final int jAM6dcNA = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final long eszJ2B0a;
        public final long ivfTYNl;
        public final String osx7Pl0E;
        public final long zDWsfFRp;

        public MY3jR(long j10, String str, String str2, long j11, long j12, String source, String str3) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = j11;
            this.ivfTYNl = j12;
            this.osx7Pl0E = source;
            this.dUI84 = str3;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final long eLbhX59K() {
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
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84);
        }

        public final String eszJ2B0a() {
            return this.dUI84;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31;
            String str3 = this.dUI84;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.osx7Pl0E;
        }

        public final String osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "AmountMutation(atMs=" + this.eszJ2B0a + ", from=" + this.aXYSYCVY + ", to=" + this.eLbhX59K + ", sinceProceedMs=" + this.zDWsfFRp + ", sinceClInvokeMs=" + this.ivfTYNl + ", source=" + this.osx7Pl0E + ", context=" + this.dUI84 + ")";
        }

        public final long zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    public final String aXYSYCVY(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            List listMTWLV = mTWLV();
            String str2 = rjljd6i;
            String str3 = qLLw0g;
            int size = uTIfLNK0.size();
            int size2 = listMTWLV.size();
            List list = listMTWLV;
            int i10 = 0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((MY3jR) it2.next()).eLbhX59K() >= 0 && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            objM429constructorimpl = Result.m429constructorimpl("validated=" + str2 + " signed=" + str3 + " submitted=" + str + " mutations=" + size + " afterProceed=" + size2 + " afterCl=" + i10 + " diverged=" + qLLw0g(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = "";
        }
        return (String) objM429constructorimpl;
    }

    public final void bsO5Vo(long j10) {
        zDWsfFRp = j10;
    }

    public final void c1pvtY(Ge.MY3jR mY3jR) {
        aXYSYCVY = mY3jR;
    }

    public final long dUI84() {
        return ivfTYNl;
    }

    public final void eImdmIyv(String str) {
        qLLw0g = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    public final String eLbhX59K(long j10, String str) {
        String str2;
        String str3;
        String str4 = yxejkub;
        if (str4 != null) {
            long j11 = zPJpxWz;
            str2 = "sheetClosed=" + str4 + "@p+" + (j11 > 0 ? mTWLV - j11 : -1L);
            if (str2 == null) {
                str2 = "sheetOpen";
            }
        } else {
            str2 = "sheetOpen";
        }
        long j12 = q1ORKN;
        if (j12 == 0) {
            str3 = "clNotInvoked";
        } else {
            long j13 = rJCQt16;
            if (j13 == 0) {
                str3 = "clScreen=notShown";
            } else {
                str3 = "clScreen=shown@c+" + (j13 - j12);
            }
        }
        if (str == null) {
            str = "ui=unknown";
        }
        return str2 + " " + str3 + " " + str;
    }

    public final void eTQUrp(long j10) {
        osx7Pl0E = j10;
    }

    public final String eszJ2B0a(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            StringBuilder sb2 = new StringBuilder(aXYSYCVY(str));
            List amountMutations = uTIfLNK0;
            Intrinsics.checkNotNullExpressionValue(amountMutations, "amountMutations");
            for (MY3jR mY3jR : CollectionsKt.toList(amountMutations)) {
                sb2.append(" | ");
                sb2.append(mY3jR.ivfTYNl());
                sb2.append(" ");
                sb2.append(mY3jR.aXYSYCVY());
                sb2.append("->");
                sb2.append(mY3jR.osx7Pl0E());
                sb2.append("@p+");
                sb2.append(mY3jR.zDWsfFRp());
                sb2.append("/c+");
                sb2.append(mY3jR.eLbhX59K());
                String strEszJ2B0a = mY3jR.eszJ2B0a();
                if (strEszJ2B0a != null) {
                    sb2.append(" [");
                    sb2.append(strEszJ2B0a);
                    sb2.append("]");
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(sb2.toString());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = "";
        }
        return (String) objM429constructorimpl;
    }

    public final long ivfTYNl() {
        return zDWsfFRp;
    }

    public final void jAM6dcNA(String str, String str2, String str3) {
        if (Intrinsics.areEqual(str, str2)) {
            return;
        }
        String str4 = uYRSwDm;
        if (str4 == null) {
            str4 = StateTabSnapshotBuilder.GROUP_OTHER;
        }
        String str5 = str4;
        uYRSwDm = null;
        long jUptimeMillis = SystemClock.uptimeMillis();
        List list = uTIfLNK0;
        if (list.size() >= 40) {
            list.remove(0);
        }
        long j10 = zPJpxWz;
        long j11 = j10 > 0 ? jUptimeMillis - j10 : -1L;
        long j12 = q1ORKN;
        list.add(new MY3jR(jUptimeMillis, str, str2, j11, j12 > 0 ? jUptimeMillis - j12 : -1L, str5, j10 > 0 ? eLbhX59K(jUptimeMillis, str3) : null));
    }

    public final void jdF33N(long j10) {
        oZ7qYn = j10;
    }

    public final void mK94T(long j10) {
        ivfTYNl = j10;
    }

    public final List mTWLV() {
        List amountMutations = uTIfLNK0;
        Intrinsics.checkNotNullExpressionValue(amountMutations, "amountMutations");
        List list = CollectionsKt.toList(amountMutations);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MY3jR) obj).zDWsfFRp() >= 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void n84TFkA9(long j10) {
        dUI84 = j10;
    }

    public final void nyeBEo(String str) {
        uYRSwDm = str;
    }

    public final long oZ7qYn() {
        return osx7Pl0E;
    }

    public final Ge.MY3jR osx7Pl0E() {
        return aXYSYCVY;
    }

    public final void oyaOvpOs() {
        zDWsfFRp = 0L;
        ivfTYNl = 0L;
        osx7Pl0E = 0L;
    }

    public final void q1ORKN(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final boolean qLLw0g(String str) {
        String strReplace$default;
        String strReplace$default2;
        String str2 = rjljd6i;
        Double doubleOrNull = null;
        Double doubleOrNull2 = (str2 == null || (strReplace$default2 = StringsKt.replace$default(str2, ",", "", false, 4, (Object) null)) == null) ? null : StringsKt.toDoubleOrNull(strReplace$default2);
        if (str != null && (strReplace$default = StringsKt.replace$default(str, ",", "", false, 4, (Object) null)) != null) {
            doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
        }
        return (doubleOrNull2 == null || doubleOrNull == null || Math.abs(doubleOrNull2.doubleValue() - doubleOrNull.doubleValue()) <= 0.001d) ? false : true;
    }

    public final void rJCQt16(String str, String str2, String str3) {
        try {
            Result.Companion companion = Result.INSTANCE;
            jAM6dcNA(str, str2, str3);
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final long rjljd6i() {
        return oZ7qYn;
    }

    public final void rtsRj() {
        uTIfLNK0.clear();
        rjljd6i = null;
        zPJpxWz = 0L;
        qLLw0g = null;
        q1ORKN = 0L;
        uYRSwDm = null;
        yxejkub = null;
        mTWLV = 0L;
        rJCQt16 = 0L;
    }

    public final void sMxPLer(long j10) {
        q1ORKN = j10;
    }

    public final void uTIfLNK0(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            rjljd6i = str;
            zPJpxWz = SystemClock.uptimeMillis();
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void uYRSwDm() {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (rJCQt16 == 0) {
                rJCQt16 = SystemClock.uptimeMillis();
            }
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void wtGiK9b(Bundle bundle) {
        eLbhX59K = bundle;
    }

    public final void yxejkub(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            Result.Companion companion = Result.INSTANCE;
            yxejkub = reason;
            mTWLV = SystemClock.uptimeMillis();
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final long zDWsfFRp() {
        return dUI84;
    }

    public final boolean zPJpxWz(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(qLLw0g(str)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }
}
