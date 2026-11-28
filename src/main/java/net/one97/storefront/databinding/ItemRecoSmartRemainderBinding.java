package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRecoSmartRemainderBinding extends VI3TfJlk {
    public final Barrier barrier;
    public final ConstraintLayout clRecco;
    public final Guideline glRight;
    public final SFBaseImageView ivCtaArrow;
    public final SFBaseImageView ivRecco;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final AppCompatTextView tvCta;
    public final SFRobotoTextView tvReccoName;
    public final SFRobotoTextView tvReccoSubtitle;
    public final AppCompatTextView tvUserInital;

    public ItemRecoSmartRemainderBinding(Object obj, android.view.View view, int i10, Barrier barrier, ConstraintLayout constraintLayout, Guideline guideline, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, AppCompatTextView appCompatTextView, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.barrier = barrier;
        this.clRecco = constraintLayout;
        this.glRight = guideline;
        this.ivCtaArrow = sFBaseImageView;
        this.ivRecco = sFBaseImageView2;
        this.tvCta = appCompatTextView;
        this.tvReccoName = sFRobotoTextView;
        this.tvReccoSubtitle = sFRobotoTextView2;
        this.tvUserInital = appCompatTextView2;
    }

    public static ItemRecoSmartRemainderBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRecoSmartRemainderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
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

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static ItemRecoSmartRemainderBinding bind(android.view.View view, Object obj) {
        return (ItemRecoSmartRemainderBinding) VI3TfJlk.bind(obj, view, R.layout.item_reco_smart_remainder);
    }

    @Deprecated
    public static ItemRecoSmartRemainderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRecoSmartRemainderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_smart_remainder, viewGroup, z10, obj);
    }

    public static ItemRecoSmartRemainderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRecoSmartRemainderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRecoSmartRemainderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_smart_remainder, null, false, obj);
    }
}
