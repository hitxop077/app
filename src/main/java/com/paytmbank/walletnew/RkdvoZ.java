package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RkdvoZ {
    public final Context eszJ2B0a;

    public RkdvoZ(Context context) {
        this.eszJ2B0a = context;
    }

    public String aXYSYCVY(Object... objArr) {
        try {
            StringBuilder sb2 = new StringBuilder(AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM("paymentCombinations"));
            int iIndexOf = sb2.indexOf("{userID}");
            sb2.replace(iIndexOf, iIndexOf + 8, com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a());
            sb2.append("?nonDefaultBankAccounts=true");
            return sb2.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public Map eszJ2B0a(Object... objArr) {
        HashMap map = new HashMap();
        String str = (!TextUtils.isEmpty(p497q7.Lx1jI.pXVfQS(this.eszJ2B0a)) ? p497q7.Lx1jI.pXVfQS(this.eszJ2B0a) : "") + System.currentTimeMillis();
        map.put(AddMoneyConstants.DESTINATION_PHONE, (String) objArr[0]);
        map.put(AddMoneyConstants.USER_TOKEN, p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        map.put(AddMoneyConstants.CACHE_CONTROL, "no-cache");
        map.put(p497q7.SFMiYa.REQUEST_TOKEN, str);
        return map;
    }
}
