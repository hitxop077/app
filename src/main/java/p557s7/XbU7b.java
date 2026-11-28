package p557s7;

import C6.AAnYcst;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.UrlUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p136ed.W7Cnq5;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public static boolean osx7Pl0E;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final HashMap aXYSYCVY = new HashMap();
    public static final HashMap eLbhX59K = new HashMap();
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: s7.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(XbU7b.rjljd6i());
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: s7.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(XbU7b.sMxPLer());
        }
    });
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public MY3jR(AAnYcst aAnYcst, Function0 function0, Context context) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = function0;
            this.gmzPK = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            xbU7b.nyeBEo("Error metaData config timeout api error - " + i10 + " " + iJRPaytmDataModel + " " + networkCustomError);
            XbU7b.osx7Pl0E = false;
            xbU7b.eImdmIyv(this.gmzPK);
            this.vo5p9AUA.invoke();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            boolean z10;
            if (iJRPaytmDataModel instanceof APITimeouts) {
                new Gson().toJson(iJRPaytmDataModel);
                APITimeouts mY3jR = (APITimeouts) iJRPaytmDataModel;
                List<EndPointTimeoutsItem> apiConfigs = mY3jR.getApiConfigs();
                if (apiConfigs == null || !(!apiConfigs.isEmpty())) {
                    z10 = false;
                } else {
                    this.njNibPNp.wtGiK9b("timeouts_config", new Gson().toJson(mY3jR.getApiConfigs()).toString(), false);
                    XbU7b.eszJ2B0a.jdF33N(mY3jR);
                    z10 = true;
                }
                List<EndPointTimeoutsItem> apiConfigPostApi = mY3jR.getApiConfigPostApi();
                if (apiConfigPostApi != null && (!apiConfigPostApi.isEmpty())) {
                    this.njNibPNp.wtGiK9b("timeouts_config_post_api", new Gson().toJson(mY3jR.getApiConfigPostApi()).toString(), false);
                    XbU7b.eszJ2B0a.wtGiK9b(mY3jR);
                    z10 = true;
                }
                JsonObject featureConfigs = mY3jR.getFeatureConfigs();
                if (featureConfigs != null && !featureConfigs.isJsonNull() && mY3jR.getFeatureConfigs().isJsonObject()) {
                    this.njNibPNp.wtGiK9b("feature_config", mY3jR.getFeatureConfigs().toString(), false);
                    XbU7b.eszJ2B0a.zPJpxWz(mY3jR.getFeatureConfigs());
                    z10 = true;
                }
                try {
                    JsonObject featureConfigs2 = ((APITimeouts) iJRPaytmDataModel).getFeatureConfigs();
                    if (featureConfigs2 != null && featureConfigs2.has("pdi_config_v2")) {
                        this.njNibPNp.wtGiK9b("pdi_config_v2", ((APITimeouts) iJRPaytmDataModel).getFeatureConfigs().get("pdi_config_v2").getAsString(), false);
                    }
                } catch (Exception unused) {
                }
                if (z10) {
                    this.njNibPNp.nyeBEo("api_config_last_fetch_time_in_millis", System.currentTimeMillis(), false);
                }
            }
            XbU7b.osx7Pl0E = false;
            this.vo5p9AUA.invoke();
        }
    }

    public static final Unit n84TFkA9() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void oyaOvpOs(XbU7b xbU7b, Context context, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function0 = new Function0() { // from class: s7.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return XbU7b.n84TFkA9();
                }
            };
        }
        xbU7b.rtsRj(context, function0);
    }

    public static final int rjljd6i() {
        return p136ed.XbU7b.zDWsfFRp().getInteger("api_timeout_fetch_interval_hours", 24);
    }

    public static final boolean sMxPLer() {
        return p136ed.XbU7b.zDWsfFRp().getBoolean("api_network_timeout_enabled", true);
    }

    public final boolean bsO5Vo() {
        return ((Boolean) ivfTYNl.getValue()).booleanValue();
    }

    public final APITimeouts c1pvtY(Context context) {
        nyeBEo("loading API timeouts from preferences");
        try {
            String strBsO5Vo = mTWLV(context).bsO5Vo("timeouts_config", null, false);
            if (strBsO5Vo == null) {
                eszJ2B0a.nyeBEo("No API timeouts found in preferences");
                return null;
            }
            return (APITimeouts) new Gson().fromJson("{\"timeouts_config\":" + strBsO5Vo + "}", APITimeouts.class);
        } catch (IOException e10) {
            nyeBEo("Exception in loading timeouts from pref = " + e10.getMessage() + ", " + e10);
        }
    }

    public final void eImdmIyv(Context context) {
        JsonObject jsonObjectMK94T;
        nyeBEo("starting metaData config loading from cache preferences");
        if (aXYSYCVY.isEmpty()) {
            APITimeouts mY3jRC1pvtY = c1pvtY(context);
            if (mY3jRC1pvtY != null) {
                eszJ2B0a.jdF33N(mY3jRC1pvtY);
            }
            APITimeouts mY3jRETQUrp = eTQUrp(context);
            if (mY3jRETQUrp != null) {
                eszJ2B0a.wtGiK9b(mY3jRETQUrp);
            }
        }
        if (!q1ORKN().isEmpty() || (jsonObjectMK94T = mK94T(context)) == null) {
            return;
        }
        eszJ2B0a.zPJpxWz(jsonObjectMK94T);
    }

    public final APITimeouts eTQUrp(Context context) {
        nyeBEo("loading API timeouts from preferences");
        try {
            String strBsO5Vo = mTWLV(context).bsO5Vo("timeouts_config_post_api", null, false);
            if (strBsO5Vo == null) {
                eszJ2B0a.nyeBEo("No API timeouts found in preferences");
                return null;
            }
            return (APITimeouts) new Gson().fromJson("{\"timeouts_config_post_api\":" + strBsO5Vo + "}", APITimeouts.class);
        } catch (IOException e10) {
            nyeBEo("Exception in loading timeouts from pref = " + e10.getMessage() + ", " + e10);
        }
    }

    public final void jAM6dcNA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        oyaOvpOs(this, context, null, 2, null);
    }

    public final void jdF33N(APITimeouts mY3jR) {
        List<EndPointTimeoutsItem> listFilterNotNull;
        nyeBEo("updating timeouts map");
        HashMap map = aXYSYCVY;
        if (!map.isEmpty()) {
            map.clear();
        }
        List<EndPointTimeoutsItem> apiConfigs = mY3jR.getApiConfigs();
        if (apiConfigs != null && (listFilterNotNull = CollectionsKt.filterNotNull(apiConfigs)) != null) {
            for (EndPointTimeoutsItem endPointTimeoutsItem : listFilterNotNull) {
                Timeouts timeouts = endPointTimeoutsItem.getTimeouts();
                Integer readTimeout = timeouts != null ? timeouts.getReadTimeout() : null;
                Timeouts timeouts2 = endPointTimeoutsItem.getTimeouts();
                Integer writeTimeout = timeouts2 != null ? timeouts2.getWriteTimeout() : null;
                Timeouts timeouts3 = endPointTimeoutsItem.getTimeouts();
                Integer connectTimeout = timeouts3 != null ? timeouts3.getConnectTimeout() : null;
                Timeouts timeouts4 = endPointTimeoutsItem.getTimeouts();
                Integer maxNumRetries = timeouts4 != null ? timeouts4.getMaxNumRetries() : null;
                Timeouts timeouts5 = endPointTimeoutsItem.getTimeouts();
                Float backoffMultiplier = timeouts5 != null ? timeouts5.getBackoffMultiplier() : null;
                Timeouts timeouts6 = endPointTimeoutsItem.getTimeouts();
                Integer retryTimeoutMultiplier = timeouts6 != null ? timeouts6.getRetryTimeoutMultiplier() : null;
                Timeouts timeouts7 = endPointTimeoutsItem.getTimeouts();
                Integer retryIntervalMultiplier = timeouts7 != null ? timeouts7.getRetryIntervalMultiplier() : null;
                Timeouts timeouts8 = endPointTimeoutsItem.getTimeouts();
                Integer retryAfter = timeouts8 != null ? timeouts8.getRetryAfter() : null;
                Timeouts timeouts9 = endPointTimeoutsItem.getTimeouts();
                String retryTimeoutStratergy = timeouts9 != null ? timeouts9.getRetryTimeoutStratergy() : null;
                Timeouts timeouts10 = endPointTimeoutsItem.getTimeouts();
                Timeouts timeouts11 = new Timeouts(connectTimeout, writeTimeout, readTimeout, maxNumRetries, backoffMultiplier, timeouts10 != null ? timeouts10.getRetryIntervalStratergy() : null, retryTimeoutStratergy, retryIntervalMultiplier, retryTimeoutMultiplier, retryAfter);
                List<String> endPoints = endPointTimeoutsItem.getEndPoints();
                if (endPoints != null) {
                    for (String str : endPoints) {
                        if (str != null) {
                            aXYSYCVY.put(str, timeouts11);
                        }
                    }
                }
            }
        }
        nyeBEo("Timeouts loaded");
    }

    public final JsonObject mK94T(Context context) {
        try {
            String strBsO5Vo = mTWLV(context).bsO5Vo("feature_config", null, false);
            if (strBsO5Vo != null) {
                return (JsonObject) new Gson().fromJson(strBsO5Vo, JsonObject.class);
            }
            eszJ2B0a.nyeBEo("No feature config found in preferences");
            return null;
        } catch (IOException e10) {
            nyeBEo("Exception in loading feature map from pref = " + e10.getMessage() + ", " + e10);
        }
    }

    public final AAnYcst mTWLV(Context context) {
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public final HashMap q1ORKN() {
        return eLbhX59K;
    }

    public final int qLLw0g() {
        return ((Number) zDWsfFRp.getValue()).intValue();
    }

    public final Timeouts rJCQt16(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (bsO5Vo()) {
            HashMap map = aXYSYCVY;
            if (!map.isEmpty()) {
                return (Timeouts) map.get(UrlUtils.removeUrlParams(url));
            }
            nyeBEo("timeOutMap is empty");
            return null;
        }
        nyeBEo("isTimeOutEnable " + bsO5Vo());
        return null;
    }

    public final void rtsRj(Context context, Function0 onComplete) {
        String strBsO5Vo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        nyeBEo("isTimeOutEnable =  " + bsO5Vo());
        if (bsO5Vo()) {
            eImdmIyv(context);
            nyeBEo("apiFetchIntervalInHours " + qLLw0g());
            AAnYcst aAnYcstMTWLV = mTWLV(context);
            boolean z10 = false;
            if (!osx7Pl0E && (qLLw0g() < TimeUnit.MILLISECONDS.toHours(System.currentTimeMillis() - aAnYcstMTWLV.rtsRj("api_config_last_fetch_time_in_millis", System.currentTimeMillis(), false)) || (strBsO5Vo = aAnYcstMTWLV.bsO5Vo("timeouts_config", null, false)) == null || StringsKt.isBlank(strBsO5Vo))) {
                z10 = true;
            }
            nyeBEo("init called, check api to hit = " + z10 + ", apiOngoing - " + osx7Pl0E);
            if (!z10) {
                onComplete.invoke();
                return;
            }
            osx7Pl0E = true;
            nyeBEo("metadata API called");
            String strEszJ2B0a = W7Cnq5.eszJ2B0a();
            nyeBEo("metadata API " + strEszJ2B0a);
            new CJRCommonNetworkCallBuilder().setContext(context).setUrl(strEszJ2B0a).setScreenName("UTILITY").setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setVerticalId(CJRCommonNetworkCall.VerticalId.UTILITY).setModel(new APITimeouts(null, null, null, 7, null)).setPaytmCommonApiListener(yxejkub(context, aAnYcstMTWLV, onComplete)).setType(CJRCommonNetworkCall.MethodType.GET).build().performNetworkRequest();
        }
    }

    public final JsonElement uTIfLNK0(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (JsonElement) q1ORKN().get(key);
    }

    public final JsonObject uYRSwDm(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElement = (JsonElement) q1ORKN().get(key);
        if (jsonElement == null || !jsonElement.isJsonObject()) {
            return null;
        }
        return jsonElement.getAsJsonObject();
    }

    public final void wtGiK9b(APITimeouts mY3jR) {
        List<EndPointTimeoutsItem> listFilterNotNull;
        nyeBEo("updating post api timeouts map");
        List<EndPointTimeoutsItem> apiConfigPostApi = mY3jR.getApiConfigPostApi();
        if (apiConfigPostApi != null && (listFilterNotNull = CollectionsKt.filterNotNull(apiConfigPostApi)) != null) {
            for (EndPointTimeoutsItem endPointTimeoutsItem : listFilterNotNull) {
                Timeouts timeouts = endPointTimeoutsItem.getTimeouts();
                Integer readTimeout = timeouts != null ? timeouts.getReadTimeout() : null;
                Timeouts timeouts2 = endPointTimeoutsItem.getTimeouts();
                Integer writeTimeout = timeouts2 != null ? timeouts2.getWriteTimeout() : null;
                Timeouts timeouts3 = endPointTimeoutsItem.getTimeouts();
                Integer connectTimeout = timeouts3 != null ? timeouts3.getConnectTimeout() : null;
                Timeouts timeouts4 = endPointTimeoutsItem.getTimeouts();
                Integer maxNumRetries = timeouts4 != null ? timeouts4.getMaxNumRetries() : null;
                Timeouts timeouts5 = endPointTimeoutsItem.getTimeouts();
                Float backoffMultiplier = timeouts5 != null ? timeouts5.getBackoffMultiplier() : null;
                Timeouts timeouts6 = endPointTimeoutsItem.getTimeouts();
                Integer retryTimeoutMultiplier = timeouts6 != null ? timeouts6.getRetryTimeoutMultiplier() : null;
                Timeouts timeouts7 = endPointTimeoutsItem.getTimeouts();
                Integer retryIntervalMultiplier = timeouts7 != null ? timeouts7.getRetryIntervalMultiplier() : null;
                Timeouts timeouts8 = endPointTimeoutsItem.getTimeouts();
                Integer retryAfter = timeouts8 != null ? timeouts8.getRetryAfter() : null;
                Timeouts timeouts9 = endPointTimeoutsItem.getTimeouts();
                String retryTimeoutStratergy = timeouts9 != null ? timeouts9.getRetryTimeoutStratergy() : null;
                Timeouts timeouts10 = endPointTimeoutsItem.getTimeouts();
                Timeouts timeouts11 = new Timeouts(connectTimeout, writeTimeout, readTimeout, maxNumRetries, backoffMultiplier, timeouts10 != null ? timeouts10.getRetryIntervalStratergy() : null, retryTimeoutStratergy, retryIntervalMultiplier, retryTimeoutMultiplier, retryAfter);
                List<String> endPoints = endPointTimeoutsItem.getEndPoints();
                if (endPoints != null) {
                    for (String str : endPoints) {
                        eszJ2B0a.nyeBEo("api is " + str);
                        if (str != null) {
                            aXYSYCVY.put(str, timeouts11);
                        }
                    }
                }
            }
        }
        nyeBEo("Timeouts loaded");
    }

    public final PaytmCommonApiListener yxejkub(Context context, AAnYcst aAnYcst, Function0 function0) {
        return new MY3jR(aAnYcst, function0, context);
    }

    public final void zPJpxWz(JsonObject featureConfigObject) {
        Intrinsics.checkNotNullParameter(featureConfigObject, "featureConfigObject");
        if (!q1ORKN().isEmpty()) {
            eLbhX59K.clear();
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = featureConfigObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            eLbhX59K.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : eLbhX59K.entrySet()) {
            String str = (String) entry2.getKey();
            JsonElement jsonElement = (JsonElement) entry2.getValue();
            eszJ2B0a.nyeBEo("Feature key = " + str + ", value = " + jsonElement);
        }
    }

    public final void nyeBEo(String str) {
    }
}
