package com.paytmbank.upgradeKyc;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.view.Window;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.security.IdentifyEmu;
import com.paytmbank.upgradeKyc.helper.GTMConstants;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycListener;
import com.paytmbank.upgradeKyc.utils.KycSharedPrefs;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.LNd998w;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static boolean aXYSYCVY;
    public static final C1280MY3jR eszJ2B0a = new C1280MY3jR(null);
    public static final String eLbhX59K = "/system/app/Superuser.apk, /sbin/su, /system/bin/su, /system/xbin/su, /data/local/xbin/su, /data/local/bin/su, /system/sd/xbin/su, /system/bin/failsafe/su, /data/local/su, /su/bin/su";
    public static final String zDWsfFRp = "/system/xbin/which, su";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void a();
    }

    /* JADX INFO: renamed from: com.paytmbank.upgradeKyc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1280MY3jR {
        public /* synthetic */ C1280MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String b10, boolean z10, boolean z11, boolean z12, Context application) throws JSONException {
            Intrinsics.checkNotNullParameter(b10, "b");
            Intrinsics.checkNotNullParameter(application, "application");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("PlayIntegrityRootedCheck", b10);
            jSONObject.put("LocalRootedCheck", z10);
            jSONObject.put("isOnlineResults", z11);
            jSONObject.put("isIntegrityResponse", z12);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final void dUI84(Context context, String str) {
            UpgradeKycHelper.INSTANCE.getUpgradeKycListener().logHawkEyeEventForRootedDeviceCheck(context, str, "APP_TEMP_SECURITY_LOG", "", eszJ2B0a(context));
        }

        public final void eLbhX59K(int i10, Context context) {
            S8.AAnYcst.eszJ2B0a.osx7Pl0E(context, KycSharedPrefs.INSTANCE.getKEY_KYC_LAST_BOOT_COUNT(), i10, true);
        }

        public final String eszJ2B0a(Context context) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isDebuggable", String.valueOf(p130e7.AAnYcst.eLbhX59K(context)));
            jSONObject.put("isDebuggerConnected", String.valueOf(p130e7.AAnYcst.zDWsfFRp()));
            jSONObject.put("isDebuggerConnectedOrHasATracerID", p130e7.AAnYcst.zDWsfFRp());
            boolean zAXYSYCVY = p130e7.AAnYcst.aXYSYCVY(context);
            jSONObject.put("isAnEmu", zAXYSYCVY);
            if (zAXYSYCVY) {
                jSONObject.put("Build.BRAND", Build.BRAND.toString());
                jSONObject.put("Build.DEVICE", Build.DEVICE.toString());
                jSONObject.put("Build.HARDWARE", Build.HARDWARE.toString());
                jSONObject.put("Build.MODEL", Build.MODEL.toString());
                jSONObject.put("Build.PRODUCT", Build.PRODUCT.toString());
                jSONObject.put("hasKnownPhoneNumber", IdentifyEmu.rjljd6i(context));
                jSONObject.put("hasPipes", IdentifyEmu.qLLw0g());
                jSONObject.put("hasQEmuDrivers", IdentifyEmu.q1ORKN());
                jSONObject.put("hasGenyFiles", IdentifyEmu.osx7Pl0E());
                jSONObject.put("checkSupportedAIB", IdentifyEmu.aXYSYCVY());
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final void ivfTYNl(Activity activity, Context context, AAnYcst aAnYcst) {
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                String name = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                dUI84(context, name);
            }
            aAnYcst.a();
        }

        public final String jAM6dcNA() {
            return "paytm";
        }

        public final boolean mTWLV() {
            Process processExec = null;
            try {
                UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
                String string = companion != null ? companion.getString(GTMConstants.BANK_ROOT_CHECK_M3_KEY_LIST) : null;
                if (string == null || string.length() == 0) {
                    string = MY3jR.zDWsfFRp;
                }
                List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
                }
                processExec = Runtime.getRuntime().exec((String[]) arrayList.toArray(new String[0]));
                boolean z10 = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
                processExec.destroy();
                return z10;
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
                return false;
            }
        }

        public final boolean n84TFkA9() {
            return zPJpxWz() || yxejkub() || mTWLV();
        }

        public final void oZ7qYn(Context context, String str, boolean z10) {
            if (uTIfLNK0(z10, context)) {
                com.paytmbank.upgradeKyc.AAnYcst.eszJ2B0a.eLbhX59K(z10, str, context);
            }
        }

        public final void osx7Pl0E(Context applicationContext, Activity activity, AAnYcst rootedDeviceListener) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            Intrinsics.checkNotNullParameter(rootedDeviceListener, "rootedDeviceListener");
            UpgradeKycHelper.Companion companion = UpgradeKycHelper.INSTANCE;
            if (!StringsKt.equals(companion.getUpgradeKycListener().getBuildConfigBuildType(), "release", true)) {
                ivfTYNl(activity, applicationContext, rootedDeviceListener);
                return;
            }
            UpgradeKycGTMHelper companion2 = UpgradeKycGTMHelper.INSTANCE.getInstance();
            Intrinsics.checkNotNull(companion2);
            if (!companion2.getBoolean(GTMConstants.KYC_ENABLE_ROOTED_CHECK_V2, false) || oyaOvpOs()) {
                if (!rtsRj(applicationContext)) {
                    ivfTYNl(activity, applicationContext, rootedDeviceListener);
                    return;
                }
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                String name = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                dUI84(applicationContext, name);
                companion.getUpgradeKycListener().openRootedDeviceActivity(activity, 1);
                return;
            }
            rjljd6i(true);
            if (n84TFkA9()) {
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                String name2 = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                oZ7qYn(applicationContext, name2, true);
                companion.getUpgradeKycListener().openRootedDeviceActivity(activity, 0);
                rjljd6i(false);
                return;
            }
            if (rtsRj(applicationContext)) {
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                String name3 = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                dUI84(applicationContext, name3);
                companion.getUpgradeKycListener().openRootedDeviceActivity(activity, 1);
                return;
            }
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            String name4 = activity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
            oZ7qYn(applicationContext, name4, false);
            String name5 = activity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
            dUI84(applicationContext, name5);
            rootedDeviceListener.a();
        }

        public final boolean oyaOvpOs() {
            return MY3jR.aXYSYCVY;
        }

        public final boolean q1ORKN(String str) {
            return Lx1jI.yFlnvGrD(str);
        }

        public final boolean qLLw0g(Context context, NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(error, "error");
            if ((error.getStatusCode() != 401 && error.getStatusCode() != 403 && error.getStatusCode() != 410) || !(context instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return false;
            }
            UpgradeKycHelper.INSTANCE.getUpgradeKycListener().openAJRAuthActivity(activity);
            return true;
        }

        public final boolean rJCQt16(Context context) {
            int iUYRSwDm = uYRSwDm(context);
            try {
                int iM7KrVcu = LNd998w.m7KrVcu(context);
                if (iM7KrVcu <= iUYRSwDm) {
                    return false;
                }
                eLbhX59K(iM7KrVcu, context);
                return true;
            } catch (Settings.SettingNotFoundException unused) {
                eLbhX59K(iUYRSwDm + 1, context);
                return true;
            }
        }

        public final void rjljd6i(boolean z10) {
            MY3jR.aXYSYCVY = z10;
        }

        public final boolean rtsRj(Context context) {
            UpgradeKycGTMHelper.Companion companion = UpgradeKycGTMHelper.INSTANCE;
            UpgradeKycGTMHelper companion2 = companion.getInstance();
            Boolean boolValueOf = companion2 != null ? Boolean.valueOf(companion2.getBoolean("kycEnableTemperingCheck", false)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return p130e7.AAnYcst.eLbhX59K(context) || p130e7.AAnYcst.zDWsfFRp() || p130e7.AAnYcst.ivfTYNl();
            }
            UpgradeKycGTMHelper companion3 = companion.getInstance();
            Boolean boolValueOf2 = companion3 != null ? Boolean.valueOf(companion3.getBoolean("kycEnableEmuCheckV3", false)) : null;
            Intrinsics.checkNotNull(boolValueOf2);
            if (boolValueOf2.booleanValue()) {
                return p130e7.AAnYcst.aXYSYCVY(context);
            }
            return false;
        }

        public final boolean uTIfLNK0(boolean z10, Context context) {
            UpgradeKycGTMHelper.Companion companion = UpgradeKycGTMHelper.INSTANCE;
            UpgradeKycGTMHelper companion2 = companion.getInstance();
            Intrinsics.checkNotNull(companion2);
            if (companion2.getBoolean(GTMConstants.KYC_IS_LOG_ROOTED_CHECK_ENABLED_V2, false)) {
                if (!z10) {
                    UpgradeKycGTMHelper companion3 = companion.getInstance();
                    Intrinsics.checkNotNull(companion3);
                    if (!companion3.getBoolean(GTMConstants.KYC_IS_BOOT_CHECK_ENABLE, true) || rJCQt16(context)) {
                    }
                }
                return true;
            }
            return false;
        }

        public final int uYRSwDm(Context context) {
            return S8.AAnYcst.eszJ2B0a.eszJ2B0a(context, KycSharedPrefs.INSTANCE.getKEY_KYC_LAST_BOOT_COUNT(), 0, true);
        }

        public final boolean yxejkub() {
            UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
            String string = companion != null ? companion.getString(GTMConstants.BANK_ROOT_CHECK_M2_KEY_LIST) : null;
            if (string == null || string.length() == 0) {
                string = MY3jR.eLbhX59K;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                if (new File((String) obj).exists()) {
                    return true;
                }
            }
            return false;
        }

        public final void zDWsfFRp(Activity activity) {
            Window window;
            UpgradeKycListener upgradeKycListenerForHome = UpgradeKycHelper.INSTANCE.getUpgradeKycListenerForHome();
            if (!StringsKt.equals(upgradeKycListenerForHome != null ? upgradeKycListenerForHome.getBuildConfigBuildType() : null, "release", true) || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.setFlags(8192, 8192);
        }

        public final boolean zPJpxWz() {
            String str = Build.TAGS;
            return str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) "test-keys", false, 2, (Object) null);
        }

        public C1280MY3jR() {
        }
    }
}
