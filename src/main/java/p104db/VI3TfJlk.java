package p104db;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VI3TfJlk {
    public final HashMap aXYSYCVY;
    public final PackageManager eszJ2B0a;

    public VI3TfJlk(PackageManager pm2) {
        Intrinsics.checkNotNullParameter(pm2, "pm");
        this.eszJ2B0a = pm2;
        this.aXYSYCVY = new HashMap();
    }

    public final boolean eszJ2B0a(String pkg, Set allowedSha256Hex) {
        boolean zHasSigningCertificate;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(allowedSha256Hex, "allowedSha256Hex");
        boolean z10 = false;
        if (allowedSha256Hex.isEmpty()) {
            return false;
        }
        if (!allowedSha256Hex.isEmpty()) {
            Iterator it2 = allowedSha256Hex.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                HashMap map = this.aXYSYCVY;
                String str2 = pkg + "|" + str;
                Object objValueOf = map.get(str2);
                if (objValueOf == null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 28) {
                            PackageManager packageManager = this.eszJ2B0a;
                            if (str.length() % 2 != 0) {
                                throw new IllegalArgumentException("odd-length hex");
                            }
                            int length = str.length() / 2;
                            byte[] bArr = new byte[length];
                            for (int i10 = 0; i10 < length; i10++) {
                                int i11 = i10 * 2;
                                bArr[i10] = (byte) (Character.digit(str.charAt(i11 + 1), 16) + (Character.digit(str.charAt(i11), 16) << 4));
                            }
                            zHasSigningCertificate = packageManager.hasSigningCertificate(pkg, bArr, 1);
                            zHasSigningCertificate = false;
                            break;
                        }
                        Signature[] signatureArr = this.eszJ2B0a.getPackageInfo(pkg, 64).signatures;
                        if (signatureArr == null) {
                            zHasSigningCertificate = false;
                            break;
                        }
                        int length2 = signatureArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length2) {
                                zHasSigningCertificate = false;
                                break;
                            }
                            byte[] byteArray = signatureArr[i12].toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
                            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                            if (StringsKt.equals(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) IMpOqqn.ihueSqAL, 30, (Object) null), str, true)) {
                                zHasSigningCertificate = true;
                                break;
                            }
                            i12++;
                        }
                    } catch (Exception e10) {
                        LogUtil.INSTANCE.error("MaliciousAppDetection", e10.toString(), e10);
                    }
                    objValueOf = Boolean.valueOf(zHasSigningCertificate);
                    map.put(str2, objValueOf);
                }
                if (((Boolean) objValueOf).booleanValue()) {
                    z10 = true;
                    break;
                }
            }
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        allowedSha256Hex.size();
        logUtil.getClass();
        return z10;
    }
}
