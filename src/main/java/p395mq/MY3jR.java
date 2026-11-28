package p395mq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.paytmbank.walletnew.provider.AddMoneySdkHelper;
import fc6oya3h.RFQ3AA8;
import java.util.Objects;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR {
    public static volatile MY3jR eszJ2B0a;

    public static String aXYSYCVY(Context context, String str) {
        Cursor cursorQuery;
        if (RFQ3AA8.eszJ2B0a(context, "android.permission.READ_CONTACTS") != 0 || (cursorQuery = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, null, null)) == null) {
            return null;
        }
        String string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("display_name")) : null;
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return string;
    }

    public static MY3jR eLbhX59K() {
        synchronized (MY3jR.class) {
            try {
                if (eszJ2B0a == null) {
                    eszJ2B0a = new MY3jR();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eszJ2B0a;
    }

    public static String eszJ2B0a(String str) {
        if (str.contains(".com")) {
            return str.replaceAll(".com", "");
        }
        return str.contains(".COM") ? str.replaceAll(".COM", "") : str;
    }

    public void zDWsfFRp(Activity activity, String... strArr) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            LNd998w.wsnPLH("/wallet/add-money", "Wallet", activity.getApplicationContext());
            String str = (strArr == null || strArr.length <= 0) ? null : strArr[0];
            if (GTMLoader.pGHyP().ewis9() && !"wallet".equalsIgnoreCase(str)) {
                Intent gvOrAddMoneyIntent = AddMoneySdkHelper.getGvOrAddMoneyIntent(activity, null);
                Objects.requireNonNull(gvOrAddMoneyIntent);
                activity.startActivityForResult(gvOrAddMoneyIntent, 128);
            } else {
                Intent gvOrAddMoneyIntent2 = AddMoneySdkHelper.getGvOrAddMoneyIntent(activity, null);
                Objects.requireNonNull(gvOrAddMoneyIntent2);
                gvOrAddMoneyIntent2.putExtra("intent_extra_wallet_type", "wallet_type_add");
                activity.startActivityForResult(gvOrAddMoneyIntent2, 128);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public void ivfTYNl(Activity activity, String... strArr) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            LNd998w.wsnPLH(aOrlEQzSQza.VmcvpbELOW, "Wallet", activity.getApplicationContext());
            if (strArr != null && strArr.length > 0) {
                String str = strArr[0];
            }
            Intent gvOrAddMoneyIntent = AddMoneySdkHelper.getGvOrAddMoneyIntent(activity, null);
            Objects.requireNonNull(gvOrAddMoneyIntent);
            activity.startActivity(gvOrAddMoneyIntent);
            activity.finish();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
