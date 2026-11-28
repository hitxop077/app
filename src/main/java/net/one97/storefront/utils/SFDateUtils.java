package net.one97.storefront.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/utils/SFDateUtils;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFDateUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TIMEZONE_GMT = "GMT";
    private static final String TIMEZONE_IST = "IST";
    private static final String TIMEZONE_UTC = "UTC";
    private static final String dateFormatEddMMMyyyyHHmmssz = "E, dd MMM yyyy HH:mm:ss z";
    private static final String sfDateFormatForGMT = "EEE, dd MMM yyyy HH:mm:ss 'GMT'";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u0005H\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/utils/SFDateUtils$Companion;", "", "<init>", "()V", "dateFormatEddMMMyyyyHHmmssz", "", "sfDateFormatForGMT", "TIMEZONE_GMT", "TIMEZONE_IST", "TIMEZONE_UTC", "getTimeFromEddMMMyyyyHHmmsszDateFormat", "localFormat", "s", "formatMillisToSFDate", "millis", "", "sfDateInUTCMillis", "sfDateFormat", "(Ljava/lang/String;)Ljava/lang/Long;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final String formatMillisToSFDate(long millis) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SFDateUtils.sfDateFormatForGMT, Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            String str = simpleDateFormat.format(new Date(millis));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @JvmStatic
        public final String getTimeFromEddMMMyyyyHHmmsszDateFormat() {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SFDateUtils.dateFormatEddMMMyyyyHHmmssz);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFDateUtils.TIMEZONE_GMT));
                return simpleDateFormat.format(new Date());
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return "";
            }
        }

        @JvmStatic
        public final String localFormat(String s10) {
            if (s10 == null) {
                return s10;
            }
            if (s10.length() <= 0) {
                return s10;
            }
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) s10, SFDateUtils.TIMEZONE_GMT, 0, false, 6, (Object) null);
            if (iLastIndexOf$default == -1) {
                return s10;
            }
            String strSubstring = s10.substring(0, iLastIndexOf$default + 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        @JvmStatic
        public final Long sfDateInUTCMillis(String sfDateFormat) {
            if (sfDateFormat != null) {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SFDateUtils.sfDateFormatForGMT, Locale.ENGLISH);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    Date date = simpleDateFormat.parse(sfDateFormat);
                    if (date != null) {
                        return Long.valueOf(date.getTime());
                    }
                    return null;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final String formatMillisToSFDate(long j10) {
        return INSTANCE.formatMillisToSFDate(j10);
    }

    @JvmStatic
    public static final String getTimeFromEddMMMyyyyHHmmsszDateFormat() {
        return INSTANCE.getTimeFromEddMMMyyyyHHmmsszDateFormat();
    }

    @JvmStatic
    public static final String localFormat(String str) {
        return INSTANCE.localFormat(str);
    }

    @JvmStatic
    public static final Long sfDateInUTCMillis(String str) {
        return INSTANCE.sfDateInUTCMillis(str);
    }
}
