package p204gk;

import Ac.RFQ3AA8;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.RNKsLmd;
import p235hk.CreateMapperInitModel;
import p235hk.CreateMapperStatusModel;
import p235hk.InitRespDetails;
import p363lp.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static volatile W7Cnq5 oZ7qYn;
    public Handler aXYSYCVY;
    public int eLbhX59K;
    public final Context eszJ2B0a;
    public long ivfTYNl;
    public int zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd.AAnYcst {
        public final /* synthetic */ JQAVH eszJ2B0a;

        public AAnYcst(JQAVH jqavh) {
            this.eszJ2B0a = jqavh;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void aXYSYCVY(SFMiYa sFMiYa, RNKsLmd.MY3jR mY3jR) {
            if (sFMiYa instanceof CreateMapperStatusModel) {
                this.eszJ2B0a.eszJ2B0a(((CreateMapperStatusModel) sFMiYa).getRespDetails());
            }
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void eszJ2B0a(N1vNRFSd n1vNRFSd, RNKsLmd.MY3jR mY3jR) {
            this.eszJ2B0a.onError(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Context context) {
            W7Cnq5 w7Cnq5;
            Intrinsics.checkNotNullParameter(context, "context");
            W7Cnq5 w7Cnq6 = W7Cnq5.oZ7qYn;
            if (w7Cnq6 != null) {
                return w7Cnq6;
            }
            synchronized (this) {
                w7Cnq5 = W7Cnq5.oZ7qYn;
                if (w7Cnq5 == null) {
                    w7Cnq5 = new W7Cnq5(context, null);
                    W7Cnq5.oZ7qYn = w7Cnq5;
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

    public static final void bsO5Vo(W7Cnq5 w7Cnq5, JQAVH jqavh, CreateMapperInitModel createMapperInitModel, String str, String str2, String str3) {
        int i10 = w7Cnq5.eLbhX59K;
        w7Cnq5.eLbhX59K = i10 - 1;
        if (i10 > 0) {
            w7Cnq5.c1pvtY(jqavh, createMapperInitModel.getRequestId(), str, str2, str3);
        } else {
            jqavh.onError(new N1vNRFSd());
        }
    }

    public static final void eImdmIyv(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, String str2, String str3, String str4, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof CreateMapperStatusModel) {
            w7Cnq5.jAM6dcNA((CreateMapperStatusModel) iJRPaytmDataModel, jqavh, str, str2, str3, str4);
        }
    }

    public static final void mK94T(JQAVH jqavh, VolleyError volleyError) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        if ((volleyError != null ? volleyError.networkResponse : null) == null || !Gyx10a.ydGaB1bU(String.valueOf(volleyError.networkResponse.statusCode))) {
            jqavh.onError(n1vNRFSd);
        } else {
            n1vNRFSd.setmErrorCode("401");
            jqavh.onError(n1vNRFSd);
        }
    }

    public static final void qLLw0g(W7Cnq5 w7Cnq5, String str, String str2, JQAVH jqavh, String str3, String str4, VolleyError volleyError) {
        if (UpiGTMLoader.pv6OM().iqeJCB()) {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            if (rNKsLmd.qLLw0g(volleyError instanceof N1vNRFSd ? (N1vNRFSd) volleyError : null)) {
                List listDUI84 = rNKsLmd.dUI84();
                if (listDUI84 != null) {
                    w7Cnq5.rtsRj(listDUI84, str, str2, jqavh, str3, str4);
                    return;
                }
                Intrinsics.checkNotNull(volleyError, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
                N1vNRFSd n1vNRFSd = (N1vNRFSd) volleyError;
                n1vNRFSd.setUrl(LNd998w.SFMiYa.zDWsfFRp());
                jqavh.onError(n1vNRFSd);
                return;
            }
        }
        Intrinsics.checkNotNull(volleyError, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
        N1vNRFSd n1vNRFSd2 = (N1vNRFSd) volleyError;
        n1vNRFSd2.setUrl(LNd998w.SFMiYa.zDWsfFRp());
        jqavh.onError(n1vNRFSd2);
    }

    public static final void uTIfLNK0(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, String str2, String str3, String str4) {
        w7Cnq5.c1pvtY(jqavh, str, str2, str3, str4);
    }

    public static final void zPJpxWz(W7Cnq5 w7Cnq5, JQAVH jqavh, String str, String str2, String str3, IJRPaytmDataModel iJRPaytmDataModel) {
        w7Cnq5.rJCQt16(iJRPaytmDataModel, jqavh, str, str2, str3);
    }

    public final void c1pvtY(final JQAVH jqavh, final String str, final String str2, final String str3, final String str4) {
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            jqavh.onError(new N1vNRFSd());
            return;
        }
        String strYxejkub = yxejkub(str);
        HashMap mapUYRSwDm = uYRSwDm();
        Map mapELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.GET, strYxejkub, new CreateMapperStatusModel(null, null, 3, null), (HashMap) mapELbhX59K, mapUYRSwDm, null, new Response.Listener() { // from class: gk.LNd998w
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.eImdmIyv(this.njNibPNp, jqavh, str, str2, str3, str4, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: gk.N1vNRFSd
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.mK94T(jqavh, volleyError);
            }
        }, ""), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void jAM6dcNA(CreateMapperStatusModel createMapperStatusModel, JQAVH jqavh, String str, String str2, String str3, String str4) {
        if (StringsKt.equals(createMapperStatusModel.getStatus(), "SUCCESS", true) && createMapperStatusModel.getRespDetails() != null) {
            jqavh.eszJ2B0a(createMapperStatusModel);
            return;
        }
        if (Intrinsics.areEqual(str4, "PORT") && StringsKt.equals(createMapperStatusModel.getStatus(), "SUCCESS", true)) {
            jqavh.eszJ2B0a(createMapperStatusModel);
            return;
        }
        if (StringsKt.equals(createMapperStatusModel.getStatus(), "PENDING", true) && Intrinsics.areEqual(createMapperStatusModel.getRespCode(), "106")) {
            q1ORKN(str, jqavh, str2, str3, str4);
            return;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setmErrorCode(createMapperStatusModel.getRespCode());
        n1vNRFSd.setAlertMessage(createMapperStatusModel.getRespMessage());
        jqavh.onError(n1vNRFSd);
    }

    public final void mTWLV(List list, CreateMapperInitModel createMapperInitModel, JQAVH jqavh, String str, String str2, String str3) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = RNKsLmd.eszJ2B0a.dUI84();
        }
        List list3 = list;
        if (list3 != null) {
            rtsRj(list3, str2, str, jqavh, createMapperInitModel.getRequestId(), str3);
        }
    }

    public final void n84TFkA9(final CreateMapperInitModel createMapperInitModel, final JQAVH jqavh, final String str, final String str2, final String str3) {
        if (!StringsKt.equals(createMapperInitModel.getStatus(), "PENDING", true) || !Intrinsics.areEqual(createMapperInitModel.getRespCode(), "106")) {
            if (StringsKt.equals(createMapperInitModel.getStatus(), "SUCCESS", true) && Intrinsics.areEqual(createMapperInitModel.getRespCode(), "0")) {
                jqavh.eszJ2B0a(createMapperInitModel);
                return;
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(createMapperInitModel.getRespCode());
            n1vNRFSd.setAlertMessage(createMapperInitModel.getRespMessage());
            jqavh.onError(n1vNRFSd);
            return;
        }
        InitRespDetails respDetails = createMapperInitModel.getRespDetails();
        this.ivfTYNl = respDetails != null ? respDetails.getPollingTimeMilliSec() : 0L;
        InitRespDetails respDetails2 = createMapperInitModel.getRespDetails();
        int maxRetriesInt = respDetails2 != null ? respDetails2.getMaxRetriesInt() : 0;
        this.eLbhX59K = maxRetriesInt;
        this.zDWsfFRp = maxRetriesInt;
        Handler handler = this.aXYSYCVY;
        if (handler != null) {
            Runnable runnable = new Runnable() { // from class: gk.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.bsO5Vo(this.njNibPNp, jqavh, createMapperInitModel, str, str2, str3);
                }
            };
            InitRespDetails respDetails3 = createMapperInitModel.getRespDetails();
            handler.postDelayed(runnable, respDetails3 != null ? respDetails3.getInitialDelayMilliSec() : 0L);
        }
    }

    public final boolean oyaOvpOs(InitRespDetails initRespDetails) {
        String pollTime = initRespDetails != null ? initRespDetails.getPollTime() : null;
        if (pollTime == null || pollTime.length() == 0) {
            return true;
        }
        String initialDelay = initRespDetails != null ? initRespDetails.getInitialDelay() : null;
        if (initialDelay == null || initialDelay.length() == 0) {
            return true;
        }
        String maxRetries = initRespDetails != null ? initRespDetails.getMaxRetries() : null;
        return maxRetries == null || maxRetries.length() == 0;
    }

    public final void q1ORKN(final String str, final JQAVH jqavh, final String str2, final String str3, final String str4) {
        int i10 = this.eLbhX59K;
        this.eLbhX59K = i10 - 1;
        if (i10 > 0) {
            Handler handler = this.aXYSYCVY;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: gk.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.uTIfLNK0(this.njNibPNp, jqavh, str, str2, str3, str4);
                    }
                }, this.ivfTYNl);
                return;
            }
            return;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setmErrorCode("106");
        n1vNRFSd.setAlertMessage("Polling exceeded");
        jqavh.onError(n1vNRFSd);
    }

    public final void rJCQt16(IJRPaytmDataModel iJRPaytmDataModel, JQAVH jqavh, String str, String str2, String str3) {
        if (!(iJRPaytmDataModel instanceof CreateMapperInitModel)) {
            sMxPLer(jqavh);
            return;
        }
        if (!UpiGTMLoader.pv6OM().iqeJCB()) {
            n84TFkA9((CreateMapperInitModel) iJRPaytmDataModel, jqavh, str2, str, str3);
            return;
        }
        W7Cnq5 w7Cnq5 = this;
        CreateMapperInitModel createMapperInitModel = (CreateMapperInitModel) iJRPaytmDataModel;
        InitRespDetails respDetails = createMapperInitModel.getRespDetails();
        List<Integer> pollIntervalList = respDetails != null ? respDetails.getPollIntervalList() : null;
        if (Intrinsics.areEqual(createMapperInitModel.getStatus(), "FAILURE")) {
            w7Cnq5 = this;
        } else {
            List<Integer> list = pollIntervalList;
            if ((list != null && !list.isEmpty()) || !oyaOvpOs(createMapperInitModel.getRespDetails())) {
                w7Cnq5.mTWLV(pollIntervalList, createMapperInitModel, jqavh, str, str2, str3);
                return;
            }
        }
        w7Cnq5.n84TFkA9(createMapperInitModel, jqavh, str2, str, str3);
    }

    public final void rjljd6i(final JQAVH callback, String vpa, final String str, final String str2, final String operationType) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setUrl(LNd998w.SFMiYa.zDWsfFRp());
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.network_error_message));
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        final String strZ3luKc = gyx10a.z3luKc();
        String strELbhX59K = gyx10a.eLbhX59K(this.eszJ2B0a, LNd998w.SFMiYa.zDWsfFRp());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strELbhX59K);
        sb2.append("?requestId=" + strZ3luKc);
        sb2.append("&timestamp=" + System.currentTimeMillis());
        sb2.append("&fetchNewPollConfig=" + UpiGTMLoader.pv6OM().iqeJCB());
        String string = sb2.toString();
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(CJRCommonNetworkCall.MethodType.POST, string, new CreateMapperInitModel("", "", null, "", ""), (HashMap) LNd998w.SFMiYa.aXYSYCVY(this.eszJ2B0a), (HashMap) mapOZ7qYn, LNd998w.SFMiYa.eszJ2B0a(gyx10a.eImdmIyv(this.eszJ2B0a), RFQ3AA8.GTM_KEY_MOBILE, operationType, vpa), new Response.Listener() { // from class: gk.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.zPJpxWz(this.njNibPNp, callback, str, str2, operationType, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: gk.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.qLLw0g(this.njNibPNp, str2, str, callback, strZ3luKc, operationType, volleyError);
            }
        }, str2), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public final void rtsRj(List list, String str, String str2, JQAVH jqavh, String str3, String str4) {
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        AAnYcst aAnYcst = new AAnYcst(jqavh);
        Context context = this.eszJ2B0a;
        String strYxejkub = yxejkub(str3);
        HashMap mapUYRSwDm = uYRSwDm();
        Map mapELbhX59K = LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        rNKsLmd.zPJpxWz(list, aAnYcst, str, context, strYxejkub, mapUYRSwDm, (HashMap) mapELbhX59K, null, new CreateMapperStatusModel(null, null, 3, null));
    }

    public final void sMxPLer(JQAVH jqavh) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(GU39Hcg.upi_some_went_wrong));
        n1vNRFSd.setUrl(LNd998w.SFMiYa.zDWsfFRp());
        jqavh.onError(n1vNRFSd);
    }

    public final HashMap uYRSwDm() {
        Map mapOZ7qYn = LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        return (HashMap) mapOZ7qYn;
    }

    public final String yxejkub(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(LNd998w.SFMiYa.eLbhX59K());
        sb2.append("?requestId=" + str);
        return sb2.toString();
    }

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = new Handler(Looper.getMainLooper());
    }
}
