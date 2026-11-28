package net.one97.storefront.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.webkit.URLUtil;
import com.google.gson.Gson;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.client.SFInitEventModel;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.client.internal.SFContainerImpl;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.SFDataCallbackListener;
import net.one97.storefront.view.viewmodel.HomeResponse;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0012\b\u0002\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJp\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0012\b\u0002\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eJN\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\n2\u0006\u0010%\u001a\u00020&2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\nJV\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\nJF\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\n2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\nJ,\u0010*\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u00072\b\b\u0002\u0010,\u001a\u00020\u00072\b\b\u0002\u0010-\u001a\u00020\u0007J\u000e\u0010.\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010/\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u00103\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0018H\u0002J\u001c\u00105\u001a\u0004\u0018\u00010#2\b\u00106\u001a\u0004\u0018\u00010!2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0014\u00107\u001a\u00020\u00052\n\u00108\u001a\u000609j\u0002`:H\u0002J\b\u0010;\u001a\u00020\u0007H\u0002R\"\u00100\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000701j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`2X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lnet/one97/storefront/utils/SFNetworkHelper;", "", "<init>", "()V", "fetchStorefrontResponse", "", "url", "", SFAsyncDataSourceManager.DESTINATION_HEADER, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "listener", "Lnet/one97/storefront/network/SFDataCallbackListener;", "verticalName", "clientType", "", "gaEnableListener", "Lnet/one97/storefront/listeners/IGAEnableListener;", "previousResponseModel", "Lkotlin/Function0;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "isRefresh", "", "recoUtils", "Lnet/one97/storefront/utils/RecoUtils;", "sfInitEventModel", "Lnet/one97/storefront/client/SFInitEventModel;", "vRequestModel", "Lnet/one97/storefront/client/VRequestModel;", "handleApiResponseImpl", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getRequestHeadersImpl", "context", "Landroid/content/Context;", "clientHeaders", "resolveRequestHeadersImpl", "getClientHeadersImpl", "validateAndModifyUrlForHttp3Impl", "hostNameToBeReplaced", "replacingHostName", "gtmKeyInitial", "isCallerVerticalHomeImpl", "isStoreFrontUrlImpl", "sfValidUrlList", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getScreenNameImpl", SFContainerImpl.REFRESH_TAG, "getParsedResponseImpl", "dataModel", "logExceptionToPulse", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getRequestBodyImpl", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFNetworkHelper {
    public static final SFNetworkHelper INSTANCE = new SFNetworkHelper();
    private static final HashSet<String> sfValidUrlList = new HashSet<String>() { // from class: net.one97.storefront.utils.SFNetworkHelper$sfValidUrlList$1
        {
            add("storefront.paytm.com");
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return remove((String) obj);
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains((Object) str);
        }

        public /* bridge */ boolean remove(String str) {
            return super.remove((Object) str);
        }
    };
    public static final int $stable = 8;

    private SFNetworkHelper() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fetchStorefrontResponse$default(SFNetworkHelper sFNetworkHelper, String str, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener sFDataCallbackListener, String str2, int i10, IGAEnableListener iGAEnableListener, Function0 function0, boolean z10, RecoUtils recoUtils, SFInitEventModel sFInitEventModel, VRequestModel vRequestModel, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            i10 = 1004;
        }
        if ((i11 & 64) != 0) {
            iGAEnableListener = null;
        }
        if ((i11 & 128) != 0) {
            function0 = null;
        }
        if ((i11 & 256) != 0) {
            z10 = false;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            recoUtils = new RecoUtils();
        }
        sFNetworkHelper.fetchStorefrontResponse(str, map, verticalId, sFDataCallbackListener, str2, i10, iGAEnableListener, function0, z10, recoUtils, sFInitEventModel, vRequestModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeResponse getParsedResponseImpl(IJRPaytmDataModel dataModel, CJRCommonNetworkCall.VerticalId verticalId) {
        List<View> listEmptyList;
        Map<String, String> map;
        Gson mGson = SFGsonUtils.INSTANCE.getMGson();
        try {
            if (dataModel instanceof StringResponseModel) {
                HomeResponse homeResponse = (HomeResponse) mGson.fromJson(((StringResponseModel) dataModel).getRawResponse(), HomeResponse.class);
                if (homeResponse != null) {
                    NetworkResponse networkResponse = ((StringResponseModel) dataModel).getNetworkResponse();
                    homeResponse.setServerTime((networkResponse == null || (map = networkResponse.headers) == null) ? null : map.get("date"));
                    homeResponse.setRawResponse(((StringResponseModel) dataModel).getRawResponse());
                } else {
                    homeResponse = null;
                }
                if (homeResponse != null) {
                    LogUtils.d("SFUtils", "Response == " + homeResponse);
                    List<Page> page = homeResponse.getPage();
                    if (page == null) {
                        page = CollectionsKt.emptyList();
                    }
                    for (Page page2 : page) {
                        if (page2 == null || (listEmptyList = page2.getViews()) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        for (View view : listEmptyList) {
                            if (view != null) {
                                view.verticalId = verticalId;
                            }
                        }
                    }
                    return homeResponse;
                }
            }
        } catch (Exception e10) {
            LogUtils.e("SFUtils", "Exception in Response == " + e10.getMessage());
            logExceptionToPulse(e10);
            LogUtils.printStackTrace(e10);
        }
        return null;
    }

    private final String getRequestBodyImpl() {
        String property;
        String strN84TFkA9;
        String str;
        JSONObject jSONObject;
        String str2;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        Context context = SFArtifact.getInstance().getContext();
        String strMK94T = p497q7.LNd998w.mK94T(context);
        String strGA0EO = p497q7.LNd998w.gA0EO(context);
        String str3 = Build.MANUFACTURER;
        String str4 = Build.MODEL;
        String str5 = Build.VERSION.RELEASE;
        String strZ3luKc = p497q7.LNd998w.z3luKc(context);
        try {
            String str6 = Build.DEVICE;
        } catch (Exception e10) {
            LogUtils.e("SFNetworkHelper", "Error getting Build.DEVICE", e10);
        }
        try {
            property = System.getProperty("http.agent");
        } catch (Exception e11) {
            LogUtils.e("SFNetworkHelper", "Error getting http.agent system property", e11);
            property = null;
        }
        try {
            strN84TFkA9 = p497q7.LNd998w.n84TFkA9(context);
        } catch (Exception e12) {
            LogUtils.e("SFNetworkHelper", "Error getting device carrier", e12);
            strN84TFkA9 = null;
        }
        String strOZ7qYn = p497q7.LNd998w.oZ7qYn(context);
        Settings.Secure.getString(context.getContentResolver(), "android_id");
        String strC1pvtY = p497q7.LNd998w.c1pvtY(context);
        try {
            jSONObject = jSONObject4;
            try {
                str = strN84TFkA9;
                try {
                    str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (Exception e13) {
                    e = e13;
                    LogUtils.printStackTrace(e);
                    str2 = null;
                }
            } catch (Exception e14) {
                e = e14;
                str = strN84TFkA9;
            }
        } catch (Exception e15) {
            e = e15;
            str = strN84TFkA9;
            jSONObject = jSONObject4;
        }
        if (strOZ7qYn != null) {
            try {
                jSONObject3.put("ga_id", strOZ7qYn);
            } catch (Exception e16) {
                e = e16;
                jSONObject2 = jSONObject7;
                LogUtils.printStackTrace(e);
                String string = jSONObject2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        }
        jSONObject3.put("experiment_id", p497q7.SFMiYa.EXPERIMENT_ID);
        if (strMK94T != null) {
            jSONObject5.put(SDKConstants.LATITUDE, strMK94T);
        }
        if (strGA0EO != null) {
            jSONObject5.put("long", strGA0EO);
        }
        jSONObject6.put("ua", property);
        if (strC1pvtY != null) {
            jSONObject6.put(ContactsConstant.IP, strC1pvtY);
        }
        jSONObject6.put("ip_v6", "");
        if (str3 != null) {
            jSONObject6.put(p497q7.SFMiYa.INSURANCE_MAKE, str3);
        }
        if (str4 != null) {
            jSONObject6.put("model", str4);
        }
        if (str5 != null) {
            jSONObject6.put("osv", str5);
        }
        if (strZ3luKc != null) {
            jSONObject6.put("connection_type", strZ3luKc);
        }
        if (str != null) {
            jSONObject6.put("carrier", str);
        }
        if (strOZ7qYn != null) {
            jSONObject6.put("aaid", strOZ7qYn);
        }
        jSONObject6.put("device_type", "PHONE");
        jSONObject6.put("os", SDKConstants.OS_TYPE);
        JSONObject jSONObject9 = jSONObject;
        jSONObject9.put(PaytmDbTables$ContactLogColumns.USER, jSONObject3);
        if (str2 != null) {
            jSONObject9.put("version", str2);
        }
        jSONObject9.put(TransactionDetailsV2Fragment.GOOGLE_GEO, jSONObject5);
        jSONObject9.put(p497q7.SFMiYa.COUNTLY_KEY_DEVICE, jSONObject6);
        jSONObject9.put("channel", SDKConstants.APP);
        jSONObject8.put("current_page", "paytm-home");
        jSONObject8.put("referer_ui_element", "");
        jSONObject2 = jSONObject7;
        try {
            jSONObject2.put("context", jSONObject9);
            jSONObject2.put("tracking", jSONObject8);
        } catch (Exception e17) {
            e = e17;
            LogUtils.printStackTrace(e);
        }
        String string2 = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    private final String getScreenNameImpl(String url, boolean refresh) {
        String str = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + (refresh ? SFContainerImpl.REFRESH_TAG : FontDefaults.DEFAULT_FONT_WEIGHT);
        try {
            return Uri.parse(url).getLastPathSegment() + str;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return "SF-SDK" + str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleApiResponseImpl$default(SFNetworkHelper sFNetworkHelper, IJRPaytmDataModel iJRPaytmDataModel, SFDataCallbackListener sFDataCallbackListener, String str, int i10, IGAEnableListener iGAEnableListener, Function0 function0, boolean z10, RecoUtils recoUtils, HomeResponse homeResponse, VRequestModel vRequestModel, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            function0 = null;
        }
        if ((i11 & 64) != 0) {
            z10 = false;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            vRequestModel = null;
        }
        sFNetworkHelper.handleApiResponseImpl(iJRPaytmDataModel, sFDataCallbackListener, str, i10, iGAEnableListener, function0, z10, recoUtils, homeResponse, vRequestModel);
    }

    private final void logExceptionToPulse(Exception e10) {
        String message;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", "Exception in response structure");
        map.put("screenName", "/");
        if (e10 == null || (message = e10.getMessage()) == null) {
            message = "";
        }
        map.put("event_label", message);
        map.put("vertical_name", "/");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public static /* synthetic */ String validateAndModifyUrlForHttp3Impl$default(SFNetworkHelper sFNetworkHelper, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "storefront.paytm.com";
        }
        if ((i10 & 4) != 0) {
            str3 = "api.paytm.com/storefront";
        }
        if ((i10 & 8) != 0) {
            str4 = "sf";
        }
        return sFNetworkHelper.validateAndModifyUrlForHttp3Impl(str, str2, str3, str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v25, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
    public final void fetchStorefrontResponse(String url, HashMap<String, String> header, CJRCommonNetworkCall.VerticalId verticalId, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, Function0<SanitizedResponseModel> previousResponseModel, boolean isRefresh, RecoUtils recoUtils, SFInitEventModel sfInitEventModel, VRequestModel vRequestModel) {
        String userStageFromPreference;
        ISFCommunicationListener communicationListener;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        Context context = SFArtifact.getInstance().getContext();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = validateAndModifyUrlForHttp3Impl$default(this, url, null, null, null, 14, null);
        if (clientType != 1009) {
            ISFCommunicationListener communicationListener2 = SFArtifact.getInstance().getCommunicationListener();
            Context context2 = SFArtifact.getInstance().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            userStageFromPreference = communicationListener2.getUserStageFromPreference(context2);
        } else {
            userStageFromPreference = null;
        }
        if (userStageFromPreference != null) {
            objectRef.element = UrlUtils.appendQueryParameter((String) objectRef.element, SFConstants.USER_STAGE, userStageFromPreference, false);
        }
        Object verticalData = SFCacheUtils.INSTANCE.getVerticalData(SFConstants.KEY_OB_USER_STATE);
        if (verticalData != null) {
            objectRef.element = UrlUtils.appendQueryParameter((String) objectRef.element, SFConstants.USER_STATE, verticalData.toString(), false);
        }
        CJRCommonNetworkCallBuilder paytmCommonApiListener = NetworkManagerUtil.getNetworkBuilder().setContext(context).setVerticalId(verticalId).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(getScreenNameImpl(url, isRefresh)).setUrl((String) objectRef.element).setModel(new StringResponseModel()).setPaytmCommonApiListener(new SFNetworkHelper$fetchStorefrontResponse$networkCallBuilder$1(url, verticalId, objectRef, sfInitEventModel, isRefresh, listener, verticalName, clientType, gaEnableListener, previousResponseModel, recoUtils, vRequestModel, context));
        paytmCommonApiListener.setmEnableHeaderCaching(!isRefresh);
        Intrinsics.checkNotNull(context);
        paytmCommonApiListener.setRequestHeaders(resolveRequestHeadersImpl(url, context, header));
        paytmCommonApiListener.setRequestBody(getRequestBodyImpl());
        if (isCallerVerticalHomeImpl(url)) {
            paytmCommonApiListener.setForceReceiveUiThread(false);
            if (!isRefresh && (communicationListener = SFArtifact.getInstance().getCommunicationListener()) != null) {
                HashMap<String, Object> map = new HashMap<>();
                map.put("event_action", SFConstants.SF_API_HIT);
                map.put(GAUtil.EVENT, "custom_event");
                map.put("vertical_name", "/");
                map.put("screenName", "/");
                ISFCommunicationListener communicationListener3 = SFArtifact.getInstance().getCommunicationListener();
                map.put(GAUtil.CUSTOMER_ID, communicationListener3 != null ? communicationListener3.getUserId(context) : null);
                map.put("event_label", verticalId);
                Unit unit = Unit.INSTANCE;
                communicationListener.sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
            }
        }
        try {
            paytmCommonApiListener.build().performNetworkRequest();
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final HashMap<String, String> getClientHeadersImpl(HashMap<String, String> clientHeaders) {
        Intrinsics.checkNotNullParameter(clientHeaders, "clientHeaders");
        HashMap<String, String> map = new HashMap<>();
        if (!clientHeaders.isEmpty()) {
            map.putAll(clientHeaders);
        }
        if (map.containsKey("user_id")) {
            map.remove("user_id");
        }
        return map;
    }

    public final HashMap<String, String> getRequestHeadersImpl(Context context, HashMap<String, String> clientHeaders) {
        ISFCommunicationListener communicationListener;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientHeaders, "clientHeaders");
        HashMap<String, String> mapZgyCN88q = p497q7.LNd998w.zgyCN88q();
        SFArtifact sFArtifact = SFArtifact.getInstance();
        String sSOToken = (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) ? null : communicationListener.getSSOToken(context);
        if (!StringUtils.isEmpty(sSOToken)) {
            Intrinsics.checkNotNull(mapZgyCN88q);
            mapZgyCN88q.put("sso_token", sSOToken);
        }
        mapZgyCN88q.put("Content-Type", "application/json");
        mapZgyCN88q.put("source", "SFSDK");
        mapZgyCN88q.putAll(getClientHeadersImpl(clientHeaders));
        Intrinsics.checkNotNull(mapZgyCN88q);
        return mapZgyCN88q;
    }

    public final void handleApiResponseImpl(IJRPaytmDataModel model, SFDataCallbackListener listener, String verticalName, int clientType, IGAEnableListener gaEnableListener, Function0<SanitizedResponseModel> previousResponseModel, boolean isRefresh, RecoUtils recoUtils, HomeResponse response, VRequestModel vRequestModel) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        if (response != null) {
            List<Page> page = response.getPage();
            if (page != null ? !page.isEmpty() : false) {
                response.setDataSource(HomeUtils.INSTANCE.getDATA_SOURCE_NETWORK());
                SanitizedResponseModel sanitizedResponse$default = SFUtils.getSanitizedResponse$default(SFUtils.INSTANCE, response, false, verticalName, clientType, gaEnableListener, null, null, recoUtils, previousResponseModel != null ? previousResponseModel.invoke() : null, isRefresh, vRequestModel, 96, null);
                if (!sanitizedResponse$default.getRvWidgets().isEmpty() || !sanitizedResponse$default.getSfWidgets().isEmpty()) {
                    listener.onSuccess(new Pair<>(response, sanitizedResponse$default));
                    return;
                }
                NetworkCustomError networkCustomError = new NetworkCustomError();
                networkCustomError.setErrorType(NetworkCustomError.ErrorType.ParsingError);
                Unit unit = Unit.INSTANCE;
                listener.onFailure(1000, model, networkCustomError);
                return;
            }
        }
        NetworkCustomError networkCustomError2 = new NetworkCustomError();
        networkCustomError2.setErrorType(NetworkCustomError.ErrorType.ParsingError);
        Unit unit2 = Unit.INSTANCE;
        listener.onFailure(1000, model, networkCustomError2);
    }

    public final boolean isCallerVerticalHomeImpl(String url) {
        String lastPathSegment;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
                return false;
            }
            return StringsKt.equals(lastPathSegment, SFConstants.HOME_VERTICAL_URL_PATH_SUFFIX, true);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return false;
        }
    }

    public final boolean isStoreFrontUrlImpl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0 || !URLUtil.isValidUrl(url)) {
            return false;
        }
        if (sfValidUrlList.contains(new URL(url).getHost())) {
            return true;
        }
        return StringsKt.contains$default((CharSequence) url, (CharSequence) "api.paytm.com/storefront", false, 2, (Object) null);
    }

    public final HashMap<String, String> resolveRequestHeadersImpl(String url, Context context, HashMap<String, String> clientHeaders) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientHeaders, "clientHeaders");
        return (isStoreFrontUrlImpl(url) || SFArtifact.isDebug()) ? getRequestHeadersImpl(context, clientHeaders) : getClientHeadersImpl(clientHeaders);
    }

    public final String validateAndModifyUrlForHttp3Impl(String url, String hostNameToBeReplaced, String replacingHostName, String gtmKeyInitial) {
        String str;
        Exception exc;
        Error error;
        String path;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hostNameToBeReplaced, "hostNameToBeReplaced");
        Intrinsics.checkNotNullParameter(replacingHostName, "replacingHostName");
        Intrinsics.checkNotNullParameter(gtmKeyInitial, "gtmKeyInitial");
        try {
            if (p497q7.Lx1jI.m8rcW6() && (path = Uri.parse(url).getPath()) != null && path.length() != 0) {
                String str2 = gtmKeyInitial + path;
                boolean gTMBoolean = false;
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) SFConstants.HOME_VERTICAL_URL_PATH_SUFFIX, false, 2, (Object) null)) {
                    str2 = "sf_v2_h_paytm_homepage";
                }
                ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                if (communicationListener != null) {
                    try {
                        gTMBoolean = communicationListener.getGTMBoolean(str2, false);
                    } catch (Error e10) {
                        error = e10;
                        str = url;
                        error.toString();
                    } catch (Exception e11) {
                        exc = e11;
                        str = url;
                        exc.toString();
                    }
                }
                if (gTMBoolean) {
                    str = url;
                    try {
                        return StringsKt.replace$default(str, hostNameToBeReplaced, replacingHostName, false, 4, (Object) null);
                    } catch (Error e12) {
                        e = e12;
                        error = e;
                        error.toString();
                        return str;
                    } catch (Exception e13) {
                        e = e13;
                        exc = e;
                        exc.toString();
                        return str;
                    }
                }
            }
            str = url;
        } catch (Error e14) {
            e = e14;
            str = url;
        } catch (Exception e15) {
            e = e15;
            str = url;
        }
        return str;
    }
}
