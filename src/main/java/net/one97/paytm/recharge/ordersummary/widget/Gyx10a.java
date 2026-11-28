package net.one97.paytm.recharge.ordersummary.widget;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRActionResponse;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundConsultViewV8;
import net.one97.paytm.recharge.model.imps.CJRRefundConsultViewV8;
import org.json.JSONException;
import org.json.JSONObject;
import p298jm.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Gyx10a implements DialogInterface.OnClickListener, AXWzg4r {
    public static final MY3jR pz7TsV = new MY3jR(null);
    public ProgressDialog fdmP9GD;
    public String gmzPK;
    public Context njNibPNp;
    public CJROrderSummary vo5p9AUA;
    public p329km.W7Cnq5 vskcqLTQ;
    public Ml.XbU7b xINpNt2d;
    public Ml.JQAVH zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.JQAVH {
        public AAnYcst() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Ml.XbU7b xbU7bZDWsfFRp;
            Intrinsics.checkNotNullParameter(tag, "tag");
            Gyx10a.this.ivfTYNl();
            if (networkCustomError == null || (xbU7bZDWsfFRp = Gyx10a.this.zDWsfFRp()) == null) {
                return;
            }
            xbU7bZDWsfFRp.mTWLV(networkCustomError);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Gyx10a.this.ivfTYNl();
            Ml.XbU7b xbU7bZDWsfFRp = Gyx10a.this.zDWsfFRp();
            if (xbU7bZDWsfFRp != null) {
                Intrinsics.checkNotNull(iJRPaytmDataModel);
                xbU7bZDWsfFRp.onResponse(iJRPaytmDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(CJROrderSummary orderSummary) {
            CJROrderedCart cJROrderedCart;
            CJROrderedCart cJROrderedCart2;
            CJROrderSummaryProductDetail productDetail;
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            try {
                ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
                String productType = (orderedCartList == null || (cJROrderedCart2 = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart2.getProductDetail()) == null) ? null : productDetail.getProductType();
                ArrayList<CJROrderedCart> orderedCartList2 = orderSummary.getOrderedCartList();
                if (StringsKt.equals("Failed", (orderedCartList2 == null || (cJROrderedCart = orderedCartList2.get(0)) == null) ? null : cJROrderedCart.getStatus(), true)) {
                    Boolean boolValueOf = productType != null ? Boolean.valueOf(StringsKt.equals(productType, "Recharge", true)) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    if (!boolValueOf.booleanValue()) {
                        Boolean boolValueOf2 = productType != null ? Boolean.valueOf(StringsKt.equals(productType, Qq2TyU2J.eszJ2B0a, true)) : null;
                        Intrinsics.checkNotNull(boolValueOf2);
                        if (boolValueOf2.booleanValue()) {
                        }
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            return false;
        }

        public final boolean eszJ2B0a(CJROrderSummary orderSummary) {
            int i10;
            String fulfillmentResponse;
            CJROrderedCart cJROrderedCart;
            CJRFullFillmentObject fullFillmentOject;
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            try {
                ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
                if (orderedCartList == null || (cJROrderedCart = orderedCartList.get(0)) == null || (fullFillmentOject = cJROrderedCart.getFullFillmentOject()) == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                    fulfillmentResponse = "";
                }
                String strOptString = new JSONObject(fulfillmentResponse).optString("in_code", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                i10 = Integer.parseInt(strOptString);
            } catch (JSONException unused) {
                i10 = 0;
            }
            return i10 == 10 || i10 == 17 || i10 == 2000 || i10 == 3000;
        }

        public MY3jR() {
        }
    }

    public Gyx10a(Context context, CJROrderSummary cJROrderSummary, String str, Ml.JQAVH responseListener, Ml.XbU7b ijrrechargelistener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(ijrrechargelistener, "ijrrechargelistener");
        this.njNibPNp = context;
        this.vo5p9AUA = cJROrderSummary;
        this.gmzPK = str;
        this.zYD7SXW6 = responseListener;
        this.xINpNt2d = ijrrechargelistener;
    }

    private final void osx7Pl0E() {
        String string = p237hm.AAnYcst.Companion.EnumC1400MY3jR.PROCESSING.toString();
        CJROrderSummary cJROrderSummary = this.vo5p9AUA;
        if (StringsKt.equals(string, cJROrderSummary != null ? cJROrderSummary.getPaymentStatus() : null, true) || this.gmzPK == null) {
            return;
        }
        q1ORKN();
        Nl.LNd998w.zDWsfFRp(this.njNibPNp).eszJ2B0a(new Nl.AAnYcst("fetch_hit_cancel_api", this.gmzPK, new AAnYcst(), new CJRActionResponse(), p497q7.Lx1jI.osx7Pl0E(new HashMap(), this.njNibPNp), p481pm.AAnYcst.eszJ2B0a.rtsRj()));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    @Override // p298jm.AXWzg4r
    public void aXYSYCVY(IJRPaytmDataModel iJRPaytmDataModel, Integer num) {
        boolean z10;
        boolean z11;
        String disableReason;
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        ivfTYNl();
        if (num == null || num.intValue() != 0 || iJRPaytmDataModel == null) {
            return;
        }
        CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = iJRPaytmDataModel instanceof CJRImpsRefundConsultViewV8 ? (CJRImpsRefundConsultViewV8) iJRPaytmDataModel : null;
        if (cJRImpsRefundConsultViewV8 != null) {
            try {
                List<CJRRefundConsultViewV8> otherRefundConsultView = cJRImpsRefundConsultViewV8.getOtherRefundConsultView();
                if (otherRefundConsultView != null) {
                    if (otherRefundConsultView.isEmpty()) {
                        z10 = false;
                    } else {
                        Iterator<T> it2 = otherRefundConsultView.iterator();
                        int i10 = 0;
                        z10 = false;
                        while (true) {
                            try {
                                if (it2.hasNext()) {
                                    Object next = it2.next();
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    CJRRefundConsultViewV8 cJRRefundConsultViewV8 = (CJRRefundConsultViewV8) next;
                                    z11 = true;
                                    if (StringsKt.equals(cJRRefundConsultViewV8 != null ? cJRRefundConsultViewV8.getDestination() : null, p497q7.SFMiYa.TO_INSTANT_SOURCE, true)) {
                                        if (StringsKt.equals(cJRRefundConsultViewV8 != null ? cJRRefundConsultViewV8.getEnableStatus() : null, "true", true)) {
                                            break;
                                        }
                                        if (cJRRefundConsultViewV8 != null && (disableReason = cJRRefundConsultViewV8.getDisableReason()) != null && StringsKt.equals(disableReason, p497q7.SFMiYa.IMPS_ACCOUNT_NOT_EXIST, true)) {
                                            try {
                                                cJRImpsRefundConsultViewV8.setStatus(1);
                                                z10 = true;
                                            } catch (Exception unused) {
                                                z10 = true;
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    z11 = z10;
                    break;
                }
                z11 = false;
            } catch (Exception unused3) {
            }
        } else {
            z11 = false;
        }
        try {
            if (!z11) {
                osx7Pl0E();
                return;
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                CJROrderSummary cJROrderSummary = this.vo5p9AUA;
                cJRImpsRefundConsultViewV8.setRefundAmount((cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null) ? null : Double.valueOf(cJROrderedCart.getSubTotal()));
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setCancelUrl(this.gmzPK);
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                CJROrderSummary cJROrderSummary2 = this.vo5p9AUA;
                cJRImpsRefundConsultViewV8.setOrderId(cJROrderSummary2 != null ? cJROrderSummary2.getId() : null);
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setOrderSummary(this.vo5p9AUA);
            }
            Context context = this.njNibPNp;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            p206gm.JQAVH.Companion.zDWsfFRp(p206gm.JQAVH.INSTANCE, cJRImpsRefundConsultViewV8, null, 2, null).show(supportFragmentManager, p206gm.NUIvmoc.class.getSimpleName());
        } catch (Exception unused4) {
            AL02fFI.ceTXybVl(this.njNibPNp, null, null);
        }
    }

    public final boolean dUI84() {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderSummaryProductDetail productDetail2;
        try {
            CJROrderSummary cJROrderSummary = this.vo5p9AUA;
            Intrinsics.checkNotNull(cJROrderSummary);
            CJROrderedCart cJROrderedCart = cJROrderSummary.getOrderedCartList().get(0);
            String strValueOf = String.valueOf((cJROrderedCart == null || (productDetail2 = cJROrderedCart.getProductDetail()) == null) ? null : Long.valueOf(productDetail2.getCategoryId()));
            if (GTMLoader.eszJ2B0a.pwNLHN6()) {
                CJROrderSummary cJROrderSummary2 = this.vo5p9AUA;
                Intrinsics.checkNotNull(cJROrderSummary2);
                CJROrderedCart cJROrderedCart2 = cJROrderSummary2.getOrderedCartList().get(0);
                if (cJROrderedCart2 != null && (productDetail = cJROrderedCart2.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null && attributes.isImpsEnabled()) {
                    Context context = this.njNibPNp;
                    Boolean boolValueOf = context != null ? Boolean.valueOf(net.one97.paytm.recharge.common.utils.JQAVH.oZ7qYn(context, strValueOf)) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    if (boolValueOf.booleanValue()) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final void eLbhX59K() {
        Context context;
        q1ORKN();
        if (this.vskcqLTQ == null && (context = this.njNibPNp) != null) {
            Il.N1vNRFSd.MY3jR mY3jR = Il.N1vNRFSd.zDWsfFRp;
            Intrinsics.checkNotNull(context);
            this.vskcqLTQ = new p329km.W7Cnq5(this, mY3jR.eszJ2B0a(context), this.vo5p9AUA);
        }
        p329km.W7Cnq5 w7Cnq5 = this.vskcqLTQ;
        if (w7Cnq5 != null) {
            jm.O5Z56VT6.MY3jR.eszJ2B0a(w7Cnq5, 0, null, 2, null);
        }
    }

    @Override // p298jm.AXWzg4r
    public void eszJ2B0a(NetworkCustomError error, Integer num) {
        Context context;
        Intrinsics.checkNotNullParameter(error, "error");
        ivfTYNl();
        if (!TextUtils.isEmpty(error.getMessage())) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            if (cJRRechargeUtilities.isAuthError(error) && (context = this.njNibPNp) != null) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                cJRRechargeUtilities.showSessionTimeoutAlert((Activity) context, null, null, error, false, true);
                return;
            }
        }
        Ml.XbU7b xbU7b = this.xINpNt2d;
        if (xbU7b != null) {
            xbU7b.mTWLV(error);
        }
        if (num != null && num.intValue() == 0) {
            AL02fFI.ceTXybVl(this.njNibPNp, !TextUtils.isEmpty(error.getAlertMessage()) ? error.getAlertMessage() : null, TextUtils.isEmpty(error.getAlertTitle()) ? null : error.getAlertTitle());
        }
    }

    public final void ivfTYNl() {
        try {
            ProgressDialog progressDialog = this.fdmP9GD;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        } catch (IllegalStateException e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    public final void oZ7qYn() {
        double subTotal;
        CJROrderSummaryProductDetail productDetail;
        Resources resources;
        String payTypeDisplayLabel = "";
        try {
            CJROrderSummary cJROrderSummary = this.vo5p9AUA;
            Intrinsics.checkNotNull(cJROrderSummary);
            CJROrderedCart cJROrderedCart = cJROrderSummary.getOrderedCartList().get(0);
            payTypeDisplayLabel = cJROrderedCart.getProductDetail().getAttributes().getPayTypeDisplayLabel();
            subTotal = cJROrderedCart.getSubTotal();
        } catch (Exception unused) {
            subTotal = 0.0d;
        }
        Context context = this.njNibPNp;
        Long lValueOf = null;
        String string = context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.please_note) : null;
        Context context2 = this.njNibPNp;
        String[] stringArray = (context2 == null || (resources = context2.getResources()) == null) ? null : resources.getStringArray(net.one97.paytm.recharge.HicDZW.recharge_summary_imps_cancel_messages);
        Context context3 = this.njNibPNp;
        String string2 = context3 != null ? context3.getString(net.one97.paytm.recharge.Gyx10a.imps_cancel_recharge, payTypeDisplayLabel) : null;
        Context context4 = this.njNibPNp;
        String string3 = context4 != null ? context4.getString(net.one97.paytm.recharge.Gyx10a.imps_wait_for_confirmation, payTypeDisplayLabel) : null;
        Context context5 = this.njNibPNp;
        Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context5).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        try {
            CJROrderSummary cJROrderSummary2 = this.vo5p9AUA;
            Intrinsics.checkNotNull(cJROrderSummary2);
            CJROrderedCart cJROrderedCart2 = cJROrderSummary2.getOrderedCartList().get(0);
            if (cJROrderedCart2 != null && (productDetail = cJROrderedCart2.getProductDetail()) != null) {
                lValueOf = Long.valueOf(productDetail.getCategoryId());
            }
            String strValueOf = String.valueOf(lValueOf);
            p206gm.NUIvmoc.Companion companion = p206gm.NUIvmoc.INSTANCE;
            Intrinsics.checkNotNull(string);
            List listAsList = Arrays.asList(Arrays.copyOf(stringArray, stringArray.length));
            Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
            companion.eLbhX59K(string, string2, string3, listAsList, this, Double.valueOf(subTotal), strValueOf).show(supportFragmentManager, p206gm.NUIvmoc.class.getSimpleName());
        } catch (Exception unused2) {
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        if (i10 != -2) {
            Context context = this.njNibPNp;
            if (context != null && !p497q7.Lx1jI.eGN7m5(context)) {
                qLLw0g();
                return;
            }
            String string = p237hm.AAnYcst.Companion.EnumC1400MY3jR.PROCESSING.toString();
            CJROrderSummary cJROrderSummary = this.vo5p9AUA;
            if (StringsKt.equals(string, cJROrderSummary != null ? cJROrderSummary.getPaymentStatus() : null, true)) {
                return;
            }
            if (GTMLoader.eszJ2B0a.pwNLHN6()) {
                CJROrderSummary cJROrderSummary2 = this.vo5p9AUA;
                Intrinsics.checkNotNull(cJROrderSummary2);
                CJROrderedCart cJROrderedCart = cJROrderSummary2.getOrderedCartList().get(0);
                if (cJROrderedCart != null && (productDetail = cJROrderedCart.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null && attributes.isImpsEnabled()) {
                    eLbhX59K();
                    return;
                }
            }
            osx7Pl0E();
        }
    }

    public final void q1ORKN() {
        if (this.fdmP9GD == null) {
            Context context = this.njNibPNp;
            this.fdmP9GD = ProgressDialog.show(context, "", context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.please_wait) : null);
        }
        ProgressDialog progressDialog = this.fdmP9GD;
        if (progressDialog != null) {
            progressDialog.show();
        }
    }

    public void qLLw0g() {
        Resources resources;
        Resources resources2;
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        Context context = this.njNibPNp;
        p451om.N1vNRFSd n1vNRFSd = p451om.N1vNRFSd.NO_CONNECTION;
        p451om.MY3jR mY3jR = p451om.MY3jR.OS_CTA_CANCEL;
        String string = null;
        String string2 = (context == null || (resources2 = context.getResources()) == null) ? null : resources2.getString(net.one97.paytm.recharge.Gyx10a.no_connection);
        Context context2 = this.njNibPNp;
        if (context2 != null && (resources = context2.getResources()) != null) {
            string = resources.getString(net.one97.paytm.recharge.Gyx10a.no_internet);
        }
        zQB7k.z3luKc(context, n1vNRFSd, mY3jR, string2, string);
    }

    public final void rjljd6i(String str) {
        this.gmzPK = str;
    }

    public final Ml.XbU7b zDWsfFRp() {
        return this.xINpNt2d;
    }

    public final void zPJpxWz(CJROrderSummary cJROrderSummary) {
        this.vo5p9AUA = cJROrderSummary;
    }

    @Override // p298jm.AXWzg4r
    public void onActivityResult(int i10, int i11, Intent intent) {
    }
}
