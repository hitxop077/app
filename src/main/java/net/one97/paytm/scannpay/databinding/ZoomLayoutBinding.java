package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.common.widget.VerticalSeekBar;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ZoomLayoutBinding implements MY3jR {
    public final ConstraintLayout lytZoomBar;
    public final ConstraintLayout njNibPNp;
    public final VerticalSeekBar zoomSeekBar;

    public ZoomLayoutBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, VerticalSeekBar verticalSeekBar) {
        this.njNibPNp = constraintLayout;
        this.lytZoomBar = constraintLayout2;
        this.zoomSeekBar = verticalSeekBar;
    }

    public static ZoomLayoutBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.zoom_seek_bar;
        VerticalSeekBar verticalSeekBar = (VerticalSeekBar) AAnYcst.eszJ2B0a(view, i10);
        if (verticalSeekBar != null) {
            return new ZoomLayoutBinding(constraintLayout, constraintLayout, verticalSeekBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static ZoomLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ZoomLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.zoom_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
