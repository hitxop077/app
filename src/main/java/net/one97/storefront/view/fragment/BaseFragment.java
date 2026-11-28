package net.one97.storefront.view.fragment;

import android.os.Bundle;
import android.view.View;
import net.one97.storefront.common.RedirectorModel;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.view.viewmodel.BaseViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseFragment extends p562sd.HicDZW {
    public abstract BaseViewModel getViewModel();

    public void handleRedirection(RedirectorModel redirectorModel) {
        if (redirectorModel == null || redirectorModel.getRequest() != 1006) {
            return;
        }
        SFArtifact.getInstance().getCommunicationListener().openLoginScreen(getContext());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        BaseViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.removeObserver(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        BaseViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.setRedirectorObserver(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.storefront.view.fragment.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.handleRedirection((RedirectorModel) obj);
                }
            });
        }
    }
}
