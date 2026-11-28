package net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;", "", "_emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "<init>", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;)V", "get_emiDetailsModel", "()Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "EmiSavedCardListItem", "EmiNewCardListItem", "BankFlowEmiNewCardItem", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$BankFlowEmiNewCardItem;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiNewCardListItem;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BankFlowCardListItem {
    public static final int $stable = 8;
    private final EmiDetailsModel _emiDetailsModel;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$BankFlowEmiNewCardItem;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "<init>", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;)V", "getEmiDetailsModel", "()Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BankFlowEmiNewCardItem extends BankFlowCardListItem {
        public static final int $stable = 8;
        private final EmiDetailsModel emiDetailsModel;

        public BankFlowEmiNewCardItem(EmiDetailsModel emiDetailsModel) {
            super(emiDetailsModel, null);
            this.emiDetailsModel = emiDetailsModel;
        }

        public static /* synthetic */ BankFlowEmiNewCardItem copy$default(BankFlowEmiNewCardItem bankFlowEmiNewCardItem, EmiDetailsModel emiDetailsModel, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                emiDetailsModel = bankFlowEmiNewCardItem.emiDetailsModel;
            }
            return bankFlowEmiNewCardItem.copy(emiDetailsModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EmiDetailsModel getEmiDetailsModel() {
            return this.emiDetailsModel;
        }

        public final BankFlowEmiNewCardItem copy(EmiDetailsModel emiDetailsModel) {
            return new BankFlowEmiNewCardItem(emiDetailsModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BankFlowEmiNewCardItem) && Intrinsics.areEqual(this.emiDetailsModel, ((BankFlowEmiNewCardItem) other).emiDetailsModel);
        }

        public final EmiDetailsModel getEmiDetailsModel() {
            return this.emiDetailsModel;
        }

        public int hashCode() {
            EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
            if (emiDetailsModel == null) {
                return 0;
            }
            return emiDetailsModel.hashCode();
        }

        public String toString() {
            return "BankFlowEmiNewCardItem(emiDetailsModel=" + this.emiDetailsModel + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003JS\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiNewCardListItem;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;", SDKConstants.CARD_NUMBER, "", Constants.EVENTS_BANK_NAME, "bankLogoUrl", "cardType", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "newCardModel", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", "expanded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;Z)V", "getCardNumber", "()Ljava/lang/String;", "getBankName", "getBankLogoUrl", "getCardType", "getEmiDetailsModel", "()Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "setEmiDetailsModel", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;)V", "getNewCardModel", "()Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", "setNewCardModel", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;)V", "getExpanded", "()Z", "setExpanded", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EmiNewCardListItem extends BankFlowCardListItem {
        public static final int $stable = 8;
        private final String bankLogoUrl;
        private final String bankName;
        private final String cardNumber;
        private final String cardType;
        private EmiDetailsModel emiDetailsModel;
        private boolean expanded;
        private EmiListNewCardModel newCardModel;

        public /* synthetic */ EmiNewCardListItem(String str, String str2, String str3, String str4, EmiDetailsModel emiDetailsModel, EmiListNewCardModel emiListNewCardModel, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i10 & 16) != 0 ? null : emiDetailsModel, emiListNewCardModel, (i10 & 64) != 0 ? false : z10);
        }

        public static /* synthetic */ EmiNewCardListItem copy$default(EmiNewCardListItem emiNewCardListItem, String str, String str2, String str3, String str4, EmiDetailsModel emiDetailsModel, EmiListNewCardModel emiListNewCardModel, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = emiNewCardListItem.cardNumber;
            }
            if ((i10 & 2) != 0) {
                str2 = emiNewCardListItem.bankName;
            }
            if ((i10 & 4) != 0) {
                str3 = emiNewCardListItem.bankLogoUrl;
            }
            if ((i10 & 8) != 0) {
                str4 = emiNewCardListItem.cardType;
            }
            if ((i10 & 16) != 0) {
                emiDetailsModel = emiNewCardListItem.emiDetailsModel;
            }
            if ((i10 & 32) != 0) {
                emiListNewCardModel = emiNewCardListItem.newCardModel;
            }
            if ((i10 & 64) != 0) {
                z10 = emiNewCardListItem.expanded;
            }
            EmiListNewCardModel emiListNewCardModel2 = emiListNewCardModel;
            boolean z11 = z10;
            EmiDetailsModel emiDetailsModel2 = emiDetailsModel;
            String str5 = str3;
            return emiNewCardListItem.copy(str, str2, str5, str4, emiDetailsModel2, emiListNewCardModel2, z11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCardNumber() {
            return this.cardNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBankName() {
            return this.bankName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBankLogoUrl() {
            return this.bankLogoUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCardType() {
            return this.cardType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final EmiDetailsModel getEmiDetailsModel() {
            return this.emiDetailsModel;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final EmiListNewCardModel getNewCardModel() {
            return this.newCardModel;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getExpanded() {
            return this.expanded;
        }

        public final EmiNewCardListItem copy(String cardNumber, String bankName, String bankLogoUrl, String cardType, EmiDetailsModel emiDetailsModel, EmiListNewCardModel newCardModel, boolean expanded) {
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            Intrinsics.checkNotNullParameter(bankName, "bankName");
            Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            return new EmiNewCardListItem(cardNumber, bankName, bankLogoUrl, cardType, emiDetailsModel, newCardModel, expanded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmiNewCardListItem)) {
                return false;
            }
            EmiNewCardListItem emiNewCardListItem = (EmiNewCardListItem) other;
            return Intrinsics.areEqual(this.cardNumber, emiNewCardListItem.cardNumber) && Intrinsics.areEqual(this.bankName, emiNewCardListItem.bankName) && Intrinsics.areEqual(this.bankLogoUrl, emiNewCardListItem.bankLogoUrl) && Intrinsics.areEqual(this.cardType, emiNewCardListItem.cardType) && Intrinsics.areEqual(this.emiDetailsModel, emiNewCardListItem.emiDetailsModel) && Intrinsics.areEqual(this.newCardModel, emiNewCardListItem.newCardModel) && this.expanded == emiNewCardListItem.expanded;
        }

        public final String getBankLogoUrl() {
            return this.bankLogoUrl;
        }

        public final String getBankName() {
            return this.bankName;
        }

        public final String getCardNumber() {
            return this.cardNumber;
        }

        public final String getCardType() {
            return this.cardType;
        }

        public final EmiDetailsModel getEmiDetailsModel() {
            return this.emiDetailsModel;
        }

        public final boolean getExpanded() {
            return this.expanded;
        }

        public final EmiListNewCardModel getNewCardModel() {
            return this.newCardModel;
        }

        public int hashCode() {
            int iHashCode = ((((((this.cardNumber.hashCode() * 31) + this.bankName.hashCode()) * 31) + this.bankLogoUrl.hashCode()) * 31) + this.cardType.hashCode()) * 31;
            EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
            int iHashCode2 = (iHashCode + (emiDetailsModel == null ? 0 : emiDetailsModel.hashCode())) * 31;
            EmiListNewCardModel emiListNewCardModel = this.newCardModel;
            return ((iHashCode2 + (emiListNewCardModel != null ? emiListNewCardModel.hashCode() : 0)) * 31) + Boolean.hashCode(this.expanded);
        }

        public final void setEmiDetailsModel(EmiDetailsModel emiDetailsModel) {
            this.emiDetailsModel = emiDetailsModel;
        }

        public final void setExpanded(boolean z10) {
            this.expanded = z10;
        }

        public final void setNewCardModel(EmiListNewCardModel emiListNewCardModel) {
            this.newCardModel = emiListNewCardModel;
        }

        public String toString() {
            return "EmiNewCardListItem(cardNumber=" + this.cardNumber + ", bankName=" + this.bankName + ", bankLogoUrl=" + this.bankLogoUrl + ", cardType=" + this.cardType + ", emiDetailsModel=" + this.emiDetailsModel + ", newCardModel=" + this.newCardModel + ", expanded=" + this.expanded + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiNewCardListItem(String cardNumber, String bankName, String bankLogoUrl, String cardType, EmiDetailsModel emiDetailsModel, EmiListNewCardModel emiListNewCardModel, boolean z10) {
            super(emiDetailsModel, null);
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            Intrinsics.checkNotNullParameter(bankName, "bankName");
            Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            this.cardNumber = cardNumber;
            this.bankName = bankName;
            this.bankLogoUrl = bankLogoUrl;
            this.cardType = cardType;
            this.emiDetailsModel = emiDetailsModel;
            this.newCardModel = emiListNewCardModel;
            this.expanded = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003Jg\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\u0013\u00100\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010!R\u001a\u0010$\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010!¨\u00066"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;", SDKConstants.CARD_NUMBER, "", Constants.EVENTS_BANK_NAME, "bankLogoUrl", "cardType", "isCvvRequired", "", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "savedInstruments", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "expanded", "showProgress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;ZZ)V", "getCardNumber", "()Ljava/lang/String;", "getBankName", "getBankLogoUrl", "getCardType", "()Z", "getEmiDetailsModel", "()Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "setEmiDetailsModel", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;)V", "getSavedInstruments", "()Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "setSavedInstruments", "(Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;)V", "getExpanded", "setExpanded", "(Z)V", "getShowProgress", "setShowProgress", "isKfsShown", "setKfsShown", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EmiSavedCardListItem extends BankFlowCardListItem {
        public static final int $stable = 8;
        private final String bankLogoUrl;
        private final String bankName;
        private final String cardNumber;
        private final String cardType;
        private EmiDetailsModel emiDetailsModel;
        private boolean expanded;
        private final boolean isCvvRequired;
        private boolean isKfsShown;
        private SavedInstruments savedInstruments;
        private boolean showProgress;

        public /* synthetic */ EmiSavedCardListItem(String str, String str2, String str3, String str4, boolean z10, EmiDetailsModel emiDetailsModel, SavedInstruments savedInstruments, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, z10, (i10 & 32) != 0 ? null : emiDetailsModel, savedInstruments, (i10 & 128) != 0 ? false : z11, (i10 & 256) != 0 ? false : z12);
        }

        public static /* synthetic */ EmiSavedCardListItem copy$default(EmiSavedCardListItem emiSavedCardListItem, String str, String str2, String str3, String str4, boolean z10, EmiDetailsModel emiDetailsModel, SavedInstruments savedInstruments, boolean z11, boolean z12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = emiSavedCardListItem.cardNumber;
            }
            if ((i10 & 2) != 0) {
                str2 = emiSavedCardListItem.bankName;
            }
            if ((i10 & 4) != 0) {
                str3 = emiSavedCardListItem.bankLogoUrl;
            }
            if ((i10 & 8) != 0) {
                str4 = emiSavedCardListItem.cardType;
            }
            if ((i10 & 16) != 0) {
                z10 = emiSavedCardListItem.isCvvRequired;
            }
            if ((i10 & 32) != 0) {
                emiDetailsModel = emiSavedCardListItem.emiDetailsModel;
            }
            if ((i10 & 64) != 0) {
                savedInstruments = emiSavedCardListItem.savedInstruments;
            }
            if ((i10 & 128) != 0) {
                z11 = emiSavedCardListItem.expanded;
            }
            if ((i10 & 256) != 0) {
                z12 = emiSavedCardListItem.showProgress;
            }
            boolean z13 = z11;
            boolean z14 = z12;
            EmiDetailsModel emiDetailsModel2 = emiDetailsModel;
            SavedInstruments savedInstruments2 = savedInstruments;
            boolean z15 = z10;
            String str5 = str3;
            return emiSavedCardListItem.copy(str, str2, str5, str4, z15, emiDetailsModel2, savedInstruments2, z13, z14);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCardNumber() {
            return this.cardNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBankName() {
            return this.bankName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBankLogoUrl() {
            return this.bankLogoUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCardType() {
            return this.cardType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsCvvRequired() {
            return this.isCvvRequired;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final EmiDetailsModel getEmiDetailsModel() {
            return this.emiDetailsModel;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final SavedInstruments getSavedInstruments() {
            return this.savedInstruments;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getExpanded() {
            return this.expanded;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getShowProgress() {
            return this.showProgress;
        }

        public final EmiSavedCardListItem copy(String cardNumber, String bankName, String bankLogoUrl, String cardType, boolean isCvvRequired, EmiDetailsModel emiDetailsModel, SavedInstruments savedInstruments, boolean expanded, boolean showProgress) {
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            Intrinsics.checkNotNullParameter(bankName, "bankName");
            Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            return new EmiSavedCardListItem(cardNumber, bankName, bankLogoUrl, cardType, isCvvRequired, emiDetailsModel, savedInstruments, expanded, showProgress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmiSavedCardListItem)) {
                return false;
            }
            EmiSavedCardListItem emiSavedCardListItem = (EmiSavedCardListItem) other;
            return Intrinsics.areEqual(this.cardNumber, emiSavedCardListItem.cardNumber) && Intrinsics.areEqual(this.bankName, emiSavedCardListItem.bankName) && Intrinsics.areEqual(this.bankLogoUrl, emiSavedCardListItem.bankLogoUrl) && Intrinsics.areEqual(this.cardType, emiSavedCardListItem.cardType) && this.isCvvRequired == emiSavedCardListItem.isCvvRequired && Intrinsics.areEqual(this.emiDetailsModel, emiSavedCardListItem.emiDetailsModel) && Intrinsics.areEqual(this.savedInstruments, emiSavedCardListItem.savedInstruments) && this.expanded == emiSavedCardListItem.expanded && this.showProgress == emiSavedCardListItem.showProgress;
        }

        public final String getBankLogoUrl() {
            return this.bankLogoUrl;
        }

        public final String getBankName() {
            return this.bankName;
        }

        public final String getCardNumber() {
            return this.cardNumber;
        }

        public final String getCardType() {
            return this.cardType;
        }

        public final EmiDetailsModel getEmiDetailsModel() {
            return this.emiDetailsModel;
        }

        public final boolean getExpanded() {
            return this.expanded;
        }

        public final SavedInstruments getSavedInstruments() {
            return this.savedInstruments;
        }

        public final boolean getShowProgress() {
            return this.showProgress;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.cardNumber.hashCode() * 31) + this.bankName.hashCode()) * 31) + this.bankLogoUrl.hashCode()) * 31) + this.cardType.hashCode()) * 31) + Boolean.hashCode(this.isCvvRequired)) * 31;
            EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
            int iHashCode2 = (iHashCode + (emiDetailsModel == null ? 0 : emiDetailsModel.hashCode())) * 31;
            SavedInstruments savedInstruments = this.savedInstruments;
            return ((((iHashCode2 + (savedInstruments != null ? savedInstruments.hashCode() : 0)) * 31) + Boolean.hashCode(this.expanded)) * 31) + Boolean.hashCode(this.showProgress);
        }

        public final boolean isCvvRequired() {
            return this.isCvvRequired;
        }

        /* JADX INFO: renamed from: isKfsShown, reason: from getter */
        public final boolean getIsKfsShown() {
            return this.isKfsShown;
        }

        public final void setEmiDetailsModel(EmiDetailsModel emiDetailsModel) {
            this.emiDetailsModel = emiDetailsModel;
        }

        public final void setExpanded(boolean z10) {
            this.expanded = z10;
        }

        public final void setKfsShown(boolean z10) {
            this.isKfsShown = z10;
        }

        public final void setSavedInstruments(SavedInstruments savedInstruments) {
            this.savedInstruments = savedInstruments;
        }

        public final void setShowProgress(boolean z10) {
            this.showProgress = z10;
        }

        public String toString() {
            return "EmiSavedCardListItem(cardNumber=" + this.cardNumber + ", bankName=" + this.bankName + ", bankLogoUrl=" + this.bankLogoUrl + ", cardType=" + this.cardType + ", isCvvRequired=" + this.isCvvRequired + ", emiDetailsModel=" + this.emiDetailsModel + ", savedInstruments=" + this.savedInstruments + ", expanded=" + this.expanded + ", showProgress=" + this.showProgress + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiSavedCardListItem(String cardNumber, String bankName, String bankLogoUrl, String cardType, boolean z10, EmiDetailsModel emiDetailsModel, SavedInstruments savedInstruments, boolean z11, boolean z12) {
            super(emiDetailsModel, null);
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            Intrinsics.checkNotNullParameter(bankName, "bankName");
            Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            this.cardNumber = cardNumber;
            this.bankName = bankName;
            this.bankLogoUrl = bankLogoUrl;
            this.cardType = cardType;
            this.isCvvRequired = z10;
            this.emiDetailsModel = emiDetailsModel;
            this.savedInstruments = savedInstruments;
            this.expanded = z11;
            this.showProgress = z12;
        }
    }

    public /* synthetic */ BankFlowCardListItem(EmiDetailsModel emiDetailsModel, DefaultConstructorMarker defaultConstructorMarker) {
        this(emiDetailsModel);
    }

    public final EmiDetailsModel get_emiDetailsModel() {
        return this._emiDetailsModel;
    }

    private BankFlowCardListItem(EmiDetailsModel emiDetailsModel) {
        this._emiDetailsModel = emiDetailsModel;
    }
}
