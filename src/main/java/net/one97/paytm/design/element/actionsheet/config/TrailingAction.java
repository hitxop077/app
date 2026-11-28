package net.one97.paytm.design.element.actionsheet.config;

import Mc.LNd998w;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lnet/one97/paytm/design/element/actionsheet/config/TrailingAction;", "Landroid/os/Parcelable;", "", "secondaryIconResId", "", "linkText", "LMc/LNd998w;", "trailingIconPos", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;LMc/LNd998w;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/Integer;", "getSecondaryIconResId", "()Ljava/lang/Integer;", "vo5p9AUA", "Ljava/lang/String;", "getLinkText", "gmzPK", "LMc/LNd998w;", "getTrailingIconPos", "()LMc/LNd998w;", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TrailingAction implements Parcelable {
    public static final Parcelable.Creator<TrailingAction> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final LNd998w trailingIconPos;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final Integer secondaryIconResId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String linkText;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final TrailingAction[] newArray(int i10) {
            return new TrailingAction[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final TrailingAction createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TrailingAction(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), LNd998w.valueOf(parcel.readString()));
        }
    }

    public TrailingAction(Integer num, String str, LNd998w trailingIconPos) {
        Intrinsics.checkNotNullParameter(trailingIconPos, "trailingIconPos");
        this.secondaryIconResId = num;
        this.linkText = str;
        this.trailingIconPos = trailingIconPos;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrailingAction)) {
            return false;
        }
        TrailingAction trailingAction = (TrailingAction) other;
        return Intrinsics.areEqual(this.secondaryIconResId, trailingAction.secondaryIconResId) && Intrinsics.areEqual(this.linkText, trailingAction.linkText) && this.trailingIconPos == trailingAction.trailingIconPos;
    }

    public int hashCode() {
        Integer num = this.secondaryIconResId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.linkText;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.trailingIconPos.hashCode();
    }

    public String toString() {
        return "TrailingAction(secondaryIconResId=" + this.secondaryIconResId + ", linkText=" + this.linkText + ", trailingIconPos=" + this.trailingIconPos + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, jGfEYZZVjlBl.JLHNFU);
        Integer num = this.secondaryIconResId;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.linkText);
        dest.writeString(this.trailingIconPos.name());
    }
}
