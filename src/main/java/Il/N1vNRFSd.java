package Il;

import Ml.JQAVH;
import Ml.XbU7b;
import android.content.Context;
import android.webkit.URLUtil;
import com.google.gson.Gson;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.common.entity.shopping.CJRActionResponse;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundBodyModel;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundConsultViewV8;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundHeadModel;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p298jm.NUIvmoc;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public static N1vNRFSd ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ NUIvmoc gmzPK;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public AAnYcst(Ref.ObjectRef objectRef, NUIvmoc nUIvmoc) {
            this.vo5p9AUA = objectRef;
            this.gmzPK = nUIvmoc;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (N1vNRFSd.this.rjljd6i((Nl.RFQ3AA8) this.vo5p9AUA.element) || networkCustomError == null) {
                return;
            }
            this.gmzPK.eszJ2B0a(tag, networkCustomError, 1, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.gmzPK.eLbhX59K(tag, iJRPaytmDataModel, 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ NUIvmoc gmzPK;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public LNd998w(Ref.ObjectRef objectRef, NUIvmoc nUIvmoc) {
            this.vo5p9AUA = objectRef;
            this.gmzPK = nUIvmoc;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (N1vNRFSd.this.zPJpxWz((Nl.AAnYcst) this.vo5p9AUA.element) || networkCustomError == null) {
                return;
            }
            this.gmzPK.eszJ2B0a(tag, networkCustomError, 3, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.gmzPK.eLbhX59K(tag, iJRPaytmDataModel, 3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            N1vNRFSd n1vNRFSd = N1vNRFSd.ivfTYNl;
            if (n1vNRFSd != null) {
                return n1vNRFSd;
            }
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd(context);
            N1vNRFSd.ivfTYNl = n1vNRFSd2;
            return n1vNRFSd2;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: Il.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0084N1vNRFSd implements JQAVH {
        public final /* synthetic */ NUIvmoc gmzPK;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public C0084N1vNRFSd(Ref.ObjectRef objectRef, NUIvmoc nUIvmoc) {
            this.vo5p9AUA = objectRef;
            this.gmzPK = nUIvmoc;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (N1vNRFSd.this.rjljd6i((Nl.RFQ3AA8) this.vo5p9AUA.element) || networkCustomError == null) {
                return;
            }
            this.gmzPK.eszJ2B0a(tag, networkCustomError, 2, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.gmzPK.eLbhX59K(tag, iJRPaytmDataModel, 2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ NUIvmoc gmzPK;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public RFQ3AA8(Ref.ObjectRef objectRef, NUIvmoc nUIvmoc) {
            this.vo5p9AUA = objectRef;
            this.gmzPK = nUIvmoc;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (N1vNRFSd.this.rjljd6i((Nl.RFQ3AA8) this.vo5p9AUA.element)) {
                return;
            }
            NUIvmoc nUIvmoc = this.gmzPK;
            Intrinsics.checkNotNull(networkCustomError, "null cannot be cast to non-null type com.paytm.network.model.NetworkCustomError");
            nUIvmoc.eszJ2B0a(tag, networkCustomError, 0, obj);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.gmzPK.eLbhX59K(tag, iJRPaytmDataModel, 0);
        }
    }

    public N1vNRFSd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = "application/json";
        this.eLbhX59K = "Content-Type";
    }

    public final CJRImpsRefundModel dUI84() {
        CJRImpsRefundModel cJRImpsRefundModel = new CJRImpsRefundModel(new CJRImpsRefundHeadModel(), new CJRImpsRefundBodyModel());
        CJRImpsRefundHeadModel head = cJRImpsRefundModel.getHead();
        if (head != null) {
            head.setRequestId(Lx1jI.dhljW(this.eszJ2B0a));
        }
        CJRImpsRefundHeadModel head2 = cJRImpsRefundModel.getHead();
        if (head2 != null) {
            head2.setRequestTimestamp(String.valueOf(System.currentTimeMillis()));
        }
        CJRImpsRefundHeadModel head3 = cJRImpsRefundModel.getHead();
        if (head3 != null) {
            head3.setToken(VVpVRy.zDWsfFRp(this.eszJ2B0a));
        }
        CJRImpsRefundHeadModel head4 = cJRImpsRefundModel.getHead();
        if (head4 != null) {
            head4.setTokenType(SDKConstants.SSO);
        }
        CJRImpsRefundBodyModel body = cJRImpsRefundModel.getBody();
        if (body != null) {
            body.setChannelId(SDKConstants.APP);
        }
        return cJRImpsRefundModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [Nl.RFQ3AA8, T] */
    public void ivfTYNl(String tag, NUIvmoc callback, String str, Object obj) {
        CJRImpsRefundBodyModel body;
        CJRImpsRefundHeadModel head;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AL02fFI.gA0EO(this.eszJ2B0a)) {
            uYRSwDm(tag, callback, 1, obj);
            return;
        }
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.eszJ2B0a.sgXstV(), this.eszJ2B0a);
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            callback.eszJ2B0a(tag, new NetworkCustomError(), 1, obj);
            ZQB7k zQB7k = ZQB7k.eszJ2B0a;
            Context context = this.eszJ2B0a;
            zQB7k.z3luKc(context, p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_CTA_CANCEL, "", context.getResources().getString(Gyx10a.rc_msg_invalid_url));
            return;
        }
        CJRImpsRefundModel cJRImpsRefundModelDUI84 = dUI84();
        if (cJRImpsRefundModelDUI84 != null && (head = cJRImpsRefundModelDUI84.getHead()) != null) {
            head.setVersion(Lx1jI.aNB31q(this.eszJ2B0a));
        }
        if (cJRImpsRefundModelDUI84 != null && (body = cJRImpsRefundModelDUI84.getBody()) != null) {
            body.setUpiAccountId(str);
        }
        String json = new Gson().toJson(cJRImpsRefundModelDUI84);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        HashMap map = new HashMap();
        map.put(this.eLbhX59K, this.aXYSYCVY);
        objectRef.element = new Nl.RFQ3AA8(tag, strOsx7Pl0E, new AAnYcst(objectRef, callback), new CJRImpsRefundModel(), null, map, json, obj);
        if (Lx1jI.eGN7m5(this.eszJ2B0a)) {
            q1ORKN((Nl.RFQ3AA8) objectRef.element);
            Nl.LNd998w.zDWsfFRp(this.eszJ2B0a).eszJ2B0a((Nl.MY3jR) objectRef.element);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [Nl.AAnYcst, T] */
    public void oZ7qYn(String tag, NUIvmoc callback, String str, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AL02fFI.gA0EO(this.eszJ2B0a)) {
            uYRSwDm(tag, callback, 3, obj);
            return;
        }
        IJRPaytmDataModel cJRActionResponse = this.eszJ2B0a instanceof XbU7b ? new CJRActionResponse() : new CJROSActionResponseV2();
        HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(new HashMap(), this.eszJ2B0a);
        mapOsx7Pl0E.put(this.eLbhX59K, this.aXYSYCVY);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? aAnYcst = new Nl.AAnYcst(tag, str, new LNd998w(objectRef, callback), cJRActionResponse, mapOsx7Pl0E, obj);
        objectRef.element = aAnYcst;
        uTIfLNK0(aAnYcst);
        Nl.LNd998w.zDWsfFRp(this.eszJ2B0a).eszJ2B0a((Nl.MY3jR) objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [Nl.RFQ3AA8, T] */
    public void osx7Pl0E(String tag, NUIvmoc callback, CJROrderSummary cJROrderSummary, Object obj) throws JSONException {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AL02fFI.gA0EO(this.eszJ2B0a)) {
            uYRSwDm(tag, callback, 0, obj);
            return;
        }
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.eszJ2B0a.ydGaB1bU(), this.eszJ2B0a);
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            callback.eszJ2B0a(tag, new NetworkCustomError(), 0, obj);
            ZQB7k zQB7k = ZQB7k.eszJ2B0a;
            Context context = this.eszJ2B0a;
            zQB7k.z3luKc(context, p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_CTA_CANCEL, "", context.getResources().getString(Gyx10a.rc_msg_invalid_url));
            return;
        }
        HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(new HashMap(), this.eszJ2B0a);
        mapOsx7Pl0E.put(SFMiYa.CHANNEL_ID, SDKConstants.APP);
        mapOsx7Pl0E.put("device_id", Lx1jI.dhljW(this.eszJ2B0a));
        mapOsx7Pl0E.put("version", "2.0");
        mapOsx7Pl0E.put(ContactsConstant.USER_AGENT, "android");
        mapOsx7Pl0E.put(this.eLbhX59K, this.aXYSYCVY);
        JSONObject jSONObject = new JSONObject();
        Long lValueOf = null;
        jSONObject.put("orderId", cJROrderSummary != null ? cJROrderSummary.getId() : null);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        if (cJROrderSummary != null && (orderedCartList = cJROrderSummary.getOrderedCartList()) != null && (cJROrderedCart = orderedCartList.get(0)) != null) {
            lValueOf = Long.valueOf(cJROrderedCart.getId());
        }
        jSONObject2.put("itemId", lValueOf);
        jSONObject2.put("cancellationCharges", "0");
        jSONArray.put(jSONObject2);
        jSONObject.put("itemsInfo", jSONArray);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? rfq3aa8 = new Nl.RFQ3AA8(tag, strOsx7Pl0E, new RFQ3AA8(objectRef, callback), new CJRImpsRefundConsultViewV8(), null, mapOsx7Pl0E, jSONObject.toString(), obj);
        objectRef.element = rfq3aa8;
        q1ORKN(rfq3aa8);
        Nl.LNd998w.zDWsfFRp(this.eszJ2B0a).eszJ2B0a((Nl.MY3jR) objectRef.element);
    }

    public final void q1ORKN(Nl.RFQ3AA8 rfq3aa8) {
        String strIvfTYNl;
        Integer numValueOf = (rfq3aa8 == null || (strIvfTYNl = rfq3aa8.ivfTYNl()) == null) ? null : Integer.valueOf(Integer.parseInt(strIvfTYNl));
        if (numValueOf == null) {
            if (rfq3aa8 != null) {
                rfq3aa8.dUI84("1");
            }
        } else {
            int iIntValue = numValueOf.intValue() + 1;
            if (rfq3aa8 != null) {
                rfq3aa8.dUI84(String.valueOf(iIntValue));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [Nl.RFQ3AA8, T] */
    public void qLLw0g(String tag, NUIvmoc callback, String str, Object obj) {
        CJRImpsRefundBodyModel body;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AL02fFI.gA0EO(this.eszJ2B0a)) {
            uYRSwDm(tag, callback, 2, obj);
            return;
        }
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.eszJ2B0a.aNB31q(), this.eszJ2B0a);
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            callback.eszJ2B0a(tag, new NetworkCustomError(), 2, obj);
            ZQB7k zQB7k = ZQB7k.eszJ2B0a;
            Context context = this.eszJ2B0a;
            zQB7k.z3luKc(context, p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_CTA_CANCEL, "", context.getResources().getString(Gyx10a.rc_msg_invalid_url));
            return;
        }
        CJRImpsRefundModel cJRImpsRefundModelDUI84 = dUI84();
        if (cJRImpsRefundModelDUI84 != null && (body = cJRImpsRefundModelDUI84.getBody()) != null) {
            body.setAssetId(str);
        }
        String json = new Gson().toJson(cJRImpsRefundModelDUI84);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        HashMap map = new HashMap();
        map.put(this.eLbhX59K, this.aXYSYCVY);
        objectRef.element = new Nl.RFQ3AA8(tag, strOsx7Pl0E, new C0084N1vNRFSd(objectRef, callback), new CJRImpsRefundModel(), null, map, json, null, null, null, null, null, null, 0, 0, 32640, null);
        if (Lx1jI.eGN7m5(this.eszJ2B0a)) {
            q1ORKN((Nl.RFQ3AA8) objectRef.element);
            Nl.LNd998w.zDWsfFRp(this.eszJ2B0a).eszJ2B0a((Nl.MY3jR) objectRef.element);
        }
    }

    public final boolean rjljd6i(Nl.RFQ3AA8 rfq3aa8) {
        String strIvfTYNl;
        Integer numValueOf = (rfq3aa8 == null || (strIvfTYNl = rfq3aa8.ivfTYNl()) == null) ? null : Integer.valueOf(Integer.parseInt(strIvfTYNl));
        if (numValueOf == null || numValueOf.intValue() != 1) {
            return false;
        }
        q1ORKN(rfq3aa8);
        Nl.LNd998w.zDWsfFRp(this.eszJ2B0a).eszJ2B0a(rfq3aa8);
        return true;
    }

    public final void uTIfLNK0(Nl.AAnYcst aAnYcst) {
        String strIvfTYNl;
        Integer numValueOf = (aAnYcst == null || (strIvfTYNl = aAnYcst.ivfTYNl()) == null) ? null : Integer.valueOf(Integer.parseInt(strIvfTYNl));
        if (numValueOf == null) {
            if (aAnYcst != null) {
                aAnYcst.oZ7qYn("1");
            }
        } else {
            int iIntValue = numValueOf.intValue() + 1;
            if (aAnYcst != null) {
                aAnYcst.oZ7qYn(String.valueOf(iIntValue));
            }
        }
    }

    public final void uYRSwDm(String str, NUIvmoc nUIvmoc, Integer num, Object obj) {
        NetworkCustomError networkCustomError = new NetworkCustomError();
        networkCustomError.setAlertMessage(this.eszJ2B0a.getResources().getString(Gyx10a.no_internet));
        networkCustomError.setmAlertTitle(this.eszJ2B0a.getResources().getString(Gyx10a.no_connection));
        nUIvmoc.eszJ2B0a(str, networkCustomError, 0, obj);
    }

    public final boolean zPJpxWz(Nl.AAnYcst aAnYcst) {
        String strIvfTYNl;
        Integer numValueOf = (aAnYcst == null || (strIvfTYNl = aAnYcst.ivfTYNl()) == null) ? null : Integer.valueOf(Integer.parseInt(strIvfTYNl));
        if (numValueOf == null || numValueOf.intValue() != 1) {
            return false;
        }
        uTIfLNK0(aAnYcst);
        Nl.LNd998w.zDWsfFRp(this.eszJ2B0a).eszJ2B0a(aAnYcst);
        return true;
    }
}
