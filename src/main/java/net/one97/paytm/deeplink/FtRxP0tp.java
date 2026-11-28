package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import java.util.Objects;
import net.one97.paytm.dynamic.module.paytm_money.PmLiteControllerActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FtRxP0tp {
    public static FtRxP0tp eszJ2B0a;

    public static void aXYSYCVY(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.oZ7qYn("isUserConsentCompleted", true);
        aAnYcstAXYSYCVY.oZ7qYn("userUploadedPanImage", true);
        aAnYcstAXYSYCVY.oZ7qYn("username", true);
        aAnYcstAXYSYCVY.oZ7qYn("hasInvested", true);
        aAnYcstAXYSYCVY.oZ7qYn("isInvestmentReady", true);
        aAnYcstAXYSYCVY.oZ7qYn(CJRWWalletKYCDetailsKeys.KYC_STATUS, true);
        aAnYcstAXYSYCVY.oZ7qYn("sleekCardTimeStamp", true);
    }

    public static FtRxP0tp eLbhX59K() {
        FtRxP0tp ftRxP0tp = eszJ2B0a;
        return ftRxP0tp == null ? new FtRxP0tp() : ftRxP0tp;
    }

    public static void ivfTYNl(Context context, DeepLinkData deepLinkData) {
        Objects.toString(deepLinkData);
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClass(context, PmLiteControllerActivity.class);
        intent.putExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_DEEP_LINK, true);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        context.startActivity(intent);
    }

    public static JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        ivfTYNl(context, deepLinkData);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public boolean eszJ2B0a(DeepLinkData deepLinkData) {
        deepLinkData.getUrlType();
        return deepLinkData.getUrlType().equals(p497q7.SFMiYa.URL_TYPE_PAYTM_MONEY_LANDING) || deepLinkData.getUrlType().equals("paytmmoney.com") || deepLinkData.getUrlType().equals("www.paytmmoney.com") || deepLinkData.getUrlType().equals("stocks-mini.paytmmoney.com");
    }
}
