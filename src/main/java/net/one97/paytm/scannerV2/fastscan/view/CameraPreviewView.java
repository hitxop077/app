package net.one97.paytm.scannerV2.fastscan.view;

import Ac.HicDZW;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.view.PreviewView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.H8UuVVi;
import net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg;
import net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0001'B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010 \u001a\u0004\u0018\u00010\u001d*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010%\u001a\u0004\u0018\u00010\"*\u00020!8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lnet/one97/paytm/scannerV2/fastscan/view/CameraPreviewView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "", "defStyleAttrs", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "eLbhX59K", "()V", "Landroid/view/View;", "zDWsfFRp", "()Landroid/view/View;", "osx7Pl0E", "dUI84", SFConstants.VIEW, "ivfTYNl", "(Landroid/view/View;)Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "_surfaceOrPreviewView", "getSurfaceOrPreviewView", "surfaceOrPreviewView", "Lnet/one97/paytm/scannerV2/fastscan/scannerx/GU39Hcg;", "Landroidx/camera/view/PreviewView;", "aXYSYCVY", "(Lnet/one97/paytm/scannerV2/fastscan/scannerx/GU39Hcg;)Landroidx/camera/view/PreviewView;", "previewView", "Lnet/one97/paytm/scannerV2/fastscan/scanosaur/N1vNRFSd;", "Lcom/paytm/scanosaur/camera/view/CameraPreviewView;", "eszJ2B0a", "(Lnet/one97/paytm/scannerV2/fastscan/scanosaur/N1vNRFSd;)Lcom/paytm/scanosaur/camera/view/CameraPreviewView;", "cameraPreviewView", "vo5p9AUA", "MY3jR", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CameraPreviewView extends FrameLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View _surfaceOrPreviewView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this._surfaceOrPreviewView = zDWsfFRp();
    }

    public final PreviewView aXYSYCVY(GU39Hcg gU39Hcg) {
        View viewDUI84;
        Intrinsics.checkNotNullParameter(gU39Hcg, "<this>");
        View view = get_surfaceOrPreviewView();
        PreviewView previewView = view instanceof PreviewView ? (PreviewView) view : null;
        if (previewView != null) {
            return previewView;
        }
        HicDZW.zDWsfFRp(new IllegalStateException("surfaceOrPreviewView is not instance of PreviewView"));
        if (Intrinsics.areEqual(PreviewView.class, PreviewView.class)) {
            viewDUI84 = osx7Pl0E();
        } else {
            if (!Intrinsics.areEqual(PreviewView.class, com.paytm.scanosaur.camera.view.CameraPreviewView.class)) {
                return null;
            }
            viewDUI84 = dUI84();
        }
        this._surfaceOrPreviewView = viewDUI84;
        eLbhX59K();
        if (viewDUI84 != null) {
            return (PreviewView) viewDUI84;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.camera.view.PreviewView");
    }

    public final View dUI84() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return ivfTYNl(new com.paytm.scanosaur.camera.view.CameraPreviewView(context));
    }

    public final void eLbhX59K() {
        removeAllViews();
        ivfTYNl(get_surfaceOrPreviewView());
    }

    public final com.paytm.scanosaur.camera.view.CameraPreviewView eszJ2B0a(N1vNRFSd n1vNRFSd) {
        View viewDUI84;
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        View view = get_surfaceOrPreviewView();
        com.paytm.scanosaur.camera.view.CameraPreviewView cameraPreviewView = view instanceof com.paytm.scanosaur.camera.view.CameraPreviewView ? (com.paytm.scanosaur.camera.view.CameraPreviewView) view : null;
        if (cameraPreviewView != null) {
            return cameraPreviewView;
        }
        HicDZW.zDWsfFRp(new IllegalStateException("surfaceOrPreviewView is not instance of CameraPreviewView"));
        if (Intrinsics.areEqual(com.paytm.scanosaur.camera.view.CameraPreviewView.class, PreviewView.class)) {
            viewDUI84 = osx7Pl0E();
        } else {
            if (!Intrinsics.areEqual(com.paytm.scanosaur.camera.view.CameraPreviewView.class, com.paytm.scanosaur.camera.view.CameraPreviewView.class)) {
                return null;
            }
            viewDUI84 = dUI84();
        }
        this._surfaceOrPreviewView = viewDUI84;
        eLbhX59K();
        if (viewDUI84 != null) {
            return (com.paytm.scanosaur.camera.view.CameraPreviewView) viewDUI84;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.paytm.scanosaur.camera.view.CameraPreviewView");
    }

    /* JADX INFO: renamed from: getSurfaceOrPreviewView, reason: from getter */
    public final View get_surfaceOrPreviewView() {
        return this._surfaceOrPreviewView;
    }

    public final View ivfTYNl(View view) {
        addView(view, new ViewGroup.LayoutParams(-1, -1));
        return view;
    }

    public final View osx7Pl0E() {
        PreviewView previewView = new PreviewView(getContext());
        previewView.setImplementationMode(PreviewView.RFQ3AA8.PERFORMANCE);
        previewView.setScaleType(PreviewView.N1vNRFSd.FILL_CENTER);
        return ivfTYNl(previewView);
    }

    public final View zDWsfFRp() {
        return H8UuVVi.aXYSYCVY() ? osx7Pl0E() : dUI84();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._surfaceOrPreviewView = zDWsfFRp();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewView(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this._surfaceOrPreviewView = zDWsfFRp();
    }
}
