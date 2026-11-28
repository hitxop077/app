package tf9n8a5;

import android.app.Activity;
import android.widget.Toast;
import com.aa.util.encryption.AESHelper;
import easypay.manager.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MHwrO {
    public static byte[] aXYSYCVY(InputStream inputStream) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static byte[] eLbhX59K(byte[] bArr) {
        Activity currentActivity;
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String fileGCMKey = nativeInteractor.getFileGCMKey();
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = fileGCMKey.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String fileGCMIV = nativeInteractor.getFileGCMIV();
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes2 = fileGCMIV.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, Constants.ALGTHM_TYPE_AES);
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bytes2);
            Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
            cipher.init(2, secretKeySpec, gCMParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("DecryptGcmEncFile", e10.toString(), e10);
            if (!StringsKt.contains((CharSequence) e10.toString(), (CharSequence) "mac check in GCM failed", true) || (currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity()) == null) {
                return null;
            }
            currentActivity.runOnUiThread(new Runnable() { // from class: tf9n8a5.Xad7syi
                @Override // java.lang.Runnable
                public final void run() {
                    MHwrO.eszJ2B0a();
                }
            });
            return null;
        }
    }

    public static final void eszJ2B0a() {
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        Toast.makeText(currentActivity != null ? currentActivity.getApplicationContext() : null, "Unable to load feature/temp file", 0).show();
    }
}
