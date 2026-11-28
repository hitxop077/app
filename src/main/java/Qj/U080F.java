package Qj;

import Ij.UpiAvailabilityRespDetails;
import Ij.UpiMultiPspAvailabilityModel;
import Kj.UpiLiteAutoPayModel;
import Mj.UpiMultiPspProfileResponse;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.model.UpiPluginTokenPollingDetails;
import net.one97.paytm.pluginupi.common.model.UpiPluginTokenPollingModel;
import net.one97.paytm.pluginupi.common.model.UpiTokenV2;
import net.one97.paytm.pluginupi.common.model.UpiTokenV2Model;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class U080F {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public static volatile U080F zPJpxWz;
    public long aXYSYCVY;
    public long dUI84;
    public int eLbhX59K;
    public final Context eszJ2B0a;
    public boolean ivfTYNl;
    public long osx7Pl0E;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.JQAVH zDWsfFRp;

        public AAnYcst(String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = jqavh;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void aXYSYCVY(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR mY3jR) {
            if (!(sFMiYa instanceof UpiTokenV2Model)) {
                p746yj.GMtmhHQ gMtmhHQ = p746yj.GMtmhHQ.eszJ2B0a;
                Context context = U080F.this.eszJ2B0a;
                String strEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.eszJ2B0a();
                String str = this.aXYSYCVY;
                p746yj.ZKBAd zKBAd = p746yj.ZKBAd.UPI_POLLING_TYPE_MISMATCH_ERROR;
                gMtmhHQ.eszJ2B0a(context, "upi_get_token", strEszJ2B0a, str, "Failure", zKBAd.getErrorCode(), zKBAd.getErrorMessage(), String.valueOf(mY3jR != null ? mY3jR.eszJ2B0a() : null), U080F.this.egsKh(), this.eLbhX59K);
                return;
            }
            UpiTokenV2Model upiTokenV2Model = (UpiTokenV2Model) sFMiYa;
            p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(U080F.this.eszJ2B0a, "upi_get_token", net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.eszJ2B0a(), this.aXYSYCVY, "Success", upiTokenV2Model.getRespCode(), upiTokenV2Model.getRespMessage(), String.valueOf(mY3jR != null ? mY3jR.eszJ2B0a() : null), U080F.this.egsKh(), this.eLbhX59K);
            U080F u080f = U080F.this;
            net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.zDWsfFRp;
            UpiTokenV2 upiTokenV2 = upiTokenV2Model.getUpiTokenV2();
            String xmlNpciResponse = upiTokenV2 != null ? upiTokenV2.getXmlNpciResponse() : null;
            UpiTokenV2 upiTokenV3 = upiTokenV2Model.getUpiTokenV2();
            u080f.rtsRj(jqavh, xmlNpciResponse, upiTokenV3 != null ? upiTokenV3.getNpciToken() : null);
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR mY3jR) {
            if (n1vNRFSd != null) {
                n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.aXYSYCVY());
            }
            p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(U080F.this.eszJ2B0a, "upi_get_token", net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.eszJ2B0a(), this.aXYSYCVY, "Failure", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null, String.valueOf(mY3jR != null ? mY3jR.eszJ2B0a() : null), U080F.this.egsKh(), this.eLbhX59K);
            if ((n1vNRFSd != null ? n1vNRFSd.networkResponse : null) != null && net.one97.paytm.pluginupi.common.network.Lx1jI.uYRSwDm(String.valueOf(n1vNRFSd.networkResponse.statusCode))) {
                n1vNRFSd.setmErrorCode("401");
            }
            net.one97.paytm.pluginupi.common.repository.JQAVH jqavh = this.zDWsfFRp;
            if (jqavh != null) {
                jqavh.onError(n1vNRFSd);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F eszJ2B0a(Context context) {
            U080F u080f;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            U080F u080f2 = U080F.zPJpxWz;
            if (u080f2 != null) {
                return u080f2;
            }
            synchronized (this) {
                u080f = U080F.zPJpxWz;
                if (u080f == null) {
                    Intrinsics.checkNotNull(applicationContext);
                    u080f = new U080F(applicationContext, null);
                    U080F.zPJpxWz = u080f;
                }
            }
            return u080f;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ U080F(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void bsO5Vo(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, IJRPaytmDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof UpiPluginListKeysResponse) {
            UpiPluginListKeysResponse upiPluginListKeysResponse = (UpiPluginListKeysResponse) response;
            if (StringsKt.equals("0", upiPluginListKeysResponse.getRespCode(), true) && StringsKt.equals("success", upiPluginListKeysResponse.getStatus(), true)) {
                jqavh.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) response);
                return;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(upiPluginListKeysResponse.getRespMessage());
            n1vNRFSd.setmErrorCode(upiPluginListKeysResponse.getRespCode());
            jqavh.onError(n1vNRFSd);
        }
    }

    public static final void d3penA(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        jqavh.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public static final void eImdmIyv(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof UpiLiteAutoPayModel)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Cannot get lite auto pay details");
            n1vNRFSd.setUrl(UpiGTMLoader.pv6OM().c1pvtY());
            jqavh.onError(n1vNRFSd);
            return;
        }
        UpiLiteAutoPayModel upiLiteAutoPayModel = (UpiLiteAutoPayModel) iJRPaytmDataModel;
        if (upiLiteAutoPayModel.getStatus() != null && upiLiteAutoPayModel.getRespCode() != null && StringsKt.equals(upiLiteAutoPayModel.getStatus(), "SUCCESS", true) && StringsKt.equals("0", upiLiteAutoPayModel.getRespCode(), true)) {
            iJRPaytmDataModel.toString();
            jqavh.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd2.setAlertMessage(upiLiteAutoPayModel.getRespMessage());
        n1vNRFSd2.setmErrorCode(upiLiteAutoPayModel.getRespCode());
        n1vNRFSd2.setUrl(UpiGTMLoader.pv6OM().c1pvtY());
        jqavh.onError(n1vNRFSd2);
    }

    public static final void f4bPf(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, VolleyError volleyError) {
        jqavh.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
    }

    public static final void jNLC3lHE(U080F u080f, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof UpiTokenV2Model) {
            u080f.aNB31q((UpiTokenV2Model) iJRPaytmDataModel, jqavh, str, str2);
        } else {
            u080f.htsFy(jqavh);
        }
    }

    public static final void jdF33N(U080F u080f, String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str3, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(volleyError, "volleyError");
        if (UpiGTMLoader.pv6OM().leZeY()) {
            net.one97.paytm.pluginupi.common.utils.RNKsLmd rNKsLmd = net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a;
            if (rNKsLmd.qLLw0g(volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd ? (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError : null)) {
                u080f.yiLiUsMh(rNKsLmd.dUI84(), str, str2, jqavh, str3);
                return;
            }
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        int i10 = volleyError.networkResponse.statusCode;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        n1vNRFSd.setmErrorCode(sb2.toString());
        if (jqavh != null) {
            jqavh.onError(n1vNRFSd);
        }
    }

    public static final void mK94T(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, VolleyError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        int i10 = error.networkResponse.statusCode;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        n1vNRFSd.setmErrorCode(sb2.toString());
        jqavh.onError(n1vNRFSd);
    }

    public static final void rrOpSI(U080F u080f, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, UpiPluginTokenPollingModel upiPluginTokenPollingModel, String str) {
        if (u080f.eTQUrp() > 0) {
            u080f.bzHsCEa(jqavh, upiPluginTokenPollingModel.getSeqNo(), str);
        } else {
            u080f.htsFy(jqavh);
        }
    }

    public static final void sMxPLer(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, VolleyError volleyError) {
        if (volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) {
            jqavh.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
        } else {
            jqavh.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        }
    }

    public static final void sVizei(U080F u080f, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2) {
        u080f.bzHsCEa(jqavh, str, str2);
    }

    public static final void sgXstV(U080F u080f, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        u080f.ivfTYNl = false;
        if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof UpiMultiPspProfileResponse)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Cannot get Upi Profile");
            n1vNRFSd.setUrl(UpiGTMLoader.pv6OM().fxjjp3L());
            jqavh.onError(n1vNRFSd);
            return;
        }
        net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
        Context applicationContext = u080f.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) iJRPaytmDataModel;
        aAnYcstAXYSYCVY.wtGiK9b("upi_plugin_profile_info_raw", upiMultiPspProfileResponse.getRawResponse(), true);
        if (upiMultiPspProfileResponse.getStatus() != null && upiMultiPspProfileResponse.getRespCode() != null && StringsKt.equals(upiMultiPspProfileResponse.getStatus(), "SUCCESS", true) && StringsKt.equals("0", upiMultiPspProfileResponse.getRespCode(), true)) {
            jqavh.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd2.setAlertMessage(upiMultiPspProfileResponse.getRespMessage());
        n1vNRFSd2.setmErrorCode(upiMultiPspProfileResponse.getRespCode());
        n1vNRFSd2.setUrl(UpiGTMLoader.pv6OM().fxjjp3L());
        jqavh.onError(n1vNRFSd2);
    }

    public static final void wtGiK9b(U080F u080f, String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        try {
            u080f.hOK23P5(iJRPaytmDataModel, str, str2, jqavh);
        } catch (Exception e10) {
            u080f.htsFy(jqavh);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
    }

    public static final void ydGaB1bU(U080F u080f, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, VolleyError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        u080f.ivfTYNl = false;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        int i10 = error.networkResponse.statusCode;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        n1vNRFSd.setmErrorCode(sb2.toString());
        jqavh.onError(n1vNRFSd);
    }

    public final void aNB31q(UpiTokenV2Model upiTokenV2Model, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2) {
        if (upiTokenV2Model != null) {
            try {
                if (StringsKt.equals("PENDING", upiTokenV2Model.getStatus(), true) && StringsKt.equals("106", upiTokenV2Model.getRespCode(), true)) {
                    fIz14cTt(jqavh, str, str2);
                    return;
                }
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                p746yj.Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "upi_onb_v1", "get_token_response_failure", "app_parse_error", "vmn=" + this.zDWsfFRp, "", "/upi_onb_device_binding_process", "paytm");
                dhljW(jqavh, this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_some_went_wrong), "");
                return;
            }
        }
        if (upiTokenV2Model != null && StringsKt.equals("SUCCESS", upiTokenV2Model.getStatus(), true) && StringsKt.equals("0", upiTokenV2Model.getRespCode(), true)) {
            UpiTokenV2 upiTokenV2 = upiTokenV2Model.getUpiTokenV2();
            String xmlNpciResponse = upiTokenV2 != null ? upiTokenV2.getXmlNpciResponse() : null;
            UpiTokenV2 upiTokenV3 = upiTokenV2Model.getUpiTokenV2();
            rtsRj(jqavh, xmlNpciResponse, upiTokenV3 != null ? upiTokenV3.getNpciToken() : null);
            return;
        }
        if (upiTokenV2Model == null) {
            p746yj.Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "upi_onb_v1", "get_token_response_failure", "", "vmn=" + this.zDWsfFRp, "", "/upi_onb_device_binding_process", "paytm");
            htsFy(jqavh);
            return;
        }
        p746yj.Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "upi_onb_v1", "get_token_response_failure", upiTokenV2Model.getRespCode(), "vmn=" + this.zDWsfFRp, "", "/upi_onb_device_binding_process", "paytm");
        dhljW(jqavh, upiTokenV2Model.getRespMessage(), upiTokenV2Model.getRespCode());
    }

    public final void akPTh9t(UpiPluginTokenPollingModel response, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (StringsKt.equals(response.getStatus(), "PENDING", true)) {
            m7KrVcu(response, jqavh, str);
        } else {
            dhljW(jqavh, response.getResponseMessage(), response.getResponseCode());
        }
    }

    public final void baBvqf() {
        p746yj.Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "upi_onb_v1", "get_token_response_success", "", "vmn=" + this.zDWsfFRp, "", "/upi_onb_device_binding_process", "paytm");
    }

    public final void bzHsCEa(final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, final String str, final String str2) {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            pXVfQS(jqavh);
            return;
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, z3luKc(), new UpiTokenV2Model(null, null, 3, null), fk0tr(str), gA0EO(str2), null, new Response.Listener() { // from class: Qj.RFQ3AA8
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                U080F.jNLC3lHE(this.njNibPNp, jqavh, str, str2, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                U080F.kOOHmYh(jqavh, volleyError);
            }
        }, ""), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
    }

    public final void c1pvtY(final net.one97.paytm.pluginupi.common.repository.JQAVH callback, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        String strD3penA = p497q7.LNd998w.d3penA(this.eszJ2B0a);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put("channel-token", strD3penA);
        map.put("Content-Type", "application/json");
        map.put(p497q7.SFMiYa.KEY_DEVICE_ID, net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(this.eszJ2B0a));
        String strZPJpxWz = net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a.zPJpxWz();
        Intrinsics.checkNotNull(strZPJpxWz, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", strZPJpxWz);
        String strC1pvtY = UpiGTMLoader.pv6OM().c1pvtY();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        Intrinsics.checkNotNull(strC1pvtY);
        UpiLiteAutoPayModel upiLiteAutoPayModel = new UpiLiteAutoPayModel(null, null, null, null, 15, null);
        Map mapEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.U080F.eszJ2B0a(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapEszJ2B0a, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strC1pvtY, upiLiteAutoPayModel, (HashMap) mapEszJ2B0a, map, net.one97.paytm.pluginupi.common.network.LNd998w.U080F.aXYSYCVY(str), new Response.Listener() { // from class: Qj.VVpVRy
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                U080F.eImdmIyv(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.SFMiYa
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                U080F.mK94T(callback, volleyError);
            }
        }, str2), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void ceTXybVl(final net.one97.paytm.pluginupi.common.repository.JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strEImdmIyv = UpiGTMLoader.pv6OM().eImdmIyv();
        net.one97.paytm.pluginupi.common.network.Lx1jI lx1jI = net.one97.paytm.pluginupi.common.network.Lx1jI.eszJ2B0a;
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strEImdmIyv);
        String str3 = lx1jI.eszJ2B0a(context, strEImdmIyv) + "&requestId=" + lx1jI.q1ORKN();
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel = new UpiMultiPspAvailabilityModel("", "", "", new UpiAvailabilityRespDetails(false, false, false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, null, null, 4032, null));
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, str3, upiMultiPspAvailabilityModel, null, (HashMap) mapOZ7qYn, "", new Response.Listener() { // from class: Qj.HicDZW
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                U080F.d3penA(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.JQAVH
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                U080F.f4bPf(callback, volleyError);
            }
        }, str), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void dhljW(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eszJ2B0a, "Token Failed " + (TextUtils.isEmpty(str2) ? str : str2), "", "CL_Register");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.aXYSYCVY());
        if (str == null) {
            str = this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        n1vNRFSd.setAlertMessage(str);
        if (str2 == null) {
            str2 = "";
        }
        n1vNRFSd.setmErrorCode(str2);
        if (jqavh != null) {
            jqavh.onError(n1vNRFSd);
        }
    }

    public final int eTQUrp() {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = i10 - 1;
        return i10;
    }

    public final String egsKh() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.dUI84 = jCurrentTimeMillis;
        return String.valueOf(jCurrentTimeMillis - this.osx7Pl0E);
    }

    public final void fIz14cTt(final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, final String str, final String str2) {
        if (eTQUrp() > 0) {
            oyaOvpOs().postDelayed(new Runnable() { // from class: Qj.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    U080F.sVizei(this.njNibPNp, jqavh, str, str2);
                }
            }, this.aXYSYCVY);
        } else {
            htsFy(jqavh);
        }
    }

    public final HashMap fk0tr(String str) {
        HashMap map = new HashMap();
        map.put("requestId", str);
        map.put("mobile", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(this.eszJ2B0a));
        return map;
    }

    public final HashMap gA0EO(String str) {
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap map = (HashMap) mapOZ7qYn;
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(map, str);
        return map;
    }

    public final boolean gOqrBax(UpiPluginTokenPollingModel upiPluginTokenPollingModel) {
        UpiPluginTokenPollingDetails upiPluginTokenPollingDetails = upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails();
        return (upiPluginTokenPollingDetails != null ? upiPluginTokenPollingDetails.getPollingTime() : null) == null || upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails().getMaxRetries() == null || upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails().getInitialDelay() == null;
    }

    public final void hOK23P5(IJRPaytmDataModel iJRPaytmDataModel, String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
        List<Integer> list;
        if (!(iJRPaytmDataModel instanceof UpiPluginTokenPollingModel)) {
            htsFy(jqavh);
            return;
        }
        if (!UpiGTMLoader.pv6OM().leZeY()) {
            akPTh9t((UpiPluginTokenPollingModel) iJRPaytmDataModel, jqavh, str);
            return;
        }
        UpiPluginTokenPollingModel upiPluginTokenPollingModel = (UpiPluginTokenPollingModel) iJRPaytmDataModel;
        UpiPluginTokenPollingDetails upiPluginTokenPollingDetails = upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails();
        List<Integer> pollIntervalList = upiPluginTokenPollingDetails != null ? upiPluginTokenPollingDetails.getPollIntervalList() : null;
        if (Intrinsics.areEqual(upiPluginTokenPollingModel.getStatus(), "FAILURE") || (((list = pollIntervalList) == null || list.isEmpty()) && !gOqrBax(upiPluginTokenPollingModel))) {
            akPTh9t(upiPluginTokenPollingModel, jqavh, str);
        } else {
            wZvYQ(upiPluginTokenPollingModel, str, str2, jqavh);
        }
    }

    public final void htsFy(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eszJ2B0a, "Token Failed", "", "CL_Register");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_some_went_wrong));
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.aXYSYCVY());
        n1vNRFSd.setmErrorCode("106");
        if (jqavh != null) {
            jqavh.onError(n1vNRFSd);
        }
    }

    public final void m7KrVcu(final UpiPluginTokenPollingModel upiPluginTokenPollingModel, final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, final String str) {
        try {
            if (!StringsKt.equals("PENDING", upiPluginTokenPollingModel.getStatus(), true) || !StringsKt.equals("106", upiPluginTokenPollingModel.getResponseCode(), true)) {
                if (StringsKt.equals("FAILURE", upiPluginTokenPollingModel.getStatus(), true)) {
                    dhljW(jqavh, upiPluginTokenPollingModel.getResponseCode(), upiPluginTokenPollingModel.getResponseMessage());
                    return;
                } else {
                    oqgjooY(jqavh, upiPluginTokenPollingModel.getResponseMessage(), upiPluginTokenPollingModel.getResponseCode(), net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.aXYSYCVY());
                    return;
                }
            }
            if (upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails() == null) {
                htsFy(jqavh);
                return;
            }
            this.aXYSYCVY = upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails().getPollingTimeMilliSec();
            this.eLbhX59K = upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails().getMaxRetriesInt();
            oyaOvpOs().postDelayed(new Runnable() { // from class: Qj.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    U080F.rrOpSI(this.njNibPNp, jqavh, upiPluginTokenPollingModel, str);
                }
            }, upiPluginTokenPollingModel.getUpiPluginTokenPollingDetails().getInitialDelayMilliSec());
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            p746yj.Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "upi_onb_v1", "get_token_response_failure", "app_parse_error", "vmn=" + this.zDWsfFRp, "", "/upi_onb_device_binding_process", "paytm");
            dhljW(jqavh, this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_some_went_wrong), "");
        }
    }

    public final void myMyVU(final net.one97.paytm.pluginupi.common.repository.JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.ivfTYNl) {
            return;
        }
        this.ivfTYNl = true;
        HashMap map = new HashMap();
        String strD3penA = p497q7.LNd998w.d3penA(this.eszJ2B0a);
        if (strD3penA == null) {
            strD3penA = "";
        }
        map.put("channel-token", strD3penA);
        map.put("Content-Type", "application/json");
        map.put(p497q7.SFMiYa.KEY_DEVICE_ID, net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(this.eszJ2B0a));
        String strZPJpxWz = net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a.zPJpxWz();
        Intrinsics.checkNotNull(strZPJpxWz, "null cannot be cast to non-null type kotlin.String");
        map.put("channel", strZPJpxWz);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.ivfTYNl(map);
        String strFxjjp3L = UpiGTMLoader.pv6OM().fxjjp3L();
        boolean zQLLw0g = UpiGTMLoader.pv6OM().qLLw0g();
        net.one97.paytm.pluginupi.common.network.Lx1jI lx1jI = net.one97.paytm.pluginupi.common.network.Lx1jI.eszJ2B0a;
        String str3 = "&fetchPreferences=true&fetchCreditCardAccounts=" + zQLLw0g + "&fetchLRNDetails=true&requestId=" + lx1jI.q1ORKN() + "&timestamp=" + System.currentTimeMillis() + "&fetchInternationalisationDetails=" + UpiGTMLoader.pv6OM().q1ORKN() + "&cmIdInfoRequired=true&fetchUPICreditLineAccounts=true";
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strFxjjp3L);
        String strEszJ2B0a = lx1jI.eszJ2B0a(context, strFxjjp3L);
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.ZTkvew3.aXYSYCVY(this.eszJ2B0a, ((Object) strEszJ2B0a) + "&seq-no=" + lx1jI.q1ORKN() + str3);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        Intrinsics.checkNotNull(strAXYSYCVY);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strAXYSYCVY, new UpiMultiPspProfileResponse(null, null, 3, null), null, map, "", new Response.Listener() { // from class: Qj.W7Cnq5
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                U080F.sgXstV(this.njNibPNp, callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.GU39Hcg
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                U080F.ydGaB1bU(this.njNibPNp, callback, volleyError);
            }
        }, str), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void n84TFkA9(final net.one97.paytm.pluginupi.common.repository.JQAVH callback, String str, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            pXVfQS(callback);
            return;
        }
        if (!net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.oZ7qYn(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("You need to login!");
            n1vNRFSd.setmErrorCode("NOT_LOGGED_IN");
            callback.onError(n1vNRFSd);
            return;
        }
        JSONObject jSONObject = new JSONObject(net.one97.paytm.pluginupi.common.network.LNd998w.NUIvmoc.aXYSYCVY(this.eszJ2B0a));
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        String strEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.NUIvmoc.eszJ2B0a();
        UpiPluginListKeysResponse upiPluginListKeysResponse = new UpiPluginListKeysResponse(null, null, null, null, 15, null);
        Map mapAXYSYCVY = net.one97.paytm.pluginupi.common.network.LNd998w.NUIvmoc.aXYSYCVY(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapAXYSYCVY, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        Map mapRjljd6i = net.one97.paytm.pluginupi.common.network.LNd998w.rjljd6i(this.eszJ2B0a, str2);
        Intrinsics.checkNotNull(mapRjljd6i, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strEszJ2B0a, upiPluginListKeysResponse, (HashMap) mapAXYSYCVY, (HashMap) mapRjljd6i, jSONObject.toString(), new Response.Listener() { // from class: Qj.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                U080F.bsO5Vo(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.XbU7b
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                U080F.sMxPLer(callback, volleyError);
            }
        }, str), null, null, 0, UpiGTMLoader.pv6OM().o2Yc6s8(), false, false, null, null, 924, null);
    }

    public final void nyeBEo(String str, String str2, final net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str3, final String str4, String str5) {
        final String str6;
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            pXVfQS(jqavh);
            return;
        }
        final String strZ3luKc = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.aXYSYCVY());
        sb2.append("?requestId=" + strZ3luKc);
        sb2.append("&fetchNewPollConfig=" + UpiGTMLoader.pv6OM().leZeY());
        String string = sb2.toString();
        if (UpiGTMLoader.pv6OM().leZeY()) {
            str6 = str5;
            p746yj.GMtmhHQ.aXYSYCVY(p746yj.GMtmhHQ.eszJ2B0a, this.eszJ2B0a, "upi_get_token", net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.aXYSYCVY(), str6, "Called", null, null, null, null, str4, 480, null);
        } else {
            str6 = str5;
        }
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap mapEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a((HashMap) mapOZ7qYn, str6);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        UpiPluginTokenPollingModel upiPluginTokenPollingModel = new UpiPluginTokenPollingModel("", "", "", "", null);
        Map mapELbhX59K = net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        final String str7 = str6;
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, string, upiPluginTokenPollingModel, (HashMap) mapELbhX59K, mapEszJ2B0a, net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.zDWsfFRp(this.eszJ2B0a, str, str2, strZ3luKc), new Response.Listener() { // from class: Qj.Lx1jI
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                U080F.wtGiK9b(this.njNibPNp, str6, str4, jqavh, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.Bv3FS
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                U080F.jdF33N(this.njNibPNp, str7, str4, jqavh, strZ3luKc, volleyError);
            }
        }, str3), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
    }

    public final void oqgjooY(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2, String str3) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setUrl(str3);
        if (str == null) {
            str = "";
        }
        n1vNRFSd.setAlertMessage(str);
        if (str2 == null) {
            str2 = "";
        }
        n1vNRFSd.setmErrorCode(str2);
        if (jqavh != null) {
            jqavh.onError(n1vNRFSd);
        }
    }

    public final Handler oyaOvpOs() {
        return new Handler(Looper.getMainLooper());
    }

    public final void pXVfQS(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eszJ2B0a, "Token Failed Network", "", "CL_Register");
        dhljW(jqavh, this.eszJ2B0a.getString(p363lp.GU39Hcg.network_error_message), p497q7.SFMiYa.NETWORK_ERROR_CODE);
    }

    public final void rtsRj(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str, String str2) {
        String str3 = str == null ? "" : str;
        try {
            baBvqf();
            net.one97.paytm.pluginupi.common.model.IMpOqqn iMpOqqn = new net.one97.paytm.pluginupi.common.model.IMpOqqn();
            if (StringsKt.isBlank(str3) && str2 != null && !StringsKt.isBlank(str2)) {
                iMpOqqn.setUpiToken(str2);
                if (jqavh != null) {
                    jqavh.eszJ2B0a(iMpOqqn);
                    return;
                }
                return;
            }
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("UPI_OB", "extractToken");
            net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.bzHsCEa(str3);
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, "<keyValue", 0, false, 6, (Object) null);
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str3, "</keyValue>", 0, false, 6, (Object) null);
            if (iIndexOf$default < 0 || iLastIndexOf$default < 0) {
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eszJ2B0a, "Token Failed Index not found", "", "CL_Register");
            }
            String strSubstring = str3.substring(iIndexOf$default, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = strSubstring.substring(StringsKt.indexOf$default((CharSequence) strSubstring, ">", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (TextUtils.isEmpty(strSubstring)) {
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.eszJ2B0a, "Token Empty", "", "CL_Register");
            }
            iMpOqqn.setUpiToken(strSubstring2);
            if (jqavh != null) {
                jqavh.eszJ2B0a(iMpOqqn);
            }
        } catch (Exception e10) {
            p746yj.Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "upi_onb_v1", "get_token_response_failure", "app_parse_error", "vmn=" + this.zDWsfFRp, "", "/upi_onb_device_binding_process", "paytm");
            dhljW(jqavh, e10.getMessage(), "");
        }
    }

    public final void wZvYQ(UpiPluginTokenPollingModel response, String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(response, "response");
        UpiPluginTokenPollingDetails upiPluginTokenPollingDetails = response.getUpiPluginTokenPollingDetails();
        List pollIntervalList = upiPluginTokenPollingDetails != null ? upiPluginTokenPollingDetails.getPollIntervalList() : null;
        List list = pollIntervalList;
        if (list == null || list.isEmpty()) {
            pollIntervalList = net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a.dUI84();
        }
        yiLiUsMh(pollIntervalList, str, str2, jqavh, response.getSeqNo());
    }

    public final void yiLiUsMh(List list, String str, String str2, net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, String str3) {
        net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a.zPJpxWz(list, new AAnYcst(str, str2, jqavh), str2, this.eszJ2B0a, z3luKc(), gA0EO(str), fk0tr(str3), null, new UpiTokenV2Model(null, null, 3, null));
    }

    public final String z3luKc() {
        return net.one97.paytm.pluginupi.common.network.LNd998w.q1ORKN(net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.eszJ2B0a(), this.eszJ2B0a);
    }

    public U080F(Context context) {
        this.eszJ2B0a = context;
        this.zDWsfFRp = "";
    }

    public static final void kOOHmYh(net.one97.paytm.pluginupi.common.repository.JQAVH jqavh, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Gyx10a.aXYSYCVY());
        if ((volleyError != null ? volleyError.networkResponse : null) != null && net.one97.paytm.pluginupi.common.network.Lx1jI.uYRSwDm(String.valueOf(volleyError.networkResponse.statusCode))) {
            n1vNRFSd.setmErrorCode(vCeOCsg.bPmgJprYrKPV);
        }
        if (jqavh != null) {
            jqavh.onError(n1vNRFSd);
        }
    }
}
