package Go;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends RFQ3AA8 {
    public String aXYSYCVY;
    public String eLbhX59K;
    public Drawable zDWsfFRp;

    public /* synthetic */ MY3jR(String str, String str2, Drawable drawable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : drawable);
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
    }

    public int hashCode() {
        String str = this.aXYSYCVY;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Drawable drawable = this.zDWsfFRp;
        return iHashCode2 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final Drawable ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "AddBankAccountItemViewUIModel(addBankAccountTitle=" + this.aXYSYCVY + ", addBankAccountDesc=" + this.eLbhX59K + ", logo=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public MY3jR(String str, String str2, Drawable drawable) {
        super(false, 1, null);
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = drawable;
    }
}
