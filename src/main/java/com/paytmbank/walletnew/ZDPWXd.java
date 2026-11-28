package com.paytmbank.walletnew;

import X7.bmQ.LXsi;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZDPWXd implements TjMcvU {
    public static ZDPWXd eLbhX59K;
    public final Fragment aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public MY3jR(DuP75 duP75) {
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

    public ZDPWXd(Context context, Fragment fragment) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = fragment;
    }

    public static synchronized ZDPWXd wtGiK9b(Context context, Fragment fragment) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new ZDPWXd(context, fragment);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.TjMcvU
    public void aXYSYCVY(DuP75 duP75, String str) {
        new com.paytmbank.walletnew.utilitycommon.MY3jR(this.eszJ2B0a, this.aXYSYCVY).aXYSYCVY(duP75, str);
    }

    @Override // com.paytmbank.walletnew.TjMcvU
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
        new com.paytmbank.walletnew.utilitycommon.MY3jR(this.eszJ2B0a, this.aXYSYCVY).eLbhX59K(duP75, str, str2, i10, str3);
    }

    @Override // com.paytmbank.walletnew.TjMcvU
    public void zPJpxWz(String str, DuP75 duP75, String str2) {
        try {
            if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                NetworkCustomError networkCustomError = new NetworkCustomError();
                networkCustomError.setmAlertTitle(LXsi.fuVENTZuyGoeoHe);
                networkCustomError.setAlertMessage("You are not connected to internet");
                return;
            }
            HashMap map = new HashMap();
            map.put("Authorization", p497q7.Lx1jI.m7KrVcu());
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("session_token", p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
            XpQK7.eszJ2B0a().setUrl(p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_TOKEN))).setRequestHeaders(map).setContext(this.eszJ2B0a).setRequestBody("grant_type=" + URLEncoder.encode("password", "UTF-8") + "&login_id=" + URLEncoder.encode(AZpXlk8.eszJ2B0a.zDWsfFRp(this.eszJ2B0a.getApplicationContext(), "mobile", "", true), "UTF-8") + "&login_secret=" + URLEncoder.encode(str, "UTF-8") + "&scope=" + URLEncoder.encode("bank_txn", "UTF-8") + "&login_id_type=" + URLEncoder.encode(p524r4.HicDZW.KEY_PHONE, "UTF-8") + "&login_secret_type=" + URLEncoder.encode("passcode", "UTF-8")).setScreenName(this.eszJ2B0a.getClass().getSimpleName()).setModel(new AOkjayE()).setPaytmBankCommonApiListener(new MY3jR(duP75)).build().performNetworkRequest();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
