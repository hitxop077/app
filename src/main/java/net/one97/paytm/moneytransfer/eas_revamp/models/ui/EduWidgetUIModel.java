package net.one97.paytm.moneytransfer.eas_revamp.models.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR'\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR'\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/models/ui/EduWidgetUIModel;", "Landroid/os/Parcelable;", "Lkotlin/Pair;", "", "", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "background", "msg", "msgId", "bgInProfile", "<init>", "(Lkotlin/Pair;Lkotlin/Pair;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Lkotlin/Pair;", "aXYSYCVY", "()Lkotlin/Pair;", "vo5p9AUA", "eszJ2B0a", "gmzPK", "Ljava/lang/String;", "eLbhX59K", "zYD7SXW6", "zDWsfFRp", "xINpNt2d", "Ljava/lang/Integer;", "getBgInProfile", "()Ljava/lang/Integer;", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EduWidgetUIModel implements Parcelable {
    public static final Parcelable.Creator<EduWidgetUIModel> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String msg;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final Pair icon;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final Pair background;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final Integer bgInProfile;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String msgId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final EduWidgetUIModel[] newArray(int i10) {
            return new EduWidgetUIModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final EduWidgetUIModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EduWidgetUIModel((Pair) parcel.readSerializable(), (Pair) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }
    }

    public EduWidgetUIModel(Pair icon, Pair background, String msg, String str, Integer num) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.icon = icon;
        this.background = background;
        this.msg = msg;
        this.msgId = str;
        this.bgInProfile = num;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Pair getIcon() {
        return this.icon;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EduWidgetUIModel)) {
            return false;
        }
        EduWidgetUIModel eduWidgetUIModel = (EduWidgetUIModel) other;
        return Intrinsics.areEqual(this.icon, eduWidgetUIModel.icon) && Intrinsics.areEqual(this.background, eduWidgetUIModel.background) && Intrinsics.areEqual(this.msg, eduWidgetUIModel.msg) && Intrinsics.areEqual(this.msgId, eduWidgetUIModel.msgId) && Intrinsics.areEqual(this.bgInProfile, eduWidgetUIModel.bgInProfile);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Pair getBackground() {
        return this.background;
    }

    public int hashCode() {
        int iHashCode = ((((this.icon.hashCode() * 31) + this.background.hashCode()) * 31) + this.msg.hashCode()) * 31;
        String str = this.msgId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.bgInProfile;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "EduWidgetUIModel(icon=" + this.icon + ", background=" + this.background + ", msg=" + this.msg + ", msgId=" + this.msgId + ", bgInProfile=" + this.bgInProfile + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.icon);
        dest.writeSerializable(this.background);
        dest.writeString(this.msg);
        dest.writeString(this.msgId);
        Integer num = this.bgInProfile;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getMsgId() {
        return this.msgId;
    }
}
