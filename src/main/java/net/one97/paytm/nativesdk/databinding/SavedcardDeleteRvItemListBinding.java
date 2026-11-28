package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SavedcardDeleteRvItemListBinding extends VI3TfJlk {
    public final RadioButton rbSavecardDeleteFeedback;
    public final View vBelowItem;

    public SavedcardDeleteRvItemListBinding(Object obj, View view, int i10, RadioButton radioButton, View view2) {
        super(obj, view, i10);
        this.rbSavecardDeleteFeedback = radioButton;
        this.vBelowItem = view2;
    }

    public static SavedcardDeleteRvItemListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SavedcardDeleteRvItemListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SavedcardDeleteRvItemListBinding bind(View view, Object obj) {
        return (SavedcardDeleteRvItemListBinding) VI3TfJlk.bind(obj, view, R.layout.savedcard_delete_rv_item_list);
    }

    @Deprecated
    public static SavedcardDeleteRvItemListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SavedcardDeleteRvItemListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.savedcard_delete_rv_item_list, viewGroup, z10, obj);
    }

    public static SavedcardDeleteRvItemListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SavedcardDeleteRvItemListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SavedcardDeleteRvItemListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.savedcard_delete_rv_item_list, null, false, obj);
    }
}
