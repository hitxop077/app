package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutSmartStatusCongratsBinding extends VI3TfJlk {
    public final ConstraintLayout congratsCc;
    public final LottieAnimationView ivTaskDone;
    public final LottieAnimationView levelUpLottie;
    protected View mSubview;
    public final TextView tvCongrats;
    public final TextView tvTaskDone;

    public LayoutSmartStatusCongratsBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.congratsCc = constraintLayout;
        this.ivTaskDone = lottieAnimationView;
        this.levelUpLottie = lottieAnimationView2;
        this.tvCongrats = textView;
        this.tvTaskDone = textView2;
    }

    public static LayoutSmartStatusCongratsBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutSmartStatusCongratsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getSubview() {
        return this.mSubview;
    }

    public abstract void setSubview(View view);

    @Deprecated
    public static LayoutSmartStatusCongratsBinding bind(android.view.View view, Object obj) {
        return (LayoutSmartStatusCongratsBinding) VI3TfJlk.bind(obj, view, R.layout.layout_smart_status_congrats);
    }

    @Deprecated
    public static LayoutSmartStatusCongratsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutSmartStatusCongratsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_smart_status_congrats, viewGroup, z10, obj);
    }

    public static LayoutSmartStatusCongratsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutSmartStatusCongratsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSmartStatusCongratsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_smart_status_congrats, null, false, obj);
    }
}
