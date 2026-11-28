package p254i8;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytmbank.commontools.appmanager.BankAppManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class JQAVH {
    public static List eszJ2B0a() {
        try {
            String string = BankAppManager.INSTANCE.aXYSYCVY().getString("bankErrorSdkVerticalList", "[gift_voucher, gift voucher, fastag, banksavingsaccount, bank, kyc_new, paymentsbank, ppbl, kyc, cdd, cdd_wallet, wallet_h5, wallet]");
            if (TextUtils.isEmpty(string)) {
                return new ArrayList(0);
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String[] strArr = (String[]) new Gson().fromJson(lowerCase, String[].class);
            List listAsList = Arrays.asList(Arrays.copyOf(strArr, strArr.length));
            Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
            return listAsList;
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }
}
