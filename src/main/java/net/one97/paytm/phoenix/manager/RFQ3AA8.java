package net.one97.paytm.phoenix.manager;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements Fi.RFQ3AA8 {
    public net.one97.paytm.phoenix.domainLayer.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $end;
        final /* synthetic */ String $jsonObjectString;
        final /* synthetic */ String $start;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, String str3, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$jsonObjectString = str;
            this.$start = str2;
            this.$end = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new AAnYcst(this.$jsonObjectString, this.$start, this.$end, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ysf3a8.N1vNRFSd.eszJ2B0a("WEB_MESSAGE_LISTENER") && Xi.AAnYcst.eszJ2B0a.oZ7qYn()) {
                RFQ3AA8.this.rjljd6i().mTWLV(this.$jsonObjectString);
            } else {
                String str = this.$start + this.$jsonObjectString + this.$end;
                RFQ3AA8.this.rjljd6i().mTWLV("javascript:(function(){if(typeof JSBridge === 'object'){" + str + "}})();");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $javascript;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$javascript = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new MY3jR(this.$javascript, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RFQ3AA8.this.rjljd6i().mTWLV("javascript:(function(){if(typeof JSBridge === 'object'){" + this.$javascript + "}})();");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator) {
        Intrinsics.checkNotNullParameter(phoenixContainerMediator, "phoenixContainerMediator");
        this.eszJ2B0a = phoenixContainerMediator;
    }

    @Override // Fi.RFQ3AA8
    public boolean aXYSYCVY(H5Event event, JSONObject result) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(result, "result");
        event.setKeepCallback(true);
        return zPJpxWz(event, result);
    }

    @Override // Fi.RFQ3AA8
    public boolean dUI84(H5Event event, int i10, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMessage", errorMessage);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, i10);
        return zPJpxWz(event, jSONObject);
    }

    @Override // Fi.RFQ3AA8
    public String eLbhX59K(H5Event event, JSONObject result) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(result, "result");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bridgeName", event.getBridgeName());
        jSONObject.put("responseData", result);
        jSONObject.put("msgType", event.getMsgType());
        jSONObject.put("keepCallback", event.getKeepCallback());
        jSONObject.put("callbackId", event.getCallbackId());
        String str = "JSBridge.invokeJS(" + jSONObject + ");";
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "jsonObject to web:" + jSONObject);
        return "javascript:(function(){if(typeof JSBridge === 'object'){" + str + "}})();";
    }

    @Override // Fi.RFQ3AA8
    public boolean eszJ2B0a(H5Event event, String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(key, obj);
        return zPJpxWz(event, jSONObject);
    }

    @Override // Fi.RFQ3AA8
    public boolean ivfTYNl(H5Event event, JSONObject result) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bridgeName", event.getBridgeName());
            jSONObject.put("responseData", result);
            jSONObject.put("msgType", event.getMsgType());
            jSONObject.put("keepCallback", event.getKeepCallback());
            jSONObject.put("callbackId", event.getCallbackId());
            if (event.getBridgeStartTime() != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - event.getBridgeStartTime();
                if (Xi.AAnYcst.eszJ2B0a.zPJpxWz() || PhoenixManager.INSTANCE.isBuildTypeLaunchTime$phoenix_release()) {
                    result.put("responseTime", jCurrentTimeMillis);
                }
                O0DWnU o0DWnU = O0DWnU.eszJ2B0a;
                HashMap map = new HashMap();
                map.put("flowName", "bridgePerf");
                map.put("customMessage1", event.getBridgeName());
                map.put("responseTime", String.valueOf(jCurrentTimeMillis));
                map.put("mid", this.eszJ2B0a.q1ORKN().fk0tr());
                map.put("uri", this.eszJ2B0a.q1ORKN().sgXstV());
                o0DWnU.aXYSYCVY(map);
            }
            oZ7qYn(event, jSONObject);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "jsonObject to web:" + string);
            Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new AAnYcst(string, "JSBridge.invokeJS(", ");", null), 3, null);
            String strOptString = jSONObject.optString(AddMoneyConstants.THIRD_PARTY_ERROR);
            if (strOptString == null || strOptString.length() == 0) {
                event.setResultAttribute("success");
            } else {
                event.setResultAttribute("fail");
            }
            event.stopTrace();
            return true;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eLbhX59K("H5BridgeContextImpl", "sendToWeb()", e10);
            event.setResultAttribute("fail");
            event.stopTrace();
            return false;
        }
    }

    public final void oZ7qYn(H5Event h5Event, JSONObject jSONObject) throws JSONException {
        jSONObject.put("metaData", h5Event.getResponseMetaData());
        if (h5Event.getJsAction() != null) {
            jSONObject.put("jsAction", h5Event.getJsAction());
        }
    }

    @Override // Fi.RFQ3AA8
    public boolean osx7Pl0E(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bridgeName", "startupParams");
            jSONObject.put("responseData", params);
            jSONObject.put("msgType", SFMiYa.URL_TYPE_INTERNAL);
            Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new MY3jR("JSBridge.invokeJS(" + jSONObject + ");", null), 3, null);
            return true;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eLbhX59K("H5BridgeContextImpl", "loadStartupParams()", e10);
            return false;
        }
    }

    public final net.one97.paytm.phoenix.domainLayer.MY3jR rjljd6i() {
        return this.eszJ2B0a;
    }

    @Override // Fi.RFQ3AA8
    public boolean zDWsfFRp(H5Event event, JSONObject result) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(result, "result");
        return zPJpxWz(event, result);
    }

    public final boolean zPJpxWz(H5Event h5Event, JSONObject jSONObject) {
        h5Event.setMsgType("callback");
        return ivfTYNl(h5Event, jSONObject);
    }
}
