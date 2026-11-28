package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutLineLinkDisplayItemBinding extends VI3TfJlk {
    public final SFBaseImageView ctaIconBig;
    public final SFBaseImageView ctaIconSmall;
    public final SFBaseImageView imgAltIcon;
    public final SFBaseImageView imgIcon;
    public final FrameLayout llIcon;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final SFRobotoTextView popularSearchItemText;
    public final RelativeLayout rlCta;
    public final RelativeLayout rlDesc;
    public final TextView searchItemSubtitle;
    public final RelativeLayout searchItemTextContainer;
    public final TextView searchItemTitle;
    public final TextView textView;
    public final AppCompatTextView tvCta;

    public LayoutLineLinkDisplayItemBinding(Object obj, android.view.View view, int i10, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, SFBaseImageView sFBaseImageView3, SFBaseImageView sFBaseImageView4, FrameLayout frameLayout, SFRobotoTextView sFRobotoTextView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, RelativeLayout relativeLayout3, TextView textView2, TextView textView3, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.ctaIconBig = sFBaseImageView;
        this.ctaIconSmall = sFBaseImageView2;
        this.imgAltIcon = sFBaseImageView3;
        this.imgIcon = sFBaseImageView4;
        this.llIcon = frameLayout;
        this.popularSearchItemText = sFRobotoTextView;
        this.rlCta = relativeLayout;
        this.rlDesc = relativeLayout2;
        this.searchItemSubtitle = textView;
        this.searchItemTextContainer = relativeLayout3;
        this.searchItemTitle = textView2;
        this.textView = textView3;
        this.tvCta = appCompatTextView;
    }

    public static LayoutLineLinkDisplayItemBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutLineLinkDisplayItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LayoutLineLinkDisplayItemBinding bind(android.view.View view, Object obj) {
        return (LayoutLineLinkDisplayItemBinding) VI3TfJlk.bind(obj, view, R.layout.layout_line_link_display_item);
    }

    @Deprecated
    public static LayoutLineLinkDisplayItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutLineLinkDisplayItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_line_link_display_item, viewGroup, z10, obj);
    }

    public static LayoutLineLinkDisplayItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutLineLinkDisplayItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutLineLinkDisplayItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_line_link_display_item, null, false, obj);
    }
}
