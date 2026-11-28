package net.one97.paytm.phoenix.ui.camera;

import android.net.Uri;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.CameraAction;
import net.one97.paytm.phoenix.data.CameraRequestModel;
import net.one97.paytm.phoenix.data.CameraRequestModelKt;
import net.one97.paytm.phoenix.data.CameraState;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u0010\u001cR$\u0010>\u001a\u0004\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020.0-8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lnet/one97/paytm/phoenix/ui/camera/CameraViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Landroid/net/Uri;", "imageUri", "", "vZ7b2", "(Landroid/net/Uri;)V", "pRC4y", "()Landroid/net/Uri;", "hdY4U1I", "Ljava/io/File;", "file", "hk3cm", "(Ljava/io/File;)V", "pYrsb", "t6NhO2", "bbHLTg0", "previewImageUri", "n40GqHTQ", "mO2eijT", "znIff", "kHUok5hr", "onCleared", "Lnet/one97/paytm/phoenix/data/CameraRequestModel;", "cameraRequestModel", "i8UtiT", "(Lnet/one97/paytm/phoenix/data/CameraRequestModel;)V", "p5ixf7A", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "phoenixLaunchAnalytics", "vY04b", "(Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;)V", "LFi/MY3jR;", "cameraAnalyticsModel", "ueK9oLv", "(LFi/MY3jR;)V", "njNibPNp", "Landroid/net/Uri;", "outputImageUri", "vo5p9AUA", "gmzPK", "Ljava/io/File;", "previewImageFile", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "_cameraResponse", "xINpNt2d", "Lnet/one97/paytm/phoenix/data/CameraRequestModel;", "q621agW", "()Lnet/one97/paytm/phoenix/data/CameraRequestModel;", "setCameraRequestModel$phoenix_release", "Lnet/one97/paytm/phoenix/data/CameraState;", "fdmP9GD", "Lnet/one97/paytm/phoenix/data/CameraState;", "mdZSo", "()Lnet/one97/paytm/phoenix/data/CameraState;", "setCameraState$phoenix_release", "(Lnet/one97/paytm/phoenix/data/CameraState;)V", "cameraState", "vskcqLTQ", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "wsnPLH", "()Landroidx/lifecycle/AfGFIA;", "cameraResponse", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CameraViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CameraState cameraState;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public File previewImageFile;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Uri outputImageUri;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Uri previewImageUri;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PhoenixLaunchAnalytics phoenixLaunchAnalytics;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public CameraRequestModel cameraRequestModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA _cameraResponse;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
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

    public CameraViewModel() {
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.outputImageUri = EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.previewImageUri = EMPTY;
        this._cameraResponse = new AfGFIA();
    }

    public final void bbHLTg0() {
        Si.MY3jR.eImdmIyv(CameraAction.UserPressCancel.INSTANCE, this._cameraResponse);
    }

    public final void hdY4U1I() {
        try {
            File file = this.previewImageFile;
            if (file != null) {
                file.delete();
            }
            this.previewImageFile = null;
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.aXYSYCVY("CameraViewModel", "Error deleting preview image file: " + th2.getMessage());
        }
    }

    public final void hk3cm(File file) {
        this.previewImageFile = file;
    }

    public final void i8UtiT(CameraRequestModel cameraRequestModel) {
        this.cameraRequestModel = cameraRequestModel;
        this.cameraState = cameraRequestModel != null ? CameraRequestModelKt.toCameraState(cameraRequestModel) : null;
    }

    public final void kHUok5hr() {
        Si.MY3jR.eImdmIyv(CameraAction.UserPressToggle.INSTANCE, this._cameraResponse);
    }

    public final void mO2eijT() {
        Si.MY3jR.eImdmIyv(CameraAction.UserPressSubmit.INSTANCE, this._cameraResponse);
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final CameraState getCameraState() {
        return this.cameraState;
    }

    public final void n40GqHTQ(Uri previewImageUri) {
        Intrinsics.checkNotNullParameter(previewImageUri, "previewImageUri");
        Si.MY3jR.eImdmIyv(new CameraAction.ImageCaptureSuccess(previewImageUri), this._cameraResponse);
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        hdY4U1I();
    }

    public final void p5ixf7A() {
        K4.MY3jR lensFacing;
        K4.MY3jR mY3jR;
        CameraState cameraState = this.cameraState;
        if (cameraState == null || (lensFacing = cameraState.getLensFacing()) == null) {
            return;
        }
        int i10 = MY3jR.eszJ2B0a[lensFacing.ordinal()];
        if (i10 == 1) {
            mY3jR = K4.MY3jR.BACK;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mY3jR = K4.MY3jR.FRONT;
        }
        CameraState cameraState2 = this.cameraState;
        if (cameraState2 != null) {
            cameraState2.setLensFacing(mY3jR);
        }
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final Uri getOutputImageUri() {
        return this.outputImageUri;
    }

    public final void pYrsb() {
        Si.MY3jR.eImdmIyv(CameraAction.UserPressBackOnCapture.INSTANCE, this._cameraResponse);
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final CameraRequestModel getCameraRequestModel() {
        return this.cameraRequestModel;
    }

    public final void t6NhO2() {
        Si.MY3jR.eImdmIyv(CameraAction.UserPressBackOnPreview.INSTANCE, this._cameraResponse);
    }

    public final void ueK9oLv(Fi.MY3jR cameraAnalyticsModel) {
        Intrinsics.checkNotNullParameter(cameraAnalyticsModel, "cameraAnalyticsModel");
        PhoenixLaunchAnalytics phoenixLaunchAnalytics = this.phoenixLaunchAnalytics;
        if (phoenixLaunchAnalytics != null) {
            phoenixLaunchAnalytics.eTQUrp(cameraAnalyticsModel);
        }
    }

    public final void vY04b(PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        this.phoenixLaunchAnalytics = phoenixLaunchAnalytics;
    }

    public final void vZ7b2(Uri imageUri) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        this.outputImageUri = imageUri;
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final AfGFIA get_cameraResponse() {
        return this._cameraResponse;
    }

    public final void znIff() {
        Si.MY3jR.eImdmIyv(CameraAction.UserPressRetake.INSTANCE, this._cameraResponse);
    }
}
