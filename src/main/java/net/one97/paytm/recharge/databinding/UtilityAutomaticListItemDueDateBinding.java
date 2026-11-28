package net.one97.paytm.recharge.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class UtilityAutomaticListItemDueDateBinding extends VI3TfJlk {
    public final RoboTextView dueAmount;
    protected CJRAutomaticSubscriptionItemModel mItem;

    public UtilityAutomaticListItemDueDateBinding(Object obj, View view, int i10, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.dueAmount = roboTextView;
    }

    public static UtilityAutomaticListItemDueDateBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UtilityAutomaticListItemDueDateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CJRAutomaticSubscriptionItemModel getItem() {
        return this.mItem;
    }

    public abstract void setItem(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel);

    @Deprecated
    public static UtilityAutomaticListItemDueDateBinding bind(View view, Object obj) {
        return (UtilityAutomaticListItemDueDateBinding) VI3TfJlk.bind(obj, view, SFMiYa.utility_automatic_list_item_due_date);
    }

    @Deprecated
    public static UtilityAutomaticListItemDueDateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UtilityAutomaticListItemDueDateBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_due_date, viewGroup, z10, obj);
    }

    public static UtilityAutomaticListItemDueDateBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UtilityAutomaticListItemDueDateBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UtilityAutomaticListItemDueDateBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.utility_automatic_list_item_due_date, null, false, obj);
    }
}
