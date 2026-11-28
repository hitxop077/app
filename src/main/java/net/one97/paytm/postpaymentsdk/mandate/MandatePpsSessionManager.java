package net.one97.paytm.postpaymentsdk.mandate;

import Xk.N1vNRFSd;
import Xk.RFQ3AA8;
import Xk.W7Cnq5;
import Yk.MandateBridgePayload;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.mandate.MandatePpsSessionManager;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p297jl.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010!\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010$\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010&\u001a\u00020\u000fH\u0001¢\u0006\u0004\b%\u0010\u0003R\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010*\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010(R\u0018\u00100\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010+¨\u00065"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/mandate/MandatePpsSessionManager;", "", "<init>", "()V", "Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "status", "", "isTerminal", "(Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;)Z", "Landroid/content/Context;", "context", "", "rawJson", "Lnet/one97/paytm/postpaymentsdk/mandate/MandatePpsOnBackCallback;", "onBackPressed", "", "openOrUpdate", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/mandate/MandatePpsOnBackCallback;)V", "txnId", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "viewModel", "registerSession$PaytmPps_release", "(Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "registerSession", "unregisterSession$PaytmPps_release", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "unregisterSession", "notifyBackPressed$PaytmPps_release", "()Z", "notifyBackPressed", "Lnet/one97/paytm/postpaymentsdk/mandate/AAnYcst;", "getSessionContext$PaytmPps_release", "()Lnet/one97/paytm/postpaymentsdk/mandate/AAnYcst;", "getSessionContext", "updateLastStatus$PaytmPps_release", "(Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;)V", "updateLastStatus", "resetSessionForTests$PaytmPps_release", "resetSessionForTests", RkpDetection.RKP_TAG, "Ljava/lang/String;", "EXTRA_PAYLOAD_JSON", "DEFAULT_ON_BACK", "Lnet/one97/paytm/postpaymentsdk/mandate/MandatePpsOnBackCallback;", "Ljava/lang/ref/WeakReference;", "viewModelRef", "Ljava/lang/ref/WeakReference;", "activeTxnId", "sessionContext", "Lnet/one97/paytm/postpaymentsdk/mandate/AAnYcst;", "lastStatus", "Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "onBackPressedCallback", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandatePpsSessionManager {
    public static final String EXTRA_PAYLOAD_JSON = "mandate_pps_payload_json";
    private static final String TAG = "MandatePpsSessionManager";
    private static String activeTxnId;
    private static volatile TransactionStatus lastStatus;
    private static volatile MandatePpsOnBackCallback onBackPressedCallback;
    private static AAnYcst sessionContext;
    private static WeakReference<PostPaymentEventSharedViewModel> viewModelRef;
    public static final MandatePpsSessionManager INSTANCE = new MandatePpsSessionManager();
    private static final MandatePpsOnBackCallback DEFAULT_ON_BACK = new MandatePpsOnBackCallback() { // from class: Xk.GU39Hcg
        @Override // net.one97.paytm.postpaymentsdk.mandate.MandatePpsOnBackCallback
        public final boolean onBack() {
            return MandatePpsSessionManager.DEFAULT_ON_BACK$lambda$0();
        }
    };
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    private MandatePpsSessionManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DEFAULT_ON_BACK$lambda$0() {
        return false;
    }

    private final boolean isTerminal(TransactionStatus status) {
        int i10 = status == null ? -1 : MY3jR.eszJ2B0a[status.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
    }

    public static /* synthetic */ void openOrUpdate$default(MandatePpsSessionManager mandatePpsSessionManager, Context context, String str, MandatePpsOnBackCallback mandatePpsOnBackCallback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            mandatePpsOnBackCallback = DEFAULT_ON_BACK;
        }
        mandatePpsSessionManager.openOrUpdate(context, str, mandatePpsOnBackCallback);
    }

    public final AAnYcst getSessionContext$PaytmPps_release() {
        return sessionContext;
    }

    public final boolean notifyBackPressed$PaytmPps_release() {
        MandatePpsOnBackCallback mandatePpsOnBackCallback = onBackPressedCallback;
        if (mandatePpsOnBackCallback != null) {
            return mandatePpsOnBackCallback.onBack();
        }
        return false;
    }

    public final void openOrUpdate(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        openOrUpdate$default(this, context, str, null, 4, null);
    }

    public final void registerSession$PaytmPps_release(String txnId, PostPaymentEventSharedViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModelRef = new WeakReference<>(viewModel);
        activeTxnId = txnId;
    }

    public final void resetSessionForTests$PaytmPps_release() {
        viewModelRef = null;
        activeTxnId = null;
        lastStatus = null;
        sessionContext = null;
        onBackPressedCallback = null;
        RFQ3AA8.eszJ2B0a.ivfTYNl();
        MandateLiteAutoPayH5NotifierHolder.INSTANCE.clear();
    }

    public final void unregisterSession$PaytmPps_release(PostPaymentEventSharedViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        WeakReference<PostPaymentEventSharedViewModel> weakReference = viewModelRef;
        if ((weakReference != null ? weakReference.get() : null) == viewModel) {
            viewModelRef = null;
            activeTxnId = null;
            lastStatus = null;
            sessionContext = null;
            onBackPressedCallback = null;
            RFQ3AA8.eszJ2B0a.ivfTYNl();
            MandateLiteAutoPayH5NotifierHolder.INSTANCE.clear();
        }
    }

    public final void updateLastStatus$PaytmPps_release(TransactionStatus status) {
        lastStatus = status;
    }

    public final synchronized void openOrUpdate(Context context, String rawJson, MandatePpsOnBackCallback onBackPressed) {
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
            if (onBackPressed != DEFAULT_ON_BACK) {
                onBackPressedCallback = onBackPressed;
            }
            MandateBridgePayload mandateBridgePayloadOZ7qYn = W7Cnq5.eszJ2B0a.oZ7qYn(rawJson);
            if (mandateBridgePayloadOZ7qYn == null) {
                return;
            }
            AAnYcst.MY3jR mY3jR = AAnYcst.qLLw0g;
            sessionContext = mY3jR.eLbhX59K(sessionContext, mY3jR.aXYSYCVY(rawJson, mandateBridgePayloadOZ7qYn));
            String txnId = mandateBridgePayloadOZ7qYn.getTxnId();
            WeakReference<PostPaymentEventSharedViewModel> weakReference = viewModelRef;
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = weakReference != null ? weakReference.get() : null;
            if (postPaymentEventSharedViewModel == null || activeTxnId == null) {
                activeTxnId = txnId;
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModelN84TFkA9 = N1vNRFSd.n84TFkA9(N1vNRFSd.eszJ2B0a, mandateBridgePayloadOZ7qYn, null, 2, null);
                lastStatus = postPaymentTransactionUIDataModelN84TFkA9 != null ? postPaymentTransactionUIDataModelN84TFkA9.getTxnStatus() : null;
                Intent intent = new Intent(context, (Class<?>) MandatePostPaymentActivity.class);
                intent.putExtra(EXTRA_PAYLOAD_JSON, rawJson);
                intent.addFlags(872415232);
                context.startActivity(intent);
                return;
            }
            if (txnId != null && !StringsKt.isBlank(txnId) && !Intrinsics.areEqual(txnId, activeTxnId)) {
                return;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModelOyaOvpOs = N1vNRFSd.eszJ2B0a.oyaOvpOs(mandateBridgePayloadOZ7qYn, context);
            if (postPaymentTransactionUIDataModelOyaOvpOs == null) {
                return;
            }
            if (isTerminal(lastStatus) && postPaymentTransactionUIDataModelOyaOvpOs.getTxnStatus() == TransactionStatus.PROCESSING) {
                return;
            }
            XbU7b.eszJ2B0a.rjljd6i(postPaymentTransactionUIDataModelOyaOvpOs);
            postPaymentEventSharedViewModel.updateUiData(postPaymentTransactionUIDataModelOyaOvpOs);
            lastStatus = postPaymentTransactionUIDataModelOyaOvpOs.getTxnStatus();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
