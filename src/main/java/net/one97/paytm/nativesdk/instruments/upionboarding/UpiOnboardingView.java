package net.one97.paytm.nativesdk.instruments.upionboarding;

import aedbszp.MY3jR;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.UpiOnboardingLayoutBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiOnboardingView extends PGBaseView {
    private boolean isLayoutManuallyClicked;
    private UpiOnboardingViewModel model;
    private ViewGroup parentViewGroup;
    private UpiOnboardingLayoutBinding upiOnboardingLayoutBinding;

    public UpiOnboardingView(Context context, Instruments instruments, ViewGroup viewGroup) {
        super(instruments, context);
        this.isLayoutManuallyClicked = true;
        this.context = context;
        this.parentViewGroup = viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickOnLayout() {
        if (CardEmiUtils.countSavedUpiWithMpinSet("MERCHANT", true) <= 0 && CardEmiUtils.countSavedUpiWithMpinSet("MERCHANT", false) <= 0) {
            selectInstrument();
        } else if (this.isLayoutManuallyClicked) {
            UpiUtils.proceedWithUPIOnboarding(this.context, "UPI");
        } else {
            openNextInstrument();
        }
    }

    private void selectInstrument() {
        if (isSelected()) {
            return;
        }
        DirectPaymentBL.getInstance().closeOpnedView();
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ONBOARDING, SDKConstants.UPI_PAY_FROM_ANY_BANK, MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getAmount(), MerchantBL.getMerchantInstance().getMid()));
        setSelected(true);
        this.upiOnboardingLayoutBinding.rbCheck.setChecked(true);
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        if (this.isLayoutManuallyClicked) {
            PayUtility.sendDefaultPaymodeGAEvent();
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        }
        this.model.setProceedBtnText(this.context.getString(R.string.pg_native_upi_option_pay));
        this.model.setPaySecurelyText();
        if (PaytmBaseView.isOnceClicked) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.upionboarding.UpiOnboardingView.2
                @Override // java.lang.Runnable
                public void run() {
                    UpiOnboardingView upiOnboardingView = UpiOnboardingView.this;
                    upiOnboardingView.checkForScrollTo(upiOnboardingView.upiOnboardingLayoutBinding.getRoot());
                }
            }, 200L);
        }
        PaytmBaseView.isOnceClicked = true;
        this.isLayoutManuallyClicked = true;
    }

    private Drawable setVectorForPreLollipop(int i10, Context context) {
        return context.getResources().getDrawable(i10, context.getTheme());
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        setSelected(false);
        this.model.setProceedBtnText(null);
        this.model.setPaySecurelyText();
        this.upiOnboardingLayoutBinding.rbCheck.setChecked(false);
    }

    public PaytmBaseView getUpiOnBoardingView() {
        this.upiOnboardingLayoutBinding = UpiOnboardingLayoutBinding.bind(SdkThemeUtils.inflateSafely(this.context, R.layout.upi_onboarding_layout, null, false));
        UpiOnboardingViewModel upiOnboardingViewModel = new UpiOnboardingViewModel(this.context, this);
        this.model = upiOnboardingViewModel;
        this.upiOnboardingLayoutBinding.setModel(upiOnboardingViewModel);
        this.view = this.upiOnboardingLayoutBinding.getRoot();
        this.upiOnboardingLayoutBinding.parentLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upionboarding.UpiOnboardingView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UpiOnboardingView.this.clickOnLayout();
            }
        });
        if (CardEmiUtils.countSavedUpiWithMpinSet("MERCHANT", true) > 0 || CardEmiUtils.countSavedUpiWithMpinSet("MERCHANT", false) > 0) {
            this.upiOnboardingLayoutBinding.singleUpiOnboardingView.setVisibility(8);
            this.upiOnboardingLayoutBinding.newUpiOnboardingView.setVisibility(0);
        } else {
            this.upiOnboardingLayoutBinding.singleUpiOnboardingView.setVisibility(0);
            this.upiOnboardingLayoutBinding.newUpiOnboardingView.setVisibility(8);
        }
        this.upiOnboardingLayoutBinding.singleUpiOnboardingMainText.setText(R.string.new_upi_onboarding_main_text);
        this.upiOnboardingLayoutBinding.singleUpiOnboardingSubText.setText(R.string.new_upi_onboarding_sub_text);
        this.upiOnboardingLayoutBinding.newupiOnboardingTextView.setText(R.string.pg_new_bank_acc_to_upi);
        if (DirectPaymentBL.getInstance().getGtmStringValues() == null || TextUtils.isEmpty((String) DirectPaymentBL.getInstance().getGtmStringValues().get("offlineUpiPromotionalText"))) {
            this.upiOnboardingLayoutBinding.tvOfferText.setVisibility(8);
        } else {
            this.upiOnboardingLayoutBinding.tvOfferText.setVisibility(0);
            this.upiOnboardingLayoutBinding.tvOfferText.setText((String) DirectPaymentBL.getInstance().getGtmStringValues().get("offlineUpiPromotionalText"));
        }
        this.upiOnboardingLayoutBinding.newupiOnboardingIcon.setImageDrawable(SdkThemeUtils.getDrawable(this.context, R.drawable.new_upi_onboarding_icon));
        this.upiOnboardingLayoutBinding.singleUpiOnboardingIcon.setImageDrawable(SdkThemeUtils.getDrawable(this.context, R.drawable.single_upi_onboarding_icon));
        return this;
    }

    public void hideView() {
        this.upiOnboardingLayoutBinding.parentLayout.setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        UpiUtils.proceedWithUPIOnboarding(this.context, "UPI");
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        PaymentModeUtils.updatePaymentOptionChangedHashmap(this, SDKConstants.GA_KEY_NEW);
        this.isLayoutManuallyClicked = false;
        clickOnLayout();
    }

    public void openNextInstrument() {
        this.isLayoutManuallyClicked = true;
        Intent intent = new Intent();
        intent.setAction(SDKConstants.SELECT_NEXT_INSTRUMENT);
        intent.putExtra(SDKConstants.SELECTED_INSTRUMENT, SDKConstants.GA_KEY_UPI_ONBOARDING);
        MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.model.setPaySecurelyText();
    }
}
