package net.one97.paytm.nativesdk.instruments.common;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.VI3TfJlk;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.bank_mandate.view.BankMandateSubscriptionDetailsFragment;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.view.fragment.PGOverlayDealsBankOfferListFragment;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheetParent;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView;
import net.one97.paytm.nativesdk.transcation.PayFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/OnusSDKListener;", "Landroidx/lifecycle/LksRT6;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "listener", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;)V", "", "onCreate", "()V", "onDestroy", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "", "handleActivityResult", "(IILandroid/content/Intent;)Z", "handleBackPress", "()Z", "Landroidx/fragment/app/FragmentManager;", "getSupportFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "Landroidx/appcompat/app/AppCompatActivity;", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class OnusSDKListener implements LksRT6 {
    public static final int $stable = 8;
    private final AppCompatActivity activity;
    private final BaseActivityListener listener;

    public OnusSDKListener(AppCompatActivity activity, BaseActivityListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activity = activity;
        this.listener = listener;
    }

    public final AppCompatActivity getActivity() {
        return this.activity;
    }

    public final BaseActivityListener getListener() {
        return this.listener;
    }

    public final FragmentManager getSupportFragmentManager() {
        FragmentManager supportFragmentManager = this.activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    public final boolean handleActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != InstrumentActivity.PAYACTIVITY_REQUEST_CODE || resultCode != InstrumentActivity.SHOW_ALERT || data == null || !(this.activity instanceof ActivityInteractor)) {
            return false;
        }
        if (data.getStringExtra("data") != null) {
            String string = GTMLoader.getString(SDKConstants.GTM_INTERNAL_ERROR_CODE_ID, "");
            String stringExtra = data.getStringExtra("data");
            Intrinsics.checkNotNull(stringExtra);
            if (StringsKt.contains$default((CharSequence) string, (CharSequence) stringExtra, false, 2, (Object) null)) {
                ((ActivityInteractor) this.activity).wrongPinEnteredListener(null);
                return true;
            }
        }
        DialogUtility.showDialog(this.activity, data.getStringExtra("data"), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.common.LNd998w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                OnusSDKListener.handleActivityResult$lambda$0(dialogInterface, i10);
            }
        });
        return true;
    }

    public final boolean handleBackPress() {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(PayFragment.class.getSimpleName());
        if (fragmentIQPti instanceof PayFragment) {
            ((PayFragment) fragmentIQPti).onBackPressed();
            return true;
        }
        Fragment fragmentIQPti2 = getSupportFragmentManager().iQPti(PGOverlayDealsBankOfferListFragment.class.getSimpleName());
        if (fragmentIQPti2 instanceof PGOverlayDealsBankOfferListFragment) {
            ((PGOverlayDealsBankOfferListFragment) fragmentIQPti2).onBackPressed();
            return true;
        }
        Fragment fragmentIQPti3 = getSupportFragmentManager().iQPti(GridSelectedBottomSheet.class.getSimpleName());
        if (fragmentIQPti3 instanceof GridSelectedBottomSheet) {
            ((GridSelectedBottomSheet) fragmentIQPti3).onBackPressed();
            return true;
        }
        Fragment fragmentIQPti4 = getSupportFragmentManager().iQPti(NetBankingProvidersFragment.class.getSimpleName());
        if (fragmentIQPti4 instanceof NetBankingProvidersFragment) {
            ((NetBankingProvidersFragment) fragmentIQPti4).onBackPressed();
            return true;
        }
        Fragment fragmentIQPti5 = getSupportFragmentManager().iQPti(EmiDetailsBottomSheetParent.class.getSimpleName());
        if (fragmentIQPti5 instanceof EmiDetailsBottomSheetParent) {
            ((EmiDetailsBottomSheetParent) fragmentIQPti5).onBackPressed();
            return true;
        }
        Fragment fragmentIQPti6 = getSupportFragmentManager().iQPti(BankMandateSubscriptionDetailsFragment.class.getSimpleName());
        if (fragmentIQPti6 instanceof BankMandateSubscriptionDetailsFragment) {
            ((BankMandateSubscriptionDetailsFragment) fragmentIQPti6).onBackPressed();
            return true;
        }
        if (PaymentModeUtils.isNetBankingTransactionProcessing()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED, DirectPaymentBL.getInstance().getBankName()));
            return false;
        }
        PaytmBaseView paytmBaseView = DirectPaymentBL.getInstance().getPaytmBaseView();
        if (!(paytmBaseView instanceof NetBankingView)) {
            return false;
        }
        ((NetBankingView) paytmBaseView).sendGAEventBackPressed();
        return false;
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroy() {
        String stringExtra;
        PaytmBaseView.isOnceClicked = false;
        Intent intent = this.activity.getIntent();
        if ((intent == null || (stringExtra = intent.getStringExtra("from")) == null || !stringExtra.equals(SDKConstants.FROM_SINGLE_INSTRUMENT_FLOW)) && !DirectPaymentBL.getInstance().isStaticQrFlow()) {
            ApiSession.getInstance().destroySession();
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_CREATE)
    public final void onCreate() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleActivityResult$lambda$0(DialogInterface dialogInterface, int i10) {
    }
}
