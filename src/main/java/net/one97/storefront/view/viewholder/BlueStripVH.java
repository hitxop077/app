package net.one97.storefront.view.viewholder;

import android.view.ViewGroup;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.databinding.SfBlueStripBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class BlueStripVH extends SFBaseViewHolder {
    androidx.databinding.VI3TfJlk viewDataBinding;

    public BlueStripVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.viewDataBinding = vI3TfJlk;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.viewDataBinding.getRoot().getLayoutParams();
        if (Boolean.parseBoolean(String.valueOf(view.getStateMap().getOrDefault(SFConstants.SPACE_REQUIRED, Boolean.FALSE)))) {
            marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(76);
        } else {
            marginLayoutParams.topMargin = 0;
        }
        this.viewDataBinding.getRoot().setLayoutParams(marginLayoutParams);
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewDataBinding;
        if (vI3TfJlk instanceof SfBlueStripBinding) {
            ((SfBlueStripBinding) vI3TfJlk).view.setBackgroundColor(resolveColorInVH(SFPalette.BG.BRAND_PRIMARY_STRONG, (String) null, R.color.sf_footer_top_color));
            ((SfBlueStripBinding) this.viewDataBinding).view1.setBackgroundColor(resolveColorInVH(SFPalette.BG.BRAND_SECONDARY_STRONG, (String) null, R.color.sf_footer_bottom_color));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void inValidConfig(View view) {
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
    }
}
