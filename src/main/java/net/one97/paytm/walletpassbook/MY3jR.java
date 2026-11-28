package net.one97.paytm.walletpassbook;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import java.io.Serializable;
import java.util.Objects;
import net.one97.paytm.EmailMobileActivity;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRUserDefaultInfo;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.wallet.CJRP2BStatus;
import net.one97.paytm.p414p2b.P2BDataProvider;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.UvR31Td;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static Object aXYSYCVY(Object obj, Class cls) {
        try {
            Gson gson = new Gson();
            Objects.toString(obj);
            Objects.toString(cls);
            Object objFromJson = gson.fromJson(gson.toJson(obj), (Class<Object>) cls);
            objFromJson.toString();
            return objFromJson;
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    public static Intent eLbhX59K(Context context) {
        CJRUserInfoV2 cJRUserInfoV2 = new CJRUserInfoV2();
        CJRUserDefaultInfo cJRUserDefaultInfo = new CJRUserDefaultInfo();
        cJRUserDefaultInfo.setEmail(Lx1jI.ajI4U(context));
        cJRUserDefaultInfo.setPhone(Lx1jI.jQ1un5PA(context));
        cJRUserInfoV2.setUserDefaultInfo(cJRUserDefaultInfo);
        Intent intent = new Intent(context, (Class<?>) EmailMobileActivity.class);
        intent.putExtra("email", cJRUserInfoV2.getUserDefaultInfo().getEmail());
        intent.putExtra("extra_home_data", cJRUserInfoV2);
        intent.putExtra(SFMiYa.MOBILE_EMAIL_FLAG, "email");
        return intent;
    }

    public static boolean eszJ2B0a(Activity activity, Exception exc) {
        return UvR31Td.ivfTYNl(activity, Uax1Qkb.eszJ2B0a.dUI84((PBNetworkCustomError) exc));
    }

    public static void ivfTYNl(Activity activity, Object obj, Intent intent) {
        P2BDataProvider.INSTANCE.eszJ2B0a();
        intent.setClass(activity, SendMoneyToBankActivity.class);
        intent.putExtra(SFMiYa.P2BStatus, (Serializable) aXYSYCVY(obj, CJRP2BStatus.class));
        intent.putExtra("is_from_passbook", true);
        intent.setFlags(67108864);
        activity.startActivity(intent);
    }

    public static String zDWsfFRp(Object obj) {
        return O0DWnU.osx7Pl0E((CJRPGTokenList) aXYSYCVY(obj, CJRPGTokenList.class));
    }
}
