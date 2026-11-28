package net.one97.paytm.scannerV2.fastscan;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.activity.EY5bX;
import androidx.activity.ZKBAd;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import com.google.firebase.perf.metrics.Trace;
import java.util.Objects;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.base.BaseFragment;
import net.one97.paytm.scanner.fastscan.I1KGSb0S;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.Gyx10a;
import net.one97.paytm.scanner.utils.LksRT6;
import net.one97.paytm.scanner.utils.O5Z56VT6;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.scannpay.databinding.FragmentScannerV2Binding;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LNd998w extends BaseFragment implements Om.MY3jR, XR9Xco {
    public static boolean c7YX1WU9;
    public static final AAnYcst lxTJQA = new AAnYcst(null);
    public final AliKj1I aunfN;
    public float bBHqyf;
    public ScaleGestureDetector cOkM2;
    public ClosedFloatingPointRange ca3iT;
    public boolean dNE3s;
    public BaseCoreScanViewModel fdmP9GD;
    public ViewTreeObserver.OnWindowFocusChangeListener gzG2nSGx;
    public boolean i2VlO;
    public Rm.MY3jR kEFka3;
    public View lw3QOa;
    public ZKBAd nhkrxQ;
    public boolean pz7TsV;
    public FragmentScannerV2Binding qLTwSRg;
    public final Lazy sRtu3PUY;
    public Long vskcqLTQ;
    public float xnFvJEz;
    public Am.RFQ3AA8 ytgMq;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class GU39Hcg implements ViewTreeObserver.OnWindowFocusChangeListener {
        public GU39Hcg() {
        }

        public static final Unit aXYSYCVY(boolean z10, LNd998w lNd998w, Activity it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (z10 && Sm.GU39Hcg.eszJ2B0a(lNd998w.getContext())) {
                lNd998w.cHqesYC();
            }
            return Unit.INSTANCE;
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(final boolean z10) {
            final LNd998w lNd998w = LNd998w.this;
            lNd998w.wPmIc(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LNd998w.GU39Hcg.aXYSYCVY(z10, lNd998w, (Activity) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LNd998w.this.xUx1Ru();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LNd998w.this.eLTtT();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.scannerV2.fastscan.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C1993LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Throwable $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1993LNd998w(Throwable th2, Continuation<? super C1993LNd998w> continuation) {
            super(2, continuation);
            this.$error = th2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new C1993LNd998w(this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = LNd998w.this.getContext();
            Context context2 = LNd998w.this.getContext();
            Toast.makeText(context, context2 != null ? context2.getString(R.string.fast_scan_camera_message) : null, 0).show();
            Ac.HicDZW.aXYSYCVY(6, "BaseCoreScanFragment", "Unable to show camera preview");
            Ac.HicDZW.zDWsfFRp(this.$error);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1993LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Lx1jI implements Animation.AnimationListener {
        public final /* synthetic */ FragmentActivity njNibPNp;

        public Lx1jI(FragmentActivity fragmentActivity) {
            this.njNibPNp = fragmentActivity;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (this.njNibPNp.isFinishing() || this.njNibPNp.isDestroyed()) {
                return;
            }
            this.njNibPNp.finish();
            this.njNibPNp.overridePendingTransition(0, R.anim.sf_fade_out);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public final class MY3jR extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public MY3jR() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            ClosedFloatingPointRange closedFloatingPointRangeOTNo2 = LNd998w.this.oTNo2();
            if (closedFloatingPointRangeOTNo2 == null) {
                return false;
            }
            LNd998w lNd998w = LNd998w.this;
            lNd998w.xnFvJEz = RangesKt.coerceIn(lNd998w.xnFvJEz * detector.getScaleFactor(), ((Number) closedFloatingPointRangeOTNo2.getStart()).floatValue(), ((Number) closedFloatingPointRangeOTNo2.getEndInclusive()).floatValue());
            LNd998w lNd998w2 = LNd998w.this;
            lNd998w2.gPR8wSDL(lNd998w2.xnFvJEz);
            LNd998w lNd998w3 = LNd998w.this;
            lNd998w3.sTQ00MK(lNd998w3.xnFvJEz);
            Am.RFQ3AA8 rfq3aa8DtqdTx = LNd998w.this.dtqdTx();
            if (rfq3aa8DtqdTx == null) {
                return true;
            }
            rfq3aa8DtqdTx.eLbhX59K(new Am.GU39Hcg(LNd998w.this.xnFvJEz, LNd998w.this.y2LsG()));
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            LNd998w lNd998w = LNd998w.this;
            lNd998w.xnFvJEz = lNd998w.bBHqyf;
            return LNd998w.this.oTNo2() != null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Long $screenCloseTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Long l10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$screenCloseTime = l10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new N1vNRFSd(this.$screenCloseTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (LNd998w.this.ii763sXT()) {
                net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.mK94T(this.$screenCloseTime);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Fm.AAnYcst.eszJ2B0a.eLbhX59K();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk.MY3jR $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(VI3TfJlk.MY3jR mY3jR, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$event = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new W7Cnq5(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = LNd998w.this.aunfN;
                VI3TfJlk.MY3jR mY3jR = this.$event;
                this.label = 1;
                if (aliKj1I.emit(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b extends ZKBAd {
        public XbU7b() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            EY5bX onBackPressedDispatcher;
            BaseCoreScanViewModel baseCoreScanViewModelZHXKq7 = LNd998w.this.zHXKq7();
            if (baseCoreScanViewModelZHXKq7 != null) {
                baseCoreScanViewModelZHXKq7.t6NhO2(LNd998w.this.vskcqLTQ, "OS back button clicked");
            }
            Am.RFQ3AA8 rfq3aa8DtqdTx = LNd998w.this.dtqdTx();
            if (rfq3aa8DtqdTx != null) {
                rfq3aa8DtqdTx.ivfTYNl();
            }
            setEnabled(false);
            FragmentActivity activity = LNd998w.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.q1ORKN();
        }
    }

    public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eLTtT() {
        Am.RFQ3AA8 rfq3aa8 = this.ytgMq;
        if (rfq3aa8 != null) {
            rfq3aa8.zDWsfFRp();
        }
    }

    private final void initView() {
        FrameLayout frameLayout;
        Am.RFQ3AA8 rfq3aa8;
        if (!Sm.GU39Hcg.eszJ2B0a(getContext())) {
            Am.RFQ3AA8 rfq3aa9 = this.ytgMq;
            if (rfq3aa9 != null) {
                rfq3aa9.eszJ2B0a(Am.AAnYcst.C0005AAnYcst.eszJ2B0a);
            }
            BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
            if (baseCoreScanViewModel != null) {
                baseCoreScanViewModel.resetScanner();
            }
        }
        FragmentScannerV2Binding fragmentScannerV2BindingRVUZ0kT = rVUZ0kT();
        if (fragmentScannerV2BindingRVUZ0kT == null || (frameLayout = fragmentScannerV2BindingRVUZ0kT.scannerV2EmptyUiContainer) == null || (rfq3aa8 = this.ytgMq) == null) {
            return;
        }
        rfq3aa8.aXYSYCVY(frameLayout);
    }

    public static final HTDmd nixfT0(View view, HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int iAXYSYCVY = HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn();
        view.setBackgroundColor(SFMiYa.QR_KEY_BLACK);
        view.setPadding(view.getPaddingLeft(), insets.osx7Pl0E(iAXYSYCVY).aXYSYCVY, view.getPaddingRight(), insets.osx7Pl0E(iAXYSYCVY).zDWsfFRp);
        return HTDmd.aXYSYCVY;
    }

    public static final Unit r3XKhbvb(LNd998w lNd998w, I1KGSb0S i1KGSb0S) {
        lNd998w.zqnm7T();
        if (i1KGSb0S == null) {
            return Unit.INSTANCE;
        }
        i1KGSb0S.toString();
        String strIvfTYNl = i1KGSb0S.ivfTYNl();
        if (strIvfTYNl != null) {
            long scannerOpenTime = net.one97.paytm.common.utils.LNd998w.getScannerOpenTime(lNd998w.requireActivity());
            Long lEszJ2B0a = Gyx10a.eszJ2B0a().eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(lEszJ2B0a, "getPayClickTimeStamp(...)");
            Am.W7Cnq5 w7Cnq5 = new Am.W7Cnq5(scannerOpenTime, lEszJ2B0a.longValue());
            Am.RFQ3AA8 rfq3aa8 = lNd998w.ytgMq;
            if (rfq3aa8 != null) {
                rfq3aa8.rjljd6i(new Am.MY3jR(strIvfTYNl, null, i1KGSb0S.rjljd6i(), i1KGSb0S.aXYSYCVY(), w7Cnq5, i1KGSb0S.eszJ2B0a(), i1KGSb0S.zPJpxWz() ? "1" : "2"));
            }
        }
        return Unit.INSTANCE;
    }

    public static final p769zc.MY3jR ujRx4Hw0(LNd998w lNd998w) {
        try {
            if (ScanConfigStore.INSTANCE.isMotionDetectionEnabled()) {
                Context applicationContext = lNd998w.requireContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new p769zc.MY3jR(applicationContext);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xUx1Ru() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Toast.makeText(activity, "Format not supported", 0).show();
        }
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel != null) {
            baseCoreScanViewModel.resetScanner();
        }
    }

    public abstract View aDAs2Wj();

    public final void aIDER(Am.RFQ3AA8 rfq3aa8) {
        this.ytgMq = rfq3aa8;
    }

    public final void b2Rm3GCi() {
        LksRT6.eszJ2B0a.eszJ2B0a("FASTSCANFRAGMENTV2_TRACE");
        p769zc.MY3jR mY3jRK5jtefQd = k5jtefQd();
        if (mY3jRK5jtefQd != null) {
            mY3jRK5jtefQd.eLbhX59K();
        }
    }

    public final void bPMWP(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.zigsCJW || this.ca3iT == null) {
            return;
        }
        ScaleGestureDetector scaleGestureDetector = this.cOkM2;
        if (scaleGestureDetector == null) {
            Context context = getContext();
            if (context != null) {
                ScaleGestureDetector scaleGestureDetector2 = new ScaleGestureDetector(context, new MY3jR());
                this.cOkM2 = scaleGestureDetector2;
                scaleGestureDetector = scaleGestureDetector2;
            } else {
                scaleGestureDetector = null;
            }
            if (scaleGestureDetector == null) {
                return;
            }
        }
        scaleGestureDetector.onTouchEvent(event);
    }

    public final void bbm3Ae8Q() {
        p769zc.MY3jR mY3jRK5jtefQd = k5jtefQd();
        if (mY3jRK5jtefQd != null) {
            mY3jRK5jtefQd.zDWsfFRp();
        }
    }

    @Override // Am.LNd998w
    public void c7YX1WU9(Fragment fragment, String fragmentTag) {
        BaseCoreScanViewModel baseCoreScanViewModel;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
        if (!isAdded() || (baseCoreScanViewModel = this.fdmP9GD) == null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        baseCoreScanViewModel.q621agW(fragmentActivityRequireActivity instanceof PaytmActivity ? (PaytmActivity) fragmentActivityRequireActivity : null, fragment, fragmentTag);
    }

    public final void cHqesYC() {
        hTBFqFPh();
    }

    public final Am.RFQ3AA8 dtqdTx() {
        return this.ytgMq;
    }

    public final void eeNMl() {
        Qq2TyU2J onFirstFrameRendered;
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a;
        kotlinx.coroutines.flow.HicDZW hicDZWRrOpSI;
        Qq2TyU2J onGalleryQRNotRecognised;
        kotlinx.coroutines.flow.HicDZW hicDZWRrOpSI2;
        AfGFIA qrOperationsLiveData;
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel != null) {
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BaseCoreScanViewModel.n40GqHTQ(baseCoreScanViewModel, viewLifecycleOwner, false, false, 6, null);
        }
        BaseCoreScanViewModel baseCoreScanViewModel2 = this.fdmP9GD;
        if (baseCoreScanViewModel2 != null && (qrOperationsLiveData = baseCoreScanViewModel2.getQrOperationsLiveData()) != null) {
            qrOperationsLiveData.observe(getViewLifecycleOwner(), new net.one97.paytm.scannerV2.fastscan.XbU7b(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LNd998w.r3XKhbvb(this.njNibPNp, (I1KGSb0S) obj);
                }
            }));
        }
        BaseCoreScanViewModel baseCoreScanViewModel3 = this.fdmP9GD;
        if (baseCoreScanViewModel3 != null && (onGalleryQRNotRecognised = baseCoreScanViewModel3.getOnGalleryQRNotRecognised()) != null && (hicDZWRrOpSI2 = kotlinx.coroutines.flow.Lx1jI.rrOpSI(onGalleryQRNotRecognised, new HicDZW(null))) != null) {
            RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(hicDZWRrOpSI2, IMpOqqn.eszJ2B0a(viewLifecycleOwner2));
        }
        BaseCoreScanViewModel baseCoreScanViewModel4 = this.fdmP9GD;
        if (baseCoreScanViewModel4 == null || (onFirstFrameRendered = baseCoreScanViewModel4.getOnFirstFrameRendered()) == null || (hicDZWEszJ2B0a = androidx.lifecycle.JQAVH.eszJ2B0a(onFirstFrameRendered, getViewLifecycleOwner().getLifecycle(), VI3TfJlk.AAnYcst.RESUMED)) == null || (hicDZWRrOpSI = kotlinx.coroutines.flow.Lx1jI.rrOpSI(hicDZWEszJ2B0a, new JQAVH(null))) == null) {
            return;
        }
        RkdvoZ viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(hicDZWRrOpSI, IMpOqqn.eszJ2B0a(viewLifecycleOwner3));
    }

    public final void egPsQi(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        error.getMessage();
        error.getMessage();
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new C1993LNd998w(error, null), 3, null);
        String message = error.getMessage();
        if (message != null) {
            Am.AAnYcst.MY3jR mY3jR = new Am.AAnYcst.MY3jR(message);
            Am.RFQ3AA8 rfq3aa8 = this.ytgMq;
            if (rfq3aa8 != null) {
                rfq3aa8.eszJ2B0a(mY3jR);
            }
        }
    }

    public final void gPR8wSDL(float f10) {
        this.bBHqyf = f10;
    }

    public final void hKDYFgjB(BaseCoreScanViewModel baseCoreScanViewModel) {
        this.fdmP9GD = baseCoreScanViewModel;
    }

    public void hTBFqFPh() {
        Om.MY3jR.C0148MY3jR.eLbhX59K(this);
    }

    public final boolean iQdQxA() {
        return this.zigsCJW;
    }

    public final boolean ii763sXT() {
        return this.pz7TsV;
    }

    @Override // Am.LNd998w
    public Qq2TyU2J jm5yZfKh() {
        return kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(this.aunfN);
    }

    public final p769zc.MY3jR k5jtefQd() {
        return (p769zc.MY3jR) this.sRtu3PUY.getValue();
    }

    public final M6.LNd998w.RFQ3AA8 l67YuttP() {
        Am.N1vNRFSd scanConfigData;
        Am.N1vNRFSd scanConfigData2;
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (!((baseCoreScanViewModel == null || (scanConfigData2 = baseCoreScanViewModel.getScanConfigData()) == null) ? false : Intrinsics.areEqual(scanConfigData2.ivfTYNl(), Boolean.TRUE))) {
            return M6.LNd998w.RFQ3AA8.QR_CODE;
        }
        BaseCoreScanViewModel baseCoreScanViewModel2 = this.fdmP9GD;
        Integer numEszJ2B0a = (baseCoreScanViewModel2 == null || (scanConfigData = baseCoreScanViewModel2.getScanConfigData()) == null) ? null : scanConfigData.eszJ2B0a();
        if (numEszJ2B0a != null && numEszJ2B0a.intValue() == 1) {
            return M6.LNd998w.RFQ3AA8.QR_CODE;
        }
        if (numEszJ2B0a != null && numEszJ2B0a.intValue() == 2) {
            return M6.LNd998w.RFQ3AA8.BARCODE_1D;
        }
        if (numEszJ2B0a != null && numEszJ2B0a.intValue() == 3) {
            return M6.LNd998w.RFQ3AA8.BARCODE_2D;
        }
        return (numEszJ2B0a != null && numEszJ2B0a.intValue() == 4) ? M6.LNd998w.RFQ3AA8.ALL : M6.LNd998w.RFQ3AA8.QR_CODE;
    }

    public final void l9JoL() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, displayMetrics.heightPixels);
            translateAnimation.setDuration(200L);
            translateAnimation.setFillAfter(true);
            translateAnimation.setAnimationListener(new Lx1jI(activity));
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            activity.getWindow().getDecorView().findViewById(android.R.id.content).startAnimation(translateAnimation);
        }
    }

    @Override // Am.LNd998w
    public void m8rcW6(Am.XbU7b scanUiAction, long j10) {
        Intrinsics.checkNotNullParameter(scanUiAction, "scanUiAction");
        Objects.toString(scanUiAction);
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel != null) {
            baseCoreScanViewModel.p5ixf7A(scanUiAction, j10);
        }
    }

    public final void o5jRF() {
        this.dNE3s = true;
    }

    public final ClosedFloatingPointRange oTNo2() {
        return this.ca3iT;
    }

    @Override // Am.LNd998w
    public void oXeC8(float f10, float f11) {
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = f11 > f10 ? RangesKt.rangeTo(f10, f11) : null;
        this.ca3iT = closedFloatingPointRangeRangeTo;
        Objects.toString(closedFloatingPointRangeRangeTo);
        kNsovV(this.zigsCJW);
    }

    @Override // net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Rm.MY3jR mY3jREszJ2B0a = Om.AAnYcst.eszJ2B0a.eszJ2B0a();
        this.kEFka3 = mY3jREszJ2B0a;
        if (mY3jREszJ2B0a == null) {
            throw new IllegalStateException("ScanNPayProvider is not set! Make sure it is initialized before launching ScannerActivity.");
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new RFQ3AA8(null), 2, null);
    }

    @Override // Am.LNd998w
    public void onBackPressed() {
        ZKBAd zKBAd = this.nhkrxQ;
        if (zKBAd != null) {
            zKBAd.setEnabled(false);
        }
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel != null) {
            baseCoreScanViewModel.t6NhO2(this.vskcqLTQ, "back button clicked");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        BaseCoreScanViewModel baseCoreScanViewModel;
        Am.N1vNRFSd scanConfigData;
        Rm.MY3jR mY3jR;
        super.onCreate(bundle);
        QrScanSessionLogger.getInstance().setUiMode(QrData.UiMode.CORE_MODULE_REVAMP);
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolean z10 = arguments.getBoolean("is_from_H5");
            int i10 = arguments.getInt("scannerType");
            String string = arguments.getString("qrCodeId");
            boolean z11 = arguments.getBoolean("scan_only");
            boolean z12 = arguments.getBoolean("imei_validate");
            String string2 = arguments.getString("source");
            BaseCoreScanViewModel baseCoreScanViewModel2 = this.fdmP9GD;
            if (baseCoreScanViewModel2 != null) {
                baseCoreScanViewModel2.kHUok5hr(new Am.N1vNRFSd(Boolean.valueOf(z10), Integer.valueOf(i10), string, Boolean.valueOf(z11), Boolean.valueOf(z12), string2, QrScanSessionLogger.getInstance().getUiMode().value));
            }
            BaseCoreScanViewModel baseCoreScanViewModel3 = this.fdmP9GD;
            if (baseCoreScanViewModel3 != null) {
                baseCoreScanViewModel3.zY0gbzI();
            }
            BaseCoreScanViewModel baseCoreScanViewModel4 = this.fdmP9GD;
            Am.RFQ3AA8 rfq3aa8EszJ2B0a = null;
            Objects.toString(baseCoreScanViewModel4 != null ? baseCoreScanViewModel4.getScanConfigData() : null);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            PaytmActivity paytmActivity = fragmentActivityRequireActivity instanceof PaytmActivity ? (PaytmActivity) fragmentActivityRequireActivity : null;
            if (paytmActivity != null && (baseCoreScanViewModel = this.fdmP9GD) != null && (scanConfigData = baseCoreScanViewModel.getScanConfigData()) != null && (mY3jR = this.kEFka3) != null) {
                rfq3aa8EszJ2B0a = mY3jR.eszJ2B0a(paytmActivity, this, scanConfigData);
            }
            this.ytgMq = rfq3aa8EszJ2B0a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        System.currentTimeMillis();
        this.qLTwSRg = FragmentScannerV2Binding.inflate(inflater, viewGroup, false);
        View viewADAs2Wj = aDAs2Wj();
        if (viewADAs2Wj != null) {
            viewADAs2Wj.setOverScrollMode(2);
        } else {
            viewADAs2Wj = null;
        }
        this.lw3QOa = viewADAs2Wj;
        System.currentTimeMillis();
        eeNMl();
        FragmentScannerV2Binding fragmentScannerV2Binding = this.qLTwSRg;
        if (fragmentScannerV2Binding != null) {
            return fragmentScannerV2Binding.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AfGFIA qrOperationsLiveData;
        AfGFIA qrOperationsLiveData2;
        ConstraintLayout root;
        ViewTreeObserver viewTreeObserver;
        ZKBAd zKBAd = this.nhkrxQ;
        if (zKBAd != null) {
            zKBAd.remove();
        }
        FragmentScannerV2Binding fragmentScannerV2BindingRVUZ0kT = rVUZ0kT();
        if (fragmentScannerV2BindingRVUZ0kT != null && (root = fragmentScannerV2BindingRVUZ0kT.getRoot()) != null && (viewTreeObserver = root.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.gzG2nSGx);
        }
        c7YX1WU9 = false;
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel != null && (qrOperationsLiveData2 = baseCoreScanViewModel.getQrOperationsLiveData()) != null) {
            qrOperationsLiveData2.setValue(null);
        }
        BaseCoreScanViewModel baseCoreScanViewModel2 = this.fdmP9GD;
        if (baseCoreScanViewModel2 != null && (qrOperationsLiveData = baseCoreScanViewModel2.getQrOperationsLiveData()) != null) {
            qrOperationsLiveData.removeObservers(getViewLifecycleOwner());
        }
        Long l10 = this.vskcqLTQ;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new N1vNRFSd(l10 != null ? Long.valueOf(System.currentTimeMillis() - l10.longValue()) : null, null), 2, null);
        this.dNE3s = false;
        Context context = getContext();
        if (context != null) {
            O5Z56VT6.eszJ2B0a.dUI84(context);
        }
        wfoNLtWI();
        if (!wfoNLtWI()) {
            zLvhw();
        }
        this.qLTwSRg = null;
        this.gzG2nSGx = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        net.one97.paytm.scannerV2.fastscan.Lx1jI repository;
        AfGFIA afGFIABsO5Vo;
        c7YX1WU9 = false;
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            zLvhw();
        }
        bsO5Vo(false);
        super.onPause();
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel == null || (repository = baseCoreScanViewModel.getRepository()) == null || (afGFIABsO5Vo = repository.bsO5Vo()) == null) {
            return;
        }
        afGFIABsO5Vo.postValue(Boolean.FALSE);
    }

    @Override // net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        c7YX1WU9 = true;
        QrScanSessionLogger.getInstance().setUiMode(QrData.UiMode.CORE_MODULE_REVAMP);
        super.onStart();
        if (this.dNE3s) {
            QrScanSessionLogger.getInstance().setNewTriggerPoint(QrScanSessionLogger.ACTION_BACKGROUND);
        }
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        Objects.toString(event);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new W7Cnq5(event, null), 3, null);
    }

    @Override // net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.vskcqLTQ = Long.valueOf(System.currentTimeMillis());
        super.onStop();
        this.dNE3s = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ConstraintLayout root;
        ViewTreeObserver viewTreeObserver;
        ConstraintLayout root2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentScannerV2Binding fragmentScannerV2BindingRVUZ0kT = rVUZ0kT();
        if (fragmentScannerV2BindingRVUZ0kT != null && (root2 = fragmentScannerV2BindingRVUZ0kT.getRoot()) != null) {
            B7egvu.oG3PNj(root2, new RNKsLmd() { // from class: net.one97.paytm.scannerV2.fastscan.MY3jR
                @Override // androidx.core.view.RNKsLmd
                public final HTDmd onApplyWindowInsets(View view2, HTDmd hTDmd) {
                    return LNd998w.nixfT0(view2, hTDmd);
                }
            });
        }
        initView();
        if (Sm.GU39Hcg.eszJ2B0a(getContext())) {
            cHqesYC();
        }
        this.gzG2nSGx = new GU39Hcg();
        FragmentScannerV2Binding fragmentScannerV2BindingRVUZ0kT2 = rVUZ0kT();
        if (fragmentScannerV2BindingRVUZ0kT2 != null && (root = fragmentScannerV2BindingRVUZ0kT2.getRoot()) != null && (viewTreeObserver = root.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(this.gzG2nSGx);
        }
        c7YX1WU9 = true;
        getViewLifecycleOwner().getLifecycle().eszJ2B0a(this);
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel != null) {
            baseCoreScanViewModel.znIff();
        }
    }

    @Override // Am.LNd998w
    public void rD35B() {
        BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
        if (baseCoreScanViewModel != null) {
            baseCoreScanViewModel.resetScanner();
        }
    }

    public final FragmentScannerV2Binding rVUZ0kT() {
        return this.qLTwSRg;
    }

    @Override // Am.LNd998w
    public RkdvoZ rVVCuD() {
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return viewLifecycleOwner;
    }

    @Override // Am.LNd998w
    public void sTQ00MK(float f10) {
        Om.MY3jR.C0148MY3jR.aXYSYCVY(this, f10);
    }

    @Override // Am.LNd998w
    public void tsmgBj0M(boolean z10) {
        this.zigsCJW = z10;
    }

    public final View verQq() {
        return this.lw3QOa;
    }

    @Override // Om.MY3jR
    public void vuQglJb(boolean z10) {
        this.i2VlO = z10;
    }

    public boolean wfoNLtWI() {
        return this.i2VlO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float y2LsG() {
        ClosedFloatingPointRange closedFloatingPointRange = this.ca3iT;
        if (closedFloatingPointRange != null) {
            return ((Number) closedFloatingPointRange.getEndInclusive()).floatValue();
        }
        return 1.0f;
    }

    public final void yuVF0a(boolean z10) {
        this.pz7TsV = z10;
    }

    public final BaseCoreScanViewModel zHXKq7() {
        return this.fdmP9GD;
    }

    public void zLvhw() {
        Om.MY3jR.C0148MY3jR.zDWsfFRp(this);
    }

    public void zqnm7T() {
        Om.MY3jR.C0148MY3jR.eszJ2B0a(this);
    }

    public LNd998w() {
        this.bBHqyf = 1.0f;
        this.xnFvJEz = 1.0f;
        this.sRtu3PUY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scannerV2.fastscan.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.ujRx4Hw0(this.njNibPNp);
            }
        });
        this.aunfN = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        net.one97.paytm.scannerV2.fastscan.Lx1jI repository;
        net.one97.paytm.scannerV2.fastscan.Lx1jI repository2;
        Am.RFQ3AA8 rfq3aa8;
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("FastScanFragmentV2_onResume");
        c7YX1WU9 = true;
        QrScanSessionLogger.getInstance().setUiMode(QrData.UiMode.CORE_MODULE_REVAMP);
        QrScanSessionLogger.getInstance().setTriggerPoint(QrScanSessionLogger.TRIGGER_FOREGROUND);
        QrScanSessionLogger.getInstance().onScanScreenReady();
        super.onResume();
        XbU7b xbU7b = new XbU7b();
        this.nhkrxQ = xbU7b;
        EY5bX onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.rjljd6i(viewLifecycleOwner, xbU7b);
        if (!net.one97.paytm.scanner.utils.MY3jR.rjljd6i) {
            kZTVc();
            if (!Sm.GU39Hcg.eszJ2B0a(getContext()) && (rfq3aa8 = this.ytgMq) != null) {
                rfq3aa8.eszJ2B0a(Am.AAnYcst.C0005AAnYcst.eszJ2B0a);
            }
            if (Sm.GU39Hcg.eszJ2B0a(getContext())) {
                cHqesYC();
            }
            BaseCoreScanViewModel baseCoreScanViewModel = this.fdmP9GD;
            if (baseCoreScanViewModel != null) {
                baseCoreScanViewModel.resetScanner();
            }
        }
        BaseCoreScanViewModel baseCoreScanViewModel2 = this.fdmP9GD;
        if (baseCoreScanViewModel2 != null && (repository2 = baseCoreScanViewModel2.getRepository()) != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            repository2.aNB31q(string);
        }
        BaseCoreScanViewModel baseCoreScanViewModel3 = this.fdmP9GD;
        if (baseCoreScanViewModel3 != null) {
            baseCoreScanViewModel3.mO2eijT(true);
        }
        LksRT6.eszJ2B0a.aXYSYCVY(lOwuPvixBgDWa.IQj);
        BaseCoreScanViewModel baseCoreScanViewModel4 = this.fdmP9GD;
        if (baseCoreScanViewModel4 != null && (repository = baseCoreScanViewModel4.getRepository()) != null) {
            repository.yxejkub();
        }
        net.one97.paytm.scanner.utils.MY3jR.rjljd6i = false;
        if (!this.dNE3s) {
            QrScanSessionLogger.getInstance().setScanClickToUiVisible();
        }
        BaseCoreScanViewModel baseCoreScanViewModel5 = this.fdmP9GD;
        if (baseCoreScanViewModel5 != null) {
            baseCoreScanViewModel5.bbHLTg0();
        }
        traceOsx7Pl0E.stop();
    }

    public void kNsovV(boolean z10) {
    }
}
