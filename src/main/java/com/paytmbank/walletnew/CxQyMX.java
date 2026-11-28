package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Intent;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CxQyMX {
    public static volatile CxQyMX eszJ2B0a;

    public static CxQyMX eszJ2B0a() {
        if (eszJ2B0a == null) {
            synchronized (CxQyMX.class) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new CxQyMX();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public ArrayList aXYSYCVY(String[] strArr) {
        try {
            return new ArrayList(Arrays.asList(strArr));
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public void eLbhX59K(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            LzJQZf.eszJ2B0a("/wallet/add-money", "Wallet", activity);
            Intent intent = new Intent(activity, PassbookHelper.getImplListener().getWalletAdmoneyActivity());
            intent.putExtra("intent_extra_wallet_type", "wallet_type_add");
            activity.startActivityForResult(intent, 128);
        } catch (Exception unused) {
        }
    }
}
