package net.one97.storefront.customviews;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.KpPYc30;
import java.util.ArrayList;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFCartFluxActions;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.common.NetworkUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.FragmentVsVariantBottomSheetBinding;
import net.one97.storefront.listeners.VSVariantBottomSheetRVAdapterListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.navigator.VariantBottomSheetNavigator;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.view.adapter.BottomSheetRVAdapter;
import net.one97.storefront.view.viewmodel.VariantBottomSheetViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VSVariantBottomSheetFragment extends p562sd.W7Cnq5 implements SFCartFluxActions, VSVariantBottomSheetRVAdapterListener, VariantBottomSheetNavigator {
    private FragmentVsVariantBottomSheetBinding mBinder;
    private BottomSheetRVAdapter mRVAdapter;
    private VariantBottomSheetViewModel mViewModel;
    private SFFluxManager sfFluxManager = new SFFluxManager(this);
    Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: net.one97.storefront.customviews.VSVariantBottomSheetFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || TextUtils.isEmpty(intent.getAction())) {
                return;
            }
            String action = intent.getAction();
            action.getClass();
            switch (action) {
                case "onsuccess.cart.update":
                    VSVariantBottomSheetFragment.this.mBinder.progressBar.setVisibility(8);
                    VSVariantBottomSheetFragment.this.mRVAdapter.notifyDataSetChanged();
                    break;
                case "onstart.cart.uppdate":
                    VSVariantBottomSheetFragment.this.mBinder.progressBar.setVisibility(0);
                    break;
                case "onfailed.cart.update":
                    VSVariantBottomSheetFragment.this.mBinder.progressBar.setVisibility(8);
                    break;
            }
        }
    };

    private void initRecyclerView() {
        this.mViewModel.getVariantItems().clear();
        BottomSheetRVAdapter bottomSheetRVAdapter = new BottomSheetRVAdapter(false);
        this.mRVAdapter = bottomSheetRVAdapter;
        bottomSheetRVAdapter.setVerticalListener(this);
        this.mBinder.variantRV.setAdapter(this.mRVAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$failedCartUpdate$3() {
        this.mBinder.progressBar.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setClicks$0(View view) {
        dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setClicks$1(View view) {
        dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startCartUpdate$2() {
        this.mBinder.progressBar.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$successCartUpdate$4() {
        this.mBinder.progressBar.setVisibility(8);
        this.mRVAdapter.notifyDataSetChanged();
    }

    private void loadSheet() {
        if (NetworkUtils.isNetworkAvailable(getContext())) {
            this.mViewModel.loadSheet();
        } else {
            dismissAllowingStateLoss();
        }
    }

    private void registerReceiver() {
        this.sfFluxManager.subscribe();
    }

    private void setClicks() {
        this.mBinder.getRoot().findViewById(R.id.crossIcon).setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.customviews.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setClicks$0(view);
            }
        });
        this.mBinder.getRoot().findViewById(R.id.doneBtn).setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.customviews.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setClicks$1(view);
            }
        });
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void failedCartUpdate() {
        this.mainThreadHandler.post(new Runnable() { // from class: net.one97.storefront.customviews.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$failedCartUpdate$3();
            }
        });
    }

    @Override // net.one97.storefront.listeners.VSVariantBottomSheetRVAdapterListener
    public ArrayList<CJRGridProduct> getProducts() {
        return (ArrayList) this.mViewModel.getVariantItems();
    }

    @Override // net.one97.storefront.listeners.VSVariantBottomSheetRVAdapterListener
    public boolean isItemInStock() {
        return this.mViewModel.isItemInStock();
    }

    @Override // net.one97.storefront.listeners.ICartClickListener
    public void onAddToCartClick(int i10) {
        if (this.mViewModel != null) {
            GaHandler.getInstance().fireAddToCartEvent(this.mViewModel.getProduct());
            this.mViewModel.onAddToCart(i10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentVsVariantBottomSheetBinding fragmentVsVariantBottomSheetBinding = (FragmentVsVariantBottomSheetBinding) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, R.layout.fragment_vs_variant_bottom_sheet, viewGroup, false);
        this.mBinder = fragmentVsVariantBottomSheetBinding;
        return fragmentVsVariantBottomSheetBinding.getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.sfFluxManager.stopSubscribe();
        super.onDestroyView();
    }

    @Override // net.one97.storefront.navigator.BaseNavigator
    public void onFailed(Throwable th2) {
        this.mBinder.progressBar.setVisibility(8);
    }

    @Override // net.one97.storefront.navigator.BaseNavigator
    public void onProgress() {
        this.mBinder.progressBar.setVisibility(0);
    }

    @Override // net.one97.storefront.listeners.ICartClickListener
    public void onRemoveFromCartClick(int i10) {
        this.mViewModel.onRemoveFromCart(i10);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        VariantBottomSheetViewModel variantBottomSheetViewModel = (VariantBottomSheetViewModel) new KpPYc30(this).eszJ2B0a(VariantBottomSheetViewModel.class);
        this.mViewModel = variantBottomSheetViewModel;
        variantBottomSheetViewModel.setNavigator((VariantBottomSheetNavigator) this);
        this.mViewModel.setData(getArguments());
        setClicks();
        ImageUtility.loadDrawablePlaceholderAsync(this.mBinder.varianrIV, requireContext(), R.drawable.picasso_default_placeholder);
        initRecyclerView();
        registerReceiver();
        loadSheet();
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void startCartUpdate() {
        this.mainThreadHandler.post(new Runnable() { // from class: net.one97.storefront.customviews.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$startCartUpdate$2();
            }
        });
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void successCartUpdate() {
        this.mainThreadHandler.post(new Runnable() { // from class: net.one97.storefront.customviews.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$successCartUpdate$4();
            }
        });
    }

    @Override // net.one97.storefront.navigator.BaseNavigator
    public void onSuccess(ArrayList<CJRGridProduct> arrayList) {
        this.mBinder.progressBar.setVisibility(8);
        ViewUtils.loadImage(this.mViewModel.getProductImage(), this.mBinder.varianrIV, R.drawable.picasso_default_placeholder);
        this.mBinder.variantNameTV.setText(this.mViewModel.getProductName());
        this.mBinder.doneBtn.setVisibility(0);
        this.mRVAdapter.updateAdapter(arrayList);
    }

    @Override // net.one97.storefront.client.internal.SFCartFluxActions
    public void updateSF() {
    }
}
