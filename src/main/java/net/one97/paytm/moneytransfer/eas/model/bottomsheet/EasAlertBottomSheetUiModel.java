package net.one97.paytm.moneytransfer.eas.model.bottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010 J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jz\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u000201J\u0013\u00102\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000201HÖ\u0001J\t\u00106\u001a\u00020\bHÖ\u0001J\u0016\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u000201R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006<"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/EasAlertBottomSheetUiModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Landroid/os/Parcelable;", "stripData", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/StripData;", "showStrip", "", "title", "", "message", "btnCtas", "", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/AlertBottomSheetButton;", "showTimer", "timerEpoc", "", "showCloseBtn", "metaData", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/MetaData;", "<init>", "(Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/StripData;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/Long;ZLnet/one97/paytm/moneytransfer/eas/model/bottomsheet/MetaData;)V", "getStripData", "()Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/StripData;", "getShowStrip", "()Z", "getTitle", "()Ljava/lang/String;", "getMessage", "getBtnCtas", "()Ljava/util/List;", "getShowTimer", "getTimerEpoc", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getShowCloseBtn", "getMetaData", "()Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/MetaData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/StripData;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/Long;ZLnet/one97/paytm/moneytransfer/eas/model/bottomsheet/MetaData;)Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/EasAlertBottomSheetUiModel;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EasAlertBottomSheetUiModel implements IJRDataModel, Parcelable {
    private final List<AlertBottomSheetButton> btnCtas;
    private final String message;
    private final MetaData metaData;
    private final boolean showCloseBtn;
    private final boolean showStrip;
    private final boolean showTimer;
    private final StripData stripData;
    private final Long timerEpoc;
    private final String title;
    public static final Parcelable.Creator<EasAlertBottomSheetUiModel> CREATOR = new MY3jR();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final EasAlertBottomSheetUiModel[] newArray(int i10) {
            return new EasAlertBottomSheetUiModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final EasAlertBottomSheetUiModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            StripData stripDataCreateFromParcel = parcel.readInt() == 0 ? null : StripData.CREATOR.createFromParcel(parcel);
            boolean z10 = true;
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(AlertBottomSheetButton.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new EasAlertBottomSheetUiModel(stripDataCreateFromParcel, z10, string, string2, arrayList, parcel.readInt() != 0, parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0 ? z10 : false, parcel.readInt() != 0 ? MetaData.CREATOR.createFromParcel(parcel) : null);
        }
    }

    public EasAlertBottomSheetUiModel() {
        this(null, false, null, null, null, false, null, false, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EasAlertBottomSheetUiModel copy$default(EasAlertBottomSheetUiModel easAlertBottomSheetUiModel, StripData stripData, boolean z10, String str, String str2, List list, boolean z11, Long l10, boolean z12, MetaData metaData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            stripData = easAlertBottomSheetUiModel.stripData;
        }
        if ((i10 & 2) != 0) {
            z10 = easAlertBottomSheetUiModel.showStrip;
        }
        if ((i10 & 4) != 0) {
            str = easAlertBottomSheetUiModel.title;
        }
        if ((i10 & 8) != 0) {
            str2 = easAlertBottomSheetUiModel.message;
        }
        if ((i10 & 16) != 0) {
            list = easAlertBottomSheetUiModel.btnCtas;
        }
        if ((i10 & 32) != 0) {
            z11 = easAlertBottomSheetUiModel.showTimer;
        }
        if ((i10 & 64) != 0) {
            l10 = easAlertBottomSheetUiModel.timerEpoc;
        }
        if ((i10 & 128) != 0) {
            z12 = easAlertBottomSheetUiModel.showCloseBtn;
        }
        if ((i10 & 256) != 0) {
            metaData = easAlertBottomSheetUiModel.metaData;
        }
        boolean z13 = z12;
        MetaData metaData2 = metaData;
        boolean z14 = z11;
        Long l11 = l10;
        List list2 = list;
        String str3 = str;
        return easAlertBottomSheetUiModel.copy(stripData, z10, str3, str2, list2, z14, l11, z13, metaData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StripData getStripData() {
        return this.stripData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowStrip() {
        return this.showStrip;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<AlertBottomSheetButton> component5() {
        return this.btnCtas;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowTimer() {
        return this.showTimer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getTimerEpoc() {
        return this.timerEpoc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowCloseBtn() {
        return this.showCloseBtn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MetaData getMetaData() {
        return this.metaData;
    }

    public final EasAlertBottomSheetUiModel copy(StripData stripData, boolean showStrip, String title, String message, List<AlertBottomSheetButton> btnCtas, boolean showTimer, Long timerEpoc, boolean showCloseBtn, MetaData metaData) {
        return new EasAlertBottomSheetUiModel(stripData, showStrip, title, message, btnCtas, showTimer, timerEpoc, showCloseBtn, metaData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EasAlertBottomSheetUiModel)) {
            return false;
        }
        EasAlertBottomSheetUiModel easAlertBottomSheetUiModel = (EasAlertBottomSheetUiModel) other;
        return Intrinsics.areEqual(this.stripData, easAlertBottomSheetUiModel.stripData) && this.showStrip == easAlertBottomSheetUiModel.showStrip && Intrinsics.areEqual(this.title, easAlertBottomSheetUiModel.title) && Intrinsics.areEqual(this.message, easAlertBottomSheetUiModel.message) && Intrinsics.areEqual(this.btnCtas, easAlertBottomSheetUiModel.btnCtas) && this.showTimer == easAlertBottomSheetUiModel.showTimer && Intrinsics.areEqual(this.timerEpoc, easAlertBottomSheetUiModel.timerEpoc) && this.showCloseBtn == easAlertBottomSheetUiModel.showCloseBtn && Intrinsics.areEqual(this.metaData, easAlertBottomSheetUiModel.metaData);
    }

    public final List<AlertBottomSheetButton> getBtnCtas() {
        return this.btnCtas;
    }

    public final String getMessage() {
        return this.message;
    }

    public final MetaData getMetaData() {
        return this.metaData;
    }

    public final boolean getShowCloseBtn() {
        return this.showCloseBtn;
    }

    public final boolean getShowStrip() {
        return this.showStrip;
    }

    public final boolean getShowTimer() {
        return this.showTimer;
    }

    public final StripData getStripData() {
        return this.stripData;
    }

    public final Long getTimerEpoc() {
        return this.timerEpoc;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        StripData stripData = this.stripData;
        int iHashCode = (((stripData == null ? 0 : stripData.hashCode()) * 31) + Boolean.hashCode(this.showStrip)) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<AlertBottomSheetButton> list = this.btnCtas;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.showTimer)) * 31;
        Long l10 = this.timerEpoc;
        int iHashCode5 = (((iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31) + Boolean.hashCode(this.showCloseBtn)) * 31;
        MetaData metaData = this.metaData;
        return iHashCode5 + (metaData != null ? metaData.hashCode() : 0);
    }

    public String toString() {
        return "EasAlertBottomSheetUiModel(stripData=" + this.stripData + ", showStrip=" + this.showStrip + ", title=" + this.title + ", message=" + this.message + ", btnCtas=" + this.btnCtas + ", showTimer=" + this.showTimer + ", timerEpoc=" + this.timerEpoc + ", showCloseBtn=" + this.showCloseBtn + ", metaData=" + this.metaData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StripData stripData = this.stripData;
        if (stripData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stripData.writeToParcel(dest, flags);
        }
        dest.writeInt(this.showStrip ? 1 : 0);
        dest.writeString(this.title);
        dest.writeString(this.message);
        List<AlertBottomSheetButton> list = this.btnCtas;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AlertBottomSheetButton> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeInt(this.showTimer ? 1 : 0);
        Long l10 = this.timerEpoc;
        if (l10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l10.longValue());
        }
        dest.writeInt(this.showCloseBtn ? 1 : 0);
        MetaData metaData = this.metaData;
        if (metaData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            metaData.writeToParcel(dest, flags);
        }
    }

    public EasAlertBottomSheetUiModel(StripData stripData, boolean z10, String str, String str2, List<AlertBottomSheetButton> list, boolean z11, Long l10, boolean z12, MetaData metaData) {
        this.stripData = stripData;
        this.showStrip = z10;
        this.title = str;
        this.message = str2;
        this.btnCtas = list;
        this.showTimer = z11;
        this.timerEpoc = l10;
        this.showCloseBtn = z12;
        this.metaData = metaData;
    }

    public /* synthetic */ EasAlertBottomSheetUiModel(StripData stripData, boolean z10, String str, String str2, List list, boolean z11, Long l10, boolean z12, MetaData metaData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : stripData, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? null : l10, (i10 & 128) != 0 ? false : z12, (i10 & 256) != 0 ? null : metaData);
    }
}
