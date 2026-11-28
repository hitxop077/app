package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CarouselPortraitSmallLayoutBinding extends VI3TfJlk {
    public final RelativeLayout accClParent;
    public final RecyclerView accRv;
    public final Gyx10a customSeekbarStub;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final SFBaseImageView viewAllIv;
    public final TextView viewName;

    public CarouselPortraitSmallLayoutBinding(Object obj, android.view.View view, int i10, RelativeLayout relativeLayout, RecyclerView recyclerView, Gyx10a gyx10a, SFBaseImageView sFBaseImageView, TextView textView) {
        super(obj, view, i10);
        this.accClParent = relativeLayout;
        this.accRv = recyclerView;
        this.customSeekbarStub = gyx10a;
        this.viewAllIv = sFBaseImageView;
        this.viewName = textView;
    }

    public static CarouselPortraitSmallLayoutBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CarouselPortraitSmallLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static CarouselPortraitSmallLayoutBinding bind(android.view.View view, Object obj) {
        return (CarouselPortraitSmallLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.carousel_portrait_small_layout);
    }

    @Deprecated
    public static CarouselPortraitSmallLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CarouselPortraitSmallLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.carousel_portrait_small_layout, viewGroup, z10, obj);
    }

    public static CarouselPortraitSmallLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CarouselPortraitSmallLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CarouselPortraitSmallLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.carousel_portrait_small_layout, null, false, obj);
    }
}
