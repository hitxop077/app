package p466p6;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static int aXYSYCVY = 10;
    public static final String eLbhX59K = "com.paytm.android_analytics_push";
    public static final String zDWsfFRp = "com.paytm.android_analytics";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.PUSH_SIGNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.SIGNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PUSH_SIGNAL,
        SIGNAL,
        HAWKEYE,
        BANK_SIGNAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final String aXYSYCVY() {
        return eLbhX59K;
    }

    public final String eLbhX59K(MY3jR type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i10 = AAnYcst.eszJ2B0a[type.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "OtherLog" : "SignalLog";
        }
        return "PushLog";
    }

    public final String eszJ2B0a() {
        return zDWsfFRp;
    }

    public final void ivfTYNl(p466p6.AAnYcst appManagerData) {
        Intrinsics.checkNotNullParameter(appManagerData, "appManagerData");
        appManagerData.eszJ2B0a();
        aXYSYCVY = appManagerData.eszJ2B0a();
    }

    public final int zDWsfFRp() {
        return aXYSYCVY;
    }
}
