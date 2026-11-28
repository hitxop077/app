package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.SmartRemainderVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemReco4xRvBinding extends VI3TfJlk {
    public final RecyclerView accExpandGroup4x;
    public final ConstraintLayout accMainLayout;
    public final Gyx10a headerViewStub;
    protected CustomAction mCustomAction;
    protected SmartRemainderVH mHandler;
    protected Boolean mIsCollapsed;
    protected Boolean mShowMoreVisibility;
    protected View mView;
    public final TextView reccoTitle;
    public final LinearLayout scrollIndicator;
    public final AppCompatTextView showMore;

    public ItemReco4xRvBinding(Object obj, android.view.View view, int i10, RecyclerView recyclerView, ConstraintLayout constraintLayout, Gyx10a gyx10a, TextView textView, LinearLayout linearLayout, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.accExpandGroup4x = recyclerView;
        this.accMainLayout = constraintLayout;
        this.headerViewStub = gyx10a;
        this.reccoTitle = textView;
        this.scrollIndicator = linearLayout;
        this.showMore = appCompatTextView;
    }

    public static ItemReco4xRvBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemReco4xRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SmartRemainderVH getHandler() {
        return this.mHandler;
    }

    public Boolean getIsCollapsed() {
        return this.mIsCollapsed;
    }

    public Boolean getShowMoreVisibility() {
        return this.mShowMoreVisibility;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SmartRemainderVH smartRemainderVH);

    public abstract void setIsCollapsed(Boolean bool);

    public abstract void setShowMoreVisibility(Boolean bool);

    public abstract void setView(View view);

    @Deprecated
    public static ItemReco4xRvBinding bind(android.view.View view, Object obj) {
        return (ItemReco4xRvBinding) VI3TfJlk.bind(obj, view, R.layout.item_reco_4x_rv);
    }

    @Deprecated
    public static ItemReco4xRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemReco4xRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_4x_rv, viewGroup, z10, obj);
    }

    public static ItemReco4xRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemReco4xRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemReco4xRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_4x_rv, null, false, obj);
    }
}
