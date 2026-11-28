package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ComboTableVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytComboTablePmlBinding extends VI3TfJlk {
    public final ConstraintLayout comboTablePmlParent;
    public final SFBaseImageView iconView;
    protected CustomAction mCustomAction;
    protected ComboTableVH mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final TextView nameTextView;
    public final android.view.View refresh;
    public final SFBaseImageView refreshIcon;
    public final TextView refreshText;
    public final TextView subtitleTextView;
    public final TextView titleTextView;

    public LytComboTablePmlBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, TextView textView, android.view.View view2, SFBaseImageView sFBaseImageView2, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.comboTablePmlParent = constraintLayout;
        this.iconView = sFBaseImageView;
        this.nameTextView = textView;
        this.refresh = view2;
        this.refreshIcon = sFBaseImageView2;
        this.refreshText = textView2;
        this.subtitleTextView = textView3;
        this.titleTextView = textView4;
    }

    public static LytComboTablePmlBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytComboTablePmlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ComboTableVH getHandler() {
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

    public abstract void setHandler(ComboTableVH comboTableVH);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static LytComboTablePmlBinding bind(android.view.View view, Object obj) {
        return (LytComboTablePmlBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_combo_table_pml);
    }

    @Deprecated
    public static LytComboTablePmlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytComboTablePmlBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_pml, viewGroup, z10, obj);
    }

    public static LytComboTablePmlBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytComboTablePmlBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytComboTablePmlBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_pml, null, false, obj);
    }
}
