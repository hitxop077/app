package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ&\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/phoenix/data/H5EventTitleColor;", "", "color", "", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getColor", "()Ljava/lang/Integer;", "setColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getReset", "()Ljava/lang/Boolean;", "setReset", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;)Lnet/one97/paytm/phoenix/data/H5EventTitleColor;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class H5EventTitleColor {
    public static final int $stable = 8;
    private Integer color;
    private Boolean reset;

    public H5EventTitleColor() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ H5EventTitleColor copy$default(H5EventTitleColor h5EventTitleColor, Integer num, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = h5EventTitleColor.color;
        }
        if ((i10 & 2) != 0) {
            bool = h5EventTitleColor.reset;
        }
        return h5EventTitleColor.copy(num, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getReset() {
        return this.reset;
    }

    public final H5EventTitleColor copy(Integer color, Boolean reset) {
        return new H5EventTitleColor(color, reset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H5EventTitleColor)) {
            return false;
        }
        H5EventTitleColor h5EventTitleColor = (H5EventTitleColor) other;
        return Intrinsics.areEqual(this.color, h5EventTitleColor.color) && Intrinsics.areEqual(this.reset, h5EventTitleColor.reset);
    }

    public final Integer getColor() {
        return this.color;
    }

    public final Boolean getReset() {
        return this.reset;
    }

    public int hashCode() {
        Integer num = this.color;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.reset;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final void setColor(Integer num) {
        this.color = num;
    }

    public final void setReset(Boolean bool) {
        this.reset = bool;
    }

    public String toString() {
        return "H5EventTitleColor(color=" + this.color + ", reset=" + this.reset + ")";
    }

    public H5EventTitleColor(Integer num, Boolean bool) {
        this.color = num;
        this.reset = bool;
    }

    public /* synthetic */ H5EventTitleColor(Integer num, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : num, (i10 & 2) != 0 ? Boolean.FALSE : bool);
    }
}
