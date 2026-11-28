package com.paytmbank.walletnew.utilitycommon;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.B30G8P1C;
import com.paytmbank.walletnew.DuP75;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.SSyfW;
import com.paytmbank.walletnew.UEMbFFg;
import com.paytmbank.walletnew.XpQK7;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public Fragment aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public AAnYcst(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.utilitycommon.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1300MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public C1300MY3jR(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public RFQ3AA8(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    public MY3jR(Context context, Fragment fragment) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = fragment;
    }

    public final void aXYSYCVY(DuP75 callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        Context context = this.eszJ2B0a;
        String strZDWsfFRp = aZpXlk8.zDWsfFRp(context != null ? context.getApplicationContext() : null, "sso_token=", "", true);
        if (TextUtils.isEmpty(strZDWsfFRp)) {
            if (this.eszJ2B0a instanceof Activity) {
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().showSessionTimeoutAlert((Activity) this.eszJ2B0a, null, null, null);
            }
        } else {
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
            Context context2 = this.eszJ2B0a;
            addMoneyListener.getWalletToken(strZDWsfFRp, context2 != null ? context2.getApplicationContext() : null, new C1300MY3jR(callback));
        }
    }

    public final void eLbhX59K(DuP75 callback, String walletToken, String amount, int i10, String str) {
        String strEszJ2B0a;
        String str2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(walletToken, "walletToken");
        Intrinsics.checkNotNullParameter(amount, "amount");
        if (!Lx1jI.eGN7m5(this.eszJ2B0a)) {
            Context context = this.eszJ2B0a;
            Intrinsics.checkNotNull(context);
            callback.onError(new PBNetworkCustomError(context.getString(KOcix7AQ.check_your_network)));
            return;
        }
        Fragment fragment = this.aXYSYCVY;
        if (fragment != null) {
            SSyfW.MY3jR mY3jR = SSyfW.eszJ2B0a;
            Intrinsics.checkNotNull(fragment);
            strEszJ2B0a = mY3jR.eszJ2B0a(fragment);
        } else {
            strEszJ2B0a = null;
        }
        JSONObject jSONObjectEszJ2B0a = eszJ2B0a(strEszJ2B0a, amount, i10);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", VVpVRy.zDWsfFRp(this.eszJ2B0a));
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        companion.getAddMoneyListener().clearRiskInformationController();
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Context context2 = this.eszJ2B0a;
        Intrinsics.checkNotNull(context2);
        addMoneyListener.setRiskExtendedInfo(context2, null, null, false, null);
        String jsonOfRiskExtendedInfo = companion.getAddMoneyListener().getJsonOfRiskExtendedInfo();
        if (!TextUtils.isEmpty(jsonOfRiskExtendedInfo)) {
            map.put("risk_extended_info", jsonOfRiskExtendedInfo);
        }
        companion.getAddMoneyListener().clearRiskInformationController();
        String strELbhX59K = Lx1jI.eLbhX59K(this.eszJ2B0a, companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT));
        String strBzHsCEa = Lx1jI.bzHsCEa();
        Intrinsics.checkNotNullExpressionValue(strBzHsCEa, "getClientId(...)");
        if (Uri.parse(strELbhX59K).getQuery() != null) {
            str2 = "&wallet_token=" + walletToken + "&client_id=" + strBzHsCEa;
        } else {
            str2 = "?wallet_token=" + walletToken + "&client_id=" + strBzHsCEa;
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new AAnYcst(callback)).setModel(new PBRechargePayment()).setUrl(Lx1jI.jAMNa31d((strELbhX59K + str2) + "&native_withdraw=1", "POST")).setRequestBody(jSONObjectEszJ2B0a.toString()).setRequestHeaders(map).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final JSONObject eszJ2B0a(String str, String str2, int i10) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (i10 == UEMbFFg.TO_PAYTM_BANK.b()) {
                jSONObject2.put("product_id", AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_ADD_MONEY_PPB_PROD_ID));
            } else if (i10 == UEMbFFg.TO_WALLET.b()) {
                jSONObject2.put("product_id", AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_PAYTM_CASH_PRODUCT_ID));
            }
            jSONObject2.put("qty", 1);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("price", Double.parseDouble(str2));
            jSONObject2.put("configuration", jSONObject3);
            jSONArray.put(jSONObject2);
            jSONObject.put("cart_items", jSONArray);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("promocode", str);
                return jSONObject;
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        return jSONObject;
    }

    public final void zDWsfFRp(DuP75 callback, String str, String amount, int i10, String str2) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(amount, "amount");
        if (!Lx1jI.eGN7m5(this.eszJ2B0a)) {
            Context context = this.eszJ2B0a;
            Intrinsics.checkNotNull(context);
            callback.onError(new PBNetworkCustomError(context.getString(KOcix7AQ.check_your_network)));
            return;
        }
        JSONObject jSONObjectEszJ2B0a = eszJ2B0a(str, amount, i10);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strIvfTYNl = Lx1jI.ivfTYNl(this.eszJ2B0a, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_VERIFY));
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        String strEszJ2B0a = lNd998w.eszJ2B0a(lNd998w.aXYSYCVY(strIvfTYNl));
        HashMap map2 = new HashMap();
        String strEszJ2B0a2 = B30G8P1C.eszJ2B0a.eszJ2B0a();
        Context context2 = this.eszJ2B0a;
        Intrinsics.checkNotNull(context2);
        map2.put(strEszJ2B0a2, context2.getClass().getSimpleName());
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new RFQ3AA8(callback)).setModel(new PBRechargeCart()).setUrl(strEszJ2B0a).setRequestBody(jSONObjectEszJ2B0a.toString()).setRequestHeaders(map).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str2);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }
}
