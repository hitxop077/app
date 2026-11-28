package net.one97.storefront.view.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.utils.PopupUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CustomDialogFragment extends p562sd.GU39Hcg {
    PopupUtils.DialogDataModel dataModel;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.databinding.VI3TfJlk vI3TfJlkOZ7qYn = androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(getContext()), R.layout.sf_custom_dialog, viewGroup, false);
        vI3TfJlkOZ7qYn.setVariable(BR.dialogDataModel, this.dataModel);
        return vI3TfJlkOZ7qYn.getRoot();
    }

    public void setDataModel(PopupUtils.DialogDataModel dialogDataModel) {
        this.dataModel = dialogDataModel;
    }
}
