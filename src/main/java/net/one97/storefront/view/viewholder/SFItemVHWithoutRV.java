package net.one97.storefront.view.viewholder;

import java.util.List;
import net.one97.storefront.BR;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ValidateViewResponse;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFItemVHWithoutRV extends ClickableRVChildViewHolder {
    private androidx.databinding.VI3TfJlk mViewDataBinding;

    public SFItemVHWithoutRV(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.mViewDataBinding = vI3TfJlk;
    }

    private void handleStaticViewGAImpression(View view) {
        int size;
        List<Item> items = view.getItems();
        if (items == null || (size = items.size()) <= 0) {
            return;
        }
        for (int i10 = 0; i10 < size; i10++) {
            handleGAImpression(items.get(i10), i10);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (ValidateViewResponse.validateData(view, this.mViewDataBinding)) {
            enableItemClick();
            handleStaticViewGAImpression(view);
            this.mViewDataBinding.setVariable(BR.view, view);
            this.mViewDataBinding.executePendingBindings();
        }
    }
}
