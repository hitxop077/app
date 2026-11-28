package net.one97.storefront.widgets.component.viewholder;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.paytm.utility.imagelib.VVpVRy;
import ffhdx.Lx1jI;
import net.one97.storefront.BR;
import net.one97.storefront.databinding.ItemFloatingNavScanQrBindingImpl;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FabMultiItemScanQRVH extends FabBaseVH {
    private String animationUrl;
    private CustomAction mCustomAction;
    private ItemFloatingNavScanQrBindingImpl mViewDataBinding;
    private View navView;
    private ImageView scanImageview;

    public FabMultiItemScanQRVH(ItemFloatingNavScanQrBindingImpl itemFloatingNavScanQrBindingImpl, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ImageView imageView, View view) {
        super(itemFloatingNavScanQrBindingImpl, iGAHandlerListener, customAction);
        this.mViewDataBinding = itemFloatingNavScanQrBindingImpl;
        this.mCustomAction = customAction;
        this.scanImageview = imageView;
        this.navView = view;
    }

    private void downloadImageFromURL(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        VVpVRy.zPJpxWz(getContext()).pIeOLUO0(str).gbFHS2(null, new RFQ3AA8() { // from class: net.one97.storefront.widgets.component.viewholder.FabMultiItemScanQRVH.1
            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                LogUtils.printStackTrace(exc);
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable drawable, LNd998w lNd998w) {
                if ((drawable instanceof ufnph8.RFQ3AA8) || ((drawable instanceof Lx1jI) && SFUtils.INSTANCE.isGif((Lx1jI) drawable))) {
                    FabMultiItemScanQRVH.this.animationUrl = str;
                }
            }
        });
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public void bindItem(Item item, net.one97.storefront.modal.sfcommon.View view) {
        setGAData(view.getGaData());
        handleGAImpression(item, getAdapterPosition());
        enableItemClick();
        this.mViewDataBinding.setVariable(BR.item, item);
        this.mViewDataBinding.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        this.mViewDataBinding.executePendingBindings();
        handleTooltipForItem(item, getAdapterPosition());
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public String getAnimationUrl() {
        return this.animationUrl;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return this.scanImageview;
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public View getImageView() {
        return null;
    }

    @Override // net.one97.storefront.widgets.component.viewholder.FabBaseVH
    public View getLottieView() {
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(Item item) {
        return this.mViewDataBinding.getRoot();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(net.one97.storefront.modal.sfcommon.View view, String str) {
        return this.navView;
    }
}
