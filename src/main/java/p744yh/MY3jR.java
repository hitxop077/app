package p744yh;

import Mg.JmXmcSi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR extends JmXmcSi {
    public static final int $stable = 0;
    private final int buttonType;
    private int ctaLabel;
    private final String errorMsg;
    private Integer errorTitle;
    private Gh.MY3jR errorType;
    private Integer imageResId;
    private boolean increaseCellSize;
    private boolean isRetryAble;

    public MY3jR() {
        this(null, false, null, null, null, false, 0, 0, 255, null);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, boolean z10, Gh.MY3jR mY3jR2, Integer num, Integer num2, boolean z11, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = mY3jR.errorMsg;
        }
        if ((i12 & 2) != 0) {
            z10 = mY3jR.isRetryAble;
        }
        if ((i12 & 4) != 0) {
            mY3jR2 = mY3jR.errorType;
        }
        if ((i12 & 8) != 0) {
            num = mY3jR.imageResId;
        }
        if ((i12 & 16) != 0) {
            num2 = mY3jR.errorTitle;
        }
        if ((i12 & 32) != 0) {
            z11 = mY3jR.increaseCellSize;
        }
        if ((i12 & 64) != 0) {
            i10 = mY3jR.ctaLabel;
        }
        if ((i12 & 128) != 0) {
            i11 = mY3jR.buttonType;
        }
        int i13 = i10;
        int i14 = i11;
        Integer num3 = num2;
        boolean z12 = z11;
        return mY3jR.copy(str, z10, mY3jR2, num, num3, z12, i13, i14);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.errorMsg;
    }

    public final boolean component2() {
        return this.isRetryAble;
    }

    public final Gh.MY3jR component3() {
        return this.errorType;
    }

    public final Integer component4() {
        return this.imageResId;
    }

    public final Integer component5() {
        return this.errorTitle;
    }

    public final boolean component6() {
        return this.increaseCellSize;
    }

    public final int component7() {
        return this.ctaLabel;
    }

    public final int component8() {
        return this.buttonType;
    }

    public final MY3jR copy(String str, boolean z10, Gh.MY3jR mY3jR, Integer num, Integer num2, boolean z11, int i10, int i11) {
        return new MY3jR(str, z10, mY3jR, num, num2, z11, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.errorMsg, mY3jR.errorMsg) && this.isRetryAble == mY3jR.isRetryAble && Intrinsics.areEqual(this.errorType, mY3jR.errorType) && Intrinsics.areEqual(this.imageResId, mY3jR.imageResId) && Intrinsics.areEqual(this.errorTitle, mY3jR.errorTitle) && this.increaseCellSize == mY3jR.increaseCellSize && this.ctaLabel == mY3jR.ctaLabel && this.buttonType == mY3jR.buttonType;
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final int getCtaLabel() {
        return this.ctaLabel;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Integer getErrorTitle() {
        return this.errorTitle;
    }

    public final Gh.MY3jR getErrorType() {
        return this.errorType;
    }

    public final Integer getImageResId() {
        return this.imageResId;
    }

    public final boolean getIncreaseCellSize() {
        return this.increaseCellSize;
    }

    public int hashCode() {
        String str = this.errorMsg;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isRetryAble)) * 31;
        Gh.MY3jR mY3jR = this.errorType;
        int iHashCode2 = (iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        Integer num = this.imageResId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.errorTitle;
        return ((((((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.increaseCellSize)) * 31) + Integer.hashCode(this.ctaLabel)) * 31) + Integer.hashCode(this.buttonType);
    }

    public final boolean isRetryAble() {
        return this.isRetryAble;
    }

    public final void setCtaLabel(int i10) {
        this.ctaLabel = i10;
    }

    public final void setErrorTitle(Integer num) {
        this.errorTitle = num;
    }

    public final void setErrorType(Gh.MY3jR mY3jR) {
        this.errorType = mY3jR;
    }

    public final void setImageResId(Integer num) {
        this.imageResId = num;
    }

    public final void setIncreaseCellSize(boolean z10) {
        this.increaseCellSize = z10;
    }

    public final void setRetryAble(boolean z10) {
        this.isRetryAble = z10;
    }

    public String toString() {
        return "ErrorState(errorMsg=" + this.errorMsg + ", isRetryAble=" + this.isRetryAble + ", errorType=" + this.errorType + ", imageResId=" + this.imageResId + ", errorTitle=" + this.errorTitle + ", increaseCellSize=" + this.increaseCellSize + ", ctaLabel=" + this.ctaLabel + ", buttonType=" + this.buttonType + ")";
    }

    public /* synthetic */ MY3jR(String str, boolean z10, Gh.MY3jR mY3jR, Integer num, Integer num2, boolean z11, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? false : z10, (i12 & 4) != 0 ? null : mY3jR, (i12 & 8) != 0 ? null : num, (i12 & 16) != 0 ? null : num2, (i12 & 32) != 0 ? false : z11, (i12 & 64) != 0 ? Gyx10a.pb_error_retry_cta : i10, (i12 & 128) != 0 ? 1 : i11);
    }

    public MY3jR(String str, boolean z10, Gh.MY3jR mY3jR, Integer num, Integer num2, boolean z11, int i10, int i11) {
        this.errorMsg = str;
        this.isRetryAble = z10;
        this.errorType = mY3jR;
        this.imageResId = num;
        this.errorTitle = num2;
        this.increaseCellSize = z11;
        this.ctaLabel = i10;
        this.buttonType = i11;
    }
}
