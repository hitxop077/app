package net.one97.paytm.scanner.fastscan.delegates;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DfHk7;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.fastscan.scannerx.ScanAnimationView;
import net.one97.paytm.scanner.fastscan.view.CameraPreviewView;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel;
import net.one97.paytm.scanner.utils.LayoutTouchListener;
import net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.scannpay.databinding.PermissionLayoutBinding;
import net.one97.storefront.common.StoreFrontGAHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ItX6BnZf {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ActionMode.Callback {
        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Animation.AnimationListener {
        public final /* synthetic */ FragmentActivity njNibPNp;

        public GU39Hcg(FragmentActivity fragmentActivity) {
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
    public static final class LNd998w extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItX6BnZf.this.new LNd998w(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x007f A[PHI: r1
  0x007f: PHI (r1v3 net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel) = 
  (r1v2 net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel)
  (r1v7 net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel)
 binds: [B:23:0x007c, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:28:0x008a A[PHI: r1
  0x008a: PHI (r1v4 net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel) = 
  (r1v3 net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel)
  (r1v9 net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel)
 binds: [B:26:0x0087, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x0095  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ScannerGrowthModel scannerGrowthModel;
            PaySendWalletViewModel paySendWalletViewModelGPR8wSDL;
            ScannerGrowthModel scannerGrowthModel2;
            ScanViewDelegate scanViewDelegateZLvhw;
            ImageView imageViewZPJpxWz;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DfHk7.eszJ2B0a(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 == 2) {
                    ResultKt.throwOnFailure(obj);
                    scannerGrowthModel = (ScannerGrowthModel) obj;
                    paySendWalletViewModelGPR8wSDL = ItX6BnZf.this.eszJ2B0a.gPR8wSDL();
                    this.L$0 = scannerGrowthModel;
                    this.label = 3;
                    if (paySendWalletViewModelGPR8wSDL.ueK9oLv(this) != coroutine_suspended) {
                        this.L$0 = scannerGrowthModel;
                        this.label = 4;
                        if (DfHk7.eszJ2B0a(this) != coroutine_suspended) {
                            this.L$0 = scannerGrowthModel;
                            this.label = 5;
                            if (p195gb.W7Cnq5.ivfTYNl(this) != coroutine_suspended) {
                                scannerGrowthModel2 = scannerGrowthModel;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i10 == 3) {
                    scannerGrowthModel = (ScannerGrowthModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = scannerGrowthModel;
                    this.label = 4;
                    if (DfHk7.eszJ2B0a(this) != coroutine_suspended) {
                        this.L$0 = scannerGrowthModel;
                        this.label = 5;
                        if (p195gb.W7Cnq5.ivfTYNl(this) != coroutine_suspended) {
                            scannerGrowthModel2 = scannerGrowthModel;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i10 == 4) {
                    scannerGrowthModel = (ScannerGrowthModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = scannerGrowthModel;
                    this.label = 5;
                    if (p195gb.W7Cnq5.ivfTYNl(this) != coroutine_suspended) {
                        scannerGrowthModel2 = scannerGrowthModel;
                    }
                    return coroutine_suspended;
                }
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                scannerGrowthModel2 = (ScannerGrowthModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            scanViewDelegateZLvhw = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw != null || (imageViewZPJpxWz = scanViewDelegateZLvhw.zPJpxWz()) == null) {
                return Unit.INSTANCE;
            }
            ItX6BnZf.this.ydGaB1bU(imageViewZPJpxWz, scannerGrowthModel2);
            return Unit.INSTANCE;
            kotlinx.coroutines.flow.HicDZW hicDZWEImdmIyv = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(ItX6BnZf.this.eszJ2B0a.gPR8wSDL().getGrowthWidgetUiState());
            this.label = 2;
            obj = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZWEImdmIyv, this);
            if (obj != coroutine_suspended) {
                scannerGrowthModel = (ScannerGrowthModel) obj;
                paySendWalletViewModelGPR8wSDL = ItX6BnZf.this.eszJ2B0a.gPR8wSDL();
                this.L$0 = scannerGrowthModel;
                this.label = 3;
                if (paySendWalletViewModelGPR8wSDL.ueK9oLv(this) != coroutine_suspended) {
                    this.L$0 = scannerGrowthModel;
                    this.label = 4;
                    if (DfHk7.eszJ2B0a(this) != coroutine_suspended) {
                        this.L$0 = scannerGrowthModel;
                        this.label = 5;
                        if (p195gb.W7Cnq5.ivfTYNl(this) != coroutine_suspended) {
                            scannerGrowthModel2 = scannerGrowthModel;
                            scanViewDelegateZLvhw = ItX6BnZf.this.eszJ2B0a.zLvhw();
                            if (scanViewDelegateZLvhw != null) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItX6BnZf.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!com.paytm.utility.permission.VVpVRy.eLbhX59K(ItX6BnZf.this.eszJ2B0a.requireContext(), "android.permission.CAMERA")) {
                ItX6BnZf.this.eszJ2B0a.gPR8wSDL().jcL6PiUV();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function1 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ItX6BnZf.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = ItX6BnZf.this.eszJ2B0a.getString(R.string.tb_flash_off);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((N1vNRFSd) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(ItX6BnZf itX6BnZf, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    net.one97.paytm.scanner.fastscan.AXWzg4r.MY3jR mY3jR = net.one97.paytm.scanner.fastscan.AXWzg4r.rIHX3;
                    this.label = 1;
                    if (mY3jR.eszJ2B0a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                FragmentActivity activity = this.this$0.eszJ2B0a.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GU39Hcg(ItX6BnZf itX6BnZf, Continuation<? super GU39Hcg> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new GU39Hcg(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.cross_button);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((GU39Hcg) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HicDZW(ItX6BnZf itX6BnZf, Continuation<? super HicDZW> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new HicDZW(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.to_scan_search_hint);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((HicDZW) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JQAVH(ItX6BnZf itX6BnZf, Continuation<? super JQAVH> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new JQAVH(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.tb_flash_on);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((JQAVH) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(ItX6BnZf itX6BnZf, Continuation<? super LNd998w> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new LNd998w(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.scan_from_gallery_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((LNd998w) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Lx1jI(ItX6BnZf itX6BnZf, Continuation<? super Lx1jI> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new Lx1jI(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.scan_my_qr_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((Lx1jI) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ItX6BnZf itX6BnZf, Continuation<? super MY3jR> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.scan_my_qr_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(ItX6BnZf itX6BnZf, Continuation<? super N1vNRFSd> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new N1vNRFSd(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.close);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((N1vNRFSd) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.delegates.ItX6BnZf$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1970RFQ3AA8 extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1970RFQ3AA8(ItX6BnZf itX6BnZf, Continuation<? super C1970RFQ3AA8> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C1970RFQ3AA8(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.scanner_page_search_hint);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((C1970RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W7Cnq5(ItX6BnZf itX6BnZf, Continuation<? super W7Cnq5> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new W7Cnq5(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.phonebook);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((W7Cnq5) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(ItX6BnZf itX6BnZf, Continuation<? super XbU7b> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new XbU7b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.scan_from_gallery);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((XbU7b) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = ItX6BnZf.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.QLaNltKD qLaNltKD;
            LinearLayoutCompat linearLayoutCompatUYRSwDm;
            TextView textViewETQUrp;
            ImageView imageViewQ1ORKN;
            ViewGroup viewGroupRtsRj;
            ImageView imageViewQLLw0g;
            ImageView imageViewJAM6dcNA;
            LinearLayoutCompat linearLayoutCompatUTIfLNK0;
            ImageView imageViewQLLw0g2;
            TextView textViewMK94T;
            TextView textViewRjljd6i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD2 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                this.L$0 = qLaNltKD2;
                this.label = 1;
                if (DfHk7.eszJ2B0a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                qLaNltKD = qLaNltKD2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlinx.coroutines.QLaNltKD qLaNltKD3 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                qLaNltKD = qLaNltKD3;
            }
            ScanViewDelegate scanViewDelegateZLvhw = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw != null) {
                scanViewDelegateZLvhw.ydGaB1bU(ItX6BnZf.this.eszJ2B0a);
            }
            ScanViewDelegate scanViewDelegateZLvhw2 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw2 != null && (textViewRjljd6i = scanViewDelegateZLvhw2.rjljd6i()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.aXYSYCVY(textViewRjljd6i, new C1970RFQ3AA8(ItX6BnZf.this, null));
            }
            ScanViewDelegate scanViewDelegateZLvhw3 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw3 != null && (textViewMK94T = scanViewDelegateZLvhw3.mK94T()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.aXYSYCVY(textViewMK94T, new LNd998w(ItX6BnZf.this, null));
            }
            ScanViewDelegate scanViewDelegateZLvhw4 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw4 != null && (imageViewQLLw0g2 = scanViewDelegateZLvhw4.qLLw0g()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(imageViewQLLw0g2, new N1vNRFSd(ItX6BnZf.this, null));
            }
            ScanViewDelegate scanViewDelegateZLvhw5 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw5 != null && (linearLayoutCompatUTIfLNK0 = scanViewDelegateZLvhw5.uTIfLNK0()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(linearLayoutCompatUTIfLNK0, new XbU7b(ItX6BnZf.this, null));
            }
            ScanViewDelegate scanViewDelegateZLvhw6 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw6 != null && (imageViewJAM6dcNA = scanViewDelegateZLvhw6.jAM6dcNA()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(imageViewJAM6dcNA, new W7Cnq5(ItX6BnZf.this, null));
            }
            ScanViewDelegate scanViewDelegateZLvhw7 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw7 != null && (imageViewQLLw0g = scanViewDelegateZLvhw7.qLLw0g()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(imageViewQLLw0g, new GU39Hcg(ItX6BnZf.this, null));
            }
            ScanViewDelegate scanViewDelegateZLvhw8 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw8 != null && (viewGroupRtsRj = scanViewDelegateZLvhw8.rtsRj()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(viewGroupRtsRj, new HicDZW(ItX6BnZf.this, null));
            }
            ScanViewDelegate scanViewDelegateZLvhw9 = ItX6BnZf.this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw9 != null && (imageViewQ1ORKN = scanViewDelegateZLvhw9.q1ORKN()) != null) {
                net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(imageViewQ1ORKN, new JQAVH(ItX6BnZf.this, null));
            }
            if (ItX6BnZf.this.eszJ2B0a.zYX19F2d()) {
                ScanViewDelegate scanViewDelegateZLvhw10 = ItX6BnZf.this.eszJ2B0a.zLvhw();
                if (scanViewDelegateZLvhw10 != null && (textViewETQUrp = scanViewDelegateZLvhw10.eTQUrp()) != null) {
                    net.one97.paytm.scanner.utils.PGzD6265.aXYSYCVY(textViewETQUrp, new Lx1jI(ItX6BnZf.this, null));
                }
                ScanViewDelegate scanViewDelegateZLvhw11 = ItX6BnZf.this.eszJ2B0a.zLvhw();
                if (scanViewDelegateZLvhw11 != null && (linearLayoutCompatUYRSwDm = scanViewDelegateZLvhw11.uYRSwDm()) != null) {
                    net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(linearLayoutCompatUYRSwDm, new MY3jR(ItX6BnZf.this, null));
                }
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AAnYcst(ItX6BnZf.this, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(ItX6BnZf itX6BnZf, Continuation<? super AAnYcst> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.camera_permission_seek_description);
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
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(ItX6BnZf itX6BnZf, Continuation<? super LNd998w> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new LNd998w(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.cross_button);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((LNd998w) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ItX6BnZf itX6BnZf, Continuation<? super MY3jR> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.enable_camera_access);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ ItX6BnZf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(ItX6BnZf itX6BnZf, Continuation<? super RFQ3AA8> continuation) {
                super(1, continuation);
                this.this$0 = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = this.this$0.eszJ2B0a.getString(R.string.enable_camera_access);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItX6BnZf.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PermissionLayoutBinding permissionLayoutBindingMTWLV;
            ItX6BnZf itX6BnZf;
            ImageView imageView;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ScanViewDelegate scanViewDelegateZLvhw = ItX6BnZf.this.eszJ2B0a.zLvhw();
                if (scanViewDelegateZLvhw != null && (permissionLayoutBindingMTWLV = scanViewDelegateZLvhw.mTWLV()) != null) {
                    ItX6BnZf itX6BnZf2 = ItX6BnZf.this;
                    PaytmTextView cameraAccess = permissionLayoutBindingMTWLV.cameraAccess;
                    Intrinsics.checkNotNullExpressionValue(cameraAccess, "cameraAccess");
                    net.one97.paytm.scanner.utils.PGzD6265.aXYSYCVY(cameraAccess, new MY3jR(itX6BnZf2, null));
                    PaytmTextView empty = permissionLayoutBindingMTWLV.empty;
                    Intrinsics.checkNotNullExpressionValue(empty, "empty");
                    net.one97.paytm.scanner.utils.PGzD6265.aXYSYCVY(empty, new AAnYcst(itX6BnZf2, null));
                    PaytmButton captureEnableCameraButton = permissionLayoutBindingMTWLV.captureEnableCameraButton;
                    Intrinsics.checkNotNullExpressionValue(captureEnableCameraButton, "captureEnableCameraButton");
                    net.one97.paytm.scanner.utils.PGzD6265.aXYSYCVY(captureEnableCameraButton, new RFQ3AA8(itX6BnZf2, null));
                    AppCompatImageView lytCameraPermissionClose = permissionLayoutBindingMTWLV.lytCameraPermissionClose;
                    Intrinsics.checkNotNullExpressionValue(lytCameraPermissionClose, "lytCameraPermissionClose");
                    net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(lytCameraPermissionClose, new LNd998w(itX6BnZf2, null));
                    AppCompatImageView ivNpGrowthWidget = permissionLayoutBindingMTWLV.ivNpGrowthWidget;
                    Intrinsics.checkNotNullExpressionValue(ivNpGrowthWidget, "ivNpGrowthWidget");
                    kotlinx.coroutines.flow.HicDZW hicDZWEImdmIyv = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(itX6BnZf2.eszJ2B0a.gPR8wSDL().getGrowthWidgetUiState());
                    this.L$0 = ivNpGrowthWidget;
                    this.L$1 = itX6BnZf2;
                    this.label = 1;
                    Object objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZWEImdmIyv, this);
                    if (objMK94T == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    itX6BnZf = itX6BnZf2;
                    imageView = ivNpGrowthWidget;
                    obj = objMK94T;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            itX6BnZf = (ItX6BnZf) this.L$1;
            imageView = (ImageView) this.L$0;
            ResultKt.throwOnFailure(obj);
            itX6BnZf.ydGaB1bU(imageView, (ScannerGrowthModel) obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ItX6BnZf(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public static final void aNB31q(ScannerGrowthModel scannerGrowthModel, ItX6BnZf itX6BnZf, View view) {
        String deeplink = scannerGrowthModel.getDeeplink();
        if (deeplink == null || deeplink.length() == 0) {
            return;
        }
        p454op.AAnYcst.zDWsfFRp().handleDeepLink(itX6BnZf.eszJ2B0a.getContext(), scannerGrowthModel.getDeeplink(), new Bundle());
        itX6BnZf.eszJ2B0a.gPR8wSDL().mtvoSHYx();
        StoreFrontGAHandler gaHandler = scannerGrowthModel.getGaHandler();
        if (gaHandler != null) {
            gaHandler.onItemClick(scannerGrowthModel.getSfItem(), 0);
        }
    }

    public static final void bsO5Vo(ItX6BnZf itX6BnZf, View view) {
        androidx.activity.EY5bX onBackPressedDispatcher;
        FragmentActivity activity = itX6BnZf.eszJ2B0a.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.q1ORKN();
    }

    public static final void c1pvtY(ItX6BnZf itX6BnZf, View view) {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.oZ7qYn();
        itX6BnZf.eszJ2B0a.odQfI1();
    }

    public static final boolean eImdmIyv(ItX6BnZf itX6BnZf, View view) {
        itX6BnZf.eszJ2B0a.odQfI1();
        return false;
    }

    public static final void egsKh(Function0 function0, View view) {
        function0.invoke();
    }

    public static final void mK94T(ItX6BnZf itX6BnZf) {
        itX6BnZf.eszJ2B0a.odQfI1();
    }

    public static final void mTWLV(ItX6BnZf itX6BnZf, View view) {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.uTIfLNK0();
        p454op.AAnYcst.zDWsfFRp().handleDeepLink(itX6BnZf.eszJ2B0a.requireContext(), ScanConfigStore.INSTANCE.getMyQrRedirectDeeplink(), new Bundle());
    }

    public static final void myMyVU(Function0 function0, ItX6BnZf itX6BnZf, View view) {
        function0.invoke();
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.dUI84(Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, "enable camera button clicked", "android.permission.CAMERA", "camera permission to be taken", itX6BnZf.eszJ2B0a.catQJwg(), "Fast Scan Fragment V2", "WALLET");
    }

    public static final Unit sMxPLer(ItX6BnZf itX6BnZf) {
        itX6BnZf.eszJ2B0a.mJ8rD82V();
        return Unit.INSTANCE;
    }

    public static final void sgXstV(ItX6BnZf itX6BnZf, View view) {
        FragmentActivity activity = itX6BnZf.eszJ2B0a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void z3luKc(Function0 function0, View view) {
        function0.invoke();
    }

    public final void ceTXybVl(int i10, Function0 setPermissionClickListeners) {
        PermissionLayoutBinding permissionLayoutBindingMTWLV;
        PermissionLayoutBinding permissionLayoutBindingMTWLV2;
        ConstraintLayout root;
        CameraPreviewView cameraPreviewViewOZ7qYn;
        Intrinsics.checkNotNullParameter(setPermissionClickListeners, "setPermissionClickListeners");
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (cameraPreviewViewOZ7qYn = scanViewDelegateZLvhw.oZ7qYn()) != null) {
            cameraPreviewViewOZ7qYn.setVisibility(i10 == 8 ? 0 : 8);
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 != null && (permissionLayoutBindingMTWLV2 = scanViewDelegateZLvhw2.mTWLV()) != null && (root = permissionLayoutBindingMTWLV2.getRoot()) != null) {
            root.setVisibility(i10);
        }
        setPermissionClickListeners.invoke();
        ScanViewDelegate scanViewDelegateZLvhw3 = this.eszJ2B0a.zLvhw();
        if (((scanViewDelegateZLvhw3 == null || (permissionLayoutBindingMTWLV = scanViewDelegateZLvhw3.mTWLV()) == null) ? null : permissionLayoutBindingMTWLV.getRoot()) != null) {
            d3penA();
        }
    }

    public final void d3penA() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.eszJ2B0a.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new XbU7b(null), 3, null);
    }

    public final void eTQUrp() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.eszJ2B0a.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
        if (ScanConfigStore.INSTANCE.isGrowthWidgetEnabled()) {
            nyeBEo();
        }
    }

    public final void f4bPf(final Function0 requestCameraPermission) {
        PermissionLayoutBinding permissionLayoutBindingMTWLV;
        Intrinsics.checkNotNullParameter(requestCameraPermission, "requestCameraPermission");
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw == null || (permissionLayoutBindingMTWLV = scanViewDelegateZLvhw.mTWLV()) == null) {
            return;
        }
        permissionLayoutBindingMTWLV.captureEnableCameraButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.AliKj1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItX6BnZf.myMyVU(requestCameraPermission, this, view);
            }
        });
        permissionLayoutBindingMTWLV.lytCameraPermissionClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItX6BnZf.sgXstV(this.njNibPNp, view);
            }
        });
    }

    public final void fIz14cTt(Function0 getOrCreateDialog) {
        Intrinsics.checkNotNullParameter(getOrCreateDialog, "getOrCreateDialog");
        try {
            Dialog dialog = (Dialog) getOrCreateDialog.invoke();
            if (dialog.isShowing()) {
                return;
            }
            dialog.show();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    public final void fk0tr(final Function0 scanFromGallery) {
        LinearLayoutCompat linearLayoutCompatUTIfLNK0;
        TextView textViewMK94T;
        Intrinsics.checkNotNullParameter(scanFromGallery, "scanFromGallery");
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (textViewMK94T = scanViewDelegateZLvhw.mK94T()) != null) {
            textViewMK94T.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.RkdvoZ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.z3luKc(scanFromGallery, view);
                }
            });
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 == null || (linearLayoutCompatUTIfLNK0 = scanViewDelegateZLvhw2.uTIfLNK0()) == null) {
            return;
        }
        linearLayoutCompatUTIfLNK0.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.IMpOqqn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItX6BnZf.egsKh(scanFromGallery, view);
            }
        });
    }

    public final void gA0EO() {
        View viewSMxPLer;
        ViewGroup viewGroupBsO5Vo;
        View viewDUI84;
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (viewDUI84 = scanViewDelegateZLvhw.dUI84()) != null) {
            viewDUI84.setVisibility(8);
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 != null && (viewGroupBsO5Vo = scanViewDelegateZLvhw2.bsO5Vo()) != null) {
            viewGroupBsO5Vo.setBackgroundColor(0);
        }
        ScanViewDelegate scanViewDelegateZLvhw3 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw3 == null || (viewSMxPLer = scanViewDelegateZLvhw3.sMxPLer()) == null) {
            return;
        }
        viewSMxPLer.setVisibility(0);
    }

    public final void jAM6dcNA() {
        LottieAnimationView lottieAnimationViewJMuFaJ;
        if (this.eszJ2B0a.getView() == null || (lottieAnimationViewJMuFaJ = this.eszJ2B0a.jMuFaJ()) == null) {
            return;
        }
        this.eszJ2B0a.k1LND7E1(lottieAnimationViewJMuFaJ);
    }

    public final void jdF33N() {
        TextView textViewEImdmIyv;
        ScanAnimationView scanAnimationViewYxejkub;
        ImageView imageViewQ1ORKN;
        ImageView imageViewQ1ORKN2;
        ScanAnimationView scanAnimationViewYxejkub2;
        ScanViewDelegate scanViewDelegateZLvhw;
        View viewSMxPLer;
        Context context = this.eszJ2B0a.getContext();
        if (context != null && (scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw()) != null && (viewSMxPLer = scanViewDelegateZLvhw.sMxPLer()) != null) {
            viewSMxPLer.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.scan_blue_rect));
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 != null && (scanAnimationViewYxejkub2 = scanViewDelegateZLvhw2.yxejkub()) != null) {
            scanAnimationViewYxejkub2.setAnimationColor(this.eszJ2B0a.getResources().getColor(R.color.scan_animation_color));
        }
        ScanViewDelegate scanViewDelegateZLvhw3 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw3 != null && (imageViewQ1ORKN2 = scanViewDelegateZLvhw3.q1ORKN()) != null) {
            imageViewQ1ORKN2.setImageResource(R.drawable.ic_flashlight_off);
        }
        ScanViewDelegate scanViewDelegateZLvhw4 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw4 != null && (imageViewQ1ORKN = scanViewDelegateZLvhw4.q1ORKN()) != null) {
            net.one97.paytm.scanner.utils.PGzD6265.eszJ2B0a(imageViewQ1ORKN, new N1vNRFSd(null));
        }
        ScanViewDelegate scanViewDelegateZLvhw5 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw5 != null && (scanAnimationViewYxejkub = scanViewDelegateZLvhw5.yxejkub()) != null) {
            scanAnimationViewYxejkub.oZ7qYn();
        }
        ScanViewDelegate scanViewDelegateZLvhw6 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw6 != null && (textViewEImdmIyv = scanViewDelegateZLvhw6.eImdmIyv()) != null) {
            textViewEImdmIyv.setVisibility(8);
        }
        ScanViewDelegate scanViewDelegateZLvhw7 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw7 != null) {
            scanViewDelegateZLvhw7.fIz14cTt();
        }
    }

    public final void n84TFkA9() {
        ImageView imageViewQLLw0g;
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null && !baseScanViewModelYx4qN1St.lLajV96G()) {
            this.eszJ2B0a.ujRx4Hw0().dUI84(false);
            BaseScanViewModel baseScanViewModelYx4qN1St2 = this.eszJ2B0a.yx4qN1St();
            if (baseScanViewModelYx4qN1St2 != null) {
                baseScanViewModelYx4qN1St2.resetScanner();
            }
        }
        Context context = this.eszJ2B0a.getContext();
        if (context != null) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.CAMERA") == -1) {
                this.eszJ2B0a.ujRx4Hw0().dUI84(true);
            } else {
                this.eszJ2B0a.rqdlQdup(8);
            }
        }
        this.eszJ2B0a.ujRx4Hw0().zDWsfFRp();
        gA0EO();
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (imageViewQLLw0g = scanViewDelegateZLvhw.qLLw0g()) != null) {
            imageViewQLLw0g.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.bsO5Vo(this.njNibPNp, view);
                }
            });
        }
        yxejkub();
        net.one97.paytm.scanner.fastscan.AXWzg4r aXWzg4r = this.eszJ2B0a;
        aXWzg4r.yCg4C59z(true ^ aXWzg4r.k3ZBqHt3());
        fk0tr(new Function0() { // from class: net.one97.paytm.scanner.fastscan.delegates.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItX6BnZf.sMxPLer(this.njNibPNp);
            }
        });
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this.eszJ2B0a), Q5YIo.aXYSYCVY(), null, new MY3jR(null), 2, null);
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 != null) {
            TextView textViewRjljd6i = scanViewDelegateZLvhw2.rjljd6i();
            if (textViewRjljd6i != null) {
                textViewRjljd6i.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.Jg4Z0Io9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ItX6BnZf.c1pvtY(this.njNibPNp, view);
                    }
                });
            }
            TextView textViewRjljd6i2 = scanViewDelegateZLvhw2.rjljd6i();
            if (textViewRjljd6i2 != null) {
                textViewRjljd6i2.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.XR9Xco
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return ItX6BnZf.eImdmIyv(this.njNibPNp, view);
                    }
                });
            }
            TextView textViewRjljd6i3 = scanViewDelegateZLvhw2.rjljd6i();
            if (textViewRjljd6i3 != null) {
                textViewRjljd6i3.setCustomSelectionActionModeCallback(new AAnYcst());
            }
            ImageView imageViewJAM6dcNA = scanViewDelegateZLvhw2.jAM6dcNA();
            if (imageViewJAM6dcNA != null) {
                imageViewJAM6dcNA.setOnClickListener(this.eszJ2B0a);
            }
            View viewC1pvtY = scanViewDelegateZLvhw2.c1pvtY();
            if (viewC1pvtY != null) {
                LayoutTouchListener layoutTouchListener = new LayoutTouchListener();
                layoutTouchListener.ivfTYNl(new LayoutTouchListener.OnSwipeListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.H8UuVVi
                    @Override // net.one97.paytm.scanner.utils.LayoutTouchListener.OnSwipeListener
                    public final void onSwipeUp() {
                        ItX6BnZf.mK94T(this.eszJ2B0a);
                    }
                });
                viewC1pvtY.setOnTouchListener(layoutTouchListener);
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context contextRequireContext = this.eszJ2B0a.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(contextRequireContext);
            BaseScanViewModel baseScanViewModelYx4qN1St3 = this.eszJ2B0a.yx4qN1St();
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, baseScanViewModelYx4qN1St3 != null ? baseScanViewModelYx4qN1St3.p5ixf7A() : null, null, 2, null).zPJpxWz(Integer.valueOf(Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0() ? R.drawable.ultra_powered_by_upi : R.drawable.powered_by_upi)), scanViewDelegateZLvhw2.rJCQt16(), null, 2, null);
        }
    }

    public final void nyeBEo() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.eszJ2B0a.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new LNd998w(null), 3, null);
    }

    public final void oyaOvpOs(Function0 setPermissionClickListeners) {
        Intrinsics.checkNotNullParameter(setPermissionClickListeners, "setPermissionClickListeners");
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null) {
            scanViewDelegateZLvhw.egsKh();
        }
        ceTXybVl(0, setPermissionClickListeners);
    }

    public final void rJCQt16(Function0 stopCameraAndScanning, Function0 startBackPressAnimation) {
        View viewSMxPLer;
        ViewGroup viewGroupBsO5Vo;
        View viewDUI84;
        Intrinsics.checkNotNullParameter(stopCameraAndScanning, "stopCameraAndScanning");
        Intrinsics.checkNotNullParameter(startBackPressAnimation, "startBackPressAnimation");
        this.eszJ2B0a.getClass();
        try {
            stopCameraAndScanning.invoke();
        } catch (Exception unused) {
        }
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (viewDUI84 = scanViewDelegateZLvhw.dUI84()) != null) {
            viewDUI84.setVisibility(0);
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 != null && (viewGroupBsO5Vo = scanViewDelegateZLvhw2.bsO5Vo()) != null) {
            viewGroupBsO5Vo.setBackgroundColor(p497q7.SFMiYa.QR_KEY_BLACK);
        }
        this.eszJ2B0a.getClass();
        this.eszJ2B0a.getClass();
        try {
            if (!this.eszJ2B0a.requireActivity().isFinishing() && !this.eszJ2B0a.requireActivity().isDestroyed()) {
                this.eszJ2B0a.getClass();
                ScanViewDelegate scanViewDelegateZLvhw3 = this.eszJ2B0a.zLvhw();
                if (scanViewDelegateZLvhw3 != null) {
                    scanViewDelegateZLvhw3.fIz14cTt();
                }
                ScanViewDelegate scanViewDelegateZLvhw4 = this.eszJ2B0a.zLvhw();
                if (scanViewDelegateZLvhw4 != null && (viewSMxPLer = scanViewDelegateZLvhw4.sMxPLer()) != null) {
                    viewSMxPLer.setVisibility(4);
                }
                startBackPressAnimation.invoke();
            }
        } catch (Exception unused2) {
        }
        this.eszJ2B0a.getClass();
    }

    public final void rtsRj(Function0 getDialog) {
        Intrinsics.checkNotNullParameter(getDialog, "getDialog");
        try {
            Dialog dialog = (Dialog) getDialog.invoke();
            if (dialog != null) {
                if (!dialog.isShowing()) {
                    dialog = null;
                }
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    public final void sVizei(long j10) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = this.eszJ2B0a.getActivity();
        if (activity != null) {
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, displayMetrics.heightPixels);
            translateAnimation.setDuration(j10);
            translateAnimation.setFillAfter(true);
            translateAnimation.setAnimationListener(new GU39Hcg(activity));
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            activity.getWindow().getDecorView().findViewById(android.R.id.content).startAnimation(translateAnimation);
        }
    }

    public final Dialog uTIfLNK0() {
        Dialog dialogYxejkub = p454op.MY3jR.yxejkub(this.eszJ2B0a.getActivity());
        Intrinsics.checkNotNullExpressionValue(dialogYxejkub, "getWalletStyleProgressDialog(...)");
        return dialogYxejkub;
    }

    public final void uYRSwDm() {
        this.eszJ2B0a.odQfI1();
        try {
            p454op.HicDZW hicDZWAXYSYCVY = p454op.HicDZW.aXYSYCVY(this.eszJ2B0a.getActivity());
            hicDZWAXYSYCVY.qLLw0g(op.HicDZW.N1vNRFSd.CONATCT_SCREEN);
            hicDZWAXYSYCVY.dUI84(op.HicDZW.MY3jR.CONTACT_ICON_CLICKED);
            hicDZWAXYSYCVY.oZ7qYn(op.HicDZW.AAnYcst.WAlLET_SEND_MONEY);
            hicDZWAXYSYCVY.zDWsfFRp(this.eszJ2B0a.getActivity());
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.osx7Pl0E();
            net.one97.paytm.scanner.fastscan.AXWzg4r aXWzg4r = this.eszJ2B0a;
            aXWzg4r.dxmdhl6(Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, "scan_screen_contacts_clicked", "flow_through_pay_icon", "", aXWzg4r.catQJwg(), "home/pay-send/select-contacts");
        } catch (Exception unused) {
        }
    }

    public final void wtGiK9b() {
        Window window;
        View decorView;
        try {
            FragmentActivity activity = this.eszJ2B0a.getActivity();
            if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            decorView.performHapticFeedback(1, 2);
        } catch (Exception unused) {
        }
    }

    public final void ydGaB1bU(ImageView widgetView, final ScannerGrowthModel model) {
        Intrinsics.checkNotNullParameter(widgetView, "widgetView");
        Intrinsics.checkNotNullParameter(model, "model");
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context contextRequireContext = this.eszJ2B0a.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext), model.getBannerUrl(), null, 2, null).aXYSYCVY().asrpyB(false).e13FQ6(true).gbFHS2(null, new W7Cnq5(widgetView));
        this.eszJ2B0a.gPR8wSDL().xtQACAHT(model);
        widgetView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItX6BnZf.aNB31q(model, this, view);
            }
        });
    }

    public final void yxejkub() {
        LinearLayoutCompat linearLayoutCompatUYRSwDm;
        LinearLayoutCompat linearLayoutCompatUTIfLNK0;
        float f10;
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw == null || (linearLayoutCompatUYRSwDm = scanViewDelegateZLvhw.uYRSwDm()) == null) {
            return;
        }
        boolean zZYX19F2d = this.eszJ2B0a.zYX19F2d();
        if (zZYX19F2d) {
            ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw2 != null && (linearLayoutCompatUTIfLNK0 = scanViewDelegateZLvhw2.uTIfLNK0()) != null) {
                ViewGroup.LayoutParams layoutParams = linearLayoutCompatUTIfLNK0.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ScanViewDelegate scanViewDelegateZLvhw3 = this.eszJ2B0a.zLvhw();
                if (scanViewDelegateZLvhw3 != null) {
                    ScanViewDelegate.UIViewBinding uIViewBindingOsx7Pl0E = scanViewDelegateZLvhw3.osx7Pl0E();
                    if (uIViewBindingOsx7Pl0E instanceof ScanViewDelegate.UIViewBinding.MY3jR) {
                        ((ScanViewDelegate.UIViewBinding.MY3jR) uIViewBindingOsx7Pl0E).eszJ2B0a();
                        f10 = 0.5f;
                    } else {
                        if (!(uIViewBindingOsx7Pl0E instanceof ScanViewDelegate.UIViewBinding.AAnYcst)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ((ScanViewDelegate.UIViewBinding.AAnYcst) uIViewBindingOsx7Pl0E).eszJ2B0a();
                        f10 = 0.3f;
                    }
                    layoutParams2.egsKh = f10;
                }
                linearLayoutCompatUTIfLNK0.setLayoutParams(layoutParams2);
            }
            linearLayoutCompatUYRSwDm.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.PGzD6265
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ItX6BnZf.mTWLV(this.njNibPNp, view);
                }
            });
        }
        linearLayoutCompatUYRSwDm.setVisibility(zZYX19F2d ? 0 : 8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public W7Cnq5(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            this.eszJ2B0a.setImageBitmap(bitmap);
            ImageView imageView = this.eszJ2B0a;
            imageView.setAlpha(0.0f);
            ViewPropertyAnimator viewPropertyAnimatorAlpha = imageView.animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setDuration(200L);
            viewPropertyAnimatorAlpha.start();
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
