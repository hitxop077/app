package C8;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.widget.Toast;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.oauth.OauthModule;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public static /* synthetic */ boolean aXYSYCVY(W7Cnq5 w7Cnq5, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return w7Cnq5.eszJ2B0a(context, z10);
    }

    public static final void oZ7qYn(Function0 function0, Activity activity, Activity activity2, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        function0.invoke();
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(SFMiYa.KEY_PACKAGE, activity.getPackageName(), null));
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        PackageManager packageManager = activity.getPackageManager();
        if (packageManager == null || intent.resolveActivity(packageManager) == null) {
            Toast.makeText(activity, "No intent available to handle action", 0).show();
        } else {
            activity2.startActivity(intent);
        }
    }

    public static final void rjljd6i(Function0 function0, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    public static /* synthetic */ boolean zDWsfFRp(W7Cnq5 w7Cnq5, Activity activity, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return w7Cnq5.eLbhX59K(activity, z10);
    }

    public final void dUI84(final Activity activity, final Function0 onProceed, final Function0 onCancel, String str) {
        Intrinsics.checkNotNullParameter(onProceed, "onProceed");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        if (activity != null) {
            new AlertDialog.Builder(activity).setTitle(activity.getString(p498q8.JQAVH.permission_dialog_title)).setMessage(eszJ2B0a.ivfTYNl(activity, str)).setPositiveButton(activity.getString(p498q8.JQAVH.go_to_settings), new DialogInterface.OnClickListener() { // from class: C8.N1vNRFSd
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    W7Cnq5.oZ7qYn(onProceed, activity, activity, dialogInterface, i10);
                }
            }).setNegativeButton(activity.getString(p498q8.JQAVH.cancel), new DialogInterface.OnClickListener() { // from class: C8.XbU7b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    W7Cnq5.rjljd6i(onCancel, dialogInterface, i10);
                }
            }).setCancelable(false).create().show();
        }
    }

    public final boolean eLbhX59K(Activity activity, boolean z10) {
        if (OauthModule.getConfig().isSmsPermissionRequired() || !z10) {
            return VVpVRy.eLbhX59K(activity, "android.permission.SEND_SMS") && VVpVRy.eLbhX59K(activity, "android.permission.READ_SMS");
        }
        return true;
    }

    public final boolean eszJ2B0a(Context activity, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (OauthModule.getConfig().isPhoneStatePermissionRequired() || !z10) {
            return VVpVRy.eLbhX59K(activity, "android.permission.READ_PHONE_STATE");
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0053, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0074, please report this as an issue */
    public final SpannableString ivfTYNl(Activity activity, String str) {
        String str2;
        String string;
        if (str == null) {
            str2 = "";
            if (!aXYSYCVY(this, activity, false, 2, null)) {
                str2 = "" + activity.getString(p498q8.JQAVH.lbl_telephone);
            }
            if (!zDWsfFRp(this, activity, false, 2, null)) {
                if (str2.length() > 0) {
                    str2 = str2 + ", ";
                }
                str2 = str2 + activity.getString(p498q8.JQAVH.lbl_sms);
            }
            string = str2 + " permission";
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != -707913088) {
                if (iHashCode != 1102167595) {
                    if (iHashCode == 1901043637 && str.equals("location")) {
                        string = activity.getString(p498q8.JQAVH.lbl_location_permission);
                    } else {
                        str2 = "";
                        if (!aXYSYCVY(this, activity, false, 2, null)) {
                            str2 = "" + activity.getString(p498q8.JQAVH.lbl_telephone);
                        }
                        if (!zDWsfFRp(this, activity, false, 2, null)) {
                            if (str2.length() > 0) {
                                str2 = str2 + ", ";
                            }
                            str2 = str2 + activity.getString(p498q8.JQAVH.lbl_sms);
                        }
                        string = str2 + " permission";
                    }
                } else if (str.equals("sms_state")) {
                    string = activity.getString(p498q8.JQAVH.lbl_sms_permission);
                } else {
                    str2 = "";
                    if (!aXYSYCVY(this, activity, false, 2, null)) {
                        str2 = "" + activity.getString(p498q8.JQAVH.lbl_telephone);
                    }
                    if (!zDWsfFRp(this, activity, false, 2, null)) {
                        if (str2.length() > 0) {
                            str2 = str2 + ", ";
                        }
                        str2 = str2 + activity.getString(p498q8.JQAVH.lbl_sms);
                    }
                    string = str2 + " permission";
                }
            } else if (str.equals("phone_state")) {
                string = activity.getString(p498q8.JQAVH.lbl_phone_permission);
            } else {
                str2 = "";
                if (!aXYSYCVY(this, activity, false, 2, null)) {
                    str2 = "" + activity.getString(p498q8.JQAVH.lbl_telephone);
                }
                if (!zDWsfFRp(this, activity, false, 2, null)) {
                    if (str2.length() > 0) {
                        str2 = str2 + ", ";
                    }
                    str2 = str2 + activity.getString(p498q8.JQAVH.lbl_sms);
                }
                string = str2 + " permission";
            }
        }
        String str3 = string;
        Intrinsics.checkNotNull(str3);
        String string2 = activity.getString(p498q8.JQAVH.permission_dialog_body_updated, str3);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string2, str3, 0, false, 6, (Object) null);
        int length = iIndexOf$default + str3.length();
        String string3 = activity.getString(p498q8.JQAVH.settings);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string2, string3, 0, false, 6, (Object) null);
        int length2 = iIndexOf$default2 + string3.length();
        String string4 = activity.getString(p498q8.JQAVH.app_permissions);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        int iIndexOf$default3 = StringsKt.indexOf$default((CharSequence) string2, string4, 0, false, 6, (Object) null);
        int length3 = string4.length() + iIndexOf$default3;
        try {
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default2, length2, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default3, length3, 33);
            if (!TextUtils.isEmpty(str3)) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 33);
                return spannableString;
            }
        } catch (IndexOutOfBoundsException e10) {
            e10.printStackTrace();
        }
        return spannableString;
    }

    public final boolean osx7Pl0E(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return eszJ2B0a(activity, false) && eLbhX59K(activity, false);
    }
}
