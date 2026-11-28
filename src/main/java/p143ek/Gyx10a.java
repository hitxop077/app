package p143ek;

import Hj.NUIvmoc;
import Jj.UpiPluginLiteSyncApiResponse;
import Jj.UpiPluginLiteTopUpResponse;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.ToNumberPolicy;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.OhhnIqrf;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.pluginupi.lite.XVd5q;
import org.json.JSONException;
import org.json.JSONObject;
import p083ck.AAnYcst;
import p176fn.XDu.zkhTrzmEWKTQ;
import p497q7.SFMiYa;
import p524r4.HicDZW;
import p717xj.LNd998w;
import p746yj.O5Z56VT6;
import p746yj.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Gyx10a {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public static Gyx10a zPJpxWz;
    public List aXYSYCVY;
    public AtomicBoolean dUI84;
    public int eLbhX59K;
    public Context eszJ2B0a;
    public Handler ivfTYNl;
    public List osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Gyx10a eszJ2B0a(Context context) {
            Gyx10a gyx10a;
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                gyx10a = null;
                byte b10 = 0;
                if (Gyx10a.zPJpxWz == null) {
                    Gyx10a.zPJpxWz = new Gyx10a(context, b10 == true ? 1 : 0);
                }
                Gyx10a gyx10a2 = Gyx10a.zPJpxWz;
                if (gyx10a2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
                } else {
                    gyx10a = gyx10a2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return gyx10a;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Gyx10a(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final Unit akPTh9t(UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, Gyx10a gyx10a, GU39Hcg.MY3jR mY3jR, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.MY3jR) {
            kOOHmYh(upiPluginUPILiteDataModel, gyx10a, mY3jR, null);
        }
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            kOOHmYh(upiPluginUPILiteDataModel, gyx10a, mY3jR, (String) ((GMtmhHQ.AAnYcst) it2).eLbhX59K());
        }
        return Unit.INSTANCE;
    }

    public static final Unit baBvqf(UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, Gyx10a gyx10a, GU39Hcg.MY3jR mY3jR, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.MY3jR) {
            dhljW(gyx10a, upiPluginCommonPayRequestModelPlugin, mY3jR, null, upiPluginCommonPayRequestModelPlugin);
        }
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            dhljW(gyx10a, upiPluginCommonPayRequestModelPlugin, mY3jR, (String) ((GMtmhHQ.AAnYcst) it2).eLbhX59K(), upiPluginCommonPayRequestModelPlugin);
        }
        return Unit.INSTANCE;
    }

    public static final void c1pvtY(GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        try {
            new N1vNRFSd(volleyError);
            Intrinsics.checkNotNull(volleyError, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
            mY3jR.onError((N1vNRFSd) volleyError);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public static final void dhljW(final Gyx10a gyx10a, final UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, final GU39Hcg.MY3jR mY3jR, final String str, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin2) {
        String strOsx7Pl0E;
        String originalLiteBalance = upiPluginCommonPayRequestModelPlugin2.getOriginalLiteBalance();
        if (originalLiteBalance != null && originalLiteBalance.length() != 0) {
            zlPyDfl(upiPluginCommonPayRequestModelPlugin, gyx10a, mY3jR, str, upiPluginCommonPayRequestModelPlugin2.getOriginalLiteBalance());
            return;
        }
        String mAmount = upiPluginCommonPayRequestModelPlugin2.getMAmount();
        if (mAmount == null || (strOsx7Pl0E = ZTkvew3.osx7Pl0E(VVpVRy.uYRSwDm(mAmount))) == null) {
            strOsx7Pl0E = null;
        }
        final Double doubleOrNull = strOsx7Pl0E != null ? StringsKt.toDoubleOrNull(strOsx7Pl0E) : null;
        if (doubleOrNull == null) {
            zlPyDfl(upiPluginCommonPayRequestModelPlugin, gyx10a, mY3jR, str, null);
        } else {
            UpiPluginUPILiteInteractor.eszJ2B0a.fDw2PHn(upiPluginCommonPayRequestModelPlugin2.getPayerAccRefId(), "TPAP_MONEYTRANSFER", OhhnIqrf.njNibPNp, new Function1() { // from class: ek.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Gyx10a.pXVfQS(str, doubleOrNull, upiPluginCommonPayRequestModelPlugin, gyx10a, mY3jR, (String) obj);
                }
            });
        }
    }

    public static final void eTQUrp(GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        new N1vNRFSd(volleyError);
        Intrinsics.checkNotNull(volleyError, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
        mY3jR.onError((N1vNRFSd) volleyError);
    }

    public static final synchronized Gyx10a f4bPf(Context context) {
        return oZ7qYn.eszJ2B0a(context);
    }

    public static final Unit fIz14cTt(Gyx10a gyx10a, String str, GU39Hcg.MY3jR mY3jR, String str2) {
        sVizei(gyx10a, str, mY3jR, str2);
        return Unit.INSTANCE;
    }

    public static final void fk0tr(Gyx10a gyx10a, String str, AAnYcst aAnYcst, String str2, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof UpiPluginLiteSyncApiResponse) {
            gyx10a.sgXstV((UpiPluginLiteSyncApiResponse) iJRPaytmDataModel, str, aAnYcst, str2);
            return;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setAlertMessage("api call response is not UpiLiteSyncApiResponse type");
        n1vNRFSd.setmErrorCode(XVd5q.eszJ2B0a.pv6OM());
        aAnYcst.onError(n1vNRFSd);
    }

    public static final void jdF33N(Gyx10a gyx10a, String str, VolleyError volleyError) {
        gyx10a.m7KrVcu(gyx10a.egsKh(str));
    }

    public static final void kOOHmYh(final UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, final Gyx10a gyx10a, final GU39Hcg.MY3jR mY3jR, final String str) {
        UpiPluginUPILiteInteractor.eszJ2B0a.fDw2PHn(upiPluginUPILiteDataModel.getAccRefId(), "", OhhnIqrf.njNibPNp, new Function1() { // from class: ek.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Gyx10a.wZvYQ(str, upiPluginUPILiteDataModel, gyx10a, mY3jR, (String) obj);
            }
        });
    }

    public static final void mK94T(JSONObject jSONObject, Gyx10a gyx10a, String str, GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        if (jSONObject != null && jSONObject.has("autoPayRequired") && Intrinsics.areEqual(jSONObject.getString("autoPayRequired"), NUIvmoc.eszJ2B0a.oyaOvpOs())) {
            LNd998w.eszJ2B0a.osx7Pl0E(gyx10a.eszJ2B0a, false, str, VI3TfJlk.eszJ2B0a.qLLw0g(), O5Z56VT6.eszJ2B0a.osx7Pl0E());
        }
        mY3jR.eszJ2B0a((UpiPluginLiteTopUpResponse) iJRPaytmDataModel);
    }

    public static final void n84TFkA9(GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new N1vNRFSd(volleyError));
    }

    public static final void oqgjooY(UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, Gyx10a gyx10a, GU39Hcg.MY3jR mY3jR, String str, String str2) throws JSONException {
        String amount;
        Pair pairRrOpSI;
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                if (str.length() != 0 && str2 != null && str2.length() != 0 && (amount = upiPluginUPILiteDataModel.getAmount()) != null && amount.length() != 0) {
                    Pair pairSupclA = UpiPluginUPILiteInteractor.eszJ2B0a.supclA(false, Double.parseDouble(str), Double.parseDouble(str2), Double.parseDouble(upiPluginUPILiteDataModel.getAmount()), (16 & 16) != 0);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("autoPayRequired", String.valueOf(((Boolean) pairSupclA.getFirst()).booleanValue()));
                        jSONObject2.put("considerTxnStatusForAutoPay", String.valueOf(((Boolean) pairSupclA.getSecond()).booleanValue()));
                        if (((Boolean) pairSupclA.getFirst()).booleanValue()) {
                            Context context = gyx10a.eszJ2B0a;
                            Boolean bool = Boolean.TRUE;
                            VVpVRy.fIz14cTt(context, bool);
                            VVpVRy.ydGaB1bU(gyx10a.eszJ2B0a, bool, "topUpUpiLite");
                        }
                    } catch (Exception unused) {
                    }
                    jSONObject = jSONObject2;
                }
            } catch (Exception unused2) {
            }
        }
        String amount2 = upiPluginUPILiteDataModel.getAmount();
        if (amount2 != null && str2 != null && (pairRrOpSI = UpiUtilsKT.eszJ2B0a.rrOpSI(str2, amount2, false)) != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("successBucket", pairRrOpSI.getFirst());
            jSONObject.put("failureBucket", pairRrOpSI.getSecond());
        }
        JSONObject jSONObject3 = jSONObject;
        String strSmw6jwGK = UpiGTMLoader.pv6OM().smw6jwGK();
        Intrinsics.checkNotNullExpressionValue(strSmw6jwGK, "getUpiLiteTopUpUrl(...)");
        Map mapIvfTYNl = Pk.MY3jR.LNd998w.ivfTYNl(gyx10a.eszJ2B0a, upiPluginUPILiteDataModel, str2);
        Intrinsics.checkNotNull(mapIvfTYNl, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        gyx10a.eImdmIyv(strSmw6jwGK, upiPluginUPILiteDataModel, mY3jR, (HashMap) mapIvfTYNl, jSONObject3);
    }

    public static final void oyaOvpOs(GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel);
    }

    public static final Unit pXVfQS(String str, Double d10, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, Gyx10a gyx10a, GU39Hcg.MY3jR mY3jR, String str2) {
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(VVpVRy.uYRSwDm(str2));
        Double doubleOrNull = strOsx7Pl0E != null ? StringsKt.toDoubleOrNull(strOsx7Pl0E) : null;
        if (doubleOrNull == null) {
            zlPyDfl(upiPluginCommonPayRequestModelPlugin, gyx10a, mY3jR, str, null);
        } else {
            zlPyDfl(upiPluginCommonPayRequestModelPlugin, gyx10a, mY3jR, str, String.valueOf(doubleOrNull.doubleValue() + d10.doubleValue()));
        }
        return Unit.INSTANCE;
    }

    public static final void sMxPLer(UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, Gyx10a gyx10a, String str, GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        HashMap<String, String> extendedInfo = upiPluginCommonPayRequestModelPlugin.getExtendedInfo();
        if (Intrinsics.areEqual(extendedInfo != null ? extendedInfo.getOrDefault("autoPayRequired", NUIvmoc.eszJ2B0a.mTWLV()) : null, NUIvmoc.eszJ2B0a.oyaOvpOs())) {
            LNd998w.eszJ2B0a.osx7Pl0E(gyx10a.eszJ2B0a, true, str, VI3TfJlk.eszJ2B0a.zPJpxWz(), O5Z56VT6.eszJ2B0a.osx7Pl0E());
        }
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel);
    }

    public static final void sVizei(Gyx10a gyx10a, String str, GU39Hcg.MY3jR mY3jR, String str2) {
        String strPOWyalWZ = UpiGTMLoader.pv6OM().pOWyalWZ();
        Intrinsics.checkNotNullExpressionValue(strPOWyalWZ, "getUpiLiteAutoPayUrl(...)");
        HashMap mapELbhX59K = Pk.MY3jR.LNd998w.eLbhX59K(gyx10a.eszJ2B0a, str, str2);
        Intrinsics.checkNotNullExpressionValue(mapELbhX59K, "getParamsForUpiLiteAutoPay(...)");
        gyx10a.rtsRj(strPOWyalWZ, str, mY3jR, mapELbhX59K);
    }

    public static final Unit wZvYQ(String str, UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, Gyx10a gyx10a, GU39Hcg.MY3jR mY3jR, String str2) throws JSONException {
        oqgjooY(upiPluginUPILiteDataModel, gyx10a, mY3jR, str, str2);
        return Unit.INSTANCE;
    }

    public static final void ydGaB1bU(Gyx10a gyx10a, String str, AAnYcst aAnYcst, String str2) {
        gyx10a.gA0EO(str, aAnYcst, str2);
    }

    public static final void z3luKc(AAnYcst aAnYcst, Gyx10a gyx10a, String str, VolleyError volleyError) {
        aAnYcst.onError(gyx10a.egsKh(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void zlPyDfl(UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, Gyx10a gyx10a, GU39Hcg.MY3jR mY3jR, String str, String str2) {
        String mAmount;
        Pair pairRrOpSI;
        if (str != null) {
            try {
                if (str.length() != 0 && str2 != null && str2.length() != 0 && (mAmount = upiPluginCommonPayRequestModelPlugin.getMAmount()) != null && mAmount.length() != 0) {
                    UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                    double d10 = Double.parseDouble(str);
                    double d11 = Double.parseDouble(str2);
                    String mAmount2 = upiPluginCommonPayRequestModelPlugin.getMAmount();
                    Intrinsics.checkNotNull(mAmount2);
                    Pair pairSupclA = upiPluginUPILiteInteractor.supclA(true, d10, d11, Double.parseDouble(mAmount2), (16 & 16) != 0);
                    if (upiPluginCommonPayRequestModelPlugin.getExtendedInfo() == null) {
                        upiPluginCommonPayRequestModelPlugin.setExtendedInfo(new HashMap<>());
                    }
                    HashMap<String, String> extendedInfo = upiPluginCommonPayRequestModelPlugin.getExtendedInfo();
                    if (extendedInfo != null) {
                        extendedInfo.put("autoPayRequired", String.valueOf(((Boolean) pairSupclA.getFirst()).booleanValue()));
                    }
                    HashMap<String, String> extendedInfo2 = upiPluginCommonPayRequestModelPlugin.getExtendedInfo();
                    if (extendedInfo2 != null) {
                        extendedInfo2.put("considerTxnStatusForAutoPay", String.valueOf(((Boolean) pairSupclA.getSecond()).booleanValue()));
                    }
                    if (((Boolean) pairSupclA.getFirst()).booleanValue()) {
                        Context context = gyx10a.eszJ2B0a;
                        Boolean bool = Boolean.TRUE;
                        VVpVRy.fIz14cTt(context, bool);
                        VVpVRy.ydGaB1bU(gyx10a.eszJ2B0a, bool, "upiLitePay");
                    }
                }
            } catch (Exception unused) {
            }
        }
        String mAmount3 = upiPluginCommonPayRequestModelPlugin.getMAmount();
        if (mAmount3 != null && str2 != null && (pairRrOpSI = UpiUtilsKT.eszJ2B0a.rrOpSI(str2, mAmount3, true)) != null) {
            if (upiPluginCommonPayRequestModelPlugin.getExtendedInfo() == null) {
                upiPluginCommonPayRequestModelPlugin.setExtendedInfo(new HashMap<>());
            }
            HashMap<String, String> extendedInfo3 = upiPluginCommonPayRequestModelPlugin.getExtendedInfo();
            if (extendedInfo3 != 0) {
            }
            HashMap<String, String> extendedInfo4 = upiPluginCommonPayRequestModelPlugin.getExtendedInfo();
            if (extendedInfo4 != 0) {
            }
        }
        String strRjEcYLh = UpiGTMLoader.pv6OM().rjEcYLh();
        Intrinsics.checkNotNullExpressionValue(strRjEcYLh, "getUpiLiteAppPayUrl(...)");
        Map mapZDWsfFRp = Pk.MY3jR.LNd998w.zDWsfFRp(gyx10a.eszJ2B0a, upiPluginCommonPayRequestModelPlugin);
        Intrinsics.checkNotNull(mapZDWsfFRp, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        gyx10a.bsO5Vo(strRjEcYLh, upiPluginCommonPayRequestModelPlugin, mY3jR, (HashMap) mapZDWsfFRp);
    }

    public void aNB31q(final GU39Hcg.MY3jR callback, final String autoPayData) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(autoPayData, "autoPayData");
        try {
            JsonObject jsonObject = (JsonObject) new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create().fromJson(autoPayData, JsonObject.class);
            if (jsonObject == null) {
                sVizei(this, autoPayData, callback, null);
            } else {
                UpiPluginUPILiteInteractor.eszJ2B0a.fDw2PHn(ExtensionsKt.oZ7qYn(jsonObject, HicDZW.KEY_ACC_REF_ID), "", OhhnIqrf.njNibPNp, new Function1() { // from class: ek.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Gyx10a.fIz14cTt(this.njNibPNp, autoPayData, callback, (String) obj);
                    }
                });
            }
        } catch (Exception unused) {
            sVizei(this, autoPayData, callback, null);
        }
    }

    public final void bsO5Vo(String str, final UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, final GU39Hcg.MY3jR mY3jR, HashMap map) {
        HashMap mapD3penA = d3penA();
        String pspName = upiPluginCommonPayRequestModelPlugin.getPspName();
        if (pspName != null && pspName.length() != 0) {
            mapD3penA = net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(mapD3penA, upiPluginCommonPayRequestModelPlugin.getPspName());
        }
        HashMap map2 = mapD3penA;
        if (upiPluginCommonPayRequestModelPlugin.isPaytmMerchant()) {
            map2.put("channel", "PAYTM_QR_MERCHANTS");
        }
        final String str2 = str + "?requestId=" + upiPluginCommonPayRequestModelPlugin.getMTxnId() + "&deviceId=" + VVpVRy.rJCQt16(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, str2, new net.one97.paytm.pluginupi.common.model.AAnYcst(), null, map2, UpiUtilsKT.wtGiK9b(map, upiPluginCommonPayRequestModelPlugin.getExtendedInfo(), upiPluginCommonPayRequestModelPlugin.getIntlTxnReqDetails(), upiPluginCommonPayRequestModelPlugin.getInvoiceDetails()), new Response.Listener() { // from class: ek.N1vNRFSd
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.sMxPLer(upiPluginCommonPayRequestModelPlugin, this, str2, mY3jR, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: ek.XbU7b
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.c1pvtY(mY3jR, volleyError);
            }
        }, SDKConstants.GA_LABEL_LITE_PAY_FLOW), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 960, null);
    }

    public void bzHsCEa(AAnYcst callback, String lrn, String str, String apiTag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        Intrinsics.checkNotNullParameter(apiTag, "apiTag");
        O0DWnU.eszJ2B0a("SYNC_LITE", "added sync lite callback");
        try {
            this.osx7Pl0E.add(callback);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        if (this.dUI84.compareAndSet(false, true)) {
            O0DWnU.eszJ2B0a("SYNC_LITE", "perform sync lite api call");
            nyeBEo(UpiGTMLoader.pv6OM().b1ka9() + "?deviceId=" + VVpVRy.rJCQt16(this.eszJ2B0a) + "&requestId=" + ZTkvew3.fIz14cTt(), lrn, str);
        }
    }

    public final Handler ceTXybVl() {
        return new Handler(Looper.getMainLooper());
    }

    public final HashMap d3penA() {
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        return (HashMap) mapOZ7qYn;
    }

    public final void eImdmIyv(String str, UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, final GU39Hcg.MY3jR mY3jR, HashMap map, final JSONObject jSONObject) {
        UpiBankPspDetail pspLinkedAccount;
        UpiBankPspDetail pspLinkedAccount2;
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        HashMap mapD3penA = d3penA();
        UpiSinglePspBankAccount defaultBank = upiPluginUPILiteDataModel.getDefaultBank();
        String pspName = null;
        String pspName2 = (defaultBank == null || (pspLinkedAccount2 = defaultBank.getPspLinkedAccount()) == null) ? null : pspLinkedAccount2.getPspName();
        if (pspName2 != null && pspName2.length() != 0) {
            UpiSinglePspBankAccount defaultBank2 = upiPluginUPILiteDataModel.getDefaultBank();
            if (defaultBank2 != null && (pspLinkedAccount = defaultBank2.getPspLinkedAccount()) != null) {
                pspName = pspLinkedAccount.getPspName();
            }
            mapD3penA = net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(mapD3penA, pspName);
        }
        HashMap map2 = mapD3penA;
        final String str2 = str + "?requestId=" + upiPluginUPILiteDataModel.getTxnId() + "&deviceId=" + VVpVRy.rJCQt16(this.eszJ2B0a);
        JSONObject jSONObject2 = new JSONObject(map);
        if (jSONObject != null) {
            try {
                jSONObject2.put("extendedInfo", jSONObject);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, str2, new UpiPluginLiteTopUpResponse(null, null, null, null, null, null, 63, null), null, map2, jSONObject2.toString(), new Response.Listener() { // from class: ek.U080F
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.mK94T(jSONObject, this, str2, mY3jR, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: ek.VI3TfJlk
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.eTQUrp(mY3jR, volleyError);
            }
        }, "LiteTopUp"), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 960, null);
    }

    public final N1vNRFSd egsKh(String str) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setmErrorCode(XVd5q.eszJ2B0a.gbFHS2());
        n1vNRFSd.setAlertMessage("Something went wrong here");
        n1vNRFSd.setUrl(str);
        return n1vNRFSd;
    }

    public final void gA0EO(final String str, final AAnYcst aAnYcst, final String str2) {
        String str3 = VVpVRy.aXYSYCVY(this.eszJ2B0a, str) + "&requestId=" + str2;
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse = new UpiPluginLiteSyncApiResponse(null, null, null, null, null, false, 63, null);
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        U080F u080f = new U080F(methodType, str3, upiPluginLiteSyncApiResponse, null, (HashMap) mapOZ7qYn, "", new Response.Listener() { // from class: ek.RFQ3AA8
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.fk0tr(this.njNibPNp, str, aAnYcst, str2, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: ek.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.z3luKc(aAnYcst, this, str, volleyError);
            }
        }, "");
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, u080f, null, null, 0, 0, false, false, null, null, 1020, null);
            return;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
        aAnYcst.onError(n1vNRFSd);
    }

    public void gOqrBax(AAnYcst callback, String requestId) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        yiLiUsMh();
        String strRJf1uA1G = UpiGTMLoader.pv6OM().rJf1uA1G();
        Intrinsics.checkNotNullExpressionValue(strRJf1uA1G, "getUpiLiteSyncLiteCheckStatusUrl(...)");
        gA0EO(strRJf1uA1G, callback, requestId);
    }

    public final void hOK23P5() {
        this.dUI84.set(false);
        this.osx7Pl0E.clear();
    }

    public void htsFy(final GU39Hcg.MY3jR callback, final UpiPluginCommonPayRequestModelPlugin model) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.rtsRj(this.eszJ2B0a, null, new Function1() { // from class: ek.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Gyx10a.baBvqf(model, this, callback, (GMtmhHQ) obj);
            }
        });
    }

    public void jNLC3lHE(final GU39Hcg.MY3jR callback, final UpiPluginUPILiteDataModel model) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.rtsRj(this.eszJ2B0a, null, new Function1() { // from class: ek.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Gyx10a.akPTh9t(model, this, callback, (GMtmhHQ) obj);
            }
        });
    }

    public final void m7KrVcu(N1vNRFSd n1vNRFSd) {
        O0DWnU.eszJ2B0a("SYNC_LITE", "error callback handling - size : " + this.osx7Pl0E.size());
        List mutableList = CollectionsKt.toMutableList((Collection) this.osx7Pl0E);
        hOK23P5();
        Iterator it2 = mutableList.iterator();
        while (it2.hasNext()) {
            try {
                ((AAnYcst) it2.next()).onError(n1vNRFSd);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        O0DWnU.eszJ2B0a("SYNC_LITE", "after error callback handling - size : " + this.osx7Pl0E.size());
    }

    public final Handler myMyVU() {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = ceTXybVl();
        }
        return this.ivfTYNl;
    }

    public final void nyeBEo(final String str, String str2, String str3) {
        HashMap map = new HashMap();
        String strFIz14cTt = ZTkvew3.fIz14cTt();
        map.put("requestId", strFIz14cTt);
        String string = new JSONObject().put(PayUtility.LRN, str2).put("vpa", str3).put(SDKConstants.SEQUENCE_NUMBER, strFIz14cTt).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse = new UpiPluginLiteSyncApiResponse(null, null, null, null, null, false, 63, null);
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        U080F u080f = new U080F(methodType, str, upiPluginLiteSyncApiResponse, map, (HashMap) mapOZ7qYn, string, new Response.Listener() { // from class: ek.VVpVRy
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Gyx10a.wtGiK9b(this.njNibPNp, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: ek.SFMiYa
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Gyx10a.jdF33N(this.njNibPNp, str, volleyError);
            }
        }, null, 256, null);
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, u080f, null, null, 0, 0, false, false, null, null, 1020, null);
            return;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
        m7KrVcu(n1vNRFSd);
    }

    public final void rrOpSI(UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse) {
        O0DWnU.eszJ2B0a("SYNC_LITE", "success callback handling - size : " + this.osx7Pl0E.size());
        List mutableList = CollectionsKt.toMutableList((Collection) this.osx7Pl0E);
        hOK23P5();
        Iterator it2 = mutableList.iterator();
        while (it2.hasNext()) {
            try {
                ((AAnYcst) it2.next()).eszJ2B0a(upiPluginLiteSyncApiResponse);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        O0DWnU.eszJ2B0a("SYNC_LITE", "after success callback handling - size : " + this.osx7Pl0E.size());
    }

    public final void rtsRj(String str, String str2, final GU39Hcg.MY3jR mY3jR, HashMap map) {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode("-1");
            mY3jR.onError(n1vNRFSd);
            return;
        }
        try {
            Gson gsonCreate = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
            JsonObject jsonObject = (JsonObject) gsonCreate.fromJson(str2, JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, str + "?requestId=" + ExtensionsKt.oZ7qYn(jsonObject, "txnId"), new net.one97.paytm.pluginupi.common.model.AAnYcst(), null, d3penA(), gsonCreate.toJson(map), new Response.Listener() { // from class: ek.JQAVH
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    Gyx10a.oyaOvpOs(mY3jR, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: ek.Lx1jI
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    Gyx10a.n84TFkA9(mY3jR, volleyError);
                }
            }, "LiteAutoPay"), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 960, null);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd2.setAlertMessage("Something went wrong");
            n1vNRFSd2.setmErrorCode(XVd5q.eszJ2B0a.ajI4U());
            mY3jR.onError(n1vNRFSd2);
        }
    }

    public final void sgXstV(UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse, final String str, final AAnYcst aAnYcst, final String str2) {
        if (!Intrinsics.areEqual(upiPluginLiteSyncApiResponse.getStatus(), "PENDING") || !Intrinsics.areEqual(upiPluginLiteSyncApiResponse.getResponseCode(), "109")) {
            if (Intrinsics.areEqual(upiPluginLiteSyncApiResponse.getStatus(), "SUCCESS") && Intrinsics.areEqual(upiPluginLiteSyncApiResponse.getResponseCode(), "0")) {
                yiLiUsMh();
                aAnYcst.eszJ2B0a(upiPluginLiteSyncApiResponse);
                return;
            } else {
                yiLiUsMh();
                aAnYcst.onError(new N1vNRFSd(upiPluginLiteSyncApiResponse.getResponseCode(), upiPluginLiteSyncApiResponse.getResponseMessage()));
                return;
            }
        }
        int i10 = this.zDWsfFRp;
        this.zDWsfFRp = i10 + 1;
        if (i10 >= this.eLbhX59K) {
            yiLiUsMh();
            aAnYcst.onError(new N1vNRFSd(XVd5q.eszJ2B0a.u4hrVG5i(), "reached maximum polling retry count"));
            return;
        }
        long j10 = ((long) Integer.parseInt((String) this.aXYSYCVY.get(i10))) * 1000;
        Handler handlerMyMyVU = myMyVU();
        if (handlerMyMyVU != null) {
            handlerMyMyVU.postDelayed(new Runnable() { // from class: ek.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.ydGaB1bU(this.njNibPNp, str, aAnYcst, str2);
                }
            }, j10);
        }
    }

    public final void yiLiUsMh() {
        this.eLbhX59K = 0;
        this.zDWsfFRp = 0;
        this.aXYSYCVY.clear();
        Handler handler = this.ivfTYNl;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.ivfTYNl = null;
        String strMam7B = UpiGTMLoader.pv6OM().mam7B();
        if (strMam7B == null || strMam7B.length() == 0) {
            return;
        }
        this.aXYSYCVY.addAll(StringsKt.split$default((CharSequence) strMam7B, new String[]{","}, false, 0, 6, (Object) null));
        this.eLbhX59K = this.aXYSYCVY.size();
    }

    public Gyx10a(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = new ArrayList();
        this.osx7Pl0E = new ArrayList();
        this.dUI84 = new AtomicBoolean(false);
    }

    public static final void wtGiK9b(Gyx10a gyx10a, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof UpiPluginLiteSyncApiResponse)) {
            gyx10a.m7KrVcu(new N1vNRFSd(XVd5q.eszJ2B0a.pv6OM(), "api call response is not UpiLiteSyncApiResponse type"));
            return;
        }
        UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse = (UpiPluginLiteSyncApiResponse) iJRPaytmDataModel;
        if (Intrinsics.areEqual(upiPluginLiteSyncApiResponse.getStatus(), "PENDING") && Intrinsics.areEqual(upiPluginLiteSyncApiResponse.getResponseCode(), zkhTrzmEWKTQ.urw)) {
            gyx10a.rrOpSI(upiPluginLiteSyncApiResponse);
        } else {
            gyx10a.m7KrVcu(new N1vNRFSd(upiPluginLiteSyncApiResponse.getResponseCode(), upiPluginLiteSyncApiResponse.getResponseMessage()));
        }
    }
}
