package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LytCustomSeekbarBinding extends VI3TfJlk {
    public final SeekBar customSeekbar;
    protected CustomAction mCustomAction;
    protected View mView;

    public LytCustomSeekbarBinding(Object obj, android.view.View view, int i10, SeekBar seekBar) {
        super(obj, view, i10);
        this.customSeekbar = seekBar;
    }

    public static LytCustomSeekbarBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytCustomSeekbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setView(View view);

    @Deprecated
    public static LytCustomSeekbarBinding bind(android.view.View view, Object obj) {
        return (LytCustomSeekbarBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_custom_seekbar);
    }

    @Deprecated
    public static LytCustomSeekbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytCustomSeekbarBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_custom_seekbar, viewGroup, z10, obj);
    }

    public static LytCustomSeekbarBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytCustomSeekbarBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytCustomSeekbarBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_custom_seekbar, null, false, obj);
    }
}
