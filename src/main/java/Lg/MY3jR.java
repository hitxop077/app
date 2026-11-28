package Lg;

import Mg.JmXmcSi;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR extends JmXmcSi {
    public static final int $stable = 8;
    private final String availableBalance;
    private final String errorConstant;
    private boolean isLoading;
    private final String message;
    private Drawable poweredByLogo;
    private final String totalBalance;

    public MY3jR() {
        this(false, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, boolean z10, String str, String str2, String str3, String str4, Drawable drawable, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = mY3jR.isLoading;
        }
        if ((i10 & 2) != 0) {
            str = mY3jR.availableBalance;
        }
        if ((i10 & 4) != 0) {
            str2 = mY3jR.errorConstant;
        }
        if ((i10 & 8) != 0) {
            str3 = mY3jR.message;
        }
        if ((i10 & 16) != 0) {
            str4 = mY3jR.totalBalance;
        }
        if ((i10 & 32) != 0) {
            drawable = mY3jR.poweredByLogo;
        }
        String str5 = str4;
        Drawable drawable2 = drawable;
        return mY3jR.copy(z10, str, str2, str3, str5, drawable2);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final boolean component1() {
        return this.isLoading;
    }

    public final String component2() {
        return this.availableBalance;
    }

    public final String component3() {
        return this.errorConstant;
    }

    public final String component4() {
        return this.message;
    }

    public final String component5() {
        return this.totalBalance;
    }

    public final Drawable component6() {
        return this.poweredByLogo;
    }

    public final MY3jR copy(boolean z10, String str, String str2, String str3, String str4, Drawable drawable) {
        return new MY3jR(z10, str, str2, str3, str4, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.isLoading == mY3jR.isLoading && Intrinsics.areEqual(this.availableBalance, mY3jR.availableBalance) && Intrinsics.areEqual(this.errorConstant, mY3jR.errorConstant) && Intrinsics.areEqual(this.message, mY3jR.message) && Intrinsics.areEqual(this.totalBalance, mY3jR.totalBalance) && Intrinsics.areEqual(this.poweredByLogo, mY3jR.poweredByLogo);
    }

    public final String getAvailableBalance() {
        return this.availableBalance;
    }

    public final String getErrorConstant() {
        return this.errorConstant;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Drawable getPoweredByLogo() {
        return this.poweredByLogo;
    }

    public final String getTotalBalance() {
        return this.totalBalance;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        String str = this.availableBalance;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorConstant;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.totalBalance;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.poweredByLogo;
        return iHashCode5 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final void setLoading(boolean z10) {
        this.isLoading = z10;
    }

    public final void setPoweredByLogo(Drawable drawable) {
        this.poweredByLogo = drawable;
    }

    public String toString() {
        return "CheckBalanceStatus(isLoading=" + this.isLoading + ", availableBalance=" + this.availableBalance + ", errorConstant=" + this.errorConstant + ", message=" + this.message + ", totalBalance=" + this.totalBalance + ", poweredByLogo=" + this.poweredByLogo + ")";
    }

    public /* synthetic */ MY3jR(boolean z10, String str, String str2, String str3, String str4, Drawable drawable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : drawable);
    }

    public MY3jR(boolean z10, String str, String str2, String str3, String str4, Drawable drawable) {
        this.isLoading = z10;
        this.availableBalance = str;
        this.errorConstant = str2;
        this.message = str3;
        this.totalBalance = str4;
        this.poweredByLogo = drawable;
    }
}
