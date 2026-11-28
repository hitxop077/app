package net.one97.paytm.dynamic.module.mall.emiSubvention.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.RFQ3AA8;
import java.text.DecimalFormat;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCart;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCartProduct;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRShoppingCart;
import net.one97.paytm.dynamic.module.mall.communicator.util.WeexSerializer;
import net.one97.paytm.dynamic.module.mall.emiSubvention.adapter.EMIOrderReviewAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class EMIOrderReviewFragment extends RFQ3AA8 {
    private static final String CART_DATA = "CART_DATA";
    private static final String PLAN_ID = "PLAN_ID";
    private static final String PLAN_INTERVAL = "PLAN_INTERVAL";
    private String cartResponse;
    private Double interval;
    private LinearLayout layout;
    private BottomSheetBehavior.W7Cnq5 mBottomSheetBehaviorCallback = new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.fragment.EMIOrderReviewFragment.1
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View view, float f10) {
            EMIOrderReviewFragment.this.setElevationOff();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View view, int i10) {
            if (i10 == 5) {
                EMIOrderReviewFragment.this.dismiss();
            }
            if (i10 == 3) {
                EMIOrderReviewFragment.this.setElevation();
            }
            if (i10 == 4) {
                EMIOrderReviewFragment.this.setElevationOff();
            }
        }
    };
    private String planId;

    public static Bundle getDataBundle(String str, String str2, Double d10) {
        Bundle bundle = new Bundle();
        bundle.putString(CART_DATA, str);
        bundle.putString(PLAN_ID, str2);
        bundle.putDouble(PLAN_INTERVAL, d10.doubleValue());
        return bundle;
    }

    private ArrayList<CJRCartProduct> getDataList(String str) {
        CJRCart cart;
        CJRShoppingCart cJRShoppingCart = (CJRShoppingCart) WeexSerializer.convertToPojo(str, CJRShoppingCart.class);
        return (cJRShoppingCart == null || (cart = cJRShoppingCart.getCart()) == null) ? new ArrayList<>() : cart.getCartItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupDialog$0(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setElevation() {
        this.layout.setElevation(8.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setElevationOff() {
        this.layout.setElevation(0.0f);
    }

    private void setupData(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.orderReviewRecyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((TextView) view.findViewById(R.id.planTxt)).setText(new DecimalFormat("##,##,##0").format(this.interval) + " Months EMI Plan");
        recyclerView.setAdapter(new EMIOrderReviewAdapter(getActivity(), getDataList(this.cartResponse), this.planId));
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.order;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.cartResponse = getArguments() != null ? getArguments().getString(CART_DATA) : "";
        this.planId = getArguments() != null ? getArguments().getString(PLAN_ID) : "";
        this.interval = Double.valueOf(getArguments() != null ? getArguments().getDouble(PLAN_INTERVAL) : 0.0d);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int i10) {
        super.setupDialog(dialog, i10);
        View viewInflate = View.inflate(getContext(), R.layout.custom_order_detail, null);
        this.layout = (LinearLayout) viewInflate.findViewById(R.id.emiOrderHeader);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.close_Bottom_sheet);
        dialog.setContentView(viewInflate);
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) ((View) viewInflate.getParent()).getLayoutParams()).getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            ((BottomSheetBehavior) behavior).setBottomSheetCallback(this.mBottomSheetBehaviorCallback);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.fragment.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setupDialog$0(view);
            }
        });
        setupData(viewInflate);
    }
}
