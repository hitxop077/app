package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytComboTableRootBinding extends VI3TfJlk {
    public final LinearLayout accLlParent;
    public final TextView footerTv;
    public final LytComboTiBinding llLeft;
    public final LytComboTiBinding llRight;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mLeftview;
    protected View mRightview;
    protected View mView;

    public LytComboTableRootBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, TextView textView, LytComboTiBinding lytComboTiBinding, LytComboTiBinding lytComboTiBinding2) {
        super(obj, view, i10);
        this.accLlParent = linearLayout;
        this.footerTv = textView;
        this.llLeft = lytComboTiBinding;
        this.llRight = lytComboTiBinding2;
    }

    public static LytComboTableRootBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytComboTableRootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public View getLeftview() {
        return this.mLeftview;
    }

    public View getRightview() {
        return this.mRightview;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setLeftview(View view);

    public abstract void setRightview(View view);

    public abstract void setView(View view);

    @Deprecated
    public static LytComboTableRootBinding bind(android.view.View view, Object obj) {
        return (LytComboTableRootBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_combo_table_root);
    }

    @Deprecated
    public static LytComboTableRootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytComboTableRootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_root, viewGroup, z10, obj);
    }

    public static LytComboTableRootBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytComboTableRootBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytComboTableRootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_root, null, false, obj);
    }
}
