package net.one97.paytm.moneytransfer.eas_revamp.models.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ\u001a\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b2\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b4\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b6\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b\r\u00109R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b:\u00108\u001a\u0004\b\u000e\u00109R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010>¨\u0006A"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/models/ui/TransactionDetailUIModel;", "Landroid/os/Parcelable;", "", "amount", "message", "internationalAmount", "", "expiryTimestampMillis", "consentText", "errorMessage", "calculatedString", "currencyCode", "", "isAmountEditable", "isAddMessageVisible", "", "minLimit", SFMiYa.WX_MAX_LIMIT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Double;Ljava/lang/Double;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getAmount", "vo5p9AUA", "getMessage", "gmzPK", "getInternationalAmount", "zYD7SXW6", "Ljava/lang/Long;", "getExpiryTimestampMillis", "()Ljava/lang/Long;", "xINpNt2d", "getConsentText", "fdmP9GD", "getErrorMessage", "vskcqLTQ", "getCalculatedString", "pz7TsV", "getCurrencyCode", "dNE3s", "Z", "()Z", "i2VlO", "zigsCJW", "Ljava/lang/Double;", "getMinLimit", "()Ljava/lang/Double;", "ca3iT", "getMaxLimit", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionDetailUIModel implements Parcelable {
    public static final Parcelable.Creator<TransactionDetailUIModel> CREATOR = new MY3jR();
    public static final int bBHqyf = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public final Double maxLimit;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final boolean isAmountEditable;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String internationalAmount;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final boolean isAddMessageVisible;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String amount;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final String currencyCode;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String calculatedString;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String consentText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final Long expiryTimestampMillis;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public final Double minLimit;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final TransactionDetailUIModel[] newArray(int i10) {
            return new TransactionDetailUIModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final TransactionDetailUIModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TransactionDetailUIModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }
    }

    public TransactionDetailUIModel(String amount, String str, String str2, Long l10, String str3, String str4, String str5, String currencyCode, boolean z10, boolean z11, Double d10, Double d11) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        this.amount = amount;
        this.message = str;
        this.internationalAmount = str2;
        this.expiryTimestampMillis = l10;
        this.consentText = str3;
        this.errorMessage = str4;
        this.calculatedString = str5;
        this.currencyCode = currencyCode;
        this.isAmountEditable = z10;
        this.isAddMessageVisible = z11;
        this.minLimit = d10;
        this.maxLimit = d11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionDetailUIModel)) {
            return false;
        }
        TransactionDetailUIModel transactionDetailUIModel = (TransactionDetailUIModel) other;
        return Intrinsics.areEqual(this.amount, transactionDetailUIModel.amount) && Intrinsics.areEqual(this.message, transactionDetailUIModel.message) && Intrinsics.areEqual(this.internationalAmount, transactionDetailUIModel.internationalAmount) && Intrinsics.areEqual(this.expiryTimestampMillis, transactionDetailUIModel.expiryTimestampMillis) && Intrinsics.areEqual(this.consentText, transactionDetailUIModel.consentText) && Intrinsics.areEqual(this.errorMessage, transactionDetailUIModel.errorMessage) && Intrinsics.areEqual(this.calculatedString, transactionDetailUIModel.calculatedString) && Intrinsics.areEqual(this.currencyCode, transactionDetailUIModel.currencyCode) && this.isAmountEditable == transactionDetailUIModel.isAmountEditable && this.isAddMessageVisible == transactionDetailUIModel.isAddMessageVisible && Intrinsics.areEqual((Object) this.minLimit, (Object) transactionDetailUIModel.minLimit) && Intrinsics.areEqual((Object) this.maxLimit, (Object) transactionDetailUIModel.maxLimit);
    }

    public int hashCode() {
        int iHashCode = this.amount.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.internationalAmount;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.expiryTimestampMillis;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.consentText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorMessage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.calculatedString;
        int iHashCode7 = (((((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.currencyCode.hashCode()) * 31) + Boolean.hashCode(this.isAmountEditable)) * 31) + Boolean.hashCode(this.isAddMessageVisible)) * 31;
        Double d10 = this.minLimit;
        int iHashCode8 = (iHashCode7 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.maxLimit;
        return iHashCode8 + (d11 != null ? d11.hashCode() : 0);
    }

    public String toString() {
        return "TransactionDetailUIModel(amount=" + this.amount + ", message=" + this.message + ", internationalAmount=" + this.internationalAmount + ", expiryTimestampMillis=" + this.expiryTimestampMillis + ", consentText=" + this.consentText + ", errorMessage=" + this.errorMessage + ", calculatedString=" + this.calculatedString + ", currencyCode=" + this.currencyCode + ", isAmountEditable=" + this.isAmountEditable + ", isAddMessageVisible=" + this.isAddMessageVisible + ", minLimit=" + this.minLimit + ", maxLimit=" + this.maxLimit + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.amount);
        dest.writeString(this.message);
        dest.writeString(this.internationalAmount);
        Long l10 = this.expiryTimestampMillis;
        if (l10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l10.longValue());
        }
        dest.writeString(this.consentText);
        dest.writeString(this.errorMessage);
        dest.writeString(this.calculatedString);
        dest.writeString(this.currencyCode);
        dest.writeInt(this.isAmountEditable ? 1 : 0);
        dest.writeInt(this.isAddMessageVisible ? 1 : 0);
        Double d10 = this.minLimit;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        Double d11 = this.maxLimit;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
    }
}
