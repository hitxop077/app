package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.paytm.network.CJRVolley;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.c;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class UvR31Td implements VI3TfJlk {
    public static UvR31Td eLbhX59K;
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

    public UvR31Td(Context context, Fragment fragment) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = fragment;
    }

    public static synchronized UvR31Td wtGiK9b(Context context, Fragment fragment) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new UvR31Td(context, fragment);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        CJRVolley.getRequestQueue(this.eszJ2B0a).cancelAll(str);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void aXYSYCVY(DuP75 duP75, String str) {
        new com.paytmbank.walletnew.utilitycommon.MY3jR(this.eszJ2B0a, this.aXYSYCVY).aXYSYCVY(duP75, str);
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
        new com.paytmbank.walletnew.utilitycommon.MY3jR(this.eszJ2B0a, this.aXYSYCVY).eLbhX59K(duP75, str, str2, i10, str3);
    }

    @Override // com.paytmbank.walletnew.VI3TfJlk
    public void oZ7qYn(String str, String str2, DuP75 duP75, String str3) {
        HashMap map = new HashMap();
        Q5YIo q5YIo = new Q5YIo();
        UhFXwfhx uhFXwfhx = new UhFXwfhx(SDKConstants.SSO, p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a), "M", str2, "1", "V1");
        uhFXwfhx.eszJ2B0a("1");
        FjjWA4N fjjWA4N = new FjjWA4N();
        fjjWA4N.eszJ2B0a(str);
        fjjWA4N.zDWsfFRp("Retail");
        fjjWA4N.eLbhX59K(p497q7.Lx1jI.dhljW(this.eszJ2B0a));
        fjjWA4N.aXYSYCVY("WEB");
        fjjWA4N.dUI84("1");
        fjjWA4N.osx7Pl0E("OFFLINE");
        fjjWA4N.ivfTYNl("123456");
        q5YIo.eszJ2B0a(fjjWA4N);
        q5YIo.aXYSYCVY(uhFXwfhx);
        String strZDWsfFRp = c.eszJ2B0a.zDWsfFRp(q5YIo);
        map.put("Content-Type", "application/json");
        new HashMap().put("screen_name", getClass().getSimpleName());
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a().setModel(new HUx1xD()).setContext(this.eszJ2B0a).setUrl(AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_OFFLINE_PG_FETCH_BIN_DETAILS)).setRequestHeaders(map).setRequestBody(strZDWsfFRp).setScreenName(AddMoneyConstants.BANK_WALLET + getClass().getSimpleName()).setPaytmBankCommonApiListener(new MY3jR(duP75)).build();
        pBCommonNetworkCallBuild.setTag(str3);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }
}
