package net.one97.paytm.upi;

import android.content.Context;
import android.text.TextUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItX6BnZf {
    public static boolean eszJ2B0a;

    public static int aXYSYCVY(Context context) {
        return CPitRVD.eszJ2B0a(context.getApplicationContext()).rJCQt16("is_select_bank_interval", 0, false);
    }

    public static int eLbhX59K(Context context) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("upi_pop_up_logic");
        if (!TextUtils.isEmpty(strMO2eijT)) {
            String[] strArrSplit = strMO2eijT.split(",");
            if (strArrSplit.length > 2) {
                return Integer.parseInt(strArrSplit[2]);
            }
        }
        return -1;
    }

    public static boolean eszJ2B0a(Context context) {
        int iELbhX59K = eLbhX59K(context);
        long jRtsRj = CPitRVD.aXYSYCVY(context.getApplicationContext()).rtsRj("upi_qr_home_dialog_time", 0L, true);
        if (iELbhX59K <= 0) {
            return false;
        }
        if (jRtsRj <= 0) {
            return true;
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jRtsRj));
        return TimeUnit.DAYS.convert(timeInMillis - calendar.getTimeInMillis(), TimeUnit.MILLISECONDS) >= ((long) iELbhX59K);
    }

    public static void ivfTYNl(Context context) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).nyeBEo("upi_qr_home_dialog_time", System.currentTimeMillis(), true);
    }

    public static void zDWsfFRp(Context context, Rk.MY3jR mY3jR) {
    }
}
