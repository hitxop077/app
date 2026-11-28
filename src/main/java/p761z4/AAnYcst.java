package p761z4;

import L3.MY3jR;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {
    public static final boolean aXYSYCVY(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
        return Intrinsics.areEqual(simpleDateFormat.format(Long.valueOf(j10)), simpleDateFormat.format(Long.valueOf(ZQB7k.eszJ2B0a.ivfTYNl())));
    }

    public static final MY3jR eLbhX59K(long j10) {
        boolean zAXYSYCVY = aXYSYCVY(j10);
        boolean zAXYSYCVY2 = aXYSYCVY(TimeUnit.DAYS.toMillis(1L) + j10);
        if (zAXYSYCVY) {
            String str = new SimpleDateFormat("h:mm a", Locale.ENGLISH).format(Long.valueOf(j10));
            Intrinsics.checkNotNull(str);
            return new MY3jR(zAXYSYCVY, zAXYSYCVY2, str);
        }
        if (zAXYSYCVY2) {
            return new MY3jR(zAXYSYCVY, zAXYSYCVY2, "Yesterday");
        }
        String str2 = (eszJ2B0a(j10) ? new SimpleDateFormat("dd MMM", Locale.ENGLISH) : new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)).format(Long.valueOf(j10));
        Intrinsics.checkNotNull(str2);
        return new MY3jR(zAXYSYCVY, zAXYSYCVY2, str2);
    }

    public static final boolean eszJ2B0a(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy", Locale.ENGLISH);
        return Intrinsics.areEqual(simpleDateFormat.format(Long.valueOf(ZQB7k.eszJ2B0a.ivfTYNl())), simpleDateFormat.format(Long.valueOf(j10)));
    }
}
