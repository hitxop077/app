package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TextHeaderBinding extends VI3TfJlk {
    public final View background;
    public final Barrier endBarrier;
    public final TextView header;
    public final ConstraintLayout headerCContainer;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final AppCompatTextView viewAll;

    public TextHeaderBinding(Object obj, View view, int i10, View view2, Barrier barrier, TextView textView, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.background = view2;
        this.endBarrier = barrier;
        this.header = textView;
        this.headerCContainer = constraintLayout;
        this.viewAll = appCompatTextView;
    }

    public static TextHeaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static TextHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static TextHeaderBinding bind(View view, Object obj) {
        return (TextHeaderBinding) VI3TfJlk.bind(obj, view, R.layout.text_header);
    }

    @Deprecated
    public static TextHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (TextHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.text_header, viewGroup, z10, obj);
    }

    public static TextHeaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static TextHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (TextHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.text_header, null, false, obj);
    }
}
