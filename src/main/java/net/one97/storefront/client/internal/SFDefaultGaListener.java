package net.one97.storefront.client.internal;

import kotlin.Metadata;
import net.one97.storefront.common.StoreFrontGAHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lnet/one97/storefront/client/internal/SFDefaultGaListener;", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "<init>", "()V", "getScreenName", "", "getVerticalID", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFDefaultGaListener extends StoreFrontGAHandler {
    public static final int $stable = 0;
    public static final String STRING_DEFAULT_SCREEN_NAME = "not_implemented";
    public static final String STRING_DEFAULT_VERTICAL_NAME = "not_implemented";

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getScreenName() {
        return "not_implemented";
    }

    @Override // net.one97.storefront.listeners.IClientDataListener
    public String getVerticalID() {
        return "not_implemented";
    }
}
