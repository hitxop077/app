package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutRecentBinding extends VI3TfJlk {
    public final SFBaseImageView ivTrending;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final TextView popularSearchItemText;
    public final RelativeLayout searchItemTextContainer;

    public LayoutRecentBinding(Object obj, android.view.View view, int i10, SFBaseImageView sFBaseImageView, TextView textView, RelativeLayout relativeLayout) {
        super(obj, view, i10);
        this.ivTrending = sFBaseImageView;
        this.popularSearchItemText = textView;
        this.searchItemTextContainer = relativeLayout;
    }

    public static LayoutRecentBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutRecentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutRecentBinding bind(android.view.View view, Object obj) {
        return (LayoutRecentBinding) VI3TfJlk.bind(obj, view, R.layout.layout_recent);
    }

    @Deprecated
    public static LayoutRecentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutRecentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_recent, viewGroup, z10, obj);
    }

    public static LayoutRecentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutRecentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutRecentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_recent, null, false, obj);
    }
}
