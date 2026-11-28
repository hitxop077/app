package net.one97.paytm.scanner.fastscan.delegates;

import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isSwipeDown;
        final /* synthetic */ Long $screenCloseTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Long l10, boolean z10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$screenCloseTime = l10;
            this.$isSwipeDown = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$screenCloseTime, this.$isSwipeDown, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.scanner.QRHandler.HicDZW hicDZW = net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a;
            net.one97.paytm.scanner.QRHandler.HicDZW.jAM6dcNA(hicDZW, this.$screenCloseTime, null, 2, null);
            if (this.$isSwipeDown) {
                hicDZW.mK94T(this.$screenCloseTime);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public final void aXYSYCVY() {
        QrData.UiMode uiModeGA0EO;
        net.one97.paytm.scanner.fastscan.AXWzg4r.rIHX3.aXYSYCVY(true);
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (uiModeGA0EO = scanViewDelegateZLvhw.gA0EO()) != null) {
            QrScanSessionLogger.getInstance().setUiMode(uiModeGA0EO);
        }
        this.eszJ2B0a.vxfwH(true);
        QrScanSessionLogger.getInstance().setTriggerPoint(QrScanSessionLogger.TRIGGER_FOREGROUND);
        QrScanSessionLogger.getInstance().onScanScreenReady();
    }

    public final void eLbhX59K(boolean z10, boolean z11) {
        androidx.lifecycle.AfGFIA afGFIAZnIff;
        androidx.lifecycle.AfGFIA afGFIAZnIff2;
        net.one97.paytm.scanner.fastscan.AXWzg4r.rIHX3.aXYSYCVY(false);
        this.eszJ2B0a.gPR8wSDL().ygu2r();
        this.eszJ2B0a.ii763sXT();
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null && (afGFIAZnIff2 = baseScanViewModelYx4qN1St.znIff()) != null) {
            afGFIAZnIff2.setValue(null);
        }
        BaseScanViewModel baseScanViewModelYx4qN1St2 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St2 != null && (afGFIAZnIff = baseScanViewModelYx4qN1St2.znIff()) != null) {
            afGFIAZnIff.removeObservers(this.eszJ2B0a.getViewLifecycleOwner());
        }
        Long lZqnm7T = this.eszJ2B0a.zqnm7T();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MY3jR(lZqnm7T != null ? Long.valueOf(System.currentTimeMillis() - lZqnm7T.longValue()) : null, z10, null), 2, null);
        this.eszJ2B0a.tfU2Um2C(false);
        Context context = this.eszJ2B0a.getContext();
        if (context != null) {
            net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a.dUI84(context);
        }
        if (!z11) {
            this.eszJ2B0a.zDOLcbc();
        }
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null) {
            scanViewDelegateZLvhw.eLbhX59K();
        }
        this.eszJ2B0a.pjQhqb(null);
    }

    public final void eszJ2B0a() {
        net.one97.paytm.scanner.fastscan.UjGBKKw qrRepository;
        net.one97.paytm.scanner.fastscan.UjGBKKw qrRepository2;
        if (!net.one97.paytm.scanner.utils.MY3jR.rjljd6i) {
            this.eszJ2B0a.kZTVc();
            BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
            if (baseScanViewModelYx4qN1St != null && !baseScanViewModelYx4qN1St.lLajV96G()) {
                this.eszJ2B0a.ujRx4Hw0().dUI84(false);
                BaseScanViewModel baseScanViewModelYx4qN1St2 = this.eszJ2B0a.yx4qN1St();
                if (baseScanViewModelYx4qN1St2 != null) {
                    baseScanViewModelYx4qN1St2.resetScanner();
                }
            }
            this.eszJ2B0a.ag50RLn1();
        }
        this.eszJ2B0a.f5ULtAb(false);
        BaseScanViewModel baseScanViewModelYx4qN1St3 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St3 != null && (qrRepository2 = baseScanViewModelYx4qN1St3.getQrRepository()) != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            qrRepository2.ceTXybVl(string);
        }
        BaseScanViewModel baseScanViewModelYx4qN1St4 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St4 != null) {
            baseScanViewModelYx4qN1St4.aaT6EaG(true);
        }
        net.one97.paytm.scanner.utils.LksRT6.eszJ2B0a.aXYSYCVY("FASTSCANFRAGMENTV2_TRACE");
        BaseScanViewModel baseScanViewModelYx4qN1St5 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St5 != null && (qrRepository = baseScanViewModelYx4qN1St5.getQrRepository()) != null) {
            qrRepository.q1ORKN();
        }
        net.one97.paytm.scanner.utils.MY3jR.rjljd6i = false;
        this.eszJ2B0a.ujRx4Hw0().eLbhX59K();
        if (!this.eszJ2B0a.nixfT0()) {
            QrScanSessionLogger.getInstance().setScanClickToUiVisible();
        }
        this.eszJ2B0a.ujRx4Hw0().zPJpxWz(com.paytm.utility.permission.VVpVRy.eLbhX59K(this.eszJ2B0a.requireContext(), "android.permission.CAMERA"));
        this.eszJ2B0a.gPR8wSDL().aJzbOa5L();
    }

    public final void ivfTYNl() {
        QrData.UiMode uiModeGA0EO;
        net.one97.paytm.scanner.fastscan.AXWzg4r.rIHX3.aXYSYCVY(true);
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (uiModeGA0EO = scanViewDelegateZLvhw.gA0EO()) != null) {
            QrScanSessionLogger.getInstance().setUiMode(uiModeGA0EO);
        }
        if (this.eszJ2B0a.nixfT0()) {
            QrScanSessionLogger.getInstance().setNewTriggerPoint(QrScanSessionLogger.ACTION_BACKGROUND);
        }
    }

    public final void osx7Pl0E(Handler alignQrHandler, Handler cHandler, Runnable alertRunnable, Runnable alertHideRunnable) {
        Intrinsics.checkNotNullParameter(alignQrHandler, "alignQrHandler");
        Intrinsics.checkNotNullParameter(cHandler, "cHandler");
        Intrinsics.checkNotNullParameter(alertRunnable, "alertRunnable");
        Intrinsics.checkNotNullParameter(alertHideRunnable, "alertHideRunnable");
        alignQrHandler.removeCallbacks(alertRunnable);
        cHandler.removeCallbacks(alertHideRunnable);
        this.eszJ2B0a.tfU2Um2C(true);
        this.eszJ2B0a.hTBFqFPh().jdF33N();
    }

    public final void zDWsfFRp() {
        net.one97.paytm.scanner.fastscan.UjGBKKw qrRepository;
        androidx.lifecycle.AfGFIA afGFIARtsRj;
        net.one97.paytm.scanner.fastscan.AXWzg4r.rIHX3.aXYSYCVY(false);
        FragmentActivity activity = this.eszJ2B0a.getActivity();
        if (activity != null && activity.isFinishing()) {
            this.eszJ2B0a.zDOLcbc();
            ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw != null) {
                scanViewDelegateZLvhw.fIz14cTt();
            }
        }
        this.eszJ2B0a.bsO5Vo(false);
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null && (qrRepository = baseScanViewModelYx4qN1St.getQrRepository()) != null && (afGFIARtsRj = qrRepository.rtsRj()) != null) {
            afGFIARtsRj.postValue(Boolean.FALSE);
        }
        this.eszJ2B0a.gPR8wSDL().getHandleDeeplinkOperation().postValue(null);
    }
}
