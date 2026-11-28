package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytMarqueeBinding extends VI3TfJlk {
    public final View bgColorView;
    public final ImageView bgImage;
    public final ConstraintLayout marqueeContainer;
    public final RecyclerView marqueeRecyclerView;
    public final View touchOverlay;

    public LytMarqueeBinding(Object obj, View view, int i10, View view2, ImageView imageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, View view3) {
        super(obj, view, i10);
        this.bgColorView = view2;
        this.bgImage = imageView;
        this.marqueeContainer = constraintLayout;
        this.marqueeRecyclerView = recyclerView;
        this.touchOverlay = view3;
    }

    public static LytMarqueeBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytMarqueeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytMarqueeBinding bind(View view, Object obj) {
        return (LytMarqueeBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_marquee);
    }

    @Deprecated
    public static LytMarqueeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytMarqueeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_marquee, viewGroup, z10, obj);
    }

    public static LytMarqueeBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytMarqueeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytMarqueeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_marquee, null, false, obj);
    }
}
