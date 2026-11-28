package hirp4pk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.androidbrowserhelper.trusted.NotificationPermissionRequestActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JQAVH implements LNd998w {
    @Override // hirp4pk.LNd998w
    public Bundle eszJ2B0a(Context context, String str, Bundle bundle, y2bg43qq.SFMiYa sFMiYa) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("success", false);
        String string = bundle.getString("notificationChannelName");
        str.getClass();
        if (str.equals("checkNotificationPermission")) {
            if (!TextUtils.isEmpty(string)) {
                int i10 = !Lx1jI.eszJ2B0a(context, string) ? 1 : 0;
                if (i10 == 1 && !Bv3FS.aXYSYCVY(context)) {
                    i10 = 2;
                }
                bundle2.putInt("permissionStatus", i10);
                bundle2.putBoolean("success", true);
                return bundle2;
            }
        } else if (str.equals("getNotificationPermissionRequestPendingIntent") && !TextUtils.isEmpty(string)) {
            bundle2.putParcelable("notificationPermissionRequestPendingIntent", NotificationPermissionRequestActivity.eszJ2B0a(context, string));
            bundle2.putBoolean("success", true);
            return bundle2;
        }
        return bundle2;
    }
}
