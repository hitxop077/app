package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewmodel.RatingVHViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfItemChartBinding extends VI3TfJlk {
    protected Integer mRatingData;
    protected String mRatingTotal;
    protected String mStarNumber;
    protected RatingVHViewModel mViewModel;
    public final ProgressBar progressBar;
    public final TextView ratingTotal;
    public final SFBaseImageView starIcon;
    public final TextView startNumber;

    public SfItemChartBinding(Object obj, View view, int i10, ProgressBar progressBar, TextView textView, SFBaseImageView sFBaseImageView, TextView textView2) {
        super(obj, view, i10);
        this.progressBar = progressBar;
        this.ratingTotal = textView;
        this.starIcon = sFBaseImageView;
        this.startNumber = textView2;
    }

    public static SfItemChartBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfItemChartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Integer getRatingData() {
        return this.mRatingData;
    }

    public String getRatingTotal() {
        return this.mRatingTotal;
    }

    public String getStarNumber() {
        return this.mStarNumber;
    }

    public RatingVHViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setRatingData(Integer num);

    public abstract void setRatingTotal(String str);

    public abstract void setStarNumber(String str);

    public abstract void setViewModel(RatingVHViewModel ratingVHViewModel);

    @Deprecated
    public static SfItemChartBinding bind(View view, Object obj) {
        return (SfItemChartBinding) VI3TfJlk.bind(obj, view, R.layout.sf_item_chart);
    }

    @Deprecated
    public static SfItemChartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfItemChartBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_chart, viewGroup, z10, obj);
    }

    public static SfItemChartBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfItemChartBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfItemChartBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_chart, null, false, obj);
    }
}
