package com.paytmbank.ppssdk.model;

import M8.DuA2vx;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006#"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSInternationalTxnDetails;", "Landroid/os/Parcelable;", "foreignAmount", "", "foreignCurrency", "paymentDetails", "", "Lcom/paytmbank/ppssdk/model/BankPPSPairDetails;", "convertedDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getForeignAmount", "()Ljava/lang/String;", "getForeignCurrency", "getPaymentDetails", "()Ljava/util/List;", "getConvertedDetails", "component1", "component2", "component3", "component4", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSInternationalTxnDetails implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSInternationalTxnDetails> CREATOR = new DuA2vx();
    private final List<BankPPSPairDetails> convertedDetails;
    private final String foreignAmount;
    private final String foreignCurrency;
    private final List<BankPPSPairDetails> paymentDetails;

    public BankPPSInternationalTxnDetails(String foreignAmount, String foreignCurrency, List<BankPPSPairDetails> paymentDetails, List<BankPPSPairDetails> convertedDetails) {
        Intrinsics.checkNotNullParameter(foreignAmount, "foreignAmount");
        Intrinsics.checkNotNullParameter(foreignCurrency, "foreignCurrency");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(convertedDetails, "convertedDetails");
        this.foreignAmount = foreignAmount;
        this.foreignCurrency = foreignCurrency;
        this.paymentDetails = paymentDetails;
        this.convertedDetails = convertedDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankPPSInternationalTxnDetails copy$default(BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, String str, String str2, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSInternationalTxnDetails.foreignAmount;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSInternationalTxnDetails.foreignCurrency;
        }
        if ((i10 & 4) != 0) {
            list = bankPPSInternationalTxnDetails.paymentDetails;
        }
        if ((i10 & 8) != 0) {
            list2 = bankPPSInternationalTxnDetails.convertedDetails;
        }
        return bankPPSInternationalTxnDetails.copy(str, str2, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getForeignAmount() {
        return this.foreignAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getForeignCurrency() {
        return this.foreignCurrency;
    }

    public final List<BankPPSPairDetails> component3() {
        return this.paymentDetails;
    }

    public final List<BankPPSPairDetails> component4() {
        return this.convertedDetails;
    }

    public final BankPPSInternationalTxnDetails copy(String foreignAmount, String foreignCurrency, List<BankPPSPairDetails> paymentDetails, List<BankPPSPairDetails> convertedDetails) {
        Intrinsics.checkNotNullParameter(foreignAmount, "foreignAmount");
        Intrinsics.checkNotNullParameter(foreignCurrency, "foreignCurrency");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(convertedDetails, "convertedDetails");
        return new BankPPSInternationalTxnDetails(foreignAmount, foreignCurrency, paymentDetails, convertedDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSInternationalTxnDetails)) {
            return false;
        }
        BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails = (BankPPSInternationalTxnDetails) other;
        return Intrinsics.areEqual(this.foreignAmount, bankPPSInternationalTxnDetails.foreignAmount) && Intrinsics.areEqual(this.foreignCurrency, bankPPSInternationalTxnDetails.foreignCurrency) && Intrinsics.areEqual(this.paymentDetails, bankPPSInternationalTxnDetails.paymentDetails) && Intrinsics.areEqual(this.convertedDetails, bankPPSInternationalTxnDetails.convertedDetails);
    }

    public final List<BankPPSPairDetails> getConvertedDetails() {
        return this.convertedDetails;
    }

    public final String getForeignAmount() {
        return this.foreignAmount;
    }

    public final String getForeignCurrency() {
        return this.foreignCurrency;
    }

    public final List<BankPPSPairDetails> getPaymentDetails() {
        return this.paymentDetails;
    }

    public int hashCode() {
        return this.convertedDetails.hashCode() + ((this.paymentDetails.hashCode() + ((this.foreignCurrency.hashCode() + (this.foreignAmount.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "BankPPSInternationalTxnDetails(foreignAmount=" + this.foreignAmount + ", foreignCurrency=" + this.foreignCurrency + ", paymentDetails=" + this.paymentDetails + ", convertedDetails=" + this.convertedDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.foreignAmount);
        dest.writeString(this.foreignCurrency);
        List<BankPPSPairDetails> list = this.paymentDetails;
        dest.writeInt(list.size());
        Iterator<BankPPSPairDetails> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        List<BankPPSPairDetails> list2 = this.convertedDetails;
        dest.writeInt(list2.size());
        Iterator<BankPPSPairDetails> it3 = list2.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
    }
}
