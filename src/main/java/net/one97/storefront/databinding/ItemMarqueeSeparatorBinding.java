package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemMarqueeSeparatorBinding extends VI3TfJlk {
    public final FrameLayout separatorContainer;
    public final ImageView separatorIcon;
    public final Space separatorSpace;

    public ItemMarqueeSeparatorBinding(Object obj, View view, int i10, FrameLayout frameLayout, ImageView imageView, Space space) {
        super(obj, view, i10);
        this.separatorContainer = frameLayout;
        this.separatorIcon = imageView;
        this.separatorSpace = space;
    }

    public static ItemMarqueeSeparatorBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemMarqueeSeparatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemMarqueeSeparatorBinding bind(View view, Object obj) {
        return (ItemMarqueeSeparatorBinding) VI3TfJlk.bind(obj, view, R.layout.item_marquee_separator);
    }

    @Deprecated
    public static ItemMarqueeSeparatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemMarqueeSeparatorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_marquee_separator, viewGroup, z10, obj);
    }

    public static ItemMarqueeSeparatorBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemMarqueeSeparatorBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemMarqueeSeparatorBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_marquee_separator, null, false, obj);
    }
}
