package com.paytm.android.ebd.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&¨\u0006+"}, d2 = {"Lcom/paytm/android/ebd/data/EBDConfirmBottomSheetData;", "Landroid/os/Parcelable;", "", "bankAccountNumber", Constants.EVENTS_BANK_NAME, "ifsc", "", "isDefaultIfsc", "receiverName", "isReceiverNameBankVerified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "vo5p9AUA", "aXYSYCVY", "gmzPK", "eLbhX59K", "zYD7SXW6", "Z", "ivfTYNl", "()Z", "xINpNt2d", "zDWsfFRp", "fdmP9GD", "osx7Pl0E", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EBDConfirmBottomSheetData implements Parcelable {
    public static final Parcelable.Creator<EBDConfirmBottomSheetData> CREATOR = new MY3jR();
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final boolean isReceiverNameBankVerified;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String ifsc;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String bankAccountNumber;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String bankName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String receiverName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final boolean isDefaultIfsc;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final EBDConfirmBottomSheetData[] newArray(int i10) {
            return new EBDConfirmBottomSheetData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final EBDConfirmBottomSheetData createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
            }
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            return new EBDConfirmBottomSheetData(string, string2, string3, z11, string4, z10);
        }
    }

    public EBDConfirmBottomSheetData(String bankAccountNumber, String bankName, String ifsc, boolean z10, String receiverName, boolean z11) {
        Intrinsics.checkNotNullParameter(bankAccountNumber, "bankAccountNumber");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        this.bankAccountNumber = bankAccountNumber;
        this.bankName = bankName;
        this.ifsc = ifsc;
        this.isDefaultIfsc = z10;
        this.receiverName = receiverName;
        this.isReceiverNameBankVerified = z11;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EBDConfirmBottomSheetData)) {
            return false;
        }
        EBDConfirmBottomSheetData eBDConfirmBottomSheetData = (EBDConfirmBottomSheetData) other;
        return Intrinsics.areEqual(this.bankAccountNumber, eBDConfirmBottomSheetData.bankAccountNumber) && Intrinsics.areEqual(this.bankName, eBDConfirmBottomSheetData.bankName) && Intrinsics.areEqual(this.ifsc, eBDConfirmBottomSheetData.ifsc) && this.isDefaultIfsc == eBDConfirmBottomSheetData.isDefaultIfsc && Intrinsics.areEqual(this.receiverName, eBDConfirmBottomSheetData.receiverName) && this.isReceiverNameBankVerified == eBDConfirmBottomSheetData.isReceiverNameBankVerified;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getBankAccountNumber() {
        return this.bankAccountNumber;
    }

    public int hashCode() {
        return (((((((((this.bankAccountNumber.hashCode() * 31) + this.bankName.hashCode()) * 31) + this.ifsc.hashCode()) * 31) + Boolean.hashCode(this.isDefaultIfsc)) * 31) + this.receiverName.hashCode()) * 31) + Boolean.hashCode(this.isReceiverNameBankVerified);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final boolean getIsDefaultIfsc() {
        return this.isDefaultIfsc;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final boolean getIsReceiverNameBankVerified() {
        return this.isReceiverNameBankVerified;
    }

    public String toString() {
        return "EBDConfirmBottomSheetData(bankAccountNumber=" + this.bankAccountNumber + ", bankName=" + this.bankName + ", ifsc=" + this.ifsc + ", isDefaultIfsc=" + this.isDefaultIfsc + ", receiverName=" + this.receiverName + ", isReceiverNameBankVerified=" + this.isReceiverNameBankVerified + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bankAccountNumber);
        dest.writeString(this.bankName);
        dest.writeString(this.ifsc);
        dest.writeInt(this.isDefaultIfsc ? 1 : 0);
        dest.writeString(this.receiverName);
        dest.writeInt(this.isReceiverNameBankVerified ? 1 : 0);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getReceiverName() {
        return this.receiverName;
    }
}
