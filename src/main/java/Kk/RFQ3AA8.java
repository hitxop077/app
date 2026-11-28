package Kk;

import android.content.Context;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.model.UpiPluginSetPrimaryBankAccountDataModel;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p363lp.GU39Hcg;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static volatile RFQ3AA8 zDWsfFRp;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(Context context) {
            RFQ3AA8 rfq3aa8;
            Intrinsics.checkNotNullParameter(context, "context");
            RFQ3AA8 rfq3aa9 = RFQ3AA8.zDWsfFRp;
            if (rfq3aa9 != null) {
                return rfq3aa9;
            }
            synchronized (this) {
                rfq3aa8 = RFQ3AA8.zDWsfFRp;
                if (rfq3aa8 == null) {
                    rfq3aa8 = new RFQ3AA8(context, null);
                    RFQ3AA8.zDWsfFRp = rfq3aa8;
                }
            }
            return rfq3aa8;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void dUI84(RFQ3AA8 rfq3aa8, Ref.ObjectRef objectRef, JQAVH jqavh, VolleyError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        N1vNRFSd n1vNRFSd = new N1vNRFSd(error.networkResponse);
        n1vNRFSd.setmErrorCode(String.valueOf(error.networkResponse.statusCode));
        n1vNRFSd.setAlertMessage(rfq3aa8.eszJ2B0a.getString(GU39Hcg.time_out_error_message));
        n1vNRFSd.setUrl((String) objectRef.element);
        jqavh.onError(n1vNRFSd);
    }

    public static final void osx7Pl0E(JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof UpiPluginSetPrimaryBankAccountDataModel) {
            jqavh.eszJ2B0a((UpiPluginSetPrimaryBankAccountDataModel) iJRPaytmDataModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.String] */
    public final void ivfTYNl(final JQAVH callback, List accountRefIds) {
        String json;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(accountRefIds, "accountRefIds");
        if (!Gyx10a.sVizei(this.eszJ2B0a)) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode(SFMiYa.NETWORK_ERROR_CODE);
            callback.onError(n1vNRFSd);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Pk.MY3jR.XbU7b.aXYSYCVY(this.eszJ2B0a);
        Map mapQLLw0g = LNd998w.qLLw0g(this.eszJ2B0a);
        Map mapEszJ2B0a = Pk.MY3jR.XbU7b.eszJ2B0a(this.eszJ2B0a);
        try {
            json = new Gson().toJson(MapsKt.mapOf(TuplesKt.to("accountRefIds", accountRefIds)));
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            json = "";
        }
        String str = json;
        objectRef.element = ZTkvew3.aXYSYCVY(this.eszJ2B0a, (String) objectRef.element);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        T element = objectRef.element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, this.eszJ2B0a, new U080F(methodType, (String) element, new UpiPluginSetPrimaryBankAccountDataModel(null, null, 3, null), (HashMap) mapEszJ2B0a, (HashMap) mapQLLw0g, str, new Response.Listener() { // from class: Kk.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                RFQ3AA8.osx7Pl0E(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Kk.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                RFQ3AA8.dUI84(this.njNibPNp, objectRef, callback, volleyError);
            }
        }, ""), null, null, 0, 0, false, false, null, null, 1020, null);
    }

    public RFQ3AA8(Context context) {
        this.eszJ2B0a = context;
    }
}
