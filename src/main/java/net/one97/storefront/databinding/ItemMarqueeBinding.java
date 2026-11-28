package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemMarqueeBinding extends VI3TfJlk {
    public final LinearLayout itemContainer;
    public final ImageView itemIcon;
    public final TextView itemText;

    public ItemMarqueeBinding(Object obj, View view, int i10, LinearLayout linearLayout, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.itemContainer = linearLayout;
        this.itemIcon = imageView;
        this.itemText = textView;
    }

    public static ItemMarqueeBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemMarqueeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemMarqueeBinding bind(View view, Object obj) {
        return (ItemMarqueeBinding) VI3TfJlk.bind(obj, view, R.layout.item_marquee);
    }

    @Deprecated
    public static ItemMarqueeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemMarqueeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_marquee, viewGroup, z10, obj);
    }

    public static ItemMarqueeBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemMarqueeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemMarqueeBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_marquee, null, false, obj);
    }
}
