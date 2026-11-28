package net.one97.paytm.upi.transaction.common.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/RefreshBankHealthData;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "showShimmer", "", "showTimer", "showRefreshCTA", "timerText", "", "<init>", "(ZZZLjava/lang/String;)V", "getShowShimmer", "()Z", "setShowShimmer", "(Z)V", "getShowTimer", "setShowTimer", "getShowRefreshCTA", "setShowRefreshCTA", "getTimerText", "()Ljava/lang/String;", "setTimerText", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RefreshBankHealthData implements Parcelable, IJRDataModel {
    public static final Parcelable.Creator<RefreshBankHealthData> CREATOR = new MY3jR();
    private boolean showRefreshCTA;
    private boolean showShimmer;
    private boolean showTimer;
    private String timerText;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final RefreshBankHealthData[] newArray(int i10) {
            return new RefreshBankHealthData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final RefreshBankHealthData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RefreshBankHealthData(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString());
        }
    }

    public RefreshBankHealthData() {
        this(false, false, false, null, 15, null);
    }

    public static /* synthetic */ RefreshBankHealthData copy$default(RefreshBankHealthData refreshBankHealthData, boolean z10, boolean z11, boolean z12, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = refreshBankHealthData.showShimmer;
        }
        if ((i10 & 2) != 0) {
            z11 = refreshBankHealthData.showTimer;
        }
        if ((i10 & 4) != 0) {
            z12 = refreshBankHealthData.showRefreshCTA;
        }
        if ((i10 & 8) != 0) {
            str = refreshBankHealthData.timerText;
        }
        return refreshBankHealthData.copy(z10, z11, z12, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowShimmer() {
        return this.showShimmer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowTimer() {
        return this.showTimer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowRefreshCTA() {
        return this.showRefreshCTA;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimerText() {
        return this.timerText;
    }

    public final RefreshBankHealthData copy(boolean showShimmer, boolean showTimer, boolean showRefreshCTA, String timerText) {
        return new RefreshBankHealthData(showShimmer, showTimer, showRefreshCTA, timerText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshBankHealthData)) {
            return false;
        }
        RefreshBankHealthData refreshBankHealthData = (RefreshBankHealthData) other;
        return this.showShimmer == refreshBankHealthData.showShimmer && this.showTimer == refreshBankHealthData.showTimer && this.showRefreshCTA == refreshBankHealthData.showRefreshCTA && Intrinsics.areEqual(this.timerText, refreshBankHealthData.timerText);
    }

    public final boolean getShowRefreshCTA() {
        return this.showRefreshCTA;
    }

    public final boolean getShowShimmer() {
        return this.showShimmer;
    }

    public final boolean getShowTimer() {
        return this.showTimer;
    }

    public final String getTimerText() {
        return this.timerText;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.showShimmer) * 31) + Boolean.hashCode(this.showTimer)) * 31) + Boolean.hashCode(this.showRefreshCTA)) * 31;
        String str = this.timerText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setShowRefreshCTA(boolean z10) {
        this.showRefreshCTA = z10;
    }

    public final void setShowShimmer(boolean z10) {
        this.showShimmer = z10;
    }

    public final void setShowTimer(boolean z10) {
        this.showTimer = z10;
    }

    public final void setTimerText(String str) {
        this.timerText = str;
    }

    public String toString() {
        return "RefreshBankHealthData(showShimmer=" + this.showShimmer + ", showTimer=" + this.showTimer + ", showRefreshCTA=" + this.showRefreshCTA + ", timerText=" + this.timerText + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.showShimmer ? 1 : 0);
        dest.writeInt(this.showTimer ? 1 : 0);
        dest.writeInt(this.showRefreshCTA ? 1 : 0);
        dest.writeString(this.timerText);
    }

    public RefreshBankHealthData(boolean z10, boolean z11, boolean z12, String str) {
        this.showShimmer = z10;
        this.showTimer = z11;
        this.showRefreshCTA = z12;
        this.timerText = str;
    }

    public /* synthetic */ RefreshBankHealthData(boolean z10, boolean z11, boolean z12, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? null : str);
    }
}
