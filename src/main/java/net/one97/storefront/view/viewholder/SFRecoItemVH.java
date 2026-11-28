package net.one97.storefront.view.viewholder;

import net.one97.storefront.BR;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFRecoItemVH extends ClickableRVChildViewHolder {
    private androidx.databinding.VI3TfJlk mViewDataBinding;

    public SFRecoItemVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.mViewDataBinding = vI3TfJlk;
    }

    public void bindItem(Item item, View view) {
        setGAData(view.getGaData());
        if (!item.isGaAdded()) {
            handleGAImpression(item, getAdapterPosition());
        }
        enableItemClick();
        this.mViewDataBinding.setVariable(BR.item, item);
        this.mViewDataBinding.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        this.mViewDataBinding.executePendingBindings();
    }
}
