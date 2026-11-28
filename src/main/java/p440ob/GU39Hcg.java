package p440ob;

import java.time.DayOfWeek;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ EnumEntries eszJ2B0a = EnumEntriesKt.enumEntries(DayOfWeek.values());
    }

    public static final int aXYSYCVY(DayOfWeek dayOfWeek) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "<this>");
        return dayOfWeek.ordinal() + 1;
    }

    public static final DayOfWeek eszJ2B0a(int i10) {
        if (1 <= i10 && i10 < 8) {
            return XbU7b.eszJ2B0a(MY3jR.eszJ2B0a.get(i10 - 1));
        }
        throw new IllegalArgumentException(("Expected ISO day-of-week number in 1..7, got " + i10).toString());
    }
}
