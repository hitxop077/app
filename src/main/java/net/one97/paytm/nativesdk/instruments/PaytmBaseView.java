package net.one97.paytm.nativesdk.instruments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import java.util.Iterator;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PaytmBaseView implements BaseViewActions {
    public static boolean isOnceClicked;
    protected Context context;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f3971id;
    private String instrumentName;
    protected InstrumentProceedButton instrumentProceedButton;
    protected Instruments instruments;
    private boolean isSelected;
    public RkdvoZ mLifeCycleOwner;
    protected NestedScrollView scrollView;
    protected View view;
    public boolean isDefaultSelect = false;
    public boolean getFocus = true;
    public boolean isMorePaymentOption = false;
    public boolean isUpiCollect = false;
    private boolean isVisaSingleClickEligible = true;
    private boolean isDisabled = false;
    protected boolean isRegistered = false;
    protected int headerBottomY = 0;
    protected int payButtonTopY = 0;

    public PaytmBaseView() {
    }

    private void disableUIInteraction() {
        Object obj = this.context;
        if (obj instanceof ActivityInteractor) {
            ((ActivityInteractor) obj).disableUiInteraction();
        }
    }

    private void enableUiInteraction() {
        Object obj = this.context;
        if (obj instanceof ActivityInteractor) {
            ((ActivityInteractor) obj).enableUiInteraction();
        }
    }

    public static /* synthetic */ void eszJ2B0a(View view, NestedScrollView nestedScrollView, int i10, int i11) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i12 = iArr[1];
        int height = view.getHeight() + i12;
        int[] iArr2 = new int[2];
        nestedScrollView.getLocationInWindow(iArr2);
        int i13 = iArr2[1] + i10;
        if (i12 < i13) {
            nestedScrollView.fIz14cTt(0, i12 - i13, 800);
        } else if (height > i11) {
            nestedScrollView.fIz14cTt(0, height - i11, 800);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollToTop$2(View view) {
        Instruments instruments;
        if (view == null || view.getParent() == null || ((ViewGroup) view.getParent()) == null || (instruments = this.instruments) == null || instruments.getScrollView() == null) {
            return;
        }
        this.instruments.getScrollView().requestChildFocus(view, view);
        view.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollViewToTop$1(int i10) {
        Instruments instruments = this.instruments;
        if (instruments == null || instruments.getScrollView() == null) {
            return;
        }
        this.instruments.getScrollView().fIz14cTt(0, i10, 400);
    }

    public void checkForScrollTo(View view) {
        if (DirectPaymentBL.getInstance().isPGOverlayFlow() || (this.isDefaultSelect && DirectPaymentBL.getInstance().isPaytmWalletChecked())) {
            if (!DirectPaymentBL.getInstance().isPGOverlayFlow() || MerchantBL.getMerchantInstance().getPgOverlayPromoFlow() == null) {
                return;
            }
            scrollToTop(view);
            return;
        }
        if (isOnceClicked) {
            scrollToTop(view, 0);
        } else {
            scrollToTop(view, 48);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public boolean checkValidatePromoText(boolean z10) {
        return false;
    }

    public abstract void closeView();

    public void enableDisableAccessibility(Boolean bool) {
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (it2.hasNext()) {
            Fragment fragmentIQPti = ((InstrumentActivity) this.context).getSupportFragmentManager().iQPti(it2.next());
            if (fragmentIQPti instanceof BaseInstrumentSheet) {
                if (bool.booleanValue()) {
                    ((BaseInstrumentSheet) fragmentIQPti).enableAccessibility();
                } else {
                    ((BaseInstrumentSheet) fragmentIQPti).disableAccessibility();
                }
            }
        }
    }

    public Context getContext() {
        return this.context;
    }

    public String getId() {
        return this.f3971id;
    }

    public String getInstrumentName() {
        return this.instrumentName;
    }

    public Object getVerifyResponseModel() {
        return null;
    }

    public View getView() {
        return this.view;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public boolean getViewSelected() {
        return false;
    }

    public void hidePaymentProgressbar(View view) {
        enableUiInteraction();
        if (view != null) {
            int i10 = R.id.ltv_loading;
            if (view.findViewById(i10) == null && view.findViewById(R.id.ltv_loading1) == null) {
                return;
            }
            DirectPaymentBL.getInstance().setTransactionProcessing(false);
            int i11 = R.id.proceed_button_container;
            if (view.findViewById(i11) != null) {
                view.findViewById(i11).setBackgroundResource(R.drawable.nativesdk_button_click);
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(i10);
            if (lottieAnimationView == null) {
                lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.ltv_loading1);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("Payments-Loader.json");
                lottieAnimationView.loop(true);
                lottieAnimationView.pauseAnimation();
                lottieAnimationView.setVisibility(8);
            }
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && (this instanceof UpiPushView) && this.isSelected) {
                return;
            }
            int i12 = R.id.paysecurely;
            if (view.findViewById(i12) != null) {
                view.findViewById(i12).setVisibility(0);
            }
        }
    }

    public boolean isBroadcastRegistered() {
        return this.isRegistered;
    }

    public boolean isDisabled() {
        return this.isDisabled;
    }

    public boolean isEmiHybridDisabled() {
        return false;
    }

    public boolean isGetFocus() {
        return this.getFocus;
    }

    public boolean isHybridDisabled() {
        return false;
    }

    public boolean isMorePaymentOption() {
        return this.isMorePaymentOption;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isUpiCollect() {
        return this.isUpiCollect;
    }

    public boolean isVSCPEligible() {
        return this.isVisaSingleClickEligible;
    }

    public abstract void openAutoInstrument(boolean z10);

    public void registerBroadcast() {
        this.isRegistered = true;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void registerBroadcastReceiver(BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.UNREGISTER_BROADCAST);
        intentFilter.addAction(SDKConstants.HYBRID_WALLET_CHECKED_UNCHECKED);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(broadcastReceiver, intentFilter);
    }

    public void registerReciever(Context context, BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.UNCHECK_VIEWS_ACTION_FILTER);
        intentFilter.addAction(SDKConstants.UNREGISTER_BROADCAST);
        intentFilter.addAction(SDKConstants.EMI_REFRESH_FILTER);
        aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).eLbhX59K(broadcastReceiver, intentFilter);
    }

    public void scrollCardToTop(final View view, final int i10) {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.PaytmBaseView.1
            @Override // java.lang.Runnable
            public void run() {
                Instruments instruments;
                View view2 = view;
                if (view2 == null || view2.getParent() == null || ((ViewGroup) view.getParent()) == null || (instruments = PaytmBaseView.this.instruments) == null || instruments.getScrollView() == null) {
                    return;
                }
                PaytmBaseView.this.instruments.getScrollView().fIz14cTt(0, i10, 200);
            }
        }, 200L);
    }

    public void scrollToInstrumentIfNeeded(final View view) {
        Instruments instruments = this.instruments;
        final NestedScrollView scrollView = instruments != null ? instruments.getScrollView() : null;
        if (scrollView == null || view == null) {
            return;
        }
        final int headerBottomY = DirectPaymentBL.getInstance().getHeaderBottomY();
        final int proceedButtonTopY = DirectPaymentBL.getInstance().getProceedButtonTopY();
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                PaytmBaseView.eszJ2B0a(view, scrollView, headerBottomY, proceedButtonTopY);
            }
        }, 200L);
    }

    public void scrollToTop(View view, int i10) {
        scrollToInstrumentIfNeeded(view);
    }

    public void scrollViewToTop(View view) {
        final int i10;
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            i10 = 0;
        } else {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int height = view.getRootView().getHeight() - view.getHeight();
            int i11 = iArr[1];
            if (height > i11) {
                height /= 2;
            }
            i10 = i11 - height;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$scrollViewToTop$1(i10);
            }
        }, 200L);
    }

    public void setDisabled(boolean z10) {
        this.isDisabled = z10;
    }

    public void setGetFocus(boolean z10) {
        this.getFocus = z10;
    }

    public void setId(String str) {
        this.f3971id = str;
    }

    public void setInstrumentName(String str) {
        this.instrumentName = str;
    }

    public void setIsVSCPEligible(boolean z10) {
        this.isVisaSingleClickEligible = z10;
    }

    public void setLifeCycleObserve(RkdvoZ rkdvoZ) {
        this.mLifeCycleOwner = rkdvoZ;
    }

    public void setMorePaymentOption(boolean z10) {
        this.isMorePaymentOption = z10;
    }

    public void setSelected(boolean z10) {
        ViewGroup viewGroup;
        View childAt;
        this.isSelected = z10;
        if (getView() == null || !this.getFocus || (viewGroup = (ViewGroup) getView().getParent()) == null || (childAt = viewGroup.getChildAt(viewGroup.indexOfChild(this.view) + 1)) == null) {
            return;
        }
        TextView textView = (TextView) childAt.findViewById(R.id.tv_renewMsg);
        if (!z10) {
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else if (textView != null) {
            textView.setVisibility(0);
            PayUtility.setRenewMsg(textView, getContext());
        }
    }

    public void setUpiCollect(boolean z10) {
        this.isUpiCollect = z10;
    }

    public void showPaymentProgressbar(View view) {
        disableUIInteraction();
        if (view != null) {
            int i10 = R.id.ltv_loading;
            if (view.findViewById(i10) == null && view.findViewById(R.id.ltv_loading1) == null) {
                return;
            }
            DirectPaymentBL.getInstance().setTransactionProcessing(true);
            int i11 = R.id.proceed_button_container;
            if (view.findViewById(i11) != null) {
                view.findViewById(i11).setBackgroundResource(R.drawable.native_button_onloading);
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(i10);
            if (lottieAnimationView == null) {
                lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.ltv_loading1);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setContentDescription(this.context.getString(R.string.pg_proceed_loader));
                lottieAnimationView.setAnimation("Payments-Loader.json");
                lottieAnimationView.loop(true);
                lottieAnimationView.playAnimation();
            }
            int i12 = R.id.paysecurely;
            if (view.findViewById(i12) != null) {
                view.findViewById(i12).setVisibility(4);
            }
        }
    }

    public void unRegisterBroadcast() {
        this.isRegistered = false;
    }

    public void scrollToTop(final View view) {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$scrollToTop$2(view);
            }
        }, 200L);
    }

    public PaytmBaseView(Instruments instruments) {
        this.instruments = instruments;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void clearChargesAndOffer() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void fetchChargesAndOffer() {
    }

    public void hidePaymentsLoader() {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void refreshLayout() {
    }

    public void startCheckingOfferAnimation() {
    }

    public void stopCheckingOfferAnimation() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void updateBottomSheetHeader() {
    }

    public void changeOfferTextBgColor(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void isViewSelected(boolean z10) {
    }

    public void setProceedButton(InstrumentProceedButton instrumentProceedButton) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void updateProceedButtonState(ProceedButtonState proceedButtonState) {
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
    }
}
