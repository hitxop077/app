package net.one97.storefront.ads.utils;

import Ac.RFQ3AA8;
import kotlin.Metadata;
import net.one97.storefront.ads.modal.SfVerificationResources;
import net.one97.storefront.ads.om.OmManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J(\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\r"}, d2 = {"Lnet/one97/storefront/ads/utils/AdsEntityValidationHelper;", "", "<init>", "()V", "createAdsId", "", "adRequestId", "id", "validateOMSDKResource", "Lnet/one97/storefront/ads/modal/SfVerificationResources;", "vendorKey", "verificationParameters", "javascriptResourceUrl", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsEntityValidationHelper {
    public static final int $stable = 0;
    public static final AdsEntityValidationHelper INSTANCE = new AdsEntityValidationHelper();

    private AdsEntityValidationHelper() {
    }

    public final String createAdsId(String adRequestId, String id2) {
        String str;
        if (id2 == null || id2.length() == 0 || adRequestId == null || adRequestId.length() == 0) {
            str = null;
        } else {
            str = adRequestId + RFQ3AA8.GTM_CONSTANTS_SEPERATER + id2;
        }
        if (str == null || str.length() == 0) {
            OmManager.INSTANCE.getTAG();
            return null;
        }
        OmManager.INSTANCE.getTAG();
        return str;
    }

    public final SfVerificationResources validateOMSDKResource(String vendorKey, String verificationParameters, String javascriptResourceUrl) {
        if (vendorKey == null || javascriptResourceUrl == null || verificationParameters == null) {
            OmManager.INSTANCE.getTAG();
            return null;
        }
        SfVerificationResources sfVerificationResources = new SfVerificationResources(vendorKey, verificationParameters, javascriptResourceUrl);
        OmManager.INSTANCE.getTAG();
        sfVerificationResources.getParameter();
        sfVerificationResources.getVendorKey();
        sfVerificationResources.getUrl();
        return sfVerificationResources;
    }
}
