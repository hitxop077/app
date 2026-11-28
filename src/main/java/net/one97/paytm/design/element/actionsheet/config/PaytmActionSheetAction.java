package net.one97.paytm.design.element.actionsheet.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lnet/one97/paytm/design/element/actionsheet/config/PaytmActionSheetAction;", "Landroid/os/Parcelable;", "", "title", "", "iconResId", "LMc/MY3jR;", "actionType", "", "showSeparator", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;LMc/MY3jR;Z)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getTitle", "vo5p9AUA", "Ljava/lang/Integer;", "getIconResId", "()Ljava/lang/Integer;", "gmzPK", "LMc/MY3jR;", "getActionType", "()LMc/MY3jR;", "zYD7SXW6", "Z", "getShowSeparator", "()Z", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmActionSheetAction implements Parcelable {
    public static final Parcelable.Creator<PaytmActionSheetAction> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final Mc.MY3jR actionType;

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
        public final PaytmActionSheetAction[] newArray(int i10) {
            return new PaytmActionSheetAction[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaytmActionSheetAction createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaytmActionSheetAction(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), Mc.MY3jR.valueOf(parcel.readString()), parcel.readInt() != 0);
        }
    }

    public PaytmActionSheetAction(String title, Integer num, Mc.MY3jR actionType, boolean z10) {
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
        if (!(other instanceof PaytmActionSheetAction)) {
            return false;
        }
        PaytmActionSheetAction paytmActionSheetAction = (PaytmActionSheetAction) other;
        return Intrinsics.areEqual(this.title, paytmActionSheetAction.title) && Intrinsics.areEqual(this.iconResId, paytmActionSheetAction.iconResId) && this.actionType == paytmActionSheetAction.actionType && this.showSeparator == paytmActionSheetAction.showSeparator;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Integer num = this.iconResId;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.actionType.hashCode()) * 31) + Boolean.hashCode(this.showSeparator);
    }

    public String toString() {
        return "PaytmActionSheetAction(title=" + this.title + ", iconResId=" + this.iconResId + ", actionType=" + this.actionType + ", showSeparator=" + this.showSeparator + ")";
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
