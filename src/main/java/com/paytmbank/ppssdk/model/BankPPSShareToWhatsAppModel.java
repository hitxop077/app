package com.paytmbank.ppssdk.model;

import M8.IJQvNt;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSShareToWhatsAppModel;", "Landroid/os/Parcelable;", "userDetails", "Lcom/paytmbank/ppssdk/model/BankPPSUserModel;", "bitmapUri", "Landroid/net/Uri;", "shareableMsg", "", "bankPPSSourceVertical", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;", "<init>", "(Lcom/paytmbank/ppssdk/model/BankPPSUserModel;Landroid/net/Uri;Ljava/lang/String;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;)V", "getUserDetails", "()Lcom/paytmbank/ppssdk/model/BankPPSUserModel;", "getBitmapUri", "()Landroid/net/Uri;", "getShareableMsg", "()Ljava/lang/String;", "getBankPPSSourceVertical", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSShareToWhatsAppModel implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSShareToWhatsAppModel> CREATOR = new IJQvNt();
    private final BankPPSSourceVertical bankPPSSourceVertical;
    private final Uri bitmapUri;
    private final String shareableMsg;
    private final BankPPSUserModel userDetails;

    public BankPPSShareToWhatsAppModel(BankPPSUserModel userDetails, Uri uri, String str, BankPPSSourceVertical bankPPSSourceVertical) {
        Intrinsics.checkNotNullParameter(userDetails, "userDetails");
        this.userDetails = userDetails;
        this.bitmapUri = uri;
        this.shareableMsg = str;
        this.bankPPSSourceVertical = bankPPSSourceVertical;
    }

    public static /* synthetic */ BankPPSShareToWhatsAppModel copy$default(BankPPSShareToWhatsAppModel bankPPSShareToWhatsAppModel, BankPPSUserModel bankPPSUserModel, Uri uri, String str, BankPPSSourceVertical bankPPSSourceVertical, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bankPPSUserModel = bankPPSShareToWhatsAppModel.userDetails;
        }
        if ((i10 & 2) != 0) {
            uri = bankPPSShareToWhatsAppModel.bitmapUri;
        }
        if ((i10 & 4) != 0) {
            str = bankPPSShareToWhatsAppModel.shareableMsg;
        }
        if ((i10 & 8) != 0) {
            bankPPSSourceVertical = bankPPSShareToWhatsAppModel.bankPPSSourceVertical;
        }
        return bankPPSShareToWhatsAppModel.copy(bankPPSUserModel, uri, str, bankPPSSourceVertical);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BankPPSUserModel getUserDetails() {
        return this.userDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Uri getBitmapUri() {
        return this.bitmapUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShareableMsg() {
        return this.shareableMsg;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BankPPSSourceVertical getBankPPSSourceVertical() {
        return this.bankPPSSourceVertical;
    }

    public final BankPPSShareToWhatsAppModel copy(BankPPSUserModel userDetails, Uri bitmapUri, String shareableMsg, BankPPSSourceVertical bankPPSSourceVertical) {
        Intrinsics.checkNotNullParameter(userDetails, "userDetails");
        return new BankPPSShareToWhatsAppModel(userDetails, bitmapUri, shareableMsg, bankPPSSourceVertical);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSShareToWhatsAppModel)) {
            return false;
        }
        BankPPSShareToWhatsAppModel bankPPSShareToWhatsAppModel = (BankPPSShareToWhatsAppModel) other;
        return Intrinsics.areEqual(this.userDetails, bankPPSShareToWhatsAppModel.userDetails) && Intrinsics.areEqual(this.bitmapUri, bankPPSShareToWhatsAppModel.bitmapUri) && Intrinsics.areEqual(this.shareableMsg, bankPPSShareToWhatsAppModel.shareableMsg) && this.bankPPSSourceVertical == bankPPSShareToWhatsAppModel.bankPPSSourceVertical;
    }

    public final BankPPSSourceVertical getBankPPSSourceVertical() {
        return this.bankPPSSourceVertical;
    }

    public final Uri getBitmapUri() {
        return this.bitmapUri;
    }

    public final String getShareableMsg() {
        return this.shareableMsg;
    }

    public final BankPPSUserModel getUserDetails() {
        return this.userDetails;
    }

    public int hashCode() {
        int iHashCode = this.userDetails.hashCode() * 31;
        Uri uri = this.bitmapUri;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        String str = this.shareableMsg;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        BankPPSSourceVertical bankPPSSourceVertical = this.bankPPSSourceVertical;
        return iHashCode3 + (bankPPSSourceVertical != null ? bankPPSSourceVertical.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.userDetails.writeToParcel(dest, flags);
        dest.writeParcelable(this.bitmapUri, flags);
        dest.writeString(this.shareableMsg);
        BankPPSSourceVertical bankPPSSourceVertical = this.bankPPSSourceVertical;
        if (bankPPSSourceVertical == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSSourceVertical.writeToParcel(dest, flags);
        }
    }

    public String toString() {
        return unxpZGuGQEiNMG.KAOHRFEqH + this.userDetails + ", bitmapUri=" + this.bitmapUri + ", shareableMsg=" + this.shareableMsg + ", bankPPSSourceVertical=" + this.bankPPSSourceVertical + ")";
    }
}
