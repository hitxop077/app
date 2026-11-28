package net.one97.paytm.nativesdk.paymethods.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.MandateAccountDetails;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.GroupPayOptionsPriorities;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00192\u00020\u0001:\u0016\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-.B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0012\u0010\u0015\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0012\u0010\u0017\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\r\u0082\u0001\u0015/0123456789:;<=>?@ABC¨\u0006D"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "", "isDisabled", "", "<init>", "(Z)V", "()Z", "setDisabled", "isLastUsed", "setLastUsed", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "gaKeyValue", "", "getGaKeyValue", "()Ljava/lang/String;", "displayname", "getDisplayname", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "Companion", "WalletView", "UPIWalletView", "UPICircleView", "PaytmIntentView", "GiftVoucher", "UPIPushView", "UpiOnboardingView", "UpiCCOnboardingView", "PaytmBankView", "PostpaidView", "SavedCardView", "CreditCardView", "DebitCardView", "UPIColletView", "EMIView", "NetBankingView", "ThirdPartyWalletView", "AOAView", "BankMandateView", "SavedMandateView", "StoreCashView", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$AOAView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$BankMandateView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$CreditCardView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$DebitCardView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$EMIView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$GiftVoucher;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$NetBankingView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PaytmBankView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PaytmIntentView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PostpaidView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$SavedCardView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$SavedMandateView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$StoreCashView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$ThirdPartyWalletView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPICircleView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPIColletView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPIPushView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPIWalletView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UpiCCOnboardingView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UpiOnboardingView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$WalletView;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PaymentInstrumentView {
    public static final int MAX_VALUE = 100;
    private boolean isDisabled;
    private boolean isLastUsed;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$AOAView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AOAView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AOAView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_AOA_WALLET;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$BankMandateView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "mandateAccountDetails", "Lnet/one97/paytm/nativesdk/bank_mandate/dataModel/MandateAccountDetails;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/bank_mandate/dataModel/MandateAccountDetails;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getMandateAccountDetails", "()Lnet/one97/paytm/nativesdk/bank_mandate/dataModel/MandateAccountDetails;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "gaKeyValue", "", "getGaKeyValue", "()Ljava/lang/String;", "displayname", "getDisplayname", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BankMandateView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final MandateAccountDetails mandateAccountDetails;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankMandateView(PaymentModes paymentModes, MandateAccountDetails mandateAccountDetails, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.mandateAccountDetails = mandateAccountDetails;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_BANK_MANDATE;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        public final MandateAccountDetails getMandateAccountDetails() {
            return this.mandateAccountDetails;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return true;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$CreditCardView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CreditCardView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreditCardView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return "Credit Card";
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return true;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$DebitCardView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DebitCardView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DebitCardView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return "Debit Card";
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return true;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$EMIView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EMIView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EMIView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_EMI;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return true;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$GiftVoucher;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isInstrumentValid", "", "isIntrumentDisabled", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;ZZ)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GiftVoucher extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isInstrumentValid;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GiftVoucher(PaymentModes paymentModes, boolean z10, boolean z11) {
            super(z11, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isInstrumentValid = z10;
            this.isIntrumentDisabled = z11;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return "Gift Voucher";
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isInstrumentValid, reason: from getter */
        public final boolean getIsInstrumentValid() {
            return this.isInstrumentValid;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$NetBankingView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "isLimitExhaust", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;ZZ)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NetBankingView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final boolean isLimitExhaust;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetBankingView(PaymentModes paymentModes, boolean z10, boolean z11) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
            this.isLimitExhaust = z11;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_NETBANKING;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return true;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }

        /* JADX INFO: renamed from: isLimitExhaust, reason: from getter */
        public final boolean getIsLimitExhaust() {
            return this.isLimitExhaust;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PaytmBankView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PaytmBankView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaytmBankView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return "Payments Bank";
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PaytmIntentView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isInstrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PaytmIntentView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isInstrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaytmIntentView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isInstrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_UPI_INTENT;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Body body;
            GroupPayOptionsPriorities groupPayOptionsPriorities;
            Integer upiProfile;
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (groupPayOptionsPriorities = body.getGroupPayOptionsPriorities()) == null || (upiProfile = groupPayOptionsPriorities.getUpiProfile()) == null) {
                return 100;
            }
            return upiProfile.intValue();
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            Body body;
            GroupPayOptionsPriorities groupPayOptionsPriorities;
            Integer upiProfile;
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (groupPayOptionsPriorities = body.getGroupPayOptionsPriorities()) == null || (upiProfile = groupPayOptionsPriorities.getUpiProfile()) == null) {
                return 100;
            }
            return upiProfile.intValue();
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isInstrumentDisabled, reason: from getter */
        public final boolean getIsInstrumentDisabled() {
            return this.isInstrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$PostpaidView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isAddMoney", "", "isIntrumentDisabled", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;ZZ)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PostpaidView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isAddMoney;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PostpaidView(PaymentModes paymentModes, boolean z10, boolean z11) {
            super(z11, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isAddMoney = z10;
            this.isIntrumentDisabled = z11;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_POSTPAID;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        /* JADX INFO: renamed from: isAddMoney, reason: from getter */
        public final boolean getIsAddMoney() {
            return this.isAddMoney;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$SavedCardView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "savedInstrument", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;Z)V", "getSavedInstrument", "()Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SavedCardView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final SavedInstruments savedInstrument;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedCardView(SavedInstruments savedInstrument, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(savedInstrument, "savedInstrument");
            this.savedInstrument = savedInstrument;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.savedInstrument.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            String cardType;
            CardDetails cardDetails = this.savedInstrument.getCardDetails();
            return (cardDetails == null || (cardType = cardDetails.getCardType()) == null || !StringsKt.contains$default((CharSequence) cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null)) ? "Debit Card" : "Credit Card";
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.savedInstrument.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String displayName = this.savedInstrument.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.savedInstrument.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        public final SavedInstruments getSavedInstrument() {
            return this.savedInstrument;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$SavedMandateView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "savedMandateBanksItem", "Lnet/one97/paytm/nativesdk/bank_mandate/dataModel/SavedMandateBanksItem;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/bank_mandate/dataModel/SavedMandateBanksItem;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getSavedMandateBanksItem", "()Lnet/one97/paytm/nativesdk/bank_mandate/dataModel/SavedMandateBanksItem;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SavedMandateView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;
        private final SavedMandateBanksItem savedMandateBanksItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedMandateView(PaymentModes paymentModes, SavedMandateBanksItem savedMandateBanksItem, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.savedMandateBanksItem = savedMandateBanksItem;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_BANK_MANDATE;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority;
            SavedMandateBanksItem savedMandateBanksItem = this.savedMandateBanksItem;
            if (savedMandateBanksItem == null || (priority = savedMandateBanksItem.getPriority()) == null) {
                return 100;
            }
            return Integer.parseInt(priority);
        }

        public final SavedMandateBanksItem getSavedMandateBanksItem() {
            return this.savedMandateBanksItem;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$StoreCashView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "gaKeyValue", "", "getGaKeyValue", "()Ljava/lang/String;", "displayname", "getDisplayname", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StoreCashView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreCashView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_BALANCE;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$ThirdPartyWalletView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "isLimitExhaust", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;ZZ)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ThirdPartyWalletView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final boolean isLimitExhaust;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThirdPartyWalletView(PaymentModes paymentModes, boolean z10, boolean z11) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
            this.isLimitExhaust = z11;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_WALLETTP;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return true;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }

        /* JADX INFO: renamed from: isLimitExhaust, reason: from getter */
        public final boolean getIsLimitExhaust() {
            return this.isLimitExhaust;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPICircleView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "vpaDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "isInstrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getVpaDetails", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "setPriorityOrder", "(I)V", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UPICircleView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isInstrumentDisabled;
        private final PaymentModes paymentModes;
        private int priorityOrder;
        private final VpaBankAccountDetail vpaDetails;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UPICircleView(PaymentModes paymentModes, VpaBankAccountDetail vpaDetails, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            Intrinsics.checkNotNullParameter(vpaDetails, "vpaDetails");
            this.paymentModes = paymentModes;
            this.vpaDetails = vpaDetails;
            this.isInstrumentDisabled = z10;
            this.priorityOrder = 1;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_UPI_CIRCLE;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            return this.priorityOrder;
        }

        public final VpaBankAccountDetail getVpaDetails() {
            return this.vpaDetails;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isInstrumentDisabled, reason: from getter */
        public final boolean getIsInstrumentDisabled() {
            return this.isInstrumentDisabled;
        }

        public void setPriorityOrder(int i10) {
            this.priorityOrder = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPIColletView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isIntrumentDisabled", "", "isLimitExhaust", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;ZZ)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UPIColletView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final boolean isLimitExhaust;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UPIColletView(PaymentModes paymentModes, boolean z10, boolean z11) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isIntrumentDisabled = z10;
            this.isLimitExhaust = z11;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_UPI_COllECT;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return true;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }

        /* JADX INFO: renamed from: isLimitExhaust, reason: from getter */
        public final boolean getIsLimitExhaust() {
            return this.isLimitExhaust;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPIPushView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "vpaDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "priority", "", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;Ljava/lang/String;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getVpaDetails", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "getPriority", "()Ljava/lang/String;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "getDisplayname", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UPIPushView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;
        private final String priority;
        private final VpaBankAccountDetail vpaDetails;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UPIPushView(PaymentModes paymentModes, VpaBankAccountDetail vpaDetails, String str, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            Intrinsics.checkNotNullParameter(vpaDetails, "vpaDetails");
            this.paymentModes = paymentModes;
            this.vpaDetails = vpaDetails;
            this.priority = str;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_UPI;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        public final String getPriority() {
            return this.priority;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String str = this.priority;
            if (str != null) {
                return Integer.parseInt(str);
            }
            return 100;
        }

        public final VpaBankAccountDetail getVpaDetails() {
            return this.vpaDetails;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UPIWalletView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isInstrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "setPriorityOrder", "(I)V", "isGridItem", "displayname", "", "getDisplayname", "()Ljava/lang/String;", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UPIWalletView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isInstrumentDisabled;
        private final PaymentModes paymentModes;
        private int priorityOrder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UPIWalletView(PaymentModes paymentModes, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isInstrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_UPI_WALLET;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            return this.priorityOrder;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isInstrumentDisabled, reason: from getter */
        public final boolean getIsInstrumentDisabled() {
            return this.isInstrumentDisabled;
        }

        public void setPriorityOrder(int i10) {
            this.priorityOrder = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\r¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UpiCCOnboardingView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "priority", "", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Ljava/lang/String;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getPriority", "()Ljava/lang/String;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "getDisplayname", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UpiCCOnboardingView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;
        private final String priority;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpiCCOnboardingView(PaymentModes paymentModes, String str, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.priority = str;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_UPI_ONBOARDING;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        public final String getPriority() {
            return this.priority;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String str = this.priority;
            if (str != null) {
                return Integer.parseInt(str);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\r¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$UpiOnboardingView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "priority", "", "isIntrumentDisabled", "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Ljava/lang/String;Z)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getPriority", "()Ljava/lang/String;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "displayname", "getDisplayname", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "gaKeyValue", "getGaKeyValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UpiOnboardingView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;
        private final String priority;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpiOnboardingView(PaymentModes paymentModes, String str, boolean z10) {
            super(z10, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.priority = str;
            this.isIntrumentDisabled = z10;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_UPI_ONBOARDING;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        public final String getPriority() {
            return this.priority;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String str = this.priority;
            if (str != null) {
                return Integer.parseInt(str);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$WalletView;", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isInstrumentValid", "", "isIntrumentDisabled", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;ZZ)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "()Z", "priorityOrder", "", "getPriorityOrder", "()I", "isGridItem", "gaKeyValue", "", "getGaKeyValue", "()Ljava/lang/String;", "displayname", "getDisplayname", "paymentMode", "getPaymentMode", "groupPriorityOrder", "getGroupPriorityOrder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WalletView extends PaymentInstrumentView {
        public static final int $stable = 8;
        private final boolean isInstrumentValid;
        private final boolean isIntrumentDisabled;
        private final PaymentModes paymentModes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WalletView(PaymentModes paymentModes, boolean z10, boolean z11) {
            super(z11, null);
            Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
            this.paymentModes = paymentModes;
            this.isInstrumentValid = z10;
            this.isIntrumentDisabled = z11;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getDisplayname() {
            String displayName = this.paymentModes.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            return displayName;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getGaKeyValue() {
            return SDKConstants.GA_KEY_BALANCE;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getGroupPriorityOrder() {
            Integer groupPriority = this.paymentModes.getGroupPriority();
            if (groupPriority != null) {
                return groupPriority.intValue();
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public String getPaymentMode() {
            String paymentMode = this.paymentModes.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            return paymentMode;
        }

        public final PaymentModes getPaymentModes() {
            return this.paymentModes;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public int getPriorityOrder() {
            String priority = this.paymentModes.getPriority();
            if (priority != null) {
                return Integer.parseInt(priority);
            }
            return 100;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView
        public boolean isGridItem() {
            return false;
        }

        /* JADX INFO: renamed from: isInstrumentValid, reason: from getter */
        public final boolean getIsInstrumentValid() {
            return this.isInstrumentValid;
        }

        /* JADX INFO: renamed from: isIntrumentDisabled, reason: from getter */
        public final boolean getIsIntrumentDisabled() {
            return this.isIntrumentDisabled;
        }
    }

    public /* synthetic */ PaymentInstrumentView(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    public abstract String getDisplayname();

    public abstract String getGaKeyValue();

    public abstract int getGroupPriorityOrder();

    public abstract String getPaymentMode();

    public abstract int getPriorityOrder();

    /* JADX INFO: renamed from: isDisabled, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    public abstract boolean isGridItem();

    /* JADX INFO: renamed from: isLastUsed, reason: from getter */
    public final boolean getIsLastUsed() {
        return this.isLastUsed;
    }

    public final void setDisabled(boolean z10) {
        this.isDisabled = z10;
    }

    public final void setLastUsed(boolean z10) {
        this.isLastUsed = z10;
    }

    private PaymentInstrumentView(boolean z10) {
        this.isDisabled = z10;
    }
}
