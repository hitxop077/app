package p440ob;

import java.time.DateTimeException;
import java.time.Instant;
import java.time.ZonedDateTime;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p500qb.AAnYcst;
import p500qb.LNd998w;
import p500qb.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I {
    public static final XR9Xco aXYSYCVY(XR9Xco xR9Xco, int i10, LNd998w unit, Ctz0A timeZone) {
        Intrinsics.checkNotNullParameter(xR9Xco, "<this>");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        return zDWsfFRp(xR9Xco, i10, unit, timeZone);
    }

    public static final XR9Xco eLbhX59K(XR9Xco xR9Xco, long j10, LNd998w.N1vNRFSd unit) throws Exception {
        long j11;
        Intrinsics.checkNotNullParameter(xR9Xco, "<this>");
        Intrinsics.checkNotNullParameter(unit, "unit");
        try {
            j11 = j10;
            try {
                AAnYcst aAnYcstELbhX59K = LNd998w.eLbhX59K(j11, unit.getNanoseconds(), 1000000000L);
                Instant instantPlusNanos = xR9Xco.getValue().plusSeconds(aAnYcstELbhX59K.eszJ2B0a()).plusNanos(aAnYcstELbhX59K.aXYSYCVY());
                Intrinsics.checkNotNullExpressionValue(instantPlusNanos, "plusNanos(...)");
                return new XR9Xco(instantPlusNanos);
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                if (AXWzg4r.eszJ2B0a(exc) || (exc instanceof ArithmeticException)) {
                    return j11 > 0 ? XR9Xco.INSTANCE.zDWsfFRp() : XR9Xco.INSTANCE.ivfTYNl();
                }
                throw exc;
            }
        } catch (Exception e11) {
            e = e11;
            j11 = j10;
        }
    }

    public static final ZonedDateTime eszJ2B0a(XR9Xco xR9Xco, Ctz0A ctz0A) {
        try {
            ZonedDateTime zonedDateTimeAtZone = xR9Xco.getValue().atZone(ctz0A.getZoneId());
            Intrinsics.checkNotNull(zonedDateTimeAtZone);
            return zonedDateTimeAtZone;
        } catch (DateTimeException e10) {
            throw new AAnYcst(e10);
        }
    }

    public static final XR9Xco zDWsfFRp(XR9Xco xR9Xco, long j10, LNd998w unit, Ctz0A timeZone) throws Exception {
        Instant instant;
        Intrinsics.checkNotNullParameter(xR9Xco, "<this>");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        try {
            ZonedDateTime zonedDateTimeEszJ2B0a = eszJ2B0a(xR9Xco, timeZone);
            if (unit instanceof LNd998w.N1vNRFSd) {
                instant = eLbhX59K(xR9Xco, j10, (LNd998w.N1vNRFSd) unit).getValue();
                instant.atZone(timeZone.getZoneId());
            } else if (unit instanceof LNd998w.RFQ3AA8) {
                instant = zonedDateTimeEszJ2B0a.plusDays(RFQ3AA8.eLbhX59K(j10, ((LNd998w.RFQ3AA8) unit).getDays())).toInstant();
            } else {
                if (!(unit instanceof LNd998w.C2139LNd998w)) {
                    throw new NoWhenBranchMatchedException();
                }
                instant = zonedDateTimeEszJ2B0a.plusMonths(RFQ3AA8.eLbhX59K(j10, ((LNd998w.C2139LNd998w) unit).getMonths())).toInstant();
            }
            return new XR9Xco(instant);
        } catch (Exception e10) {
            if (!AXWzg4r.eszJ2B0a(e10) && !(e10 instanceof ArithmeticException)) {
                throw e10;
            }
            throw new AAnYcst("Instant " + xR9Xco + " cannot be represented as local date when adding " + j10 + ' ' + unit + " to it", e10);
        }
    }
}
