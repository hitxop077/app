package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytViewAllBottomBinding extends VI3TfJlk {
    public final ConstraintLayout accViewAllBottomContainer;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final SFBaseImageView viewAllBottomIcon;
    public final TextView viewAllBottomText;

    public LytViewAllBottomBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, TextView textView) {
        super(obj, view, i10);
        this.accViewAllBottomContainer = constraintLayout;
        this.viewAllBottomIcon = sFBaseImageView;
        this.viewAllBottomText = textView;
    }

    public static LytViewAllBottomBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytViewAllBottomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static LytViewAllBottomBinding bind(android.view.View view, Object obj) {
        return (LytViewAllBottomBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_view_all_bottom);
    }

    @Deprecated
    public static LytViewAllBottomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytViewAllBottomBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_view_all_bottom, viewGroup, z10, obj);
    }

    public static LytViewAllBottomBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytViewAllBottomBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytViewAllBottomBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_view_all_bottom, null, false, obj);
    }
}
