package net.one97.paytm.nativesdk.common.helpers;

import android.text.SpannableString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.SuperCashOffer;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0002 !B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000f\u001a\u00020\rJ\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\rJ\n\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper;", "", "listener", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "offerCallback", "Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$OnOfferCallback;", "<init>", "(Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$OnOfferCallback;)V", "bankOfferHelper", "Lnet/one97/paytm/nativesdk/common/helpers/BankOfferHelper;", "superCashHelper", "Lnet/one97/paytm/nativesdk/common/helpers/SuperCashHelper;", "isShowOfferNotApplicable", "", "isShowOfferAvailable", "fetchingOffer", "fetchingPromoOffer", "fetchingSuperCashOffer", "showAvailableOffer", "", "isShowOfferApplicable", "getBankOfferHelper", "getSuperCashOfferHelper", "getTermsSpannableString", "Landroid/text/SpannableString;", SFMiYa.URL_TYPE_MAIN, "", "link", "isOfferValid", "offer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "showOfferAvailablePayMethod", "Companion", "OnOfferCallback", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferHelper {
    private BankOfferHelper bankOfferHelper;
    private boolean isShowOfferAvailable;
    private boolean isShowOfferNotApplicable;
    private ChargesAndOfferDetailView.ChargesAndOfferDataListener listener;
    private OnOfferCallback offerCallback;
    private SuperCashHelper superCashHelper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$Companion;", "", "<init>", "()V", "isOfferApplicable", "", SDKConstants.PAY_METHOD, "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isOfferApplicable(String payMethod) {
            Intrinsics.checkNotNullParameter(payMethod, "payMethod");
            if (OfferPromoUtils.isSuperCashSupportedPayMethod(payMethod)) {
                return SuperCashHelper.INSTANCE.isOfferApplicable(payMethod);
            }
            if (SDKUtility.isUpiPayMethod(payMethod)) {
                return false;
            }
            return DirectPaymentBL.getInstance().isBankOffersAvailable();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$OnOfferCallback;", "", "onSuccessPaymentOffer", "", "offer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "onSuccessSuperCashOffer", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$Offer;", "onSuccess", "unifiedOffers", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "onError", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnOfferCallback {
        void onError();

        void onSuccess(UnifiedOfferBody unifiedOffers);

        void onSuccessPaymentOffer(ApplyPromoResponse.PaymentOffer offer);

        void onSuccessSuperCashOffer(SuperCashOffer.Offer offer);
    }

    public OfferHelper(ChargesAndOfferDetailView.ChargesAndOfferDataListener listener, OnOfferCallback offerCallback) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(offerCallback, "offerCallback");
        this.listener = listener;
        this.offerCallback = offerCallback;
        this.isShowOfferNotApplicable = true;
    }

    private final boolean fetchingPromoOffer() {
        if (!this.listener.isSelected() || !DirectPaymentBL.getInstance().isBankOffersAvailable() || this.listener.getPaymentOption() == null || !OfferPromoUtils.isOfferSupported(this.listener.getPaymentOption())) {
            return false;
        }
        BankOfferHelper bankOfferHelper = getBankOfferHelper();
        if (bankOfferHelper == null) {
            return true;
        }
        bankOfferHelper.fetchBankOffer();
        return true;
    }

    private final boolean fetchingSuperCashOffer() {
        if (!this.listener.isSelected() || !SuperCashHelper.INSTANCE.isOfferApplicable(this.listener.getPayMethod())) {
            return false;
        }
        SuperCashHelper superCashOfferHelper = getSuperCashOfferHelper();
        if (superCashOfferHelper == null) {
            return true;
        }
        superCashOfferHelper.fetchSuperCashOffer();
        return true;
    }

    private final BankOfferHelper getBankOfferHelper() {
        if (this.bankOfferHelper == null) {
            this.bankOfferHelper = new BankOfferHelper(this.listener, this.offerCallback);
        }
        return this.bankOfferHelper;
    }

    private final SuperCashHelper getSuperCashOfferHelper() {
        if (this.superCashHelper == null) {
            this.superCashHelper = new SuperCashHelper(this.listener, this.offerCallback);
        }
        return this.superCashHelper;
    }

    public final boolean fetchingOffer() {
        if (OfferPromoUtils.isSuperCashSupportedPayMethod(this.listener.getPayMethod())) {
            return fetchingSuperCashOffer();
        }
        return fetchingPromoOffer();
    }

    public final SpannableString getTermsSpannableString(String main, String link) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(link, "link");
        SuperCashHelper superCashOfferHelper = getSuperCashOfferHelper();
        if (superCashOfferHelper != null) {
            return superCashOfferHelper.getTermsSpannableString(main, link);
        }
        return null;
    }

    public final boolean isOfferValid(ApplyPromoResponse.PaymentOffer offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        BankOfferHelper bankOfferHelper = getBankOfferHelper();
        if (bankOfferHelper != null) {
            return bankOfferHelper.isOfferValid(offer);
        }
        return false;
    }

    public final boolean isShowOfferApplicable() {
        boolean z10 = false;
        if (this.isShowOfferNotApplicable || !INSTANCE.isOfferApplicable(this.listener.getPayMethod())) {
            return false;
        }
        if (this.isShowOfferAvailable) {
            return true;
        }
        if (OfferPromoUtils.isSuperCashSupportedPayMethod(this.listener.getPayMethod())) {
            SuperCashHelper superCashOfferHelper = getSuperCashOfferHelper();
            if (superCashOfferHelper != null && superCashOfferHelper.getIsShowOfferAvailable()) {
                z10 = true;
            }
            this.isShowOfferAvailable = z10;
        } else if (DirectPaymentBL.getInstance().isBankOffersAvailable() && showOfferAvailablePayMethod()) {
            BankOfferHelper bankOfferHelper = getBankOfferHelper();
            if (bankOfferHelper != null && bankOfferHelper.getIsShowOfferAvailable()) {
                z10 = true;
            }
            this.isShowOfferAvailable = z10;
        }
        return this.isShowOfferAvailable;
    }

    public final void showAvailableOffer() {
        this.isShowOfferNotApplicable = true;
        this.isShowOfferAvailable = false;
        if (OfferPromoUtils.isSuperCashSupportedPayMethod(this.listener.getPayMethod())) {
            this.isShowOfferNotApplicable = false;
            SuperCashHelper superCashOfferHelper = getSuperCashOfferHelper();
            if (superCashOfferHelper != null) {
                superCashOfferHelper.fetchSuperCashOffer();
                return;
            }
            return;
        }
        if (DirectPaymentBL.getInstance().isBankOffersAvailable() && showOfferAvailablePayMethod()) {
            this.isShowOfferNotApplicable = false;
            BankOfferHelper bankOfferHelper = getBankOfferHelper();
            if (bankOfferHelper != null) {
                bankOfferHelper.showIfAvailableOffer(this.listener.getPaymentOption());
            }
        }
    }

    public final boolean showOfferAvailablePayMethod() {
        String payMethod = this.listener.getPayMethod();
        if (Intrinsics.areEqual(payMethod, PayMethodType.UPI_LITE.toString()) || Intrinsics.areEqual(payMethod, PayMethodType.UPI.toString())) {
            return false;
        }
        return Intrinsics.areEqual(payMethod, PayMethodType.CREDIT_CARD.toString()) || Intrinsics.areEqual(payMethod, PayMethodType.DEBIT_CARD.toString());
    }
}
