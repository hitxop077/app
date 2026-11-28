package net.one97.paytm.design.element.actionsheet.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lnet/one97/paytm/design/element/actionsheet/config/HeaderConfig;", "Landroid/os/Parcelable;", "", "primaryTitle", "secondaryTitle", "", "primaryIconResId", "", "showPrimaryIconBorder", "Lnet/one97/paytm/design/element/actionsheet/config/TrailingAction;", "trailingAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLnet/one97/paytm/design/element/actionsheet/config/TrailingAction;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getPrimaryTitle", "vo5p9AUA", "getSecondaryTitle", "gmzPK", "Ljava/lang/Integer;", "getPrimaryIconResId", "()Ljava/lang/Integer;", "zYD7SXW6", "Z", "getShowPrimaryIconBorder", "()Z", "xINpNt2d", "Lnet/one97/paytm/design/element/actionsheet/config/TrailingAction;", "getTrailingAction", "()Lnet/one97/paytm/design/element/actionsheet/config/TrailingAction;", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HeaderConfig implements Parcelable {
    public static final Parcelable.Creator<HeaderConfig> CREATOR = new MY3jR();
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final Integer primaryIconResId;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String primaryTitle;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String secondaryTitle;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final TrailingAction trailingAction;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final boolean showPrimaryIconBorder;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final HeaderConfig[] newArray(int i10) {
            return new HeaderConfig[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final HeaderConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HeaderConfig(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0, parcel.readInt() != 0 ? TrailingAction.CREATOR.createFromParcel(parcel) : null);
        }
    }

    public HeaderConfig(String primaryTitle, String str, Integer num, boolean z10, TrailingAction trailingAction) {
        Intrinsics.checkNotNullParameter(primaryTitle, "primaryTitle");
        this.primaryTitle = primaryTitle;
        this.secondaryTitle = str;
        this.primaryIconResId = num;
        this.showPrimaryIconBorder = z10;
        this.trailingAction = trailingAction;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderConfig)) {
            return false;
        }
        HeaderConfig headerConfig = (HeaderConfig) other;
        return Intrinsics.areEqual(this.primaryTitle, headerConfig.primaryTitle) && Intrinsics.areEqual(this.secondaryTitle, headerConfig.secondaryTitle) && Intrinsics.areEqual(this.primaryIconResId, headerConfig.primaryIconResId) && this.showPrimaryIconBorder == headerConfig.showPrimaryIconBorder && Intrinsics.areEqual(this.trailingAction, headerConfig.trailingAction);
    }

    public int hashCode() {
        int iHashCode = this.primaryTitle.hashCode() * 31;
        String str = this.secondaryTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.primaryIconResId;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.showPrimaryIconBorder)) * 31;
        TrailingAction trailingAction = this.trailingAction;
        return iHashCode3 + (trailingAction != null ? trailingAction.hashCode() : 0);
    }

    public String toString() {
        return "HeaderConfig(primaryTitle=" + this.primaryTitle + ", secondaryTitle=" + this.secondaryTitle + ", primaryIconResId=" + this.primaryIconResId + ", showPrimaryIconBorder=" + this.showPrimaryIconBorder + ", trailingAction=" + this.trailingAction + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.primaryTitle);
        dest.writeString(this.secondaryTitle);
        Integer num = this.primaryIconResId;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.showPrimaryIconBorder ? 1 : 0);
        TrailingAction trailingAction = this.trailingAction;
        if (trailingAction == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            trailingAction.writeToParcel(dest, flags);
        }
    }
}
