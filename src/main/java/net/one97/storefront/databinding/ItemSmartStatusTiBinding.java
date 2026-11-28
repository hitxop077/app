package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartStatusTiBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final SFBaseImageView ivImage;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final ShimmerFrameLayout shimmerLayout;
    public final View shimmerLl;
    public final TextView tvCta;
    public final TextView tvSubtitle;
    public final TextView tvTitle;

    public ItemSmartStatusTiBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, ShimmerFrameLayout shimmerFrameLayout, View view2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.ivImage = sFBaseImageView;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerLl = view2;
        this.tvCta = textView;
        this.tvSubtitle = textView2;
        this.tvTitle = textView3;
    }

    public static ItemSmartStatusTiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartStatusTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemSmartStatusTiBinding bind(View view, Object obj) {
        return (ItemSmartStatusTiBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_status_ti);
    }

    @Deprecated
    public static ItemSmartStatusTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartStatusTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_status_ti, viewGroup, z10, obj);
    }

    public static ItemSmartStatusTiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartStatusTiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartStatusTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_status_ti, null, false, obj);
    }
}
