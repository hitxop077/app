package net.one97.paytm.phoenix.ui.camera;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.phoenix.AXWzg4r;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.CameraAction;
import net.one97.paytm.phoenix.data.CameraRequestModel;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010#¨\u0006'"}, d2 = {"Lnet/one97/paytm/phoenix/ui/camera/BaazoculusCameraActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "qLTwSRg", "nhkrxQ", "c7YX1WU9", "xINpNt2d", "Landroid/net/Uri;", "previewImageUri", "fdmP9GD", "(Landroid/net/Uri;)V", "xnFvJEz", "jac3rpKK", "", "result", "", "resultString", "sRtu3PUY", "(ILjava/lang/String;)V", "Lnet/one97/paytm/phoenix/ui/camera/CameraViewModel;", "njNibPNp", "Lkotlin/Lazy;", "gmzPK", "()Lnet/one97/paytm/phoenix/ui/camera/CameraViewModel;", "viewModel", "vo5p9AUA", "()Landroid/net/Uri;", "outputImageUri", "LLi/MY3jR;", "()LLi/MY3jR;", "binding", "zYD7SXW6", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaazoculusCameraActivity extends PaytmActivity {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(CameraViewModel.class), new LNd998w(this), new RFQ3AA8(this), new N1vNRFSd(null, this));

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy outputImageUri = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.camera.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaazoculusCameraActivity.i2VlO(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.camera.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaazoculusCameraActivity.ldrPnFf5(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.camera.BaazoculusCameraActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent eszJ2B0a(Context context, CameraRequestModel cameraRequestModel, Uri uri, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
            Intrinsics.checkNotNullParameter(cameraRequestModel, "cameraRequestModel");
            Intent intent = new Intent(context, (Class<?>) BaazoculusCameraActivity.class);
            intent.putExtra("output_image_uri", uri);
            intent.putExtra("camera_request_model", cameraRequestModel);
            intent.putExtra("camera_analytics", phoenixLaunchAnalytics);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    public static final Uri i2VlO(BaazoculusCameraActivity baazoculusCameraActivity) {
        Uri uri = (Uri) baazoculusCameraActivity.getIntent().getParcelableExtra("output_image_uri");
        return uri == null ? Uri.EMPTY : uri;
    }

    public static final Li.MY3jR ldrPnFf5(BaazoculusCameraActivity baazoculusCameraActivity) {
        return Li.MY3jR.eLbhX59K(baazoculusCameraActivity.getLayoutInflater());
    }

    public static final Unit unpHX(BaazoculusCameraActivity baazoculusCameraActivity, CameraAction cameraAction) {
        if ((cameraAction instanceof CameraAction.UserPressBackOnCapture) || (cameraAction instanceof CameraAction.UserPressCancel)) {
            ytgMq(baazoculusCameraActivity, 0, null, 2, null);
        } else if (cameraAction instanceof CameraAction.ImageCaptureSuccess) {
            baazoculusCameraActivity.fdmP9GD(((CameraAction.ImageCaptureSuccess) cameraAction).getPreviewImageUri());
        } else if (cameraAction instanceof CameraAction.UserPressSubmit) {
            ytgMq(baazoculusCameraActivity, -1, null, 2, null);
        } else if ((cameraAction instanceof CameraAction.UserPressRetake) || (cameraAction instanceof CameraAction.UserPressBackOnPreview)) {
            baazoculusCameraActivity.xnFvJEz();
        } else {
            if (!Intrinsics.areEqual(cameraAction, CameraAction.UserPressToggle.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            baazoculusCameraActivity.gmzPK().p5ixf7A();
        }
        return Unit.INSTANCE;
    }

    private final Uri vo5p9AUA() {
        Object value = this.outputImageUri.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Uri) value;
    }

    public static /* synthetic */ void ytgMq(BaazoculusCameraActivity baazoculusCameraActivity, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "";
        }
        baazoculusCameraActivity.sRtu3PUY(i10, str);
    }

    public final void c7YX1WU9() {
        gmzPK().get_cameraResponse().observe(this, new AAnYcst(new Function1() { // from class: net.one97.paytm.phoenix.ui.camera.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaazoculusCameraActivity.unpHX(this.njNibPNp, (CameraAction) obj);
            }
        }));
    }

    public final void fdmP9GD(Uri previewImageUri) {
        getSupportFragmentManager().rtsRj().aXYSYCVY(AXWzg4r.container, U080F.gmzPK.eszJ2B0a(previewImageUri)).oZ7qYn(U080F.class.getName()).zPJpxWz();
    }

    public final CameraViewModel gmzPK() {
        return (CameraViewModel) this.viewModel.getValue();
    }

    public final void jac3rpKK() {
        gmzPK().vZ7b2(vo5p9AUA());
    }

    public final void nhkrxQ() {
        CameraViewModel cameraViewModelGmzPK = gmzPK();
        Intent intent = getIntent();
        Parcelable parcelableExtra = null;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                if (intent != null) {
                    parcelableExtra = (Parcelable) intent.getParcelableExtra("camera_request_model", CameraRequestModel.class);
                }
            } else if (intent != null) {
                parcelableExtra = intent.getParcelableExtra("camera_request_model");
            }
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
        }
        cameraViewModelGmzPK.i8UtiT((CameraRequestModel) parcelableExtra);
    }

    public final Li.MY3jR njNibPNp() {
        return (Li.MY3jR) this.binding.getValue();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(njNibPNp().getRoot());
        getWindow().setStatusBarColor(getColor(R.color.black));
        jac3rpKK();
        c7YX1WU9();
        nhkrxQ();
        qLTwSRg();
        xINpNt2d();
    }

    public final void qLTwSRg() {
        CameraViewModel cameraViewModelGmzPK = gmzPK();
        Intent intent = getIntent();
        Parcelable parcelableExtra = null;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                if (intent != null) {
                    parcelableExtra = (Parcelable) intent.getParcelableExtra("camera_analytics", PhoenixLaunchAnalytics.class);
                }
            } else if (intent != null) {
                parcelableExtra = intent.getParcelableExtra("camera_analytics");
            }
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
        }
        cameraViewModelGmzPK.vY04b((PhoenixLaunchAnalytics) parcelableExtra);
    }

    public final void sRtu3PUY(int result, String resultString) {
        new Intent();
        setResult(result);
        finish();
    }

    public final void xINpNt2d() {
        getSupportFragmentManager().rtsRj().oyaOvpOs(AXWzg4r.container, JQAVH.zYD7SXW6.eszJ2B0a()).zPJpxWz();
    }

    public final void xnFvJEz() {
        getSupportFragmentManager().kuaYnerb(U080F.class.getName(), 1);
    }
}
