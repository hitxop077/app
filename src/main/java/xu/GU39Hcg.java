package xu;

import Z9.ANa7XE;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ListOfUnsecuredApps;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg {
    public static void aXYSYCVY(Intent intent, String str) {
        try {
            AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
            Activity currentActivity = companion.getCurrentActivity();
            if (currentActivity == null) {
                return;
            }
            if (intent.resolveActivity(currentActivity.getPackageManager()) != null) {
                currentActivity.startActivity(intent);
                return;
            }
            Activity currentActivity2 = companion.getCurrentActivity();
            if (currentActivity2 != null) {
                Intent intent2 = new Intent();
                intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts(p497q7.SFMiYa.KEY_PACKAGE, str, null));
                currentActivity2.startActivity(intent2);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ClickHandler", e10.toString(), e10);
        }
    }

    public static final void eszJ2B0a(ListOfUnsecuredApps details, GU39Hcg this$0, View view) {
        Intrinsics.checkNotNullParameter(details, "$details");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String appPackageName = details.getAppPackageName();
        if (appPackageName == null) {
            return;
        }
        String typeOfPermission = details.getTypeOfPermission();
        if (Intrinsics.areEqual(typeOfPermission, "isAnyInstalledAppHaveAccessibilityPermission")) {
            this$0.getClass();
            if (ANa7XE.pGHyP()) {
                return;
            }
            aXYSYCVY(new Intent("android.settings.ACCESSIBILITY_SETTINGS"), appPackageName);
            return;
        }
        if (Intrinsics.areEqual(typeOfPermission, "isAdminPermissionEnable")) {
            this$0.getClass();
            if (ANa7XE.pGHyP()) {
                return;
            }
            Intent component = new Intent().setComponent(new ComponentName("com.android.settings", "com.android.settings.DeviceAdminSettings"));
            Intrinsics.checkNotNullExpressionValue(component, "setComponent(...)");
            aXYSYCVY(component, appPackageName);
            return;
        }
        this$0.getClass();
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts(p497q7.SFMiYa.KEY_PACKAGE, appPackageName, null));
            currentActivity.startActivity(intent);
        }
    }

    public final void eLbhX59K(Jg4Z0Io9 holder, final ListOfUnsecuredApps details) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(details, "details");
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: xu.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.eszJ2B0a(details, this, view);
            }
        });
    }
}
