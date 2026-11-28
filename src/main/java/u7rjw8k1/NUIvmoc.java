package u7rjw8k1;

import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public FtRxP0tp aXYSYCVY;
    public Bundle eLbhX59K;
    public final int eszJ2B0a;

    public NUIvmoc(int i10, FtRxP0tp ftRxP0tp, Bundle bundle) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = ftRxP0tp;
        this.eLbhX59K = bundle;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final FtRxP0tp eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        if (this.eszJ2B0a != nUIvmoc.eszJ2B0a || !Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY)) {
            return false;
        }
        Bundle bundle = this.eLbhX59K;
        Bundle bundle2 = nUIvmoc.eLbhX59K;
        if (Intrinsics.areEqual(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !sw8h7mi.RFQ3AA8.eLbhX59K(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), bundle2)) ? false : true;
    }

    public final Bundle eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        FtRxP0tp ftRxP0tp = this.aXYSYCVY;
        int iHashCode2 = iHashCode + (ftRxP0tp != null ? ftRxP0tp.hashCode() : 0);
        Bundle bundle = this.eLbhX59K;
        return bundle != null ? (iHashCode2 * 31) + sw8h7mi.RFQ3AA8.zDWsfFRp(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle)) : iHashCode2;
    }

    public final void ivfTYNl(FtRxP0tp ftRxP0tp) {
        this.aXYSYCVY = ftRxP0tp;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(NUIvmoc.class.getSimpleName());
        sb2.append("(0x");
        sb2.append(Integer.toHexString(this.eszJ2B0a));
        sb2.append(")");
        if (this.aXYSYCVY != null) {
            sb2.append(" navOptions=");
            sb2.append(this.aXYSYCVY);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void zDWsfFRp(Bundle bundle) {
        this.eLbhX59K = bundle;
    }

    public /* synthetic */ NUIvmoc(int i10, FtRxP0tp ftRxP0tp, Bundle bundle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : ftRxP0tp, (i11 & 4) != 0 ? null : bundle);
    }
}
