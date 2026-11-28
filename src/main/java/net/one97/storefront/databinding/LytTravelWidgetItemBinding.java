package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytTravelWidgetItemBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final View centerView;
    public final TextView destNameTv;
    public final TextView destTv;
    public final View fromClickableView;
    public final SFBaseImageView ivImage;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    public final TextView sourceNameTv;
    public final TextView sourceTv;
    public final View toClickableView;

    public LytTravelWidgetItemBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, TextView textView, TextView textView2, View view3, SFBaseImageView sFBaseImageView, TextView textView3, TextView textView4, View view4) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.centerView = view2;
        this.destNameTv = textView;
        this.destTv = textView2;
        this.fromClickableView = view3;
        this.ivImage = sFBaseImageView;
        this.sourceNameTv = textView3;
        this.sourceTv = textView4;
        this.toClickableView = view4;
    }

    public static LytTravelWidgetItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytTravelWidgetItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    @Deprecated
    public static LytTravelWidgetItemBinding bind(View view, Object obj) {
        return (LytTravelWidgetItemBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_travel_widget_item);
    }

    @Deprecated
    public static LytTravelWidgetItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytTravelWidgetItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget_item, viewGroup, z10, obj);
    }

    public static LytTravelWidgetItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytTravelWidgetItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytTravelWidgetItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_travel_widget_item, null, false, obj);
    }
}
