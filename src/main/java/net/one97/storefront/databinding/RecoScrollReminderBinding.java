package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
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
public abstract class RecoScrollReminderBinding extends VI3TfJlk {
    public final AppCompatImageView ivCta;
    public final SFBaseImageView ivRecco;
    public final LinearLayout llCta;
    public final LinearLayout llRecco;
    protected CustomAction mCustomAction;
    protected Boolean mDisableCTA;
    protected Boolean mDisableImages;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final AppCompatTextView tvCta;
    public final SFRobotoTextView tvReccoName;
    public final SFRobotoTextView tvReccoSubtitle;
    public final AppCompatTextView tvUserInital;

    public RecoScrollReminderBinding(Object obj, android.view.View view, int i10, AppCompatImageView appCompatImageView, SFBaseImageView sFBaseImageView, LinearLayout linearLayout, LinearLayout linearLayout2, AppCompatTextView appCompatTextView, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.ivCta = appCompatImageView;
        this.ivRecco = sFBaseImageView;
        this.llCta = linearLayout;
        this.llRecco = linearLayout2;
        this.tvCta = appCompatTextView;
        this.tvReccoName = sFRobotoTextView;
        this.tvReccoSubtitle = sFRobotoTextView2;
        this.tvUserInital = appCompatTextView2;
    }

    public static RecoScrollReminderBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static RecoScrollReminderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public Boolean getDisableCTA() {
        return this.mDisableCTA;
    }

    public Boolean getDisableImages() {
        return this.mDisableImages;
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

    public abstract void setDisableCTA(Boolean bool);

    public abstract void setDisableImages(Boolean bool);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static RecoScrollReminderBinding bind(android.view.View view, Object obj) {
        return (RecoScrollReminderBinding) VI3TfJlk.bind(obj, view, R.layout.reco_scroll_reminder);
    }

    @Deprecated
    public static RecoScrollReminderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (RecoScrollReminderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.reco_scroll_reminder, viewGroup, z10, obj);
    }

    public static RecoScrollReminderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static RecoScrollReminderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (RecoScrollReminderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.reco_scroll_reminder, null, false, obj);
    }
}
