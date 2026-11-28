package net.one97.paytm.nativesdk.instruments.common;

import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet;
import net.one97.paytm.nativesdk.widget.RetryBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J&\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\u0012\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u001c\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0016J\u0012\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J4\u0010 \u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u000eH\u0002J\u0011\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020)H\u0096\u0001R\u0011\u0010\u0003\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010*\u001a\u00020)X\u0096\u000f¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/ActivityInteractorImpl;", "Lnet/one97/paytm/nativesdk/common/listeners/ActivityInteractor;", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "listener", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;)V", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "", "getDisableUiInteraction", "()Z", "setDisableUiInteraction", "(Z)V", "", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, "onPaymentFailed", "errorMsg", "", "errorCode", "transcationProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "enableUiAndHidePaymentsLoader", "showDeviceBindingRetryDailog", "showRetryDialog", "transactionProcessor", "disableSelectedUpiPayOption", "disableUpiWalletPayOption", "isUIEnable", "wrongPinEnteredListener", "checkStatusResponse", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "showUpiEncouragementStrip", "issuingBankRegional", "isOfferAvailable", "offertext", "upiEncouragementStripListener", "Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;", "updateGridSelectedFrag", "updateHelper", "context", "Landroidx/appcompat/app/AppCompatActivity;", "mContext", "getMContext", "()Landroidx/appcompat/app/AppCompatActivity;", "setMContext", "(Landroidx/appcompat/app/AppCompatActivity;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActivityInteractorImpl implements ActivityInteractor, BaseActivityListener {
    public static final int $stable = 8;
    private boolean disableUiInteraction;
    private final BaseActivityListener listener;

    public ActivityInteractorImpl(BaseActivityListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    private final void showDeviceBindingRetryDailog(String errorMsg) {
        DialogUtility.showDialog(getMContext(), errorMsg, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.common.ActivityInteractorImpl.showDeviceBindingRetryDailog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface p10, int p11) {
                Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
                while (it2.hasNext()) {
                    Fragment fragmentIQPti = ActivityInteractorImpl.this.getMContext().getSupportFragmentManager().iQPti(it2.next());
                    if (fragmentIQPti instanceof BaseInstrumentSheet) {
                        ((BaseInstrumentSheet) fragmentIQPti).deselectWalletAfterDeviceBindingFail();
                    }
                }
            }
        });
    }

    private final void showRetryDialog(String errorMsg, TransactionProcessor transactionProcessor) {
        if (transactionProcessor == null || !transactionProcessor.isOnClickFlow()) {
            DialogUtility.showDialog(getMContext(), errorMsg, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.common.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    ActivityInteractorImpl.showRetryDialog$lambda$0(dialogInterface, i10);
                }
            });
            return;
        }
        RetryBottomSheet companion = RetryBottomSheet.INSTANCE.getInstance(errorMsg);
        FragmentManager supportFragmentManager = getMContext().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        companion.show(supportFragmentManager, RetryBottomSheet.TAG);
    }

    private final void updateGridSelectedFrag() {
        Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(GridSelectedBottomSheet.class.getSimpleName());
        if (fragmentIQPti == null || !(fragmentIQPti instanceof GridSelectedBottomSheet)) {
            return;
        }
        if (this.disableUiInteraction) {
            ((GridSelectedBottomSheet) fragmentIQPti).onTransactionStart();
        } else {
            ((GridSelectedBottomSheet) fragmentIQPti).onTransactionStop();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableSelectedUpiPayOption(String errorCode) {
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (it2.hasNext()) {
            Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(it2.next());
            if (fragmentIQPti instanceof BaseInstrumentSheet) {
                ((BaseInstrumentSheet) fragmentIQPti).disableSelectedUpiOption(errorCode);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUiInteraction() {
        DirectPaymentBL.getInstance().setTransactionProcessing(true);
        this.disableUiInteraction = true;
        AppCompatActivity mContext = getMContext();
        int i10 = R.id.disableClickView;
        View viewFindViewById = mContext.findViewById(i10);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = getMContext().findViewById(i10);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setClickable(true);
        }
        updateGridSelectedFrag();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUpiWalletPayOption() {
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (it2.hasNext()) {
            Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(it2.next());
            if (fragmentIQPti instanceof BaseInstrumentSheet) {
                ((BaseInstrumentSheet) fragmentIQPti).disableUpiWalletPayOption();
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiAndHidePaymentsLoader() {
        enableUiInteraction();
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (it2.hasNext()) {
            Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(it2.next());
            if (fragmentIQPti instanceof BaseInstrumentSheet) {
                ((BaseInstrumentSheet) fragmentIQPti).onWebViewFinished();
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiInteraction() {
        DirectPaymentBL.getInstance().setTransactionProcessing(false);
        this.disableUiInteraction = false;
        AppCompatActivity mContext = getMContext();
        int i10 = R.id.disableClickView;
        View viewFindViewById = mContext.findViewById(i10);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = getMContext().findViewById(i10);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setClickable(false);
        }
        updateGridSelectedFrag();
    }

    public final boolean getDisableUiInteraction() {
        return this.disableUiInteraction;
    }

    public final BaseActivityListener getListener() {
        return this.listener;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public AppCompatActivity getMContext() {
        return this.listener.getMContext();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public boolean isUIEnable() {
        return !this.disableUiInteraction;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void onPaymentFailed(String errorMsg, String errorCode, TransactionProcessor transcationProcessor) {
        if (Intrinsics.areEqual(SDKConstants.VISA_GOOGLE_SAFTEY_NET_ERROR, errorCode) && DirectPaymentBL.getInstance().getPaytmBaseView() != null) {
            DirectPaymentBL.getInstance().getPaytmBaseView().setIsVSCPEligible(false);
            DirectPaymentBL.getInstance().getPaytmBaseView().refreshLayout();
        }
        if (errorCode == null || !StringsKt.equals(errorCode, SDKConstants.DEVICE_BINDING_ERROR, true)) {
            showRetryDialog(errorMsg, transcationProcessor);
        } else {
            showDeviceBindingRetryDailog(errorMsg);
        }
        enableUiAndHidePaymentsLoader();
        PaytmBaseView paytmBaseView = DirectPaymentBL.getInstance().getPaytmBaseView();
        if (paytmBaseView instanceof UpiCollectViewNew) {
            PaytmBaseView paytmBaseView2 = DirectPaymentBL.getInstance().getPaytmBaseView();
            Intrinsics.checkNotNull(paytmBaseView2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew");
            ((UpiCollectViewNew) paytmBaseView2).enableProceedButton();
        } else if (paytmBaseView instanceof NetBankingView) {
            PaytmBaseView paytmBaseView3 = DirectPaymentBL.getInstance().getPaytmBaseView();
            Intrinsics.checkNotNull(paytmBaseView3, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView");
            ((NetBankingView) paytmBaseView3).enableProceedButton();
        }
    }

    public final void setDisableUiInteraction(boolean z10) {
        this.disableUiInteraction = z10;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void setMContext(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.listener.setMContext(appCompatActivity);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void showUpiEncouragementStrip(boolean showUpiEncouragementStrip, String issuingBankRegional, boolean isOfferAvailable, String offertext, UpiEncouragementStripListener upiEncouragementStripListener) {
        Intrinsics.checkNotNullParameter(offertext, "offertext");
        if (GTMLoader.getBoolean(SDKConstants.PG_SHOULD_SHOW_UPI_ENCOURAGEMENT_STRIP, false)) {
            Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
            while (it2.hasNext()) {
                Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(it2.next());
                if (fragmentIQPti instanceof BaseInstrumentSheet) {
                    ((BaseInstrumentSheet) fragmentIQPti).showUpiEncouragementStrip(false, null, false, "", null);
                }
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void updateHelper(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener.updateHelper(context);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void wrongPinEnteredListener(UpiCheckStatusResponse checkStatusResponse) {
        LogUtility.e("WrongPin", "Invoked");
        Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(GridSelectedBottomSheet.class.getSimpleName());
        if (fragmentIQPti != null && (fragmentIQPti instanceof GridSelectedBottomSheet)) {
            GridSelectedBottomSheet gridSelectedBottomSheet = (GridSelectedBottomSheet) fragmentIQPti;
            if (gridSelectedBottomSheet.getBaseView() instanceof UpiCollectViewNew) {
                PaytmBaseView baseView = gridSelectedBottomSheet.getBaseView();
                Intrinsics.checkNotNull(baseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew");
                ((UpiCollectViewNew) baseView).wrongPinListener(checkStatusResponse);
            }
            LogUtility.e("WrongPin", "UpiCollectViewNew");
            return;
        }
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (it2.hasNext()) {
            Fragment fragmentIQPti2 = getMContext().getSupportFragmentManager().iQPti(it2.next());
            if (fragmentIQPti2 instanceof BaseInstrumentSheet) {
                Intrinsics.checkNotNull(checkStatusResponse);
                ((BaseInstrumentSheet) fragmentIQPti2).wrongPinListener(checkStatusResponse);
                LogUtility.e("WrongPin", BaseInstrumentSheet.TAG);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRetryDialog$lambda$0(DialogInterface dialogInterface, int i10) {
    }
}
