package net.one97.storefront.ga;

import kotlin.Metadata;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lnet/one97/storefront/ga/SfPopupGAHandler;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "<init>", "()V", "getScreenName", "", "getVerticalID", "fireImpression", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SfPopupGAHandler extends StoreFrontGAHandler {
    public static final int $stable = 0;

    @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(Item item, int position) {
        super.fireImpression(item, position);
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getScreenName() {
        return "";
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getVerticalID() {
        return "";
    }
}
