package net.one97.paytm.moneytransfer.eas.model.bottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p713xf.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0097\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010!J\u0010\u0010,\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b.\u0010*J\u0012\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010!J\u0012\u00100\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b0\u00101J \u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b4\u0010!J\u0010\u00105\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b5\u0010\u001fJ\u001a\u00108\u001a\u00020\r2\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010:\u001a\u0004\b;\u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\b<\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b=\u0010!R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bA\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010@\u001a\u0004\bB\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010C\u001a\u0004\bD\u0010*R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\bE\u0010!R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bG\u0010-R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010C\u001a\u0004\b\u0012\u0010*R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010:\u001a\u0004\bH\u0010!R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010I\u001a\u0004\bJ\u00101¨\u0006K"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Landroid/os/Parcelable;", "", "type", "title", "message", "", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/AlertBottomSheetButton;", "btnCtas", "", "bannerColor", "alertIconDrawable", "", "showAlertIcon", "errorCode", "Lkf/MY3jR$AAnYcst;", "easErrorType", "isCancellable", "cancelAction", "Lxf/N1vNRFSd;", "headerImageResource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Lkf/MY3jR$AAnYcst;ZLjava/lang/String;Lxf/N1vNRFSd;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "()Ljava/lang/Integer;", "component6", "component7", "()Z", "component8", "component9", "()Lkf/MY3jR$AAnYcst;", "component10", "component11", "component12", "()Lxf/N1vNRFSd;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Lkf/MY3jR$AAnYcst;ZLjava/lang/String;Lxf/N1vNRFSd;)Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "getTitle", "getMessage", "Ljava/util/List;", "getBtnCtas", "Ljava/lang/Integer;", "getBannerColor", "getAlertIconDrawable", "Z", "getShowAlertIcon", "getErrorCode", "Lkf/MY3jR$AAnYcst;", "getEasErrorType", "getCancelAction", "Lxf/N1vNRFSd;", "getHeaderImageResource", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PreSelectionAlertUiModel implements IJRDataModel, Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<PreSelectionAlertUiModel> CREATOR = new MY3jR();
    private final Integer alertIconDrawable;
    private final Integer bannerColor;
    private final List<AlertBottomSheetButton> btnCtas;
    private final String cancelAction;
    private final kf.MY3jR.AAnYcst easErrorType;
    private final String errorCode;
    private final N1vNRFSd headerImageResource;
    private final boolean isCancellable;
    private final String message;
    private final boolean showAlertIcon;
    private final String title;
    private final String type;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PreSelectionAlertUiModel[] newArray(int i10) {
            return new PreSelectionAlertUiModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PreSelectionAlertUiModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(AlertBottomSheetButton.CREATOR.createFromParcel(parcel));
                }
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            boolean z10 = true;
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            return new PreSelectionAlertUiModel(string, string2, string3, arrayList, numValueOf, numValueOf2, z10, parcel.readString(), kf.MY3jR.AAnYcst.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readString(), (N1vNRFSd) parcel.readValue(PreSelectionAlertUiModel.class.getClassLoader()));
        }
    }

    public PreSelectionAlertUiModel() {
        this(null, null, null, null, null, null, false, null, null, false, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreSelectionAlertUiModel copy$default(PreSelectionAlertUiModel preSelectionAlertUiModel, String str, String str2, String str3, List list, Integer num, Integer num2, boolean z10, String str4, kf.MY3jR.AAnYcst aAnYcst, boolean z11, String str5, N1vNRFSd n1vNRFSd, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = preSelectionAlertUiModel.type;
        }
        if ((i10 & 2) != 0) {
            str2 = preSelectionAlertUiModel.title;
        }
        if ((i10 & 4) != 0) {
            str3 = preSelectionAlertUiModel.message;
        }
        if ((i10 & 8) != 0) {
            list = preSelectionAlertUiModel.btnCtas;
        }
        if ((i10 & 16) != 0) {
            num = preSelectionAlertUiModel.bannerColor;
        }
        if ((i10 & 32) != 0) {
            num2 = preSelectionAlertUiModel.alertIconDrawable;
        }
        if ((i10 & 64) != 0) {
            z10 = preSelectionAlertUiModel.showAlertIcon;
        }
        if ((i10 & 128) != 0) {
            str4 = preSelectionAlertUiModel.errorCode;
        }
        if ((i10 & 256) != 0) {
            aAnYcst = preSelectionAlertUiModel.easErrorType;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z11 = preSelectionAlertUiModel.isCancellable;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str5 = preSelectionAlertUiModel.cancelAction;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            n1vNRFSd = preSelectionAlertUiModel.headerImageResource;
        }
        String str6 = str5;
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        kf.MY3jR.AAnYcst aAnYcst2 = aAnYcst;
        boolean z12 = z11;
        boolean z13 = z10;
        String str7 = str4;
        Integer num3 = num;
        Integer num4 = num2;
        return preSelectionAlertUiModel.copy(str, str2, str3, list, num3, num4, z13, str7, aAnYcst2, z12, str6, n1vNRFSd2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsCancellable() {
        return this.isCancellable;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCancelAction() {
        return this.cancelAction;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final N1vNRFSd getHeaderImageResource() {
        return this.headerImageResource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<AlertBottomSheetButton> component4() {
        return this.btnCtas;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBannerColor() {
        return this.bannerColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getAlertIconDrawable() {
        return this.alertIconDrawable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowAlertIcon() {
        return this.showAlertIcon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final kf.MY3jR.AAnYcst getEasErrorType() {
        return this.easErrorType;
    }

    public final PreSelectionAlertUiModel copy(String type, String title, String message, List<AlertBottomSheetButton> btnCtas, Integer bannerColor, Integer alertIconDrawable, boolean showAlertIcon, String errorCode, kf.MY3jR.AAnYcst easErrorType, boolean isCancellable, String cancelAction, N1vNRFSd headerImageResource) {
        Intrinsics.checkNotNullParameter(easErrorType, "easErrorType");
        return new PreSelectionAlertUiModel(type, title, message, btnCtas, bannerColor, alertIconDrawable, showAlertIcon, errorCode, easErrorType, isCancellable, cancelAction, headerImageResource);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreSelectionAlertUiModel)) {
            return false;
        }
        PreSelectionAlertUiModel preSelectionAlertUiModel = (PreSelectionAlertUiModel) other;
        return Intrinsics.areEqual(this.type, preSelectionAlertUiModel.type) && Intrinsics.areEqual(this.title, preSelectionAlertUiModel.title) && Intrinsics.areEqual(this.message, preSelectionAlertUiModel.message) && Intrinsics.areEqual(this.btnCtas, preSelectionAlertUiModel.btnCtas) && Intrinsics.areEqual(this.bannerColor, preSelectionAlertUiModel.bannerColor) && Intrinsics.areEqual(this.alertIconDrawable, preSelectionAlertUiModel.alertIconDrawable) && this.showAlertIcon == preSelectionAlertUiModel.showAlertIcon && Intrinsics.areEqual(this.errorCode, preSelectionAlertUiModel.errorCode) && this.easErrorType == preSelectionAlertUiModel.easErrorType && this.isCancellable == preSelectionAlertUiModel.isCancellable && Intrinsics.areEqual(this.cancelAction, preSelectionAlertUiModel.cancelAction) && Intrinsics.areEqual(this.headerImageResource, preSelectionAlertUiModel.headerImageResource);
    }

    public final Integer getAlertIconDrawable() {
        return this.alertIconDrawable;
    }

    public final Integer getBannerColor() {
        return this.bannerColor;
    }

    public final List<AlertBottomSheetButton> getBtnCtas() {
        return this.btnCtas;
    }

    public final String getCancelAction() {
        return this.cancelAction;
    }

    public final kf.MY3jR.AAnYcst getEasErrorType() {
        return this.easErrorType;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final N1vNRFSd getHeaderImageResource() {
        return this.headerImageResource;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getShowAlertIcon() {
        return this.showAlertIcon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<AlertBottomSheetButton> list = this.btnCtas;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.bannerColor;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.alertIconDrawable;
        int iHashCode6 = (((iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.showAlertIcon)) * 31;
        String str4 = this.errorCode;
        int iHashCode7 = (((((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.easErrorType.hashCode()) * 31) + Boolean.hashCode(this.isCancellable)) * 31;
        String str5 = this.cancelAction;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        N1vNRFSd n1vNRFSd = this.headerImageResource;
        return iHashCode8 + (n1vNRFSd != null ? n1vNRFSd.hashCode() : 0);
    }

    public final boolean isCancellable() {
        return this.isCancellable;
    }

    public String toString() {
        return "PreSelectionAlertUiModel(type=" + this.type + ", title=" + this.title + ", message=" + this.message + ", btnCtas=" + this.btnCtas + ", bannerColor=" + this.bannerColor + ", alertIconDrawable=" + this.alertIconDrawable + ", showAlertIcon=" + this.showAlertIcon + ", errorCode=" + this.errorCode + ", easErrorType=" + this.easErrorType + ", isCancellable=" + this.isCancellable + ", cancelAction=" + this.cancelAction + ", headerImageResource=" + this.headerImageResource + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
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
        Integer num = this.bannerColor;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.alertIconDrawable;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.showAlertIcon ? 1 : 0);
        dest.writeString(this.errorCode);
        dest.writeString(this.easErrorType.name());
        dest.writeInt(this.isCancellable ? 1 : 0);
        dest.writeString(this.cancelAction);
        dest.writeValue(this.headerImageResource);
    }

    public PreSelectionAlertUiModel(String str, String str2, String str3, List<AlertBottomSheetButton> list, Integer num, Integer num2, boolean z10, String str4, kf.MY3jR.AAnYcst easErrorType, boolean z11, String str5, N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(easErrorType, "easErrorType");
        this.type = str;
        this.title = str2;
        this.message = str3;
        this.btnCtas = list;
        this.bannerColor = num;
        this.alertIconDrawable = num2;
        this.showAlertIcon = z10;
        this.errorCode = str4;
        this.easErrorType = easErrorType;
        this.isCancellable = z11;
        this.cancelAction = str5;
        this.headerImageResource = n1vNRFSd;
    }

    public /* synthetic */ PreSelectionAlertUiModel(String str, String str2, String str3, List list, Integer num, Integer num2, boolean z10, String str4, kf.MY3jR.AAnYcst aAnYcst, boolean z11, String str5, N1vNRFSd n1vNRFSd, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : list, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : num2, (i10 & 64) != 0 ? true : z10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? kf.MY3jR.AAnYcst.PRE_SELECTION_BOTTOMSHEET : aAnYcst, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? z11 : true, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : n1vNRFSd);
    }
}
