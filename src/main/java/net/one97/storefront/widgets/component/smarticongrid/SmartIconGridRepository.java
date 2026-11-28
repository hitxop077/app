package net.one97.storefront.widgets.component.smarticongrid;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.client.internal.SFContainerCacheManager;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.utils.CategoryImpressionAndApiHandler;
import net.one97.storefront.utils.NetworkManagerUtil;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Bv3FS;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J}\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00192\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J+\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/SmartIconGridRepository;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isForceCall", "", "categoryUrl", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/network/Resource;", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getMoreResponse", "(Landroid/content/Context;ZLjava/lang/String;)Landroidx/lifecycle/ZKBAd;", "url", "getCacheData", "(Ljava/lang/String;Landroid/content/Context;)Lnet/one97/storefront/view/viewmodel/HomeResponse;", "forceCall", "Landroidx/lifecycle/AfGFIA;", "liveData", "callCategoryAPI", "(Landroid/content/Context;Ljava/lang/String;ZLandroidx/lifecycle/AfGFIA;)Landroidx/lifecycle/ZKBAd;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "listener", "", "headers", "params", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "requestType", ScanNPayPaymentsConstants.BODY, "Lcom/paytm/network/model/IJRPaytmDataModel;", "responseModel", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;", "userFacing", "Lcom/paytm/network/CJRCommonNetworkCall;", "createRequest", "(Landroid/content/Context;Ljava/lang/String;Lcom/paytm/network/listener/PaytmCommonApiListener;Ljava/util/Map;Ljava/util/Map;Lcom/paytm/network/CJRCommonNetworkCall$MethodType;Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;)Lcom/paytm/network/CJRCommonNetworkCall;", "applicationContext", "loadData", "(Landroid/content/Context;Z)Landroidx/lifecycle/ZKBAd;", RkpDetection.RKP_TAG, "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconGridRepository {
    public static final int $stable = 0;
    private final String TAG = "StoreFrontIconController";

    private final ZKBAd callCategoryAPI(Context context, String categoryUrl, boolean forceCall, AfGFIA liveData) {
        HashMap map = new HashMap();
        String strGOqrBax = LNd998w.gOqrBax(context);
        String sSOToken = SFArtifact.getInstance().getCommunicationListener().getSSOToken(context);
        if (!TextUtils.isEmpty(strGOqrBax) && LNd998w.iQPti(context)) {
            map.put("user_id", strGOqrBax);
        }
        if (!TextUtils.isEmpty(sSOToken)) {
            map.put("sso_token", sSOToken);
        }
        map.put("Content-Type", "application/json");
        new HashMap().put("", this.TAG);
        CJRCommonNetworkCall cJRCommonNetworkCallCreateRequest = createRequest(context, categoryUrl, new SmartIconGridRepository$callCategoryAPI$request$1(context, categoryUrl, liveData, forceCall), map, null, CJRCommonNetworkCall.MethodType.POST, null, new StringResponseModel(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (LNd998w.dhljW(context)) {
            cJRCommonNetworkCallCreateRequest.performNetworkRequest();
        }
        return liveData;
    }

    private final CJRCommonNetworkCall createRequest(Context context, String url, PaytmCommonApiListener listener, Map<String, String> headers, Map<String, String> params, CJRCommonNetworkCall.MethodType requestType, String body, IJRPaytmDataModel responseModel, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing) {
        boolean zContains$default = StringsKt.contains$default((CharSequence) url, (CharSequence) "?", false, 2, (Object) null);
        CJRCommonNetworkCallBuilder paytmCommonApiListener = NetworkManagerUtil.getNetworkBuilder().setContext(context).setVerticalId(verticalId).setType(requestType).setUserFacing(userFacing).setScreenName(context.getClass().getSimpleName()).setUrl(url).setModel(responseModel).setPaytmCommonApiListener(listener);
        if (headers != null) {
            paytmCommonApiListener.setRequestHeaders(headers);
        }
        if (!TextUtils.isEmpty(body)) {
            paytmCommonApiListener.setRequestBody(body);
        }
        if (params != null && !params.isEmpty()) {
            paytmCommonApiListener.setRequestQueryParamsMap(params);
        }
        paytmCommonApiListener.setDefaultParamsNeeded(!zContains$default);
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = paytmCommonApiListener.build();
        Intrinsics.checkNotNullExpressionValue(cJRCommonNetworkCallBuild, "build(...)");
        return cJRCommonNetworkCallBuild;
    }

    private final HomeResponse getCacheData(String url, Context context) {
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        return new SFContainerCacheManager().getStoreFrontCacheResponse(context, url);
    }

    private final ZKBAd getMoreResponse(Context context, boolean isForceCall, String categoryUrl) {
        HomeResponse bundleResponse;
        AfGFIA afGFIA = new AfGFIA();
        if (isForceCall) {
            return callCategoryAPI(context, categoryUrl, isForceCall, afGFIA);
        }
        String moreUrl = SFArtifact.getInstance().getCommunicationListener().getMoreUrl(context);
        String str = moreUrl + (!(moreUrl != null ? StringsKt.contains$default((CharSequence) moreUrl, (CharSequence) "?", false, 2, (Object) null) : true) ? Bv3FS.eLbhX59K(context, false) : "");
        HomeResponse cacheData = getCacheData(str, context);
        if (cacheData == null && (bundleResponse = SFArtifact.getInstance().getCommunicationListener().getBundleResponse(context)) != null) {
            cacheData = bundleResponse;
        }
        if (cacheData != null) {
            afGFIA.setValue(new Resource.Builder().body(cacheData).status(Status.SUCCESS).build());
        }
        if (CategoryImpressionAndApiHandler.INSTANCE.isFirstApiCallFromCategoryPopup()) {
            callCategoryAPI(context, str, isForceCall, afGFIA);
        }
        return afGFIA;
    }

    public static /* synthetic */ ZKBAd loadData$default(SmartIconGridRepository smartIconGridRepository, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return smartIconGridRepository.loadData(context, z10);
    }

    public final ZKBAd loadData(Context applicationContext, boolean isForceCall) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        return getMoreResponse(applicationContext, isForceCall, SFArtifact.isSFListenerAvailable() ? SFArtifact.getInstance().getCommunicationListener().getMoreUrl(applicationContext) : "");
    }
}
