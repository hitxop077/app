package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItemPillBinding extends VI3TfJlk {
    public final LinearLayout accItemPill;
    public final SFRobotoTextView label;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected String mImageUrl;
    protected Boolean mIsLeftTextBold;
    protected Boolean mIsRightTextBold;
    protected Boolean mIsSubView;
    protected Item mItem;
    protected String mLeftText;
    protected Integer mPosition;
    protected String mRightText;
    protected View mView;
    public final SFRobotoTextView name;
    public final SFBaseImageView thumbnail;

    public ItemPillBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.accItemPill = linearLayout;
        this.label = sFRobotoTextView;
        this.name = sFRobotoTextView2;
        this.thumbnail = sFBaseImageView;
    }

    public static ItemPillBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemPillBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public Boolean getIsLeftTextBold() {
        return this.mIsLeftTextBold;
    }

    public Boolean getIsRightTextBold() {
        return this.mIsRightTextBold;
    }

    public Boolean getIsSubView() {
        return this.mIsSubView;
    }

    public Item getItem() {
        return this.mItem;
    }

    public String getLeftText() {
        return this.mLeftText;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public String getRightText() {
        return this.mRightText;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setImageUrl(String str);

    public abstract void setIsLeftTextBold(Boolean bool);

    public abstract void setIsRightTextBold(Boolean bool);

    public abstract void setIsSubView(Boolean bool);

    public abstract void setItem(Item item);

    public abstract void setLeftText(String str);

    public abstract void setPosition(Integer num);

    public abstract void setRightText(String str);

    public abstract void setView(View view);

    @Deprecated
    public static ItemPillBinding bind(android.view.View view, Object obj) {
        return (ItemPillBinding) VI3TfJlk.bind(obj, view, R.layout.item_pill);
    }

    @Deprecated
    public static ItemPillBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemPillBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_pill, viewGroup, z10, obj);
    }

    public static ItemPillBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemPillBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemPillBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_pill, null, false, obj);
    }
}
