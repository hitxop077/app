package net.one97.storefront.ads.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lnet/one97/storefront/ads/utils/OmFlowResolver;", "", "<init>", "()V", "resolveSfImpressionType", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$SfImpressionType;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "isProgrammaticAdsItem", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmFlowResolver {
    public static final int $stable = 0;
    public static final OmFlowResolver INSTANCE = new OmFlowResolver();

    private OmFlowResolver() {
    }

    public final boolean isProgrammaticAdsItem(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SFConstants.BANNER_CASE banner_caseCheckBannerCase = SFUtils.INSTANCE.checkBannerCase(item);
        SFConstants.BANNER_CASE banner_case = SFConstants.BANNER_CASE.PROGRAMMATIC_ADS;
        return banner_caseCheckBannerCase == banner_case || Intrinsics.areEqual(item.getAdType(), banner_case.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r0.equals("html") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r0.equals(net.one97.storefront.utils.SFConstants.ADS_TYPE_JS) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        if (r0.equals("iframe") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        r4 = r4.getIframe();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if (r4 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r4) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0080, code lost:
    
        return net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0083, code lost:
    
        return net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.BANNER;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType resolveSfImpressionType(net.one97.storefront.modal.sfcommon.Item r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L5
            net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType r4 = net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.BANNER
            return r4
        L5:
            java.lang.String r0 = r4.getParentType()
            r1 = 1
            java.lang.String r2 = "native-video-inline"
            boolean r0 = kotlin.text.StringsKt.equals(r2, r0, r1)
            if (r0 == 0) goto L16
            net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType r4 = net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.VIDEO
            return r4
        L16:
            boolean r0 = r3.isProgrammaticAdsItem(r4)
            if (r0 == 0) goto L87
            java.lang.String r0 = r4.getAdType()
            if (r0 == 0) goto L2f
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L30
        L2f:
            r0 = 0
        L30:
            if (r0 == 0) goto L84
            int r1 = r0.hashCode()
            r2 = -1191214428(0xffffffffb8ff82a4, float:-1.2183681E-4)
            if (r1 == r2) goto L69
            r2 = 3401(0xd49, float:4.766E-42)
            if (r1 == r2) goto L5f
            r2 = 3213227(0x3107ab, float:4.50269E-39)
            if (r1 == r2) goto L56
            r4 = 100313435(0x5faa95b, float:2.3572098E-35)
            if (r1 == r4) goto L4a
            goto L84
        L4a:
            java.lang.String r4 = "image"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L53
            goto L84
        L53:
            net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType r4 = net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.BANNER
            return r4
        L56:
            java.lang.String r1 = "html"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            goto L84
        L5f:
            java.lang.String r1 = "js"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L71
            goto L84
        L69:
            java.lang.String r1 = "iframe"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L84
        L71:
            java.lang.String r4 = r4.getIframe()
            if (r4 == 0) goto L81
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 == 0) goto L7e
            goto L81
        L7e:
            net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType r4 = net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY
            return r4
        L81:
            net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType r4 = net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.BANNER
            return r4
        L84:
            net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType r4 = net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.BANNER
            return r4
        L87:
            net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType r4 = net.one97.storefront.ads.utils.AdsSignalEventLogger.Companion.SfImpressionType.BANNER
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.ads.utils.OmFlowResolver.resolveSfImpressionType(net.one97.storefront.modal.sfcommon.Item):net.one97.storefront.ads.utils.AdsSignalEventLogger$Companion$SfImpressionType");
    }
}
