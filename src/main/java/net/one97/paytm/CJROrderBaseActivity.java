package net.one97.paytm;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.walletaddmoney.toppb.view.AddMoneyToPPBActivity;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.busticket.CJRBusOrderSummaryMetaDataResponse;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRShoppingCart;
import net.one97.paytm.gtm.GTMLoader;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJROrderBaseActivity extends CJRActionBarBaseActivity implements IJRAddMoneyHelperListener {
    public CJRAddMoneyHelper lMYBjm1Z;
    public final String pLwVUFgf = "CJROrderBaseActivity";
    public int x7Pg0Y = 0;
    public String fhDfH = "price";
    public String xKNXp = p497q7.SFMiYa.KEY_VALIDATION_TRAVEL_DATE;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ int njNibPNp;

        public RFQ3AA8(int i10) {
            this.njNibPNp = i10;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            CJROrderBaseActivity cJROrderBaseActivity = CJROrderBaseActivity.this;
            int i11 = cJROrderBaseActivity.x7Pg0Y + 1;
            cJROrderBaseActivity.x7Pg0Y = i11;
            if (this.njNibPNp == i11) {
                cJROrderBaseActivity.mOqPmzTu();
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRShoppingCart)) {
                return;
            }
            CJRShoppingCart cJRShoppingCart = (CJRShoppingCart) iJRPaytmDataModel;
            try {
                if (cJRShoppingCart.getStatus() == null || !cJRShoppingCart.getStatus().getResult().equalsIgnoreCase("success")) {
                    p497q7.Lx1jI.iu8f9oI(CJROrderBaseActivity.this, cJRShoppingCart.getStatus().getMessage().getTitle(), cJRShoppingCart.getStatus().getMessage().getMessage());
                } else if (cJRShoppingCart.getCart().getCartItems() != null && cJRShoppingCart.getCart().getCartItems().size() > 0) {
                    net.one97.paytm.utils.O0DWnU.yxejkub(CJROrderBaseActivity.this, cJRShoppingCart.getCart().getCartItems().size());
                    net.one97.paytm.utils.O0DWnU.jAM6dcNA(CJROrderBaseActivity.this, cJRShoppingCart.getCart().getFinalPrice());
                }
            } catch (Exception e10) {
                CJROrderBaseActivity cJROrderBaseActivity = CJROrderBaseActivity.this;
                p497q7.Lx1jI.iu8f9oI(cJROrderBaseActivity, cJROrderBaseActivity.getResources().getString(R.string.network_error_heading), CJROrderBaseActivity.this.getResources().getString(R.string.network_error_message));
                e10.getMessage();
            }
            CJROrderBaseActivity cJROrderBaseActivity2 = CJROrderBaseActivity.this;
            int i10 = cJROrderBaseActivity2.x7Pg0Y + 1;
            cJROrderBaseActivity2.x7Pg0Y = i10;
            if (this.njNibPNp == i10) {
                cJROrderBaseActivity2.mOqPmzTu();
            }
        }
    }

    private String gYrer6(String str) {
        return str + p497q7.Bv3FS.eLbhX59K(getBaseContext(), true);
    }

    public void aYNvW() {
        Sf.Bv3FS.eszJ2B0a.zDWsfFRp();
    }

    public void cVesuPTl() {
        Qd.MY3jR.eszJ2B0a(this);
    }

    public void fl0uGCpi(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
        String str;
        String str2;
        String strETQUrp;
        String strETQUrp2;
        String string;
        CJROrderedCart cJROrderedCart2 = cJROrderSummary.getOrderedCartList().get(0);
        Map<String, String> rechargeConfiguration = cJROrderedCart2.getRechargeConfiguration();
        if (rechargeConfiguration != null) {
            str2 = rechargeConfiguration.get("journey_source");
            str = rechargeConfiguration.get("journey_destination");
        } else {
            str = null;
            str2 = null;
        }
        Object obj = cJROrderedCart2.mMetaDataResponse;
        if (obj != null) {
            LinkedTreeMap linkedTreeMap = (LinkedTreeMap) obj;
            String str3 = (String) linkedTreeMap.get("journey_departure_date");
            String str4 = (String) linkedTreeMap.get("journey_return_date");
            strETQUrp2 = p497q7.Lx1jI.eTQUrp(getApplicationContext(), str3, "yyyy-MM-dd", "dd MMM yy");
            strETQUrp = p497q7.Lx1jI.eTQUrp(getApplicationContext(), str4, "yyyy-MM-dd", "dd MMM yy");
        } else {
            strETQUrp = null;
            strETQUrp2 = null;
        }
        String str5 = "paytmmp://flightticket?url=paytm.com/flight-ticket&flight_depart_date=" + strETQUrp2;
        try {
            if (!TextUtils.isEmpty(strETQUrp)) {
                str5 = str5 + p497q7.SFMiYa.JOURNEY_RETURN_DATE + strETQUrp;
            }
            Uri.Builder builderBuildUpon = Uri.parse(str5).buildUpon();
            builderBuildUpon.appendQueryParameter("source_city_name", str2);
            builderBuildUpon.appendQueryParameter("destination_city_name", str);
            builderBuildUpon.appendQueryParameter("isRetry", "true");
            if (!TextUtils.isEmpty(strETQUrp)) {
                builderBuildUpon.appendQueryParameter("flight_trip_type", "round_trip");
            }
            string = builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            string = str5;
        }
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(this, string, null);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void fuOP47Cb() {
        super.fuOP47Cb();
    }

    public void idA9qq(CJROrderedCart cJROrderedCart) {
        CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
        long j10 = p480pl.MY3jR.mTWLV() ? 1200167411L : 224826563L;
        if (productDetail != null) {
            String strValueOf = String.valueOf(productDetail.getId());
            String strValueOf2 = String.valueOf(cJROrderedCart.getQuantity());
            if (strValueOf != null && productDetail.getId() == j10) {
                p745yi.MY3jR.eszJ2B0a(this, "paytmmp://joinprime");
            } else {
                if (strValueOf == null || strValueOf2 == null) {
                    return;
                }
                sKXAQ1t(strValueOf, strValueOf2, 1, productDetail.getPrice());
            }
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public boolean isFromThirdPartyApp() {
        return false;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public boolean isManualPromoAppmanagerEnabled() {
        return false;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public boolean isOROffersFlowEnabled() {
        return false;
    }

    public void jbJcSKo(CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart != null) {
            Intent intent = new Intent(this, (Class<?>) AddMoneyToPPBActivity.class);
            intent.putExtra("Amount", cJROrderedCart.getPrice());
            startActivity(intent);
        }
    }

    public void lCjgB6Qn() {
        startActivity(net.one97.paytm.utils.HUwff.aXYSYCVY(this));
    }

    public final void mOqPmzTu() {
        removeProgressDialog();
        this.x7Pg0Y = 0;
        p594te.MY3jR.c1pvtY();
    }

    public void nQhc4EwB(String str) {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.lMYBjm1Z;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.addMoney(str, null, false);
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyInvalidAmountEntered(String str) {
        if (TextUtils.isEmpty(str) || isFinishing()) {
            return;
        }
        p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.error), str);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        super.onApiSuccess(iJRPaytmDataModel);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.lMYBjm1Z == null) {
            this.lMYBjm1Z = new CJRAddMoneyHelper();
        }
        this.lMYBjm1Z.onAttachToFragment(this, this);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.lMYBjm1Z;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.onDetachFromFragment();
        }
        super.onStop();
    }

    public CJRCommonNetworkCall pShAnnp(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, String str, HashMap map, JSONObject jSONObject, PaytmCommonApiListener paytmCommonApiListener) {
        return p601tl.LNd998w.aXYSYCVY(this, str, paytmCommonApiListener, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRRechargeCart(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.USER_FACING);
    }

    public void pWVfDNv(CJROrderedCart cJROrderedCart) {
        pnM8H(cJROrderedCart);
    }

    public void pnM8H(CJROrderedCart cJROrderedCart) {
        CJROrderSummaryProductDetail productDetail;
        Map<String, String> rechargeConfiguration;
        String strValueOf;
        String strValueOf2 = null;
        if (cJROrderedCart != null) {
            productDetail = cJROrderedCart.getProductDetail();
            if (productDetail != null) {
                strValueOf2 = String.valueOf(productDetail.getId());
                rechargeConfiguration = cJROrderedCart.getRechargeConfiguration();
            } else {
                rechargeConfiguration = null;
            }
            strValueOf = String.valueOf(cJROrderedCart.getPrice());
        } else {
            productDetail = null;
            rechargeConfiguration = null;
            strValueOf = null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("product_id", strValueOf2);
            jSONObject2.put("qty", 1);
            JSONObject jSONObject3 = new JSONObject();
            if (rechargeConfiguration == null || (TextUtils.isEmpty(cJROrderedCart.getRechargeNumber()) && TextUtils.isEmpty(cJROrderedCart.getRechargePrice()))) {
                jSONObject3.put(this.fhDfH, Float.parseFloat(strValueOf));
            } else {
                for (String str : rechargeConfiguration.keySet()) {
                    if (str.equalsIgnoreCase(this.fhDfH)) {
                        jSONObject3.put(this.fhDfH, Float.parseFloat(strValueOf));
                    } else {
                        jSONObject3.put(str, rechargeConfiguration.get(str));
                    }
                }
            }
            try {
                String json = new Gson().toJson(cJROrderedCart.getMetaDataResponse());
                if (json != null) {
                    jSONObject2.put("meta_data", new JSONObject(json));
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            jSONObject2.put("configuration", jSONObject3);
            jSONArray.put(jSONObject2);
            jSONObject.put("cart_items", jSONArray);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            CJRCommonNetworkCall cJRCommonNetworkCallPShAnnp = pShAnnp(productDetail, p497q7.Bv3FS.osx7Pl0E(GTMLoader.pGHyP().egsKh(), this), p497q7.LNd998w.aXYSYCVY(map, this), jSONObject, this);
            if (!TextUtils.isEmpty(jSONObject.toString())) {
                if (p497q7.LNd998w.dhljW(this)) {
                    cJRCommonNetworkCallPShAnnp.performNetworkRequest();
                    return;
                } else {
                    jMJwZ(cJRCommonNetworkCallPShAnnp);
                    removeProgressDialog();
                    return;
                }
            }
            removeProgressDialog();
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(getResources().getString(R.string.network_error_heading)).setMessage(getResources().getString(R.string.network_error_message));
            builder.setCancelable(false);
            builder.setPositiveButton(getResources().getString(R.string.f3883ok), new AAnYcst());
            builder.show();
        } catch (Exception e11) {
            e11.getMessage();
            AlertDialog.Builder builder2 = new AlertDialog.Builder(this);
            builder2.setTitle(getResources().getString(R.string.network_error_heading)).setMessage(getResources().getString(R.string.network_error_message));
            builder2.setCancelable(false);
            builder2.setPositiveButton(getResources().getString(R.string.f3883ok), new MY3jR());
            builder2.show();
        }
    }

    public void sKXAQ1t(String str, String str2, int i10, double d10) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(map, this);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", p497q7.SFMiYa.PARAM_TYPE_UPDATE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("product_id", str);
            jSONObject2.put("quantity", str2);
            jSONObject.put(p497q7.SFMiYa.PARAM_TYPE_OBJECT, jSONObject2);
        } catch (Exception e10) {
            e10.getMessage();
        }
        p601tl.LNd998w.aXYSYCVY(this, gYrer6(GTMLoader.pGHyP().z3luKc() + "/" + net.one97.paytm.utils.O0DWnU.eLbhX59K(this)), new RFQ3AA8(i10), mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRShoppingCart(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public void z8FYmQ(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
        CJROrderedCart cJROrderedCart2 = cJROrderSummary.getOrderedCartList().get(0);
        Map<String, String> rechargeConfiguration = cJROrderedCart2.getRechargeConfiguration();
        Intent intentAXYSYCVY = net.one97.paytm.utils.Wl27nX2.aXYSYCVY(this);
        if (rechargeConfiguration != null) {
            Bundle bundle = new Bundle();
            String str = null;
            String str2 = null;
            for (String str3 : rechargeConfiguration.keySet()) {
                if (str3.equalsIgnoreCase("from") && !TextUtils.isEmpty(rechargeConfiguration.get("from"))) {
                    str = rechargeConfiguration.get("from");
                }
                if (str3.equalsIgnoreCase("to") && !TextUtils.isEmpty(rechargeConfiguration.get("to"))) {
                    str2 = rechargeConfiguration.get("to");
                }
                if (!TextUtils.isEmpty(rechargeConfiguration.get("from")) && !TextUtils.isEmpty(rechargeConfiguration.get("to"))) {
                    bundle.putString(p497q7.SFMiYa.EXTRA_INTENT_BUS_TICKET_SOURCE, str);
                    bundle.putString(p497q7.SFMiYa.EXTRA_INTENT_BUS_TICKET_DESTINATION, str2);
                }
                if (str3.equalsIgnoreCase(this.xKNXp) && !TextUtils.isEmpty(rechargeConfiguration.get(this.xKNXp))) {
                    bundle.putString(p497q7.SFMiYa.EXTRA_INTENT_BUS_JOURNEY_SELECTED_DATE, rechargeConfiguration.get(this.xKNXp));
                }
            }
            if (rechargeConfiguration.get(this.xKNXp) == null) {
                Object metaDataResponse = cJROrderedCart2.getMetaDataResponse();
                Gson gson = new Gson();
                CJRBusOrderSummaryMetaDataResponse cJRBusOrderSummaryMetaDataResponse = (CJRBusOrderSummaryMetaDataResponse) gson.fromJson(gson.toJson(metaDataResponse), CJRBusOrderSummaryMetaDataResponse.class);
                String travelDate = "";
                if (cJRBusOrderSummaryMetaDataResponse != null && cJRBusOrderSummaryMetaDataResponse.getTravelDate() != null) {
                    travelDate = cJRBusOrderSummaryMetaDataResponse.getTravelDate();
                }
                bundle.putString(p497q7.SFMiYa.EXTRA_INTENT_BUS_JOURNEY_SELECTED_DATE, travelDate);
            }
            intentAXYSYCVY.putExtra(p497q7.SFMiYa.EXTRA_INTENT_FROM_BUS_TICKET_RETRY, true);
            intentAXYSYCVY.putExtras(bundle);
            startActivity(intentAXYSYCVY);
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyRequestComplete() {
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyRequestStart() {
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void handlePromoClick(String str) {
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void isExtraVerifyCall(boolean z10) {
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
    public void onAddMoneyVerifyResponse(String str) {
    }
}
