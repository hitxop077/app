package net.one97.paytm.oauth.h5;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AfGFIA {
    public static final AfGFIA eszJ2B0a = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.eszJ2B0a = reason;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Failed(reason=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.h5.AfGFIA$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1700MY3jR extends MY3jR {
            public static final C1700MY3jR eszJ2B0a = new C1700MY3jR();

            public C1700MY3jR() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C1700MY3jR);
            }

            public int hashCode() {
                return 573967626;
            }

            public String toString() {
                return "ConnectionsFallbackRequired";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(String launchPath) {
                super(null);
                Intrinsics.checkNotNullParameter(launchPath, "launchPath");
                this.eszJ2B0a = launchPath;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Success(launchPath=" + this.eszJ2B0a + ")";
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final boolean aXYSYCVY(Context context, PackageManager packageManager, ComponentName componentName) {
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 0);
            Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
            return activityInfo.exported || Intrinsics.areEqual(componentName.getPackageName(), context.getPackageName());
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    public final MY3jR dUI84(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return qLLw0g(activity, "android.settings.DATA_USAGE_SETTINGS", "Data usage settings");
    }

    public final boolean eLbhX59K(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        PackageManager packageManager = context.getPackageManager();
        ComponentName component = intent.getComponent();
        if (component != null) {
            Intrinsics.checkNotNull(packageManager);
            return aXYSYCVY(context, packageManager, component);
        }
        try {
            return packageManager.resolveActivity(intent, 65536) != null;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0010  */
    public final String eszJ2B0a(String str, Throwable th2) {
        String message = th2.getMessage();
        if (message == null) {
            message = th2.getClass().getSimpleName();
        } else {
            if (StringsKt.isBlank(message)) {
                message = null;
            }
            if (message == null) {
                message = th2.getClass().getSimpleName();
            }
        }
        return str + ": " + message;
    }

    public final MY3jR ivfTYNl(Activity activity, Intent intent, String str, String str2) {
        try {
            activity.startActivity(intent);
            return new MY3jR.RFQ3AA8(str);
        } catch (Exception e10) {
            return new MY3jR.AAnYcst(eszJ2B0a(str2, e10));
        }
    }

    public final MY3jR oZ7qYn(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return rjljd6i(activity, -1);
    }

    public final MY3jR osx7Pl0E(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return zPJpxWz(activity, "android.settings.panel.action.INTERNET_CONNECTIVITY", 2802);
    }

    public final MY3jR q1ORKN(Activity activity, String componentClass, int i10, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        ComponentName componentNameYxejkub = yxejkub(componentClass);
        if (componentNameYxejkub == null) {
            return new MY3jR.AAnYcst("Invalid component_class");
        }
        Intent intent = new Intent();
        intent.setComponent(componentNameYxejkub);
        if (i10 != -1) {
            intent.putExtra("android.provider.extra.SUB_ID", i10);
        }
        if (str != null) {
            intent.putExtra("spaActivityDestination", str);
        }
        if (eLbhX59K(activity, intent)) {
            return ivfTYNl(activity, intent, componentClass, "Activity launch failed for " + componentClass);
        }
        return new MY3jR.AAnYcst("Activity not found for " + componentClass);
    }

    public final MY3jR qLLw0g(Activity activity, String str, String str2) {
        Intent intent = new Intent(str);
        if (eLbhX59K(activity, intent)) {
            return ivfTYNl(activity, intent, str2, str2 + " not available");
        }
        return new MY3jR.AAnYcst(str2 + " not available: not resolved on this device");
    }

    public final MY3jR rjljd6i(Activity activity, int i10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent("android.settings.NETWORK_OPERATOR_SETTINGS");
        if (i10 != -1) {
            intent.putExtra("android.provider.extra.SUB_ID", i10);
        }
        return !eLbhX59K(activity, intent) ? new MY3jR.AAnYcst("Network operator settings not available: not resolved on this device") : ivfTYNl(activity, intent, "NETWORK_OPERATOR_SETTINGS", "Network operator settings not available");
    }

    public final MY3jR uTIfLNK0(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return qLLw0g(activity, "android.settings.WIFI_SETTINGS", "WiFi settings");
    }

    public final MY3jR uYRSwDm(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return zPJpxWz(activity, "android.settings.panel.action.WIFI", 2801);
    }

    public final ComponentName yxejkub(String componentClass) {
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        String string = StringsKt.trim((CharSequence) componentClass).toString();
        if (string.length() == 0 || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, '/', 0, false, 6, (Object) null)) <= 0 || iIndexOf$default >= string.length() - 1) {
            return null;
        }
        String strSubstring = string.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = string.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        if (StringsKt.startsWith$default(strSubstring2, ".", false, 2, (Object) null)) {
            strSubstring2 = strSubstring + strSubstring2;
        }
        return new ComponentName(strSubstring, strSubstring2);
    }

    public final MY3jR zDWsfFRp(Activity activity, Intent intent, int i10, String str, String str2) {
        try {
            activity.startActivityForResult(intent, i10);
            return new MY3jR.RFQ3AA8(str);
        } catch (Exception e10) {
            return new MY3jR.AAnYcst(eszJ2B0a(str2, e10));
        }
    }

    public final MY3jR zPJpxWz(Activity activity, String str, int i10) {
        Intent intent = new Intent(str);
        if (!eLbhX59K(activity, intent)) {
            return new MY3jR.AAnYcst("Panel not available on this device: not resolved");
        }
        return zDWsfFRp(activity, intent, i10, "Settings.Panel:" + str, "Panel not available on this device");
    }
}
