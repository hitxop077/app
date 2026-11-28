package net.one97.paytm.recharge.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class UtilityAutomaticListItemToBeGeneratedBinding extends VI3TfJlk {
    protected CJRAutomaticSubscriptionItemModel mItem;

    public UtilityAutomaticListItemToBeGeneratedBinding(Object obj, View view, int i10) {
        super(obj, view, i10);
    }

    public static UtilityAutomaticListItemToBeGeneratedBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UtilityAutomaticListItemToBeGeneratedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CJRAutomaticSubscriptionItemModel getItem() {
        return this.mItem;
    }

    public abstract void setItem(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel);

    @Deprecated
    public static UtilityAutomaticListItemToBeGeneratedBinding bind(View view, Object obj) {
        return (UtilityAutomaticListItemToBeGeneratedBinding) VI3TfJlk.bind(obj, view, SFMiYa.utility_automatic_list_item_to_be_generated);
    }

    @Deprecated
    public static UtilityAutomaticListItemToBeGeneratedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UtilityAutomaticListItemToBeGeneratedBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_to_be_generated, viewGroup, z10, obj);
    }

    public static UtilityAutomaticListItemToBeGeneratedBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UtilityAutomaticListItemToBeGeneratedBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UtilityAutomaticListItemToBeGeneratedBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_to_be_generated, null, false, obj);
    }
}
