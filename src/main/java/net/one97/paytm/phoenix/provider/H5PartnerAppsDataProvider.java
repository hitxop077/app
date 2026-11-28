package net.one97.paytm.phoenix.provider;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.UvR31Td;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J*\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0007J\b\u0010\u0015\u001a\u00020\fH\u0002J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/phoenix/provider/H5PartnerAppsDataProvider;", "", "<init>", "()V", "appData", "Ljava/util/HashMap;", "", "Lnet/one97/paytm/phoenix/provider/MiniAppData;", "partnerRawData", "getAppName", "appId", "getPartnerData", "", "context", "Landroid/content/Context;", "callback", "Lnet/one97/paytm/phoenix/provider/H5PartnerAppsDataProvider$H5PartnerAppsDataProviderCallback;", "getAppUrl", "index", "", "Lnet/one97/paytm/phoenix/provider/H5PartnerAppsDataProvider$H5PartnerAppsUrlProviderCallback;", "clearData", "getDataFromStoreFront", "Lcom/paytm/network/CJRCommonNetworkCall;", "Lnet/one97/paytm/phoenix/provider/H5PartnerAppsDataProvider$StoreFrontDataFetched;", "addCustomerIdToUrl", "url", "StoreFrontDataFetched", "H5PartnerAppsUrlProviderCallback", "H5PartnerAppsDataProviderCallback", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H5PartnerAppsDataProvider {
    private static String partnerRawData;
    public static final H5PartnerAppsDataProvider INSTANCE = new H5PartnerAppsDataProvider();
    private static final HashMap<String, MiniAppData> appData = new HashMap<>();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/H5PartnerAppsDataProvider$H5PartnerAppsDataProviderCallback;", "", "onAppUrlFetched", "", "partnetData", "", "onError", "msg", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface H5PartnerAppsDataProviderCallback {
        void onAppUrlFetched(String partnetData);

        void onError(String msg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/phoenix/provider/H5PartnerAppsDataProvider$H5PartnerAppsUrlProviderCallback;", "", "onAppUrlFetched", "", "url", "Lnet/one97/paytm/phoenix/provider/MiniAppData;", "onError", "msg", "", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface H5PartnerAppsUrlProviderCallback {
        void onAppUrlFetched(MiniAppData url);

        void onError(String msg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/phoenix/provider/H5PartnerAppsDataProvider$StoreFrontDataFetched;", "", "onDataFetched", "", "onError", "msg", "", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface StoreFrontDataFetched {
        void onDataFetched();

        void onError(String msg);
    }

    private H5PartnerAppsDataProvider() {
    }

    private final String addCustomerIdToUrl(Context context, String url) {
        StringBuilder sb2 = new StringBuilder(StringsKt.removeSuffix(url, (CharSequence) "?"));
        if (p497q7.Lx1jI.ywA25jds(context)) {
            if (StringsKt.contains$default((CharSequence) sb2, (CharSequence) "?", false, 2, (Object) null)) {
                sb2.append("&");
            } else {
                sb2.append("?");
            }
            sb2.append("customer_id=" + p497q7.Lx1jI.mdZSo(context));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void clearData() {
        if (p624ud.AAnYcst.eszJ2B0a.osx7Pl0E()) {
            appData.clear();
            partnerRawData = null;
        }
    }

    @JvmStatic
    public static final String getAppName(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        MiniAppData miniAppData = appData.get(appId);
        if (miniAppData != null) {
            return miniAppData.getName();
        }
        return null;
    }

    @JvmStatic
    public static final void getAppUrl(final Context context, final String appId, int index, final H5PartnerAppsUrlProviderCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        H5PartnerAppsDataProvider h5PartnerAppsDataProvider = INSTANCE;
        h5PartnerAppsDataProvider.clearData();
        HashMap<String, MiniAppData> map = appData;
        if (map.get(appId) != null && map.size() != 0) {
            if (callback != null) {
                callback.onAppUrlFetched(map.get(appId));
                return;
            }
            return;
        }
        final CJRCommonNetworkCall dataFromStoreFront = h5PartnerAppsDataProvider.getDataFromStoreFront(context, new StoreFrontDataFetched() { // from class: net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider$getAppUrl$request$1
            @Override // net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider.StoreFrontDataFetched
            public void onDataFetched() {
                if (H5PartnerAppsDataProvider.appData.get(appId) != null) {
                    H5PartnerAppsDataProvider.H5PartnerAppsUrlProviderCallback h5PartnerAppsUrlProviderCallback = callback;
                    if (h5PartnerAppsUrlProviderCallback != null) {
                        h5PartnerAppsUrlProviderCallback.onAppUrlFetched((MiniAppData) H5PartnerAppsDataProvider.appData.get(appId));
                        return;
                    }
                    return;
                }
                H5PartnerAppsDataProvider.H5PartnerAppsUrlProviderCallback h5PartnerAppsUrlProviderCallback2 = callback;
                if (h5PartnerAppsUrlProviderCallback2 != null) {
                    h5PartnerAppsUrlProviderCallback2.onError("AN");
                }
            }

            @Override // net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider.StoreFrontDataFetched
            public void onError(String errorMessage) {
                H5PartnerAppsDataProvider.H5PartnerAppsUrlProviderCallback h5PartnerAppsUrlProviderCallback = callback;
                if (h5PartnerAppsUrlProviderCallback != null) {
                    h5PartnerAppsUrlProviderCallback.onError(errorMessage);
                }
            }
        });
        if (dataFromStoreFront == null) {
            if (callback != null) {
                callback.onError("SW");
            }
        } else if (p497q7.Lx1jI.eGN7m5(context)) {
            dataFromStoreFront.performNetworkRequest();
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.phoenix.provider.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    H5PartnerAppsDataProvider.getAppUrl$lambda$3$lambda$2(context, dataFromStoreFront);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAppUrl$lambda$3$lambda$2(final Context context, final CJRCommonNetworkCall cJRCommonNetworkCall) {
        View viewFindViewById;
        if (!(context instanceof Activity) || (viewFindViewById = ((Activity) context).findViewById(R.id.content)) == null) {
            return;
        }
        viewFindViewById.postDelayed(new Runnable() { // from class: net.one97.paytm.phoenix.provider.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                H5PartnerAppsDataProvider.getAppUrl$lambda$3$lambda$2$lambda$1(context, cJRCommonNetworkCall);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAppUrl$lambda$3$lambda$2$lambda$1(Context context, CJRCommonNetworkCall cJRCommonNetworkCall) {
        Activity activity = (Activity) context;
        if (activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        UvR31Td.sMxPLer(cJRCommonNetworkCall, context, null);
    }

    private final CJRCommonNetworkCall getDataFromStoreFront(Context context, final StoreFrontDataFetched callback) {
        clearData();
        HashMap map = new HashMap();
        p497q7.Lx1jI.osx7Pl0E(map, context);
        String strE13FQ6 = GTMLoader.pGHyP().e13FQ6();
        if (strE13FQ6 == null || strE13FQ6.length() == 0) {
            callback.onError("SR");
            return null;
        }
        if (StringsKt.contains$default((CharSequence) strE13FQ6, (CharSequence) "?", false, 2, (Object) null)) {
            strE13FQ6 = strE13FQ6.substring(0, StringsKt.indexOf$default((CharSequence) strE13FQ6, "?", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strE13FQ6, "substring(...)");
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(context, addCustomerIdToUrl(context, strE13FQ6 + p497q7.Bv3FS.eLbhX59K(context, false) + "&device=android&resolution=" + p497q7.Lx1jI.uTIfLNK0(context)), new PaytmCommonApiListener() { // from class: net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider$getDataFromStoreFront$request$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
                if (p10 == -1) {
                    callback.onError("NW");
                } else {
                    callback.onError("SR");
                }
            }

            /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model) {
                String str;
                p741yd.MY3jR mY3jR;
                String strRemoveSuffix;
                if (!(model instanceof p741yd.MY3jR)) {
                    callback.onError("SR");
                    return;
                }
                p741yd.MY3jR mY3jR2 = (p741yd.MY3jR) model;
                ArrayList<CJRHomePageDetailV2> arrayList = mY3jR2.getmPage();
                if (arrayList != null) {
                    Iterator<T> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ArrayList<CJRHomePageLayoutV2> arrayList2 = ((CJRHomePageDetailV2) it2.next()).mHomePageLayoutList;
                        if (arrayList2 != null) {
                            for (CJRHomePageLayoutV2 cJRHomePageLayoutV2 : arrayList2) {
                                String name = cJRHomePageLayoutV2.getName();
                                ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageLayoutV2.getHomePageItemList();
                                if (homePageItemList != null) {
                                    for (CJRHomePageItem cJRHomePageItem : homePageItemList) {
                                        String url = cJRHomePageItem.getURL();
                                        String str2 = AKXHYEfN.kFiriozPDhc;
                                        String str3 = url == null ? str2 : url;
                                        String strRemoveSuffix2 = str2;
                                        for (String str4 : StringsKt.split$default((CharSequence) StringsKt.replace$default(str3, "paytmmp://mini-app?", AKXHYEfN.kFiriozPDhc, false, 4, (Object) null), new String[]{"&"}, false, 0, 6, (Object) null)) {
                                            if (StringsKt.startsWith$default(str4, p497q7.SFMiYa.DEEPLINK_URL_PREFIX, false, 2, (Object) null)) {
                                                mY3jR = mY3jR2;
                                                str = strRemoveSuffix2;
                                                try {
                                                    String strSubstring = str3.substring(StringsKt.indexOf$default((CharSequence) str3, "&url=", 0, false, 6, (Object) null) + 5, str3.length());
                                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                    strRemoveSuffix2 = StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring, (CharSequence) "\""), (CharSequence) "\"");
                                                } catch (Exception e10) {
                                                    e10.getMessage();
                                                    strRemoveSuffix2 = str;
                                                }
                                            } else {
                                                str = strRemoveSuffix2;
                                                mY3jR = mY3jR2;
                                                if (StringsKt.startsWith$default(str4, "sId=", false, 2, (Object) null)) {
                                                    try {
                                                        String strSubstring2 = str4.substring(4, str4.length());
                                                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                                        strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring2, (CharSequence) "\""), (CharSequence) "\"");
                                                    } catch (Exception e11) {
                                                        e11.getMessage();
                                                        strRemoveSuffix2 = str;
                                                    }
                                                } else {
                                                    if (StringsKt.startsWith$default(str4, "aId=", false, 2, (Object) null)) {
                                                        try {
                                                            String strSubstring3 = str4.substring(4, str4.length());
                                                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                                            strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring3, (CharSequence) "\""), (CharSequence) "\"");
                                                        } catch (Exception e12) {
                                                            e12.getMessage();
                                                            strRemoveSuffix2 = str;
                                                        }
                                                    }
                                                    strRemoveSuffix2 = str;
                                                }
                                                strRemoveSuffix2 = str;
                                                str2 = strRemoveSuffix;
                                            }
                                            mY3jR2 = mY3jR;
                                        }
                                        p741yd.MY3jR mY3jR3 = mY3jR2;
                                        String str5 = strRemoveSuffix2;
                                        if (str2.length() > 0 && str5.length() > 0) {
                                            HashMap map2 = H5PartnerAppsDataProvider.appData;
                                            String name2 = cJRHomePageItem.getName();
                                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                            String imageUrl = cJRHomePageItem.getImageUrl();
                                            Intrinsics.checkNotNullExpressionValue(imageUrl, "getImageUrl(...)");
                                            Intrinsics.checkNotNull(name);
                                            map2.put(str2, new MiniAppData(str5, name2, imageUrl, name));
                                        }
                                        mY3jR2 = mY3jR3;
                                    }
                                }
                                mY3jR2 = mY3jR2;
                            }
                        }
                        mY3jR2 = mY3jR2;
                    }
                }
                String responseRaw = mY3jR2.getResponseRaw();
                if (responseRaw != null) {
                    H5PartnerAppsDataProvider.partnerRawData = responseRaw;
                }
                callback.onDataFetched();
            }
        }, map, null, CJRCommonNetworkCall.MethodType.POST, null, new p741yd.MY3jR(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        cJRCommonNetworkCallAXYSYCVY.setDefaultParamsNeeded(false);
        return cJRCommonNetworkCallAXYSYCVY;
    }

    @JvmStatic
    public static final void getPartnerData(Context context, final H5PartnerAppsDataProviderCallback callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        H5PartnerAppsDataProvider h5PartnerAppsDataProvider = INSTANCE;
        h5PartnerAppsDataProvider.clearData();
        String str = partnerRawData;
        if (str != null && str.length() != 0) {
            if (callback != null) {
                callback.onAppUrlFetched(partnerRawData);
                return;
            }
            return;
        }
        CJRCommonNetworkCall dataFromStoreFront = h5PartnerAppsDataProvider.getDataFromStoreFront(context, new StoreFrontDataFetched() { // from class: net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider$getPartnerData$request$1
            @Override // net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider.StoreFrontDataFetched
            public void onDataFetched() {
                if (H5PartnerAppsDataProvider.partnerRawData != null) {
                    H5PartnerAppsDataProvider.H5PartnerAppsDataProviderCallback h5PartnerAppsDataProviderCallback = callback;
                    if (h5PartnerAppsDataProviderCallback != null) {
                        h5PartnerAppsDataProviderCallback.onAppUrlFetched(H5PartnerAppsDataProvider.partnerRawData);
                        return;
                    }
                    return;
                }
                H5PartnerAppsDataProvider.H5PartnerAppsDataProviderCallback h5PartnerAppsDataProviderCallback2 = callback;
                if (h5PartnerAppsDataProviderCallback2 != null) {
                    h5PartnerAppsDataProviderCallback2.onError("SR");
                }
            }

            @Override // net.one97.paytm.phoenix.provider.H5PartnerAppsDataProvider.StoreFrontDataFetched
            public void onError(String errorMessage) {
                H5PartnerAppsDataProvider.H5PartnerAppsDataProviderCallback h5PartnerAppsDataProviderCallback = callback;
                if (h5PartnerAppsDataProviderCallback != null) {
                    h5PartnerAppsDataProviderCallback.onError(errorMessage);
                }
            }
        });
        if (dataFromStoreFront != null) {
            if (p497q7.Lx1jI.eGN7m5(context)) {
                dataFromStoreFront.performNetworkRequest();
                unit = Unit.INSTANCE;
            } else if (callback != null) {
                callback.onError("SR");
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        if (callback != null) {
            callback.onError("SR");
            Unit unit2 = Unit.INSTANCE;
        }
    }
}
