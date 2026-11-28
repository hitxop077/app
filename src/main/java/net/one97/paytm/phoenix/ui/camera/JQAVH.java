package net.one97.paytm.phoenix.ui.camera;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.activity.EY5bX;
import androidx.activity.ZKBAd;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.data.CameraRequestModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH extends p562sd.HicDZW {
    public Li.RFQ3AA8 gmzPK;
    public final Lazy njNibPNp;
    public final Lazy vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[K4.MY3jR.values().length];
            try {
                iArr[K4.MY3jR.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K4.MY3jR.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = JQAVH.this;
                this.label = 1;
                if (jqavh.oXxpXY(this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH eszJ2B0a() {
            JQAVH jqavh = new JQAVH(null);
            jqavh.setArguments(new Bundle());
            return jqavh;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ZKBAd {
        public N1vNRFSd() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            JQAVH.this.zECWbFJ().pYrsb();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JQAVH.this.oXxpXY(this);
        }
    }

    public /* synthetic */ JQAVH(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final Unit awwDYus(JQAVH jqavh, M4.RFQ3AA8.MY3jR startCamera) {
        K4.MY3jR lensFacing;
        Intrinsics.checkNotNullParameter(startCamera, "$this$startCamera");
        CameraRequestModel cameraRequestModel = jqavh.zECWbFJ().getCameraRequestModel();
        if (cameraRequestModel == null || (lensFacing = cameraRequestModel.getLensFacing()) == null) {
            lensFacing = K4.MY3jR.BACK;
        }
        startCamera.aXYSYCVY(lensFacing);
        return Unit.INSTANCE;
    }

    public static final void eKMa02P(JQAVH jqavh, View view) {
        jqavh.sxFvHXY();
        jqavh.zECWbFJ().kHUok5hr();
    }

    public static final CameraViewModel eYV4OT(JQAVH jqavh) {
        FragmentActivity fragmentActivityRequireActivity = jqavh.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (CameraViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(CameraViewModel.class);
    }

    private final void sxFvHXY() {
        K4.MY3jR mY3jR;
        K4.MY3jR mY3jRIvfTYNl = oBgel().ivfTYNl();
        if (mY3jRIvfTYNl == null) {
            return;
        }
        int i10 = AAnYcst.eszJ2B0a[mY3jRIvfTYNl.ordinal()];
        if (i10 == 1) {
            mY3jR = K4.MY3jR.BACK;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mY3jR = K4.MY3jR.FRONT;
        }
        oBgel().rjljd6i(mY3jR);
    }

    public static final com.paytm.baazoculus.camera.useCase.captus.MY3jR tGEOvI2(JQAVH jqavh) {
        J4.MY3jR mY3jR = J4.MY3jR.eszJ2B0a;
        Context contextRequireContext = jqavh.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return mY3jR.eszJ2B0a(contextRequireContext);
    }

    public static final void yhZm6(JQAVH jqavh, View view) {
        jqavh.zECWbFJ().bbHLTg0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraViewModel zECWbFJ() {
        return (CameraViewModel) this.njNibPNp.getValue();
    }

    public static final void zQo6G(JQAVH jqavh, View view) {
        RkdvoZ viewLifecycleOwner = jqavh.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, jqavh.new LNd998w(null), 3, null);
    }

    public final void kizXFy() {
        CameraRequestModel cameraRequestModel = zECWbFJ().getCameraRequestModel();
        if (cameraRequestModel == null || !cameraRequestModel.getToggleAllowed()) {
            return;
        }
        Li.RFQ3AA8 rfq3aa8 = this.gmzPK;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        ImageButton imageButton = rfq3aa8.zYD7SXW6;
        imageButton.setVisibility(0);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.camera.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.eKMa02P(this.njNibPNp, view);
            }
        });
    }

    public final void nZA6mbkU() {
        com.paytm.baazoculus.camera.useCase.captus.MY3jR mY3jROBgel = oBgel();
        Li.RFQ3AA8 rfq3aa8 = this.gmzPK;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        PreviewView cameraPreviewView = rfq3aa8.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(cameraPreviewView, "cameraPreviewView");
        mY3jROBgel.qLLw0g(this, cameraPreviewView, new Function1() { // from class: net.one97.paytm.phoenix.ui.camera.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.awwDYus(this.njNibPNp, (M4.RFQ3AA8.MY3jR) obj);
            }
        });
    }

    public final void ncaY0ovd() {
        EY5bX onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.rjljd6i(viewLifecycleOwner, new N1vNRFSd());
    }

    public final com.paytm.baazoculus.camera.useCase.captus.MY3jR oBgel() {
        return (com.paytm.baazoculus.camera.useCase.captus.MY3jR) this.vo5p9AUA.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oXxpXY(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        JQAVH jqavh;
        File file;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                File fileCreateTempFile = File.createTempFile("BaazoculusImagoDemo", ".png");
                com.paytm.baazoculus.camera.useCase.captus.MY3jR mY3jROBgel = oBgel();
                Intrinsics.checkNotNull(fileCreateTempFile);
                rfq3aa8.L$0 = this;
                rfq3aa8.L$1 = fileCreateTempFile;
                rfq3aa8.label = 1;
                Object objELbhX59K = mY3jROBgel.eLbhX59K(fileCreateTempFile, rfq3aa8);
                if (objELbhX59K == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileCreateTempFile;
                obj = objELbhX59K;
                jqavh = this;
            } catch (Throwable unused) {
                jqavh = this;
                jqavh.zECWbFJ().hdY4U1I();
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) rfq3aa8.L$1;
            jqavh = (JQAVH) rfq3aa8.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable unused2) {
                jqavh.zECWbFJ().hdY4U1I();
            }
        }
        jqavh.zECWbFJ().hk3cm(file);
        jqavh.zECWbFJ().n40GqHTQ((Uri) obj);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Li.RFQ3AA8 rfq3aa8ELbhX59K = Li.RFQ3AA8.eLbhX59K(inflater, viewGroup, false);
        this.gmzPK = rfq3aa8ELbhX59K;
        if (rfq3aa8ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8ELbhX59K = null;
        }
        return rfq3aa8ELbhX59K.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ncaY0ovd();
        nZA6mbkU();
        Li.RFQ3AA8 rfq3aa8 = this.gmzPK;
        Li.RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        rfq3aa8.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.camera.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                JQAVH.zQo6G(this.njNibPNp, view2);
            }
        });
        Li.RFQ3AA8 rfq3aa10 = this.gmzPK;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        rfq3aa9.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.camera.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                JQAVH.yhZm6(this.njNibPNp, view2);
            }
        });
        kizXFy();
    }

    public JQAVH() {
        this.njNibPNp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.camera.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.eYV4OT(this.njNibPNp);
            }
        });
        this.vo5p9AUA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.camera.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.tGEOvI2(this.njNibPNp);
            }
        });
    }
}
