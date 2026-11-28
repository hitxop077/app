package p327kk;

import Ac.RFQ3AA8;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import p358lk.AAnYcst;
import p363lp.GU39Hcg;
import p389mk.UpiPluginCommonMapperDetailsModel;
import p389mk.UpiPluginCommonMapperSeedingModel;
import p389mk.UpiPluginCommonMapperStatusDetail;
import p389mk.UpiPluginCommonMapperStatusModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static volatile W7Cnq5 osx7Pl0E;
    public long aXYSYCVY;
    public int eLbhX59K;
    public final Context eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Context context) {
            W7Cnq5 w7Cnq5;
            Intrinsics.checkNotNullParameter(context, "context");
            W7Cnq5 w7Cnq6 = W7Cnq5.osx7Pl0E;
            if (w7Cnq6 != null) {
                return w7Cnq6;
            }
            synchronized (this) {
                w7Cnq5 = W7Cnq5.osx7Pl0E;
                if (w7Cnq5 == null) {
                    w7Cnq5 = new W7Cnq5(context, null);
                    W7Cnq5.osx7Pl0E = w7Cnq5;
                }
            }
            return w7Cnq5;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void jAM6dcNA(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, AAnYcst aAnYcst) {
        w7Cnq5.uYRSwDm(jqavh, str, aAnYcst);
    }

    public static final void mTWLV(AAnYcst aAnYcst, W7Cnq5 w7Cnq5, JQAVH jqavh, VolleyError volleyError) {
        Intrinsics.checkNotNull(volleyError, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
        N1vNRFSd n1vNRFSd = (N1vNRFSd) volleyError;
        n1vNRFSd.setUrl(LNd998w.VVpVRy.eLbhX59K());
        if (n1vNRFSd.getmErrorType() == NetworkCustomError.ErrorType.TimeOutError) {
            w7Cnq5.sMxPLer(jqavh, new p358lk.MY3jR("TIMEOUT", "", "Api timeout", "TimeOutError", null, aAnYcst, new AAnYcst("TIMEOUT", "TimeOutError")));
        } else {
            jqavh.onError(n1vNRFSd);
        }
    }

    public static final void oyaOvpOs(W7Cnq5 w7Cnq5, JQAVH jqavh, UpiPluginCommonMapperSeedingModel upiPluginCommonMapperSeedingModel, AAnYcst aAnYcst) {
        if (w7Cnq5.q1ORKN() > 0) {
            w7Cnq5.uYRSwDm(jqavh, upiPluginCommonMapperSeedingModel.getRequestId(), aAnYcst);
        } else {
            w7Cnq5.bsO5Vo(jqavh);
        }
    }

    public static final void qLLw0g(W7Cnq5 w7Cnq5, JQAVH jqavh, VolleyError volleyError) {
        Intrinsics.checkNotNull(volleyError, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
        N1vNRFSd n1vNRFSd = (N1vNRFSd) volleyError;
        n1vNRFSd.setUrl(LNd998w.VVpVRy.aXYSYCVY());
        if (n1vNRFSd.getmErrorType() == NetworkCustomError.ErrorType.TimeOutError) {
            w7Cnq5.sMxPLer(jqavh, new p358lk.MY3jR("TIMEOUT", "", "Api timeout", "TimeOutError", null, new AAnYcst("TIMEOUT", "TimeOutError"), null));
        } else {
            jqavh.onError(n1vNRFSd);
        }
    }

    public static final void yxejkub(W7Cnq5 w7Cnq5, JQAVH jqavh, AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof UpiPluginCommonMapperStatusModel)) {
            w7Cnq5.bsO5Vo(jqavh);
        } else {
            UpiPluginCommonMapperStatusModel upiPluginCommonMapperStatusModel = (UpiPluginCommonMapperStatusModel) iJRPaytmDataModel;
            w7Cnq5.n84TFkA9(upiPluginCommonMapperStatusModel, jqavh, upiPluginCommonMapperStatusModel.getRequestId(), aAnYcst);
        }
    }

    public static final void zPJpxWz(W7Cnq5 w7Cnq5, JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof UpiPluginCommonMapperSeedingModel) {
            w7Cnq5.rtsRj((UpiPluginCommonMapperSeedingModel) iJRPaytmDataModel, jqavh);
        } else {
            w7Cnq5.bsO5Vo(jqavh);
        }
    }

    public final void bsO5Vo(JQAVH jqavh) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.upi_some_went_wrong));
        n1vNRFSd.setUrl(LNd998w.VVpVRy.aXYSYCVY());
        jqavh.onError(n1vNRFSd);
    }

    public final void n84TFkA9(UpiPluginCommonMapperStatusModel upiPluginCommonMapperStatusModel, JQAVH jqavh, String str, AAnYcst aAnYcst) {
        if (upiPluginCommonMapperStatusModel != null && StringsKt.equals("PENDING", upiPluginCommonMapperStatusModel.getStatus(), true) && StringsKt.equals("95", upiPluginCommonMapperStatusModel.getResponseCode(), true)) {
            if (str == null) {
                str = "";
            }
            rJCQt16(jqavh, str, aAnYcst);
            return;
        }
        if (upiPluginCommonMapperStatusModel == null || !StringsKt.equals("SUCCESS", upiPluginCommonMapperStatusModel.getStatus(), true)) {
            if (upiPluginCommonMapperStatusModel == null) {
                bsO5Vo(jqavh);
                return;
            } else {
                sMxPLer(jqavh, new p358lk.MY3jR(upiPluginCommonMapperStatusModel.getStatus(), upiPluginCommonMapperStatusModel.getRequestId(), upiPluginCommonMapperStatusModel.getResponseMessage(), upiPluginCommonMapperStatusModel.getResponseCode(), null, aAnYcst, new AAnYcst(upiPluginCommonMapperStatusModel.getStatus(), upiPluginCommonMapperStatusModel.getResponseCode())));
                return;
            }
        }
        UpiPluginCommonMapperStatusDetail respDetails = upiPluginCommonMapperStatusModel.getRespDetails();
        p358lk.MY3jR mY3jR = new p358lk.MY3jR(upiPluginCommonMapperStatusModel.getStatus(), upiPluginCommonMapperStatusModel.getRequestId(), upiPluginCommonMapperStatusModel.getResponseMessage(), upiPluginCommonMapperStatusModel.getResponseCode(), respDetails, aAnYcst, new AAnYcst(upiPluginCommonMapperStatusModel.getStatus(), upiPluginCommonMapperStatusModel.getResponseCode()));
        mY3jR.setSuccess(true);
        if (StringsKt.equals("INT-1758", mY3jR.getRespCode(), true) && respDetails != null) {
            QLaNltKD.MY3jR mY3jR2 = QLaNltKD.eszJ2B0a;
            Context applicationContext = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            mY3jR2.aXYSYCVY(applicationContext).wtGiK9b("upi_seed_vpa", respDetails.getPspVpa(), true);
        }
        jqavh.eszJ2B0a(mY3jR);
    }

    public final int q1ORKN() {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = i10 - 1;
        return i10;
    }

    public final void rJCQt16(final JQAVH jqavh, final String str, final AAnYcst aAnYcst) {
        if (q1ORKN() > 0) {
            uTIfLNK0().postDelayed(new Runnable() { // from class: kk.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.jAM6dcNA(this.njNibPNp, jqavh, str, aAnYcst);
                }
            }, this.aXYSYCVY);
        } else {
            bsO5Vo(jqavh);
        }
    }

    public final void rjljd6i(final JQAVH callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setUrl(LNd998w.VVpVRy.aXYSYCVY());
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.network_error_message));
            n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        String strAXYSYCVY = LNd998w.VVpVRy.aXYSYCVY();
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        String strELbhX59K = gyx10a.eLbhX59K(this.eszJ2B0a, strAXYSYCVY);
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        Map mapEszJ2B0a = LNd998w.VVpVRy.eszJ2B0a(this.eszJ2B0a);
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, strELbhX59K, new UpiPluginCommonMapperSeedingModel("", "", "", "", new UpiPluginCommonMapperDetailsModel("", "", "")), (HashMap) mapEszJ2B0a, (HashMap) mapOZ7qYn, LNd998w.VVpVRy.zDWsfFRp(gyx10a.eImdmIyv(this.eszJ2B0a), RFQ3AA8.GTM_KEY_MOBILE, PostPaymentConstants.MANDATE_SUBTYPE_CREATE), new Response.Listener() { // from class: kk.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.zPJpxWz(this.njNibPNp, callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: kk.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.qLLw0g(this.njNibPNp, callback, volleyError);
            }
        }, ""), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void rtsRj(final UpiPluginCommonMapperSeedingModel upiPluginCommonMapperSeedingModel, final JQAVH jqavh) {
        long initialDelayMilliSec;
        if (upiPluginCommonMapperSeedingModel == null || !StringsKt.equals("PENDING", upiPluginCommonMapperSeedingModel.getStatus(), true) || !StringsKt.equals("95", upiPluginCommonMapperSeedingModel.getRespCode(), true)) {
            if (upiPluginCommonMapperSeedingModel == null || !StringsKt.equals("FAILURE", upiPluginCommonMapperSeedingModel.getStatus(), true)) {
                bsO5Vo(jqavh);
                return;
            }
            p358lk.MY3jR mY3jR = new p358lk.MY3jR(upiPluginCommonMapperSeedingModel.getStatus(), upiPluginCommonMapperSeedingModel.getRequestId(), upiPluginCommonMapperSeedingModel.getRespMessage(), upiPluginCommonMapperSeedingModel.getRespCode(), null, new AAnYcst(upiPluginCommonMapperSeedingModel.getStatus(), upiPluginCommonMapperSeedingModel.getRespCode()), null);
            mY3jR.setSuccess(true);
            jqavh.eszJ2B0a(mY3jR);
            return;
        }
        if (upiPluginCommonMapperSeedingModel.getRespDetails() == null) {
            this.aXYSYCVY = UpiGTMLoader.pv6OM().i8UtiT();
            this.eLbhX59K = UpiGTMLoader.pv6OM().vY04b();
            initialDelayMilliSec = UpiGTMLoader.pv6OM().ueK9oLv();
        } else {
            this.aXYSYCVY = upiPluginCommonMapperSeedingModel.getRespDetails().getPollingTimeMilliSec();
            this.eLbhX59K = upiPluginCommonMapperSeedingModel.getRespDetails().getMaxRetriesInt();
            initialDelayMilliSec = upiPluginCommonMapperSeedingModel.getRespDetails().getInitialDelayMilliSec();
        }
        O0DWnU.eszJ2B0a("UPI_Polling", "pollTime: " + this.aXYSYCVY + ", max:" + this.eLbhX59K + ",delay:" + initialDelayMilliSec);
        final AAnYcst aAnYcst = new AAnYcst(upiPluginCommonMapperSeedingModel.getStatus(), upiPluginCommonMapperSeedingModel.getRespCode());
        uTIfLNK0().postDelayed(new Runnable() { // from class: kk.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                W7Cnq5.oyaOvpOs(this.njNibPNp, jqavh, upiPluginCommonMapperSeedingModel, aAnYcst);
            }
        }, initialDelayMilliSec);
    }

    public final void sMxPLer(JQAVH jqavh, p358lk.MY3jR mY3jR) {
        mY3jR.setSuccess(false);
        jqavh.eszJ2B0a(mY3jR);
    }

    public final Handler uTIfLNK0() {
        return new Handler(Looper.getMainLooper());
    }

    public final void uYRSwDm(final JQAVH jqavh, String str, final AAnYcst aAnYcst) {
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setUrl(LNd998w.VVpVRy.eLbhX59K());
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.network_error_message));
            n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
            jqavh.onError(n1vNRFSd);
            return;
        }
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.GET, Gyx10a.eszJ2B0a.eLbhX59K(this.eszJ2B0a, LNd998w.VVpVRy.eLbhX59K()) + "&requestId=" + str, new UpiPluginCommonMapperStatusModel("", "", "", "", new UpiPluginCommonMapperStatusDetail("", "", "")), null, (HashMap) LNd998w.oZ7qYn(this.eszJ2B0a), "", new Response.Listener() { // from class: kk.LNd998w
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.yxejkub(this.njNibPNp, jqavh, aAnYcst, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: kk.N1vNRFSd
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.mTWLV(aAnYcst, this, jqavh, volleyError);
            }
        }, ""), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
    }
}
