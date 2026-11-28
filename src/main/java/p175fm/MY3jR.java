package p175fm;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.CJRVolley;
import com.paytm.network.utils.ErrorUtility;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.QChIE25g;
import net.one97.paytm.recharge.common.utils.RFQ3AA8;
import net.one97.paytm.recharge.common.utils.UvR31Td;
import net.one97.paytm.recharge.common.utils.ZnYtB8l;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.model.CJRPersonalInsurance;
import net.one97.storefront.modal.StringResponseModel;
import org.json.JSONObject;
import p298jm.JQAVH;
import p451om.AAnYcst;
import p451om.LNd998w;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends Il.MY3jR implements JQAVH {
    public static final C1371MY3jR gmzPK = new C1371MY3jR(null);

    /* JADX INFO: renamed from: fm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1371MY3jR extends ZnYtB8l {

        /* JADX INFO: renamed from: fm.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1372MY3jR extends FunctionReferenceImpl implements Function1 {
            public static final C1372MY3jR INSTANCE = new C1372MY3jR();

            public C1372MY3jR() {
                super(1, MY3jR.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MY3jR invoke(Context p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                return new MY3jR(p10);
            }
        }

        public /* synthetic */ C1371MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1371MY3jR() {
            super(C1372MY3jR.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // p298jm.JQAVH
    public void cn2fu(String tag, String orderId, String extraQueryParams, Ml.JQAVH responseListener, Object obj) {
        LNd998w lNd998wRjljd6i;
        LNd998w lNd998wRjljd6i2;
        LNd998w lNd998wRjljd6i3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(extraQueryParams, "extraQueryParams");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        String strKOOHmYh = gTMLoader.kOOHmYh(orderId);
        if (strKOOHmYh == null) {
            strKOOHmYh = "";
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("getOrderDetailResponse called " + ((Object) strKOOHmYh));
        if (!URLUtil.isValidUrl(strKOOHmYh)) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            cJRRechargeUtilities.debugLog("getOrderDetailResponse: url is not valid " + ((Object) strKOOHmYh));
            responseListener.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        String sSOToken = cJRRechargeUtilities.getSSOToken(osx7Pl0E());
        if (TextUtils.isEmpty(sSOToken)) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i2 = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i2.q1ORKN(ErrorUtility.AUTH);
            }
            cJRRechargeUtilities.debugLog("getOrderDetailResponse: ssoToken is empty");
            responseListener.pz7TsV(tag, 0, null, new RFQ3AA8(), obj);
            return;
        }
        if (!Lx1jI.eGN7m5(osx7Pl0E())) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i3 = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i3.q1ORKN("NO_CONNECTION");
            }
            cJRRechargeUtilities.debugLog("getOrderDetailResponse: No Internet connection found");
            responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
            return;
        }
        String str = ((Object) (((Object) Bv3FS.osx7Pl0E(strKOOHmYh, osx7Pl0E())) + extraQueryParams)) + SFMiYa.ORDER_HISTORY_URL;
        HashMap map = new HashMap();
        map.put("sso_token", sSOToken);
        cJRRechargeUtilities.debugLog("getOrderDetailResponse: CJRRechargeGetRequest called");
        Nl.AAnYcst aAnYcst = new Nl.AAnYcst(tag, str, responseListener, new CJROrderSummary(), map, obj);
        aAnYcst.oZ7qYn("order_detail_request");
        if (!gTMLoader.aXYSYCVY()) {
            aAnYcst.dUI84(false);
            zPJpxWz(str);
        }
        Nl.LNd998w.zDWsfFRp(osx7Pl0E()).eszJ2B0a(aAnYcst);
    }

    @Override // p298jm.JQAVH
    public void oG3PNj(String tag, Ml.JQAVH onSuccess, Object obj) {
        LNd998w lNd998wRjljd6i;
        LNd998w lNd998wRjljd6i2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        String strYxejkub = gTMLoader.yxejkub();
        if (strYxejkub == null) {
            strYxejkub = "";
        }
        if (!URLUtil.isValidUrl(strYxejkub)) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            onSuccess.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        if (!Lx1jI.eGN7m5(osx7Pl0E())) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i2 = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i2.q1ORKN("NO_CONNECTION");
            }
            onSuccess.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
            return;
        }
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(strYxejkub, osx7Pl0E());
        Nl.AAnYcst aAnYcst = new Nl.AAnYcst(tag, strOsx7Pl0E, onSuccess, new CJRContributionData(), null, obj, 5000, 0);
        aAnYcst.oZ7qYn("fetch_total_contribution");
        if (!gTMLoader.aXYSYCVY()) {
            aAnYcst.dUI84(false);
            zPJpxWz(strOsx7Pl0E);
        }
        Nl.LNd998w.zDWsfFRp(osx7Pl0E()).eszJ2B0a(aAnYcst);
    }

    @Override // p298jm.JQAVH
    public void rCZ0V(String tag, Ml.JQAVH responseListener, String url, String productMasterNumber, String productMasterId, String rechargeMasterPrice, CJROrderedCart masterProduct, Object obj) {
        LNd998w lNd998wRjljd6i;
        LNd998w lNd998wRjljd6i2;
        LNd998w lNd998wRjljd6i3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(productMasterNumber, "productMasterNumber");
        Intrinsics.checkNotNullParameter(productMasterId, "productMasterId");
        Intrinsics.checkNotNullParameter(rechargeMasterPrice, "rechargeMasterPrice");
        Intrinsics.checkNotNullParameter(masterProduct, "masterProduct");
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        if (!URLUtil.isValidUrl(url)) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            responseListener.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        String sSOToken = CJRRechargeUtilities.INSTANCE.getSSOToken(osx7Pl0E());
        if (TextUtils.isEmpty(sSOToken)) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i2 = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i2.q1ORKN(ErrorUtility.AUTH);
            }
            responseListener.pz7TsV(tag, 0, null, new RFQ3AA8(), obj);
            return;
        }
        if (!Lx1jI.eGN7m5(osx7Pl0E())) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i3 = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i3.q1ORKN("NO_CONNECTION");
            }
            responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
            return;
        }
        map.put("Content-Type", "application/json");
        map.put("sso_token", sSOToken);
        try {
            jSONObject.put("vertical_id", masterProduct.getVerticalId());
            jSONObject.put("merchant_id", masterProduct.getMerchantId());
            jSONObject.put("operator", masterProduct.getProductDetail().getAttributes().getOperatorName());
            jSONObject.put("service", masterProduct.getProductDetail().getAttributes().getService());
            jSONObject.put(SFMiYa.PAYTYPE_KEY_INSURANCE, masterProduct.getProductDetail().getAttributes().getPaytype());
            jSONObject.put("brand", masterProduct.getProductDetail().getBrandName());
        } catch (Throwable unused) {
        }
        Nl.LNd998w.zDWsfFRp(osx7Pl0E()).eszJ2B0a(new Nl.RFQ3AA8(tag, Lx1jI.eLbhX59K(osx7Pl0E(), url + "&channel=android"), responseListener, new CJRPersonalInsurance(), null, map, AL02fFI.eImdmIyv(osx7Pl0E(), productMasterNumber, productMasterId, rechargeMasterPrice, null, jSONObject), obj));
    }

    public final void zPJpxWz(String str) {
        try {
            CJRVolley.getRequestQueue(osx7Pl0E()).getCache().remove(str);
        } catch (Throwable unused) {
        }
    }

    @Override // p298jm.JQAVH
    public void jAM6dcNA(String str, String categoryId, Ml.JQAVH onSuccess, Object obj) {
        LNd998w lNd998wRjljd6i;
        LNd998w lNd998wRjljd6i2;
        LNd998w lNd998wRjljd6i3;
        Intrinsics.checkNotNullParameter(str, lqJkkIVotwJU.vmfFQMtLfIpU);
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        String strUYRSwDm = GTMLoader.eszJ2B0a.uYRSwDm(categoryId);
        if (!URLUtil.isValidUrl(strUYRSwDm)) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            onSuccess.pz7TsV(str, 0, null, new QChIE25g(), obj);
            return;
        }
        if (!Lx1jI.eGN7m5(osx7Pl0E())) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i2 = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i2.q1ORKN("NO_CONNECTION");
            }
            onSuccess.pz7TsV(str, 0, null, new UvR31Td(false, 1, null), obj);
            return;
        }
        String sSOToken = CJRRechargeUtilities.INSTANCE.getSSOToken(osx7Pl0E());
        if (TextUtils.isEmpty(sSOToken)) {
            if ((obj instanceof AAnYcst) && (lNd998wRjljd6i3 = ((AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i3.q1ORKN(ErrorUtility.AUTH);
            }
            onSuccess.pz7TsV(str, 0, null, new RFQ3AA8(), obj);
            return;
        }
        String strELbhX59K = Lx1jI.eLbhX59K(osx7Pl0E(), strUYRSwDm);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", sSOToken);
        Nl.RFQ3AA8 rfq3aa8 = new Nl.RFQ3AA8(str, strELbhX59K, onSuccess, new StringResponseModel(), null, map, null, null, null, null, null, null, obj, 60000, 0, 4048, null);
        rfq3aa8.dUI84("fetch_sf_nav_items");
        Nl.LNd998w.zDWsfFRp(osx7Pl0E()).eszJ2B0a(rfq3aa8);
    }
}
