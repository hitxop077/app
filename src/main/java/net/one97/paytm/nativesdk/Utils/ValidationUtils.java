package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.widget.Toast;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.Calendar;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0007J\u001c\u0010\u0015\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/ValidationUtils;", "", "<init>", "()V", "isValidJSON", "", "inputJSON", "", "isValidIFSCode", "str", "expiryValidate", "value", "isValidDouble", "validateBankAccountNumber", "accountNumber", "isPaytmOtpValidated", "context", "Landroid/content/Context;", "getIfNonGenericErrorCode", "currentErrorCode", "getIfUpiDisableErrorCode", "getIfErrorCodeInList", "errorCodeListString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ValidationUtils {
    public static final int $stable = 0;
    public static final ValidationUtils INSTANCE = new ValidationUtils();

    private ValidationUtils() {
    }

    @JvmStatic
    public static final boolean expiryValidate(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i10 = 0;
        for (int i11 = 0; i11 < value.length(); i11++) {
            if (value.charAt(i11) == '/') {
                i10++;
            }
        }
        if (i10 != 1) {
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) value, new String[]{"/"}, false, 0, 6, (Object) null);
        Pattern patternCompile = Pattern.compile("^[0-9]\\d*$");
        if (listSplit$default.size() >= 2 && patternCompile.matcher((CharSequence) listSplit$default.get(0)).matches() && patternCompile.matcher((CharSequence) listSplit$default.get(1)).matches()) {
            int i12 = Integer.parseInt((String) listSplit$default.get(0));
            int i13 = Integer.parseInt(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL + listSplit$default.get(1));
            Calendar calendar = Calendar.getInstance();
            int i14 = calendar.get(1);
            int i15 = calendar.get(2);
            if (1 <= i12 && i12 < 13 && (i13 > i14 || (i13 == i14 && i12 > i15))) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean getIfErrorCodeInList(String currentErrorCode, String errorCodeListString) {
        if (currentErrorCode == null || currentErrorCode.length() == 0 || errorCodeListString == null || errorCodeListString.length() == 0) {
            return false;
        }
        return StringsKt.split$default((CharSequence) errorCodeListString, new String[]{","}, false, 0, 6, (Object) null).contains(currentErrorCode);
    }

    @JvmStatic
    public static final boolean getIfNonGenericErrorCode(String currentErrorCode) {
        return getIfErrorCodeInList(currentErrorCode, GTMLoader.getString(SDKConstants.PG_KEY_UPI_NON_GENERIC_ERROR_CODES, ""));
    }

    @JvmStatic
    public static final boolean getIfUpiDisableErrorCode(String currentErrorCode) {
        return getIfErrorCodeInList(currentErrorCode, GTMLoader.getString(SDKConstants.PG_KEY_UPI_DISABLE_ERROR_CODES, ""));
    }

    @JvmStatic
    public static final boolean isPaytmOtpValidated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
            return true;
        }
        Toast.makeText(context, context.getString(R.string.pg_otp_not_validated), 0).show();
        return false;
    }

    @JvmStatic
    public static final boolean isValidDouble(String str) {
        if (str == null) {
            return true;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isValidIFSCode(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return Pattern.compile("^[A-Z]{4}0[A-Z0-9]{6}$").matcher(str).matches();
    }

    @JvmStatic
    public static final boolean isValidJSON(String inputJSON) {
        try {
            new Gson().fromJson(inputJSON, Object.class);
            return true;
        } catch (JsonSyntaxException unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean validateBankAccountNumber(String accountNumber) {
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        return Pattern.compile("^\\d{9,18}$").matcher(accountNumber).find();
    }
}
