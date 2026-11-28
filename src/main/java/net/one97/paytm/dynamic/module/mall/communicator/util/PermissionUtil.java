package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import java.util.ArrayList;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class PermissionUtil {
    public static final int REQUEST_PERMISSION_DO_NOT_SHOW_RATIONALE = 0;
    public static final int REQUEST_PERMISSION_SHOW_RATIONALE = 1;
    private static final String VERTICAL_NAME = "Marketplace-paytm";

    public static boolean checkCameraPermission(Activity activity) {
        return fc6oya3h.RFQ3AA8.eszJ2B0a(activity, "android.permission.CAMERA") == 0;
    }

    public static boolean checkReadExternalStorage(Context context) {
        return VVpVRy.eLbhX59K(context, "android.permission.READ_EXTERNAL_STORAGE");
    }

    public static boolean checkWriteExternalStoragePermission(Activity activity) {
        return VVpVRy.eLbhX59K(activity, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean isElevanMigrated() {
        return Build.VERSION.SDK_INT < 29;
    }

    public static boolean isVersionMarshmallowAndAbove() {
        return true;
    }

    public static void openAppSettingPage(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(SFMiYa.KEY_PACKAGE, context.getPackageName(), null));
        context.startActivity(intent);
    }

    public static void requestStoragePermission(Context context, String str, String str2, String str3) {
        VVpVRy.rjljd6i(context, new String[]{str}, VVpVRy.MY3jR.FILE, VERTICAL_NAME, str2, str3, new JQAVH() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.PermissionUtil.1
            @Override // com.paytm.utility.permission.JQAVH
            public void onDenied(Context context2, ArrayList<String> arrayList) {
                super.onDenied(context2, arrayList);
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onGranted(Context context2, ArrayList<String> arrayList) {
            }
        });
    }

    public static void requestWriteExternalPermission(Activity activity, String str, String str2) {
        requestStoragePermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE", str, str2);
    }

    public static int shouldShowRequestPermissionRationaleState(String[] strArr, int[] iArr, String str, Activity activity) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            if (iArr[i10] == -1) {
                if (ypmo8tp.AAnYcst.eTQUrp(activity, str2)) {
                    return str.equals(str2) ? 1 : -1;
                }
                return 0;
            }
        }
        return -1;
    }

    public static boolean verifyPermissions(int[] iArr) {
        if (iArr.length < 1) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 != 0) {
                return false;
            }
        }
        return true;
    }
}
