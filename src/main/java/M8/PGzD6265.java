package M8;

import androidx.fragment.app.FragmentActivity;
import com.paytmbank.ppssdk.C2;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class PGzD6265 {
    public static boolean eszJ2B0a(C2 data, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.vo5p9AUA;
        if (str != null) {
            str.length();
        }
        p497q7.VX4rr.eLbhX59K(fragmentActivity);
        if (fragmentActivity != null) {
            BankMTPpsUtils.INSTANCE.isAppInstalled(fragmentActivity, "com.whatsapp");
        }
        String str2 = data.vo5p9AUA;
        if (str2 == null || str2.length() == 0 || data.i2VlO || !p497q7.VX4rr.eLbhX59K(fragmentActivity)) {
            return false;
        }
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type android.content.Context");
        return bankMTPpsUtils.isAppInstalled(fragmentActivity, "com.whatsapp") && !data.zigsCJW;
    }
}
