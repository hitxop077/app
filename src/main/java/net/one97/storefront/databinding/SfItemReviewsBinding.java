package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewmodel.ReviewVHViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfItemReviewsBinding extends VI3TfJlk {
    public final TextView date;
    public final Group group;
    protected ReviewVHViewModel mViewModel;
    public final TextView rating;
    public final TextView report;
    public final TextView review;
    public final ConstraintLayout root;
    public final SFBaseImageView star;

    public SfItemReviewsBinding(Object obj, View view, int i10, TextView textView, Group group, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.date = textView;
        this.group = group;
        this.rating = textView2;
        this.report = textView3;
        this.review = textView4;
        this.root = constraintLayout;
        this.star = sFBaseImageView;
    }

    public static SfItemReviewsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfItemReviewsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public ReviewVHViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(ReviewVHViewModel reviewVHViewModel);

    @Deprecated
    public static SfItemReviewsBinding bind(View view, Object obj) {
        return (SfItemReviewsBinding) VI3TfJlk.bind(obj, view, R.layout.sf_item_reviews);
    }

    @Deprecated
    public static SfItemReviewsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfItemReviewsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_reviews, viewGroup, z10, obj);
    }

    public static SfItemReviewsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfItemReviewsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfItemReviewsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_item_reviews, null, false, obj);
    }
}
