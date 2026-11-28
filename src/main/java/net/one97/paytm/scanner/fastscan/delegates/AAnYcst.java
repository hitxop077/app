package net.one97.paytm.scanner.fastscan.delegates;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widget.VerticalSeekBar;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.scannpay.databinding.ZoomLayoutBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.delegates.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1969AAnYcst extends com.paytm.utility.permission.JQAVH {
        public C1969AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            super.onCancelled();
            AAnYcst.this.eszJ2B0a.bdisc7a(true);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            AAnYcst.this.eszJ2B0a.bdisc7a(true);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            try {
                AAnYcst.this.eszJ2B0a.yhHcx();
            } catch (Throwable th2) {
                AAnYcst.this.eszJ2B0a.nXpFZpm(th2);
            }
            AAnYcst.this.zPJpxWz(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Throwable $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Throwable th2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$error = th2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = AAnYcst.this.eszJ2B0a.getContext();
            Context context2 = AAnYcst.this.eszJ2B0a.getContext();
            Toast.makeText(context, context2 != null ? context2.getString(R.string.fast_scan_camera_message) : null, 0).show();
            Ac.HicDZW.aXYSYCVY(6, "BaseScanFragment", "Unable to show camera preview");
            Ac.HicDZW.zDWsfFRp(this.$error);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public static final void ivfTYNl(AAnYcst aAnYcst, View view) {
        aAnYcst.eszJ2B0a.dmQvF();
    }

    public final void dUI84(boolean z10) {
        this.eszJ2B0a.rqdlQdup(0);
        com.paytm.utility.permission.VVpVRy.dUI84(this.eszJ2B0a.getContext(), "android.permission.CAMERA", com.paytm.utility.permission.VVpVRy.MY3jR.CAMERA, "WALLET", Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_SCAN_WIDGET, Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, new C1969AAnYcst(), Boolean.FALSE);
    }

    public final void eLbhX59K() {
        ZoomLayoutBinding zoomLayoutBindingZ3luKc;
        ConstraintLayout constraintLayout;
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw == null || (zoomLayoutBindingZ3luKc = scanViewDelegateZLvhw.z3luKc()) == null || (constraintLayout = zoomLayoutBindingZ3luKc.lytZoomBar) == null || constraintLayout.getVisibility() != 0) {
            return;
        }
        constraintLayout.setVisibility(8);
        qLLw0g(true);
    }

    public final void oZ7qYn(int i10, int i11) {
        ZoomLayoutBinding zoomLayoutBindingZ3luKc;
        VerticalSeekBar verticalSeekBar;
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw == null || (zoomLayoutBindingZ3luKc = scanViewDelegateZLvhw.z3luKc()) == null || (verticalSeekBar = zoomLayoutBindingZ3luKc.zoomSeekBar) == null) {
            return;
        }
        verticalSeekBar.setMax(i10);
        verticalSeekBar.setProgress(i11);
    }

    public final void osx7Pl0E(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        error.getMessage();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.eszJ2B0a.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new MY3jR(error, null), 3, null);
    }

    public final void qLLw0g(boolean z10) {
        LinearLayoutCompat linearLayoutCompatUYRSwDm;
        LinearLayoutCompat linearLayoutCompatUTIfLNK0;
        ImageView imageViewQ1ORKN;
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (imageViewQ1ORKN = scanViewDelegateZLvhw.q1ORKN()) != null) {
            imageViewQ1ORKN.setVisibility(z10 ? 0 : 8);
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 != null && (linearLayoutCompatUTIfLNK0 = scanViewDelegateZLvhw2.uTIfLNK0()) != null) {
            linearLayoutCompatUTIfLNK0.setVisibility(z10 ? 0 : 8);
        }
        boolean z11 = z10 && !this.eszJ2B0a.k3ZBqHt3() && this.eszJ2B0a.zYX19F2d();
        ScanViewDelegate scanViewDelegateZLvhw3 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw3 == null || (linearLayoutCompatUYRSwDm = scanViewDelegateZLvhw3.uYRSwDm()) == null) {
            return;
        }
        linearLayoutCompatUYRSwDm.setVisibility(z11 ? 0 : 8);
    }

    public final void rjljd6i(int i10, int i11) {
        ZoomLayoutBinding zoomLayoutBindingZ3luKc;
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null) {
            scanViewDelegateZLvhw.ceTXybVl();
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 == null || (zoomLayoutBindingZ3luKc = scanViewDelegateZLvhw2.z3luKc()) == null) {
            return;
        }
        zoomLayoutBindingZ3luKc.getRoot().setVisibility(0);
        oZ7qYn(i10, i11);
        zoomLayoutBindingZ3luKc.zoomSeekBar.setClickable(false);
        zoomLayoutBindingZ3luKc.lytZoomBar.setVisibility(0);
        qLLw0g(false);
        Drawable progressDrawable = zoomLayoutBindingZ3luKc.zoomSeekBar.getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setColorFilter(xg1i86h.MY3jR.eszJ2B0a(R.color.white, xg1i86h.AAnYcst.SRC_ATOP));
        }
    }

    public final void zDWsfFRp() {
        ImageView imageViewQ1ORKN;
        ImageView imageViewQ1ORKN2;
        FragmentActivity activity = this.eszJ2B0a.getActivity();
        if (activity != null) {
            if (activity.getPackageManager().hasSystemFeature("android.hardware.camera.flash")) {
                ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
                if (scanViewDelegateZLvhw == null || (imageViewQ1ORKN2 = scanViewDelegateZLvhw.q1ORKN()) == null) {
                    return;
                }
                imageViewQ1ORKN2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.MY3jR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AAnYcst.ivfTYNl(this.njNibPNp, view);
                    }
                });
                return;
            }
            ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
            if (scanViewDelegateZLvhw2 == null || (imageViewQ1ORKN = scanViewDelegateZLvhw2.q1ORKN()) == null) {
                return;
            }
            imageViewQ1ORKN.setVisibility(8);
        }
    }

    public final void zPJpxWz(boolean z10) {
        LinearLayoutCompat linearLayoutCompatUYRSwDm;
        LinearLayoutCompat linearLayoutCompatUTIfLNK0;
        ImageView imageViewQ1ORKN;
        ImageView imageViewQLLw0g;
        TextView textViewNyeBEo;
        ScanViewDelegate scanViewDelegateZLvhw = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (textViewNyeBEo = scanViewDelegateZLvhw.nyeBEo()) != null) {
            textViewNyeBEo.setVisibility(z10 ? 0 : 8);
        }
        ScanViewDelegate scanViewDelegateZLvhw2 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw2 != null && (imageViewQLLw0g = scanViewDelegateZLvhw2.qLLw0g()) != null) {
            imageViewQLLw0g.setVisibility(z10 ? 0 : 8);
        }
        ScanViewDelegate scanViewDelegateZLvhw3 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw3 != null && (imageViewQ1ORKN = scanViewDelegateZLvhw3.q1ORKN()) != null) {
            imageViewQ1ORKN.setVisibility(z10 ? 0 : 8);
        }
        ScanViewDelegate scanViewDelegateZLvhw4 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw4 != null && (linearLayoutCompatUTIfLNK0 = scanViewDelegateZLvhw4.uTIfLNK0()) != null) {
            linearLayoutCompatUTIfLNK0.setVisibility(z10 ? 0 : 8);
        }
        ScanViewDelegate scanViewDelegateZLvhw5 = this.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw5 == null || (linearLayoutCompatUYRSwDm = scanViewDelegateZLvhw5.uYRSwDm()) == null) {
            return;
        }
        linearLayoutCompatUYRSwDm.setVisibility(this.eszJ2B0a.zYX19F2d() && z10 && !this.eszJ2B0a.k3ZBqHt3() ? 0 : 8);
    }
}
