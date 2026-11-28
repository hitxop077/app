package net.one97.storefront.view.fragment;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.modal.grid.CJRGrid;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.view.adapter.SFSortBottomSheetAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFSortFilterFragment extends p562sd.W7Cnq5 {
    private static final String SORT_ARRAY = "sortData";
    private IGridResponseUpdateListener localGridUpdateListener = new IGridResponseUpdateListener() { // from class: net.one97.storefront.view.fragment.SFSortFilterFragment.1
        @Override // net.one97.storefront.listeners.IGridResponseUpdateListener
        public void onSortingSelected(CJRSortingKeys cJRSortingKeys) {
            SFSortFilterFragment.this.mGridResponseUpdateListener.onSortingSelected(cJRSortingKeys);
            SFSortFilterFragment.this.dismiss();
        }

        @Override // net.one97.storefront.listeners.IGridResponseUpdateListener
        public void onGridUpdate(String str, CJRGrid cJRGrid) {
        }
    };
    private BottomSheetBehavior.W7Cnq5 mBottomSheetBehaviorCallback = new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.storefront.view.fragment.SFSortFilterFragment.2
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View view, int i10) {
            if (i10 == 5) {
                SFSortFilterFragment.this.dismiss();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View view, float f10) {
        }
    };
    private IGridResponseUpdateListener mGridResponseUpdateListener;
    private ArrayList<CJRSortingKeys> mSortingKeys;

    public static Bundle getDataBundle(List<CJRSortingKeys> list) {
        Bundle bundle = new Bundle();
        try {
            bundle.putSerializable(SORT_ARRAY, (Serializable) list);
            return bundle;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return bundle;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupDialog$0(View view) {
        dismiss();
    }

    private void setupData(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.sortRecyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(new SFSortBottomSheetAdapter(this.mSortingKeys, this.localGridUpdateListener));
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.ordersf;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mSortingKeys = getArguments() != null ? (ArrayList) getArguments().getSerializable(SORT_ARRAY) : new ArrayList<>();
    }

    public void setItemClickListener(IGridResponseUpdateListener iGridResponseUpdateListener) {
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int i10) {
        super.setupDialog(dialog, i10);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewInflate = View.inflate(getContext(), R.layout.item_sort_bottomsheet, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.closeButton);
        dialog.setContentView(viewInflate);
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ((View) viewInflate.getParent()).getLayoutParams()).getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            ((BottomSheetBehavior) behavior).setBottomSheetCallback(this.mBottomSheetBehaviorCallback);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.fragment.AfGFIA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setupDialog$0(view);
            }
        });
        setupData(viewInflate);
    }
}
