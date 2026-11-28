package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GridBottomsheetBinding extends VI3TfJlk {
    public final NestedScrollView bottomsheetRootNestedScrollView;
    public final FrameLayout childContainer;
    public final ConstraintLayout clRootView;
    public final ButtonPayContainerBinding gridPayButton;
    public final Guideline guidelineEnd;
    public final Guideline guidelineStart;
    public final ImageView imgCancel;
    public final LinearLayout llNcPaymentInstrument;
    public final LinearLayout mainLayout;
    public final TextView tvNcbSubTitle;
    public final TextView tvNcbTitle;

    public GridBottomsheetBinding(Object obj, View view, int i10, NestedScrollView nestedScrollView, FrameLayout frameLayout, ConstraintLayout constraintLayout, ButtonPayContainerBinding buttonPayContainerBinding, Guideline guideline, Guideline guideline2, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.bottomsheetRootNestedScrollView = nestedScrollView;
        this.childContainer = frameLayout;
        this.clRootView = constraintLayout;
        this.gridPayButton = buttonPayContainerBinding;
        this.guidelineEnd = guideline;
        this.guidelineStart = guideline2;
        this.imgCancel = imageView;
        this.llNcPaymentInstrument = linearLayout;
        this.mainLayout = linearLayout2;
        this.tvNcbSubTitle = textView;
        this.tvNcbTitle = textView2;
    }

    public static GridBottomsheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static GridBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static GridBottomsheetBinding bind(View view, Object obj) {
        return (GridBottomsheetBinding) VI3TfJlk.bind(obj, view, R.layout.grid_bottomsheet);
    }

    @Deprecated
    public static GridBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (GridBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.grid_bottomsheet, viewGroup, z10, obj);
    }

    public static GridBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static GridBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (GridBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.grid_bottomsheet, null, false, obj);
    }
}
