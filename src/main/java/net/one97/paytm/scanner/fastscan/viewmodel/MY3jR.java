package net.one97.paytm.scanner.fastscan.viewmodel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.QRHandler.QRScanDelegationListener;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.models.networkmodels.CJRExtendedInfoData;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scannpay.R;
import q202qs6s.PH.pJAFbdR;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final AXWzg4r aXYSYCVY;
    public final ScanCoordinator eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public final QLaNltKD zDWsfFRp;

    public MY3jR(LksRT6 stateManager, AXWzg4r eventHandler, ScanCoordinator coordinator, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.eszJ2B0a = stateManager;
        this.aXYSYCVY = eventHandler;
        this.eLbhX59K = coordinator;
        this.zDWsfFRp = coroutineScope;
    }

    public final void dUI84(net.one97.paytm.scanner.QRHandler.XbU7b qrOperation) {
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        this.eszJ2B0a.qLLw0g().postValue(new Pair(Boolean.TRUE, qrOperation));
        QrScanSessionLogger.getInstance().setTransitionFlowSrc("activity");
        QrScanSessionLogger.getInstance().recordTraceOnHawkeye("UPI");
    }

    public final void ivfTYNl(FragmentActivity fragmentActivity, Bundle bundle, net.one97.paytm.scanner.QRHandler.XbU7b qrOperation, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        if (fragmentActivity == null) {
            this.eszJ2B0a.qLLw0g().postValue(new Pair(Boolean.FALSE, qrOperation));
            new net.one97.paytm.scanner.utils.JQAVH(p454op.AAnYcst.zDWsfFRp()).aXYSYCVY(net.one97.paytm.scanner.utils.JmXmcSi.ERROR, new net.one97.paytm.scanner.utils.LNd998w(net.one97.paytm.scanner.utils.XbU7b.EXCEPTION_ERROR, "launchEAS activity is null in handleUPIDeepLink method of BaseScanFragment", null, 4, null));
        } else {
            QrScanSessionLogger.getInstance().setTransitionFlowSrc("fragment");
            Mm.MY3jR.eszJ2B0a.aXYSYCVY(fragmentActivity, bundle, z10, str);
            this.eszJ2B0a.qLLw0g().postValue(new Pair(Boolean.TRUE, qrOperation));
        }
    }

    public final void osx7Pl0E(net.one97.paytm.scanner.QRHandler.XbU7b qrOperation) {
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        this.eszJ2B0a.qLLw0g().postValue(new Pair(Boolean.TRUE, qrOperation));
    }

    public final void rjljd6i(String qrData) {
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        try {
            Map mapSgXstV = p454op.MY3jR.sgXstV(qrData);
            this.eszJ2B0a.sgXstV((String) mapSgXstV.get("pn"));
            this.eszJ2B0a.myMyVU((String) mapSgXstV.get("mc"));
            this.eszJ2B0a.ydGaB1bU((String) mapSgXstV.get("pa"));
            this.eszJ2B0a.fIz14cTt((String) mapSgXstV.get("tr"));
            this.eszJ2B0a.egsKh((String) mapSgXstV.get("am"));
            this.eszJ2B0a.ceTXybVl((String) mapSgXstV.get("tn"));
            this.eszJ2B0a.sVizei(Boolean.parseBoolean((String) mapSgXstV.getOrDefault("PDQR", SDKConstants.FALSE)));
            this.eszJ2B0a.d3penA(true);
        } catch (Exception e10) {
            e10.getStackTrace();
        }
        this.eszJ2B0a.uYRSwDm();
        this.eszJ2B0a.yxejkub();
        this.eszJ2B0a.rtsRj();
        this.eszJ2B0a.oZ7qYn();
        this.eszJ2B0a.uTIfLNK0();
        this.eszJ2B0a.gA0EO();
    }

    public final void zPJpxWz(String code, boolean z10, boolean z11, String str, Long l10, Activity activity, boolean z12, boolean z13, boolean z14, boolean z15, CJRHomePageItem cJRHomePageItem, boolean z16, String screenName) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (activity == null || activity.isFinishing()) {
            return;
        }
        net.one97.paytm.scanner.QRHandler.N1vNRFSd.eLbhX59K(activity instanceof FragmentActivity ? (FragmentActivity) activity : null, activity.getBaseContext(), code, z10, this.eszJ2B0a.bsO5Vo(), this.eszJ2B0a.eTQUrp(), this.eszJ2B0a.n84TFkA9(), z14, this.eszJ2B0a.rtsRj(), z11, new C1989MY3jR(activity, screenName));
    }

    public final void oZ7qYn(String result, boolean z10, Long l10, Activity activity, boolean z11, boolean z12, boolean z13, String str) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (Ec.MY3jR.eszJ2B0a().openEAS(activity, result, this.eszJ2B0a.nyeBEo(), net.one97.paytm.scanner.utils.Gyx10a.eszJ2B0a().eszJ2B0a(), z11, net.one97.paytm.scanner.utils.Gyx10a.eszJ2B0a().aXYSYCVY(), z10, z12, l10, z13, str)) {
            QrScanSessionLogger.getInstance().setTransitionFlowSrc("activity");
            QrScanSessionLogger.getInstance().recordTraceOnHawkeye(pJAFbdR.dPvMmbmfR);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("deeplink", result);
        bundle.putBoolean("isGalleryScan", this.eszJ2B0a.nyeBEo());
        bundle.putBoolean("isProsperityQR", z10);
        Long lEszJ2B0a = net.one97.paytm.scanner.utils.Gyx10a.eszJ2B0a().eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(lEszJ2B0a, "getPayClickTimeStamp(...)");
        bundle.putLong("payClickTimeStamp", lEszJ2B0a.longValue());
        Long lAXYSYCVY = net.one97.paytm.scanner.utils.Gyx10a.eszJ2B0a().aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(lAXYSYCVY, qYkcJkCHDCbfS.ZeqD);
        bundle.putLong("scanSessionTime", lAXYSYCVY.longValue());
        bundle.putBoolean("isMidScan", z11);
        if (l10 != null) {
            bundle.putLong("scanTime", l10.longValue());
        }
        if (activity == null) {
            new net.one97.paytm.scanner.utils.JQAVH(p454op.AAnYcst.zDWsfFRp()).aXYSYCVY(net.one97.paytm.scanner.utils.JmXmcSi.ERROR, new net.one97.paytm.scanner.utils.LNd998w(net.one97.paytm.scanner.utils.XbU7b.EXCEPTION_ERROR, "launchEAS activity is null in handleUPIDeepLink method of BaseScanFragment", null, 4, null));
            return;
        }
        QrScanSessionLogger.getInstance().setTransitionFlowSrc("fragment");
        Mm.MY3jR.eszJ2B0a.aXYSYCVY((FragmentActivity) activity, bundle, z13, str);
        this.eszJ2B0a.mK94T().postValue(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.viewmodel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1989MY3jR implements QRScanDelegationListener {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.viewmodel.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1990MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ String $screenName;
            final /* synthetic */ boolean $speedUptoTheMark;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.viewmodel.MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1991MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Activity $activity;
                final /* synthetic */ String $screenName;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1991MY3jR(String str, Activity activity, Continuation<? super C1991MY3jR> continuation) {
                    super(2, continuation);
                    this.$screenName = str;
                    this.$activity = activity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1991MY3jR(this.$screenName, this.$activity, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    HashMap map = new HashMap();
                    map.put("screen_name", this.$screenName);
                    map.put("flowName", ScanNPayPaymentsConstants.FLOW_NAME_OFFLINE);
                    Ec.MY3jR.eszJ2B0a().pushHawkeyeEvent(this.$activity.getBaseContext(), -1, "https://securegw.paytm.in/wallet-web/getQRCodeInfo", "NA", "It seems your internet is slow, so we are not able to scan this QR. Please check your internet connection and try scanning the QR code again.", 0L, CJRCommonNetworkCall.UserFacing.USER_FACING, map, CJRCommonNetworkCall.VerticalId.PAY);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1991MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1990MY3jR(boolean z10, Activity activity, String str, Continuation<? super C1990MY3jR> continuation) {
                super(2, continuation);
                this.$speedUptoTheMark = z10;
                this.$activity = activity;
                this.$screenName = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1990MY3jR(this.$speedUptoTheMark, this.$activity, this.$screenName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.$speedUptoTheMark) {
                        UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                        C1991MY3jR c1991MY3jR = new C1991MY3jR(this.$screenName, this.$activity, null);
                        this.label = 1;
                        if (kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, c1991MY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Activity activity = this.$activity;
                Toast.makeText(activity, activity.getString(R.string.network_slow_error_message), 0).show();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1990MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C1989MY3jR(Activity activity, String str) {
            this.aXYSYCVY = activity;
            this.eLbhX59K = str;
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void callLoginActivity(String qrData) {
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            Intent intent = new Intent(this.aXYSYCVY, (Class<?>) Ec.MY3jR.eszJ2B0a().getAuthActivityClass());
            intent.putExtra("launchSignUp", false);
            intent.putExtra(p497q7.SFMiYa.SET_RESULT_REQUIRED, true);
            intent.putExtra("VERTICAL_NAME", "Wallet");
            Bundle bundle = new Bundle();
            bundle.putString("QR_result", qrData);
            intent.putExtra("resultant activity_bundle", bundle);
            intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
            this.aXYSYCVY.startActivityForResult(intent, 301);
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void enableResultHandling() {
            MY3jR.this.eLbhX59K.resetScanner();
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void invokePaymentFlow(String scanResultJson, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(scanResultJson, "scanResultJson");
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void onDeepLinkServiceReceived(CJRExtendedInfoData deepLinkData) {
            Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
            Bundle bundle = new Bundle();
            bundle.putString("qrCodeId", deepLinkData.getQrCodeId());
            bundle.putBoolean("isFromScan", true);
            if (p454op.MY3jR.bsO5Vo(deepLinkData.getDeepLink())) {
                Ec.MY3jR.eszJ2B0a().handleDeepLink(this.aXYSYCVY, deepLinkData.getDeepLink(), bundle);
                return;
            }
            ScanCoordinator scanCoordinator = MY3jR.this.eLbhX59K;
            Activity activity = this.aXYSYCVY;
            FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
            String deepLink = deepLinkData.getDeepLink();
            Intrinsics.checkNotNullExpressionValue(deepLink, "getDeepLink(...)");
            scanCoordinator.onDeepLinkReceived(deepLink, fragmentActivity);
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void onNetworkSpeedDetected(boolean z10) {
            if (this.aXYSYCVY.isFinishing()) {
                return;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(MY3jR.this.zDWsfFRp, null, null, new C1990MY3jR(z10, this.aXYSYCVY, this.eLbhX59K, null), 3, null);
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void restartCamera() {
            MY3jR.this.eszJ2B0a.eImdmIyv().postValue(Boolean.TRUE);
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void showErrorDialogInFragment(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            AXWzg4r aXWzg4r = MY3jR.this.aXYSYCVY;
            Activity activity = this.aXYSYCVY;
            aXWzg4r.sgXstV(null, message, activity instanceof FragmentActivity ? (FragmentActivity) activity : null);
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void hideProgressDialogInFragment() {
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void onTimeOut() {
        }

        @Override // net.one97.paytm.scanner.QRHandler.QRScanDelegationListener
        public void showProgressDialogInFragment() {
        }
    }
}
