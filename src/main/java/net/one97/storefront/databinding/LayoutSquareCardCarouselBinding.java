package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SfSquareCardCarouselWidget;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutSquareCardCarouselBinding extends VI3TfJlk {
    public final RelativeLayout accLlParent;
    public final RecyclerView accRv;
    public final LinearLayout accTitleLayout;
    protected CustomAction mCustomAction;
    protected SfSquareCardCarouselWidget mHandler;
    protected View mView;
    public final ShimmerFrameLayout shimmerLayout;
    public final LinearLayout shimmerLl;
    public final TextView title;
    public final TextView viewAll;

    public LayoutSquareCardCarouselBinding(Object obj, android.view.View view, int i10, RelativeLayout relativeLayout, RecyclerView recyclerView, LinearLayout linearLayout, ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.accLlParent = relativeLayout;
        this.accRv = recyclerView;
        this.accTitleLayout = linearLayout;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerLl = linearLayout2;
        this.title = textView;
        this.viewAll = textView2;
    }

    public static LayoutSquareCardCarouselBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutSquareCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SfSquareCardCarouselWidget getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SfSquareCardCarouselWidget sfSquareCardCarouselWidget);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutSquareCardCarouselBinding bind(android.view.View view, Object obj) {
        return (LayoutSquareCardCarouselBinding) VI3TfJlk.bind(obj, view, R.layout.layout_square_card_carousel);
    }

    @Deprecated
    public static LayoutSquareCardCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutSquareCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_square_card_carousel, viewGroup, z10, obj);
    }

    public static LayoutSquareCardCarouselBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutSquareCardCarouselBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSquareCardCarouselBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_square_card_carousel, null, false, obj);
    }
}
