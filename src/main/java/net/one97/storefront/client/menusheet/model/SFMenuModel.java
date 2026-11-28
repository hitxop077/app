package net.one97.storefront.client.menusheet.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0018HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006&"}, d2 = {"Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "Landroid/os/Parcelable;", "actionModelList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "cancelModel", "fragmentTag", "", "bgColor", "<init>", "(Ljava/util/ArrayList;Lnet/one97/storefront/client/menusheet/model/SFActionModel;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getActionModelList", "()Ljava/util/ArrayList;", "getCancelModel", "()Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "getFragmentTag", "()Ljava/lang/String;", "getBgColor", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "CREATOR", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SFMenuModel implements Parcelable {
    private final ArrayList<SFActionModel> actionModelList;
    private final String bgColor;
    private final SFActionModel cancelModel;
    private final String fragmentTag;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.client.menusheet.model.SFMenuModel$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/storefront/client/menusheet/model/SFMenuModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<SFMenuModel> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        public SFMenuModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SFMenuModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SFMenuModel[] newArray(int size) {
            return new SFMenuModel[size];
        }
    }

    public SFMenuModel(ArrayList<SFActionModel> actionModelList, SFActionModel cancelModel, String str, String str2) {
        Intrinsics.checkNotNullParameter(actionModelList, "actionModelList");
        Intrinsics.checkNotNullParameter(cancelModel, "cancelModel");
        this.actionModelList = actionModelList;
        this.cancelModel = cancelModel;
        this.fragmentTag = str;
        this.bgColor = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SFMenuModel copy$default(SFMenuModel sFMenuModel, ArrayList arrayList, SFActionModel sFActionModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = sFMenuModel.actionModelList;
        }
        if ((i10 & 2) != 0) {
            sFActionModel = sFMenuModel.cancelModel;
        }
        if ((i10 & 4) != 0) {
            str = sFMenuModel.fragmentTag;
        }
        if ((i10 & 8) != 0) {
            str2 = sFMenuModel.bgColor;
        }
        return sFMenuModel.copy(arrayList, sFActionModel, str, str2);
    }

    public final ArrayList<SFActionModel> component1() {
        return this.actionModelList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SFActionModel getCancelModel() {
        return this.cancelModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFragmentTag() {
        return this.fragmentTag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    public final SFMenuModel copy(ArrayList<SFActionModel> actionModelList, SFActionModel cancelModel, String fragmentTag, String bgColor) {
        Intrinsics.checkNotNullParameter(actionModelList, "actionModelList");
        Intrinsics.checkNotNullParameter(cancelModel, "cancelModel");
        return new SFMenuModel(actionModelList, cancelModel, fragmentTag, bgColor);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SFMenuModel)) {
            return false;
        }
        SFMenuModel sFMenuModel = (SFMenuModel) other;
        return Intrinsics.areEqual(this.actionModelList, sFMenuModel.actionModelList) && Intrinsics.areEqual(this.cancelModel, sFMenuModel.cancelModel) && Intrinsics.areEqual(this.fragmentTag, sFMenuModel.fragmentTag) && Intrinsics.areEqual(this.bgColor, sFMenuModel.bgColor);
    }

    public final ArrayList<SFActionModel> getActionModelList() {
        return this.actionModelList;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final SFActionModel getCancelModel() {
        return this.cancelModel;
    }

    public final String getFragmentTag() {
        return this.fragmentTag;
    }

    public int hashCode() {
        int iHashCode = ((this.actionModelList.hashCode() * 31) + this.cancelModel.hashCode()) * 31;
        String str = this.fragmentTag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bgColor;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SFMenuModel(actionModelList=" + this.actionModelList + ", cancelModel=" + this.cancelModel + ", fragmentTag=" + this.fragmentTag + ", bgColor=" + this.bgColor + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeTypedList(this.actionModelList);
        parcel.writeParcelable(this.cancelModel, flags);
        parcel.writeString(this.fragmentTag);
        parcel.writeString(this.bgColor);
    }

    public /* synthetic */ SFMenuModel(ArrayList arrayList, SFActionModel sFActionModel, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(arrayList, sFActionModel, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SFMenuModel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(SFActionModel.INSTANCE);
        arrayListCreateTypedArrayList = arrayListCreateTypedArrayList == null ? new ArrayList() : arrayListCreateTypedArrayList;
        SFActionModel sFActionModel = (SFActionModel) parcel.readParcelable(SFActionModel.class.getClassLoader());
        this(arrayListCreateTypedArrayList, sFActionModel == null ? new SFActionModel("", "", "") : sFActionModel, parcel.readString(), parcel.readString());
    }
}
