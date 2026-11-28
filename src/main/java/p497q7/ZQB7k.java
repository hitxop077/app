package p497q7;

import P7.GU39Hcg;
import P7.W7Cnq5;
import P7.XbU7b;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZQB7k {
    public static SharedPreferences aXYSYCVY;
    public static final ZQB7k eszJ2B0a = new ZQB7k();
    public static boolean eLbhX59K = true;
    public static final ExecutorService zDWsfFRp = Executors.newSingleThreadExecutor();
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final MY3jR aXYSYCVY;
        public final long eszJ2B0a;

        public AAnYcst(long j10, MY3jR source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = source;
        }

        public final long aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public final MY3jR eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Long.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "TimeWithSource(timeMillis=" + this.eszJ2B0a + ", source=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        TRUST,
        TRUE,
        SYSTEM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final void qLLw0g(boolean z10, List list, Context context, int i10, GU39Hcg gU39Hcg) {
        eLbhX59K = z10;
        List list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        Objects.toString(list);
        eszJ2B0a.rjljd6i(context, CollectionsKt.toMutableList((Collection) list2), i10, gU39Hcg);
    }

    public static final void rJCQt16(boolean z10, Context context, List list, int i10, GU39Hcg gU39Hcg) {
        eLbhX59K = z10;
        ZQB7k zQB7k = eszJ2B0a;
        if (!zQB7k.uYRSwDm()) {
            zQB7k.zPJpxWz(context, list, z10, i10, gU39Hcg);
        } else {
            if (XbU7b.oZ7qYn()) {
                return;
            }
            zQB7k.yxejkub(context, list, i10, gU39Hcg);
        }
    }

    public final SharedPreferences dUI84(Context context) {
        if (aXYSYCVY == null) {
            synchronized (eszJ2B0a) {
                try {
                    if (aXYSYCVY == null) {
                        aXYSYCVY = context.getSharedPreferences("com.instacart.library.truetime.shared_preferences", 0);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        SharedPreferences sharedPreferences = aXYSYCVY;
        Intrinsics.checkNotNull(sharedPreferences);
        return sharedPreferences;
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        dUI84(context).edit().clear().commit();
        XbU7b.zDWsfFRp();
    }

    public final long ivfTYNl() {
        return osx7Pl0E().aXYSYCVY();
    }

    public final void mTWLV(final Context context, final List ntpHosts, final boolean z10, final int i10, final GU39Hcg logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ntpHosts, "ntpHosts");
        Intrinsics.checkNotNullParameter(logger, "logger");
        zDWsfFRp.execute(new Runnable() { // from class: q7.ZTkvew3
            @Override // java.lang.Runnable
            public final void run() {
                ZQB7k.rJCQt16(z10, context, ntpHosts, i10, logger);
            }
        });
    }

    public final ExecutorService oZ7qYn() {
        return zDWsfFRp;
    }

    public final AAnYcst osx7Pl0E() {
        try {
            if (!eLbhX59K) {
                return new AAnYcst(XbU7b.rjljd6i().getTime(), MY3jR.TRUE);
            }
            Long lOsx7Pl0E = FtRxP0tp.eLbhX59K().osx7Pl0E();
            return lOsx7Pl0E != null ? new AAnYcst(lOsx7Pl0E.longValue(), MY3jR.TRUST) : new AAnYcst(XbU7b.rjljd6i().getTime(), MY3jR.TRUE);
        } catch (Exception unused) {
            return new AAnYcst(System.currentTimeMillis(), MY3jR.SYSTEM);
        }
    }

    public final boolean q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (dUI84(context).getLong("com.instacart.library.truetime.cached_device_uptime_new", 0L) == 0 || dUI84(context).getLong("com.instacart.library.truetime.cached_sntp_time_new", 0L) == 0) ? false : true;
    }

    public final void rjljd6i(Context context, List list, int i10, GU39Hcg gU39Hcg) {
        Objects.toString(CollectionsKt.first(list));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            XbU7b.eLbhX59K().uYRSwDm((String) CollectionsKt.first(list)).yxejkub(context).q1ORKN(i10).uTIfLNK0(gU39Hcg).ivfTYNl();
            Objects.toString(CollectionsKt.first(list));
            gU39Hcg.aXYSYCVY(context, (String) CollectionsKt.first(list), !XbU7b.oZ7qYn());
        } catch (IOException e10) {
            Objects.toString(CollectionsKt.first(list));
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            String str = (String) CollectionsKt.first(list);
            String strEszJ2B0a = Kuh1mAB7.eszJ2B0a(e10);
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getStackTraceString(...)");
            gU39Hcg.eszJ2B0a(new W7Cnq5("TrueTimeApiError", str, StringsKt.take(strEszJ2B0a, 1500), jElapsedRealtime2 - jElapsedRealtime, i10));
            if (Lx1jI.eGN7m5(context)) {
                list.remove(0);
                if (list.isEmpty()) {
                    return;
                }
                rjljd6i(context, list, i10, gU39Hcg);
            }
        }
    }

    public final boolean uTIfLNK0(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SystemClock.elapsedRealtime() - dUI84(context).getLong("com.instacart.library.truetime.cached_device_uptime_new", 0L) > j10 * ((long) 1000);
    }

    public final boolean uYRSwDm() {
        return XbU7b.dUI84();
    }

    public final void yxejkub(Context context, List list, int i10, GU39Hcg gU39Hcg) {
        if (!Lx1jI.eGN7m5(context)) {
            return;
        }
        Objects.toString(CollectionsKt.first(list));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            XbU7b.eLbhX59K().zPJpxWz((String) CollectionsKt.first(list));
            XbU7b.qLLw0g();
            try {
                gU39Hcg.aXYSYCVY(context, (String) CollectionsKt.first(list), false);
                Objects.toString(CollectionsKt.first(list));
            } catch (IOException e10) {
                e = e10;
                Objects.toString(CollectionsKt.first(list));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                String str = (String) CollectionsKt.first(list);
                String strEszJ2B0a = Kuh1mAB7.eszJ2B0a(e);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getStackTraceString(...)");
                gU39Hcg.eszJ2B0a(new W7Cnq5("TrueTimeApiError", str, StringsKt.take(strEszJ2B0a, 1500), jElapsedRealtime2 - jElapsedRealtime, i10));
                list.remove(0);
                if (list.isEmpty()) {
                    return;
                }
                yxejkub(context, list, i10, gU39Hcg);
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    public final Date zDWsfFRp() {
        try {
            return eLbhX59K ? new Date(ivfTYNl()) : XbU7b.rjljd6i();
        } catch (Exception unused) {
            return new Date(System.currentTimeMillis());
        }
    }

    public final void zPJpxWz(final Context context, final List ntpHosts, final boolean z10, final int i10, final GU39Hcg logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ntpHosts, "ntpHosts");
        Intrinsics.checkNotNullParameter(logger, "logger");
        zDWsfFRp.execute(new Runnable() { // from class: q7.ECK8f
            @Override // java.lang.Runnable
            public final void run() {
                ZQB7k.qLLw0g(z10, ntpHosts, context, i10, logger);
            }
        });
    }
}
