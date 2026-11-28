package net.one97.paytm.phoenix.plugin;

import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthProvider;
import net.one97.paytm.phoenix.provider.PhoenixComsContactProvider;
import net.one97.paytm.phoenix.provider.PhoenixContactBridgeCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PhoenixComsContactPlugin extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PhoenixPermissionCallback {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ PhoenixComsContactProvider eLbhX59K;
        public final /* synthetic */ String[] zDWsfFRp;

        public AAnYcst(H5Event h5Event, PhoenixComsContactProvider phoenixComsContactProvider, String[] strArr) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = phoenixComsContactProvider;
            this.zDWsfFRp = strArr;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            FragmentActivity containerActivity = PhoenixComsContactPlugin.this.getContainerActivity();
            Integer numValueOf = containerActivity != null ? Integer.valueOf(Si.W7Cnq5.dUI84(containerActivity, new Si.Bv3FS(this.zDWsfFRp, Si.XbU7b.ALL_MANDATORY))) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                PhoenixComsContactPlugin.this.eImdmIyv(this.aXYSYCVY, this.eLbhX59K);
            } else {
                PhoenixComsContactPlugin.this.sendErrorWithAdditionalMessage(this.aXYSYCVY, Fi.AAnYcst.UNKNOWN_ERROR, "Contact permission not granted");
                PhoenixComsContactPlugin.this.mK94T(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixContactBridgeCallback {
        public final /* synthetic */ H5Event aXYSYCVY;

        public MY3jR(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixContactBridgeCallback
        public void handleError(Fi.AAnYcst aAnYcst, String customMessage, JSONObject jsonObject, boolean z10) throws JSONException {
            Intrinsics.checkNotNullParameter(customMessage, "customMessage");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(PhoenixComsContactPlugin.this.njNibPNp, "handleError callback recevid," + customMessage + ", " + z10 + " ");
            PhoenixComsContactPlugin.this.sendErrorWithAdditionalMessage(new H5Event(this.aXYSYCVY.getBridgeName(), p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, null, this.aXYSYCVY.getCallbackId(), true, 4, null), aAnYcst, customMessage);
            if (z10) {
                PhoenixComsContactPlugin.this.mK94T(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ PhoenixComsContactProvider $phoenixComsContactProvider;
        int label;
        final /* synthetic */ PhoenixComsContactPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(H5Event h5Event, PhoenixComsContactPlugin phoenixComsContactPlugin, PhoenixComsContactProvider phoenixComsContactProvider, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$event = h5Event;
            this.this$0 = phoenixComsContactPlugin;
            this.$phoenixComsContactProvider = phoenixComsContactProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$event, this.this$0, this.$phoenixComsContactProvider, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JSONObject params = this.$event.getParams();
            String strOptString = params != null ? params.optString("funcName") : null;
            JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
            if (strOptString == null || StringsKt.isBlank(strOptString)) {
                this.this$0.sendErrorWithAdditionalMessage(this.$event, Fi.AAnYcst.INVALID_PARAM, "funcName key is not passed or invalid");
                this.this$0.mK94T(this.$event);
                return Unit.INSTANCE;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                this.this$0.sMxPLer(this.$event, this.$phoenixComsContactProvider, strOptString, jSONObjectOptJSONObject);
                return Unit.INSTANCE;
            }
            this.this$0.sendErrorWithAdditionalMessage(this.$event, Fi.AAnYcst.INVALID_PARAM, "data key is not passed or invalid");
            this.this$0.mK94T(this.$event);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PhoenixComsContactPlugin() {
        super("paytmFetchComsContact");
        this.njNibPNp = "paytmFetchComsContact";
    }

    public static final void bsO5Vo(PhoenixComsContactPlugin phoenixComsContactPlugin, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Oi.AAnYcst.LNd998w lNd998wDUI84;
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(obj, bool) || obj == null) {
            phoenixComsContactPlugin.addDataInResult("success", bool);
        } else {
            phoenixComsContactPlugin.addDataInResult("data", obj);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(phoenixComsContactPlugin, h5Event, null, true, 2, null);
        Pi.MY3jR archServiceProviderImpl = phoenixComsContactPlugin.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (lNd998wDUI84 = aAnYcstOZ7qYn.dUI84()) == null) {
            return;
        }
        lNd998wDUI84.deleteObservers();
    }

    public static final void c1pvtY(PhoenixComsContactPlugin phoenixComsContactPlugin, H5Event h5Event, PhoenixComsContactProvider phoenixComsContactProvider, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        if (obj instanceof Pair) {
            phoenixComsContactPlugin.eImdmIyv(h5Event, phoenixComsContactProvider);
        } else {
            phoenixComsContactPlugin.sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Contact permission not granted");
            phoenixComsContactPlugin.mK94T(h5Event);
        }
        Pi.MY3jR archServiceProviderImpl = phoenixComsContactPlugin.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) == null) {
            return;
        }
        observableRJCQt16.deleteObservers();
    }

    public final void eImdmIyv(H5Event h5Event, PhoenixComsContactProvider phoenixComsContactProvider) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(h5Event, this, phoenixComsContactProvider, null), 3, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        FragmentActivity containerActivity;
        Pi.MY3jR archServiceProviderImpl;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (containerActivity = getContainerActivity()) == null) {
            return false;
        }
        final PhoenixComsContactProvider phoenixComsContactProviderN84TFkA9 = n84TFkA9();
        PhoenixAuthProvider phoenixAuthProviderOyaOvpOs = oyaOvpOs();
        if (phoenixComsContactProviderN84TFkA9 == null) {
            sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for PhoenixComsContactProvider");
            mK94T(event);
            return false;
        }
        if (phoenixAuthProviderOyaOvpOs == null) {
            sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for PhoenixAuthProvider");
            mK94T(event);
            return false;
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2 = null;
        if (!rtsRj((archServiceProviderImpl2 == null || (mY3jRDUI85 = archServiceProviderImpl2.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI85.q1ORKN()) == null) ? null : mY3jRQ1ORKN.fk0tr())) {
            sendError(event, Fi.AAnYcst.FORBIDDEN, "Not authorized!");
            mK94T(event);
            return false;
        }
        Xi.LNd998w lNd998w = Xi.LNd998w.eszJ2B0a;
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) lNd998w.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (phoenixAppUtilityProvider != null && !phoenixAppUtilityProvider.isUserSignedIn(containerActivity)) {
            sendError(event, Fi.AAnYcst.FORBIDDEN, "Not logged-in");
            mK94T(event);
            return false;
        }
        String[] strArr = {"android.permission.READ_CONTACTS"};
        PhoenixPermissionProvider phoenixPermissionProvider = (PhoenixPermissionProvider) lNd998w.aXYSYCVY(PhoenixPermissionProvider.class.getName());
        if (phoenixPermissionProvider != null) {
            AAnYcst aAnYcst = new AAnYcst(event, phoenixComsContactProviderN84TFkA9, strArr);
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
            if (archServiceProviderImpl3 != null && (mY3jRDUI84 = archServiceProviderImpl3.dUI84()) != null) {
                mY3jRQ1ORKN2 = mY3jRDUI84.q1ORKN();
            }
            phoenixPermissionProvider.requestPermission(containerActivity, strArr, true, phoenixCommonUtils.gOqrBax(event, mY3jRQ1ORKN2), "Bridge Analytics", aAnYcst);
            return true;
        }
        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
        if (archServiceProviderImpl4 != null && (aAnYcstOZ7qYn = archServiceProviderImpl4.oZ7qYn()) != null && (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) != null) {
            observableRJCQt16.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.DfHk7
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) throws JSONException {
                    PhoenixComsContactPlugin.c1pvtY(this.eszJ2B0a, event, phoenixComsContactProviderN84TFkA9, observable, obj);
                }
            });
        }
        if (getContainerActivity() == null || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) == null) {
            return true;
        }
        Ni.MY3jR.qLLw0g(mY3jREszJ2B0a, strArr, 0, 2, null);
        return true;
    }

    public final void mK94T(H5Event event) {
        EventPubSubManager eventPubSubManagerRjljd6i;
        Intrinsics.checkNotNullParameter(event, "event");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.njNibPNp, "unsubscribeBridge called for PAYTM_READ_OTP bridge: " + event.getMsgType());
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (eventPubSubManagerRjljd6i = archServiceProviderImpl.rjljd6i()) == null) {
            return;
        }
        eventPubSubManagerRjljd6i.d3penA(event);
    }

    public final PhoenixComsContactProvider n84TFkA9() {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixComsContactProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PhoenixComsContactProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public final PhoenixAuthProvider oyaOvpOs() {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PhoenixAuthProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public final boolean rtsRj(String str) {
        PhoenixComsContactProvider phoenixComsContactProviderN84TFkA9;
        if (str == null || StringsKt.isBlank(str) || (phoenixComsContactProviderN84TFkA9 = n84TFkA9()) == null) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        return phoenixComsContactProviderN84TFkA9.isWhiteListedForAccess(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void sMxPLer(final H5Event event, PhoenixComsContactProvider phoenixComsContactProvider, String str, JSONObject jSONObject) throws JSONException {
        String strOptString;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Oi.AAnYcst.LNd998w lNd998wDUI84;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Oi.AAnYcst.LNd998w lNd998wDUI85;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(phoenixComsContactProvider, "phoenixComsContactProvider");
        if (str != null) {
            switch (str.hashCode()) {
                case -1507160058:
                    if (str.equals("fetchContact")) {
                        Object objFromJson = new Gson().fromJson(String.valueOf(jSONObject), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.plugin.PhoenixComsContactPlugin$handleContact$mapData$1
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        Map map = (Map) objFromJson;
                        if (map.containsKey("verticalName")) {
                            Object obj = map.get("verticalName");
                            strOptString = obj instanceof String ? (String) obj : null;
                            if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                                FragmentActivity containerActivity = getContainerActivity();
                                if (containerActivity != null) {
                                    phoenixComsContactProvider.fetchContactsLazily(containerActivity, (HashMap) map, new MY3jR(event));
                                    return;
                                }
                                return;
                            }
                        }
                        sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "verticalName key is not passed or invalid");
                        mK94T(event);
                        return;
                    }
                    break;
                case -819198116:
                    if (str.equals("fetchContactDetails")) {
                        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                        if (archServiceProviderImpl == null || archServiceProviderImpl.eszJ2B0a() == null) {
                            return;
                        }
                        Object objFromJson2 = new Gson().fromJson(String.valueOf(jSONObject), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.plugin.PhoenixComsContactPlugin$handleContact$5$mapData$1
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                        Map map2 = (Map) objFromJson2;
                        if (map2.containsKey("verticalName")) {
                            Object obj2 = map2.get("verticalName");
                            String str2 = obj2 instanceof String ? (String) obj2 : null;
                            if (str2 != null && !StringsKt.isBlank(str2)) {
                                if (map2.containsKey("phoneNumber")) {
                                    Object obj3 = map2.get("phoneNumber");
                                    strOptString = obj3 instanceof String ? (String) obj3 : null;
                                    if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                                        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any?>");
                                        addDataInResult("data", phoenixComsContactProvider.fetchContactDetails((HashMap) map2));
                                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, true, 2, null);
                                        return;
                                    }
                                }
                                sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "phoneNumber key is not passed or invalid");
                                return;
                            }
                        }
                        sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "verticalName key is not passed or invalid");
                        return;
                    }
                    break;
                case 173837833:
                    if (str.equals("chooseContact")) {
                        strOptString = jSONObject != null ? jSONObject.optString("type") : null;
                        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl2.oZ7qYn()) != null && (lNd998wDUI85 = aAnYcstOZ7qYn2.dUI84()) != null) {
                            lNd998wDUI85.deleteObservers();
                        }
                        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl3 != null && (aAnYcstOZ7qYn = archServiceProviderImpl3.oZ7qYn()) != null && (lNd998wDUI84 = aAnYcstOZ7qYn.dUI84()) != null) {
                            lNd998wDUI84.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.O4Wup9pT
                                @Override // java.util.Observer
                                public final void update(Observable observable, Object obj4) throws JSONException {
                                    PhoenixComsContactPlugin.bsO5Vo(this.eszJ2B0a, event, observable, obj4);
                                }
                            });
                        }
                        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl4 == null || (mY3jREszJ2B0a = archServiceProviderImpl4.eszJ2B0a()) == null || phoenixComsContactProvider.chooseContact(mY3jREszJ2B0a, strOptString)) {
                            return;
                        }
                        sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "type key is not passed or invalid");
                        return;
                    }
                    break;
                case 1418876324:
                    if (str.equals("comsStatus")) {
                        Pi.MY3jR archServiceProviderImpl5 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl5 == null || archServiceProviderImpl5.eszJ2B0a() == null) {
                            return;
                        }
                        addDataInResult("data", phoenixComsContactProvider.fetchComsStatus());
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, true, 2, null);
                        return;
                    }
                    break;
            }
        }
        sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "funcName key is not passed or invalid");
        mK94T(event);
    }
}
