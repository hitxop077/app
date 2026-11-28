package net.one97.paytm.phoenix.util;

import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixBridgeAnalyticsData;
import net.one97.paytm.phoenix.provider.PhoenixBridgeInterceptorProvider;
import net.one97.paytm.phoenix.provider.PhoenixHawkeyeLoggerProvider;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final LinkedHashSet aXYSYCVY = new LinkedHashSet();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.util.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1852MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ HashMap<String, String> $map;
            final /* synthetic */ HashSet<String> $urls;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1852MY3jR(HashSet<String> hashSet, HashMap<String, String> map, Continuation<? super C1852MY3jR> continuation) {
                super(2, continuation);
                this.$urls = hashSet;
                this.$map = map;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$2$lambda$1(HashMap map, List list) {
                String strJoinToString$default = CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
                O0DWnU o0DWnU = O0DWnU.eszJ2B0a;
                HashMap map2 = new HashMap(map);
                map2.put("cm3", strJoinToString$default);
                o0DWnU.aXYSYCVY(map2);
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1852MY3jR c1852MY3jR = new C1852MY3jR(this.$urls, this.$map, continuation);
                c1852MY3jR.L$0 = obj;
                return c1852MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                HashSet<String> hashSet = this.$urls;
                final HashMap<String, String> map = this.$map;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m429constructorimpl(CollectionsKt.chunked(CollectionsKt.toList(hashSet), 5, new Function1() { // from class: net.one97.paytm.phoenix.util.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RFQ3AA8.MY3jR.C1852MY3jR.invokeSuspend$lambda$2$lambda$1(map, (List) obj2);
                        }
                    }));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1852MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(HashSet urls, HashMap map, kotlinx.coroutines.QLaNltKD scope) {
            Intrinsics.checkNotNullParameter(urls, "urls");
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(scope, "scope");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, null, null, new C1852MY3jR(urls, map, null), 3, null);
        }

        public MY3jR() {
        }
    }

    public final HashMap aXYSYCVY(String str, PhoenixBridgeAnalyticsData phoenixBridgeAnalyticsData, Yi.O5Z56VT6.MY3jR mY3jR) {
        HashMap map = new HashMap();
        map.put("event_category", "Bridge Analytics");
        map.put("event_action", str);
        map.put("event_label", mY3jR.wtGiK9b());
        map.put("event_label3", mY3jR.jdF33N());
        map.put("event_label2", mY3jR.eTQUrp());
        map.put("screenName", mY3jR.fk0tr());
        map.put("event_label5", phoenixBridgeAnalyticsData != null ? Integer.valueOf(phoenixBridgeAnalyticsData.getVersionCalled()) : null);
        map.put("event_label6", phoenixBridgeAnalyticsData != null ? Boolean.valueOf(phoenixBridgeAnalyticsData.isLatestVersionCalled()) : null);
        map.put("pulse_hc8", LNd998w.eszJ2B0a(mY3jR.aNB31q()));
        if (Intrinsics.areEqual(str, "paytmDismissLoader")) {
            map.put("event_label8", phoenixBridgeAnalyticsData != null ? phoenixBridgeAnalyticsData.getSkipTimeout() : null);
        }
        if (phoenixBridgeAnalyticsData == null || phoenixBridgeAnalyticsData.getCount() != 0) {
            map.put("event_label4", phoenixBridgeAnalyticsData != null ? Integer.valueOf(phoenixBridgeAnalyticsData.getCount()) : null);
            if (str != null && StringsKt.equals(str, "paytmCheckPermission", true)) {
                map.put("event_label5", PhoenixCommonUtils.eszJ2B0a.aNB31q().get("paytmCheckPermission"));
            }
            if (str != null && StringsKt.equals(str, "paytmRequestPermission", true)) {
                map.put("event_label5", PhoenixCommonUtils.eszJ2B0a.aNB31q().get("paytmRequestPermission"));
            }
        }
        YcaGN.eszJ2B0a.eszJ2B0a("BridgeAnalytics", "createBridgeAnalyticsMap: " + map);
        return map;
    }

    public final HashMap eLbhX59K(H5Event h5Event, Yi.O5Z56VT6.MY3jR mY3jR, String str, PhoenixBridgeAnalyticsData phoenixBridgeAnalyticsData) {
        HashMap mapAXYSYCVY = aXYSYCVY(h5Event.getBridgeName(), phoenixBridgeAnalyticsData, mY3jR);
        phoenixBridgeAnalyticsData.setCount(1);
        mapAXYSYCVY.put(str, phoenixBridgeAnalyticsData);
        mapAXYSYCVY.put("event_label4", Integer.valueOf(phoenixBridgeAnalyticsData.getCount()));
        mapAXYSYCVY.put(GAConstants.PULSE_HC1, PhoenixCommonUtils.eszJ2B0a.jAM6dcNA());
        return mapAXYSYCVY;
    }

    public final void eszJ2B0a(HashMap map, String bridge, H5Event event) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObjectELbhX59K = net.one97.paytm.phoenix.analytics.AAnYcst.eszJ2B0a.eLbhX59K(bridge, event.getParams());
        if (jSONObjectELbhX59K == null || jSONObjectELbhX59K.length() != 0) {
            map.put(GAConstants.PULSE_HC2, String.valueOf(jSONObjectELbhX59K));
        }
        YcaGN.eszJ2B0a.eszJ2B0a("BridgeTelemetryDataHandler", "the value of pulse hc2 is " + jSONObjectELbhX59K + " and final map is " + map);
    }

    public final void ivfTYNl(String bridge, Yi.O5Z56VT6.MY3jR phoenixContainerData, ConcurrentHashMap concurrentHashMap, H5Event event, ArrayList bridgeAnalyticsList) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeAnalyticsList, "bridgeAnalyticsList");
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixAnalyticsManager", " should enable analytics for merchant " + phoenixContainerData.k1RnCK1W());
        if (phoenixContainerData.k1RnCK1W()) {
            JSONObject params = event.getParams();
            Boolean boolValueOf = params != null ? Boolean.valueOf(params.optBoolean("skipTimeout", false)) : null;
            PhoenixBridgeAnalyticsData phoenixBridgeAnalyticsData = new PhoenixBridgeAnalyticsData(0, event.getRequestedBridgeVersion(), event.getIsLatestVersionCalled(), boolValueOf);
            net.one97.paytm.phoenix.analytics.AAnYcst aAnYcst = net.one97.paytm.phoenix.analytics.AAnYcst.eszJ2B0a;
            if (aAnYcst.zDWsfFRp(bridge)) {
                HashMap mapELbhX59K = eLbhX59K(event, phoenixContainerData, bridge, phoenixBridgeAnalyticsData);
                Map mapAXYSYCVY = aAnYcst.aXYSYCVY();
                if (mapAXYSYCVY != null && mapAXYSYCVY.containsKey(bridge)) {
                    eszJ2B0a(mapELbhX59K, bridge, event);
                }
                Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                String name = PhoenixBridgeInterceptorProvider.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                PhoenixBridgeInterceptorProvider phoenixBridgeInterceptorProvider = (PhoenixBridgeInterceptorProvider) jqavhAXYSYCVY.eszJ2B0a(name);
                if (phoenixBridgeInterceptorProvider != null) {
                    PhoenixBridgeInterceptorProvider.DefaultImpls.onBridgeCalled$default(phoenixBridgeInterceptorProvider, PhoenixManager.getContext(), mapELbhX59K, null, 4, null);
                    return;
                }
                return;
            }
            if (concurrentHashMap != null) {
                try {
                    if (!concurrentHashMap.containsKey(bridge)) {
                        phoenixBridgeAnalyticsData.setCount(1);
                        concurrentHashMap.put(bridge, phoenixBridgeAnalyticsData);
                        bridgeAnalyticsList.add(aXYSYCVY(bridge, (PhoenixBridgeAnalyticsData) concurrentHashMap.get(bridge), phoenixContainerData));
                        return;
                    }
                    PhoenixBridgeAnalyticsData phoenixBridgeAnalyticsData2 = (PhoenixBridgeAnalyticsData) concurrentHashMap.get(bridge);
                    if (phoenixBridgeAnalyticsData2 != null) {
                        phoenixBridgeAnalyticsData2.setSkipTimeout(boolValueOf);
                        phoenixBridgeAnalyticsData2.setCount(phoenixBridgeAnalyticsData2.getCount() + 1);
                        phoenixBridgeAnalyticsData2.setVersionCalled(Math.min(phoenixBridgeAnalyticsData2.getVersionCalled(), event.getRequestedBridgeVersion()));
                        if (!event.getIsLatestVersionCalled()) {
                            phoenixBridgeAnalyticsData2.setLatestVersionCalled(false);
                        }
                        Iterator it2 = bridgeAnalyticsList.iterator();
                        while (it2.hasNext()) {
                            HashMap map = (HashMap) it2.next();
                            if (Intrinsics.areEqual(map.get("event_action"), bridge)) {
                                bridgeAnalyticsList.remove(bridgeAnalyticsList.indexOf(map));
                                bridgeAnalyticsList.add(aXYSYCVY(bridge, phoenixBridgeAnalyticsData2, phoenixContainerData));
                            }
                        }
                    }
                } catch (Exception e10) {
                    YcaGN.eszJ2B0a.eszJ2B0a("PhoenixAnalyticsManager", "Non telemetry exception  : " + e10.getMessage());
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public final void osx7Pl0E(ArrayList bridgeAnalyticsList, Yi.O5Z56VT6.MY3jR phoenixContainerData) {
        Intrinsics.checkNotNullParameter(bridgeAnalyticsList, "bridgeAnalyticsList");
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        try {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixBridgeInterceptorProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixBridgeInterceptorProvider phoenixBridgeInterceptorProvider = (PhoenixBridgeInterceptorProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            String json = new Gson().toJson(bridgeAnalyticsList);
            HashMap map = new HashMap();
            map.put("event_category", "Bridge Analytics Unified");
            map.put("event_action", phoenixContainerData.fk0tr());
            map.put("event_label", phoenixContainerData.wtGiK9b());
            if (json == null) {
                json = null;
            }
            map.put(GAConstants.PULSE_HC1, json);
            map.put("screenName", "Bridge Analytics Unified");
            if (phoenixBridgeInterceptorProvider != null) {
                PhoenixBridgeInterceptorProvider.DefaultImpls.onBridgeCalled$default(phoenixBridgeInterceptorProvider, PhoenixManager.getContext(), map, null, 4, null);
            }
            bridgeAnalyticsList.clear();
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixAnalyticsManager", "sendBridgeAnalytics exception " + e10.getMessage());
        }
    }

    public final void zDWsfFRp(String str, String appUniqueId, String appName, String eventName, String str2) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashSet linkedHashSet = aXYSYCVY;
        if (CollectionsKt.contains(linkedHashSet, str) || str == null) {
            return;
        }
        linkedHashSet.add(str);
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixHawkeyeLoggerProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixHawkeyeLoggerProvider phoenixHawkeyeLoggerProvider = (PhoenixHawkeyeLoggerProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixHawkeyeLoggerProvider != null) {
            phoenixHawkeyeLoggerProvider.pushDomainToHawkeye(str, appUniqueId, appName, eventName, str2);
        }
    }
}
