package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.common.entity.prime.cart.PrimeRechargePayment;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAuthProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 extends net.one97.paytm.phoenix.core.AAnYcst implements Si.NUIvmoc {
    public int gmzPK;
    public Fi.RFQ3AA8 njNibPNp;
    public String vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ H5Event vo5p9AUA;

        public MY3jR(H5Event h5Event) {
            this.vo5p9AUA = h5Event;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            byte[] bArr;
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            String unused = Jg4Z0Io9.this.zYD7SXW6;
            NetworkResponse networkResponse = networkCustomError.networkResponse;
            if (networkResponse == null || (bArr = networkResponse.data) == null) {
                return;
            }
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            H5Event h5Event = this.vo5p9AUA;
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                jSONObject.optString("message");
                if (jSONObject.has("code")) {
                    Object obj = jSONObject.get("code");
                    if (Intrinsics.areEqual(obj, "ER_4500")) {
                        Fi.RFQ3AA8 rfq3aa8 = jg4Z0Io9.njNibPNp;
                        if (rfq3aa8 != null) {
                            rfq3aa8.dUI84(h5Event, -12, "Invalid clientId");
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(obj, "ER_4501")) {
                        if (Intrinsics.areEqual(obj, "ER_4233")) {
                            Fi.RFQ3AA8 rfq3aa9 = jg4Z0Io9.njNibPNp;
                            if (rfq3aa9 != null) {
                                rfq3aa9.dUI84(h5Event, -14, "Pre Payment Notification not allowed for this client");
                                return;
                            }
                            return;
                        }
                        Fi.RFQ3AA8 rfq3aa10 = jg4Z0Io9.njNibPNp;
                        if (rfq3aa10 != null) {
                            rfq3aa10.dUI84(h5Event, 0, jg4Z0Io9.zYD7SXW6);
                            return;
                        }
                        return;
                    }
                    if (jg4Z0Io9.gmzPK > 0) {
                        Activity activity = h5Event.getActivity();
                        if (activity != null) {
                            jg4Z0Io9.eImdmIyv(activity);
                        }
                        Fi.RFQ3AA8 rfq3aa11 = jg4Z0Io9.njNibPNp;
                        if (rfq3aa11 != null) {
                            rfq3aa11.dUI84(h5Event, -13, "Invalid Token");
                            return;
                        }
                        return;
                    }
                    jg4Z0Io9.gmzPK++;
                    Si.VI3TfJlk vI3TfJlk = Si.VI3TfJlk.eszJ2B0a;
                    vI3TfJlk.ivfTYNl(jg4Z0Io9);
                    Activity activity2 = h5Event.getActivity();
                    if (activity2 == null || jg4Z0Io9.getH5BridgeContext() == null) {
                        return;
                    }
                    vI3TfJlk.eLbhX59K(h5Event, activity2, jg4Z0Io9.getArchServiceProviderImpl());
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) throws JSONException {
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            if (((PrimeRechargePayment) dataModel).getNetworkResponse().statusCode == 200) {
                Jg4Z0Io9.this.addDataInResult("success", Boolean.TRUE);
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(Jg4Z0Io9.this, this.vo5p9AUA, null, false, 6, null);
            } else {
                Fi.RFQ3AA8 rfq3aa8 = Jg4Z0Io9.this.njNibPNp;
                if (rfq3aa8 != null) {
                    rfq3aa8.dUI84(this.vo5p9AUA, 0, Jg4Z0Io9.this.zYD7SXW6);
                }
            }
        }
    }

    public Jg4Z0Io9() {
        super("paytmPrePaymentNotificaion");
        this.zYD7SXW6 = "Unable to process your request";
    }

    public static final void c1pvtY(Jg4Z0Io9 jg4Z0Io9, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
            jg4Z0Io9.n84TFkA9(h5Event);
        } else if (rfq3aa8 != null) {
            rfq3aa8.dUI84(h5Event, -2, "user login failed");
        }
        Pi.MY3jR archServiceProviderImpl = jg4Z0Io9.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) == null) {
            return;
        }
        observableZDWsfFRp.deleteObservers();
    }

    public static final void mK94T(p497q7.JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.cancel();
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, "paytmmp://login?screen=signOutLogin", null, null, 8, null);
    }

    public final void bsO5Vo(H5Event h5Event) throws JSONException {
        String strOZ7qYn = net.one97.paytm.utils.O0DWnU.oZ7qYn(h5Event != null ? h5Event.getActivity() : null);
        Intrinsics.checkNotNullExpressionValue(strOZ7qYn, "getSSOToken(...)");
        HashMap map = new HashMap();
        map.put("client_id", String.valueOf(this.vo5p9AUA));
        map.put("sso_token", strOZ7qYn);
        String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strLeZeY = GTMLoader.pGHyP().leZeY();
        Intrinsics.checkNotNullExpressionValue(strLeZeY, "getPrePaymentNotificationUrl(...)");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("reg_id", string);
        jSONObject.put("timestamp", strValueOf);
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(h5Event != null ? h5Event.getActivity() : null, strLeZeY, new MY3jR(h5Event), map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new PrimeRechargePayment(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        Intrinsics.checkNotNullExpressionValue(cJRCommonNetworkCallAXYSYCVY, "createRequest(...)");
        cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
    }

    public final void eImdmIyv(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p227hc.LNd998w.rtsRj(activity, false);
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(activity);
        jmXmcSi.setTitle("Session Time Out");
        jmXmcSi.zDWsfFRp("You've been logged out of Paytm. Don't worry, just login again to continue");
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, "OK", new View.OnClickListener() { // from class: net.one97.paytm.phoenix.plugin.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.mK94T(jmXmcSi, activity, view);
            }
        });
        jmXmcSi.show();
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        this.njNibPNp = bridgeContext;
        this.gmzPK = 0;
        if (event.getActivity() == null) {
            return true;
        }
        JSONObject params = event.getParams();
        String string = params != null ? params.getString("clientId") : null;
        this.vo5p9AUA = string;
        if (string == null || string.length() == 0) {
            Fi.RFQ3AA8 rfq3aa8 = this.njNibPNp;
            if (rfq3aa8 != null) {
                rfq3aa8.dUI84(event, 0, this.zYD7SXW6);
            }
            return false;
        }
        if (event.getActivity() == null) {
            return true;
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(event.getActivity());
        if (strZDWsfFRp == null || strZDWsfFRp.length() == 0) {
            sMxPLer(event, bridgeContext);
            return true;
        }
        n84TFkA9(event);
        return true;
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR mY3jR) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        n84TFkA9(event);
    }

    public final void n84TFkA9(H5Event h5Event) throws JSONException {
        if (!Intrinsics.areEqual(h5Event != null ? h5Event.getBridgeName() : null, "paytmPrePaymentNotificaion") || this.vo5p9AUA == null) {
            return;
        }
        bsO5Vo(h5Event);
    }

    public final void sMxPLer(final H5Event h5Event, final Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        Pi.MY3jR archServiceProviderImpl;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableZDWsfFRp;
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAuthProvider phoenixAuthProvider = (PhoenixAuthProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAuthProvider == null) {
            if (h5Event != null) {
                sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'PaytmH5AuthProvider'");
                return;
            }
            return;
        }
        Intent intentLogin = phoenixAuthProvider.login(h5Event != null ? h5Event.getActivity() : null, null);
        if (intentLogin != null) {
            if ((h5Event != null ? h5Event.getActivity() : null) != null) {
                Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableZDWsfFRp = aAnYcstOZ7qYn.zDWsfFRp()) != null) {
                    observableZDWsfFRp.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.JmXmcSi
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj) throws JSONException {
                            Jg4Z0Io9.c1pvtY(this.eszJ2B0a, rfq3aa8, h5Event, observable, obj);
                        }
                    });
                }
                String bridgeName = h5Event.getBridgeName();
                if (bridgeName == null || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) == null) {
                    return;
                }
                mY3jREszJ2B0a.yxejkub(intentLogin, 567, bridgeName);
            }
        }
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        sendCustomErrorMessage(event, Fi.AAnYcst.UNKNOWN_ERROR, "Login Skipped");
    }
}
