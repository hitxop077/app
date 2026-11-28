package net.one97.storefront.ga;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u001a\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/ga/ShowMoreGAHandler;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "<init>", "()V", "igaEnableListener", "Lnet/one97/storefront/listeners/IGAEnableListener;", "setIgaEnableListener", "", "listener", "getVerticalID", "", "getScreenName", "fireImpression", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "fireInfiniteGridProductImpression", "Lnet/one97/storefront/modal/grid/CJRGridProduct;", "getClient", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowMoreGAHandler extends StoreFrontGAHandler {
    public static final int $stable = 8;
    private IGAEnableListener igaEnableListener;

    @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(Item item, int position) {
        IGAEnableListener iGAEnableListener = this.igaEnableListener;
        if (iGAEnableListener == null || !iGAEnableListener.isGAEnabled()) {
            return;
        }
        super.fireImpression(item, position);
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireInfiniteGridProductImpression(CJRGridProduct item, int position) {
        IGAEnableListener iGAEnableListener = this.igaEnableListener;
        if (iGAEnableListener == null || !iGAEnableListener.isGAEnabled()) {
            return;
        }
        super.fireInfiniteGridProductImpression(item, position);
    }

    @Override // net.one97.storefront.listeners.IClientListener
    public int getClient() {
        return 1008;
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getScreenName() {
        return SFConstants.GTM_SCREEN_NAME_SHOW_MORE;
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getVerticalID() {
        return SFConstants.GTM_SCREEN_NAME_SHOW_MORE;
    }

    public final void setIgaEnableListener(IGAEnableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.igaEnableListener = listener;
    }

    @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(View view, int position) {
        Intrinsics.checkNotNullParameter(view, "view");
        IGAEnableListener iGAEnableListener = this.igaEnableListener;
        if (iGAEnableListener == null || !iGAEnableListener.isGAEnabled()) {
            return;
        }
        super.fireImpression(view, position);
    }
}
