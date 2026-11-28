package net.one97.paytm.phoenix.core.web;

import android.net.Uri;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AXWzg4r implements ysf3a8.LNd998w.MY3jR {
    public final Si.GU39Hcg aXYSYCVY;
    public final QLaNltKD eLbhX59K;
    public final Pi.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $messageAsJson;
        int label;
        final /* synthetic */ AXWzg4r this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, AXWzg4r aXWzg4r, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$messageAsJson = str;
            this.this$0 = aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$messageAsJson, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixListenerBridge", "Blob request received");
            String strReplace$default = StringsKt.replace$default(this.$messageAsJson, "phoenix_blob", "", false, 4, (Object) null);
            AXWzg4r aXWzg4r = this.this$0;
            aXWzg4r.ivfTYNl(strReplace$default, aXWzg4r.eszJ2B0a.eszJ2B0a());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        int label;
        final /* synthetic */ AXWzg4r this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(H5Event h5Event, AXWzg4r aXWzg4r, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$event = h5Event;
            this.this$0 = aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$event, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixListenerBridge", "Call bridge on IO thread");
            this.$event.startTrace();
            this.this$0.eszJ2B0a.qLLw0g().eszJ2B0a().eLbhX59K(this.$event, this.this$0.eszJ2B0a);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ ysf3a8.AAnYcst $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ysf3a8.AAnYcst aAnYcst, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$message = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AXWzg4r.this.new RFQ3AA8(this.$message, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AXWzg4r aXWzg4r = AXWzg4r.this;
            String strAXYSYCVY = this.$message.aXYSYCVY();
            if (strAXYSYCVY == null) {
                strAXYSYCVY = "";
            }
            aXWzg4r.zPJpxWz(strAXYSYCVY);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AXWzg4r(Pi.MY3jR phoenixArchServiceProviderImpl, Si.GU39Hcg phoenixDispatcher, QLaNltKD ioScope) {
        Intrinsics.checkNotNullParameter(phoenixArchServiceProviderImpl, "phoenixArchServiceProviderImpl");
        Intrinsics.checkNotNullParameter(phoenixDispatcher, "phoenixDispatcher");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.eszJ2B0a = phoenixArchServiceProviderImpl;
        this.aXYSYCVY = phoenixDispatcher;
        this.eLbhX59K = ioScope;
    }

    public final void dUI84(String messageAsJson) {
        Intrinsics.checkNotNullParameter(messageAsJson, "messageAsJson");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eLbhX59K, null, null, new AAnYcst(messageAsJson, this, null), 3, null);
    }

    @Override // ysf3a8.LNd998w.MY3jR
    public void eszJ2B0a(WebView view, ysf3a8.AAnYcst message, Uri sourceOrigin, boolean z10, ysf3a8.MY3jR replyProxy) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sourceOrigin, "sourceOrigin");
        Intrinsics.checkNotNullParameter(replyProxy, "replyProxy");
        this.eszJ2B0a.uTIfLNK0(replyProxy);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY.aXYSYCVY(), null, null, new RFQ3AA8(message, null), 3, null);
    }

    public final void ivfTYNl(String str, Ni.MY3jR mY3jR) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.r5PETn((String) listSplit$default.get(1));
        phoenixCommonUtils.rE2D9ww(phoenixCommonUtils.myMyVU((String) listSplit$default.get(0)));
        new Si.VVpVRy(this.eszJ2B0a.q1ORKN(), null, 2, null).eszJ2B0a(mY3jR);
    }

    public final boolean oZ7qYn(String str) {
        return PhoenixManager.INSTANCE.getAlwaysActiveSubscribedBridgesList().contains(str);
    }

    public final void osx7Pl0E(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eLbhX59K, null, null, new MY3jR(event, this, null), 3, null);
    }

    public final boolean rjljd6i(String str) {
        return PhoenixManager.INSTANCE.getListOfSubscribeBridges().contains(str);
    }

    public final boolean zDWsfFRp(H5Event h5Event) {
        JSONObject requestMetaData = h5Event.getRequestMetaData();
        int iMax = Math.max(requestMetaData != null ? requestMetaData.optInt("version") : 1, 1);
        Xi.AAnYcst aAnYcst = Xi.AAnYcst.eszJ2B0a;
        if (!aAnYcst.ivfTYNl().containsKey(h5Event.getBridgeName())) {
            return false;
        }
        Integer num = (Integer) aAnYcst.ivfTYNl().get(h5Event.getBridgeName());
        return iMax <= (num != null ? num.intValue() : 1);
    }

    public final boolean zPJpxWz(String messageAsJson) {
        Intrinsics.checkNotNullParameter(messageAsJson, "messageAsJson");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (StringsKt.startsWith$default(messageAsJson, "phoenix_blob", false, 2, (Object) null)) {
            dUI84(messageAsJson);
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(messageAsJson);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
            String strOptString = jSONObject.optString("bridgeName");
            String strOptString2 = jSONObject.optString("msgType");
            H5Event h5Event = new H5Event(strOptString, strOptString2, jSONObjectOptJSONObject, jSONObject.optString("callbackId"), jSONObject.optBoolean("keepCallback"));
            h5Event.setBridgeStartTime(jCurrentTimeMillis);
            h5Event.setRequestMetaData(jSONObject.optJSONObject("metaData"));
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String simpleName = AXWzg4r.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            ycaGN.eszJ2B0a(simpleName, "event: " + h5Event);
            String simpleName2 = AXWzg4r.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            ycaGN.eszJ2B0a(simpleName2, "event params: " + h5Event.getParams());
            FragmentActivity containerActivity = this.eszJ2B0a.q1ORKN().getContainerActivity();
            if (containerActivity != null) {
                h5Event.setActivity(containerActivity);
            }
            if (Si.MY3jR.zPJpxWz(this.eszJ2B0a.dUI84().q1ORKN().aNB31q())) {
                h5Event.setFragment(this.eszJ2B0a.q1ORKN().jZtQfzH());
            }
            String bridgeName = h5Event.getBridgeName();
            if (bridgeName != null && StringsKt.isBlank(bridgeName)) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("funcName", h5Event.getBridgeName());
            if (h5Event.getParams() == null) {
                h5Event.setParams(jSONObject2);
            } else {
                JSONObject params = h5Event.getParams();
                if (params != null) {
                    params.accumulate("default", jSONObject2);
                }
            }
            Fi.W7Cnq5 w7Cnq5EszJ2B0a = this.eszJ2B0a.qLLw0g().eszJ2B0a();
            String bridgeName2 = h5Event.getBridgeName();
            if (bridgeName2 == null) {
                bridgeName2 = "";
            }
            boolean zEszJ2B0a = w7Cnq5EszJ2B0a.eszJ2B0a(bridgeName2);
            if (Intrinsics.areEqual(strOptString2, p497q7.SFMiYa.CST_CTA_CALL_ACTION) && zEszJ2B0a) {
                if (!zDWsfFRp(h5Event)) {
                    Intrinsics.checkNotNull(strOptString);
                    if (!oZ7qYn(strOptString) && !rjljd6i(strOptString)) {
                        osx7Pl0E(h5Event);
                    }
                }
                ycaGN.eszJ2B0a("PhoenixListenerBridge", "Calling bridge on handler thread");
                h5Event.startTrace();
                return this.eszJ2B0a.qLLw0g().eszJ2B0a().eLbhX59K(h5Event, this.eszJ2B0a);
            }
            if (!Intrinsics.areEqual(strOptString2, p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE) && !Intrinsics.areEqual(strOptString2, "unsubscribe")) {
                ycaGN.aXYSYCVY("PhoenixListenerBridge", "no plugin can handle this action");
                return this.eszJ2B0a.aXYSYCVY().dUI84(h5Event, 1, "not implemented!");
            }
            h5Event.startTrace();
            EventPubSubManager eventPubSubManagerRjljd6i = this.eszJ2B0a.rjljd6i();
            if (eventPubSubManagerRjljd6i == null || !eventPubSubManagerRjljd6i.jdF33N(h5Event, this.eszJ2B0a)) {
                return false;
            }
            return true;
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixListenerBridge", String.valueOf(th2.getMessage()));
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider == null) {
                return false;
            }
            phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
            return false;
        }
    }

    public /* synthetic */ AXWzg4r(Pi.MY3jR mY3jR, Si.GU39Hcg gU39Hcg, QLaNltKD qLaNltKD, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, gU39Hcg, (i10 & 4) != 0 ? kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null))) : qLaNltKD);
    }
}
