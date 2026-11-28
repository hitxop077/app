package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Ml.JQAVH {
        public final /* synthetic */ p298jm.GU39Hcg dNE3s;
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ p298jm.U080F njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ Ml.JQAVH vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Handler xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.recharge.common.utils.EY5bX$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1954MY3jR implements Runnable {
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ Object vo5p9AUA;

            public RunnableC1954MY3jR(String str, Object obj) {
                this.njNibPNp = str;
                this.vo5p9AUA = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.njNibPNp;
                MY3jR mY3jR = MY3jR.this;
                EY5bX.zDWsfFRp(str, mY3jR.fdmP9GD, mY3jR.vskcqLTQ, mY3jR.pz7TsV, mY3jR.vo5p9AUA, mY3jR.njNibPNp, mY3jR.dNE3s, mY3jR.xINpNt2d, mY3jR.gmzPK + 1, this.vo5p9AUA);
            }
        }

        public MY3jR(p298jm.U080F u080f, Ml.JQAVH jqavh, int i10, int i11, Handler handler, Context context, String str, String str2, p298jm.GU39Hcg gU39Hcg) {
            this.njNibPNp = u080f;
            this.vo5p9AUA = jqavh;
            this.gmzPK = i10;
            this.zYD7SXW6 = i11;
            this.xINpNt2d = handler;
            this.fdmP9GD = context;
            this.vskcqLTQ = str;
            this.pz7TsV = str2;
            this.dNE3s = gU39Hcg;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Ml.JQAVH jqavh = this.vo5p9AUA;
            if (jqavh != null) {
                jqavh.pz7TsV(str, 0, null, networkCustomError, obj);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJROrderSummary)) {
                Ml.JQAVH jqavh = this.vo5p9AUA;
                if (jqavh != null) {
                    jqavh.pz7TsV(str, 0, null, new NetworkCustomError("Response is Empty"), obj);
                    return;
                }
                return;
            }
            if (this.njNibPNp.jeZdGEk(iJRPaytmDataModel)) {
                this.vo5p9AUA.sisiEl(str, iJRPaytmDataModel, obj);
                return;
            }
            if (this.gmzPK < this.zYD7SXW6) {
                this.xINpNt2d.postDelayed(new RunnableC1954MY3jR(str, obj), SprintConfig.DEFAULT_CACHE_TIMEOUT);
            } else {
                p298jm.GU39Hcg gU39Hcg = this.dNE3s;
                if (gU39Hcg != null) {
                    gU39Hcg.jac3rpKK(iJRPaytmDataModel);
                }
            }
            CJRRechargeUtilities.INSTANCE.debugLog(EY5bX.class.getSimpleName() + "Valid Order Response: Retry - " + this.gmzPK);
        }
    }

    public static /* synthetic */ Unit aXYSYCVY(StringBuilder sb2) {
        sb2.append("http://demo2348773.mockable.io/order/");
        return Unit.INSTANCE;
    }

    public static void dUI84(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            CJRRechargeUtilities.INSTANCE.getCategoryIdUrl().put(str, str2);
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        CJRRechargeUtilities.INSTANCE.getCategoryIdUrlType().put(str, str3);
    }

    public static void eLbhX59K(String str, Context context, String str2, final String str3, Ml.JQAVH jqavh, p298jm.U080F u080f, p298jm.GU39Hcg gU39Hcg, Handler handler, int i10, int i11, Object obj) {
        String str4;
        if (context == null) {
            return;
        }
        final StringBuilder sb2 = new StringBuilder();
        JQAVH.eLbhX59K(new Function0() { // from class: net.one97.paytm.recharge.common.utils.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EY5bX.aXYSYCVY(sb2);
            }
        }, new Function0() { // from class: net.one97.paytm.recharge.common.utils.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EY5bX.eszJ2B0a(sb2, str3);
            }
        });
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            jqavh.pz7TsV(str, 0, null, new NetworkCustomError("Request URL is Empty"), obj);
            return;
        }
        if (TextUtils.isEmpty(CJRRechargeUtilities.INSTANCE.getSSOToken(context))) {
            jqavh.pz7TsV(str, 0, null, new NetworkCustomError("Request SSO is Empty"), obj);
            return;
        }
        String strOsx7Pl0E = p497q7.Bv3FS.osx7Pl0E(string, context);
        if ("Payment".equalsIgnoreCase(str2) && p497q7.SFMiYa.PAYTM_AUTOMATIC.equalsIgnoreCase(str2)) {
            str4 = strOsx7Pl0E + p497q7.SFMiYa.ORDER_HISTORY_URL;
        } else {
            str4 = strOsx7Pl0E + p497q7.SFMiYa.ORDER_HISTORY_URL;
        }
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(context));
        Nl.AAnYcst aAnYcst = new Nl.AAnYcst(str, str4, new MY3jR(u080f, jqavh, i10, i11, handler, context, str2, str3, gU39Hcg), new CJROrderSummary(), map, obj);
        aAnYcst.oZ7qYn("order_detail_request");
        Nl.LNd998w.zDWsfFRp(context).eszJ2B0a(aAnYcst);
    }

    public static /* synthetic */ Unit eszJ2B0a(StringBuilder sb2, String str) {
        sb2.append(GTMLoader.eszJ2B0a.kOOHmYh(str));
        return Unit.INSTANCE;
    }

    public static boolean ivfTYNl(Context context) {
        try {
            String strBsO5Vo = CWlPQz9u.eLbhX59K(context.getApplicationContext()).bsO5Vo("sso_token=", "", true);
            return strBsO5Vo != "" && strBsO5Vo.length() > 0;
        } catch (Exception unused) {
        }
    }

    public static NetworkCustomError osx7Pl0E(NetworkCustomError networkCustomError, NetworkCustomError networkCustomError2) {
        networkCustomError.setAlertMessage(networkCustomError2.getAlertMessage());
        networkCustomError.setmAlertTitle(networkCustomError2.getAlertTitle());
        networkCustomError.setUrl(networkCustomError2.getUrl());
        networkCustomError.setNetworkResponse(networkCustomError2.getNetworkResponse());
        networkCustomError.setErrorType(networkCustomError2.getErrorType());
        networkCustomError.setUniqueReference(networkCustomError2.getUniqueReference());
        return networkCustomError;
    }

    public static void zDWsfFRp(String str, Context context, String str2, String str3, Ml.JQAVH jqavh, p298jm.U080F u080f, p298jm.GU39Hcg gU39Hcg, Handler handler, int i10, Object obj) {
        eLbhX59K(str, context, str2, str3, jqavh, u080f, gU39Hcg, handler, i10, 3, obj);
    }
}
