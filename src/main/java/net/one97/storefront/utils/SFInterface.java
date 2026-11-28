package net.one97.storefront.utils;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.client.SFInitEventModel;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.SFCallbackListener;
import net.one97.storefront.network.SFDataCallbackListener;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007JD\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007JD\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005H\u0007J:\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007JP\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\nH\u0007Jb\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007Jn\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007J\u0089\u0001\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020%2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0012\b\u0002\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0002\b)J}\u0010*\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020%2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lnet/one97/storefront/utils/SFInterface;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "log", "", "msg", "getSanitizedResponse", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "response", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "isCacheResponse", "", "getStoreFrontReponse", "url", SFAsyncDataSourceManager.DESTINATION_HEADER, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "listener", "Lnet/one97/storefront/network/SFCallbackListener;", "getRefreshableResponse", "notifySuccessTransaction", "uniqueOrderID", "verticalName", "clientType", "", "gaEnableListener", "Lnet/one97/storefront/listeners/IGAEnableListener;", "orientation", "Lnet/one97/storefront/utils/SFUtils$BannerOrientation;", "previousResponseModel", "sfInitModel", "Lnet/one97/storefront/client/SFInitEventModel;", "Lnet/one97/storefront/network/SFDataCallbackListener;", "previousResponseModelProvider", "Lkotlin/Function0;", "sfInitEventModel", "getStoreFrontReponse$storefront_release", "getStoreFrontRefreshReponse", "recoUtils", "Lnet/one97/storefront/utils/RecoUtils;", "getStoreFrontRefreshReponse$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFInterface {
    public static final int $stable = 0;
    public static final SFInterface INSTANCE = new SFInterface();
    public static final String TAG = "SFInterface";

    private SFInterface() {
    }

    public static /* synthetic */ SanitizedResponseModel getSanitizedResponse$default(SFInterface sFInterface, HomeResponse homeResponse, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return sFInterface.getSanitizedResponse(homeResponse, z10);
    }

    public static /* synthetic */ void getStoreFrontReponse$default(SFInterface sFInterface, String str, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener sFCallbackListener, String str2, int i10, IGAEnableListener iGAEnableListener, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            i10 = 1004;
        }
        sFInterface.getStoreFrontReponse(str, map, verticalId, sFCallbackListener, str2, i10, iGAEnableListener);
    }

    @Deprecated(message = "Please start using SFManageService class")
    public final void getRefreshableResponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SFUtils.getRefreshableResponse$default(SFUtils.INSTANCE, url, header, verticalId, listener, null, 0, null, 112, null);
    }

    @Deprecated(message = "Please start using SFManageService class")
    public final SanitizedResponseModel getSanitizedResponse(HomeResponse response, boolean isCacheResponse) {
        Intrinsics.checkNotNullParameter(response, "response");
        return SFUtils.INSTANCE.getSanitizedResponse(response, isCacheResponse);
    }

    public final void getStoreFrontRefreshReponse$storefront_release(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, SanitizedResponseModel previousResponseModel, RecoUtils recoUtils) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        SFUtils.getStoreFrontReponse$default(SFUtils.INSTANCE, url, header, verticalId, listener, verticalName, clientType, gaEnableListener, previousResponseModel, true, recoUtils, null, null, 3072, null);
    }

    @Deprecated(message = "Please start using SFManageService class")
    public final void getStoreFrontReponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SFUtils.getStoreFrontReponse$default(SFUtils.INSTANCE, url, header, verticalId, listener, null, 0, null, null, null, 112, null);
    }

    public final void getStoreFrontReponse$storefront_release(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, Function0<SanitizedResponseModel> previousResponseModelProvider, SFInitEventModel sfInitEventModel) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SFUtils.INSTANCE.getStoreFrontReponseInternal$storefront_release(url, header, verticalId, listener, (1792 & 16) != 0 ? null : verticalName, (1792 & 32) != 0 ? 1004 : clientType, (1792 & 64) != 0 ? null : gaEnableListener, (1792 & 128) != 0 ? null : previousResponseModelProvider, (1792 & 256) != 0 ? false : false, (1792 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new RecoUtils() : null, (1792 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : null, (1792 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : sfInitEventModel, (1792 & 4096) != 0 ? null : null);
    }

    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d(TAG, msg);
    }

    @Deprecated(message = "Please start using SFManageService class")
    public final void notifySuccessTransaction(String uniqueOrderID) {
        Intrinsics.checkNotNullParameter(uniqueOrderID, "uniqueOrderID");
        log("in notifySuccessTransaction for " + uniqueOrderID);
        SFUtils.INSTANCE.refreshHome(uniqueOrderID);
    }

    public static /* synthetic */ SanitizedResponseModel getSanitizedResponse$default(SFInterface sFInterface, HomeResponse homeResponse, boolean z10, String str, int i10, IGAEnableListener iGAEnableListener, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 8) != 0) {
            i10 = 1004;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            iGAEnableListener = null;
        }
        return sFInterface.getSanitizedResponse(homeResponse, z11, str, i12, iGAEnableListener);
    }

    @Deprecated(message = "Please start using SFManageService class")
    public final SanitizedResponseModel getSanitizedResponse(HomeResponse response, boolean isCacheResponse, String verticalName, int clientType, IGAEnableListener gaEnableListener) {
        Intrinsics.checkNotNullParameter(response, "response");
        return SFUtils.getSanitizedResponse$default(SFUtils.INSTANCE, response, isCacheResponse, verticalName, clientType, gaEnableListener, null, null, null, null, false, null, 1760, null);
    }

    @Deprecated(message = "Please start using SFManageService class")
    public final void getStoreFrontReponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SFUtils.INSTANCE.getStoreFrontReponse(url, header, verticalId, listener, verticalName, clientType, gaEnableListener, null, null);
    }

    public static /* synthetic */ SanitizedResponseModel getSanitizedResponse$default(SFInterface sFInterface, HomeResponse homeResponse, boolean z10, String str, int i10, IGAEnableListener iGAEnableListener, SFUtils.BannerOrientation bannerOrientation, SanitizedResponseModel sanitizedResponseModel, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 8) != 0) {
            i10 = 1004;
        }
        int i12 = i10;
        IGAEnableListener iGAEnableListener2 = (i11 & 16) != 0 ? null : iGAEnableListener;
        if ((i11 & 32) != 0) {
            bannerOrientation = SFUtils.BannerOrientation.HORIZONTAL;
        }
        return sFInterface.getSanitizedResponse(homeResponse, z11, str, i12, iGAEnableListener2, bannerOrientation, (i11 & 64) != 0 ? null : sanitizedResponseModel);
    }

    @Deprecated(message = "Please start using SFManageService class")
    public final SanitizedResponseModel getSanitizedResponse(HomeResponse response, boolean isCacheResponse, String verticalName, int clientType, IGAEnableListener gaEnableListener, SFUtils.BannerOrientation orientation, SanitizedResponseModel previousResponseModel) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        return SFUtils.getSanitizedResponse$default(SFUtils.INSTANCE, response, isCacheResponse, verticalName, clientType, gaEnableListener, orientation, null, null, previousResponseModel, false, null, 1728, null);
    }

    @Deprecated(message = "Please migrate to SFBaseFragment or SFManageService class")
    public final void getStoreFrontReponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, SFInitEventModel sfInitModel) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SFUtils.INSTANCE.getStoreFrontReponse(url, header, verticalId, listener, verticalName, clientType, gaEnableListener, sfInitModel, null);
    }
}
