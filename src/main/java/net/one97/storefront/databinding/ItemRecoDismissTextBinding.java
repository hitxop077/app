package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRecoDismissTextBinding extends VI3TfJlk {
    public final View alphaLayer;
    public final SFBaseImageView imageView2;
    protected CustomAction mCustomAction;
    protected DismissRecoAction mDismissAction;
    public final SFBaseImageView progressIndicator;
    public final ConstraintLayout recoDismissContainer;
    public final TextView tvRecoDismiss;
    public final View vDivider;

    public ItemRecoDismissTextBinding(Object obj, View view, int i10, View view2, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, ConstraintLayout constraintLayout, TextView textView, View view3) {
        super(obj, view, i10);
        this.alphaLayer = view2;
        this.imageView2 = sFBaseImageView;
        this.progressIndicator = sFBaseImageView2;
        this.recoDismissContainer = constraintLayout;
        this.tvRecoDismiss = textView;
        this.vDivider = view3;
    }

    public static ItemRecoDismissTextBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRecoDismissTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public DismissRecoAction getDismissAction() {
        return this.mDismissAction;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setDismissAction(DismissRecoAction dismissRecoAction);

    @Deprecated
    public static ItemRecoDismissTextBinding bind(View view, Object obj) {
        return (ItemRecoDismissTextBinding) VI3TfJlk.bind(obj, view, R.layout.item_reco_dismiss_text);
    }

    @Deprecated
    public static ItemRecoDismissTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRecoDismissTextBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_dismiss_text, viewGroup, z10, obj);
    }

    public static ItemRecoDismissTextBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRecoDismissTextBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRecoDismissTextBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_reco_dismiss_text, null, false, obj);
    }
}
