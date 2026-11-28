package net.one97.paytm.recharge.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class UtilityAutomaticListItemLastBillPaidBinding extends VI3TfJlk {
    protected CJRAutomaticSubscriptionItemModel mItem;
    public final TextView txtLastBillPaid;

    public UtilityAutomaticListItemLastBillPaidBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.txtLastBillPaid = textView;
    }

    public static UtilityAutomaticListItemLastBillPaidBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UtilityAutomaticListItemLastBillPaidBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CJRAutomaticSubscriptionItemModel getItem() {
        return this.mItem;
    }

    public abstract void setItem(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel);

    @Deprecated
    public static UtilityAutomaticListItemLastBillPaidBinding bind(View view, Object obj) {
        return (UtilityAutomaticListItemLastBillPaidBinding) VI3TfJlk.bind(obj, view, SFMiYa.utility_automatic_list_item_last_bill_paid);
    }

    @Deprecated
    public static UtilityAutomaticListItemLastBillPaidBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UtilityAutomaticListItemLastBillPaidBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_last_bill_paid, viewGroup, z10, obj);
    }

    public static UtilityAutomaticListItemLastBillPaidBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UtilityAutomaticListItemLastBillPaidBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UtilityAutomaticListItemLastBillPaidBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_last_bill_paid, null, false, obj);
    }
}
