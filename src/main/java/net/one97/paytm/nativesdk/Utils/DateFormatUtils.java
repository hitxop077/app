package net.one97.paytm.nativesdk.Utils;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001f\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/DateFormatUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "formatDateinMonthName", "dateInp", "formatDateIntoDateMonthYear", "input", "formatSubscriptionNextPaymentDate", "getSubscriptionNextPaymentDate", "dateString", "frequency", "inUnit", "", "getDateFromMiliSeconds", "timestamp", "", "format", "(Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DateFormatUtils {
    public static final int $stable = 0;
    public static final DateFormatUtils INSTANCE = new DateFormatUtils();
    private static final String TAG = "DateFormatUtils";

    private DateFormatUtils() {
    }

    @JvmStatic
    public static final String formatDateIntoDateMonthYear(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            Locale locale = Locale.ENGLISH;
            Date date = new SimpleDateFormat("EEE MMM dd '00:00:00 IST' yyyy", locale).parse(input);
            if (date == null) {
                return "";
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy", locale);
            return new DecimalFormat("00").format(Integer.valueOf(calendar.get(5))) + " " + new Formatter().format("%tb", calendar) + " '" + simpleDateFormat.format(calendar.getTime());
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @JvmStatic
    public static final String formatDateinMonthName(String dateInp) {
        Exception exc;
        Intrinsics.checkNotNullParameter(dateInp, "dateInp");
        String str = "";
        try {
            if (StringsKt.contains$default((CharSequence) dateInp, (CharSequence) ".", false, 2, (Object) null)) {
                dateInp = new Regex("[.]").split(dateInp, 0).get(0);
            }
            Locale locale = Locale.ENGLISH;
            Date date = new SimpleDateFormat(p497q7.SFMiYa.POSTCARD_CREATE_DATE_FORMAT_SRC, locale).parse(dateInp);
            if (date == null) {
                return "";
            }
            String str2 = new SimpleDateFormat("dd MMM yyyy hh:mm:ss aa", locale).format(date);
            try {
                List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 0, 6, (Object) null);
                if (str2.length() >= 2) {
                    return str2;
                }
                return listSplit$default.get(1) + " " + listSplit$default.get(0);
            } catch (Exception e10) {
                exc = e10;
                str = str2;
            }
        } catch (Exception e11) {
            exc = e11;
        }
        exc.printStackTrace();
        return str;
    }

    @JvmStatic
    public static final String formatSubscriptionNextPaymentDate(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            Locale locale = Locale.ENGLISH;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy", locale);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd MMM-yy", locale);
            Date date = simpleDateFormat.parse(input);
            if (date != null) {
                String str = simpleDateFormat2.format(date);
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return StringsKt.replace$default(str, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, " '", false, 4, (Object) null);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return input;
    }

    @JvmStatic
    public static final String getDateFromMiliSeconds(Long timestamp, String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Calendar calendar = Calendar.getInstance();
            if (timestamp == null) {
                return "";
            }
            calendar.setTimeInMillis(timestamp.longValue());
            String str = new SimpleDateFormat(format, Locale.ENGLISH).format(calendar.getTime());
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception e10) {
            LogUtility.e(TAG, e10.getMessage());
            return "";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final String getSubscriptionNextPaymentDate(String dateString, String frequency, int inUnit) {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Locale locale = Locale.ENGLISH;
        try {
            Date date = new SimpleDateFormat("EEE MMM dd '00:00:00 IST' yyyy", locale).parse(dateString);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy", locale);
            String str = date != null ? simpleDateFormat.format(date) : null;
            if (str != null && !Intrinsics.areEqual(str, simpleDateFormat.format(new Date()))) {
                return str;
            }
            Date date2 = str != null ? simpleDateFormat.parse(str) : null;
            Calendar calendar = Calendar.getInstance();
            if (date2 != null) {
                calendar.setTime(date2);
            }
            switch (frequency.hashCode()) {
                case -424289955:
                    if (!frequency.equals("SEMI_ANNUALLY")) {
                        return "";
                    }
                    calendar.add(2, inUnit * 6);
                    return simpleDateFormat.format(calendar.getTime());
                case 2660340:
                    if (!frequency.equals("WEEK")) {
                        return "";
                    }
                    calendar.add(3, inUnit);
                    return simpleDateFormat.format(calendar.getTime());
                case 2719805:
                    if (!frequency.equals("YEAR")) {
                        return "";
                    }
                    calendar.add(2, inUnit * 12);
                    return simpleDateFormat.format(calendar.getTime());
                case 73542240:
                    if (!frequency.equals(SDKConstants.COFT_CONSENT_POP_UP_MONTH)) {
                        return "";
                    }
                    calendar.add(2, inUnit);
                    return simpleDateFormat.format(calendar.getTime());
                case 515288589:
                    if (!frequency.equals("FORTNIGHT")) {
                        return "";
                    }
                    calendar.add(6, inUnit * 15);
                    return simpleDateFormat.format(calendar.getTime());
                case 1132696565:
                    if (!frequency.equals("BI_MONTHLY")) {
                        return "";
                    }
                    calendar.add(2, inUnit * 2);
                    return simpleDateFormat.format(calendar.getTime());
                case 1369386636:
                    if (!frequency.equals("QUARTER")) {
                        return "";
                    }
                    calendar.add(2, inUnit * 3);
                    return simpleDateFormat.format(calendar.getTime());
                default:
                    return "";
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return "";
        }
    }
}
