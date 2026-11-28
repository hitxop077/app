package net.one97.paytm.dynamic.module.h5sdk;

import Fi.AAnYcst;
import Lp.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.provider.PhoenixFetchValuesForKeysProvider;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.PhoenixDomainControlHelper;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p497q7.SFMiYa;
import p712xd.H5DomainControlModel;
import p712xd.LNd998w;
import p712xd.MY3jR;
import p712xd.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"JC\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060&j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`'2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J3\u0010+\u001a\u00020\u00062\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060&j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`'H\u0002¢\u0006\u0004\b+\u0010,JK\u00100\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u00062\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060&j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`'2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060.H\u0002¢\u0006\u0004\b0\u00101J!\u00105\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\b3\u00104J/\u00109\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0000¢\u0006\u0004\b7\u00108J+\u0010>\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b<\u0010=JG\u0010B\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b@\u0010AJ\u001f\u0010F\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020:H\u0000¢\u0006\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lnet/one97/paytm/dynamic/module/h5sdk/H5InternalDeeplinkHandler;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "deeplink", "", "isTransparentActivity", "referrer", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "phoenixLaunchAnalytics", "handleDeeplink", "(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;)Z", "Landroid/os/Bundle;", "sParamsBundle", "Landroid/app/Activity;", "getContextToForward", "(Landroid/content/Context;Landroid/os/Bundle;)Landroid/app/Activity;", "isForwardContextEnabled", "(Landroid/os/Bundle;)Z", "verticalName", "appUniqueId", "urlOrAssetPath", ScanNPayPaymentsConstants.KEY_BUNDLE, KYCConstants.EXTRA_DEEPLINK_DATA, "isTransparent", "", "loadPageFromH5Manager", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Z)V", "Lxd/MY3jR;", "appData", "setDataForDomainControl", "(Lxd/MY3jR;)V", "mergeParams", "qParamBackend", "qParamDeepLink", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "handleMergeParams", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;", "queryParamsMap", "mapToQueryParamsString", "(Ljava/util/HashMap;)Ljava/lang/String;", "qParam", "", "listOfExcludedQueryKeys", "addQueryStringToMap", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/List;)V", "path", "handlePathParam$Jarvis_paytmRelease", "(Ljava/lang/String;Lxd/MY3jR;)Ljava/lang/String;", "handlePathParam", "dataString", "handleQueryParams$Jarvis_paytmRelease", "(ZLxd/MY3jR;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "handleQueryParams", "Lorg/json/JSONObject;", "sParamsFromDeepLink", "handleStartupParams$Jarvis_paytmRelease", "(Lxd/MY3jR;Lorg/json/JSONObject;Landroid/os/Bundle;)V", "handleStartupParams", SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY, "addDataToBundle$Jarvis_paytmRelease", "(Landroid/os/Bundle;Lxd/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Z)V", "addDataToBundle", "data", "addJsonDataInBundle$Jarvis_paytmRelease", "(Landroid/os/Bundle;Lorg/json/JSONObject;)V", "addJsonDataInBundle", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H5InternalDeeplinkHandler {
    public static final int $stable = 0;
    public static final H5InternalDeeplinkHandler INSTANCE = new H5InternalDeeplinkHandler();

    private H5InternalDeeplinkHandler() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addQueryStringToMap(String qParam, HashMap<String, String> queryParamsMap, List<String> listOfExcludedQueryKeys) {
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(qParam, (CharSequence) "?"), new String[]{"&"}, false, 0, 6, (Object) null);
        Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        for (String str : TypeIntrinsics.asMutableList(listSplit$default)) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) str, new String[]{SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null);
            Intrinsics.checkNotNull(listSplit$default2, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
            List listAsMutableList = TypeIntrinsics.asMutableList(listSplit$default2);
            if (!listAsMutableList.isEmpty() && !listOfExcludedQueryKeys.contains(listAsMutableList.get(0))) {
                queryParamsMap.put(listAsMutableList.get(0), str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addQueryStringToMap$default(H5InternalDeeplinkHandler h5InternalDeeplinkHandler, String str, HashMap map, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = CollectionsKt.mutableListOf("");
        }
        h5InternalDeeplinkHandler.addQueryStringToMap(str, map, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity getContextToForward(Context context, Bundle sParamsBundle) {
        if (isForwardContextEnabled(sParamsBundle) && (context instanceof Activity)) {
            return (Activity) context;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v33, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v35, types: [T, java.lang.String] */
    @JvmStatic
    public static final boolean handleDeeplink(final Context context, final String deeplink, final boolean isTransparentActivity, String referrer, final PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        String strReplace$default = StringsKt.replace$default(deeplink, "paytmmp://mini-app?", "", false, 4, (Object) null);
        List listSplit$default = StringsKt.split$default((CharSequence) strReplace$default, new String[]{"&"}, false, 0, 6, (Object) null);
        Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        List listAsMutableList = TypeIntrinsics.asMutableList(listSplit$default);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String strRemoveSuffix = "";
        objectRef.element = "";
        final Bundle bundle = new Bundle();
        bundle.putAll(PhoenixManagerImpl.INSTANCE.getDefaultBundleData(context));
        if (referrer != null && referrer.length() != 0) {
            bundle.putString("referrer", referrer);
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "";
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String str2 = strReplace$default;
        final HashMap map = new HashMap();
        map.put("deeplink", deeplink);
        Iterator it2 = listAsMutableList.iterator();
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            Iterator it3 = it2;
            if (StringsKt.startsWith$default(str3, "aId=", false, 2, (Object) null)) {
                try {
                    String strSubstring = str3.substring(4, str3.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    ?? RemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring, (CharSequence) "\""), (CharSequence) "\"");
                    objectRef.element = RemoveSuffix;
                    map.put("aId", RemoveSuffix);
                } catch (Exception e10) {
                    e10.getMessage();
                }
                str = str2;
            } else {
                str = str2;
                if (StringsKt.startsWith$default(str3, "data=", false, 2, (Object) null)) {
                    try {
                        String strSubstring2 = str3.substring(5, str3.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        byte[] bArrDecode = Base64.decode(StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring2, (CharSequence) "\""), (CharSequence) "\""), 0);
                        Intrinsics.checkNotNull(bArrDecode);
                        Charset charsetForName = Charset.forName("UTF-8");
                        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                        Object objNextValue = new JSONTokener(new String(bArrDecode, charsetForName)).nextValue();
                        Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject = (JSONObject) objNextValue;
                        objectRef2.element = jSONObject.optString("params");
                        objectRef3.element = jSONObject.optString("path");
                        jSONObject.optInt("index");
                        ?? OptJSONObject = jSONObject.optJSONObject("sparams");
                        objectRef4.element = OptJSONObject;
                        booleanRef.element = OptJSONObject != 0 ? OptJSONObject.optBoolean("phoenixPopup") : false;
                        Objects.toString(objectRef4.element);
                    } catch (Exception e11) {
                        e11.getMessage();
                    }
                } else if (StringsKt.startsWith$default(str3, SFMiYa.DEEPLINK_URL_PREFIX, false, 2, (Object) null)) {
                    try {
                        String strSubstring3 = str3.substring(4, str3.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring3, (CharSequence) "\""), (CharSequence) "\"");
                    } catch (Exception e12) {
                        e12.getMessage();
                    }
                }
            }
            it2 = it3;
            str2 = str;
        }
        final String str4 = str2;
        if (isTransparentActivity || booleanRef.element) {
            map.put("isTransparentActivity", "Y");
        }
        T t10 = objectRef.element;
        T t11 = objectRef2.element;
        T t12 = objectRef3.element;
        Objects.toString(t10);
        bundle.toString();
        Objects.toString(t11);
        Objects.toString(t12);
        if (StringsKt.isBlank((CharSequence) objectRef.element)) {
            if (phoenixLaunchAnalytics != null) {
                return false;
            }
            new PhoenixLaunchAnalytics((String) objectRef.element, true, deeplink, null, null, false, false, 120, null).uYRSwDm("App ID is null");
            Unit unit = Unit.INSTANCE;
            return false;
        }
        boolean zEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.BACKEND_CONFIG_STATUS);
        if (!RFQ3AA8.eLbhX59K() || zEszJ2B0a) {
            net.one97.paytm.h5.provider.RFQ3AA8.rtsRj(context, (String) objectRef.element, new net.one97.paytm.h5.provider.RFQ3AA8.MY3jR() { // from class: net.one97.paytm.dynamic.module.h5sdk.H5InternalDeeplinkHandler.handleDeeplink.3
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.String] */
                /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.String] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
                public void onAppDataFetched(MY3jR appData, boolean fromMemoryMap) throws JSONException {
                    String lowerCase;
                    String lowerCase2;
                    N1vNRFSd urlMetaInfo;
                    String appDeepLink;
                    String str5;
                    String str6;
                    PhoenixLaunchAnalytics phoenixLaunchAnalytics2 = phoenixLaunchAnalytics;
                    PhoenixLaunchAnalytics phoenixLaunchAnalytics3 = phoenixLaunchAnalytics2 == null ? new PhoenixLaunchAnalytics(objectRef.element, true, deeplink, null, null, false, false, 112, null) : phoenixLaunchAnalytics2;
                    String sourceName = net.one97.paytm.phoenix.util.MY3jR.BATCH.getSourceName();
                    net.one97.paytm.phoenix.util.MY3jR mY3jR = net.one97.paytm.phoenix.util.MY3jR.LOCAL_BATCH;
                    HashSet hashSetHashSetOf = SetsKt.hashSetOf(sourceName, mY3jR.getSourceName());
                    if (appData == null || (str6 = appData.aid_data_source) == null) {
                        lowerCase = null;
                    } else {
                        lowerCase = str6.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    boolean zContains = CollectionsKt.contains(hashSetHashSetOf, lowerCase);
                    boolean zAreEqual = appData != null ? Intrinsics.areEqual(appData.getServerCacheStatus(), Boolean.TRUE) : false;
                    if (appData == null || (str5 = appData.aid_data_source) == null) {
                        lowerCase2 = null;
                    } else {
                        lowerCase2 = str5.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    }
                    phoenixLaunchAnalytics3.rrOpSI(zContains, zAreEqual, fromMemoryMap, Intrinsics.areEqual(lowerCase2, mY3jR.getSourceName()));
                    if (appData == null) {
                        HashMap<String, String> map2 = map;
                        phoenixLaunchAnalytics3.uYRSwDm("H5 App Data Response Null");
                        PhoenixManager.loadError((Integer) 2, map2, phoenixLaunchAnalytics3);
                        return;
                    }
                    Ref.ObjectRef<String> objectRef5 = objectRef3;
                    Ref.ObjectRef<JSONObject> objectRef6 = objectRef4;
                    Ref.ObjectRef<String> objectRef7 = objectRef2;
                    String str7 = str4;
                    Bundle bundle2 = bundle;
                    String str8 = deeplink;
                    boolean z10 = isTransparentActivity;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    Ref.ObjectRef<String> objectRef8 = objectRef;
                    Context context2 = context;
                    HashMap<String, String> map3 = map;
                    p712xd.RFQ3AA8 metaInfo = appData.getMetaInfo();
                    if (metaInfo == null || (urlMetaInfo = metaInfo.getUrlMetaInfo()) == null || (appDeepLink = urlMetaInfo.getAppDeepLink()) == null) {
                        phoenixLaunchAnalytics3.uYRSwDm("H5 App Data Response API URL Null");
                        PhoenixManager.loadError((Integer) 2, map3, phoenixLaunchAnalytics3);
                        return;
                    }
                    PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
                    String appType = appData.getAppType();
                    Intrinsics.checkNotNullExpressionValue(appType, "getAppType(...)");
                    if (companion.rtsRj(appType)) {
                        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new H5InternalDeeplinkHandler$handleDeeplink$3$onAppDataFetched$1$1$1(appDeepLink, null), 3, null);
                    }
                    H5InternalDeeplinkHandler h5InternalDeeplinkHandler = H5InternalDeeplinkHandler.INSTANCE;
                    objectRef5.element = h5InternalDeeplinkHandler.handlePathParam$Jarvis_paytmRelease(objectRef5.element, appData);
                    Bundle bundle3 = new Bundle();
                    h5InternalDeeplinkHandler.handleStartupParams$Jarvis_paytmRelease(appData, objectRef6.element, bundle3);
                    ?? HandleQueryParams$Jarvis_paytmRelease = h5InternalDeeplinkHandler.handleQueryParams$Jarvis_paytmRelease(bundle3.getBoolean("mergeParams", false), appData, objectRef7.element, str7);
                    objectRef7.element = HandleQueryParams$Jarvis_paytmRelease;
                    h5InternalDeeplinkHandler.addDataToBundle$Jarvis_paytmRelease(bundle2, appData, str8, objectRef5.element, HandleQueryParams$Jarvis_paytmRelease, bundle3, z10 || booleanRef2.element);
                    PhoenixManagerImpl.INSTANCE.addAppListingData(objectRef8.element);
                    String str9 = StringsKt.trim((CharSequence) appDeepLink).toString() + ((Object) objectRef5.element) + ((Object) objectRef7.element);
                    phoenixLaunchAnalytics3.htsFy(str9);
                    phoenixLaunchAnalytics3.yxejkub();
                    Objects.toString(context2);
                    PhoenixManager.loadPage$default(objectRef8.element, str9, null, bundle2, null, false, null, null, h5InternalDeeplinkHandler.getContextToForward(context2, bundle3), phoenixLaunchAnalytics3, 240, null);
                }

                @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
                public void onError(net.one97.paytm.h5.provider.RFQ3AA8.AAnYcst miniAppDataError) throws JSONException {
                    Intrinsics.checkNotNullParameter(miniAppDataError, "miniAppDataError");
                    PhoenixLaunchAnalytics phoenixLaunchAnalytics2 = phoenixLaunchAnalytics;
                    if (phoenixLaunchAnalytics2 == null) {
                        phoenixLaunchAnalytics2 = new PhoenixLaunchAnalytics(objectRef.element, true, deeplink, null, null, false, false, 120, null);
                    }
                    phoenixLaunchAnalytics2.rrOpSI(false, miniAppDataError.eLbhX59K(), false, false);
                    phoenixLaunchAnalytics2.uYRSwDm("Miniapp backend API Error");
                    map.put("apiErrorCode", String.valueOf(miniAppDataError.eszJ2B0a()));
                    map.put("apiErrorMessage", net.one97.paytm.h5.provider.RFQ3AA8.eszJ2B0a.c1pvtY(miniAppDataError.eszJ2B0a()));
                    String strAXYSYCVY = miniAppDataError.aXYSYCVY();
                    if (strAXYSYCVY != null) {
                        int iHashCode = strAXYSYCVY.hashCode();
                        if (iHashCode == -740998855) {
                            if (strAXYSYCVY.equals("Login Skipped")) {
                                if (isTransparentActivity || booleanRef.element) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("message", "Couldn't present popup");
                                    jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.FORBIDDEN.ordinal());
                                    PhoenixManager.sendErrorOnSubscribeEvent$default("showPhoenixPopup", jSONObject2, context, false, 8, null);
                                    PhoenixManager.unRegisterAlwaysActiveReceiver("showPhoenixPopup", context);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (iHashCode == 2093) {
                            if (strAXYSYCVY.equals("AN")) {
                                PhoenixManager.loadError((Integer) 2, map, phoenixLaunchAnalytics2);
                            }
                        } else if (iHashCode == 2505) {
                            if (strAXYSYCVY.equals("NW")) {
                                PhoenixManager.loadError((Integer) 5, map, phoenixLaunchAnalytics2);
                            }
                        } else if (iHashCode == 2655 && strAXYSYCVY.equals("SR")) {
                            PhoenixManager.loadError((Integer) 6, map, phoenixLaunchAnalytics2);
                        }
                    }
                }
            });
            return true;
        }
        JSONObject jSONObject2 = (JSONObject) objectRef4.element;
        if (jSONObject2 != null) {
            INSTANCE.addJsonDataInBundle$Jarvis_paytmRelease(bundle, jSONObject2);
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("H5InternalDeeplinkHandler", "Staging app startup params: " + bundle);
        Object obj = objectRef3.element;
        Object obj2 = objectRef2.element;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) strRemoveSuffix);
        sb2.append(obj);
        sb2.append(obj2);
        String string = sb2.toString();
        PhoenixLaunchAnalytics phoenixLaunchAnalytics2 = phoenixLaunchAnalytics == null ? new PhoenixLaunchAnalytics((String) objectRef.element, true, deeplink, string, null, false, false, 112, null) : phoenixLaunchAnalytics;
        phoenixLaunchAnalytics2.yxejkub();
        PhoenixManager.loadPage$default((String) objectRef.element, string, null, bundle, null, false, null, null, null, phoenixLaunchAnalytics2, 496, null);
        return true;
    }

    public static /* synthetic */ boolean handleDeeplink$default(Context context, String str, boolean z10, String str2, PhoenixLaunchAnalytics phoenixLaunchAnalytics, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return handleDeeplink(context, str, z10, str2, phoenixLaunchAnalytics);
    }

    private final HashMap<String, String> handleMergeParams(boolean mergeParams, String qParamBackend, String qParamDeepLink) {
        HashMap<String, String> map = new HashMap<>();
        if (mergeParams) {
            if (!TextUtils.isEmpty(qParamBackend)) {
                addQueryStringToMap$default(this, qParamBackend, map, null, 4, null);
            }
            addQueryStringToMap$default(this, qParamDeepLink, map, null, 4, null);
            return map;
        }
        if (TextUtils.isEmpty(qParamDeepLink)) {
            addQueryStringToMap$default(this, qParamBackend, map, null, 4, null);
            return map;
        }
        addQueryStringToMap$default(this, qParamDeepLink, map, null, 4, null);
        return map;
    }

    private final boolean isForwardContextEnabled(Bundle sParamsBundle) {
        return sParamsBundle.getBoolean("FORWARD_CONTEXT_FOR_NEW_TASK", false);
    }

    @JvmStatic
    public static final void loadPageFromH5Manager(Context context, String verticalName, String appUniqueId, String urlOrAssetPath, Bundle bundle, String deeplinkData, boolean isTransparent) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new PhoenixFetchValuesForKeysProvider(verticalName));
        PhoenixManagerImpl.INSTANCE.loadPage(context, appUniqueId, urlOrAssetPath, bundle, deeplinkData, isTransparent, null, arrayList);
    }

    public static /* synthetic */ void loadPageFromH5Manager$default(Context context, String str, String str2, String str3, Bundle bundle, String str4, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        loadPageFromH5Manager(context, str, str2, str3, bundle, str4, z10);
    }

    private final String mapToQueryParamsString(HashMap<String, String> queryParamsMap) {
        String str = queryParamsMap.size() > 0 ? "?" : "";
        Collection<String> collectionValues = queryParamsMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        int i10 = 0;
        for (Object obj : collectionValues) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i10 != 0) {
                str = ((Object) str) + "&";
            }
            str = ((Object) str) + str2;
            i10 = i11;
        }
        return str;
    }

    private final void setDataForDomainControl(MY3jR appData) {
        H5DomainControlModel domainControl = appData.getDomainControl();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("H5InternalDeeplinkHandler", "setDataForDomainControl: " + domainControl);
        if (domainControl != null) {
            List<String> blacklist = domainControl.getBlacklist();
            List<String> whiteList = domainControl.getWhiteList();
            PhoenixDomainControlHelper phoenixDomainControlHelper = PhoenixDomainControlHelper.eszJ2B0a;
            phoenixDomainControlHelper.n84TFkA9(blacklist);
            phoenixDomainControlHelper.bsO5Vo(whiteList);
        }
    }

    public final void addDataToBundle$Jarvis_paytmRelease(Bundle extraData, MY3jR appData, String deeplink, String path, String qParam, Bundle sParamsBundle, boolean isTransparentActivity) {
        Boolean allow3PCookie;
        N1vNRFSd urlMetaInfo;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(qParam, "qParam");
        Intrinsics.checkNotNullParameter(sParamsBundle, "sParamsBundle");
        Bundle bundle = new Bundle();
        bundle.putBoolean("isFromDeeplink", true);
        bundle.putString("app_name", appData.getAppName());
        bundle.putString("aid_data_source", appData.aid_data_source);
        p712xd.RFQ3AA8 metaInfo = appData.getMetaInfo();
        String icon = null;
        bundle.putString("category", metaInfo != null ? metaInfo.getCategoryName() : null);
        p712xd.RFQ3AA8 metaInfo2 = appData.getMetaInfo();
        bundle.putString("title", metaInfo2 != null ? metaInfo2.getTitle() : null);
        p712xd.RFQ3AA8 metaInfo3 = appData.getMetaInfo();
        bundle.putString("subtitle", metaInfo3 != null ? metaInfo3.getSubtitle() : null);
        bundle.putString("deeplink", deeplink);
        p712xd.RFQ3AA8 metaInfo4 = appData.getMetaInfo();
        if (metaInfo4 != null && (urlMetaInfo = metaInfo4.getUrlMetaInfo()) != null) {
            icon = urlMetaInfo.getIcon();
        }
        bundle.putString(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, icon);
        bundle.putString("appType", appData.getAppType());
        bundle.putString("clientId", appData.clientId);
        bundle.putString("path", path);
        bundle.putString("qParam", qParam);
        bundle.putBoolean("isTransparentActivity", isTransparentActivity);
        bundle.putString("loaderType", appData.getMetaInfo().getLoaderType());
        p712xd.RFQ3AA8 metaInfo5 = appData.getMetaInfo();
        if (metaInfo5 != null && (allow3PCookie = metaInfo5.getAllow3PCookie()) != null) {
            boolean zBooleanValue = allow3PCookie.booleanValue();
            p712xd.RFQ3AA8 metaInfo6 = appData.getMetaInfo();
            if (metaInfo6 != null) {
                metaInfo6.getAllow3PCookie();
            }
            bundle.putBoolean("allow3PCookie", zBooleanValue);
        }
        extraData.putBundle("sParams", sParamsBundle);
        bundle.putString("vertical_name", appData.getVerticalName());
        if (StringsKt.equals(appData.getAppType(), "EXTERNAL_TRANSACTIONAL", true) || StringsKt.equals(appData.getAppType(), "EXTERNAL_NON_TRANSACTIONAL", true)) {
            setDataForDomainControl(appData);
            bundle.putBoolean("enable", appData.getDomainControl().getEnable());
            bundle.putBoolean("allowRedirection", appData.getDomainControl().getAllowRedirection());
        }
        extraData.putBundle("Phoenix SDK Params", bundle);
    }

    public final void addJsonDataInBundle$Jarvis_paytmRelease(Bundle bundle, JSONObject data) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<String> itKeys = data.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = data.opt(next);
            if (objOpt instanceof Boolean) {
                bundle.putBoolean(next, ((Boolean) objOpt).booleanValue());
            } else if (objOpt instanceof Byte) {
                bundle.putByte(next, ((Number) objOpt).byteValue());
            } else if (objOpt instanceof Character) {
                bundle.putChar(next, ((Character) objOpt).charValue());
            } else if (objOpt instanceof Short) {
                bundle.putShort(next, ((Number) objOpt).shortValue());
            } else if (objOpt instanceof Integer) {
                bundle.putInt(next, ((Number) objOpt).intValue());
            } else if (objOpt instanceof Long) {
                bundle.putLong(next, ((Number) objOpt).longValue());
            } else if (objOpt instanceof Float) {
                bundle.putFloat(next, ((Number) objOpt).floatValue());
            } else if (objOpt instanceof Double) {
                bundle.putDouble(next, ((Number) objOpt).doubleValue());
            } else if (objOpt instanceof BigDecimal) {
                bundle.putDouble(next, ((BigDecimal) objOpt).doubleValue());
            } else if (objOpt instanceof String) {
                bundle.putString(next, (String) objOpt);
            } else if (objOpt instanceof CharSequence) {
                bundle.putCharSequence(next, (CharSequence) objOpt);
            } else if (objOpt instanceof JSONArray) {
                bundle.putString(next, ((JSONArray) objOpt).toString());
            } else if (objOpt instanceof JSONObject) {
                bundle.putString(next, ((JSONObject) objOpt).toString());
            }
        }
    }

    public final String handlePathParam$Jarvis_paytmRelease(String path, MY3jR appData) {
        p712xd.RFQ3AA8 metaInfo;
        LNd998w startupParams;
        String path2;
        Intrinsics.checkNotNullParameter(path, "path");
        if (TextUtils.isEmpty(path)) {
            return (appData == null || (metaInfo = appData.getMetaInfo()) == null || (startupParams = metaInfo.getStartupParams()) == null || (path2 = startupParams.getPath()) == null) ? "" : path2;
        }
        return path;
    }

    public final String handleQueryParams$Jarvis_paytmRelease(boolean mergeParams, MY3jR appData, String qParam, String dataString) {
        String params;
        LNd998w startupParams;
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(qParam, "qParam");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        p712xd.RFQ3AA8 metaInfo = appData.getMetaInfo();
        if (metaInfo == null || (startupParams = metaInfo.getStartupParams()) == null || (params = startupParams.getParams()) == null) {
            params = "";
        }
        HashMap<String, String> mapHandleMergeParams = handleMergeParams(mergeParams, params, qParam);
        if (StringsKt.equals(appData.getAppType(), "INTERNAL_TRANSACTIONAL", true) || StringsKt.equals(appData.getAppType(), "INTERNAL_NON_TRANSACTIONAL", true)) {
            addQueryStringToMap(dataString, mapHandleMergeParams, CollectionsKt.mutableListOf("aId", "data", "source", "url"));
        }
        return mapToQueryParamsString(mapHandleMergeParams);
    }

    public final void handleStartupParams$Jarvis_paytmRelease(MY3jR appData, JSONObject sParamsFromDeepLink, Bundle sParamsBundle) {
        JSONObject jSONObjectOptJSONObject;
        p712xd.RFQ3AA8 metaInfo;
        LNd998w startupParams;
        Intrinsics.checkNotNullParameter(sParamsBundle, "sParamsBundle");
        HashMap<String, Object> sparams = (appData == null || (metaInfo = appData.getMetaInfo()) == null || (startupParams = metaInfo.getStartupParams()) == null) ? null : startupParams.getSparams();
        Objects.toString(sparams);
        HashMap map = new HashMap();
        if (sparams != null) {
            for (Map.Entry<String, Object> entry : sparams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Double) {
                    map.put(key, Integer.valueOf((int) ((Number) value).doubleValue()));
                } else {
                    map.put(key, value);
                }
            }
        }
        if (map.isEmpty()) {
            if (sParamsFromDeepLink != null) {
                INSTANCE.addJsonDataInBundle$Jarvis_paytmRelease(sParamsBundle, sParamsFromDeepLink);
            }
        } else if (sParamsFromDeepLink == null || sParamsFromDeepLink.length() == 0) {
            INSTANCE.addJsonDataInBundle$Jarvis_paytmRelease(sParamsBundle, new JSONObject(map));
        } else {
            Iterator<String> itKeys = sParamsFromDeepLink.keys();
            JSONObject jSONObject = new JSONObject();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String str = next;
                jSONObject.put(str, sParamsFromDeepLink.opt(str));
                if (map.containsKey(next)) {
                    map.remove(next);
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                jSONObject.put((String) entry2.getKey(), entry2.getValue());
            }
            INSTANCE.addJsonDataInBundle$Jarvis_paytmRelease(sParamsBundle, jSONObject);
        }
        if (sParamsFromDeepLink != null && (jSONObjectOptJSONObject = sParamsFromDeepLink.optJSONObject("loaderConfig")) != null) {
            Bundle bundle = new Bundle();
            INSTANCE.addJsonDataInBundle$Jarvis_paytmRelease(bundle, jSONObjectOptJSONObject);
            sParamsBundle.putBundle("loaderConfig", bundle);
        }
        Objects.toString(sParamsBundle);
    }
}
