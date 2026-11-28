package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RecoBottomSheetBinding extends VI3TfJlk {
    public final ConstraintLayout clRecoBottomSheet;
    public final ConstraintLayout errorBannerContainer;
    public final ImageView errorIcon;
    public final TextView errorMessage;
    protected Item mItem;
    public final TextView recoDismissCancel;
    public final RecyclerView rvDismissActions;

    public RecoBottomSheetBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, TextView textView2, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.clRecoBottomSheet = constraintLayout;
        this.errorBannerContainer = constraintLayout2;
        this.errorIcon = imageView;
        this.errorMessage = textView;
        this.recoDismissCancel = textView2;
        this.rvDismissActions = recyclerView;
    }

    public static RecoBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static RecoBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setItem(Item item);

    @Deprecated
    public static RecoBottomSheetBinding bind(View view, Object obj) {
        return (RecoBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.reco_bottom_sheet);
    }

    @Deprecated
    public static RecoBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (RecoBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.reco_bottom_sheet, viewGroup, z10, obj);
    }

    public static RecoBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static RecoBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (RecoBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.reco_bottom_sheet, null, false, obj);
    }
}
