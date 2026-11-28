package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SmartReccoItem;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRecoSmartRemainderV2Binding extends VI3TfJlk {
    public final Barrier barrier;
    public final ConstraintLayout clCta;
    public final ConstraintLayout clRecco;
    public final AppCompatTextView ctaAltLabel;
    public final SFBaseImageView ctaImgIcon;
    public final Guideline glRight;
    public final SFBaseImageView ivAltIcon;
    public final SFBaseImageView ivRecco;
    public final SFBaseImageView ivReccoOption;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected SmartReccoItem mReccoVh;
    protected View mView;
    public final RelativeLayout rlDesc;
    public final AppCompatTextView tvCta;
    public final TextView tvLabel;
    public final SFRobotoTextView tvReccoName;
    public final SFRobotoTextView tvReccoSubtitle;
    public final AppCompatTextView tvUserInital;

    public ItemRecoSmartRemainderV2Binding(Object obj, android.view.View view, int i10, Barrier barrier, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView, SFBaseImageView sFBaseImageView, Guideline guideline, SFBaseImageView sFBaseImageView2, SFBaseImageView sFBaseImageView3, SFBaseImageView sFBaseImageView4, RelativeLayout relativeLayout, AppCompatTextView appCompatTextView2, TextView textView, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, AppCompatTextView appCompatTextView3) {
        super(obj, view, i10);
        this.barrier = barrier;
        this.clCta = constraintLayout;
        this.clRecco = constraintLayout2;
        this.ctaAltLabel = appCompatTextView;
        this.ctaImgIcon = sFBaseImageView;
        this.glRight = guideline;
        this.ivAltIcon = sFBaseImageView2;
        this.ivRecco = sFBaseImageView3;
        this.ivReccoOption = sFBaseImageView4;
        this.rlDesc = relativeLayout;
        this.tvCta = appCompatTextView2;
        this.tvLabel = textView;
        this.tvReccoName = sFRobotoTextView;
        this.tvReccoSubtitle = sFRobotoTextView2;
        this.tvUserInital = appCompatTextView3;
    }

    public static ItemRecoSmartRemainderV2Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRecoSmartRemainderV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public SmartReccoItem getReccoVh() {
        return this.mReccoVh;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setReccoVh(SmartReccoItem smartReccoItem);

    public abstract void setView(View view);

    @Deprecated
    public static ItemRecoSmartRemainderV2Binding bind(android.view.View view, Object obj) {
        return (ItemRecoSmartRemainderV2Binding) VI3TfJlk.bind(obj, view, R.layout.item_reco_smart_remainder_v2);
    }

    @Deprecated
    public static ItemRecoSmartRemainderV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRecoSmartRemainderV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_smart_remainder_v2, viewGroup, z10, obj);
    }

    public static ItemRecoSmartRemainderV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRecoSmartRemainderV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRecoSmartRemainderV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_smart_remainder_v2, null, false, obj);
    }
}
