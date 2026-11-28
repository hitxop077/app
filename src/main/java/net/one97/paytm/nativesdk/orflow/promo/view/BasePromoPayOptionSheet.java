package net.one97.paytm.nativesdk.orflow.promo.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.model.KYCDataUpdateModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.flux.PGWalletReactivationEventFluxSubscriber;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.orflow.promo.DeeplinkCommunicator;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001=B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\fH\u0004¢\u0006\u0004\b\u001e\u0010\u0007J\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u0007J\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u0007R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u0018R\"\u0010*\u001a\u00020)8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00028\u00008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\t\"\u0004\b2\u00103R\"\u00104\u001a\u00020)8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b4\u0010+\u001a\u0004\b4\u0010,\"\u0004\b5\u0010.R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet;", "Landroidx/lifecycle/Q5YIo;", "T", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "<init>", "()V", "getViewModel", "()Landroidx/lifecycle/Q5YIo;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet$OnDismissListener;", "onDismissListener", "setDismissListener", "(Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet$OnDismissListener;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "applyOffer", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationInternalListener;", "onWalletReactivationInternalListener", "registerWalletEventFlux", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationInternalListener;)V", "openWallReactivationFlow", "onDestroy", "Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet$OnDismissListener;", "getOnDismissListener", "()Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet$OnDismissListener;", "setOnDismissListener", "", "isPromoApplied", "Z", "()Z", "setPromoApplied", "(Z)V", "mViewModel", "Landroidx/lifecycle/Q5YIo;", "getMViewModel", "setMViewModel", "(Landroidx/lifecycle/Q5YIo;)V", "isEventReceived", "setEventReceived", "Lkotlinx/coroutines/IDClkQ0;", "subscribeJob", "Lkotlinx/coroutines/IDClkQ0;", "getSubscribeJob", "()Lkotlinx/coroutines/IDClkQ0;", "setSubscribeJob", "(Lkotlinx/coroutines/IDClkQ0;)V", "OnDismissListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BasePromoPayOptionSheet<T extends Q5YIo> extends BaseBottomSheetDialogFragment implements View.OnClickListener, VerifyPromoResultListener {
    public static final int $stable = 8;
    private boolean isEventReceived;
    private boolean isPromoApplied;
    public T mViewModel;
    private OnDismissListener onDismissListener;
    private IDClkQ0 subscribeJob;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet$OnDismissListener;", "", "onDismiss", "", "isPromoApplied", "", "closeActivity", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnDismissListener {
        void closeActivity();

        void onDismiss(boolean isPromoApplied);
    }

    public final void applyOffer() {
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().setBankOfferPromoCode(companion.getInstance().getSelectedPromoCode());
        companion.getInstance().setPaymentIntent(companion.getInstance().getPaymentIntentBeforeApply());
        companion.getInstance().setSelectedPaymentInstrument(companion.getInstance().getPaymentInstrumentBeforeApply());
        this.isPromoApplied = true;
        OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener == null) {
            dismissAllowingStateLoss();
        } else if (onDismissListener != null) {
            onDismissListener.closeActivity();
        }
    }

    public final T getMViewModel() {
        T t10 = this.mViewModel;
        if (t10 != null) {
            return t10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public final OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final IDClkQ0 getSubscribeJob() {
        return this.subscribeJob;
    }

    public abstract T getViewModel();

    /* JADX INFO: renamed from: isEventReceived, reason: from getter */
    public final boolean getIsEventReceived() {
        return this.isEventReceived;
    }

    /* JADX INFO: renamed from: isPromoApplied, reason: from getter */
    public final boolean getIsPromoApplied() {
        return this.isPromoApplied;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        PromoHelper.INSTANCE.getInstance().removeVerifyPromoObserver(this);
        super.onCancel(dialog);
        OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this.isPromoApplied);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setMViewModel(getViewModel());
        PromoHelper.INSTANCE.getInstance().setServer();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IDClkQ0 iDClkQ0 = this.subscribeJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().removeVerifyPromoObserver(this);
        super.onDismiss(dialog);
        OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this.isPromoApplied);
        }
        if (this.onDismissListener == null) {
            companion.getInstance().onPromoSearchActivityDestroy(this.isPromoApplied);
            companion.getInstance().clearAllListeners();
        }
    }

    public void openWallReactivationFlow() {
        String string;
        if (DirectPaymentBL.getInstance().getServer() == Server.PRODUCTION) {
            string = GTMLoader.getString("JRWalletReactivationDeeplink");
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.WALLET_REACTIVATION_PROD_DEEPLINK;
            }
        } else {
            string = GTMLoader.getString("JRWalletReactivationDeeplink");
            if (TextUtils.isEmpty(string)) {
                string = SDKConstants.WALLET_REACTIVATION_STAG_DEEPLINK;
            }
        }
        DeeplinkCommunicator orFlowOpenDeeplinkCommunicator = PromoHelper.INSTANCE.getInstance().getOrFlowOpenDeeplinkCommunicator();
        if (orFlowOpenDeeplinkCommunicator != null) {
            orFlowOpenDeeplinkCommunicator.openScreenViaDeeplink(getContext(), string);
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_ACTIVATE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getPaymentFlowAvailable()));
    }

    public void registerWalletEventFlux(final OnWalletReactivationInternalListener onWalletReactivationInternalListener) {
        Intrinsics.checkNotNullParameter(onWalletReactivationInternalListener, "onWalletReactivationInternalListener");
        this.isEventReceived = false;
        this.subscribeJob = new PGWalletReactivationEventFluxSubscriber(new OnWalletReactivationListener(this) { // from class: net.one97.paytm.nativesdk.orflow.promo.view.BasePromoPayOptionSheet$registerWalletEventFlux$subscriber$1
            final /* synthetic */ BasePromoPayOptionSheet<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener
            public void onStatusReceived(KYCDataUpdateModel payload) {
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (this.this$0.getIsEventReceived()) {
                    return;
                }
                this.this$0.setEventReceived(true);
                if (payload.getStatus()) {
                    SDKUtility.bringPgPageToFront(this.this$0.getContext());
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), "NONE OR"));
                    onWalletReactivationInternalListener.onStatusReceived(true);
                } else {
                    if (DirectPaymentBL.getInstance().isWalletOnly()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable() + " OR isWalletOnly"));
                        return;
                    }
                    SDKUtility.bringPgPageToFront(this.this$0.getContext());
                    DirectPaymentBL.getInstance().setIsReactivated(false);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), "NONE OR"));
                    onWalletReactivationInternalListener.onStatusReceived(false);
                }
                IDClkQ0 subscribeJob = this.this$0.getSubscribeJob();
                if (subscribeJob != null) {
                    subscribeJob.dUI84(null);
                }
            }
        }).subscribe();
    }

    public final void setDismissListener(OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        this.onDismissListener = onDismissListener;
    }

    public final void setEventReceived(boolean z10) {
        this.isEventReceived = z10;
    }

    public final void setMViewModel(T t10) {
        Intrinsics.checkNotNullParameter(t10, "<set-?>");
        this.mViewModel = t10;
    }

    public final void setOnDismissListener(OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    public final void setPromoApplied(boolean z10) {
        this.isPromoApplied = z10;
    }

    public final void setSubscribeJob(IDClkQ0 iDClkQ0) {
        this.subscribeJob = iDClkQ0;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        UvR31Td uvR31TdRtsRj = manager.rtsRj();
        if (uvR31TdRtsRj != null) {
            uvR31TdRtsRj.ivfTYNl(this, tag);
        }
        if (uvR31TdRtsRj != null) {
            uvR31TdRtsRj.qLLw0g();
        }
    }
}
