package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BottomSheetFragmentBinding extends VI3TfJlk {
    public final ConstraintLayout accSheetTitle;
    public final View bottomBarTransparentOverlay;
    public final FrameLayout contentFrame;
    public final SFBaseImageView divider;
    public final Group headerGroup;
    protected net.one97.storefront.modal.sfcommon.View mHeaderWidget;
    protected Item mHeaderWidgetItem;
    public final SFBaseImageView sliderCross;
    public final TextView sliderSubTitle;
    public final TextView sliderTitle;

    public BottomSheetFragmentBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, FrameLayout frameLayout, SFBaseImageView sFBaseImageView, Group group, SFBaseImageView sFBaseImageView2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.accSheetTitle = constraintLayout;
        this.bottomBarTransparentOverlay = view2;
        this.contentFrame = frameLayout;
        this.divider = sFBaseImageView;
        this.headerGroup = group;
        this.sliderCross = sFBaseImageView2;
        this.sliderSubTitle = textView;
        this.sliderTitle = textView2;
    }

    public static BottomSheetFragmentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BottomSheetFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public net.one97.storefront.modal.sfcommon.View getHeaderWidget() {
        return this.mHeaderWidget;
    }

    public Item getHeaderWidgetItem() {
        return this.mHeaderWidgetItem;
    }

    public abstract void setHeaderWidget(net.one97.storefront.modal.sfcommon.View view);

    public abstract void setHeaderWidgetItem(Item item);

    @Deprecated
    public static BottomSheetFragmentBinding bind(View view, Object obj) {
        return (BottomSheetFragmentBinding) VI3TfJlk.bind(obj, view, R.layout.bottom_sheet_fragment);
    }

    @Deprecated
    public static BottomSheetFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BottomSheetFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bottom_sheet_fragment, viewGroup, z10, obj);
    }

    public static BottomSheetFragmentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BottomSheetFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BottomSheetFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bottom_sheet_fragment, null, false, obj);
    }
}
