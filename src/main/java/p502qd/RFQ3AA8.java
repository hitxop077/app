package p502qd;

import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 extends StoreFrontGAHandler {
    public IGAEnableListener njNibPNp;

    @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(Item item, int i10) {
        IGAEnableListener iGAEnableListener = this.njNibPNp;
        if (iGAEnableListener != null && iGAEnableListener.isGAEnabled() && N1vNRFSd.eszJ2B0a.aXYSYCVY()) {
            super.fireImpression(item, i10);
        }
    }

    @Override // net.one97.storefront.listeners.IClientListener
    public int getClient() {
        return 1005;
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getScreenName() {
        return "";
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getVerticalID() {
        return "";
    }

    @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAClickListener
    public void onItemClick(Item item, int i10, boolean z10) {
        IGAEnableListener iGAEnableListener = this.njNibPNp;
        if (iGAEnableListener != null && iGAEnableListener.isGAEnabled() && N1vNRFSd.eszJ2B0a.aXYSYCVY()) {
            super.onItemClick(item, i10, z10);
        }
    }

    public final void setIgaEnableListener(IGAEnableListener iGAEnableListener) {
        this.njNibPNp = iGAEnableListener;
    }
}
