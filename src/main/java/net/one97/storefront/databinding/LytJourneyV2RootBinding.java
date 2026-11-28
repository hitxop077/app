package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.JWTimerModel;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytJourneyV2RootBinding extends VI3TfJlk {
    public final Barrier barrierTxv;
    public final ConstraintLayout clRoot;
    public final View ctaView;
    public final View dummyRvMock;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Group grpCta;
    public final Group grpMultiItem;
    public final Group grpSingleItem;
    public final SFBaseImageView imgArrow;
    public final SFBaseImageView imgCta;
    public final SFImageView imgIcon;
    protected Boolean mDarkModeEnabled;
    protected JourneyWidgetV2 mHandler;
    protected Item mItem;
    protected Item mItem2;
    protected JWTimerModel mTimerModel;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final RecyclerView rvItems;
    public final View shimmerBg;
    public final ShimmerFrameLayout shimmerView;
    public final TextView tvSubtitle;
    public final TextView tvSubtitle2;
    public final TextView tvTitle;
    public final TextView tvTitle2;
    public final TextView txvBtnCta;
    public final TextView txvCta;

    public LytJourneyV2RootBinding(Object obj, View view, int i10, Barrier barrier, ConstraintLayout constraintLayout, View view2, View view3, Guideline guideline, Guideline guideline2, Group group, Group group2, Group group3, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, SFImageView sFImageView, RecyclerView recyclerView, View view4, ShimmerFrameLayout shimmerFrameLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i10);
        this.barrierTxv = barrier;
        this.clRoot = constraintLayout;
        this.ctaView = view2;
        this.dummyRvMock = view3;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.grpCta = group;
        this.grpMultiItem = group2;
        this.grpSingleItem = group3;
        this.imgArrow = sFBaseImageView;
        this.imgCta = sFBaseImageView2;
        this.imgIcon = sFImageView;
        this.rvItems = recyclerView;
        this.shimmerBg = view4;
        this.shimmerView = shimmerFrameLayout;
        this.tvSubtitle = textView;
        this.tvSubtitle2 = textView2;
        this.tvTitle = textView3;
        this.tvTitle2 = textView4;
        this.txvBtnCta = textView5;
        this.txvCta = textView6;
    }

    public static LytJourneyV2RootBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytJourneyV2RootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Boolean getDarkModeEnabled() {
        return this.mDarkModeEnabled;
    }

    public JourneyWidgetV2 getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Item getItem2() {
        return this.mItem2;
    }

    public JWTimerModel getTimerModel() {
        return this.mTimerModel;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setDarkModeEnabled(Boolean bool);

    public abstract void setHandler(JourneyWidgetV2 journeyWidgetV2);

    public abstract void setItem(Item item);

    public abstract void setItem2(Item item);

    public abstract void setTimerModel(JWTimerModel jWTimerModel);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static LytJourneyV2RootBinding bind(View view, Object obj) {
        return (LytJourneyV2RootBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_journey_v2_root);
    }

    @Deprecated
    public static LytJourneyV2RootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytJourneyV2RootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_journey_v2_root, viewGroup, z10, obj);
    }

    public static LytJourneyV2RootBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytJourneyV2RootBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytJourneyV2RootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_journey_v2_root, null, false, obj);
    }
}
