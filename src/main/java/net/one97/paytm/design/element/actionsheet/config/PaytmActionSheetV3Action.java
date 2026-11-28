package net.one97.paytm.design.element.actionsheet.config;

import Mc.RFQ3AA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lnet/one97/paytm/design/element/actionsheet/config/PaytmActionSheetV3Action;", "Landroid/os/Parcelable;", "", "title", "", "iconResId", "LMc/RFQ3AA8;", "actionType", "", "showSeparator", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;LMc/RFQ3AA8;Z)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getTitle", "vo5p9AUA", "Ljava/lang/Integer;", "getIconResId", "()Ljava/lang/Integer;", "gmzPK", "LMc/RFQ3AA8;", "getActionType", "()LMc/RFQ3AA8;", "zYD7SXW6", "Z", "getShowSeparator", "()Z", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmActionSheetV3Action implements Parcelable {
    public static final Parcelable.Creator<PaytmActionSheetV3Action> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final RFQ3AA8 actionType;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final Integer iconResId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final boolean showSeparator;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaytmActionSheetV3Action[] newArray(int i10) {
            return new PaytmActionSheetV3Action[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaytmActionSheetV3Action createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaytmActionSheetV3Action(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), RFQ3AA8.valueOf(parcel.readString()), parcel.readInt() != 0);
        }
    }

    public PaytmActionSheetV3Action(String title, Integer num, RFQ3AA8 actionType, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.title = title;
        this.iconResId = num;
        this.actionType = actionType;
        this.showSeparator = z10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmActionSheetV3Action)) {
            return false;
        }
        PaytmActionSheetV3Action paytmActionSheetV3Action = (PaytmActionSheetV3Action) other;
        return Intrinsics.areEqual(this.title, paytmActionSheetV3Action.title) && Intrinsics.areEqual(this.iconResId, paytmActionSheetV3Action.iconResId) && this.actionType == paytmActionSheetV3Action.actionType && this.showSeparator == paytmActionSheetV3Action.showSeparator;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Integer num = this.iconResId;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.actionType.hashCode()) * 31) + Boolean.hashCode(this.showSeparator);
    }

    public String toString() {
        return "PaytmActionSheetV3Action(title=" + this.title + ", iconResId=" + this.iconResId + ", actionType=" + this.actionType + ", showSeparator=" + this.showSeparator + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        Integer num = this.iconResId;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.actionType.name());
        dest.writeInt(this.showSeparator ? 1 : 0);
    }
}
