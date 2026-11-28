package net.one97.paytm.phoenix.manager;

import Yi.O5Z56VT6;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RkdvoZ;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EventPubSubManager extends net.one97.paytm.phoenix.core.AAnYcst implements androidx.lifecycle.N1vNRFSd {
    public List gmzPK;
    public final Object njNibPNp;
    public List vo5p9AUA;
    public final EventPubSubManager$alwaysActiveReceiver$1 xINpNt2d;
    public final EventPubSubManager$receiver$1 zYD7SXW6;

    /* JADX WARN: Type inference failed for: r0v5, types: [net.one97.paytm.phoenix.manager.EventPubSubManager$receiver$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [net.one97.paytm.phoenix.manager.EventPubSubManager$alwaysActiveReceiver$1] */
    public EventPubSubManager() {
        super(SFMiYa.AUTOMATIC_SUBSCRIBE, "unsubscribe", "testsubscribe");
        this.njNibPNp = new Object();
        this.vo5p9AUA = new ArrayList();
        this.gmzPK = new ArrayList();
        this.zYD7SXW6 = new BroadcastReceiver() { // from class: net.one97.paytm.phoenix.manager.EventPubSubManager$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras;
                if (intent == null || (extras = intent.getExtras()) == null) {
                    return;
                }
                EventPubSubManager eventPubSubManager = this.eszJ2B0a;
                if (intent.hasExtra("response_data")) {
                    String stringExtra = intent.getStringExtra("response_data");
                    eventPubSubManager.egsKh(intent, stringExtra != null ? new JSONObject(stringExtra) : null);
                } else {
                    JSONObject jSONObject = new JSONObject();
                    PhoenixCommonUtils.eszJ2B0a.zDWsfFRp(extras, jSONObject);
                    eventPubSubManager.egsKh(intent, jSONObject);
                }
            }
        };
        this.xINpNt2d = new BroadcastReceiver() { // from class: net.one97.paytm.phoenix.manager.EventPubSubManager$alwaysActiveReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) throws JSONException {
                Bundle extras;
                if (intent == null || (extras = intent.getExtras()) == null) {
                    return;
                }
                EventPubSubManager eventPubSubManager = this.eszJ2B0a;
                String stringExtra = intent.getStringExtra("msgType");
                if (stringExtra != null && stringExtra.equals("unsubscribe")) {
                    eventPubSubManager.eImdmIyv();
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                if (CollectionsKt.contains(eventPubSubManager.gmzPK, intent.getAction())) {
                    if (TextUtils.isEmpty(extras.getString(AddMoneyConstants.THIRD_PARTY_ERROR, ""))) {
                        YcaGN ycaGN = YcaGN.eszJ2B0a;
                        ycaGN.eszJ2B0a("EventPubSubManager", "onReceive : " + intent.getAction());
                        String string = extras.getString("data", "");
                        if (TextUtils.isEmpty(string)) {
                            jSONObject.put("data", JSONObject.NULL);
                        } else {
                            jSONObject.put("data", new JSONObject(string));
                        }
                        String string2 = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        ycaGN.eszJ2B0a("EventPubSubManager", string2);
                    } else {
                        jSONObject = new JSONObject(extras.getString(AddMoneyConstants.THIRD_PARTY_ERROR, ""));
                    }
                    JSONObject jSONObject2 = jSONObject;
                    eventPubSubManager.sendResultforActiveSubscribedBridges(new H5Event(intent.getAction(), SFMiYa.AUTOMATIC_SUBSCRIBE, jSONObject2, intent.getAction(), true), jSONObject2);
                }
            }
        };
    }

    public static final void nyeBEo(EventPubSubManager eventPubSubManager, H5Event h5Event, Observable observable, Object obj) {
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(eventPubSubManager, new H5Event(h5Event.getBridgeName(), SFMiYa.AUTOMATIC_SUBSCRIBE, null, h5Event.getCallbackId(), true, 4, null), obj, false, 4, null);
    }

    public static final void wtGiK9b(EventPubSubManager eventPubSubManager, FragmentActivity fragmentActivity) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        YcaGN.eszJ2B0a.eszJ2B0a("RevokeConsentFlow", "stop loader after unsubscribe bridge call");
        Pi.MY3jR archServiceProviderImpl = eventPubSubManager.getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
            mY3jRDUI84.egsKh();
        }
        net.one97.paytm.phoenix.RevokeConsent.MY3jR.eszJ2B0a.eszJ2B0a(fragmentActivity, eventPubSubManager.getPhoenixContainerMediator());
    }

    public final void bsO5Vo(String str) {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "connectListener registerReceiver: ");
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(containerActivity).eLbhX59K(this.zYD7SXW6, new IntentFilter(str));
    }

    public final boolean c1pvtY(String str) {
        boolean zContains;
        synchronized (this.njNibPNp) {
            zContains = CollectionsKt.contains(this.vo5p9AUA, str);
        }
        return zContains;
    }

    public final void ceTXybVl(String bridgeName) {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        fk0tr(bridgeName);
        YcaGN.eszJ2B0a.eszJ2B0a("RevokeConsentFlow", "filter list: " + this.vo5p9AUA);
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(containerActivity).osx7Pl0E(this.zYD7SXW6);
    }

    public final void d3penA(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (c1pvtY(event.getBridgeName())) {
            fk0tr(event.getBridgeName());
            mK94T();
            sMxPLer();
        }
    }

    public final void eImdmIyv() {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "disconnectListener onDestroy: ");
        this.gmzPK.clear();
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(containerActivity).osx7Pl0E(this.xINpNt2d);
    }

    public final boolean eTQUrp(final H5Event h5Event, Pi.MY3jR mY3jR) throws JSONException {
        Oi.MY3jR mY3jRQ1ORKN;
        final FragmentActivity containerActivity;
        Oi.MY3jR mY3jRQ1ORKN2;
        FragmentActivity containerActivity2;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOsx7Pl0E;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableOsx7Pl0E2;
        Oi.AAnYcst aAnYcstOZ7qYn3;
        Observable observableOsx7Pl0E3;
        if (oyaOvpOs(h5Event)) {
            super.handleEvent(h5Event, mY3jR.aXYSYCVY());
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) != null && (containerActivity = mY3jRQ1ORKN.getContainerActivity()) != null) {
                String msgType = h5Event.getMsgType();
                if (Intrinsics.areEqual(msgType, SFMiYa.AUTOMATIC_SUBSCRIBE)) {
                    YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "SUBSCRIBE: " + h5Event.getBridgeName());
                    String bridgeName = h5Event.getBridgeName();
                    if (bridgeName == null) {
                        bridgeName = "";
                    }
                    if (Intrinsics.areEqual(bridgeName, "back")) {
                        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn3 = archServiceProviderImpl2.oZ7qYn()) != null && (observableOsx7Pl0E3 = aAnYcstOZ7qYn3.osx7Pl0E()) != null) {
                            observableOsx7Pl0E3.deleteObservers();
                        }
                        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl3 != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl3.oZ7qYn()) != null && (observableOsx7Pl0E2 = aAnYcstOZ7qYn2.osx7Pl0E()) != null) {
                            observableOsx7Pl0E2.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.manager.MY3jR
                                @Override // java.util.Observer
                                public final void update(Observable observable, Object obj) {
                                    EventPubSubManager.nyeBEo(this.eszJ2B0a, h5Event, observable, obj);
                                }
                            });
                        }
                    } else {
                        PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
                        List<String> listOfSubscribeBridges = phoenixManager.getListOfSubscribeBridges();
                        if (CollectionsKt.contains(listOfSubscribeBridges, h5Event.getBridgeName())) {
                            for (String str : listOfSubscribeBridges) {
                                if (StringsKt.equals(h5Event.getBridgeName(), str, false)) {
                                    if (c1pvtY(str)) {
                                        sendCustomErrorMessage(new H5Event(h5Event.getBridgeName(), SFMiYa.AUTOMATIC_SUBSCRIBE, null, h5Event.getCallbackId(), true, 4, null), Fi.AAnYcst.FORBIDDEN, "Bridge already subscribed. Please unSubscribe to use it again.");
                                    } else {
                                        rtsRj(str);
                                        bsO5Vo(str);
                                        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
                                        if (archServiceProviderImpl4 != null) {
                                            net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().eLbhX59K(h5Event, archServiceProviderImpl4);
                                        }
                                    }
                                }
                            }
                        } else if (!CollectionsKt.contains(phoenixManager.getAlwaysActiveSubscribedBridgesList(), h5Event.getBridgeName())) {
                            sendError(new H5Event(h5Event.getBridgeName(), SFMiYa.AUTOMATIC_SUBSCRIBE, null, h5Event.getCallbackId(), true, 4, null), Fi.AAnYcst.INVALID_PARAM, "Not valid");
                        } else if (CollectionsKt.contains(this.gmzPK, h5Event.getBridgeName())) {
                            JSONObject params = h5Event.getParams();
                            if (params != null) {
                                params.put("AllReadySubscribed", true);
                            }
                            h5Event.setParams(params);
                            Pi.MY3jR archServiceProviderImpl5 = getArchServiceProviderImpl();
                            if (archServiceProviderImpl5 != null) {
                                net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().eLbhX59K(h5Event, archServiceProviderImpl5);
                            }
                        } else {
                            String bridgeName2 = h5Event.getBridgeName();
                            n84TFkA9(bridgeName2 != null ? bridgeName2 : "");
                            Pi.MY3jR archServiceProviderImpl6 = getArchServiceProviderImpl();
                            if (archServiceProviderImpl6 != null) {
                                net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().eLbhX59K(h5Event, archServiceProviderImpl6);
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(msgType, "unsubscribe")) {
                    YcaGN ycaGN = YcaGN.eszJ2B0a;
                    ycaGN.eszJ2B0a("EventPubSubManager", "UNSUBSCRIBE: " + h5Event.getBridgeName());
                    String bridgeName3 = h5Event.getBridgeName();
                    if (bridgeName3 != null && bridgeName3.equals("back")) {
                        Pi.MY3jR archServiceProviderImpl7 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl7 != null && (aAnYcstOZ7qYn = archServiceProviderImpl7.oZ7qYn()) != null && (observableOsx7Pl0E = aAnYcstOZ7qYn.osx7Pl0E()) != null) {
                            observableOsx7Pl0E.deleteObservers();
                        }
                    } else if (CollectionsKt.contains(PhoenixManager.INSTANCE.getAlwaysActiveSubscribedBridgesList(), h5Event.getBridgeName())) {
                        Pi.MY3jR archServiceProviderImpl8 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl8 != null) {
                            net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().eLbhX59K(h5Event, archServiceProviderImpl8);
                        }
                        eImdmIyv();
                    } else {
                        String bridgeName4 = h5Event.getBridgeName();
                        if (bridgeName4 == null || !StringsKt.contains$default((CharSequence) bridgeName4, (CharSequence) "paytmRevokeConsent", false, 2, (Object) null)) {
                            String bridgeName5 = h5Event.getBridgeName();
                            if (bridgeName5 == null || !StringsKt.contains$default((CharSequence) bridgeName5, (CharSequence) "paytmReadOTPMessage", false, 2, (Object) null)) {
                                d3penA(h5Event);
                            } else {
                                ycaGN.eszJ2B0a("PhoenixOTPBridge", " UNSUBSCRIBE PAYTM_READ_OTP called, call unRegisterAssist");
                                Pi.MY3jR archServiceProviderImpl9 = getArchServiceProviderImpl();
                                if (archServiceProviderImpl9 != null) {
                                    net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().eLbhX59K(h5Event, archServiceProviderImpl9);
                                }
                            }
                        } else {
                            ycaGN.eszJ2B0a("RevokeConsentFlow", "unsubscribe revoke consent");
                            net.one97.paytm.phoenix.RevokeConsent.MY3jR mY3jR2 = net.one97.paytm.phoenix.RevokeConsent.MY3jR.eszJ2B0a;
                            if (mY3jR2.aXYSYCVY()) {
                                mY3jR2.zDWsfFRp();
                                ceTXybVl("paytmRevokeConsent");
                                Pi.MY3jR archServiceProviderImpl10 = getArchServiceProviderImpl();
                                if (archServiceProviderImpl10 != null && (mY3jRQ1ORKN2 = archServiceProviderImpl10.q1ORKN()) != null && (containerActivity2 = mY3jRQ1ORKN2.getContainerActivity()) != null) {
                                    containerActivity2.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.manager.AAnYcst
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            EventPubSubManager.wtGiK9b(this.njNibPNp, containerActivity);
                                        }
                                    });
                                }
                            } else {
                                ycaGN.eszJ2B0a("RevokeConsentFlow", "timer not set, do nothing!");
                            }
                        }
                    }
                } else {
                    sendError(new H5Event(h5Event.getBridgeName(), SFMiYa.AUTOMATIC_SUBSCRIBE, null, h5Event.getCallbackId(), true, 4, null), Fi.AAnYcst.INVALID_PARAM, "Not valid");
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005d A[Catch: Exception -> 0x0044, TRY_LEAVE, TryCatch #0 {Exception -> 0x0044, blocks: (B:4:0x0038, B:6:0x003e, B:11:0x004a, B:13:0x0050, B:15:0x005d), top: B:20:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0047  */
    public final void egsKh(Intent intent, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "onReceive : " + intent.getAction());
        H5Event h5Event = new H5Event(intent.getAction(), SFMiYa.AUTOMATIC_SUBSCRIBE, jSONObject, intent.getAction(), true);
        if (jSONObject != null) {
            try {
                String string2 = jSONObject.getString("data");
                if (string2 != null) {
                    jSONObject2 = new JSONObject(string2);
                } else {
                    jSONObject2 = null;
                }
                if (jSONObject2 != null && jSONObject2.has("bridgeVersion")) {
                    string = jSONObject2.getString("bridgeVersion");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (Integer.parseInt(string) > 1) {
                        JSONObject jSONObject3 = new JSONObject();
                        String string3 = jSONObject2.getString("bridgeVersion");
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        h5Event.setResponseMetaData(jSONObject3.put("version", Integer.parseInt(string3)));
                        jSONObject2.remove("bridgeVersion");
                        jSONObject.put("data", jSONObject2);
                        sendSuccessResult(h5Event, jSONObject.toString(), true);
                        return;
                    }
                }
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("EventPubSubManager", String.valueOf(e10.getMessage()));
            }
        } else {
            jSONObject2 = null;
            if (jSONObject2 != null) {
                string = jSONObject2.getString("bridgeVersion");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (Integer.parseInt(string) > 1) {
                    JSONObject jSONObject4 = new JSONObject();
                    String string4 = jSONObject2.getString("bridgeVersion");
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    h5Event.setResponseMetaData(jSONObject4.put("version", Integer.parseInt(string4)));
                    jSONObject2.remove("bridgeVersion");
                    jSONObject.put("data", jSONObject2);
                    sendSuccessResult(h5Event, jSONObject.toString(), true);
                    return;
                }
            }
        }
        sendSuccessResult(h5Event, jSONObject, true);
    }

    public final boolean fk0tr(String str) {
        boolean zRemove;
        synchronized (this.njNibPNp) {
            zRemove = TypeIntrinsics.asMutableCollection(this.vo5p9AUA).remove(str);
        }
        return zRemove;
    }

    public final boolean jdF33N(H5Event h5Event, Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(h5Event, "h5Event");
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        super.setContainerSpecificArchServiceProvider$phoenix_release(archServiceProviderImpl);
        return eTQUrp(h5Event, archServiceProviderImpl);
    }

    public final void mK94T() {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "disconnectListener ON_STOP: ");
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(containerActivity).osx7Pl0E(this.zYD7SXW6);
    }

    public final void n84TFkA9(String str) {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "connectListener registerReceiver: ");
        this.gmzPK.add(str);
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(containerActivity).eLbhX59K(this.xINpNt2d, new IntentFilter(str));
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", " onDestroy");
        eImdmIyv();
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onPause(RkdvoZ owner) throws JSONException {
        Intrinsics.checkNotNullParameter(owner, "owner");
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "pause");
        z3luKc("pause");
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onResume(RkdvoZ owner) throws JSONException {
        Intrinsics.checkNotNullParameter(owner, "owner");
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "resume");
        sMxPLer();
        z3luKc("resume");
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onStart(RkdvoZ owner) throws JSONException {
        Intrinsics.checkNotNullParameter(owner, "owner");
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "start");
        z3luKc("start");
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onStop(RkdvoZ owner) throws JSONException {
        Intrinsics.checkNotNullParameter(owner, "owner");
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "stop");
        z3luKc("stop");
        mK94T();
    }

    public final boolean oyaOvpOs(H5Event h5Event) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        O5Z56VT6.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null) {
            return true;
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        if (!phoenixCommonUtils.dhljW(mY3jRQ1ORKN) || phoenixCommonUtils.htsFy(mY3jRQ1ORKN)) {
            return true;
        }
        sendError(new H5Event(h5Event.getBridgeName(), SFMiYa.AUTOMATIC_SUBSCRIBE, null, h5Event.getCallbackId(), true, 4, null), Fi.AAnYcst.FORBIDDEN, "forbidden!");
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 == null || (mY3jRDUI85 = archServiceProviderImpl2.dUI84()) == null) {
            return false;
        }
        O5Z56VT6.MY3jR mY3jRQ1ORKN2 = mY3jRDUI85.q1ORKN();
        String bridgeName = h5Event.getBridgeName();
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        phoenixCommonUtils.ax4dV(mY3jRQ1ORKN2, bridgeName, archServiceProviderImpl3 != null ? archServiceProviderImpl3.eLbhX59K() : null);
        return false;
    }

    public final boolean rtsRj(String str) {
        boolean zAdd;
        synchronized (this.njNibPNp) {
            zAdd = this.vo5p9AUA.add(str);
        }
        return zAdd;
    }

    public final void sMxPLer() {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "connectListener registerReceiver on ON_RESUME: ");
        IntentFilter intentFilter = new IntentFilter();
        synchronized (this.njNibPNp) {
            try {
                Iterator it2 = this.vo5p9AUA.iterator();
                while (it2.hasNext()) {
                    intentFilter.addAction((String) it2.next());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(containerActivity).eLbhX59K(this.zYD7SXW6, intentFilter);
    }

    public final void z3luKc(String str) throws JSONException {
        if (c1pvtY(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put(GAUtil.EVENT, str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject);
            sendSuccessResult(new H5Event(str, SFMiYa.AUTOMATIC_SUBSCRIBE, jSONObject2, str, true), jSONObject2, true);
        }
    }
}
