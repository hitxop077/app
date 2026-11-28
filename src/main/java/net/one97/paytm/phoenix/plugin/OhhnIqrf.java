package net.one97.paytm.phoenix.plugin;

import Jj.UpiPluginDeregisterUpiLiteResponse;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import com.android.volley.NetworkResponse;
import com.google.gson.Gson;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class OhhnIqrf extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public final String njNibPNp;
    public final Lazy vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Function4 ivfTYNl;
        public final /* synthetic */ Activity zDWsfFRp;

        public AAnYcst(H5Event h5Event, String str, Activity activity, Function4 function4) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = str;
            this.zDWsfFRp = activity;
            this.ivfTYNl = function4;
        }

        public static final Unit eLbhX59K(OhhnIqrf ohhnIqrf, H5Event h5Event, String str, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, Activity activity, Function4 function4, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) throws JSONException {
            UpiProfileDetail upiProfileDetail;
            UpiLrnDetails upiLrnDetails;
            String accRefId;
            UpiProfileDetail upiProfileDetail2;
            UpiLrnDetails upiLrnDetails2;
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!it2.eszJ2B0a()) {
                OhhnIqrf.wZvYQ(ohhnIqrf, h5Event, "AccRef Id Not Found", "UPL-AIDNF", null, null, false, null, 120, null);
            } else if (net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a, "TPAP_UPI", (String) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K(), null, false, 12, null).getSuccess()) {
                String unused = ohhnIqrf.njNibPNp;
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                if (upiRespDetails != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null && (upiLrnDetails = upiProfileDetail.getUpiLrnDetails()) != null) {
                    if (str == null) {
                        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                        accRefId = (upiRespDetails2 == null || (upiProfileDetail2 = upiRespDetails2.getUpiProfileDetail()) == null || (upiLrnDetails2 = upiProfileDetail2.getUpiLrnDetails()) == null) ? null : upiLrnDetails2.getAccRefId();
                    } else {
                        accRefId = str;
                    }
                    ohhnIqrf.z3luKc(h5Event, activity, accRefId, upiLrnDetails, function4);
                }
            } else {
                OhhnIqrf.wZvYQ(ohhnIqrf, h5Event, "User's device is not binded", "UPL-DB", null, null, false, null, 120, null);
            }
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(final net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            String accRefId;
            UpiProfileDetail upiProfileDetail;
            UpiLrnDetails upiLrnDetails;
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
                if (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (upiLrnDetails = upiProfileDetail.getUpiLrnDetails()) == null || (accRefId = upiLrnDetails.getAccRefId()) == null) {
                    accRefId = "";
                }
                final OhhnIqrf ohhnIqrf = OhhnIqrf.this;
                final H5Event h5Event = this.aXYSYCVY;
                final String str = this.eLbhX59K;
                final Activity activity = this.zDWsfFRp;
                final Function4 function4 = this.ivfTYNl;
                gU39Hcg.aXYSYCVY(accRefId, new Function1() { // from class: net.one97.paytm.phoenix.plugin.MCUSO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OhhnIqrf.AAnYcst.eLbhX59K(ohhnIqrf, h5Event, str, sFMiYa, activity, function4, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                    }
                });
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) throws JSONException {
            OhhnIqrf.wZvYQ(OhhnIqrf.this, this.aXYSYCVY, null, null, n1vNRFSd, null, false, null, 118, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Activity eLbhX59K;
        public final /* synthetic */ UpiLrnDetails zDWsfFRp;

        public LNd998w(H5Event h5Event, Activity activity, UpiLrnDetails upiLrnDetails) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = activity;
            this.zDWsfFRp = upiLrnDetails;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa response) throws JSONException {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof UpiPluginDeregisterUpiLiteResponse) {
                UpiPluginDeregisterUpiLiteResponse upiPluginDeregisterUpiLiteResponse = (UpiPluginDeregisterUpiLiteResponse) response;
                if (Intrinsics.areEqual(upiPluginDeregisterUpiLiteResponse.getStatus(), net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
                    OhhnIqrf.this.d3penA(this.aXYSYCVY, this.eLbhX59K, upiPluginDeregisterUpiLiteResponse.getTxnId(), this.zDWsfFRp);
                    return;
                }
                OhhnIqrf ohhnIqrf = OhhnIqrf.this;
                H5Event h5Event = this.aXYSYCVY;
                String respCode = upiPluginDeregisterUpiLiteResponse.getRespCode();
                String respMessage = upiPluginDeregisterUpiLiteResponse.getRespMessage();
                String status = upiPluginDeregisterUpiLiteResponse.getStatus();
                Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
                ohhnIqrf.akPTh9t(h5Event, false, respCode, respMessage, status);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws JSONException {
            Intrinsics.checkNotNullParameter(error, "error");
            List listSplit$default = StringsKt.split$default((CharSequence) net.one97.paytm.moneytransfer.base.helper.UhFXwfhx.pOWyalWZ.q1ORKN().verQq(), new String[]{","}, false, 0, 6, (Object) null);
            NetworkResponse networkResponse = error.networkResponse;
            int i10 = networkResponse != null ? networkResponse.statusCode : -11;
            if ((i10 == -1 && error.isRequestSent()) || listSplit$default.contains(String.valueOf(i10))) {
                OhhnIqrf.this.akPTh9t(this.aXYSYCVY, false, String.valueOf(i10), this.eLbhX59K.getString(R.string.upi_lite_deregister_pending), net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue());
            } else {
                OhhnIqrf.this.akPTh9t(this.aXYSYCVY, false, String.valueOf(i10), this.eLbhX59K.getString(R.string.upi_lite_deregister_failure), net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JSONObject eszJ2B0a(Map map) {
            if (map != null) {
                try {
                    if (map.isEmpty()) {
                        map = null;
                    }
                    if (map != null) {
                        return new JSONObject(new Gson().toJson(map));
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function4 {
        public N1vNRFSd(Object obj) {
            super(4, obj, OhhnIqrf.class, "getARQCAndDisableLite", "getARQCAndDisableLite(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/profile/UpiLrnDetails;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((H5Event) obj, (Activity) obj2, (String) obj3, (UpiLrnDetails) obj4);
            return Unit.INSTANCE;
        }

        public final void invoke(H5Event p10, Activity p11, String str, UpiLrnDetails p12) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            Intrinsics.checkNotNullParameter(p12, "p3");
            ((OhhnIqrf) this.receiver).aNB31q(p10, p11, str, p12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements p270ip.MY3jR.InterfaceC1457MY3jR {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ Activity eLbhX59K;
        public final /* synthetic */ UpiLrnDetails zDWsfFRp;

        public RFQ3AA8(H5Event h5Event, Activity activity, UpiLrnDetails upiLrnDetails) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = activity;
            this.zDWsfFRp = upiLrnDetails;
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) throws JSONException {
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                OhhnIqrf.this.yiLiUsMh(this.aXYSYCVY, this.eLbhX59K, (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa, this.zDWsfFRp);
            }
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) throws JSONException {
            int i10;
            if ((n1vNRFSd != null ? n1vNRFSd.networkResponse : null) != null) {
                i10 = n1vNRFSd.networkResponse.statusCode;
            } else {
                String unused = OhhnIqrf.this.njNibPNp;
                i10 = -11;
            }
            OhhnIqrf.this.akPTh9t(this.aXYSYCVY, false, String.valueOf(i10), this.eLbhX59K.getString(R.string.upi_lite_deregister_pending), net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class W7Cnq5 extends FunctionReferenceImpl implements Function4 {
        public W7Cnq5(Object obj) {
            super(4, obj, OhhnIqrf.class, "getARQCAndDisableLite", "getARQCAndDisableLite(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/profile/UpiLrnDetails;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((H5Event) obj, (Activity) obj2, (String) obj3, (UpiLrnDetails) obj4);
            return Unit.INSTANCE;
        }

        public final void invoke(H5Event p10, Activity p11, String str, UpiLrnDetails p12) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            Intrinsics.checkNotNullParameter(p12, "p3");
            ((OhhnIqrf) this.receiver).aNB31q(p10, p11, str, p12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function4 {
        public XbU7b(Object obj) {
            super(4, obj, OhhnIqrf.class, "getUpiLiteBalance", "getUpiLiteBalance(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/profile/UpiLrnDetails;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws JSONException {
            invoke((H5Event) obj, (Activity) obj2, (String) obj3, (UpiLrnDetails) obj4);
            return Unit.INSTANCE;
        }

        public final void invoke(H5Event p10, Activity p11, String str, UpiLrnDetails p12) throws JSONException {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            Intrinsics.checkNotNullParameter(p12, "p3");
            ((OhhnIqrf) this.receiver).hOK23P5(p10, p11, str, p12);
        }
    }

    public OhhnIqrf() {
        super("paytmUpiLiteDeregister", "paytmUpiLiteGetBalance", "isBiometricAvailableAndReady", "isBiometricHardwarePresent", "deregisterBioAuth", "upiClVersion");
        this.njNibPNp = "UpiLitePluginBridge";
        this.vo5p9AUA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.plugin.VaiTyLF
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OhhnIqrf.c1pvtY();
            }
        });
    }

    public static final String c1pvtY() {
        return "DisableLite";
    }

    public static final Unit ceTXybVl(Function4 function4, H5Event h5Event, Activity activity, String str, UpiLrnDetails upiLrnDetails, OhhnIqrf ohhnIqrf, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) throws JSONException {
        if (z10) {
            function4.invoke(h5Event, activity, str, upiLrnDetails);
        } else {
            sgXstV(ohhnIqrf, h5Event, activity, upiLrnDetails, n1vNRFSd, false, null, function4, 32, null);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void dhljW(OhhnIqrf ohhnIqrf, H5Event h5Event, String str, String str2, String str3, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue();
        }
        ohhnIqrf.htsFy(h5Event, str, str2, str3);
    }

    public static final Unit egsKh(final UpiLrnDetails upiLrnDetails, final Function4 function4, final H5Event h5Event, final Activity activity, final String str, final OhhnIqrf ohhnIqrf, boolean z10) {
        if (z10) {
            function4.invoke(h5Event, activity, str, upiLrnDetails);
        } else {
            UpiPluginUPILiteInteractor.eszJ2B0a.iQJlO(upiLrnDetails, new Function2() { // from class: net.one97.paytm.phoenix.plugin.Ctz0A
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OhhnIqrf.ceTXybVl(function4, h5Event, activity, str, upiLrnDetails, ohhnIqrf, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.paytm.integrity.securitymonitor.DeviceIntegrityObserver] */
    public static final void fIz14cTt(Ref.ObjectRef objectRef, Activity activity) {
        objectRef.element = DeviceIntegrityObserver.INSTANCE.init((ComponentActivity) activity, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(activity));
    }

    public static final Unit gOqrBax(H5Event h5Event, OhhnIqrf ohhnIqrf, Activity activity, p023ak.MY3jR it2) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(it2, "it");
        JSONObject params = h5Event.getParams();
        if (params == null || (strOptString = params.optString(p524r4.HicDZW.KEY_ACC_REF_ID)) == null) {
            strOptString = "";
        }
        if (strOptString.length() > 0) {
            String str = ohhnIqrf.njNibPNp;
            ohhnIqrf.fk0tr(h5Event, activity, strOptString, new XbU7b(ohhnIqrf));
        } else {
            wZvYQ(ohhnIqrf, h5Event, "AccRef Id Not Found", "UPL-AIDNF", null, null, false, null, 120, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit jNLC3lHE(OhhnIqrf ohhnIqrf, H5Event h5Event, Activity activity, p023ak.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ohhnIqrf.fk0tr(h5Event, activity, null, new W7Cnq5(ohhnIqrf));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public static final Unit m7KrVcu(OhhnIqrf ohhnIqrf, H5Event h5Event, Activity activity, String str, UpiLrnDetails upiLrnDetails, String str2, String str3, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, Map map) throws JSONException {
        String lowerCase;
        if (str3 == null || str3.length() == 0) {
            ohhnIqrf.myMyVU(h5Event, activity, upiLrnDetails, n1vNRFSd, z10, map, new N1vNRFSd(ohhnIqrf));
        } else {
            Intrinsics.checkNotNull(str);
            String vpa = upiLrnDetails.getVpa();
            if (vpa != null) {
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                lowerCase = vpa.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            ohhnIqrf.f4bPf(h5Event, activity, str, str3, lowerCase, str2, upiLrnDetails);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void oqgjooY(OhhnIqrf ohhnIqrf, H5Event h5Event, boolean z10, String str, String str2, String str3, int i10, Object obj) throws JSONException {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            str3 = net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue();
        }
        ohhnIqrf.akPTh9t(h5Event, z10, str, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit sVizei(final Activity activity, final String str, final String str2, final UpiLrnDetails upiLrnDetails, Ref.ObjectRef objectRef, final OhhnIqrf ohhnIqrf, final H5Event h5Event, String str3) {
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
        PaytmActivity paytmActivity = (PaytmActivity) activity;
        Intrinsics.checkNotNull(str);
        String vpa = upiLrnDetails.getVpa();
        String str4 = vpa == null ? "" : vpa;
        String subTitle = upiLrnDetails.getSubTitle();
        String str5 = subTitle == null ? "" : subTitle;
        String vpa2 = upiLrnDetails.getVpa();
        upiPluginUPILiteInteractor.asrpyB(paytmActivity, str, str2, upiLrnDetails, str4, str5, vpa2 == null ? "" : vpa2, net.one97.paytm.pluginupi.common.utils.NUIvmoc.Pay.getType(), str3 == null ? "" : str3, CJRCommonNetworkCall.VerticalId.TPAP_UPI, "DisableLite", "DisableLite", (DeviceIntegrityObserver) objectRef.element, new Function4() { // from class: net.one97.paytm.phoenix.plugin.Wg91SLQ
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return OhhnIqrf.m7KrVcu(this.njNibPNp, h5Event, activity, str, upiLrnDetails, str2, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2, ((Boolean) obj3).booleanValue(), (Map) obj4);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void sgXstV(OhhnIqrf ohhnIqrf, H5Event h5Event, Activity activity, UpiLrnDetails upiLrnDetails, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, Map map, Function4 function4, int i10, Object obj) throws JSONException {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 32) != 0) {
            map = null;
        }
        ohhnIqrf.myMyVU(h5Event, activity, upiLrnDetails, n1vNRFSd, z11, map, function4);
    }

    public static /* synthetic */ void wZvYQ(OhhnIqrf ohhnIqrf, H5Event h5Event, String str, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str3, boolean z10, Map map, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            n1vNRFSd = null;
        }
        if ((i10 & 16) != 0) {
            str3 = net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue();
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        if ((i10 & 64) != 0) {
            map = null;
        }
        ohhnIqrf.kOOHmYh(h5Event, str, str2, n1vNRFSd, str3, z10, map);
    }

    public static final Unit ydGaB1bU(OhhnIqrf ohhnIqrf, H5Event h5Event, Activity activity, UpiLrnDetails upiLrnDetails, Function4 function4, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, Map map, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2) throws JSONException {
        if (z10) {
            ohhnIqrf.z3luKc(h5Event, activity, upiLrnDetails.getAccRefId(), upiLrnDetails, function4);
        } else {
            wZvYQ(ohhnIqrf, h5Event, null, null, n1vNRFSd, null, false, map, 54, null);
        }
        return Unit.INSTANCE;
    }

    public final void aNB31q(final H5Event h5Event, final Activity activity, String str, final UpiLrnDetails upiLrnDetails) {
        String subTitle;
        String vpa;
        String vpa2;
        final String strFIz14cTt = net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt();
        String strBYzRfh = UpiPluginUPILiteInteractor.eszJ2B0a.bYzRfh(str);
        if (strBYzRfh == null) {
            strBYzRfh = "0";
        }
        final String str2 = strBYzRfh;
        String accRefId = upiLrnDetails.getAccRefId();
        if (accRefId == null || accRefId.length() == 0 || (subTitle = upiLrnDetails.getSubTitle()) == null || subTitle.length() == 0 || (vpa = upiLrnDetails.getVpa()) == null || vpa.length() == 0 || (vpa2 = upiLrnDetails.getVpa()) == null || vpa2.length() == 0) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (activity instanceof PaytmActivity) {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.BcXKTU
                @Override // java.lang.Runnable
                public final void run() {
                    OhhnIqrf.fIz14cTt(objectRef, activity);
                }
            });
        }
        UpiPluginAuthHelper upiPluginAuthHelper = UpiPluginAuthHelper.eszJ2B0a;
        String accRefId2 = upiLrnDetails.getAccRefId();
        if (accRefId2 == null) {
            accRefId2 = "";
        }
        upiPluginAuthHelper.nyeBEo(accRefId2, new Function1() { // from class: net.one97.paytm.phoenix.plugin.AjKBk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OhhnIqrf.sVizei(activity, strFIz14cTt, str2, upiLrnDetails, objectRef, this, h5Event, (String) obj);
            }
        });
    }

    public final void akPTh9t(H5Event h5Event, boolean z10, String str, String str2, String str3) throws JSONException {
        h5Event.getBridgeName();
        h5Event.toString();
        if (z10) {
            addDataInResult("success", Boolean.TRUE);
            addDataInResult("status", str3);
            h5Event.getBridgeName();
            Objects.toString(getResultData());
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("status", str3);
        jSONObject.put("responseMessage", str2);
        jSONObject.put("responseCode", str);
        h5Event.getBridgeName();
        jSONObject.toString();
        sendError(h5Event, jSONObject);
    }

    public final void baBvqf(Activity activity, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, UpiLrnDetails upiLrnDetails) {
        net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR details;
        String arpc;
        String accRefId;
        Object mobileAppData = aAnYcst.getMobileAppData();
        net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u cWlPQz9u = mobileAppData instanceof net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u ? (net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u) mobileAppData : null;
        if (cWlPQz9u == null || (details = cWlPQz9u.getDetails()) == null || (arpc = details.getArpc()) == null || (accRefId = upiLrnDetails.getAccRefId()) == null) {
            return;
        }
        String str = accRefId.length() > 0 ? accRefId : null;
        if (str != null) {
            UpiPluginUPILiteInteractor.eszJ2B0a.rJZoEBN(activity, str, arpc);
        }
    }

    public final void d3penA(H5Event h5Event, Activity activity, String str, UpiLrnDetails upiLrnDetails) {
        Rn.MY3jR.eLbhX59K(activity).zDWsfFRp(new RFQ3AA8(h5Event, activity, upiLrnDetails), str, this.njNibPNp, rrOpSI(), Boolean.FALSE, true, false, false, 0, false, true);
    }

    public final void f4bPf(H5Event h5Event, Activity activity, String str, String str2, String str3, String str4, UpiLrnDetails upiLrnDetails) {
        Vj.MY3jR.oZ7qYn(activity).uYRSwDm(new LNd998w(h5Event, activity, upiLrnDetails), str, str3, str4, upiLrnDetails.getLrn(), str2, this.njNibPNp, rrOpSI());
    }

    public final void fk0tr(H5Event h5Event, Activity activity, String str, Function4 function4) {
        net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.zDWsfFRp(activity, new AAnYcst(h5Event, str, activity, function4));
    }

    public final void hOK23P5(H5Event h5Event, Activity activity, String str, UpiLrnDetails upiLrnDetails) throws JSONException {
        String strBYzRfh = UpiPluginUPILiteInteractor.eszJ2B0a.bYzRfh(str);
        if (strBYzRfh == null || strBYzRfh.length() == 0) {
            wZvYQ(this, h5Event, "Balance Not Found", "UPL-BNF", null, null, false, null, 120, null);
            return;
        }
        addDataInResult("success", Boolean.TRUE);
        addDataInResult(SFConstants.UPI_LITE_BALANCE, strBYzRfh);
        h5Event.getBridgeName();
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        final Activity activity = event.getActivity();
        if (activity == null) {
            return true;
        }
        String bridgeName = event.getBridgeName();
        if (bridgeName == null) {
            return false;
        }
        switch (bridgeName) {
            case "paytmUpiLiteDeregister":
                Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, activity, null, new Function1() { // from class: net.one97.paytm.phoenix.plugin.CPitRVD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OhhnIqrf.jNLC3lHE(this.njNibPNp, event, activity, (p023ak.MY3jR) obj);
                    }
                }, 2, null);
                return true;
            case "isBiometricHardwarePresent":
                boolean zUYRSwDm = net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.uYRSwDm(activity);
                String.valueOf(zUYRSwDm);
                if (zUYRSwDm) {
                    dhljW(this, event, null, null, null, 14, null);
                    return true;
                }
                wZvYQ(this, event, "Biometric hardware not present", null, null, null, false, null, 124, null);
                return true;
            case "upiClVersion":
                String strUTIfLNK0 = p539rk.W7Cnq5.uTIfLNK0();
                if (strUTIfLNK0 == null || strUTIfLNK0.length() == 0) {
                    wZvYQ(this, event, "CL Version not found", null, null, null, false, null, 124, null);
                    return true;
                }
                addDataInResult("success", Boolean.TRUE);
                addDataInResult("clVersion", strUTIfLNK0);
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
                return true;
            case "paytmUpiLiteGetBalance":
                Wn.VVpVRy.eLbhX59K(Wn.VVpVRy.eszJ2B0a, activity, null, new Function1() { // from class: net.one97.paytm.phoenix.plugin.ROakya
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OhhnIqrf.gOqrBax(event, this, activity, (p023ak.MY3jR) obj);
                    }
                }, 2, null);
                return true;
            case "isBiometricAvailableAndReady":
                net.one97.paytm.pluginupi.common.utils.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a;
                boolean zZPJpxWz = mY3jR.zPJpxWz(activity);
                String.valueOf(zZPJpxWz);
                if (!zZPJpxWz) {
                    wZvYQ(this, event, "Biometric not available or not ready", null, null, null, false, null, 124, null);
                    return true;
                }
                if (mY3jR.uTIfLNK0()) {
                    addDataInResult("biometricType", "GENERIC");
                }
                dhljW(this, event, null, null, null, 14, null);
                return true;
            case "deregisterBioAuth":
                JSONObject params = event.getParams();
                String strOptString = params != null ? params.optString(SDKConstants.PG_BIO_AUTH_REF) : null;
                if (strOptString == null || strOptString.length() == 0) {
                    wZvYQ(this, event, "bioAuthRef is missing", null, null, null, false, null, 124, null);
                    return true;
                }
                p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(activity, null);
                if (w7Cnq5RJCQt16 == null) {
                    wZvYQ(this, event, "Npci CL service is null", null, null, null, false, null, 124, null);
                    return true;
                }
                if (w7Cnq5RJCQt16.rjljd6i(strOptString).booleanValue()) {
                    dhljW(this, event, null, null, null, 14, null);
                    return true;
                }
                wZvYQ(this, event, "Deregister Bio Auth failed", null, null, null, false, null, 124, null);
                return true;
            default:
                return false;
        }
    }

    public final void htsFy(H5Event h5Event, String str, String str2, String str3) throws JSONException {
        addDataInResult("success", Boolean.TRUE);
        addDataInResult("status", str3);
        if (str != null) {
            addDataInResult("responseCode", str);
        }
        if (str2 != null) {
            addDataInResult("responseMessage", str2);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v0, types: [net.one97.paytm.phoenix.core.AAnYcst, net.one97.paytm.phoenix.plugin.OhhnIqrf] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.String] */
    public final void kOOHmYh(H5Event h5Event, String str, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str3, boolean z10, Map map) throws JSONException {
        NetworkResponse networkResponse;
        ?? jSONObject = new JSONObject();
        if (str == null) {
            str = n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null;
            if (str == null) {
                str = n1vNRFSd != null ? n1vNRFSd.getMessage() : null;
                if (str == null) {
                    str = "Something went wrong";
                }
            }
        }
        if (str2 == 0) {
            str2 = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : 0;
            if (str2 == 0) {
                str2 = n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()) : 0;
                if (str2 == 0) {
                    str2 = (n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null) ? 0 : Integer.valueOf(networkResponse.statusCode).toString();
                    if (str2 == 0) {
                        str2 = "UPL-DEF";
                    }
                }
            }
        }
        jSONObject.put("success", false);
        jSONObject.put("errorMessage", str);
        jSONObject.put("errorCode", str2);
        jSONObject.put("status", str3);
        jSONObject.put("suppressError", z10);
        JSONObject jSONObjectEszJ2B0a = gmzPK.eszJ2B0a(map);
        if (jSONObjectEszJ2B0a != null) {
            jSONObject.put("additionalMetadata", jSONObjectEszJ2B0a);
        }
        h5Event.getBridgeName();
        jSONObject.toString();
        sendError(h5Event, jSONObject);
    }

    public final void myMyVU(final H5Event h5Event, final Activity activity, final UpiLrnDetails upiLrnDetails, final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, final Map map, final Function4 function4) throws JSONException {
        String vpa;
        String vpa2;
        if (!StringsKt.equals(net.one97.paytm.pluginupi.lite.XVd5q.AAnYcst.eszJ2B0a.uYRSwDm(), n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, true)) {
            wZvYQ(this, h5Event, null, null, n1vNRFSd, null, z10, map, 22, null);
            return;
        }
        String accRefId = upiLrnDetails.getAccRefId();
        if (accRefId == null || accRefId.length() == 0 || (vpa = upiLrnDetails.getVpa()) == null || vpa.length() == 0 || (vpa2 = upiLrnDetails.getVpa()) == null || vpa2.length() == 0) {
            wZvYQ(this, h5Event, null, null, n1vNRFSd, null, false, map, 54, null);
            return;
        }
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
        String accRefId2 = upiLrnDetails.getAccRefId();
        String str = accRefId2 == null ? "" : accRefId2;
        String lrn = upiLrnDetails.getLrn();
        upiPluginUPILiteInteractor.xaBTL6e(activity, str, lrn == null ? "" : lrn, upiLrnDetails.getVpa(), new Function2() { // from class: net.one97.paytm.phoenix.plugin.FjjWA4N
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return OhhnIqrf.ydGaB1bU(this.njNibPNp, h5Event, activity, upiLrnDetails, function4, n1vNRFSd, map, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            }
        });
    }

    public final void pXVfQS() {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        gU39Hcg.uTIfLNK0();
        gU39Hcg.eLbhX59K(new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, "upi_lite", null, 46, null));
    }

    public final String rrOpSI() {
        return (String) this.vo5p9AUA.getValue();
    }

    public final void yiLiUsMh(H5Event event, Activity context, net.one97.paytm.pluginupi.common.model.AAnYcst upiResponse, UpiLrnDetails lrnDetails) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(upiResponse, "upiResponse");
        Intrinsics.checkNotNullParameter(lrnDetails, "lrnDetails");
        if (!(upiResponse.getMobileAppData() instanceof net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u)) {
            akPTh9t(event, false, upiResponse.getResponse(), upiResponse.getMessage(), net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue());
            return;
        }
        Object mobileAppData = upiResponse.getMobileAppData();
        Intrinsics.checkNotNull(mobileAppData, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.transaction.UpiPluginTransactionStatusModel");
        net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u cWlPQz9u = (net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u) mobileAppData;
        if (cWlPQz9u.getDetails() == null) {
            akPTh9t(event, false, upiResponse.getResponse(), upiResponse.getMessage(), net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue());
            return;
        }
        net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR details = cWlPQz9u.getDetails();
        String status = details != null ? details.getStatus() : null;
        net.one97.paytm.upi.transaction.common.models.VVpVRy vVpVRy = net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS;
        if (StringsKt.equals(vVpVRy.getValue(), status, true)) {
            baBvqf(context, upiResponse, lrnDetails);
            UpiPluginUPILiteInteractor.eszJ2B0a.jcL6PiUV(context, lrnDetails.getAccRefId());
            pXVfQS();
            oqgjooY(this, event, true, null, null, vVpVRy.getValue(), 12, null);
            return;
        }
        net.one97.paytm.upi.transaction.common.models.VVpVRy vVpVRy2 = net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING;
        if (!StringsKt.equals(vVpVRy2.getValue(), status, true)) {
            akPTh9t(event, false, upiResponse.getResponse(), upiResponse.getMessage(), net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue());
        } else {
            pXVfQS();
            akPTh9t(event, false, upiResponse.getResponse(), upiResponse.getMessage(), vVpVRy2.getValue());
        }
    }

    public final void z3luKc(final H5Event h5Event, final Activity activity, final String str, final UpiLrnDetails upiLrnDetails, final Function4 function4) {
        UpiPluginUPILiteInteractor.eszJ2B0a.hdY4U1I(str, new Function1() { // from class: net.one97.paytm.phoenix.plugin.ZIAa4n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OhhnIqrf.egsKh(upiLrnDetails, function4, h5Event, activity, str, this, ((Boolean) obj).booleanValue());
            }
        });
    }
}
