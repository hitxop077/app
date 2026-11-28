package net.one97.paytm.phoenix.core;

import Fi.XbU7b;
import Xi.LNd998w;
import Yi.O5Z56VT6;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.AlwaysActiveBridgeResponse;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst implements XbU7b {
    public static final int $stable = 8;
    private String actionName;
    private final String[] actions;
    private final Lazy analyticsEventProvider$delegate;
    private Fi.RFQ3AA8 bridgeContext;
    private WeakReference<Pi.MY3jR> phoenixArchServiceProviderImpl;
    private JSONObject resultData;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.core.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1827AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1827AAnYcst(H5Event h5Event, AAnYcst aAnYcst, Continuation<? super C1827AAnYcst> continuation) {
            super(2, continuation);
            this.$event = h5Event;
            this.this$0 = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1827AAnYcst(this.$event, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$event.getBridgeName() != null) {
                AAnYcst aAnYcst = this.this$0;
                H5Event h5Event = this.$event;
                Pi.MY3jR archServiceProviderImpl = aAnYcst.getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
                    mY3jRDUI84.nyeBEo(h5Event);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1827AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Fi.AAnYcst.values().length];
            try {
                iArr[Fi.AAnYcst.NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Fi.AAnYcst.INVALID_PARAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Fi.AAnYcst.UNKNOWN_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Fi.AAnYcst.FORBIDDEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public AAnYcst(String... actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.actions = actions;
        this.resultData = new JSONObject();
        this.analyticsEventProvider$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.qLLw0g();
            }
        });
    }

    public static /* synthetic */ boolean isValidEvent$default(AAnYcst aAnYcst, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValidEvent");
        }
        if ((i10 & 2) != 0) {
            rfq3aa8 = null;
        }
        return aAnYcst.isValidEvent(h5Event, rfq3aa8);
    }

    public static final PhoenixAnalyticsEventProvider qLLw0g() {
        return (PhoenixAnalyticsEventProvider) LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
    }

    public static /* synthetic */ void sendCustomErrorMessage$default(AAnYcst aAnYcst, H5Event h5Event, Fi.AAnYcst aAnYcst2, String str, int i10, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCustomErrorMessage");
        }
        if ((i10 & 2) != 0) {
            aAnYcst2 = null;
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        aAnYcst.sendCustomErrorMessage(h5Event, aAnYcst2, str);
    }

    public static /* synthetic */ void sendCustomErrorMessageWithErrorMessageKey$default(AAnYcst aAnYcst, H5Event h5Event, Fi.AAnYcst aAnYcst2, String str, int i10, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCustomErrorMessageWithErrorMessageKey");
        }
        if ((i10 & 2) != 0) {
            aAnYcst2 = null;
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        aAnYcst.sendCustomErrorMessageWithErrorMessageKey(h5Event, aAnYcst2, str);
    }

    public static /* synthetic */ void sendError$default(AAnYcst aAnYcst, H5Event h5Event, Fi.AAnYcst aAnYcst2, String str, int i10, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendError");
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        aAnYcst.sendError(h5Event, aAnYcst2, str);
    }

    public static /* synthetic */ void sendErrorWithAdditionalMessage$default(AAnYcst aAnYcst, H5Event h5Event, Fi.AAnYcst aAnYcst2, String str, int i10, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendErrorWithAdditionalMessage");
        }
        if ((i10 & 2) != 0) {
            aAnYcst2 = null;
        }
        aAnYcst.sendErrorWithAdditionalMessage(h5Event, aAnYcst2, str);
    }

    public static /* synthetic */ void sendSuccessResult$default(AAnYcst aAnYcst, H5Event h5Event, Object obj, boolean z10, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendSuccessResult");
        }
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aAnYcst.sendSuccessResult(h5Event, obj, z10);
    }

    public final void addDataInResult(String key, Object any) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(any, "any");
        this.resultData.put(key, any);
    }

    public final boolean checkIfAlreadySubscribed(H5Event event, String str, int i10) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject params = event.getParams();
        if (!(params != null ? params.optBoolean("AllReadySubscribed") : false)) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, i10);
        sendResultforActiveSubscribedBridges(event, jSONObject);
        return true;
    }

    public final JSONObject errorObject(String description, String step) throws JSONException {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(step, "step");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put(SFMiYa.UTILITY_KEY_DESCRIPTION, description);
        jSONObject2.put("step", step);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject2);
        return jSONObject;
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final Pi.MY3jR getArchServiceProviderImpl() {
        WeakReference<Pi.MY3jR> weakReference = this.phoenixArchServiceProviderImpl;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final FragmentActivity getContainerActivity() {
        Oi.MY3jR mY3jRQ1ORKN;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null) {
            return null;
        }
        return mY3jRQ1ORKN.getContainerActivity();
    }

    public final O5Z56VT6.MY3jR getContainerData() {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) {
            return null;
        }
        return mY3jRDUI84.q1ORKN();
    }

    public final Object getDataInResult(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "getDataInResult key:" + key);
        return this.resultData.opt(key);
    }

    public final Fi.RFQ3AA8 getH5BridgeContext() {
        return this.bridgeContext;
    }

    public final net.one97.paytm.phoenix.domainLayer.MY3jR getPhoenixContainerMediator() {
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null) {
            return archServiceProviderImpl.dUI84();
        }
        return null;
    }

    public final JSONObject getResultData() {
        return this.resultData;
    }

    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Pi.MY3jR archServiceProviderImpl;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (!isValidUIContext(event)) {
            return false;
        }
        this.resultData = new JSONObject();
        String bridgeName = event.getBridgeName();
        this.actionName = bridgeName;
        this.bridgeContext = bridgeContext;
        if (bridgeName != null && (archServiceProviderImpl = getArchServiceProviderImpl()) != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
            mY3jRDUI84.ceTXybVl(bridgeName);
        }
        if (!ArraysKt.contains(PhoenixCommonUtils.eszJ2B0a.eImdmIyv(), event.getAction$phoenix_release()) && !uYRSwDm(event)) {
            Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C1827AAnYcst(event, this, null), 3, null);
        }
        return false;
    }

    public final boolean isValidEvent(H5Event event, Fi.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    public boolean isValidParam(H5Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getParams() != null) {
            return true;
        }
        YcaGN.eszJ2B0a.eszJ2B0a("PaytmH5AlertPlugin", "none params");
        sendError(event, Fi.AAnYcst.INVALID_PARAM, net.one97.paytm.phoenix.util.O5Z56VT6.eszJ2B0a(new String[0]), 2);
        return false;
    }

    public final boolean isValidUIContext(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return getContainerActivity() != null;
    }

    public final void logException(Throwable e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        PhoenixAnalyticsEventProvider phoenixAnalyticsEventProviderQ1ORKN = q1ORKN();
        if (phoenixAnalyticsEventProviderQ1ORKN != null) {
            phoenixAnalyticsEventProviderQ1ORKN.paytmCrashlyticsLogException(e10);
        }
    }

    public final void onPrepare$phoenix_release(Fi.LNd998w eventFilter) {
        Intrinsics.checkNotNullParameter(eventFilter, "eventFilter");
        for (String str : this.actions) {
            eventFilter.aXYSYCVY(str);
        }
    }

    public final PhoenixAnalyticsEventProvider q1ORKN() {
        return (PhoenixAnalyticsEventProvider) this.analyticsEventProvider$delegate.getValue();
    }

    public final void sendCustomErrorMessage(H5Event event, Fi.AAnYcst aAnYcst, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", msg);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, aAnYcst != null ? aAnYcst.ordinal() : 6);
        sendError(event, jSONObject);
    }

    public final void sendCustomErrorMessageWithErrorMessageKey(H5Event event, Fi.AAnYcst aAnYcst, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMessage", msg);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, aAnYcst != null ? aAnYcst.ordinal() : 6);
        sendError(event, jSONObject);
    }

    public final void sendError(H5Event event, Fi.AAnYcst error, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", uTIfLNK0(error));
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, error.ordinal());
        sendError(event, jSONObject);
    }

    public final void sendErrorWithAdditionalMessage(H5Event event, Fi.AAnYcst aAnYcst, String customMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("message", uTIfLNK0(aAnYcst == null ? Fi.AAnYcst.INVALID_PARAM : aAnYcst));
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, aAnYcst != null ? Integer.valueOf(aAnYcst.ordinal()) : null);
        if (!TextUtils.isEmpty(customMessage)) {
            jSONObject.put("customMessage", customMessage);
        }
        sendError(event, jSONObject);
    }

    public final void sendErrorWithCustomData(H5Event event, Fi.AAnYcst error, JSONObject errorData) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, error.ordinal());
        jSONObject.put("message", errorData.optString("message"));
        jSONObject.put("exception", errorData.optString("exception"));
        sendError(event, jSONObject);
    }

    public final void sendResultforActiveSubscribedBridges(H5Event event, JSONObject obj) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(obj, "obj");
        event.setCallbackId(event.getBridgeName());
        event.setKeepCallback(true);
        event.setMsgType(SFMiYa.AUTOMATIC_SUBSCRIBE);
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator != null) {
            phoenixContainerMediator.ydGaB1bU(new AlwaysActiveBridgeResponse(event, obj));
        }
    }

    public final void sendSuccessResult(H5Event event, Object obj, boolean z10) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (obj == null) {
            obj = this.resultData;
        }
        Object jSONObject = obj instanceof Map ? new JSONObject((Map) obj) : obj;
        if (!z10 || !(obj instanceof JSONObject)) {
            Fi.RFQ3AA8 rfq3aa8 = this.bridgeContext;
            if (rfq3aa8 != null) {
                rfq3aa8.eszJ2B0a(event, "data", jSONObject);
                return;
            }
            return;
        }
        Fi.RFQ3AA8 rfq3aa9 = this.bridgeContext;
        if (rfq3aa9 != null) {
            Intrinsics.checkNotNull(jSONObject, "null cannot be cast to non-null type org.json.JSONObject");
            rfq3aa9.zDWsfFRp(event, (JSONObject) jSONObject);
        }
    }

    public final void setContainerSpecificArchServiceProvider$phoenix_release(Pi.MY3jR phoenixArchServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(phoenixArchServiceProviderImpl, "phoenixArchServiceProviderImpl");
        this.phoenixArchServiceProviderImpl = new WeakReference<>(phoenixArchServiceProviderImpl);
        this.bridgeContext = phoenixArchServiceProviderImpl.aXYSYCVY();
    }

    public final String uTIfLNK0(Fi.AAnYcst aAnYcst) {
        int i10 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 == 1) {
            return "not implemented!";
        }
        if (i10 == 2) {
            return "invalid parameter!";
        }
        if (i10 != 3) {
            return i10 != 4 ? "none error!" : "forbidden!";
        }
        return "unknown error!";
    }

    public final boolean uYRSwDm(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        return (params == null || !params.has("isResultRequired") || params.getBoolean("isResultRequired")) ? false : true;
    }

    public static /* synthetic */ void sendError$default(AAnYcst aAnYcst, H5Event h5Event, Fi.AAnYcst aAnYcst2, String str, int i10, int i11, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendError");
        }
        if ((i11 & 4) != 0) {
            str = "";
        }
        aAnYcst.sendError(h5Event, aAnYcst2, str, i10);
    }

    public static /* synthetic */ void sendSuccessResult$default(AAnYcst aAnYcst, H5Event h5Event, Object obj, boolean z10, Fi.RFQ3AA8 rfq3aa8, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendSuccessResult");
        }
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aAnYcst.sendSuccessResult(h5Event, obj, z10, rfq3aa8);
    }

    public final void sendError(H5Event event, Fi.AAnYcst error, String msg, int i10) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("customError", i10);
        jSONObject.put("customErrorMessage", msg);
        jSONObject.put("message", uTIfLNK0(error));
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, error.ordinal());
        sendError(event, jSONObject);
    }

    public final void sendSuccessResult(H5Event event, Object obj, boolean z10, Fi.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (obj == null) {
            obj = this.resultData;
        }
        Object jSONObject = obj instanceof Map ? new JSONObject((Map) obj) : obj;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.ivfTYNl("sendSuccessResult test", rfq3aa8 + "response " + jSONObject);
        ycaGN.ivfTYNl("sendSuccessResult test1", this.bridgeContext + "response1 " + this.resultData);
        if (!z10 || !(obj instanceof JSONObject)) {
            if (rfq3aa8 != null) {
                rfq3aa8.eszJ2B0a(event, "data", jSONObject);
            }
        } else if (rfq3aa8 != null) {
            Intrinsics.checkNotNull(jSONObject, "null cannot be cast to non-null type org.json.JSONObject");
            rfq3aa8.zDWsfFRp(event, (JSONObject) jSONObject);
        }
    }

    public final void sendError(H5Event event, JSONObject any) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(any, "any");
        Fi.RFQ3AA8 rfq3aa8 = this.bridgeContext;
        if (rfq3aa8 != null) {
            rfq3aa8.zDWsfFRp(event, any);
        }
    }
}
