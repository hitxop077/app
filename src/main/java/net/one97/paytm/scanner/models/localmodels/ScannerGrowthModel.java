package net.one97.paytm.scanner.models.localmodels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/scanner/models/localmodels/ScannerGrowthModel;", "", "bannerUrl", "", "sfItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "gaHandler", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "deeplink", "<init>", "(Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/common/StoreFrontGAHandler;Ljava/lang/String;)V", "getBannerUrl", "()Ljava/lang/String;", "getSfItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getGaHandler", "()Lnet/one97/storefront/common/StoreFrontGAHandler;", "getDeeplink", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScannerGrowthModel {
    private final String bannerUrl;
    private final String deeplink;
    private final StoreFrontGAHandler gaHandler;
    private final Item sfItem;

    public ScannerGrowthModel(String bannerUrl, Item sfItem, StoreFrontGAHandler storeFrontGAHandler, String str) {
        Intrinsics.checkNotNullParameter(bannerUrl, "bannerUrl");
        Intrinsics.checkNotNullParameter(sfItem, "sfItem");
        this.bannerUrl = bannerUrl;
        this.sfItem = sfItem;
        this.gaHandler = storeFrontGAHandler;
        this.deeplink = str;
    }

    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final StoreFrontGAHandler getGaHandler() {
        return this.gaHandler;
    }

    public final Item getSfItem() {
        return this.sfItem;
    }
}
