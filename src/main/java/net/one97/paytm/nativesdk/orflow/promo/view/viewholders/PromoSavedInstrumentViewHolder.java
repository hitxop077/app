package net.one97.paytm.nativesdk.orflow.promo.view.viewholders;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.VhPromoSavedCardItemBinding;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceInfoMessage;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.BankOfferPPBLCheckBalanceListner;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiBankBalanceUpdateListener;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.BalanceInfo;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.Body;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.util.ImageLoaderHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001(B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0002J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J$\u0010\u001c\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002J\u001a\u0010 \u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002J\u0019\u0010!\u001a\u0004\u0018\u00010\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010#J\u001a\u0010$\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\u000fH\u0016J\u001a\u0010&\u001a\u00020\u00132\b\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoSavedInstrumentViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/BaseViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "Lnet/one97/paytm/nativesdk/orflow/customviews/upibalanceview/UpiBalanceViewInteractor;", "context", "Landroid/content/Context;", "binding", "Lnet/one97/paytm/nativesdk/databinding/VhPromoSavedCardItemBinding;", "upiBankBalanceUpdateListener", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;", "checkBalanceListner", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/BankOfferPPBLCheckBalanceListner;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/databinding/VhPromoSavedCardItemBinding;Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/BankOfferPPBLCheckBalanceListner;)V", "accessibilityText", "", "upiBalance", "", "bindView", "", TooltipItemAddressModel.TYPE_ITEM, "updateUpiWalletBalanceView", "disableUpiWalletView", "message", "setDefaultViewProperty", "savedCardView", "savedInstruments", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "commonView", "isEmiAvailable", "", "emiType", "getEmiAvailableText", "checkSufficientBalance", PayUtility.AVAILABLE_BALANCE, "(Ljava/lang/Double;)Ljava/lang/String;", "onBalanceFetched", p524r4.HicDZW.KEY_ACC_REF_ID, "onBalanceFetchError", "errorMessage", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoSavedInstrumentViewHolder extends BaseViewHolder<PromoPayOptionAdapterParam> implements UpiBalanceViewInteractor {
    private String accessibilityText;
    private VhPromoSavedCardItemBinding binding;
    private final BankOfferPPBLCheckBalanceListner checkBalanceListner;
    private double upiBalance;
    private final UpiBankBalanceUpdateListener upiBankBalanceUpdateListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoSavedInstrumentViewHolder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoSavedInstrumentViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "upiBankBalanceUpdateListener", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;", "checkBalanceListner", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/BankOfferPPBLCheckBalanceListner;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoSavedInstrumentViewHolder create(Context context, ViewGroup parent, UpiBankBalanceUpdateListener upiBankBalanceUpdateListener, BankOfferPPBLCheckBalanceListner checkBalanceListner) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            VhPromoSavedCardItemBinding vhPromoSavedCardItemBindingBind = VhPromoSavedCardItemBinding.bind(SdkThemeUtils.inflateSafely(context, R.layout.vh_promo_saved_card_item, parent, false));
            Intrinsics.checkNotNull(vhPromoSavedCardItemBindingBind);
            return new PromoSavedInstrumentViewHolder(context, vhPromoSavedCardItemBindingBind, upiBankBalanceUpdateListener, checkBalanceListner);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PromoSavedInstrumentViewHolder(Context context, VhPromoSavedCardItemBinding binding, UpiBankBalanceUpdateListener upiBankBalanceUpdateListener, BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binding, "binding");
        View root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        super(context, root);
        this.binding = binding;
        this.upiBankBalanceUpdateListener = upiBankBalanceUpdateListener;
        this.checkBalanceListner = bankOfferPPBLCheckBalanceListner;
        this.upiBalance = -1.0d;
    }

    private final void commonView(PromoPayOptionAdapterParam item, boolean isEmiAvailable, String emiType) {
        boolean z10;
        if (item == null || 3 != item.getVIEWTYPE()) {
            z10 = (item != null && 12 == item.getVIEWTYPE() && (item.isWalletDisabled() || item.isUpiWalletSyncedFailed())) ? false : true;
        } else {
            z10 = !item.isVpaDisabled();
        }
        if (item != null && item.isSelected() && z10) {
            this.binding.tvSavedCardTitle.setTypeface(Typeface.DEFAULT_BOLD);
            if (!TextUtils.isEmpty(item.getPromoErrorMessage())) {
                this.binding.tvPromoError.setVisibility(0);
                this.binding.tvPromoError.setText(item.getPromoErrorMessage());
            } else if (TextUtils.isEmpty(item.getNonPromoErrorMessage())) {
                this.binding.tvPromoError.setVisibility(8);
            } else {
                this.binding.tvPromoError.setVisibility(0);
                this.binding.tvPromoError.setText(item.getNonPromoErrorMessage());
            }
        } else {
            if (item != null) {
                item.setNonPromoErrorMessage(null);
            }
            this.binding.tvPromoError.setVisibility(8);
            this.binding.tvSavedCardTitle.setTypeface(Typeface.DEFAULT);
        }
        this.binding.savedCardContainer.setTag(Integer.valueOf(getAdapterPosition()));
        this.binding.savedCardContainer.setOnClickListener(getMOnClickListener());
        this.binding.rbSavedCardLabel.setTag(Integer.valueOf(getAdapterPosition()));
        if (!PromoHelper.INSTANCE.getInstance().getIsMultiItemEmiFlow() || !isEmiAvailable) {
            this.binding.ivEmiIcon.setVisibility(8);
            this.binding.tvEmiText.setVisibility(8);
        } else {
            this.binding.ivEmiIcon.setVisibility(0);
            this.binding.tvEmiText.setVisibility(0);
            this.binding.tvEmiText.setText(getEmiAvailableText(getMContext(), emiType));
        }
    }

    private final void disableUpiWalletView(String message, PromoPayOptionAdapterParam item) {
        UpiBankBalanceUpdateListener upiBankBalanceUpdateListener;
        if (item.isSelected() && (upiBankBalanceUpdateListener = this.upiBankBalanceUpdateListener) != null) {
            upiBankBalanceUpdateListener.selectNextEnabledPayOption(getAdapterPosition() + 1);
        }
        this.binding.tvWalletErrorMessage.setVisibility(0);
        this.binding.tvWalletErrorMessage.setText(message);
        this.binding.savedCardContainer.setEnabled(false);
        this.binding.savedCardContainer.setClickable(false);
        this.binding.savedCardContainer.setAlpha(0.4f);
        this.binding.tvPpblFetch.setVisibility(8);
        View interactionBlocker = this.binding.interactionBlocker;
        Intrinsics.checkNotNullExpressionValue(interactionBlocker, "interactionBlocker");
        ExtensionsKt.visible(interactionBlocker);
        BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner = this.checkBalanceListner;
        if (bankOfferPPBLCheckBalanceListner != null) {
            bankOfferPPBLCheckBalanceListner.disableApplyOffer(true);
        }
    }

    private final String getEmiAvailableText(Context context, String emiType) {
        if (StringsKt.equals("ZERO_COST", emiType, true)) {
            String string = context.getString(R.string.pg_emi_available_zero_cost_orflow);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (StringsKt.equals("LOW_COST", emiType, true)) {
            String string2 = context.getString(R.string.pg_emi_available_low_cost_orflow);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.pg_emi_available_text_orflow);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final void savedCardView(SavedInstruments savedInstruments) {
        String cardType = savedInstruments.getCardDetails().getCardType();
        Intrinsics.checkNotNullExpressionValue(cardType, "getCardType(...)");
        String str = StringsKt.contains$default((CharSequence) cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null) ? "Credit Card" : "Debit Card";
        ImageLoaderHelper.INSTANCE.with(getMContext()).load(savedInstruments.getbankLogoUrl()).error(NetworkUrlUtils.generateUrlForSavedInstruments(savedInstruments.getIssuingBank())).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).cacheType(B7.AAnYcst.AUTOMATIC).into(this.binding.ivBankLogo);
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(getMContext()), Integer.valueOf(CardEmiUtils.getCardImage(savedInstruments.getChannelCode())), null, 2, null).ivfTYNl(B7.AAnYcst.ALL), this.binding.ivSavedCard, null, 2, null);
        String str2 = str + " XX" + savedInstruments.getCardDetails().getLastFourDigit();
        this.binding.tvSavedCardTitle.setText(str2);
        this.binding.tvSavedCardNumber.setText(savedInstruments.getBankNameRegional());
        String lastFourDigit = savedInstruments.getCardDetails().getLastFourDigit();
        if (lastFourDigit == null) {
            lastFourDigit = "";
        }
        this.accessibilityText = SDKUtility.wordInAString(str2, lastFourDigit);
        this.binding.tvSavedCardNumber.setVisibility(0);
        this.binding.ivSavedCard.setVisibility(0);
        if (!savedInstruments.isCardCoFT() || savedInstruments.isCoFTPaymentSupported()) {
            return;
        }
        this.binding.tvSavedCardTitle.setAlpha(0.4f);
        this.binding.tvSavedCardNumber.setAlpha(0.4f);
        this.binding.ivBankLogo.setAlpha(0.4f);
        this.binding.ivSavedCard.setAlpha(0.4f);
        this.binding.rbSavedCardLabel.setAlpha(0.4f);
        this.binding.getRoot().setClickable(false);
        this.binding.coFTNote.setVisibility(0);
    }

    private final void setDefaultViewProperty() {
        this.binding.savedCardContainer.setEnabled(true);
        this.binding.savedCardContainer.setAlpha(1.0f);
        View interactionBlocker = this.binding.interactionBlocker;
        Intrinsics.checkNotNullExpressionValue(interactionBlocker, "interactionBlocker");
        ExtensionsKt.gone(interactionBlocker);
        this.binding.rbSavedCardLabel.setEnabled(true);
    }

    private final void updateUpiWalletBalanceView(PromoPayOptionAdapterParam item) {
        BaseDataModel data = item.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PaymentModes");
        LRNDetail lrnDetails = ((PaymentModes) data).getLrnDetails();
        if (TextUtils.isEmpty(lrnDetails.getAccRefId()) || TextUtils.isEmpty(lrnDetails.getLrn())) {
            String string = getMContext().getString(R.string.pg_upi_wallet_error_sync);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            disableUpiWalletView(string, item);
            return;
        }
        if (!item.isUpiWalletSyncCalled()) {
            item.setUpiWalletSyncCalled(true);
            UpiBankBalanceUpdateListener upiBankBalanceUpdateListener = this.upiBankBalanceUpdateListener;
            if (upiBankBalanceUpdateListener != null) {
                String accRefId = lrnDetails.getAccRefId();
                if (accRefId == null) {
                    accRefId = "";
                }
                String lrn = lrnDetails.getLrn();
                upiBankBalanceUpdateListener.fetchUpiWalletBalance(item, accRefId, lrn != null ? lrn : "");
            }
        }
        if (item.isUpiWalletSynced()) {
            if (PromoHelper.INSTANCE.getInstance().isBalanceSufficient(item.getUpiWalletBalance())) {
                TextView textView = this.binding.tvAvailableWalletBalance;
                Context mContext = getMContext();
                int i10 = R.string.pg_upi_wallet_balance;
                Double upiWalletBalance = item.getUpiWalletBalance();
                Intrinsics.checkNotNullExpressionValue(upiWalletBalance, "getUpiWalletBalance(...)");
                textView.setText(mContext.getString(i10, AmountFormatUtils.priceWithDecimal(upiWalletBalance.doubleValue())));
                this.binding.tvPpblFetch.setVisibility(8);
                this.binding.tvAvailableWalletBalance.setVisibility(0);
                BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner = this.checkBalanceListner;
                if (bankOfferPPBLCheckBalanceListner != null) {
                    bankOfferPPBLCheckBalanceListner.disableApplyOffer(true);
                }
            } else {
                item.setWalletDisabled(true);
                Context mContext2 = getMContext();
                int i11 = R.string.pg_upi_wallet_insufficient_balance;
                Double upiWalletBalance2 = item.getUpiWalletBalance();
                Intrinsics.checkNotNullExpressionValue(upiWalletBalance2, "getUpiWalletBalance(...)");
                String string2 = mContext2.getString(i11, AmountFormatUtils.priceWithDecimal(upiWalletBalance2.doubleValue()));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                disableUpiWalletView(string2, item);
            }
        }
        if (item.isUpiWalletSyncedFailed()) {
            String string3 = getMContext().getString(R.string.pg_upi_wallet_error_sync);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            disableUpiWalletView(string3, item);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor
    public String checkSufficientBalance(Double availableBalance) {
        if (PromoHelper.INSTANCE.getInstance().isBalanceSufficient(availableBalance)) {
            return null;
        }
        return getMContext().getString(R.string.pg_native_insufficent_balance);
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor
    public void onBalanceFetchError(String errorMessage, String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        this.upiBalance = -1.0d;
        UpiBankBalanceUpdateListener upiBankBalanceUpdateListener = this.upiBankBalanceUpdateListener;
        if (upiBankBalanceUpdateListener != null) {
            upiBankBalanceUpdateListener.onBalanceFetched(accRefId, Double.valueOf(-1.0d));
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor
    public void onBalanceFetched(String availableBalance, String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        double d10 = AmountFormatUtils.parseDouble(availableBalance);
        this.upiBalance = d10;
        UpiBankBalanceUpdateListener upiBankBalanceUpdateListener = this.upiBankBalanceUpdateListener;
        if (upiBankBalanceUpdateListener != null) {
            upiBankBalanceUpdateListener.onBalanceFetched(accRefId, Double.valueOf(d10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x037a  */
    /* JADX WARN: Code duplicated, block: B:176:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:181:0x0600  */
    /* JADX WARN: Code duplicated, block: B:183:0x0608  */
    /* JADX WARN: Code duplicated, block: B:188:0x062a  */
    /* JADX WARN: Code duplicated, block: B:193:0x0651  */
    @Override // net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder
    public void bindView(PromoPayOptionAdapterParam item) {
        int i10;
        String strSubstring;
        String string;
        UpiBankBalanceUpdateListener upiBankBalanceUpdateListener;
        boolean zIsEmiAvailable;
        Body body;
        Boolean redemptionAllowed;
        CJRFetchBalanceResponse fetchBalanceResponse;
        Body body2;
        Body body3;
        BalanceInfo balanceInfo;
        Body body4;
        BalanceInfo balanceInfo2;
        BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner;
        BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner2;
        setDefaultViewProperty();
        String subventionType = null;
        if (item != null && item.getVIEWTYPE() == 12 && (item.getData() instanceof PaymentModes)) {
            BaseDataModel data = item.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PaymentModes");
            PaymentModes paymentModes = (PaymentModes) data;
            LRNDetail lrnDetails = paymentModes.getLrnDetails();
            UpiWalletHelper.Companion companion = UpiWalletHelper.INSTANCE;
            String bankInfoForUpiWallet = companion.getBankInfoForUpiWallet(getMContext(), paymentModes);
            i10 = 4;
            this.binding.tvSavedCardTitle.setText(companion.getUpiWalletTitle(paymentModes));
            this.binding.tvSavedCardNumber.setVisibility(8);
            if (bankInfoForUpiWallet != null) {
                this.binding.tvSavedCardNumber.setText(bankInfoForUpiWallet);
                this.binding.tvSavedCardNumber.setVisibility(0);
                VpaBankAccountDetail vPAAccount = companion.getVPAAccount(paymentModes.getLrnDetails());
                TextView textView = this.binding.tvSavedCardNumber;
                String maskedAccountNumber = vPAAccount != null ? vPAAccount.getMaskedAccountNumber() : null;
                Intrinsics.checkNotNull(maskedAccountNumber);
                String maskedAccountNumber2 = vPAAccount.getMaskedAccountNumber();
                Intrinsics.checkNotNull(maskedAccountNumber2);
                String strSubstring2 = maskedAccountNumber.substring(maskedAccountNumber2.length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                textView.setContentDescription(SDKUtility.wordInAString(bankInfoForUpiWallet, strSubstring2));
            }
            this.binding.tvPpblFetch.setVisibility(0);
            if (lrnDetails.getLogo() == null) {
                this.binding.ivBankLogo.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getMContext(), R.drawable.ic_upi_wallet));
            } else {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(getMContext()), lrnDetails.getLogo(), null, 2, null);
                int i11 = R.drawable.ic_upi_wallet;
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), this.binding.ivBankLogo, null, 2, null);
            }
            if (item.isSelected() && (bankOfferPPBLCheckBalanceListner2 = this.checkBalanceListner) != null) {
                bankOfferPPBLCheckBalanceListner2.disableApplyOffer(false);
            }
            this.binding.tvWalletErrorMessage.setVisibility(8);
            updateUpiWalletBalanceView(item);
        } else {
            i10 = 4;
            if (item != null && item.getVIEWTYPE() == 6) {
                this.binding.tvSavedCardTitle.setText(getMContext().getString(R.string.pg_configured_postpaid_display_name));
                this.binding.ivBankLogo.setImageResource(R.drawable.ic_paytm_postpaid_fgm);
                if (item.isSelected()) {
                    this.binding.tvPpblFetch.setVisibility(0);
                    BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner3 = this.checkBalanceListner;
                    if (bankOfferPPBLCheckBalanceListner3 != null) {
                        bankOfferPPBLCheckBalanceListner3.disableApplyOffer(false);
                    }
                }
                if (item.getFetchBalanceResponse() != null) {
                    BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner4 = this.checkBalanceListner;
                    if (bankOfferPPBLCheckBalanceListner4 != null) {
                        bankOfferPPBLCheckBalanceListner4.disableApplyOffer(true);
                    }
                    this.binding.tvPpblFetch.setVisibility(8);
                    CJRFetchBalanceResponse fetchBalanceResponse2 = item.getFetchBalanceResponse();
                    String value = (fetchBalanceResponse2 == null || (body4 = fetchBalanceResponse2.getBody()) == null || (balanceInfo2 = body4.getBalanceInfo()) == null) ? null : balanceInfo2.getValue();
                    if (ExtensionsKt.isNotNullNotBlank(value)) {
                        this.binding.tvSavedCardNumber.setVisibility(0);
                        this.binding.tvSavedCardNumber.setText(getMContext().getString(R.string.pg_nativesdk_balance_postpaid, AmountFormatUtils.priceWithDecimal(value)));
                    }
                }
            } else if (item != null && item.getVIEWTYPE() == 5) {
                BaseDataModel data2 = item.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PaymentModes");
                this.binding.tvSavedCardTitle.setText(getMContext().getString(R.string.pg_configured_ppbl_display_name));
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(getMContext()), ((PaymentModes) data2).getPayChannelOptions().get(0).getBankLogoUrl(), null, 2, null).zPJpxWz(Integer.valueOf(R.drawable.ic_paytm_payments_bank)).aB0u11(Integer.valueOf(R.drawable.ic_ppbl_logo)).ivfTYNl(B7.AAnYcst.AUTOMATIC), this.binding.ivBankLogo, null, 2, null);
                if (item.isSelected()) {
                    this.binding.tvPpblFetch.setVisibility(0);
                    BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner5 = this.checkBalanceListner;
                    if (bankOfferPPBLCheckBalanceListner5 != null) {
                        bankOfferPPBLCheckBalanceListner5.disableApplyOffer(false);
                    }
                }
                if (item.getFetchBalanceResponse() != null) {
                    BankOfferPPBLCheckBalanceListner bankOfferPPBLCheckBalanceListner6 = this.checkBalanceListner;
                    if (bankOfferPPBLCheckBalanceListner6 != null) {
                        bankOfferPPBLCheckBalanceListner6.disableApplyOffer(true);
                    }
                    this.binding.tvPpblFetch.setVisibility(8);
                    this.binding.tvSavedCardNumber.setVisibility(0);
                    CJRFetchBalanceResponse fetchBalanceResponse3 = item.getFetchBalanceResponse();
                    String value2 = (fetchBalanceResponse3 == null || (body3 = fetchBalanceResponse3.getBody()) == null || (balanceInfo = body3.getBalanceInfo()) == null) ? null : balanceInfo.getValue();
                    if (ExtensionsKt.isNotNullNotBlank(value2)) {
                        this.binding.tvSavedCardNumber.setText(getMContext().getString(R.string.pg_nativesdk_balance_ppbl, AmountFormatUtils.priceWithDecimal(value2)));
                    } else {
                        this.binding.tvSavedCardNumber.setText(getMContext().getString(R.string.pg_upi_wallet_error_sync));
                    }
                    CJRFetchBalanceResponse fetchBalanceResponse4 = item.getFetchBalanceResponse();
                    if (fetchBalanceResponse4 != null && (body = fetchBalanceResponse4.getBody()) != null && (redemptionAllowed = body.getRedemptionAllowed()) != null && redemptionAllowed.booleanValue() && (fetchBalanceResponse = item.getFetchBalanceResponse()) != null && (body2 = fetchBalanceResponse.getBody()) != null) {
                        double redeemableInvestmentBalance = body2.getRedeemableInvestmentBalance();
                        if (redeemableInvestmentBalance > 0.0d) {
                            this.binding.tvAvailableWalletBalance.setVisibility(0);
                            this.binding.tvAvailableWalletBalance.setText(getMContext().getString(R.string.pg_nativesdk_fdbalance_indusind_new, AmountFormatUtils.priceWithDecimal(redeemableInvestmentBalance)));
                        }
                    }
                }
            } else {
                if (item == null || item.getVIEWTYPE() != 1 || !(item.getData() instanceof PayChannelOptions)) {
                    if (item != null && item.getVIEWTYPE() == 0 && (item.getData() instanceof SavedInstruments)) {
                        BaseDataModel data3 = item.getData();
                        Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.SavedInstruments");
                        SavedInstruments savedInstruments = (SavedInstruments) data3;
                        zIsEmiAvailable = savedInstruments.isEmiAvailable();
                        subventionType = savedInstruments.getSubventionType();
                        savedCardView(savedInstruments);
                    } else if (item != null && item.getVIEWTYPE() == 3 && (item.getData() instanceof VpaBankAccountDetail)) {
                        BaseDataModel data4 = item.getData();
                        Intrinsics.checkNotNull(data4, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                        VpaBankAccountDetail vpaBankAccountDetail = (VpaBankAccountDetail) data4;
                        UpiUtils.isCCUpi(vpaBankAccountDetail);
                        String titleForSavedVpa = UpiUtils.getTitleForSavedVpa(getMContext(), vpaBankAccountDetail);
                        this.binding.tvSavedCardTitle.setText(titleForSavedVpa);
                        String maskedAccountNumber3 = vpaBankAccountDetail.getMaskedAccountNumber();
                        if (maskedAccountNumber3 == null) {
                            strSubstring = "";
                        } else {
                            String maskedAccountNumber4 = vpaBankAccountDetail.getMaskedAccountNumber();
                            strSubstring = maskedAccountNumber3.substring((maskedAccountNumber4 != null ? maskedAccountNumber4.length() : 0) - 4);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (strSubstring == null) {
                                strSubstring = "";
                            }
                        }
                        this.accessibilityText = SDKUtility.wordInAString(titleForSavedVpa, strSubstring);
                        this.binding.ivBhimUpi.setVisibility(0);
                        if (vpaBankAccountDetail.getBankLogoUrl() == null) {
                            this.binding.ivBankLogo.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getMContext(), R.drawable.single_upi_onboarding_icon));
                        } else {
                            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(getMContext()), vpaBankAccountDetail.getBankLogoUrl(), null, 2, null);
                            int i12 = R.drawable.single_upi_onboarding_icon;
                            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2.aB0u11(Integer.valueOf(i12)).zPJpxWz(Integer.valueOf(i12)).pwNLHN6(true).ivfTYNl(B7.AAnYcst.AUTOMATIC), this.binding.ivBankLogo, null, 2, null);
                        }
                        ImageView icUpiCCLogo = this.binding.icUpiCCLogo;
                        Intrinsics.checkNotNullExpressionValue(icUpiCCLogo, "icUpiCCLogo");
                        ExtensionsKt.gone(icUpiCCLogo);
                        this.binding.tvSavedCardNumber.setVisibility(8);
                        this.binding.upiBalanceView.setVisibility(0);
                        PromoHelper.Companion companion2 = PromoHelper.INSTANCE;
                        double amount = companion2.getInstance().getAmount() - companion2.getInstance().getInstantDiscount();
                        boolean zIsPostpaidVpa = UpiPostpaidEligibilityHelper.isPostpaidVpa(vpaBankAccountDetail);
                        String strApplyPostpaidEligibilityToPromoItem = zIsPostpaidVpa ? UpiPostpaidEligibilityHelper.applyPostpaidEligibilityToPromoItem(item, vpaBankAccountDetail, amount, getMContext()) : null;
                        if (strApplyPostpaidEligibilityToPromoItem != null) {
                            this.binding.upiBalanceView.setVisibility(8);
                            this.binding.tvWalletErrorMessage.setVisibility(0);
                            this.binding.tvWalletErrorMessage.setText(strApplyPostpaidEligibilityToPromoItem);
                        } else if (zIsPostpaidVpa) {
                            Double availableLimitForEnabledPostpaid = UpiPostpaidEligibilityHelper.getAvailableLimitForEnabledPostpaid(amount);
                            if (availableLimitForEnabledPostpaid != null) {
                                item.setUpiBankBalance(availableLimitForEnabledPostpaid);
                                this.binding.upiBalanceView.updateCheckBalanceLayout$nativesdk_release(availableLimitForEnabledPostpaid);
                            } else if (item.getUpiBankBalance() == null) {
                                this.binding.upiBalanceView.setInitialView(getMContext(), vpaBankAccountDetail, this);
                            } else {
                                this.binding.upiBalanceView.updateCheckBalanceLayout$nativesdk_release(item.getUpiBankBalance());
                            }
                        } else if (item.getUpiBankBalance() == null) {
                            this.binding.upiBalanceView.setInitialView(getMContext(), vpaBankAccountDetail, this);
                        } else {
                            this.binding.upiBalanceView.updateCheckBalanceLayout$nativesdk_release(item.getUpiBankBalance());
                        }
                        if (item.isVpaDisabled() || Intrinsics.areEqual(vpaBankAccountDetail.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
                            if (item.isSelected() && (upiBankBalanceUpdateListener = this.upiBankBalanceUpdateListener) != null) {
                                upiBankBalanceUpdateListener.selectNextEnabledPayOption(getAdapterPosition() + 1);
                            }
                            item.setSelected(false);
                            this.binding.rbSavedCardLabel.setChecked(false);
                            this.binding.savedCardContainer.setEnabled(false);
                            this.binding.savedCardContainer.setClickable(false);
                            this.binding.savedCardContainer.setAlpha(0.5f);
                            View interactionBlocker = this.binding.interactionBlocker;
                            Intrinsics.checkNotNullExpressionValue(interactionBlocker, "interactionBlocker");
                            ExtensionsKt.visible(interactionBlocker);
                            this.binding.rbSavedCardLabel.setEnabled(false);
                            this.binding.rbSavedCardLabel.setClickable(false);
                            if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
                                SourceInfoMessage sourceInfoMessage = vpaBankAccountDetail.getSourceInfoMessage();
                                if (sourceInfoMessage == null || (string = sourceInfoMessage.getMessage()) == null) {
                                    string = getMContext().getString(R.string.pg_upi_disabled_error_message);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                }
                                this.binding.upiBalanceView.setVisibility(8);
                                this.binding.tvWalletErrorMessage.setVisibility(0);
                                this.binding.tvWalletErrorMessage.setText(string);
                            }
                        }
                    } else if (item != null && item.getVIEWTYPE() == 11) {
                        this.binding.tvSavedCardNumber.setVisibility(8);
                        this.binding.tvSavedCardTitle.setText(getMContext().getString(R.string.pg_configured_balance_display_name));
                        this.binding.ivBankLogo.setImageResource(R.drawable.ic_wallet_icon_fgm);
                        this.binding.tvAvailableWalletBalance.setVisibility(0);
                        this.binding.tvAvailableWalletBalance.setText(getMContext().getString(R.string.pg_nativesdk_balance, AmountFormatUtils.priceWithDecimal(item.getWalletBalance())));
                        if (item.getUserWalletReactivation().booleanValue() && item.getShouldContinueReactivation().booleanValue()) {
                            this.binding.rlWalletError.setVisibility(0);
                            Context mContext = getMContext();
                            int i13 = R.string.pg_wallet_reactivate_wallet;
                            String string2 = mContext.getString(i13);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            String string3 = GTMLoader.getString(SDKConstants.PG_KEY_GTM_WALLET_REACTIVATION_STRING, string2);
                            if (TextUtils.isEmpty(string3)) {
                                string3 = getMContext().getString(i13);
                            }
                            this.binding.tvWalletError.setText(string3);
                            this.binding.rlWalletError.setVisibility(0);
                        } else if (item.isWalletDisabled()) {
                            this.binding.tvWalletErrorMessage.setVisibility(0);
                            this.binding.tvWalletErrorMessage.setText(item.getWalletDisableErrorMessage());
                            this.binding.rlWalletError.setVisibility(8);
                        } else {
                            this.binding.rlWalletError.setVisibility(8);
                        }
                    }
                    if (item != null) {
                        if (item.getVIEWTYPE() != 11 && item.isWalletDisabled()) {
                            this.binding.rbSavedCardLabel.setChecked(false);
                            this.binding.rbSavedCardLabel.setEnabled(false);
                            this.binding.rbSavedCardLabel.setClickable(false);
                            this.binding.rbSavedCardLabel.setVisibility(i10);
                        } else if (item.getVIEWTYPE() == 12 || !(item.isWalletDisabled() || item.isUpiWalletSyncedFailed())) {
                            this.binding.rbSavedCardLabel.setVisibility(0);
                            this.binding.rbSavedCardLabel.setChecked(item.isSelected());
                            this.binding.tvSavedCardTitle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoSavedInstrumentViewHolder$bindView$6$1
                                @Override // android.view.View.AccessibilityDelegate
                                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                                    Context mContext2;
                                    int i14;
                                    Intrinsics.checkNotNullParameter(host, "host");
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    super.onInitializeAccessibilityNodeInfo(host, info);
                                    if (this.this$0.binding.rbSavedCardLabel.isChecked()) {
                                        mContext2 = this.this$0.getMContext();
                                        i14 = R.string.pg_selected;
                                    } else {
                                        mContext2 = this.this$0.getMContext();
                                        i14 = R.string.pg_not_selected;
                                    }
                                    String string4 = mContext2.getString(i14);
                                    Intrinsics.checkNotNull(string4);
                                    CharSequence text = this.this$0.accessibilityText;
                                    if (text == null) {
                                        text = this.this$0.binding.tvSavedCardTitle.getText();
                                    }
                                    info.setText(((Object) text) + " " + string4);
                                }
                            });
                        } else {
                            this.binding.rbSavedCardLabel.setChecked(false);
                            this.binding.rbSavedCardLabel.setEnabled(false);
                            this.binding.rbSavedCardLabel.setClickable(false);
                        }
                    }
                    if (item != null || item.getVIEWTYPE() != 11) {
                        this.binding.rlWalletError.setVisibility(8);
                    }
                    commonView(item, zIsEmiAvailable, subventionType);
                    if ((!(item == null && item.getVIEWTYPE() == 5) && (item == null || item.getVIEWTYPE() != 6)) || !item.isSelected() || (bankOfferPPBLCheckBalanceListner = this.checkBalanceListner) == null) {
                        return;
                    }
                    bankOfferPPBLCheckBalanceListner.ppblCheckBalance(item);
                    return;
                }
                BaseDataModel data5 = item.getData();
                Intrinsics.checkNotNull(data5, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PayChannelOptions");
                PayChannelOptions payChannelOptions = (PayChannelOptions) data5;
                String str = payChannelOptions.getChannelNameRegional() + " Net Banking";
                String iconUrl = payChannelOptions.getIconUrl();
                if (iconUrl != null) {
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(getMContext()), iconUrl, null, 2, null), this.binding.ivBankLogo, null, 2, null);
                }
                this.binding.tvSavedCardTitle.setText(str);
                this.binding.tvSavedCardNumber.setVisibility(8);
            }
        }
        zIsEmiAvailable = false;
        if (item != null) {
            if (item.getVIEWTYPE() != 11) {
                if (item.getVIEWTYPE() == 12) {
                    this.binding.rbSavedCardLabel.setVisibility(0);
                    this.binding.rbSavedCardLabel.setChecked(item.isSelected());
                    this.binding.tvSavedCardTitle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoSavedInstrumentViewHolder$bindView$6$1
                        @Override // android.view.View.AccessibilityDelegate
                        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                            Context mContext2;
                            int i14;
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            if (this.this$0.binding.rbSavedCardLabel.isChecked()) {
                                mContext2 = this.this$0.getMContext();
                                i14 = R.string.pg_selected;
                            } else {
                                mContext2 = this.this$0.getMContext();
                                i14 = R.string.pg_not_selected;
                            }
                            String string4 = mContext2.getString(i14);
                            Intrinsics.checkNotNull(string4);
                            CharSequence text = this.this$0.accessibilityText;
                            if (text == null) {
                                text = this.this$0.binding.tvSavedCardTitle.getText();
                            }
                            info.setText(((Object) text) + " " + string4);
                        }
                    });
                } else {
                    this.binding.rbSavedCardLabel.setVisibility(0);
                    this.binding.rbSavedCardLabel.setChecked(item.isSelected());
                    this.binding.tvSavedCardTitle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoSavedInstrumentViewHolder$bindView$6$1
                        @Override // android.view.View.AccessibilityDelegate
                        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                            Context mContext2;
                            int i14;
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            if (this.this$0.binding.rbSavedCardLabel.isChecked()) {
                                mContext2 = this.this$0.getMContext();
                                i14 = R.string.pg_selected;
                            } else {
                                mContext2 = this.this$0.getMContext();
                                i14 = R.string.pg_not_selected;
                            }
                            String string4 = mContext2.getString(i14);
                            Intrinsics.checkNotNull(string4);
                            CharSequence text = this.this$0.accessibilityText;
                            if (text == null) {
                                text = this.this$0.binding.tvSavedCardTitle.getText();
                            }
                            info.setText(((Object) text) + " " + string4);
                        }
                    });
                }
            } else if (item.getVIEWTYPE() == 12) {
                this.binding.rbSavedCardLabel.setVisibility(0);
                this.binding.rbSavedCardLabel.setChecked(item.isSelected());
                this.binding.tvSavedCardTitle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoSavedInstrumentViewHolder$bindView$6$1
                    @Override // android.view.View.AccessibilityDelegate
                    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        Context mContext2;
                        int i14;
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        if (this.this$0.binding.rbSavedCardLabel.isChecked()) {
                            mContext2 = this.this$0.getMContext();
                            i14 = R.string.pg_selected;
                        } else {
                            mContext2 = this.this$0.getMContext();
                            i14 = R.string.pg_not_selected;
                        }
                        String string4 = mContext2.getString(i14);
                        Intrinsics.checkNotNull(string4);
                        CharSequence text = this.this$0.accessibilityText;
                        if (text == null) {
                            text = this.this$0.binding.tvSavedCardTitle.getText();
                        }
                        info.setText(((Object) text) + " " + string4);
                    }
                });
            } else {
                this.binding.rbSavedCardLabel.setVisibility(0);
                this.binding.rbSavedCardLabel.setChecked(item.isSelected());
                this.binding.tvSavedCardTitle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoSavedInstrumentViewHolder$bindView$6$1
                    @Override // android.view.View.AccessibilityDelegate
                    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        Context mContext2;
                        int i14;
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        if (this.this$0.binding.rbSavedCardLabel.isChecked()) {
                            mContext2 = this.this$0.getMContext();
                            i14 = R.string.pg_selected;
                        } else {
                            mContext2 = this.this$0.getMContext();
                            i14 = R.string.pg_not_selected;
                        }
                        String string4 = mContext2.getString(i14);
                        Intrinsics.checkNotNull(string4);
                        CharSequence text = this.this$0.accessibilityText;
                        if (text == null) {
                            text = this.this$0.binding.tvSavedCardTitle.getText();
                        }
                        info.setText(((Object) text) + " " + string4);
                    }
                });
            }
        }
        if (item != null) {
            this.binding.rlWalletError.setVisibility(8);
        } else {
            this.binding.rlWalletError.setVisibility(8);
        }
        commonView(item, zIsEmiAvailable, subventionType);
        if (item == null) {
        }
    }
}
