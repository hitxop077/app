package net.one97.storefront.ads.modal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getAdMetadata", "Lnet/one97/storefront/ads/modal/SfMetadata;", "Lnet/one97/storefront/ads/modal/AdsEntity;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AdsEntityKt {
    public static final SfMetadata getAdMetadata(AdsEntity adsEntity) {
        Intrinsics.checkNotNullParameter(adsEntity, "<this>");
        return adsEntity.getDisplayMetadata().getMetadata();
    }
}
