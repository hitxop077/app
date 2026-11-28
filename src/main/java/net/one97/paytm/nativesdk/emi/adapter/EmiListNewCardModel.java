package net.one97.paytm.nativesdk.emi.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", "Landroid/os/Parcelable;", "cardId", "", "bankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "binResponse", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "fetchCardDetailsResponse", "Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;", "cardDetails", "Lnet/one97/paytm/nativesdk/common/model/CardDetails;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;Lnet/one97/paytm/nativesdk/common/model/CardDetails;)V", "getCardId", "()Ljava/lang/String;", "getBankData", "()Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "getBinResponse", "()Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "getFetchCardDetailsResponse", "()Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;", "getCardDetails", "()Lnet/one97/paytm/nativesdk/common/model/CardDetails;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmiListNewCardModel implements Parcelable {
    private final BankData bankData;
    private final BinResponse binResponse;
    private final CardDetails cardDetails;
    private final String cardId;
    private final FetchCardDetailsResponse fetchCardDetailsResponse;
    public static final Parcelable.Creator<EmiListNewCardModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EmiListNewCardModel> {
        @Override // android.os.Parcelable.Creator
        public final EmiListNewCardModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EmiListNewCardModel(parcel.readString(), (BankData) parcel.readParcelable(EmiListNewCardModel.class.getClassLoader()), (BinResponse) parcel.readSerializable(), (FetchCardDetailsResponse) parcel.readSerializable(), (CardDetails) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        public final EmiListNewCardModel[] newArray(int i10) {
            return new EmiListNewCardModel[i10];
        }
    }

    public EmiListNewCardModel(String cardId, BankData bankData, BinResponse binResponse, FetchCardDetailsResponse fetchCardDetailsResponse, CardDetails cardDetails) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(bankData, "bankData");
        Intrinsics.checkNotNullParameter(binResponse, "binResponse");
        this.cardId = cardId;
        this.bankData = bankData;
        this.binResponse = binResponse;
        this.fetchCardDetailsResponse = fetchCardDetailsResponse;
        this.cardDetails = cardDetails;
    }

    public static /* synthetic */ EmiListNewCardModel copy$default(EmiListNewCardModel emiListNewCardModel, String str, BankData bankData, BinResponse binResponse, FetchCardDetailsResponse fetchCardDetailsResponse, CardDetails cardDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = emiListNewCardModel.cardId;
        }
        if ((i10 & 2) != 0) {
            bankData = emiListNewCardModel.bankData;
        }
        if ((i10 & 4) != 0) {
            binResponse = emiListNewCardModel.binResponse;
        }
        if ((i10 & 8) != 0) {
            fetchCardDetailsResponse = emiListNewCardModel.fetchCardDetailsResponse;
        }
        if ((i10 & 16) != 0) {
            cardDetails = emiListNewCardModel.cardDetails;
        }
        CardDetails cardDetails2 = cardDetails;
        BinResponse binResponse2 = binResponse;
        return emiListNewCardModel.copy(str, bankData, binResponse2, fetchCardDetailsResponse, cardDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BankData getBankData() {
        return this.bankData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BinResponse getBinResponse() {
        return this.binResponse;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FetchCardDetailsResponse getFetchCardDetailsResponse() {
        return this.fetchCardDetailsResponse;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    public final EmiListNewCardModel copy(String cardId, BankData bankData, BinResponse binResponse, FetchCardDetailsResponse fetchCardDetailsResponse, CardDetails cardDetails) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(bankData, "bankData");
        Intrinsics.checkNotNullParameter(binResponse, "binResponse");
        return new EmiListNewCardModel(cardId, bankData, binResponse, fetchCardDetailsResponse, cardDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmiListNewCardModel)) {
            return false;
        }
        EmiListNewCardModel emiListNewCardModel = (EmiListNewCardModel) other;
        return Intrinsics.areEqual(this.cardId, emiListNewCardModel.cardId) && Intrinsics.areEqual(this.bankData, emiListNewCardModel.bankData) && Intrinsics.areEqual(this.binResponse, emiListNewCardModel.binResponse) && Intrinsics.areEqual(this.fetchCardDetailsResponse, emiListNewCardModel.fetchCardDetailsResponse) && Intrinsics.areEqual(this.cardDetails, emiListNewCardModel.cardDetails);
    }

    public final BankData getBankData() {
        return this.bankData;
    }

    public final BinResponse getBinResponse() {
        return this.binResponse;
    }

    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final FetchCardDetailsResponse getFetchCardDetailsResponse() {
        return this.fetchCardDetailsResponse;
    }

    public int hashCode() {
        int iHashCode = ((((this.cardId.hashCode() * 31) + this.bankData.hashCode()) * 31) + this.binResponse.hashCode()) * 31;
        FetchCardDetailsResponse fetchCardDetailsResponse = this.fetchCardDetailsResponse;
        int iHashCode2 = (iHashCode + (fetchCardDetailsResponse == null ? 0 : fetchCardDetailsResponse.hashCode())) * 31;
        CardDetails cardDetails = this.cardDetails;
        return iHashCode2 + (cardDetails != null ? cardDetails.hashCode() : 0);
    }

    public String toString() {
        return "EmiListNewCardModel(cardId=" + this.cardId + ", bankData=" + this.bankData + ", binResponse=" + this.binResponse + ", fetchCardDetailsResponse=" + this.fetchCardDetailsResponse + ", cardDetails=" + this.cardDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cardId);
        dest.writeParcelable(this.bankData, flags);
        dest.writeSerializable(this.binResponse);
        dest.writeSerializable(this.fetchCardDetailsResponse);
        dest.writeSerializable(this.cardDetails);
    }
}
