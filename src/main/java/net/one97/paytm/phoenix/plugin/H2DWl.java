package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProvider;
import net.one97.paytm.phoenix.provider.PhoenixPhoenixReadOTPCallback;
import net.one97.paytm.phoenix.provider.PhoenixReadOTPProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class H2DWl extends net.one97.paytm.phoenix.core.AAnYcst implements Fi.GU39Hcg {
    public final String njNibPNp;
    public int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PhoenixPhoenixReadOTPCallback {
        public final /* synthetic */ H5Event aXYSYCVY;

        public AAnYcst(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPhoenixReadOTPCallback
        public void unRegisterBridge(Fi.AAnYcst aAnYcst, String customMessage, JSONObject jsonObject, boolean z10) throws JSONException {
            Intrinsics.checkNotNullParameter(customMessage, "customMessage");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(H2DWl.this.njNibPNp, "unRegisterBridge callback recevid," + customMessage + ", " + z10 + " ");
            H5Event h5Event = new H5Event(this.aXYSYCVY.getBridgeName(), p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, null, this.aXYSYCVY.getCallbackId(), true, 4, null);
            h5Event.setResponseMetaData(new JSONObject().put("version", H2DWl.this.vo5p9AUA));
            H2DWl.this.sendCustomErrorMessage(h5Event, aAnYcst, customMessage);
            if (z10) {
                H2DWl.this.n84TFkA9(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixPermissionCallback {
        public final /* synthetic */ String[] aXYSYCVY;
        public final /* synthetic */ H2DWl eLbhX59K;
        public final /* synthetic */ FragmentActivity eszJ2B0a;
        public final /* synthetic */ PhoenixReadOTPProvider ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ H5Event zDWsfFRp;

        public MY3jR(FragmentActivity fragmentActivity, String[] strArr, H2DWl h2DWl, H5Event h5Event, PhoenixReadOTPProvider phoenixReadOTPProvider, String str) {
            this.eszJ2B0a = fragmentActivity;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = h2DWl;
            this.zDWsfFRp = h5Event;
            this.ivfTYNl = phoenixReadOTPProvider;
            this.osx7Pl0E = str;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (Si.W7Cnq5.dUI84(this.eszJ2B0a, new Si.Bv3FS(this.aXYSYCVY, Si.XbU7b.ALL_MANDATORY)) == 1) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K.njNibPNp, "Permission GRANTED by permission wrapper");
                this.eLbhX59K.oyaOvpOs(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.eszJ2B0a);
            } else {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K.njNibPNp, "Permission not GRANTED");
                this.eLbhX59K.sendError(this.zDWsfFRp, Fi.AAnYcst.UNKNOWN_ERROR, "Error");
                this.eLbhX59K.n84TFkA9(this.zDWsfFRp);
            }
        }
    }

    public H2DWl() {
        super("paytmReadOTPMessage");
        this.njNibPNp = "paytmReadOTPMessage";
        this.vo5p9AUA = 1;
    }

    public static final void rtsRj(H2DWl h2DWl, H5Event h5Event, PhoenixReadOTPProvider phoenixReadOTPProvider, String str, FragmentActivity fragmentActivity, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        if (!(obj instanceof Pair)) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(h2DWl.njNibPNp, "Permission not GRANTED");
            h2DWl.sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error");
            h2DWl.n84TFkA9(h5Event);
            return;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(h2DWl.njNibPNp, "Permission GRANTED from phoenix");
        h2DWl.oyaOvpOs(h5Event, phoenixReadOTPProvider, str, fragmentActivity);
        Pi.MY3jR archServiceProviderImpl = h2DWl.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) == null) {
            return;
        }
        observableRJCQt16.deleteObservers();
    }

    @Override // Fi.HicDZW
    public int aXYSYCVY() {
        return Fi.GU39Hcg.MY3jR.eszJ2B0a(this);
    }

    @Override // Fi.HicDZW
    public boolean dUI84(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.aXYSYCVY(this, h5Event, rfq3aa8);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        final FragmentActivity containerActivity;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event) && (containerActivity = getContainerActivity()) != null) {
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2 = null;
            String strFk0tr = (archServiceProviderImpl == null || (mY3jRDUI85 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI85.q1ORKN()) == null) ? null : mY3jRQ1ORKN.fk0tr();
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixReadOTPProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            final PhoenixReadOTPProvider phoenixReadOTPProvider = (PhoenixReadOTPProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixReadOTPProvider == null) {
                sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for PhoenixReadOTPProvider");
                n84TFkA9(event);
                return false;
            }
            if (Intrinsics.areEqual(event.getMsgType(), "unsubscribe")) {
                oyaOvpOs(event, phoenixReadOTPProvider, "stop_read", containerActivity);
                return false;
            }
            JSONObject params = event.getParams();
            final String strOptString = params != null ? params.optString("step") : null;
            String strOptString2 = params != null ? params.optString("duration") : null;
            Object objOpt = params != null ? params.opt("sender_id") : null;
            if (objOpt == null) {
                objOpt = "";
            }
            if (strOptString == null || StringsKt.isBlank(strOptString)) {
                sendError(event, Fi.AAnYcst.INVALID_PARAM, "invalid parameter!");
                n84TFkA9(event);
                return false;
            }
            if ((strOptString.equals("start_read") && (strOptString2 == null || StringsKt.isBlank(strOptString2))) || !(objOpt instanceof String)) {
                sendError(event, Fi.AAnYcst.INVALID_PARAM, "invalid parameter!");
                n84TFkA9(event);
                return false;
            }
            if (strFk0tr != null && !StringsKt.isBlank(strFk0tr)) {
                Intrinsics.checkNotNull(strFk0tr);
                if (phoenixReadOTPProvider.isWhiteListedForAccess(strFk0tr)) {
                    String[] strArr = {"android.permission.READ_SMS", "android.permission.RECEIVE_SMS"};
                    PhoenixPermissionProvider phoenixPermissionProvider = (PhoenixPermissionProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixPermissionProvider.class.getName());
                    if (phoenixPermissionProvider != null) {
                        MY3jR mY3jR = new MY3jR(containerActivity, strArr, this, event, phoenixReadOTPProvider, strOptString);
                        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
                        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                        if (archServiceProviderImpl2 != null && (mY3jRDUI84 = archServiceProviderImpl2.dUI84()) != null) {
                            mY3jRQ1ORKN2 = mY3jRDUI84.q1ORKN();
                        }
                        phoenixPermissionProvider.requestPermission(containerActivity, strArr, true, phoenixCommonUtils.gOqrBax(event, mY3jRQ1ORKN2), "Bridge Analytics", mY3jR);
                        return true;
                    }
                    Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
                    if (archServiceProviderImpl3 != null && (aAnYcstOZ7qYn = archServiceProviderImpl3.oZ7qYn()) != null && (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) != null) {
                        observableRJCQt16.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.Sg6cNNJ
                            @Override // java.util.Observer
                            public final void update(Observable observable, Object obj) throws JSONException {
                                H2DWl.rtsRj(this.eszJ2B0a, event, phoenixReadOTPProvider, strOptString, containerActivity, observable, obj);
                            }
                        });
                    }
                    Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
                    if (archServiceProviderImpl4 == null || (mY3jREszJ2B0a = archServiceProviderImpl4.eszJ2B0a()) == null) {
                        return true;
                    }
                    Ni.MY3jR.qLLw0g(mY3jREszJ2B0a, strArr, 0, 2, null);
                    return true;
                }
            }
            sendError(event, Fi.AAnYcst.FORBIDDEN, "Not authorized!");
            n84TFkA9(event);
            return false;
        }
        return false;
    }

    public final void n84TFkA9(H5Event event) {
        EventPubSubManager eventPubSubManagerRjljd6i;
        Intrinsics.checkNotNullParameter(event, "event");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.njNibPNp, "unsubscribeBridge called for PAYTM_READ_OTP bridge: " + event.getMsgType());
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (eventPubSubManagerRjljd6i = archServiceProviderImpl.rjljd6i()) == null) {
            return;
        }
        eventPubSubManagerRjljd6i.d3penA(event);
    }

    @Override // Fi.HicDZW
    public boolean oZ7qYn(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.eLbhX59K(this, h5Event, rfq3aa8);
    }

    public final boolean oyaOvpOs(H5Event h5Event, PhoenixReadOTPProvider phoenixReadOTPProvider, String str, Activity activity) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        if (Intrinsics.areEqual(str, "start_read")) {
            HashMap<String, Object> map = new HashMap<>();
            JSONObject params = h5Event.getParams();
            String strFk0tr = null;
            map.put("duration", params != null ? params.optString("duration") : null);
            JSONObject params2 = h5Event.getParams();
            Object objOpt = params2 != null ? params2.opt("sender_id") : null;
            if (objOpt == null) {
                objOpt = "";
            }
            map.put("senderId", objOpt);
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) != null) {
                strFk0tr = mY3jRQ1ORKN.fk0tr();
            }
            map.put("aid", strFk0tr);
            map.put("bridgeVersion", Integer.valueOf(this.vo5p9AUA));
            phoenixReadOTPProvider.handleOTPRead(activity, map, new AAnYcst(h5Event));
        } else {
            if (!Intrinsics.areEqual(str, "stop_read")) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid parameter!");
                n84TFkA9(h5Event);
                return false;
            }
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a(this.njNibPNp, "stop_read called");
            phoenixReadOTPProvider.unRegisterAssist();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", "sms listening stopped");
            sendError(h5Event, jSONObject);
            ycaGN.eszJ2B0a(this.njNibPNp, "stop_read sms listening stopped callback sent");
            n84TFkA9(h5Event);
        }
        return true;
    }

    @Override // Fi.HicDZW
    public boolean rjljd6i(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.zDWsfFRp(this, h5Event, rfq3aa8);
    }

    @Override // Fi.HicDZW
    public boolean zDWsfFRp(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        this.vo5p9AUA = 2;
        return handleEvent(event, bridgeContext);
    }
}
