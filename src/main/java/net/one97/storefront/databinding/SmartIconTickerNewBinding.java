package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SmartIconTickerNewBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final Group group;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final android.view.View view;
    public final SFRobotoTextView viewName;

    public SmartIconTickerNewBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Group group, android.view.View view2, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.group = group;
        this.view = view2;
        this.viewName = sFRobotoTextView;
    }

    public static SmartIconTickerNewBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SmartIconTickerNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static SmartIconTickerNewBinding bind(android.view.View view, Object obj) {
        return (SmartIconTickerNewBinding) VI3TfJlk.bind(obj, view, R.layout.smart_icon_ticker_new);
    }

    @Deprecated
    public static SmartIconTickerNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SmartIconTickerNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_icon_ticker_new, viewGroup, z10, obj);
    }

    public static SmartIconTickerNewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SmartIconTickerNewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SmartIconTickerNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_icon_ticker_new, null, false, obj);
    }
}
