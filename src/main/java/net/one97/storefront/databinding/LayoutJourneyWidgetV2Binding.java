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
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutJourneyWidgetV2Binding extends VI3TfJlk {
    public final LinearLayout accLlChild;
    public final RelativeLayout accLlParent;
    protected CustomAction mCustomAction;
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

    public LayoutJourneyWidgetV2Binding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, RelativeLayout relativeLayout, ProgressBar progressBar, LinearLayout linearLayout2, TextView textView, ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout3, TextView textView2, TextView textView3) {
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

    public static LayoutJourneyWidgetV2Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutJourneyWidgetV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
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

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFItemRVViewHolder sFItemRVViewHolder);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutJourneyWidgetV2Binding bind(android.view.View view, Object obj) {
        return (LayoutJourneyWidgetV2Binding) VI3TfJlk.bind(obj, view, R.layout.layout_journey_widget_v2);
    }

    @Deprecated
    public static LayoutJourneyWidgetV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutJourneyWidgetV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_journey_widget_v2, viewGroup, z10, obj);
    }

    public static LayoutJourneyWidgetV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutJourneyWidgetV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutJourneyWidgetV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_journey_widget_v2, null, false, obj);
    }
}
