package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LytCard2xnChildBinding extends VI3TfJlk {
    protected CustomAction mCustomAction;
    protected Integer mPosition;
    public final RecyclerView recyclerview;

    public LytCard2xnChildBinding(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.recyclerview = recyclerView;
    }

    public static LytCard2xnChildBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytCard2xnChildBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static LytCard2xnChildBinding bind(View view, Object obj) {
        return (LytCard2xnChildBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_card_2xn_child);
    }

    @Deprecated
    public static LytCard2xnChildBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytCard2xnChildBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_card_2xn_child, viewGroup, z10, obj);
    }

    public static LytCard2xnChildBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytCard2xnChildBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytCard2xnChildBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_card_2xn_child, null, false, obj);
    }
}
