package com.paytm.android.pd.tomobilenew.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.view.fragment.SFBaseFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0016H\u0014¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0019H\u0014¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\"\u0010\u001b¨\u0006%"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/GAJbYy;", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getSFUrl", "()Ljava/lang/String;", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "hideLoader", "hideNoNetwork", "", "isHeaderSFSupported", "()Z", "isLoaderVisible", "onBackPressSFSupported", "showErrorLayout", "showLoader", "showNoNetwork", "isCacheEnabled", "isCacheDelayEnabled", "njNibPNp", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GAJbYy extends SFBaseFragment {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFDataObserver {
        public AAnYcst() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public boolean isAutoRenderEnabled() {
            return true;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            RecyclerView recyclerView = GAJbYy.this.getRecyclerView();
            RecyclerView.GU39Hcg adapter = GAJbYy.this.getRecyclerView().getAdapter();
            recyclerView.setVisibility((adapter != null ? adapter.getItemCount() : 0) > 0 ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.GAJbYy$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GAJbYy eszJ2B0a(String sfUrl) {
            Intrinsics.checkNotNullParameter(sfUrl, "sfUrl");
            GAJbYy gAJbYy = new GAJbYy();
            Bundle bundle = new Bundle();
            bundle.putString("sfUrl", sfUrl);
            gAJbYy.setArguments(bundle);
            return gAJbYy;
        }

        public Companion() {
        }
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new AAnYcst();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public RecyclerView getRecyclerView() {
        View viewFindViewById = requireView().findViewById(p760z3.Bv3FS.recyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (RecyclerView) viewFindViewById;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public String getSFUrl() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("sfUrl")) == null) {
            throw new IllegalArgumentException("sfUrl is required");
        }
        return string;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheDelayEnabled() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheEnabled() {
        return true;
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
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(p760z3.VVpVRy.mte_frag_sf_widget, container, false);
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
