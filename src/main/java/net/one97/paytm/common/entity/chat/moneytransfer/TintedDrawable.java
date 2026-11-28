package net.one97.paytm.common.entity.chat.moneytransfer;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ0\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", "", "drawableRes", "", "tintRes", "tintAttrRes", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;)V", "getDrawableRes", "()I", "getTintRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTintAttrRes", "component1", "component2", "component3", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;)Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TintedDrawable {
    private final int drawableRes;
    private final Integer tintAttrRes;
    private final Integer tintRes;

    public TintedDrawable(int i10, Integer num, Integer num2) {
        this.drawableRes = i10;
        this.tintRes = num;
        this.tintAttrRes = num2;
    }

    public static /* synthetic */ TintedDrawable copy$default(TintedDrawable tintedDrawable, int i10, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = tintedDrawable.drawableRes;
        }
        if ((i11 & 2) != 0) {
            num = tintedDrawable.tintRes;
        }
        if ((i11 & 4) != 0) {
            num2 = tintedDrawable.tintAttrRes;
        }
        return tintedDrawable.copy(i10, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDrawableRes() {
        return this.drawableRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTintRes() {
        return this.tintRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTintAttrRes() {
        return this.tintAttrRes;
    }

    public final TintedDrawable copy(int drawableRes, Integer tintRes, Integer tintAttrRes) {
        return new TintedDrawable(drawableRes, tintRes, tintAttrRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TintedDrawable)) {
            return false;
        }
        TintedDrawable tintedDrawable = (TintedDrawable) other;
        return this.drawableRes == tintedDrawable.drawableRes && Intrinsics.areEqual(this.tintRes, tintedDrawable.tintRes) && Intrinsics.areEqual(this.tintAttrRes, tintedDrawable.tintAttrRes);
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final Integer getTintAttrRes() {
        return this.tintAttrRes;
    }

    public final Integer getTintRes() {
        return this.tintRes;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.drawableRes) * 31;
        Integer num = this.tintRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.tintAttrRes;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "TintedDrawable(drawableRes=" + this.drawableRes + ", tintRes=" + this.tintRes + ", tintAttrRes=" + this.tintAttrRes + ")";
    }

    public /* synthetic */ TintedDrawable(int i10, Integer num, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : num2);
    }
}
