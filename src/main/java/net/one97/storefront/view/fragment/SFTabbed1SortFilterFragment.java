package net.one97.storefront.view.fragment;

import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.modal.grid.CJRGrid;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.view.adapter.Tabed1SortBottomSheetAdapter;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lnet/one97/storefront/view/fragment/SFTabbed1SortFilterFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/view/View;", "bottomSheetView", "contentView", "", "setupData", "(Landroid/view/View;Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "gridResponseUpdateListener", "setItemClickListener", "(Lnet/one97/storefront/listeners/IGridResponseUpdateListener;)V", "getTheme", "()I", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/grid/CJRSortingKeys;", "Lkotlin/collections/ArrayList;", "mSortingKeys", "Ljava/util/ArrayList;", "mGridResponseUpdateListener", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "localGridUpdateListener", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "mBottomSheetBehaviorCallback", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTabbed1SortFilterFragment extends p562sd.W7Cnq5 {
    private static CustomAction customAction;
    private final IGridResponseUpdateListener localGridUpdateListener = new IGridResponseUpdateListener() { // from class: net.one97.storefront.view.fragment.SFTabbed1SortFilterFragment$localGridUpdateListener$1
        @Override // net.one97.storefront.listeners.IGridResponseUpdateListener
        public void onGridUpdate(String url, CJRGrid gridResponse) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(gridResponse, "gridResponse");
        }

        @Override // net.one97.storefront.listeners.IGridResponseUpdateListener
        public void onSortingSelected(CJRSortingKeys item) {
            Intrinsics.checkNotNullParameter(item, "item");
            IGridResponseUpdateListener iGridResponseUpdateListener = this.this$0.mGridResponseUpdateListener;
            Intrinsics.checkNotNull(iGridResponseUpdateListener);
            iGridResponseUpdateListener.onSortingSelected(item);
            this.this$0.dismiss();
        }
    };
    private final BottomSheetBehavior.W7Cnq5 mBottomSheetBehaviorCallback = new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.storefront.view.fragment.SFTabbed1SortFilterFragment$mBottomSheetBehaviorCallback$1
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (newState == 5) {
                this.this$0.dismiss();
            }
        }
    };
    private IGridResponseUpdateListener mGridResponseUpdateListener;
    private ArrayList<CJRSortingKeys> mSortingKeys;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String SORT_ARRAY = "sortData";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bJ\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/view/fragment/SFTabbed1SortFilterFragment$Companion;", "", "<init>", "()V", "SORT_ARRAY", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getDataBundle", "Landroid/os/Bundle;", "mSortingKeys", "", "Lnet/one97/storefront/modal/grid/CJRSortingKeys;", "setCustomAction", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle getDataBundle(List<? extends CJRSortingKeys> mSortingKeys) {
            Bundle bundle = new Bundle();
            try {
                bundle.putSerializable(SFTabbed1SortFilterFragment.SORT_ARRAY, (Serializable) mSortingKeys);
                return bundle;
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return bundle;
            }
        }

        public final void setCustomAction(CustomAction customAction) {
            SFTabbed1SortFilterFragment.customAction = customAction;
        }

        private Companion() {
        }
    }

    private final void setupData(View bottomSheetView, View contentView) {
        boolean zIsDarkModeEnabled = CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction);
        Dialog dialog = getDialog();
        ViewGroup viewGroup = dialog != null ? (ViewGroup) dialog.findViewById(R.id.design_bottom_sheet) : null;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
        viewGroup.setBackgroundTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(viewGroup.getContext(), R.color.sf_transparent)));
        if (zIsDarkModeEnabled) {
            bottomSheetView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), R.drawable.sf_dark_bottom_sheet));
        } else {
            bottomSheetView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), R.drawable.sf_slider_bottom_sheet_bg));
        }
        RecyclerView recyclerView = (RecyclerView) contentView.findViewById(R.id.sortRecyclerview);
        CommonViewBindings.setTitleTextThemeWithoutFontChange((TextView) contentView.findViewById(R.id.sorttv), customAction);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(new Tabed1SortBottomSheetAdapter(this.mSortingKeys, this.localGridUpdateListener, customAction));
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.ordersf;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        ArrayList<CJRSortingKeys> arrayList;
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            Bundle bundleRequireArguments = requireArguments();
            Intrinsics.checkNotNull(bundleRequireArguments);
            arrayList = (ArrayList) bundleRequireArguments.getSerializable(SORT_ARRAY);
        } else {
            arrayList = new ArrayList<>();
        }
        this.mSortingKeys = arrayList;
    }

    public final void setItemClickListener(IGridResponseUpdateListener gridResponseUpdateListener) {
        this.mGridResponseUpdateListener = gridResponseUpdateListener;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewInflate = View.inflate(getContext(), R.layout.tabbed1_item_sort_bottomsheet, null);
        viewInflate.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), R.color.transparent));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.closeButton);
        CommonViewBindings.tabbedSortClose(imageView, customAction);
        dialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ViewGroup.LayoutParams layoutParams = ((View) parent).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            ((BottomSheetBehavior) behavior).setBottomSheetCallback(this.mBottomSheetBehaviorCallback);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.fragment.YcaGN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
        View viewFindViewById = viewInflate.findViewById(R.id.bottom_sheet);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Intrinsics.checkNotNull(viewInflate);
        setupData(viewFindViewById, viewInflate);
    }
}
