package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DesignCustomBottomSheetDialogBinding extends VI3TfJlk {
    public final FrameLayout container;
    public final CoordinatorLayout coordinator;
    public final FrameLayout designBottomSheet;
    public final View touchOutside;

    public DesignCustomBottomSheetDialogBinding(Object obj, View view, int i10, FrameLayout frameLayout, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout2, View view2) {
        super(obj, view, i10);
        this.container = frameLayout;
        this.coordinator = coordinatorLayout;
        this.designBottomSheet = frameLayout2;
        this.touchOutside = view2;
    }

    public static DesignCustomBottomSheetDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DesignCustomBottomSheetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DesignCustomBottomSheetDialogBinding bind(View view, Object obj) {
        return (DesignCustomBottomSheetDialogBinding) VI3TfJlk.bind(obj, view, R.layout.design_custom_bottom_sheet_dialog);
    }

    @Deprecated
    public static DesignCustomBottomSheetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DesignCustomBottomSheetDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.design_custom_bottom_sheet_dialog, viewGroup, z10, obj);
    }

    public static DesignCustomBottomSheetDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DesignCustomBottomSheetDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DesignCustomBottomSheetDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.design_custom_bottom_sheet_dialog, null, false, obj);
    }
}
