package p360lm;

import Ac.HicDZW;
import Ml.JQAVH;
import Ql.AAnYcst;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJRCartStatus;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ItX6BnZf;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import org.json.JSONArray;
import org.json.JSONObject;
import p451om.LNd998w;
import p451om.N1vNRFSd;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements JQAVH {
    public MY3jR gmzPK;
    public final CJROrderSummaryViewModel njNibPNp;
    public final AJRechargeOrderSummaryActivity vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void i2VlO();

        void o8XBpFs();
    }

    public RFQ3AA8(CJROrderSummaryViewModel viewModel, AJRechargeOrderSummaryActivity mBaseActivity) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(mBaseActivity, "mBaseActivity");
        this.njNibPNp = viewModel;
        this.vo5p9AUA = mBaseActivity;
    }

    public static final void dUI84(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    public static /* synthetic */ void ivfTYNl(RFQ3AA8 rfq3aa8, CJROrderedCart cJROrderedCart, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z12 = false;
        }
        rfq3aa8.zDWsfFRp(cJROrderedCart, z10, z11, z12);
    }

    public static final void osx7Pl0E(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    public final void eLbhX59K(CJRRechargeCart cJRRechargeCart) {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        CJROrderSummaryProductDetail productDetail;
        try {
            AAnYcst.eszJ2B0a.dUI84(cJRRechargeCart.getCart().getCartItems().get(0), this.vo5p9AUA, cJRRechargeCart.getCart().getCartItems().get(0).getCategoryPathForGTM(), Ac.RFQ3AA8.GTM_KEY_SCREEN_CART_SCREEN);
        } catch (Throwable unused) {
        }
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        Bundle bundleIvfTYNl = zQB7k.ivfTYNl(this.vo5p9AUA, cJRRechargeCart, false, false);
        boolean z10 = bundleIvfTYNl.getBoolean("extra.has.error");
        String str = "";
        CJRCartStatus cartStatus = cJRRechargeCart.getCartStatus();
        boolean z11 = true;
        if (!StringsKt.equals("SUCCESS", cartStatus != null ? cartStatus.getResult() : null, true) || z10) {
            String string = bundleIvfTYNl.getString("extra.error.title");
            String string2 = bundleIvfTYNl.getString("extra.error.msg");
            if (TextUtils.isEmpty(string2)) {
                string2 = this.vo5p9AUA.getString(Gyx10a.network_error_message);
            }
            String str2 = string2;
            if (TextUtils.isEmpty(string)) {
                string = this.vo5p9AUA.getString(Gyx10a.network_error_heading);
            }
            zQB7k.z3luKc(this.vo5p9AUA, N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_RETRY, string, str2);
            this.vo5p9AUA.removeProgressDialog();
            MY3jR mY3jR = this.gmzPK;
            if (mY3jR != null) {
                mY3jR.i2VlO();
                return;
            }
            return;
        }
        MY3jR mY3jR2 = this.gmzPK;
        if (mY3jR2 != null) {
            mY3jR2.o8XBpFs();
        }
        try {
            String string3 = cJRRechargeCart.getCart().getCartItems().get(0).getProductId().toString();
            String strSupclA = GTMLoader.eszJ2B0a.supclA();
            Boolean bool = (TextUtils.isEmpty(strSupclA) || TextUtils.isEmpty(string3) || !StringsKt.equals(strSupclA, string3, true)) ? null : Boolean.TRUE;
            CJROrderSummary orderSummary = this.njNibPNp.getOrderSummary();
            String strValueOf = String.valueOf((orderSummary == null || (orderedCartList = orderSummary.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart.getProductDetail()) == null) ? null : Long.valueOf(productDetail.getCategoryId()));
            try {
                try {
                    net.one97.paytm.recharge.common.utils.MY3jR.eszJ2B0a.ivfTYNl(this.vo5p9AUA, "", cJRRechargeCart, (40944 & 8) != 0 ? null : null, (40944 & 16) != 0 ? Boolean.FALSE : null, (40944 & 32) != 0 ? null : null, (40944 & 64) != 0 ? null : null, (40944 & 128) != 0 ? null : null, (40944 & 256) != 0 ? null : null, (40944 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : null, (40944 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : null, (40944 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : null, (40944 & 4096) != 0 ? null : null, (40944 & 8192) != 0 ? null : strValueOf, (40944 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : bool, (40944 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? Boolean.FALSE : null);
                } catch (Exception e10) {
                    e = e10;
                    str = strValueOf;
                    CJRRechargeUtilities.INSTANCE.debugLog("Unable to handle repeat-retry : " + e.getMessage());
                    HicDZW.eLbhX59K("CategoryId = " + str);
                    HicDZW.zDWsfFRp(e);
                    if (this.gmzPK == null) {
                        this.vo5p9AUA.dUMDR3(null, z11);
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
            z11 = true;
        }
        this.vo5p9AUA.removeProgressDialog();
    }

    public final void oZ7qYn(String str, String str2, String str3, boolean z10, boolean z11, Map map, boolean z12) {
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        StringBuilder sb2 = new StringBuilder("paytmmp://" + str + SFMiYa.DEEPLINK_APPEND_URL + str2);
        if (!TextUtils.isEmpty(str3)) {
            sb2.append("$title=" + str3);
        }
        if (z10) {
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                String str5 = (String) entry.getValue();
                if (!StringsKt.equals("price", str4, true) || z11) {
                    sb2.append("&" + str4 + SFMiYa.EQUAL_TO + str5);
                }
            }
            if (z12) {
                sb2.append("&redirectToChat=" + z12);
            }
        }
        cJRHomePageItem.setUrlType(str);
        cJRHomePageItem.setUrl(new String(sb2));
        rjljd6i(str, cJRHomePageItem);
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.vo5p9AUA.removeProgressDialog();
        MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            mY3jR.i2VlO();
        }
        if (!TextUtils.isEmpty(networkCustomError != null ? networkCustomError.getMessage() : null)) {
            Toast.makeText(this.vo5p9AUA, networkCustomError != null ? networkCustomError.getMessage() : null, 1).show();
        }
        if (obj instanceof p451om.AAnYcst) {
            ZQB7k.eszJ2B0a.eTQUrp((p451om.AAnYcst) obj);
        }
    }

    public final void qLLw0g(MY3jR mY3jR) {
        this.gmzPK = mY3jR;
    }

    public final void rjljd6i(String str, CJRHomePageItem homePageItem) {
        Intrinsics.checkNotNullParameter(homePageItem, "homePageItem");
        MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            mY3jR.o8XBpFs();
        }
        try {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            Context applicationContext = this.vo5p9AUA.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            cJRRechargeUtilities.loadPage(applicationContext, str, homePageItem, null, 0, null, false, null);
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLog("Unable to handle repeat-retry : " + e10.getMessage());
            if (this.gmzPK == null) {
                this.vo5p9AUA.dUMDR3(null, true);
            }
        }
        this.vo5p9AUA.removeProgressDialog();
    }

    @Override // Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (iJRPaytmDataModel instanceof CJRRechargeCart) {
            eLbhX59K((CJRRechargeCart) iJRPaytmDataModel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:8:0x004c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zDWsfFRp(CJROrderedCart orderedCart, boolean z10, boolean z11, boolean z12) {
        Rl.AAnYcst aAnYcstOyaOvpOs;
        Rl.AAnYcst aAnYcstOyaOvpOs2;
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.vo5p9AUA;
        aJRechargeOrderSummaryActivity.showProgressDialog(aJRechargeOrderSummaryActivity, aJRechargeOrderSummaryActivity.getString(Gyx10a.please_wait));
        CJROrderSummaryProductDetail productDetail = orderedCart.getProductDetail();
        if (productDetail != null) {
            String strValueOf = String.valueOf(AL02fFI.oyaOvpOs(productDetail.getCategoryId()));
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String dataUrlForCategoryId = cJRRechargeUtilities.getCategoryIdUrl().get(strValueOf);
            String urlTypeForCategoryId = cJRRechargeUtilities.getCategoryIdUrlType().get(strValueOf);
            if (TextUtils.isEmpty(dataUrlForCategoryId)) {
                aAnYcstOyaOvpOs = GTMLoader.eszJ2B0a.oyaOvpOs();
                if (aAnYcstOyaOvpOs != null) {
                    dataUrlForCategoryId = (String) ItX6BnZf.eszJ2B0a.zDWsfFRp().get(strValueOf);
                } else {
                    dataUrlForCategoryId = (String) ItX6BnZf.eszJ2B0a.zDWsfFRp().get(strValueOf);
                }
            } else {
                Intrinsics.checkNotNull(dataUrlForCategoryId);
                if (StringsKt.contains$default((CharSequence) dataUrlForCategoryId, (CharSequence) "buyInsuranceEnabled", false, 2, (Object) null)) {
                    aAnYcstOyaOvpOs = GTMLoader.eszJ2B0a.oyaOvpOs();
                    if (aAnYcstOyaOvpOs != null || (dataUrlForCategoryId = aAnYcstOyaOvpOs.getDataUrlForCategoryId(strValueOf)) == null) {
                        dataUrlForCategoryId = (String) ItX6BnZf.eszJ2B0a.zDWsfFRp().get(strValueOf);
                    }
                }
            }
            if (TextUtils.isEmpty(urlTypeForCategoryId) && ((aAnYcstOyaOvpOs2 = GTMLoader.eszJ2B0a.oyaOvpOs()) == null || (urlTypeForCategoryId = aAnYcstOyaOvpOs2.getUrlTypeForCategoryId(strValueOf)) == null)) {
                urlTypeForCategoryId = (String) ItX6BnZf.eszJ2B0a.ivfTYNl().get(strValueOf);
            }
            String service = orderedCart.getProductDetail().getAttributes() != null ? orderedCart.getProductDetail().getAttributes().getService() : null;
            if (!TextUtils.isEmpty(dataUrlForCategoryId) && !TextUtils.isEmpty(urlTypeForCategoryId) && productDetail.getId() >= 0) {
                String str = urlTypeForCategoryId;
                String str2 = service;
                HashMap map = new HashMap();
                map.putAll(orderedCart.getRechargeConfiguration());
                map.put("product_id", String.valueOf(productDetail.getId()));
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(dataUrlForCategoryId);
                oZ7qYn(str, dataUrlForCategoryId, str2, z10, z11, map, z12);
                return;
            }
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            p451om.AAnYcst aAnYcstRtsRj = aAnYcst.rtsRj();
            LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.zPJpxWz("OS_RETRY");
            }
            LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.q1ORKN("UNDEFINED");
            }
            aAnYcstRtsRj.jAM6dcNA("RepeatRetry deeplink url is not available");
            ZQB7k.eszJ2B0a.eTQUrp(aAnYcstRtsRj);
            String strValueOf2 = String.valueOf(orderedCart.getPrice());
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            p451om.AAnYcst aAnYcstRtsRj2 = aAnYcst.rtsRj();
            LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj2.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.zPJpxWz("OS_RETRY");
            }
            LNd998w lNd998wRjljd6i4 = aAnYcstRtsRj2.rjljd6i();
            if (lNd998wRjljd6i4 != null) {
                lNd998wRjljd6i4.q1ORKN("UNDEFINED");
            }
            try {
                jSONObject2.put("product_id", String.valueOf(productDetail.getId()));
                jSONObject2.put("qty", 1);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(Qq2TyU2J.aXYSYCVY, String.valueOf(productDetail.getCategoryId()));
                if (orderedCart.getRechargeConfiguration() == null || (TextUtils.isEmpty(orderedCart.getRechargeNumber()) && TextUtils.isEmpty(orderedCart.getRechargePrice()))) {
                    jSONObject3.put("price", Float.parseFloat(strValueOf2));
                } else {
                    for (String str3 : orderedCart.getRechargeConfiguration().keySet()) {
                        if (StringsKt.equals(str3, "price", true)) {
                            jSONObject3.put("price", Float.parseFloat(strValueOf2));
                        } else {
                            jSONObject3.put(str3, String.valueOf(orderedCart.getRechargeConfiguration().get(str3)));
                        }
                    }
                }
                try {
                    String json = new Gson().toJson(orderedCart.getMetaDataResponse());
                    if (json != null) {
                        jSONObject2.put("meta_data", new JSONObject(json));
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                jSONObject2.put("configuration", jSONObject3);
                LNd998w lNd998wRjljd6i5 = aAnYcstRtsRj2.rjljd6i();
                if (lNd998wRjljd6i5 != null) {
                    lNd998wRjljd6i5.mTWLV(jSONObject3.toString());
                }
                jSONArray.put(jSONObject2);
                jSONObject.put("cart_items", jSONArray);
                HashMap map2 = new HashMap();
                map2.put("Content-Type", "application/json");
                HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(map2, this.vo5p9AUA);
                String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.eszJ2B0a.qLLw0g(String.valueOf(Long.valueOf(productDetail.getCategoryId()))), this.vo5p9AUA);
                LNd998w lNd998wRjljd6i6 = aAnYcstRtsRj2.rjljd6i();
                if (lNd998wRjljd6i6 != null) {
                    lNd998wRjljd6i6.mTWLV(jSONObject.toString());
                }
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.vo5p9AUA);
                    builder.setTitle(this.vo5p9AUA.getString(Gyx10a.network_error_heading)).setMessage(this.vo5p9AUA.getString(Gyx10a.network_error_message));
                    builder.setCancelable(true);
                    builder.setPositiveButton(this.vo5p9AUA.getString(Gyx10a.f4007ok), new DialogInterface.OnClickListener() { // from class: lm.AAnYcst
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            RFQ3AA8.dUI84(dialogInterface, i10);
                        }
                    });
                    this.vo5p9AUA.removeProgressDialog();
                    MY3jR mY3jR = this.gmzPK;
                    if (mY3jR != null) {
                        mY3jR.i2VlO();
                    }
                    builder.show();
                    return;
                }
                if (Lx1jI.eGN7m5(this.vo5p9AUA)) {
                    Nl.LNd998w.zDWsfFRp(this.vo5p9AUA).eszJ2B0a(new Nl.RFQ3AA8("repeat_retry", strOsx7Pl0E, this, new CJRRechargeCart(), null, mapOsx7Pl0E, jSONObject.toString(), CJRCommonNetworkCall.VerticalId.RECHARGES, CJRCommonNetworkCall.UserFacing.USER_FACING, productDetail.getName() + "rechOrdSum", aAnYcstRtsRj2));
                    return;
                }
                this.vo5p9AUA.sRtu3PUY(new Nl.RFQ3AA8("repeat_retry", strOsx7Pl0E, this, new CJRRechargeCart(), null, mapOsx7Pl0E, jSONObject.toString(), CJRCommonNetworkCall.VerticalId.RECHARGES, CJRCommonNetworkCall.UserFacing.USER_FACING, productDetail.getName() + "rechOrdSum", aAnYcstRtsRj2));
                this.vo5p9AUA.removeProgressDialog();
                MY3jR mY3jR2 = this.gmzPK;
                if (mY3jR2 != null) {
                    mY3jR2.i2VlO();
                }
            } catch (Exception e11) {
                e11.getMessage();
                AlertDialog.Builder builder2 = new AlertDialog.Builder(this.vo5p9AUA);
                builder2.setTitle(this.vo5p9AUA.getString(Gyx10a.network_error_heading)).setMessage(this.vo5p9AUA.getString(Gyx10a.network_error_message));
                builder2.setCancelable(true);
                builder2.setPositiveButton(this.vo5p9AUA.getString(Gyx10a.f4007ok), new DialogInterface.OnClickListener() { // from class: lm.MY3jR
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        RFQ3AA8.osx7Pl0E(dialogInterface, i10);
                    }
                });
                this.vo5p9AUA.removeProgressDialog();
                MY3jR mY3jR3 = this.gmzPK;
                if (mY3jR3 != null) {
                    mY3jR3.i2VlO();
                }
                builder2.show();
            }
        }
    }

    public final void zPJpxWz(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setDeeplink(deeplink);
        String host = Uri.parse(deeplink).getHost();
        cJRHomePageItem.setUrlType(host);
        cJRHomePageItem.setUrl(deeplink);
        rjljd6i(host, cJRHomePageItem);
    }
}
