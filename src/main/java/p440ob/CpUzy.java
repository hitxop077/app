package p440ob;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class CpUzy {
    public static final boolean aXYSYCVY(ZoneId zoneId) {
        try {
            return zoneId.getRules().isFixedOffset();
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    public static final XR9Xco eLbhX59K(DrXCNOo9 drXCNOo9, Ctz0A timeZone) {
        Intrinsics.checkNotNullParameter(drXCNOo9, "<this>");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        return new XR9Xco(drXCNOo9.getValue().atZone(timeZone.getZoneId()).toInstant());
    }

    public static final DrXCNOo9 zDWsfFRp(XR9Xco xR9Xco, Ctz0A timeZone) {
        Intrinsics.checkNotNullParameter(xR9Xco, "<this>");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        try {
            return new DrXCNOo9(LocalDateTime.ofInstant(xR9Xco.getValue(), timeZone.getZoneId()));
        } catch (DateTimeException e10) {
            throw new AAnYcst(e10);
        }
    }
}
