package net.one97.paytm.scanner.fastscan.view;

import Ac.HicDZW;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.fastscan.AXWzg4r;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.fastscan.custom.UpDownAnimatingImageView;
import net.one97.paytm.scanner.fastscan.scannerx.ScanAnimationView;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.utils.PGzD6265;
import net.one97.paytm.scannpay.BR;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.scannpay.databinding.FragmentFullScreenScannerRecentsBinding;
import net.one97.paytm.scannpay.databinding.FragmentScannerRecentsBinding;
import net.one97.paytm.scannpay.databinding.PermissionLayoutBinding;
import net.one97.paytm.scannpay.databinding.ZoomLayoutBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ScanViewDelegate {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public boolean aXYSYCVY;
    public PermissionLayoutBinding eLbhX59K;
    public UIViewBinding eszJ2B0a;
    public UpDownAnimatingImageView ivfTYNl;
    public ZoomLayoutBinding zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isTorchOn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, Context context, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$isTorchOn = z10;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AAnYcst(this.$isTorchOn, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Context context;
            int i10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$isTorchOn) {
                context = this.$context;
                i10 = R.string.tb_flash_on;
            } else {
                context = this.$context;
                i10 = R.string.tb_flash_off;
            }
            String string = context.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function1 {
        final /* synthetic */ AXWzg4r $fragment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(AXWzg4r aXWzg4r, Continuation<? super LNd998w> continuation) {
            super(1, continuation);
            this.$fragment = aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new LNd998w(this.$fragment, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = this.$fragment.getString(R.string.scan_any_qr_code);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((LNd998w) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function1 {
        final /* synthetic */ AXWzg4r $fragment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(AXWzg4r aXWzg4r, Continuation<? super N1vNRFSd> continuation) {
            super(1, continuation);
            this.$fragment = aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new N1vNRFSd(this.$fragment, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = this.$fragment.getString(R.string.align_qr_code_alert);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((N1vNRFSd) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function1 {
        final /* synthetic */ AXWzg4r $fragment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AXWzg4r aXWzg4r, Continuation<? super RFQ3AA8> continuation) {
            super(1, continuation);
            this.$fragment = aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new RFQ3AA8(this.$fragment, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = this.$fragment.getString(R.string.scan_any_qr_code);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/scanner/fastscan/view/ScanViewDelegate$UIViewBinding;", "", "MY3jR", "AAnYcst", "Lnet/one97/paytm/scanner/fastscan/view/ScanViewDelegate$UIViewBinding$MY3jR;", "Lnet/one97/paytm/scanner/fastscan/view/ScanViewDelegate$UIViewBinding$AAnYcst;", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UIViewBinding {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements UIViewBinding {
            public final FragmentFullScreenScannerRecentsBinding eszJ2B0a;

            public AAnYcst(FragmentFullScreenScannerRecentsBinding binding) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.eszJ2B0a = binding;
            }

            public final FragmentFullScreenScannerRecentsBinding eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements UIViewBinding {
            public final FragmentScannerRecentsBinding eszJ2B0a;

            public MY3jR(FragmentScannerRecentsBinding binding) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.eszJ2B0a = binding;
            }

            public final FragmentScannerRecentsBinding eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function1 {
        final /* synthetic */ AXWzg4r $fragment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(AXWzg4r aXWzg4r, Continuation<? super XbU7b> continuation) {
            super(1, continuation);
            this.$fragment = aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new XbU7b(this.$fragment, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = this.$fragment.getString(R.string.align_qr_alert);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((XbU7b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ScanViewDelegate(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        this.eszJ2B0a = ivfTYNl(layoutInflater);
    }

    public final void aNB31q(ViewStub viewStub, View view) {
        this.zDWsfFRp = ZoomLayoutBinding.bind(view);
    }

    public final ViewGroup bsO5Vo() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().getRoot();
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().getRoot();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final View c1pvtY() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().swipeListenerView;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().swipeListenerView;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void ceTXybVl() {
        ViewStub viewStub;
        if (this.zDWsfFRp == null) {
            UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
            if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
                viewStub = ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().zoomLayoutStub;
            } else {
                if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                viewStub = ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().zoomLayoutStub;
            }
            if (viewStub != null) {
                viewStub.inflate();
            }
        }
    }

    public final boolean d3penA() {
        return this.aXYSYCVY;
    }

    public final View dUI84() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().viewScreenCover;
        }
        if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a();
        return null;
    }

    public final TextView eImdmIyv() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().alignQrAlert;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().alignQrAlert;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void eLbhX59K() {
        this.eszJ2B0a = null;
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
    }

    public final TextView eTQUrp() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().scanMyQrText;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().scanMyQrText;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void egsKh() {
        ViewStub viewStub;
        if (this.eLbhX59K == null) {
            try {
                UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
                if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
                    viewStub = ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().capturePermissionDeniedLayoutStub;
                } else {
                    if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    viewStub = ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().capturePermissionDeniedLayoutStub;
                }
                if (viewStub != null) {
                    viewStub.inflate();
                }
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
                throw e10;
            }
        }
    }

    public final void f4bPf() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().lineAnimationImageView.dUI84();
            return;
        }
        if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a();
        UpDownAnimatingImageView upDownAnimatingImageView = this.ivfTYNl;
        if (upDownAnimatingImageView != null) {
            upDownAnimatingImageView.playAnimation();
        }
    }

    public final void fIz14cTt() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().lineAnimationImageView.oZ7qYn();
            return;
        }
        if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a();
        UpDownAnimatingImageView upDownAnimatingImageView = this.ivfTYNl;
        if (upDownAnimatingImageView != null) {
            upDownAnimatingImageView.clearAnimation();
        }
    }

    public final LottieAnimationView fk0tr() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().walletLoader;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().walletLoader;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final QrData.UiMode gA0EO() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a();
            return QrData.UiMode.BOX;
        }
        if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a();
        return QrData.UiMode.FULL;
    }

    public final UIViewBinding ivfTYNl(LayoutInflater layoutInflater) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(zDWsfFRp(layoutInflater));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        UIViewBinding uIViewBinding = (UIViewBinding) objM429constructorimpl;
        this.aXYSYCVY = uIViewBinding != null;
        return uIViewBinding;
    }

    public final ImageView jAM6dcNA() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().contactIconIv;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().contactIconIv;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int jdF33N() {
        return Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0() ? R.drawable.ic_torch_on_dark : R.drawable.ic_flash_on;
    }

    public final TextView mK94T() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().galleryScanText;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().galleryScanText;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final PermissionLayoutBinding mTWLV() {
        return this.eLbhX59K;
    }

    public final void myMyVU(ViewStub viewStub, View view) {
        this.eLbhX59K = PermissionLayoutBinding.bind(view);
    }

    public final LinearLayout n84TFkA9() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().recentsViewStub;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().recentsViewStub;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final TextView nyeBEo() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().textView5;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().textView5;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final CameraPreviewView oZ7qYn() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().cameraPreviewViewFrame;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().cameraPreviewViewFrame;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final UIViewBinding osx7Pl0E() {
        UIViewBinding uIViewBinding = this.eszJ2B0a;
        if (uIViewBinding != null) {
            return uIViewBinding;
        }
        throw new IllegalStateException("ScannerViewBinding can't be accessed after lifecycle is DESTROYED");
    }

    public final LinearLayout oyaOvpOs() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().recentsContainer;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().recentsContainer;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ImageView q1ORKN() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().torchBtn;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().torchBtn;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ImageView qLLw0g() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().backArrowIv;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().backArrowIv;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ImageView rJCQt16() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().ivpoweredByLogo;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().ivpoweredByLogo;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final TextView rjljd6i() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().enterMobileUpiTv;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().enterMobileUpiTv;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ViewGroup rtsRj() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().p2pCpSearchLl;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().p2pCpSearchLl;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final View sMxPLer() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().scanAlignRect;
        }
        if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a();
        return null;
    }

    public final void sgXstV(boolean z10) {
        Context context;
        ImageView imageViewQ1ORKN;
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().torchBtn.setImageResource(z10 ? R.drawable.ic_flashlight_on : R.drawable.ic_flashlight_off);
        } else {
            if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().torchBtn.setImageResource(z10 ? jdF33N() : wtGiK9b());
        }
        ImageView imageViewQ1ORKN2 = q1ORKN();
        if (imageViewQ1ORKN2 == null || (context = imageViewQ1ORKN2.getContext()) == null || (imageViewQ1ORKN = q1ORKN()) == null) {
            return;
        }
        PGzD6265.eszJ2B0a(imageViewQ1ORKN, new AAnYcst(z10, context, null));
    }

    public final LinearLayoutCompat uTIfLNK0() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().galleyScan;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().galleyScan;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final LinearLayoutCompat uYRSwDm() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().myqrLayout;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().myqrLayout;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int wtGiK9b() {
        return Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0() ? R.drawable.ic_torch_off_dark : R.drawable.ic_flash_off;
    }

    public final void ydGaB1bU(AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            TextView textView5 = ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().textView5;
            Intrinsics.checkNotNullExpressionValue(textView5, "textView5");
            PGzD6265.aXYSYCVY(textView5, new RFQ3AA8(fragment, null));
        } else {
            if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            TextView textView6 = ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().textView5;
            Intrinsics.checkNotNullExpressionValue(textView6, "textView5");
            PGzD6265.aXYSYCVY(textView6, new LNd998w(fragment, null));
        }
        UIViewBinding uIViewBindingOsx7Pl0E2 = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E2 instanceof UIViewBinding.MY3jR) {
            TextView alignQrAlert = ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E2).eszJ2B0a().alignQrAlert;
            Intrinsics.checkNotNullExpressionValue(alignQrAlert, "alignQrAlert");
            PGzD6265.aXYSYCVY(alignQrAlert, new N1vNRFSd(fragment, null));
        } else {
            if (!(uIViewBindingOsx7Pl0E2 instanceof UIViewBinding.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            TextView alignQrAlert2 = ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E2).eszJ2B0a().alignQrAlert;
            Intrinsics.checkNotNullExpressionValue(alignQrAlert2, "alignQrAlert");
            PGzD6265.aXYSYCVY(alignQrAlert2, new XbU7b(fragment, null));
        }
    }

    public final ScanAnimationView yxejkub() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().lineAnimationImageView;
        }
        if (!(uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a();
        return null;
    }

    public final ZoomLayoutBinding z3luKc() {
        return this.zDWsfFRp;
    }

    public final UIViewBinding zDWsfFRp(LayoutInflater layoutInflater) {
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new nozcevf.LNd998w(layoutInflater.getContext(), Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0() ? R.style.Theme_Paytm_ScanPayUI_Dark : R.style.Theme_Paytm_ScanPayUI_Light));
        ScanConfigStore.Companion companion = ScanConfigStore.INSTANCE;
        if (!companion.isFullScreenScannerEnabled()) {
            FragmentScannerRecentsBinding fragmentScannerRecentsBindingInflate = FragmentScannerRecentsBinding.inflate(layoutInflaterCloneInContext, null, false);
            fragmentScannerRecentsBindingInflate.zoomLayoutStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: net.one97.paytm.scanner.fastscan.view.AAnYcst
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view) {
                    this.eszJ2B0a.aNB31q(viewStub, view);
                }
            });
            fragmentScannerRecentsBindingInflate.capturePermissionDeniedLayoutStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: net.one97.paytm.scanner.fastscan.view.RFQ3AA8
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view) {
                    this.eszJ2B0a.myMyVU(viewStub, view);
                }
            });
            Intrinsics.checkNotNullExpressionValue(fragmentScannerRecentsBindingInflate, "apply(...)");
            return new UIViewBinding.MY3jR(fragmentScannerRecentsBindingInflate);
        }
        FragmentFullScreenScannerRecentsBinding fragmentFullScreenScannerRecentsBindingInflate = FragmentFullScreenScannerRecentsBinding.inflate(layoutInflaterCloneInContext, null, false);
        fragmentFullScreenScannerRecentsBindingInflate.zoomLayoutStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: net.one97.paytm.scanner.fastscan.view.AAnYcst
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                this.eszJ2B0a.aNB31q(viewStub, view);
            }
        });
        fragmentFullScreenScannerRecentsBindingInflate.capturePermissionDeniedLayoutStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: net.one97.paytm.scanner.fastscan.view.RFQ3AA8
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                this.eszJ2B0a.myMyVU(viewStub, view);
            }
        });
        if (companion.getEnableScannerNetAnimation()) {
            CameraPreviewView cameraPreviewView = fragmentFullScreenScannerRecentsBindingInflate.cameraPreviewViewFrame;
            Context context = layoutInflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UpDownAnimatingImageView upDownAnimatingImageView = new UpDownAnimatingImageView(context);
            if (Build.VERSION.SDK_INT >= 26) {
                upDownAnimatingImageView.setFocusable(0);
            }
            upDownAnimatingImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            upDownAnimatingImageView.setImageResource(R.drawable.scan_animation_pattern);
            upDownAnimatingImageView.setVisibility(8);
            this.ivfTYNl = upDownAnimatingImageView;
            cameraPreviewView.addView(upDownAnimatingImageView, new ViewGroup.LayoutParams(-1, p454op.AAnYcst.oyaOvpOs(BR.viewModel)));
        }
        Intrinsics.checkNotNullExpressionValue(fragmentFullScreenScannerRecentsBindingInflate, "apply(...)");
        return new UIViewBinding.AAnYcst(fragmentFullScreenScannerRecentsBindingInflate);
    }

    public final ImageView zPJpxWz() {
        UIViewBinding uIViewBindingOsx7Pl0E = osx7Pl0E();
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.MY3jR) {
            return ((UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a().ivGrowthWidget;
        }
        if (uIViewBindingOsx7Pl0E instanceof UIViewBinding.AAnYcst) {
            return ((UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a().ivGrowthWidget;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ScanViewDelegate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this(layoutInflaterFrom);
    }
}
