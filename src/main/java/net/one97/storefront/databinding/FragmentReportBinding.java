package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.fragment.ReportReviewBottomSheet;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentReportBinding extends VI3TfJlk {
    public final SFBaseImageView closeButton;
    public final TextView content;
    public final TextView header;
    protected ReportReviewBottomSheet mFragment;
    protected StoreRatingViewModel mViewModel;
    public final SFBaseImageView tickIcon;

    public FragmentReportBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, TextView textView, TextView textView2, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.closeButton = sFBaseImageView;
        this.content = textView;
        this.header = textView2;
        this.tickIcon = sFBaseImageView2;
    }

    public static FragmentReportBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentReportBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public ReportReviewBottomSheet getFragment() {
        return this.mFragment;
    }

    public StoreRatingViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setFragment(ReportReviewBottomSheet reportReviewBottomSheet);

    public abstract void setViewModel(StoreRatingViewModel storeRatingViewModel);

    @Deprecated
    public static FragmentReportBinding bind(View view, Object obj) {
        return (FragmentReportBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_report);
    }

    @Deprecated
    public static FragmentReportBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentReportBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_report, viewGroup, z10, obj);
    }

    public static FragmentReportBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentReportBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentReportBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_report, null, false, obj);
    }
}
