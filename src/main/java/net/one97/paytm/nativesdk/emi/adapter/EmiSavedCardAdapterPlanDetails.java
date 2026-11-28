package net.one97.paytm.nativesdk.emi.adapter;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails;", "", "<init>", "()V", "SubventionPlanDetails", "StandardPlanDetails", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails$StandardPlanDetails;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails$SubventionPlanDetails;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class EmiSavedCardAdapterPlanDetails {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J:\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails$StandardPlanDetails;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails;", "issuingBank", "", "cardType", "convFee", "", "paymentOffers", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;)V", "getIssuingBank", "()Ljava/lang/String;", "getCardType", "getConvFee", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPaymentOffers", "()Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;)Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails$StandardPlanDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StandardPlanDetails extends EmiSavedCardAdapterPlanDetails {
        public static final int $stable = 8;
        private final String cardType;
        private final Double convFee;
        private final String issuingBank;
        private final ApplyPromoResponse.PaymentOffer paymentOffers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StandardPlanDetails(String issuingBank, String cardType, Double d10, ApplyPromoResponse.PaymentOffer paymentOffer) {
            super(null);
            Intrinsics.checkNotNullParameter(issuingBank, "issuingBank");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            this.issuingBank = issuingBank;
            this.cardType = cardType;
            this.convFee = d10;
            this.paymentOffers = paymentOffer;
        }

        public static /* synthetic */ StandardPlanDetails copy$default(StandardPlanDetails standardPlanDetails, String str, String str2, Double d10, ApplyPromoResponse.PaymentOffer paymentOffer, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = standardPlanDetails.issuingBank;
            }
            if ((i10 & 2) != 0) {
                str2 = standardPlanDetails.cardType;
            }
            if ((i10 & 4) != 0) {
                d10 = standardPlanDetails.convFee;
            }
            if ((i10 & 8) != 0) {
                paymentOffer = standardPlanDetails.paymentOffers;
            }
            return standardPlanDetails.copy(str, str2, d10, paymentOffer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIssuingBank() {
            return this.issuingBank;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCardType() {
            return this.cardType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getConvFee() {
            return this.convFee;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ApplyPromoResponse.PaymentOffer getPaymentOffers() {
            return this.paymentOffers;
        }

        public final StandardPlanDetails copy(String issuingBank, String cardType, Double convFee, ApplyPromoResponse.PaymentOffer paymentOffers) {
            Intrinsics.checkNotNullParameter(issuingBank, "issuingBank");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            return new StandardPlanDetails(issuingBank, cardType, convFee, paymentOffers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandardPlanDetails)) {
                return false;
            }
            StandardPlanDetails standardPlanDetails = (StandardPlanDetails) other;
            return Intrinsics.areEqual(this.issuingBank, standardPlanDetails.issuingBank) && Intrinsics.areEqual(this.cardType, standardPlanDetails.cardType) && Intrinsics.areEqual((Object) this.convFee, (Object) standardPlanDetails.convFee) && Intrinsics.areEqual(this.paymentOffers, standardPlanDetails.paymentOffers);
        }

        public final String getCardType() {
            return this.cardType;
        }

        public final Double getConvFee() {
            return this.convFee;
        }

        public final String getIssuingBank() {
            return this.issuingBank;
        }

        public final ApplyPromoResponse.PaymentOffer getPaymentOffers() {
            return this.paymentOffers;
        }

        public int hashCode() {
            int iHashCode = ((this.issuingBank.hashCode() * 31) + this.cardType.hashCode()) * 31;
            Double d10 = this.convFee;
            int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
            ApplyPromoResponse.PaymentOffer paymentOffer = this.paymentOffers;
            return iHashCode2 + (paymentOffer != null ? paymentOffer.hashCode() : 0);
        }

        public String toString() {
            return "StandardPlanDetails(issuingBank=" + this.issuingBank + ", cardType=" + this.cardType + ", convFee=" + this.convFee + ", paymentOffers=" + this.paymentOffers + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u000bHÖ\u0001J\t\u0010(\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails$SubventionPlanDetails;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardAdapterPlanDetails;", "bankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", EMIConstants.AND_OFFERS, "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "selectedPosition", "", "isFromOrFlow", "", "fromView", "", "<init>", "(Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;IZLjava/lang/String;)V", "getBankData", "()Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "getPaymentIntent", "()Ljava/util/ArrayList;", "getAndOffers", "()Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "getSelectedPosition", "()I", "()Z", "getFromView", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SubventionPlanDetails extends EmiSavedCardAdapterPlanDetails {
        public static final int $stable = 8;
        private final ApplyPromoResponse.PaymentOffer andOffers;
        private final BankData bankData;
        private final String fromView;
        private final boolean isFromOrFlow;
        private final ArrayList<PaymentIntent> paymentIntent;
        private final int selectedPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubventionPlanDetails(BankData bankData, ArrayList<PaymentIntent> arrayList, ApplyPromoResponse.PaymentOffer paymentOffer, int i10, boolean z10, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(bankData, "bankData");
            this.bankData = bankData;
            this.paymentIntent = arrayList;
            this.andOffers = paymentOffer;
            this.selectedPosition = i10;
            this.isFromOrFlow = z10;
            this.fromView = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SubventionPlanDetails copy$default(SubventionPlanDetails subventionPlanDetails, BankData bankData, ArrayList arrayList, ApplyPromoResponse.PaymentOffer paymentOffer, int i10, boolean z10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bankData = subventionPlanDetails.bankData;
            }
            if ((i11 & 2) != 0) {
                arrayList = subventionPlanDetails.paymentIntent;
            }
            if ((i11 & 4) != 0) {
                paymentOffer = subventionPlanDetails.andOffers;
            }
            if ((i11 & 8) != 0) {
                i10 = subventionPlanDetails.selectedPosition;
            }
            if ((i11 & 16) != 0) {
                z10 = subventionPlanDetails.isFromOrFlow;
            }
            if ((i11 & 32) != 0) {
                str = subventionPlanDetails.fromView;
            }
            boolean z11 = z10;
            String str2 = str;
            return subventionPlanDetails.copy(bankData, arrayList, paymentOffer, i10, z11, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BankData getBankData() {
            return this.bankData;
        }

        public final ArrayList<PaymentIntent> component2() {
            return this.paymentIntent;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ApplyPromoResponse.PaymentOffer getAndOffers() {
            return this.andOffers;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSelectedPosition() {
            return this.selectedPosition;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsFromOrFlow() {
            return this.isFromOrFlow;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFromView() {
            return this.fromView;
        }

        public final SubventionPlanDetails copy(BankData bankData, ArrayList<PaymentIntent> paymentIntent, ApplyPromoResponse.PaymentOffer andOffers, int selectedPosition, boolean isFromOrFlow, String fromView) {
            Intrinsics.checkNotNullParameter(bankData, "bankData");
            return new SubventionPlanDetails(bankData, paymentIntent, andOffers, selectedPosition, isFromOrFlow, fromView);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubventionPlanDetails)) {
                return false;
            }
            SubventionPlanDetails subventionPlanDetails = (SubventionPlanDetails) other;
            return Intrinsics.areEqual(this.bankData, subventionPlanDetails.bankData) && Intrinsics.areEqual(this.paymentIntent, subventionPlanDetails.paymentIntent) && Intrinsics.areEqual(this.andOffers, subventionPlanDetails.andOffers) && this.selectedPosition == subventionPlanDetails.selectedPosition && this.isFromOrFlow == subventionPlanDetails.isFromOrFlow && Intrinsics.areEqual(this.fromView, subventionPlanDetails.fromView);
        }

        public final ApplyPromoResponse.PaymentOffer getAndOffers() {
            return this.andOffers;
        }

        public final BankData getBankData() {
            return this.bankData;
        }

        public final String getFromView() {
            return this.fromView;
        }

        public final ArrayList<PaymentIntent> getPaymentIntent() {
            return this.paymentIntent;
        }

        public final int getSelectedPosition() {
            return this.selectedPosition;
        }

        public int hashCode() {
            int iHashCode = this.bankData.hashCode() * 31;
            ArrayList<PaymentIntent> arrayList = this.paymentIntent;
            int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
            ApplyPromoResponse.PaymentOffer paymentOffer = this.andOffers;
            int iHashCode3 = (((((iHashCode2 + (paymentOffer == null ? 0 : paymentOffer.hashCode())) * 31) + Integer.hashCode(this.selectedPosition)) * 31) + Boolean.hashCode(this.isFromOrFlow)) * 31;
            String str = this.fromView;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        public final boolean isFromOrFlow() {
            return this.isFromOrFlow;
        }

        public String toString() {
            return "SubventionPlanDetails(bankData=" + this.bankData + ", paymentIntent=" + this.paymentIntent + ", andOffers=" + this.andOffers + ", selectedPosition=" + this.selectedPosition + ", isFromOrFlow=" + this.isFromOrFlow + ", fromView=" + this.fromView + ")";
        }
    }

    public /* synthetic */ EmiSavedCardAdapterPlanDetails(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EmiSavedCardAdapterPlanDetails() {
    }
}
