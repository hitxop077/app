package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ComboTableVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytComboTableButtonBinding extends VI3TfJlk {
    public final LinearLayout comboTableButtonParent;
    public final SFBaseImageView imageView;
    protected CustomAction mCustomAction;
    protected ComboTableVH mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView textView;

    public LytComboTableButtonBinding(Object obj, View view, int i10, LinearLayout linearLayout, SFBaseImageView sFBaseImageView, TextView textView) {
        super(obj, view, i10);
        this.comboTableButtonParent = linearLayout;
        this.imageView = sFBaseImageView;
        this.textView = textView;
    }

    public static LytComboTableButtonBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytComboTableButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ComboTableVH comboTableVH);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static LytComboTableButtonBinding bind(View view, Object obj) {
        return (LytComboTableButtonBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_combo_table_button);
    }

    @Deprecated
    public static LytComboTableButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytComboTableButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_button, viewGroup, z10, obj);
    }

    public static LytComboTableButtonBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytComboTableButtonBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytComboTableButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_button, null, false, obj);
    }
}
