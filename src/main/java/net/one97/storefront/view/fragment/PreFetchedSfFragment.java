package net.one97.storefront.view.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFRVAdapterV2;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.databinding.SfPrefetchedFragmentBinding;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u0015J\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u0015J\u0013\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lnet/one97/storefront/view/fragment/PreFetchedSfFragment;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "showLoader", "hideLoader", "showNoNetwork", "hideNoNetwork", "showErrorLayout", "", "isLoaderVisible", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "isHeaderSFSupported", "onBackPressSFSupported", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "getVerticalAdapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "Lnet/one97/storefront/databinding/SfPrefetchedFragmentBinding;", "binding", "Lnet/one97/storefront/databinding/SfPrefetchedFragmentBinding;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "customAdapter", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreFetchedSfFragment extends SFBaseFragment {
    public static final int $stable = 8;
    private SfPrefetchedFragmentBinding binding;
    private SFRVHybridAdapter<RecyclerView.GMtmhHQ> customAdapter = new SFRVAdapterV2(null, 1, 0 == true ? 1 : 0);

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new SFDataObserver() { // from class: net.one97.storefront.view.fragment.PreFetchedSfFragment.getDataObserver.1
            @Override // net.one97.storefront.client.SFDataObserver
            public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
            }
        };
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        SfPrefetchedFragmentBinding sfPrefetchedFragmentBinding = this.binding;
        if (sfPrefetchedFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfPrefetchedFragmentBinding = null;
        }
        RecyclerView sfPrefetchList = sfPrefetchedFragmentBinding.sfPrefetchList;
        Intrinsics.checkNotNullExpressionValue(sfPrefetchList, "sfPrefetchList");
        return sfPrefetchList;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFRVHybridAdapter<?> getVerticalAdapter() {
        return this.customAdapter;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isHeaderSFSupported() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isLoaderVisible() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean onBackPressSFSupported() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        SfPrefetchedFragmentBinding sfPrefetchedFragmentBindingInflate = SfPrefetchedFragmentBinding.inflate(inflater);
        this.binding = sfPrefetchedFragmentBindingInflate;
        if (sfPrefetchedFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfPrefetchedFragmentBindingInflate = null;
        }
        return sfPrefetchedFragmentBindingInflate.getRoot();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void hideNoNetwork() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
    }
}
