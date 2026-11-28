package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytComboFooterBinding extends VI3TfJlk {
    public final TextView footerTv;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final RelativeLayout rlFooter;

    public LytComboFooterBinding(Object obj, android.view.View view, int i10, TextView textView, RelativeLayout relativeLayout) {
        super(obj, view, i10);
        this.footerTv = textView;
        this.rlFooter = relativeLayout;
    }

    public static LytComboFooterBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytComboFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LytComboFooterBinding bind(android.view.View view, Object obj) {
        return (LytComboFooterBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_combo_footer);
    }

    @Deprecated
    public static LytComboFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytComboFooterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_footer, viewGroup, z10, obj);
    }

    public static LytComboFooterBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytComboFooterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytComboFooterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_footer, null, false, obj);
    }
}
