package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemActionModelTextBinding extends VI3TfJlk {
    public final ConstraintLayout actionModelContainer;
    public final SFBaseImageView imageView2;
    protected SFActionModel mActionModel;
    protected CustomAction mCustomAction;
    public final TextView tvRecoDismiss;
    public final View vDivider;

    public ItemActionModelTextBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, TextView textView, View view2) {
        super(obj, view, i10);
        this.actionModelContainer = constraintLayout;
        this.imageView2 = sFBaseImageView;
        this.tvRecoDismiss = textView;
        this.vDivider = view2;
    }

    public static ItemActionModelTextBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemActionModelTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFActionModel getActionModel() {
        return this.mActionModel;
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public abstract void setActionModel(SFActionModel sFActionModel);

    public abstract void setCustomAction(CustomAction customAction);

    @Deprecated
    public static ItemActionModelTextBinding bind(View view, Object obj) {
        return (ItemActionModelTextBinding) VI3TfJlk.bind(obj, view, R.layout.item_action_model_text);
    }

    @Deprecated
    public static ItemActionModelTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemActionModelTextBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_action_model_text, viewGroup, z10, obj);
    }

    public static ItemActionModelTextBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemActionModelTextBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemActionModelTextBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_action_model_text, null, false, obj);
    }
}
