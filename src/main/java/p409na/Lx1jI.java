package p409na;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI {
    public final List aXYSYCVY;
    public final double eLbhX59K;
    public final String eszJ2B0a;

    public Lx1jI(String value, List params) {
        Double d10;
        Object next;
        String strZDWsfFRp;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eszJ2B0a = value;
        this.aXYSYCVY = params;
        Iterator it2 = params.iterator();
        do {
            d10 = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Bv3FS) next).eLbhX59K(), "q"));
        Bv3FS bv3FS = (Bv3FS) next;
        double dDoubleValue = 1.0d;
        if (bv3FS != null && (strZDWsfFRp = bv3FS.zDWsfFRp()) != null && (doubleOrNull = StringsKt.toDoubleOrNull(strZDWsfFRp)) != null) {
            double dDoubleValue2 = doubleOrNull.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                d10 = doubleOrNull;
            }
            if (d10 != null) {
                dDoubleValue = d10.doubleValue();
            }
        }
        this.eLbhX59K = dDoubleValue;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY);
    }

    public final List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "HeaderValue(value=" + this.eszJ2B0a + ", params=" + this.aXYSYCVY + ')';
    }
}
