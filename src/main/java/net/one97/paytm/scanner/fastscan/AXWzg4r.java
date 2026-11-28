package net.one97.paytm.scanner.fastscan;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.perf.metrics.Trace;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.base.BaseFragment;
import net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.listener.GalleryOpenListener;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AXWzg4r extends BaseFragment implements GalleryOpenListener, View.OnClickListener {
    public static boolean jG3Kcwxd;
    public static final MY3jR rIHX3 = new MY3jR(null);
    public static final kotlinx.coroutines.flow.AliKj1I rVVCuD = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 1, null, 5, null);
    public boolean aunfN;
    public boolean bBHqyf;
    public Long c7YX1WU9;
    public boolean cOkM2;
    public Dialog ca3iT;
    public BottomRecentsViewController dNE3s;
    public final Runnable dUMDR3;
    public boolean egwiL;
    public BaseScanViewModel fdmP9GD;
    public final Lazy gWHlGdCk;
    public long gzG2nSGx;
    public by9d0b1.AAnYcst hPPIn;
    public GalleryOpenListener i2VlO;
    public final Lazy iAc5tE;
    public final Lazy iKLSkMU1;
    public PaySendWalletViewModel jac3rpKK;
    public final Lazy jjhZYMmG;
    public Handler kEFka3;
    public final Lazy kTQyJgB;
    public final int lw3QOa;
    public boolean lxTJQA;
    public final Lazy mmRtg;
    public Handler nhkrxQ;
    public final Lazy pl7gz;
    public ScanViewDelegate pz7TsV;
    public final Runnable qIFPdAS;
    public boolean qLTwSRg;
    public final Lazy qfNLGfG;
    public final Lazy rNBr2J6;
    public int sRtu3PUY;
    public boolean tEbMphw;
    public final Lazy tsE7SX;
    public boolean unpHX;
    public final Runnable utI2b6;
    public boolean vskcqLTQ;
    public boolean vzUOf;
    public final Lazy xDFeab8G;
    public boolean xnFvJEz;
    public boolean ytgMq;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(boolean z10) {
            AXWzg4r.jG3Kcwxd = z10;
        }

        public final Object eszJ2B0a(Continuation continuation) {
            Object objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(AXWzg4r.rVVCuD, continuation);
            return objMK94T == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMK94T : Unit.INSTANCE;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends bvyou.AAnYcst {
        @Override // bvyou.MY3jR
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public Intent eszJ2B0a(Context context, String input) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            Intent intentEszJ2B0a = super.eszJ2B0a(context, input);
            intentEszJ2B0a.addFlags(1);
            return intentEszJ2B0a;
        }
    }

    public /* synthetic */ AXWzg4r(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.RFQ3AA8 aI4k8(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.RFQ3AA8(aXWzg4r);
    }

    public static final Dialog aNX6Tlo(AXWzg4r aXWzg4r) {
        return aXWzg4r.xUx1Ru();
    }

    private final p769zc.MY3jR b2Rm3GCi() {
        return (p769zc.MY3jR) this.pl7gz.getValue();
    }

    public static final Unit bglEEIR(AXWzg4r aXWzg4r) {
        aXWzg4r.zDOLcbc();
        return Unit.INSTANCE;
    }

    public static final Unit i73tA(AXWzg4r aXWzg4r) {
        aXWzg4r.eQ6LSz5a();
        return Unit.INSTANCE;
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.AAnYcst iQdQxA(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.AAnYcst(aXWzg4r);
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.RNKsLmd ilErYR(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.RNKsLmd(aXWzg4r);
    }

    public static final p769zc.MY3jR m4NIP(AXWzg4r aXWzg4r) {
        try {
            if (ScanConfigStore.INSTANCE.isMotionDetectionEnabled()) {
                Context applicationContext = aXWzg4r.requireContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new p769zc.MY3jR(applicationContext);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.XbU7b mr1fTNK(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.XbU7b(aXWzg4r);
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.SFMiYa pkC1aPfm(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.SFMiYa(aXWzg4r);
    }

    public static final Unit qi41xwp(AXWzg4r aXWzg4r) {
        aXWzg4r.uIJsixdt();
        return Unit.INSTANCE;
    }

    public static final Unit t9z87atr(AXWzg4r aXWzg4r) {
        aXWzg4r.ujRx4Hw0().dUI84(true);
        return Unit.INSTANCE;
    }

    public static final Dialog vpxfL5(AXWzg4r aXWzg4r) {
        return aXWzg4r.xUx1Ru();
    }

    public static final void vxViW(AXWzg4r aXWzg4r, Uri uri) {
        aXWzg4r.fHcjTPEy(uri);
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.QLaNltKD waq9tYt(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.QLaNltKD(aXWzg4r);
    }

    public static final void wfoNLtWI(AXWzg4r aXWzg4r) {
        aXWzg4r.dUMDR3.run();
        aXWzg4r.nhkrxQ.postDelayed(aXWzg4r.utI2b6, 8000L);
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.UjGBKKw xDJjduz(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.UjGBKKw(aXWzg4r);
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.LNd998w xpUQKT(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.LNd998w(aXWzg4r);
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.NUIvmoc ybuvckV(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.NUIvmoc(aXWzg4r);
    }

    public static final net.one97.paytm.scanner.fastscan.delegates.ItX6BnZf zYSqZs0r(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNull(aXWzg4r, "null cannot be cast to non-null type net.one97.paytm.scanner.fastscan.BaseScanFragment<out android.view.View, out net.one97.paytm.scanner.fastscan.BaseScanViewModel>");
        return new net.one97.paytm.scanner.fastscan.delegates.ItX6BnZf(aXWzg4r);
    }

    public final void aDOYv() {
        p769zc.MY3jR mY3jRB2Rm3GCi = b2Rm3GCi();
        if (mY3jRB2Rm3GCi != null) {
            mY3jRB2Rm3GCi.zDWsfFRp();
        }
    }

    public final net.one97.paytm.scanner.fastscan.delegates.SFMiYa aIDER() {
        return (net.one97.paytm.scanner.fastscan.delegates.SFMiYa) this.rNBr2J6.getValue();
    }

    public final void aVvcBYIN() {
        if (this.ca3iT == null) {
            cAStK(hTBFqFPh().uTIfLNK0());
        }
        hTBFqFPh().fIz14cTt(new Function0() { // from class: net.one97.paytm.scanner.fastscan.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.aNX6Tlo(this.njNibPNp);
            }
        });
    }

    public final void ag50RLn1() {
        hTBFqFPh().jAM6dcNA();
    }

    public final void b4SuACK(boolean z10) {
        this.aunfN = z10;
    }

    public final net.one97.paytm.scanner.fastscan.delegates.LNd998w bbm3Ae8Q() {
        return (net.one97.paytm.scanner.fastscan.delegates.LNd998w) this.mmRtg.getValue();
    }

    public final void bdisc7a(boolean z10) {
        kNsovV().aXYSYCVY(z10);
    }

    public final net.one97.paytm.scanner.fastscan.delegates.RNKsLmd bnJzqfq() {
        return (net.one97.paytm.scanner.fastscan.delegates.RNKsLmd) this.iAc5tE.getValue();
    }

    public abstract void bsO5Vo(boolean z10);

    public final void cAStK(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<set-?>");
        this.ca3iT = dialog;
    }

    public final void dNJwzjp3(BaseScanViewModel baseScanViewModel) {
        this.fdmP9GD = baseScanViewModel;
    }

    public abstract void dmQvF();

    public final void eHqOrL0f(boolean z10) {
        this.unpHX = z10;
    }

    public final GalleryOpenListener eLTtT() {
        GalleryOpenListener galleryOpenListener = this.i2VlO;
        if (galleryOpenListener != null) {
            return galleryOpenListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGalleryOpenListener");
        return null;
    }

    public final void eQ6LSz5a() {
        hTBFqFPh().f4bPf(new Function0() { // from class: net.one97.paytm.scanner.fastscan.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.t9z87atr(this.njNibPNp);
            }
        });
    }

    public final BottomRecentsViewController eeNMl() {
        return this.dNE3s;
    }

    public final net.one97.paytm.scanner.fastscan.delegates.RFQ3AA8 egPsQi() {
        return (net.one97.paytm.scanner.fastscan.delegates.RFQ3AA8) this.kTQyJgB.getValue();
    }

    public final void f5ULtAb(boolean z10) {
        this.qLTwSRg = z10;
    }

    public abstract void fHcjTPEy(Uri uri);

    public void fXhhr6w(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ujRx4Hw0().osx7Pl0E(error);
    }

    public final PaySendWalletViewModel gPR8wSDL() {
        PaySendWalletViewModel paySendWalletViewModel = this.jac3rpKK;
        if (paySendWalletViewModel != null) {
            return paySendWalletViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paySendWalletViewModel");
        return null;
    }

    public void gQPRgpV(String str) {
        lJbmTkk().ivfTYNl(str);
    }

    public final void gVPJ4() {
        gPR8wSDL().jcL6PiUV();
    }

    public final boolean gqSXcI() {
        return this.aunfN;
    }

    public final void h0P4LE() {
        aIDER().eImdmIyv();
    }

    public final M6.LNd998w.RFQ3AA8 hKDYFgjB() {
        return aIDER().mTWLV();
    }

    public final net.one97.paytm.scanner.fastscan.delegates.ItX6BnZf hTBFqFPh() {
        return (net.one97.paytm.scanner.fastscan.delegates.ItX6BnZf) this.gWHlGdCk.getValue();
    }

    public final void hYBrF() {
        if (this.ca3iT != null) {
            hTBFqFPh().rtsRj(new Function0() { // from class: net.one97.paytm.scanner.fastscan.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AXWzg4r.vpxfL5(this.njNibPNp);
                }
            });
        }
    }

    public final void hjl7J() {
        hmKWj3();
    }

    public final void hmKWj3() {
        hTBFqFPh().rJCQt16(new Function0() { // from class: net.one97.paytm.scanner.fastscan.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.bglEEIR(this.njNibPNp);
            }
        }, new Function0() { // from class: net.one97.paytm.scanner.fastscan.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.qi41xwp(this.njNibPNp);
            }
        });
    }

    public final void ii763sXT() {
        BottomRecentsViewController bottomRecentsViewController = this.dNE3s;
        if (bottomRecentsViewController != null) {
            bottomRecentsViewController.mTWLV();
        }
        this.dNE3s = null;
    }

    public final LottieAnimationView jMuFaJ() {
        ScanViewDelegate scanViewDelegate = this.pz7TsV;
        if (scanViewDelegate != null) {
            return scanViewDelegate.fk0tr();
        }
        return null;
    }

    public final boolean k3ZBqHt3() {
        return this.cOkM2;
    }

    public final net.one97.paytm.scanner.fastscan.delegates.XbU7b kNsovV() {
        return (net.one97.paytm.scanner.fastscan.delegates.XbU7b) this.xDFeab8G.getValue();
    }

    public abstract void kZTVc();

    public final String l9JoL() {
        String simpleName = AXWzg4r.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final net.one97.paytm.scanner.fastscan.delegates.QLaNltKD lJbmTkk() {
        return (net.one97.paytm.scanner.fastscan.delegates.QLaNltKD) this.jjhZYMmG.getValue();
    }

    public final void lgDOB(BottomRecentsViewController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.dNE3s = controller;
    }

    public final void mCGnzV2j() {
        LottieAnimationView lottieAnimationViewFk0tr;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Toast.makeText(activity, "Format not supported", 0).show();
        }
        ScanViewDelegate scanViewDelegate = this.pz7TsV;
        if (scanViewDelegate != null && (lottieAnimationViewFk0tr = scanViewDelegate.fk0tr()) != null) {
            k1LND7E1(lottieAnimationViewFk0tr);
        }
        BaseScanViewModel baseScanViewModel = this.fdmP9GD;
        if (baseScanViewModel != null) {
            baseScanViewModel.resetScanner();
        }
    }

    public final void mJ8rD82V() {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.qLLw0g(this.bBHqyf);
        openGallery();
    }

    public final void nXpFZpm(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        fXhhr6w(error);
    }

    public final boolean nixfT0() {
        return this.egwiL;
    }

    public final int o5jRF() {
        return this.sRtu3PUY;
    }

    @Override // net.one97.paytm.base.BaseFragment
    public void oBgel(String permission, Runnable runnable) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        kNsovV().zDWsfFRp(permission, runnable);
        super.oBgel(permission, runnable);
    }

    public final boolean oUtADv() {
        return this.bBHqyf;
    }

    public final void oc8Tbfa() {
        net.one97.paytm.scanner.utils.LksRT6.eszJ2B0a.eszJ2B0a("FASTSCANFRAGMENTV2_TRACE");
        ofGNXQ6U(this);
        p769zc.MY3jR mY3jRB2Rm3GCi = b2Rm3GCi();
        if (mY3jRB2Rm3GCi != null) {
            mY3jRB2Rm3GCi.eLbhX59K();
        }
    }

    public final void odQfI1() {
        bbm3Ae8Q().eLbhX59K();
    }

    public final void ofGNXQ6U(GalleryOpenListener galleryOpenListener) {
        Intrinsics.checkNotNullParameter(galleryOpenListener, "<set-?>");
        this.i2VlO = galleryOpenListener;
    }

    @Override // net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        bbm3Ae8Q().eszJ2B0a(i10, i11, intent);
    }

    @Override // net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ofGNXQ6U(this);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new AAnYcst(null), 2, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == R.id.contact_icon_iv) {
            hTBFqFPh().uYRSwDm();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ytgMq = arguments.getBoolean("isFromMiddleScan");
            this.xnFvJEz = arguments.getBoolean("isShowInvoke");
            this.cOkM2 = arguments.getBoolean("is_from_H5");
            this.sRtu3PUY = arguments.getInt("scannerType");
            BaseScanViewModel baseScanViewModel = this.fdmP9GD;
            if (baseScanViewModel != null) {
                baseScanViewModel.hOufK(arguments.getString("qrCodeId"));
            }
            this.bBHqyf = arguments.getBoolean("scan_only");
            this.zigsCJW = arguments.getBoolean("imei_validate");
        }
        xpah1X((PaySendWalletViewModel) BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(PaySendWalletViewModel.class), new RFQ3AA8(this), new LNd998w(null, this), new N1vNRFSd(this)).getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        QrData.UiMode uiModeGA0EO;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.vzUOf = false;
        ScanViewDelegate scanViewDelegateAXYSYCVY = qCGxj().aXYSYCVY(inflater);
        this.pz7TsV = scanViewDelegateAXYSYCVY;
        if (scanViewDelegateAXYSYCVY != null && (uiModeGA0EO = scanViewDelegateAXYSYCVY.gA0EO()) != null) {
            QrScanSessionLogger.getInstance().setUiMode(uiModeGA0EO);
        }
        bnJzqfq().rjljd6i();
        return scanViewDelegateAXYSYCVY.bsO5Vo();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        egPsQi().eLbhX59K(this.unpHX, this.tEbMphw);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        egPsQi().zDWsfFRp();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E("FastScanFragmentV2_onResume");
        egPsQi().aXYSYCVY();
        super.onResume();
        egPsQi().eszJ2B0a();
        traceOsx7Pl0E.stop();
    }

    @Override // net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        egPsQi().ivfTYNl();
        super.onStart();
    }

    @Override // net.one97.paytm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.c7YX1WU9 = Long.valueOf(System.currentTimeMillis());
        super.onStop();
        egPsQi().osx7Pl0E(this.kEFka3, this.nhkrxQ, this.qIFPdAS, this.utI2b6);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        qCGxj().eLbhX59K(view);
        hTBFqFPh().n84TFkA9();
        hTBFqFPh().eTQUrp();
        rTaR0();
        r3XKhbvb().eLbhX59K();
        jG3Kcwxd = true;
        bnJzqfq().dUI84();
    }

    @Override // net.one97.paytm.scanner.listener.GalleryOpenListener
    public void openGallery() {
        ot8ywK();
    }

    public final void ot8ywK() {
        try {
            by9d0b1.AAnYcst aAnYcst = this.hPPIn;
            if (aAnYcst != null) {
                aAnYcst.aXYSYCVY("image/*");
            }
        } catch (Throwable th2) {
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    public final boolean pI1P8L2() {
        return this.vskcqLTQ;
    }

    public final void pjQhqb(ScanViewDelegate scanViewDelegate) {
        this.pz7TsV = scanViewDelegate;
    }

    public final net.one97.paytm.scanner.fastscan.delegates.UjGBKKw qCGxj() {
        return (net.one97.paytm.scanner.fastscan.delegates.UjGBKKw) this.iKLSkMU1.getValue();
    }

    public final void qYChtxHu(int i10, int i11) {
        ujRx4Hw0().rjljd6i(i10, i11);
    }

    public final boolean qxaeMne0() {
        return this.xnFvJEz;
    }

    public final net.one97.paytm.scanner.fastscan.delegates.NUIvmoc r3XKhbvb() {
        return (net.one97.paytm.scanner.fastscan.delegates.NUIvmoc) this.qfNLGfG.getValue();
    }

    public final void rDW7xvU() {
        if (this.vzUOf) {
            return;
        }
        this.vzUOf = true;
        this.kEFka3.postDelayed(this.qIFPdAS, 7000L);
    }

    public final void rTaR0() {
        this.hPPIn = registerForActivityResult(new XbU7b(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.scanner.fastscan.LNd998w
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                AXWzg4r.vxViW(this.eszJ2B0a, (Uri) obj);
            }
        });
    }

    public final void rqdlQdup(int i10) {
        hTBFqFPh().ceTXybVl(i10, new Function0() { // from class: net.one97.paytm.scanner.fastscan.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.i73tA(this.njNibPNp);
            }
        });
    }

    public final void s6YWl() {
        ujRx4Hw0().eLbhX59K();
    }

    @Override // net.one97.paytm.base.BaseFragment
    public void tGEOvI2(String permission, Runnable runnable) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (kNsovV().ivfTYNl(permission, runnable)) {
            return;
        }
        super.tGEOvI2(permission, runnable);
    }

    public final void tfU2Um2C(boolean z10) {
        this.egwiL = z10;
    }

    public final void uIJsixdt() {
        hTBFqFPh().sVizei(gPR8wSDL().getSlideDownAnimationTime());
    }

    public final void uQYm2Wum() {
        hTBFqFPh().wtGiK9b();
    }

    public final net.one97.paytm.scanner.fastscan.delegates.AAnYcst ujRx4Hw0() {
        return (net.one97.paytm.scanner.fastscan.delegates.AAnYcst) this.tsE7SX.getValue();
    }

    public final void uwVTjyq(String payeeNumber, String str) {
        Intrinsics.checkNotNullParameter(payeeNumber, "payeeNumber");
        bbm3Ae8Q().aXYSYCVY(payeeNumber, str);
    }

    public final void veWbWp() {
        this.egwiL = true;
    }

    public final void vxfwH(boolean z10) {
        this.vskcqLTQ = z10;
    }

    public final Dialog xUx1Ru() {
        Dialog dialog = this.ca3iT;
        if (dialog != null) {
            return dialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mProgressDialog");
        return null;
    }

    public final void xpah1X(PaySendWalletViewModel paySendWalletViewModel) {
        Intrinsics.checkNotNullParameter(paySendWalletViewModel, "<set-?>");
        this.jac3rpKK = paySendWalletViewModel;
    }

    public final void yCg4C59z(boolean z10) {
        ujRx4Hw0().qLLw0g(z10);
    }

    public final void ydWkWRd() {
        hYBrF();
    }

    public abstract void yhHcx();

    public final int yuVF0a() {
        return this.lw3QOa;
    }

    public final BaseScanViewModel yx4qN1St() {
        return this.fdmP9GD;
    }

    public void zDOLcbc() {
        this.tEbMphw = true;
    }

    public final ScanViewDelegate zLvhw() {
        return this.pz7TsV;
    }

    public final boolean zYX19F2d() {
        return ScanConfigStore.INSTANCE.getShowMyQrOnScanner() && p497q7.Lx1jI.ywA25jds(requireContext());
    }

    public final Long zqnm7T() {
        return this.c7YX1WU9;
    }

    public AXWzg4r() {
        this.sRtu3PUY = 4;
        this.lw3QOa = 1;
        this.qLTwSRg = true;
        this.kEFka3 = new Handler(Looper.getMainLooper());
        this.nhkrxQ = new Handler(Looper.getMainLooper());
        this.gzG2nSGx = System.currentTimeMillis();
        this.lxTJQA = true;
        this.tsE7SX = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.iQdQxA(this.njNibPNp);
            }
        });
        this.rNBr2J6 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.pkC1aPfm(this.njNibPNp);
            }
        });
        this.gWHlGdCk = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.zYSqZs0r(this.njNibPNp);
            }
        });
        this.mmRtg = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.xpUQKT(this.njNibPNp);
            }
        });
        this.iAc5tE = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.ilErYR(this.njNibPNp);
            }
        });
        this.jjhZYMmG = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.waq9tYt(this.njNibPNp);
            }
        });
        this.xDFeab8G = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.mr1fTNK(this.njNibPNp);
            }
        });
        this.kTQyJgB = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.aI4k8(this.njNibPNp);
            }
        });
        this.qfNLGfG = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.ybuvckV(this.njNibPNp);
            }
        });
        this.iKLSkMU1 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.xDJjduz(this.njNibPNp);
            }
        });
        this.pl7gz = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.m4NIP(this.njNibPNp);
            }
        });
        this.dUMDR3 = aIDER().q1ORKN();
        this.utI2b6 = aIDER().zPJpxWz();
        this.qIFPdAS = new Runnable() { // from class: net.one97.paytm.scanner.fastscan.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.wfoNLtWI(this.njNibPNp);
            }
        };
    }
}
