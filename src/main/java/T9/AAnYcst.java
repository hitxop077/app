package T9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public static ArrayList aXYSYCVY(Signature[] signatureArr) {
        String string;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            byte[] byteArray = signature.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
                Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
                messageDigest.update(byteArray);
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                StringBuilder sb2 = new StringBuilder();
                int length = bArrDigest.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if (i10 != 0) {
                        sb2.append(SFMiYa.COLON);
                    }
                    String hexString = Integer.toHexString(bArrDigest[i10] & UByte.MAX_VALUE);
                    if (hexString.length() == 1) {
                        sb2.append("0");
                    }
                    sb2.append(hexString);
                }
                string = sb2.toString();
            } catch (NoSuchAlgorithmException unused) {
                string = null;
            }
            arrayList.add(string);
        }
        return arrayList;
    }

    public static ArrayList eszJ2B0a(PackageManager pm2, String packageName) {
        Intrinsics.checkNotNullParameter(pm2, "pm");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            if (Build.VERSION.SDK_INT < 28) {
                PackageInfo packageInfo = pm2.getPackageInfo(packageName, 64);
                if ((packageInfo != null ? packageInfo.signatures : null) != null) {
                    Signature[] signatureArr = packageInfo.signatures;
                    Intrinsics.checkNotNull(signatureArr);
                    if (signatureArr.length != 0) {
                        Signature[] signatureArr2 = packageInfo.signatures;
                        Intrinsics.checkNotNull(signatureArr2);
                        if (signatureArr2[0] != null) {
                            Signature[] signatureArr3 = packageInfo.signatures;
                            Intrinsics.checkNotNull(signatureArr3);
                            return aXYSYCVY(signatureArr3);
                        }
                    }
                }
                return null;
            }
            PackageInfo packageInfo2 = pm2.getPackageInfo(packageName, 134217728);
            if ((packageInfo2 != null ? packageInfo2.signingInfo : null) == null) {
                return null;
            }
            SigningInfo signingInfo = packageInfo2.signingInfo;
            Intrinsics.checkNotNull(signingInfo);
            if (signingInfo.hasMultipleSigners()) {
                SigningInfo signingInfo2 = packageInfo2.signingInfo;
                Intrinsics.checkNotNull(signingInfo2);
                Signature[] apkContentsSigners = signingInfo2.getApkContentsSigners();
                Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "getApkContentsSigners(...)");
                return aXYSYCVY(apkContentsSigners);
            }
            SigningInfo signingInfo3 = packageInfo2.signingInfo;
            Intrinsics.checkNotNull(signingInfo3);
            Signature[] signingCertificateHistory = signingInfo3.getSigningCertificateHistory();
            Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "getSigningCertificateHistory(...)");
            return aXYSYCVY(signingCertificateHistory);
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void eLbhX59K(Context context, String buildTimeString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buildTimeString, "buildTimeString");
        try {
            if (buildTimeString.length() == 0) {
                LogUtil.INSTANCE.getClass();
            } else if (Build.VERSION.SDK_INT >= 26) {
                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new W7Cnq5(new File(context.getApplicationInfo().sourceDir), this, buildTimeString, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "AppSignature", e10.toString(), null, 4, null);
        }
    }
}
