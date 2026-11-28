package b8fb4bsn;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XR9Xco {
    public static final HicDZW eszJ2B0a = new HicDZW("PhoneskyVerificationUtils");

    public static boolean eszJ2B0a(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(SFConstants.COM_ANDROID_VENDING, 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(SFConstants.COM_ANDROID_VENDING, 64).signatures;
                if (signatureArr == null || (signatureArr.length) == 0) {
                    eszJ2B0a.ivfTYNl("Phonesky package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
                } else {
                    for (Signature signature : signatureArr) {
                        String strEszJ2B0a = Jg4Z0Io9.eszJ2B0a(signature.toByteArray());
                        if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEszJ2B0a)) {
                            return true;
                        }
                        String str = Build.TAGS;
                        if ((str.contains("dev-keys") || str.contains("test-keys")) && "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEszJ2B0a)) {
                            return true;
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }
}
