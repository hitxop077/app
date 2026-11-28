package G8;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.paytm.security.IdentifyEmu;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.paymentsBank.activity.BankFlowActivity;
import com.paytmbank.paymentsBank.customView.BankDebitCardViewHandler;
import com.paytmbank.paymentsBank.customView.DebitCardState;
import com.paytmbank.paymentsBank.listeners.IPaymentsBankListener;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PNhZ1c {
    public static boolean aXYSYCVY;
    public static final PNhZ1c eszJ2B0a = new PNhZ1c();
    public static final String eLbhX59K = "/system/app/Superuser.apk, /sbin/su, /system/bin/su, /system/xbin/su, /data/local/xbin/su, /data/local/bin/su, /system/sd/xbin/su, /system/bin/failsafe/su, /data/local/su, /su/bin/su";
    public static final String zDWsfFRp = "/system/xbin/which, su";

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a();

        void b();

        void c();
    }

    public final String aXYSYCVY(boolean z10, Activity activity) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isDebuggable", String.valueOf(p130e7.AAnYcst.eLbhX59K(activity)));
        jSONObject.put("isDebuggerConnected", String.valueOf(p130e7.AAnYcst.zDWsfFRp()));
        jSONObject.put("isDebuggerConnectedOrHasATracerID", p130e7.AAnYcst.zDWsfFRp());
        if (z10) {
            jSONObject.put("isAnEmu", p130e7.AAnYcst.aXYSYCVY(activity));
            jSONObject.put("Build.BRAND", Build.BRAND.toString());
            jSONObject.put("Build.DEVICE", Build.DEVICE.toString());
            jSONObject.put("Build.HARDWARE", Build.HARDWARE.toString());
            jSONObject.put("Build.MODEL", Build.MODEL.toString());
            jSONObject.put("Build.PRODUCT", Build.PRODUCT.toString());
            jSONObject.put("hasKnownDeviceId", IdentifyEmu.dUI84(activity));
            jSONObject.put("hasKnownImsi", IdentifyEmu.oZ7qYn(activity));
            jSONObject.put("hasKnownPhoneNumber", IdentifyEmu.rjljd6i(activity));
            jSONObject.put("hasEmulatorBuild", IdentifyEmu.ivfTYNl(activity));
            jSONObject.put("hasPipes", IdentifyEmu.qLLw0g());
            jSONObject.put("hasQEmuDrivers", IdentifyEmu.q1ORKN());
            jSONObject.put("hasGenyFiles", IdentifyEmu.osx7Pl0E());
            jSONObject.put("checkSupportedAIB", IdentifyEmu.aXYSYCVY());
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void dUI84(boolean z10) {
        if (FOuNY.n84TFkA9()) {
            if (z10 || !FOuNY.oyaOvpOs() || jAM6dcNA()) {
                zPJpxWz(z10);
            }
        }
    }

    public final void eLbhX59K() {
        BankDebitCardViewHandler.setCurrentCardState(DebitCardState.MASKED_CARD);
        BankDebitCardViewHandler.cancelTimer();
    }

    public final int eszJ2B0a(Context context) {
        return LzHtV.eszJ2B0a.eszJ2B0a(context, BankSharedPrefs.KEY_BANK_LAST_BOOT_COUNT, 0, true);
    }

    public final void ivfTYNl(MY3jR mY3jR) {
        uTIfLNK0(true);
        dUI84(false);
        mY3jR.c();
    }

    public final boolean jAM6dcNA() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        if (applicationContext != null) {
            PNhZ1c pNhZ1c = eszJ2B0a;
            int iEszJ2B0a = pNhZ1c.eszJ2B0a(applicationContext);
            try {
                int iM7KrVcu = p497q7.LNd998w.m7KrVcu(applicationContext);
                if (iM7KrVcu <= iEszJ2B0a) {
                    return false;
                }
                pNhZ1c.zDWsfFRp(iM7KrVcu, applicationContext);
                return true;
            } catch (Settings.SettingNotFoundException unused) {
                eszJ2B0a.zDWsfFRp(iEszJ2B0a + 1, applicationContext);
            }
        }
        return true;
    }

    public final String mTWLV() {
        return "paytm";
    }

    public final boolean oZ7qYn(PBNetworkCustomError pBNetworkCustomError) {
        if (pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 401) {
            return true;
        }
        if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != 410) {
            return pBNetworkCustomError != null && pBNetworkCustomError.getStatusCode() == 403;
        }
        return true;
    }

    public final void osx7Pl0E(Activity activity, MY3jR bankSecurityListener) {
        Intrinsics.checkNotNullParameter(bankSecurityListener, "bankSecurityListener");
        if (!StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), "release", true)) {
            ivfTYNl(bankSecurityListener);
            return;
        }
        if (!FOuNY.eImdmIyv()) {
            rjljd6i(activity, bankSecurityListener);
            return;
        }
        if (!p130e7.AAnYcst.eLbhX59K(activity) && !p130e7.AAnYcst.zDWsfFRp() && !p130e7.AAnYcst.ivfTYNl()) {
            rjljd6i(activity, bankSecurityListener);
        } else {
            qLLw0g(false, activity);
            bankSecurityListener.a();
        }
    }

    public final boolean q1ORKN() {
        String str = Build.TAGS;
        return str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) "test-keys", false, 2, (Object) null);
    }

    public final void qLLw0g(boolean z10, Activity activity) {
        PaymentsBankHelper.getImplListener().logHawkEyeEventForRootedDeviceCheck(activity, BankFlowActivity.class.getName(), "APP_TEMP_SECURITY_LOG", "", aXYSYCVY(z10, activity));
    }

    public final boolean rJCQt16() {
        return aXYSYCVY;
    }

    public final void rjljd6i(Activity activity, MY3jR mY3jR) {
        if (FOuNY.sMxPLer() && !rJCQt16() && rtsRj()) {
            uTIfLNK0(false);
            dUI84(true);
            mY3jR.b();
            return;
        }
        IPaymentsBankListener implListener = PaymentsBankHelper.getImplListener();
        Boolean boolValueOf = implListener != null ? Boolean.valueOf(implListener.getBooleanFromGTM("bankEnableEmuCheckV3", false)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue() || !p130e7.AAnYcst.aXYSYCVY(activity)) {
            ivfTYNl(mY3jR);
        } else {
            qLLw0g(true, activity);
            mY3jR.a();
        }
    }

    public final boolean rtsRj() {
        return q1ORKN() || uYRSwDm() || yxejkub();
    }

    public final void uTIfLNK0(boolean z10) {
        aXYSYCVY = z10;
    }

    public final boolean uYRSwDm() {
        String strQLLw0g = FOuNY.qLLw0g();
        String strQLLw0g2 = (strQLLw0g == null || strQLLw0g.length() == 0) ? eLbhX59K : FOuNY.qLLw0g();
        Intrinsics.checkNotNull(strQLLw0g2);
        List listSplit$default = StringsKt.split$default((CharSequence) strQLLw0g2, new String[]{","}, false, 0, 6, (Object) null);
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

    public final boolean yxejkub() {
        Process processExec;
        try {
            String strQ1ORKN = FOuNY.q1ORKN();
            String strQ1ORKN2 = (strQ1ORKN == null || strQ1ORKN.length() == 0) ? zDWsfFRp : FOuNY.q1ORKN();
            Intrinsics.checkNotNull(strQ1ORKN2);
            List listSplit$default = StringsKt.split$default((CharSequence) strQ1ORKN2, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            processExec = Runtime.getRuntime().exec((String[]) arrayList.toArray(new String[0]));
            try {
                boolean z10 = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
                processExec.destroy();
                return z10;
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
                return false;
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
    }

    public final void zDWsfFRp(int i10, Context context) {
        LzHtV.eszJ2B0a.osx7Pl0E(context, BankSharedPrefs.KEY_BANK_LAST_BOOT_COUNT, i10, true);
    }

    public final void zPJpxWz(boolean z10) {
        ItX6BnZf.eszJ2B0a.zDWsfFRp(z10);
    }
}
