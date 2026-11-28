package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.CirclePageIndicator;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.customviews.SFCustomPager;
import net.one97.storefront.widgets.component.smarticongrid.viewmodel.SmartGridDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfGridPopupLayoutBinding extends VI3TfJlk {
    public final SFCustomPager gridViewPager;
    public final Guideline guidelineBegin;
    public final Guideline guidelineEnd;
    public final Guideline guidelineTop;
    public final CirclePageIndicator indicator;
    protected SmartGridDataModel mDataModel;
    public final ConstraintLayout popupLayout;
    public final LottieAnimationView progressLottie;
    public final SFBaseImageView tickerIcon;
    public final LinearLayout tickerLayout;
    public final TextView tickerText;
    public final TextView titleTV;

    public SfGridPopupLayoutBinding(Object obj, View view, int i10, SFCustomPager sFCustomPager, Guideline guideline, Guideline guideline2, Guideline guideline3, CirclePageIndicator circlePageIndicator, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, SFBaseImageView sFBaseImageView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.gridViewPager = sFCustomPager;
        this.guidelineBegin = guideline;
        this.guidelineEnd = guideline2;
        this.guidelineTop = guideline3;
        this.indicator = circlePageIndicator;
        this.popupLayout = constraintLayout;
        this.progressLottie = lottieAnimationView;
        this.tickerIcon = sFBaseImageView;
        this.tickerLayout = linearLayout;
        this.tickerText = textView;
        this.titleTV = textView2;
    }

    public static SfGridPopupLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfGridPopupLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SmartGridDataModel getDataModel() {
        return this.mDataModel;
    }

    public abstract void setDataModel(SmartGridDataModel smartGridDataModel);

    @Deprecated
    public static SfGridPopupLayoutBinding bind(View view, Object obj) {
        return (SfGridPopupLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.sf_grid_popup_layout);
    }

    @Deprecated
    public static SfGridPopupLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfGridPopupLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_grid_popup_layout, viewGroup, z10, obj);
    }

    public static SfGridPopupLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfGridPopupLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfGridPopupLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_grid_popup_layout, null, false, obj);
    }
}
