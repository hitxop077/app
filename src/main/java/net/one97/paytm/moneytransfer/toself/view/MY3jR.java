package net.one97.paytm.moneytransfer.toself.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.viewmodel.SharedSFBannerViewModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0006J!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/moneytransfer/toself/view/MY3jR;", "Lnet/one97/storefront/view/fragment/SFFragment;", "<init>", "()V", "", "isCacheEnabled", "()Z", "isCacheDelayEnabled", "isDarkModeSupported", "isCurvyV3DesignEnabled", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "showLoader", "showNoNetwork", "showErrorLayout", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "Lnet/one97/paytm/moneytransfer/base/viewmodel/SharedSFBannerViewModel;", "njNibPNp", "Lnet/one97/paytm/moneytransfer/base/viewmodel/SharedSFBannerViewModel;", "bannerSharedViewModel", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends SFFragment {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SharedSFBannerViewModel bannerSharedViewModel;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.toself.view.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1687MY3jR extends SFDataObserver {
        public C1687MY3jR() {
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            SharedSFBannerViewModel sharedSFBannerViewModel = MY3jR.this.bannerSharedViewModel;
            if (sharedSFBannerViewModel != null) {
                sharedSFBannerViewModel.q621agW(true);
            }
        }
    }

    @Override // net.one97.storefront.view.fragment.SFFragment, net.one97.storefront.view.fragment.SFBaseFragment
    public SFDataObserver getDataObserver() {
        return new C1687MY3jR();
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheDelayEnabled() {
        return false;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCacheEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFFragment, net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isCurvyV3DesignEnabled() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFFragment, net.one97.storefront.view.fragment.SFBaseFragment
    public boolean isDarkModeSupported() {
        return true;
    }

    @Override // net.one97.storefront.view.fragment.SFBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.bannerSharedViewModel = (SharedSFBannerViewModel) new KpPYc30(activity).eszJ2B0a(SharedSFBannerViewModel.class);
        }
    }

    @Override // net.one97.storefront.view.fragment.SFFragment, net.one97.storefront.view.fragment.SFBaseFragment
    public void showErrorLayout() {
        SharedSFBannerViewModel sharedSFBannerViewModel = this.bannerSharedViewModel;
        if (sharedSFBannerViewModel != null) {
            sharedSFBannerViewModel.q621agW(false);
        }
    }

    @Override // net.one97.storefront.view.fragment.SFFragment, net.one97.storefront.view.fragment.SFBaseFragment
    public void showLoader() {
        hideLoader();
    }

    @Override // net.one97.storefront.view.fragment.SFFragment, net.one97.storefront.view.fragment.SFBaseFragment
    public void showNoNetwork() {
        SharedSFBannerViewModel sharedSFBannerViewModel = this.bannerSharedViewModel;
        if (sharedSFBannerViewModel != null) {
            sharedSFBannerViewModel.q621agW(false);
        }
    }
}
