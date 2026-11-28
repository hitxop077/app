package net.one97.paytm.InAppPushNotification;

import C6.AAnYcst;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.os.PersistableBundle;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Date;
import java.util.Set;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRNotificationPublisherService extends JobService {
    public boolean aXYSYCVY(int i10) {
        return i10 == 10 || i10 == 11 || i10 == 12;
    }

    public boolean eLbhX59K(int i10, Context context) {
        String str;
        String str2;
        switch (i10) {
            case 10:
                str = SFMiYa.BUS_PUSH_LAST_DATE;
                str2 = SFMiYa.BUS_PUSH_COUNT;
                break;
            case 11:
                str = SFMiYa.TRAIN_PUSH_LAST_DATE;
                str2 = SFMiYa.TRAIN_PUSH_COUNT;
                break;
            case 12:
                str = SFMiYa.FLIGHT_PUSH_LAST_DATE;
                str2 = SFMiYa.FLIGHT_PUSH_COUNT;
                break;
            default:
                str = "";
                str2 = str;
                break;
        }
        AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        Gson gson = new Gson();
        String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo(str, "", true);
        if (strBsO5Vo.equals("")) {
            strBsO5Vo = null;
        }
        int iRJCQt16 = aAnYcstAXYSYCVY.rJCQt16(str2, 0, true);
        if (iRJCQt16 < 3) {
            aAnYcstAXYSYCVY.eTQUrp(str2, iRJCQt16 + 1, true);
            aAnYcstAXYSYCVY.wtGiK9b(str, gson.toJson(new Date()), true);
            return false;
        }
        Date date = (Date) gson.fromJson(strBsO5Vo, new TypeToken<Date>() { // from class: net.one97.paytm.InAppPushNotification.CJRNotificationPublisherService.2
        }.getType());
        Date date2 = new Date();
        if ((date2.getTime() - date.getTime()) / BonusExtensionDefaults.MILLIS_PER_DAY < 1) {
            return true;
        }
        aAnYcstAXYSYCVY.eTQUrp(str2, 1, true);
        aAnYcstAXYSYCVY.wtGiK9b(str, gson.toJson(date2), true);
        return false;
    }

    public boolean eszJ2B0a(Context context, int i10) {
        AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        Gson gson = new Gson();
        String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo(SFMiYa.UserDropVerticalList, "", true);
        if (strBsO5Vo.equals("")) {
            strBsO5Vo = null;
        }
        Set set = (Set) gson.fromJson(strBsO5Vo, new TypeToken<Set<Integer>>() { // from class: net.one97.paytm.InAppPushNotification.CJRNotificationPublisherService.1
        }.getType());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(set);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (i10 == ((Integer) arrayList.get(i11)).intValue()) {
                set.remove(Integer.valueOf(i10));
                aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.UserDropVerticalList, gson.toJson(set), true);
                return true;
            }
        }
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (jobParameters != null) {
            try {
                PersistableBundle extras = jobParameters.getExtras();
                int i10 = extras.getInt(SFMiYa.PUSH_REQUEST_CODE, -1);
                if (eszJ2B0a(getApplicationContext(), i10)) {
                    if (aXYSYCVY(i10) && eLbhX59K(i10, getApplicationContext())) {
                        return false;
                    }
                    NotificationManager notificationManager = (NotificationManager) getApplicationContext().getSystemService("notification");
                    Notification notificationZDWsfFRp = CJRInAppNotificationGenerator.zDWsfFRp(getApplicationContext(), extras.getString("ur_type"), extras.getString("ur_type"), extras.getString("push_message"), extras.getString("push_title"), extras.getString("utm_source"), extras.getString("utm_temd"));
                    notificationZDWsfFRp.flags |= 16;
                    notificationManager.notify(0, notificationZDWsfFRp);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
