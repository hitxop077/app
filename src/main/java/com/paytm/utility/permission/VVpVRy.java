package com.paytm.utility.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.utils.ErrorUtility;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p497q7.Db8eU7XV;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VVpVRy {
    public static final HashMap aXYSYCVY;
    public static boolean eszJ2B0a = true;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum MY3jR {
        LOCATION("LOCATION"),
        FILE("FILE"),
        IMAGE("IMAGE"),
        CONTACTS("CONTACTS"),
        MICROPHONE("MICROPHONE"),
        CAMERA("CAMERA"),
        FILE_AND_LOCATION("FILE_AND_LOCATION"),
        VIDEO("VIDEO"),
        AUDIO_FILE("AUDIO_FILE"),
        MOBILE_NETWORK("MOBILE_NETWORK"),
        AUTH(ErrorUtility.AUTH),
        GROUPED("GROUPED"),
        SMS("SMS"),
        PHONE_STATE("PHONE_STATE"),
        BODY_SENSOR("BODY_SENSOR"),
        DEFAULT(SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY),
        CALL("CALL");

        public final String consentTypeValue;

        MY3jR(String str) {
            this.consentTypeValue = str;
        }
    }

    static {
        HashMap map = new HashMap();
        aXYSYCVY = map;
        int i10 = Db8eU7XV.permission_location;
        map.put("android.permission.ACCESS_FINE_LOCATION", Integer.valueOf(i10));
        map.put("android.permission.ACCESS_COARSE_LOCATION", Integer.valueOf(i10));
        int i11 = Db8eU7XV.permission_sms;
        map.put("android.permission.READ_SMS", Integer.valueOf(i11));
        map.put("android.permission.SEND_SMS", Integer.valueOf(i11));
        map.put("android.permission.RECEIVE_SMS", Integer.valueOf(i11));
        map.put("android.permission.READ_PHONE_STATE", Integer.valueOf(Db8eU7XV.permission_read_phone_state));
        map.put("android.permission.READ_CONTACTS", Integer.valueOf(Db8eU7XV.permission_read_contacts));
        map.put("android.permission.READ_EXTERNAL_STORAGE", Integer.valueOf(Db8eU7XV.permission_read_external_storage));
        map.put("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(Db8eU7XV.permission_write_external_storage));
        map.put("android.permission.CAMERA", Integer.valueOf(Db8eU7XV.permission_camera));
        map.put("android.permission.RECORD_AUDIO", Integer.valueOf(Db8eU7XV.permission_record_audio));
        map.put("android.permission.BODY_SENSORS", Integer.valueOf(Db8eU7XV.permission_body_sensor));
        map.put("android.permission.BLUETOOTH_CONNECT", Integer.valueOf(Db8eU7XV.permission_bluetooth));
        map.put("android.permission.POST_NOTIFICATIONS", Integer.valueOf(Db8eU7XV.permission_post_notifications));
    }

    public static void dUI84(Context context, String str, MY3jR mY3jR, String str2, String str3, String str4, JQAVH jqavh, Boolean bool) {
        eszJ2B0a(context, new String[]{str}, null, null, str2, str3, str4, mY3jR, jqavh, bool.booleanValue());
    }

    public static boolean eLbhX59K(Context context, String str) {
        return fc6oya3h.RFQ3AA8.eszJ2B0a(context, str) == 0;
    }

    public static void eszJ2B0a(Context context, String[] strArr, ArrayList arrayList, String str, String str2, String str3, String str4, MY3jR mY3jR, JQAVH jqavh, boolean z10) {
        String str5;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        boolean z11 = true;
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (Build.VERSION.SDK_INT > 28 && (str5 = strArr[i10]) == "android.permission.WRITE_EXTERNAL_STORAGE") {
                arrayList2.add(str5);
            } else if (context.checkSelfPermission(strArr[i10]) != 0) {
                if (z11) {
                    z11 = false;
                }
                arrayList3.add(strArr[i10]);
                if (arrayList == null || arrayList.size() <= 0 || i10 >= arrayList.size()) {
                    arrayList4.add(Boolean.FALSE);
                } else {
                    arrayList4.add((Boolean) arrayList.get(i10));
                }
            } else {
                arrayList2.add(strArr[i10]);
                Utils.eszJ2B0a.osx7Pl0E(context, strArr[i10]);
            }
        }
        if (z11) {
            jqavh.onGranted(context, arrayList2);
            PermissionConsentDialogBase.egPsQi(context, str4, "all permissions already granted", "All Permissions Already Granted", arrayList2, str3, str2);
            return;
        }
        com.paytm.utility.permission.MY3jR mY3jRAXYSYCVY = GU39Hcg.eszJ2B0a.aXYSYCVY(context, arrayList3, mY3jR, str2);
        if (str == null || str.isEmpty()) {
            str = mY3jRAXYSYCVY.getOptions().settingsText;
        }
        PermissionConsentDialog.INSTANCE.eszJ2B0a((FragmentActivity) context, arrayList3, arrayList2, arrayList4, str, str2, str3, str4, mY3jRAXYSYCVY, jqavh, z10);
    }

    public static void oZ7qYn(Context context, String str, boolean z10, MY3jR mY3jR, String str2, String str3, String str4, JQAVH jqavh) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(z10));
        eszJ2B0a(context, new String[]{str}, arrayList, null, str2, str3, str4, mY3jR, jqavh, false);
    }

    public static void osx7Pl0E(Context context, String str, MY3jR mY3jR, String str2, String str3, String str4, JQAVH jqavh) {
        eszJ2B0a(context, new String[]{str}, null, null, str2, str3, str4, mY3jR, jqavh, false);
    }

    public static void q1ORKN(Context context, String[] strArr, Boolean[] boolArr, MY3jR mY3jR, String str, String str2, String str3, JQAVH jqavh, Boolean bool) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, boolArr);
        eszJ2B0a(context, strArr, arrayList, null, str, str2, str3, mY3jR, jqavh, bool.booleanValue());
    }

    public static void qLLw0g(Context context, String[] strArr, boolean z10, MY3jR mY3jR, String str, String str2, String str3, JQAVH jqavh) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            arrayList.add(Boolean.valueOf(z10));
        }
        eszJ2B0a(context, strArr, arrayList, null, str, str2, str3, mY3jR, jqavh, false);
    }

    public static void rjljd6i(Context context, String[] strArr, MY3jR mY3jR, String str, String str2, String str3, JQAVH jqavh) {
        eszJ2B0a(context, strArr, null, null, str, str2, str3, mY3jR, jqavh, false);
    }

    public static boolean zDWsfFRp(Context context, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, (String) list.get(i10)) != 0) {
                return false;
            }
        }
        return true;
    }

    public static void zPJpxWz(Context context, String[] strArr, MY3jR mY3jR, String str, String str2, String str3, JQAVH jqavh, Boolean bool) {
        eszJ2B0a(context, strArr, null, null, str, str2, str3, mY3jR, jqavh, bool.booleanValue());
    }

    public static Bv3FS aXYSYCVY(Activity activity, String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28 && "android.permission.WRITE_EXTERNAL_STORAGE".equals(str)) {
            return Bv3FS.GRANTED;
        }
        if (eLbhX59K(activity, str)) {
            return Bv3FS.GRANTED;
        }
        if (i10 < 33 && "android.permission.POST_NOTIFICATIONS".equals(str)) {
            return Bv3FS.UNAVAILABLE;
        }
        if (i10 >= 33 && lLImZ.WguDgXaDXCXkJ.equals(str)) {
            return Bv3FS.UNAVAILABLE;
        }
        if (ypmo8tp.AAnYcst.eTQUrp(activity, str)) {
            return Bv3FS.DENIED_CAN_ASK;
        }
        return Utils.eszJ2B0a.aXYSYCVY(activity, str) ? Bv3FS.BLOCKED : Bv3FS.NEVER_ASKED;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static class AAnYcst implements Serializable {
        boolean createNewTask;
        String rationaleDialogTitle;
        boolean sendBlockedToSettings;
        String settingsDialogMessage;
        String settingsDialogTitle;
        String settingsText;

        private AAnYcst() {
            this.settingsText = "";
            this.rationaleDialogTitle = "";
            this.settingsDialogTitle = "";
            this.settingsDialogMessage = "";
            this.sendBlockedToSettings = true;
            this.createNewTask = false;
        }

        public AAnYcst sendDontAskAgainToSettings(boolean z10) {
            this.sendBlockedToSettings = z10;
            return this;
        }

        public AAnYcst setCreateNewTask(boolean z10) {
            this.createNewTask = z10;
            return this;
        }

        public AAnYcst setRationaleDialogTitle(String str) {
            this.rationaleDialogTitle = str;
            return this;
        }

        public AAnYcst setSettingsDialogMessage(String str) {
            this.settingsDialogMessage = str;
            return this;
        }

        public AAnYcst setSettingsDialogTitle(String str) {
            this.settingsDialogTitle = str;
            return this;
        }

        public AAnYcst setSettingsText(String str) {
            this.settingsText = str;
            return this;
        }

        public AAnYcst(Context context) {
            this.settingsText = "";
            this.rationaleDialogTitle = "";
            this.settingsDialogTitle = "";
            this.settingsDialogMessage = "";
            this.sendBlockedToSettings = true;
            this.createNewTask = false;
            this.settingsText = context.getString(Db8eU7XV.settings_dialog_text);
            int i10 = Db8eU7XV.settings_dialog_title;
            this.rationaleDialogTitle = context.getString(i10);
            this.settingsDialogTitle = context.getString(i10);
        }
    }

    public static void ivfTYNl(String str) {
    }
}
