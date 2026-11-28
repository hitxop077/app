package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutJourneyWidgetBinding extends VI3TfJlk {
    public final LinearLayout accLlChild;
    public final RelativeLayout accLlParent;
    protected SFItemRVViewHolder mHandler;
    protected Integer mPosition;
    protected View mView;
    public final ProgressBar progressBar;
    public final LinearLayout progressLayout;
    public final TextView progressTv;
    public final ShimmerFrameLayout shimmerLayout;
    public final LinearLayout shimmerLl;
    public final TextView subtitleTv;
    public final TextView titleTv;

    public LayoutJourneyWidgetBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, RelativeLayout relativeLayout, ProgressBar progressBar, LinearLayout linearLayout2, TextView textView, ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout3, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.accLlChild = linearLayout;
        this.accLlParent = relativeLayout;
        this.progressBar = progressBar;
        this.progressLayout = linearLayout2;
        this.progressTv = textView;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerLl = linearLayout3;
        this.subtitleTv = textView2;
        this.titleTv = textView3;
    }

    public static LayoutJourneyWidgetBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutJourneyWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFItemRVViewHolder getHandler() {
        return this.mHandler;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutJourneyWidgetBinding bind(android.view.View view, Object obj) {
        return (LayoutJourneyWidgetBinding) VI3TfJlk.bind(obj, view, R.layout.layout_journey_widget);
    }

    @Deprecated
    public static LayoutJourneyWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutJourneyWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_journey_widget, viewGroup, z10, obj);
    }

    public static LayoutJourneyWidgetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutJourneyWidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutJourneyWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_journey_widget, null, false, obj);
    }
}
