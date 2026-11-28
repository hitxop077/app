package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class InstrumentShimmerItemBinding extends VI3TfJlk {
    public final FrameLayout firstRow;
    public final FrameLayout imageContainer;

    public InstrumentShimmerItemBinding(Object obj, View view, int i10, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(obj, view, i10);
        this.firstRow = frameLayout;
        this.imageContainer = frameLayout2;
    }

    public static InstrumentShimmerItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static InstrumentShimmerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static InstrumentShimmerItemBinding bind(View view, Object obj) {
        return (InstrumentShimmerItemBinding) VI3TfJlk.bind(obj, view, R.layout.instrument_shimmer_item);
    }

    @Deprecated
    public static InstrumentShimmerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (InstrumentShimmerItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.instrument_shimmer_item, viewGroup, z10, obj);
    }

    public static InstrumentShimmerItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static InstrumentShimmerItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (InstrumentShimmerItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.instrument_shimmer_item, null, false, obj);
    }
}
