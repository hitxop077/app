package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytComboTiBinding extends VI3TfJlk {
    public final View helperView;
    protected CustomAction mCustomAction;
    protected Integer mPosition;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final RecyclerView recyclerview;
    public final SFBaseImageView subtitleImage;
    public final TextView title;
    public final SFBaseImageView titleImage;

    public LytComboTiBinding(Object obj, View view, int i10, View view2, RecyclerView recyclerView, SFBaseImageView sFBaseImageView, TextView textView, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.helperView = view2;
        this.recyclerview = recyclerView;
        this.subtitleImage = sFBaseImageView;
        this.title = textView;
        this.titleImage = sFBaseImageView2;
    }

    public static LytComboTiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytComboTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setPosition(Integer num);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static LytComboTiBinding bind(View view, Object obj) {
        return (LytComboTiBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_combo_ti);
    }

    @Deprecated
    public static LytComboTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytComboTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_ti, viewGroup, z10, obj);
    }

    public static LytComboTiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytComboTiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytComboTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_ti, null, false, obj);
    }
}
