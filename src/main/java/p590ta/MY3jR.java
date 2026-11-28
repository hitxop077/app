package p590ta;

import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static final TimeZone eszJ2B0a = TimeZone.getTimeZone("GMT");

    public static /* synthetic */ GMTDate aXYSYCVY(Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        return eszJ2B0a(l10);
    }

    public static final GMTDate eLbhX59K(Calendar calendar, Long l10) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        int i10 = calendar.get(15) + calendar.get(16);
        return new GMTDate(calendar.get(13), calendar.get(12), calendar.get(11), XbU7b.Companion.eszJ2B0a((calendar.get(7) + 5) % 7), calendar.get(5), calendar.get(6), N1vNRFSd.Companion.eszJ2B0a(calendar.get(2)), calendar.get(1), calendar.getTimeInMillis() + ((long) i10));
    }

    public static final GMTDate eszJ2B0a(Long l10) {
        Calendar calendar = Calendar.getInstance(eszJ2B0a, Locale.ROOT);
        Intrinsics.checkNotNull(calendar);
        return eLbhX59K(calendar, l10);
    }
}
