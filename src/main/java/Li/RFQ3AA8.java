package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements qxqs40.MY3jR {
    public final ImageButton gmzPK;
    public final ConstraintLayout njNibPNp;
    public final Button vo5p9AUA;
    public final PreviewView xINpNt2d;
    public final ImageButton zYD7SXW6;

    public RFQ3AA8(ConstraintLayout constraintLayout, Button button, ImageButton imageButton, ImageButton imageButton2, PreviewView previewView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = button;
        this.gmzPK = imageButton;
        this.zYD7SXW6 = imageButton2;
        this.xINpNt2d = previewView;
    }

    public static RFQ3AA8 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.fragment_camera, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btnCancel;
        Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (button != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.btnCapture;
            ImageButton imageButton = (ImageButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageButton != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.btnToggleCamera;
                ImageButton imageButton2 = (ImageButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageButton2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.cameraPreviewView;
                    PreviewView previewView = (PreviewView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (previewView != null) {
                        return new RFQ3AA8((ConstraintLayout) view, button, imageButton, imageButton2, previewView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
