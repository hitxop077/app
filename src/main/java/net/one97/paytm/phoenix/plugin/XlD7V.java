package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PaymentProvider;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthProvider;
import net.one97.paytm.phoenix.provider.PhoenixBridgeInterceptorProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XlD7V extends net.one97.paytm.phoenix.core.AAnYcst implements Si.NUIvmoc {
    public int njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements net.one97.paytm.phoenix.RFQ3AA8 {
        public final /* synthetic */ XlD7V aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ Bundle zDWsfFRp;

        public MY3jR(Ref.ObjectRef objectRef, XlD7V xlD7V, H5Event h5Event, Bundle bundle) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = xlD7V;
            this.eLbhX59K = h5Event;
            this.zDWsfFRp = bundle;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, net.one97.paytm.phoenix.plugin.GMtmhHQ] */
        @Override // net.one97.paytm.phoenix.RFQ3AA8
        public void aXYSYCVY(Wi.RFQ3AA8 rfq3aa8) throws JSONException {
            this.aXYSYCVY.sendError(this.eLbhX59K, Fi.AAnYcst.UNKNOWN_ERROR, "Error response");
            this.eszJ2B0a.element = new GMtmhHQ(Boolean.FALSE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.phoenix.RFQ3AA8
        public void eszJ2B0a(net.one97.paytm.phoenix.AAnYcst response) throws JSONException {
            T gMtmhHQ;
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                String strEszJ2B0a = response.eszJ2B0a();
                Ref.ObjectRef objectRef = this.eszJ2B0a;
                if (strEszJ2B0a == null || StringsKt.isBlank(strEszJ2B0a)) {
                    this.aXYSYCVY.sendError(this.eLbhX59K, Fi.AAnYcst.UNKNOWN_ERROR, "Error response");
                    gMtmhHQ = new GMtmhHQ(Boolean.FALSE);
                } else {
                    this.zDWsfFRp.putString("callbackUrl", strEszJ2B0a);
                    gMtmhHQ = new GMtmhHQ(Boolean.TRUE);
                }
                objectRef.element = gMtmhHQ;
            } catch (Exception unused) {
                this.aXYSYCVY.sendError(this.eLbhX59K, Fi.AAnYcst.UNKNOWN_ERROR, "Error response");
            }
        }
    }

    public XlD7V() {
        super("paytmPayment");
    }

    public static final void jAM6dcNA(H5Event h5Event, XlD7V xlD7V, String str, Activity activity, Observable observable, Object obj) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN3;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI87;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN4;
        net.one97.paytm.phoenix.core.RFQ3AA8 rfq3aa8 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a;
        Fi.JQAVH jqavhAXYSYCVY = rfq3aa8.aXYSYCVY();
        String name = PhoenixBridgeInterceptorProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixBridgeInterceptorProvider phoenixBridgeInterceptorProvider = (PhoenixBridgeInterceptorProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        HashMap<String, Object> map = new HashMap<>();
        if (net.one97.paytm.phoenix.analytics.AAnYcst.eszJ2B0a.zDWsfFRp("paytmPayment")) {
            new net.one97.paytm.phoenix.util.RFQ3AA8().eszJ2B0a(map, "paytmPayment", h5Event);
        }
        map.put(GAConstants.PULSE_HC1, PhoenixCommonUtils.eszJ2B0a.jAM6dcNA());
        map.put("event_category", "Bridge Analytics");
        map.put("event_action", "paytmPayment");
        Pi.MY3jR archServiceProviderImpl = xlD7V.getArchServiceProviderImpl();
        map.put("event_label", (archServiceProviderImpl == null || (mY3jRDUI87 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN4 = mY3jRDUI87.q1ORKN()) == null) ? null : mY3jRQ1ORKN4.wtGiK9b());
        map.put("event_label3", str);
        Pi.MY3jR archServiceProviderImpl2 = xlD7V.getArchServiceProviderImpl();
        map.put("event_label2", (archServiceProviderImpl2 == null || (mY3jRDUI86 = archServiceProviderImpl2.dUI84()) == null || (mY3jRQ1ORKN3 = mY3jRDUI86.q1ORKN()) == null) ? null : mY3jRQ1ORKN3.eTQUrp());
        Pi.MY3jR archServiceProviderImpl3 = xlD7V.getArchServiceProviderImpl();
        map.put("event_label4", (archServiceProviderImpl3 == null || (mY3jRDUI85 = archServiceProviderImpl3.dUI84()) == null || (mY3jRQ1ORKN2 = mY3jRDUI85.q1ORKN()) == null) ? null : mY3jRQ1ORKN2.nZaGFW());
        boolean z10 = obj instanceof String;
        String str2 = z10 ? (String) obj : null;
        if (str2 == null || StringsKt.isBlank(str2)) {
            map.put("event_label5", "Failure");
        } else {
            map.put("event_label5", "Success");
        }
        String str3 = z10 ? (String) obj : null;
        if (str3 == null || StringsKt.isBlank(str3)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("data", SDKConstants.FALSE);
            map.put("event_label6", jsonObject);
        } else {
            String str4 = (String) obj;
            map.put("event_label6", str4 != null ? str4.toString() : null);
        }
        Pi.MY3jR archServiceProviderImpl4 = xlD7V.getArchServiceProviderImpl();
        map.put("screenName", (archServiceProviderImpl4 == null || (mY3jRDUI84 = archServiceProviderImpl4.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null) ? null : mY3jRQ1ORKN.fk0tr());
        if (phoenixBridgeInterceptorProvider != null) {
            phoenixBridgeInterceptorProvider.onBridgeCalled(activity, map, obj != null ? obj.toString() : null);
        }
        if (obj == null || !StringsKt.contains$default((CharSequence) obj.toString(), (CharSequence) "session_timeout", false, 2, (Object) null)) {
            if (obj != null && (obj instanceof String) && ((CharSequence) obj).length() == 0) {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xlD7V, h5Event, Boolean.FALSE, false, 4, null);
                return;
            } else {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xlD7V, h5Event, obj, false, 4, null);
                return;
            }
        }
        int i10 = xlD7V.njNibPNp;
        if (i10 > 0) {
            Fi.JQAVH jqavhAXYSYCVY2 = rfq3aa8.aXYSYCVY();
            String name2 = PhoenixAppUtilityProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY2.eszJ2B0a(name2);
            if (phoenixAppUtilityProvider == null) {
                xlD7V.sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'PhoenixSessionTimeOutPopUpProvider'");
                return;
            } else {
                phoenixAppUtilityProvider.showSessionTimeOutPopup(activity);
                return;
            }
        }
        xlD7V.njNibPNp = i10 + 1;
        Si.VI3TfJlk vI3TfJlk = Si.VI3TfJlk.eszJ2B0a;
        vI3TfJlk.ivfTYNl(xlD7V);
        FragmentActivity containerActivity = xlD7V.getContainerActivity();
        if (containerActivity == null || xlD7V.getH5BridgeContext() == null) {
            return;
        }
        vI3TfJlk.eLbhX59K(h5Event, containerActivity, xlD7V.getArchServiceProviderImpl());
    }

    private final boolean mTWLV(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) throws JSONException {
        if (isValidParam(h5Event)) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PaymentProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PaymentProvider paymentProvider = (PaymentProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (paymentProvider == null) {
                sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'PaymentProvider'");
                return false;
            }
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity != null) {
                return rJCQt16(h5Event, paymentProvider, containerActivity, rfq3aa8);
            }
        }
        return false;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        this.njNibPNp = 0;
        return mTWLV(event, bridgeContext);
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR mY3jR) throws JSONException {
        Fi.RFQ3AA8 rfq3aa8AXYSYCVY;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (mY3jR == null || (rfq3aa8AXYSYCVY = mY3jR.aXYSYCVY()) == null) {
            return;
        }
        mTWLV(event, rfq3aa8AXYSYCVY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [T, java.lang.Object, java.lang.String] */
    public final boolean rJCQt16(final H5Event h5Event, PaymentProvider paymentProvider, final Activity activity, Fi.RFQ3AA8 rfq3aa8) throws JSONException, IOException {
        boolean z10;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableYxejkub;
        Oi.AAnYcst aAnYcstOZ7qYn2;
        Observable observableYxejkub2;
        Ni.MY3jR mY3jREszJ2B0a;
        Pi.MY3jR archServiceProviderImpl;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        Bundle bundle = new Bundle();
        JSONObject params = h5Event.getParams();
        if (params != null) {
            PhoenixCommonUtils.eszJ2B0a.ivfTYNl(params, bundle);
        }
        String string = bundle.getString("amount");
        String string2 = bundle.getString("orderId");
        String string3 = bundle.getString("txnToken");
        final String string4 = bundle.getString("mid");
        String string5 = bundle.getString("verticalName");
        String str = "";
        if (string5 == null) {
            string5 = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String string6 = bundle.getString("info_url");
        T t10 = str;
        if (string6 != null) {
            t10 = string6;
        }
        objectRef.element = t10;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0 || string3 == null || string3.length() == 0 || string4 == null || string4.length() == 0) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "Insufficient parameters");
            return false;
        }
        if (StringsKt.isBlank(string5) && (archServiceProviderImpl = getArchServiceProviderImpl()) != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) != null) {
            mY3jRQ1ORKN.r5PETn();
        }
        if (PhoenixCommonUtils.eszJ2B0a.supclA(activity, "net.one97.paytm")) {
            z10 = true;
        } else {
            net.one97.paytm.phoenix.core.RFQ3AA8 rfq3aa9 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a;
            Fi.JQAVH jqavhAXYSYCVY = rfq3aa9.aXYSYCVY();
            String name = PhoenixAppUtilityProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAppUtilityProvider == null) {
                sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "No Implementation found for 'appInfoProvider'");
                return false;
            }
            Object obj = objectRef.element;
            if (!(((String) obj).length() > 0)) {
                obj = null;
            }
            String str2 = (String) obj;
            ?? r11 = str2;
            if (str2 == null) {
                r11 = phoenixAppUtilityProvider.isStagingApp() ? "https://pgp-staging.paytm.in/theia/api/v2/fetchMerchantInfo" : "https://securegw.paytm.in/theia/api/v2/fetchMerchantInfo";
            }
            objectRef.element = r11;
            if (!Si.MY3jR.uYRSwDm(r11)) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "Invalid URL");
                return false;
            }
            ?? r10 = objectRef.element + "?mid=" + string4 + "&orderId=" + string2;
            objectRef.element = r10;
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            StringBuilder sb2 = new StringBuilder();
            z10 = true;
            sb2.append("Callback api URL: ");
            sb2.append((Object) r10);
            ycaGN.eszJ2B0a("PhoenixPaymentPlugin", sb2.toString());
            Fi.JQAVH jqavhAXYSYCVY2 = rfq3aa9.aXYSYCVY();
            String name2 = PhoenixAuthProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            PhoenixAuthProvider phoenixAuthProvider = (PhoenixAuthProvider) jqavhAXYSYCVY2.eszJ2B0a(name2);
            if (phoenixAuthProvider == null) {
                sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "No Implementation found for 'AuthTokenProvider'");
                return false;
            }
            PhoenixAuthProvider.AuthData authDataProvideAuthToken = phoenixAuthProvider.provideAuthToken(activity);
            String strValueOf = String.valueOf(authDataProvideAuthToken != null ? authDataProvideAuthToken.getAuthToken() : null);
            if (StringsKt.isBlank(strValueOf)) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "No auth token");
                return false;
            }
            new net.one97.paytm.phoenix.U080F().eszJ2B0a(string3, strValueOf, string4, string2, (String) objectRef.element, activity != null ? activity : null, new MY3jR(objectRef2, this, h5Event, bundle));
            GMtmhHQ gMtmhHQ = (GMtmhHQ) objectRef2.element;
            if (gMtmhHQ != null ? Intrinsics.areEqual(gMtmhHQ.eszJ2B0a(), Boolean.FALSE) : false) {
                return false;
            }
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) != null) {
            mY3jREszJ2B0a.eszJ2B0a(2112, "paytmPayment");
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        if ((archServiceProviderImpl3 != null ? archServiceProviderImpl3.eszJ2B0a() : null) != null) {
            Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
            Ni.MY3jR mY3jREszJ2B0a2 = archServiceProviderImpl4 != null ? archServiceProviderImpl4.eszJ2B0a() : null;
            Intrinsics.checkNotNull(mY3jREszJ2B0a2);
            if (paymentProvider.openPayment(mY3jREszJ2B0a2, bundle)) {
                Pi.MY3jR archServiceProviderImpl5 = getArchServiceProviderImpl();
                if (archServiceProviderImpl5 != null && (aAnYcstOZ7qYn2 = archServiceProviderImpl5.oZ7qYn()) != null && (observableYxejkub2 = aAnYcstOZ7qYn2.yxejkub()) != null) {
                    observableYxejkub2.deleteObservers();
                }
                Pi.MY3jR archServiceProviderImpl6 = getArchServiceProviderImpl();
                if (archServiceProviderImpl6 != null && (aAnYcstOZ7qYn = archServiceProviderImpl6.oZ7qYn()) != null && (observableYxejkub = aAnYcstOZ7qYn.yxejkub()) != null) {
                    observableYxejkub.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.Acgsei
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj2) throws JSONException {
                            XlD7V.jAM6dcNA(h5Event, this, string4, activity, observable, obj2);
                        }
                    });
                }
                return z10;
            }
        }
        sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "Error");
        return false;
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        sendCustomErrorMessage(event, Fi.AAnYcst.UNKNOWN_ERROR, "Login Skipped");
    }
}
