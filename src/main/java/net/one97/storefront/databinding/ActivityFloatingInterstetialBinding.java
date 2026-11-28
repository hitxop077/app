package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ActivityFloatingInterstetialBinding extends VI3TfJlk {
    public final FrameLayout bannerContainer;
    public final ConstraintLayout clRoot;
    public final Guideline guidelineHorizontal;
    public final Guideline guidelineVertical;
    public final SFBaseImageView ivAdvertisement;
    public final SFBaseImageView ivClose;
    public final LottieAnimationView lottieAdvertisement;

    public ActivityFloatingInterstetialBinding(Object obj, View view, int i10, FrameLayout frameLayout, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, LottieAnimationView lottieAnimationView) {
        super(obj, view, i10);
        this.bannerContainer = frameLayout;
        this.clRoot = constraintLayout;
        this.guidelineHorizontal = guideline;
        this.guidelineVertical = guideline2;
        this.ivAdvertisement = sFBaseImageView;
        this.ivClose = sFBaseImageView2;
        this.lottieAdvertisement = lottieAnimationView;
    }

    public static ActivityFloatingInterstetialBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityFloatingInterstetialBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityFloatingInterstetialBinding bind(View view, Object obj) {
        return (ActivityFloatingInterstetialBinding) VI3TfJlk.bind(obj, view, R.layout.activity_floating_interstetial);
    }

    @Deprecated
    public static ActivityFloatingInterstetialBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityFloatingInterstetialBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_floating_interstetial, viewGroup, z10, obj);
    }

    public static ActivityFloatingInterstetialBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityFloatingInterstetialBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityFloatingInterstetialBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_floating_interstetial, null, false, obj);
    }
}
