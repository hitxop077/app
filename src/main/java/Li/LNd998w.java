package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements qxqs40.MY3jR {
    public final ImageButton gmzPK;
    public final ConstraintLayout njNibPNp;
    public final Button vo5p9AUA;
    public final ImageView xINpNt2d;
    public final ImageButton zYD7SXW6;

    public LNd998w(ConstraintLayout constraintLayout, Button button, ImageButton imageButton, ImageButton imageButton2, ImageView imageView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = button;
        this.gmzPK = imageButton;
        this.zYD7SXW6 = imageButton2;
        this.xINpNt2d = imageView;
    }

    public static LNd998w eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.fragment_image_preview, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static LNd998w eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.btnCancel;
        Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (button != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.btnRetake;
            ImageButton imageButton = (ImageButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageButton != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.btnSubmit;
                ImageButton imageButton2 = (ImageButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageButton2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.ivImagePreview;
                    ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        return new LNd998w((ConstraintLayout) view, button, imageButton, imageButton2, imageView);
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
