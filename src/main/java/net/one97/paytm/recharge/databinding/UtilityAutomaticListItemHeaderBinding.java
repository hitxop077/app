package net.one97.paytm.recharge.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.automatic.widgets.CJRAutomaticDisabledView;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class UtilityAutomaticListItemHeaderBinding extends VI3TfJlk {
    public final CJRAutomaticDisabledView disabled;
    public final ImageView icon;
    protected CJRAutomaticSubscriptionItemModel mItem;
    public final TextView number;
    public final TextView operatorName;

    public UtilityAutomaticListItemHeaderBinding(Object obj, View view, int i10, CJRAutomaticDisabledView cJRAutomaticDisabledView, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.disabled = cJRAutomaticDisabledView;
        this.icon = imageView;
        this.number = textView;
        this.operatorName = textView2;
    }

    public static UtilityAutomaticListItemHeaderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UtilityAutomaticListItemHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CJRAutomaticSubscriptionItemModel getItem() {
        return this.mItem;
    }

    public abstract void setItem(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel);

    @Deprecated
    public static UtilityAutomaticListItemHeaderBinding bind(View view, Object obj) {
        return (UtilityAutomaticListItemHeaderBinding) VI3TfJlk.bind(obj, view, SFMiYa.utility_automatic_list_item_header);
    }

    @Deprecated
    public static UtilityAutomaticListItemHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UtilityAutomaticListItemHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_header, viewGroup, z10, obj);
    }

    public static UtilityAutomaticListItemHeaderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UtilityAutomaticListItemHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UtilityAutomaticListItemHeaderBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_header, null, false, obj);
    }
}
