package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SingleTvItemBinding extends VI3TfJlk {
    public final TextView tvName;

    public SingleTvItemBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.tvName = textView;
    }

    public static SingleTvItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SingleTvItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SingleTvItemBinding bind(View view, Object obj) {
        return (SingleTvItemBinding) VI3TfJlk.bind(obj, view, R.layout.single_tv_item);
    }

    @Deprecated
    public static SingleTvItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SingleTvItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_tv_item, viewGroup, z10, obj);
    }

    public static SingleTvItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SingleTvItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SingleTvItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.single_tv_item, null, false, obj);
    }
}
