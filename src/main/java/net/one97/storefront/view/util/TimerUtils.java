package net.one97.storefront.view.util;

import android.text.TextUtils;
import android.widget.ImageView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.constant.TimerDateFormat;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.SFDateUtils;
import net.one97.storefront.view.customviews.TimerView;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002J!\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J \u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010#\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010$\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010%\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010&\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020 H\u0002J\u0010\u0010)\u001a\u00020 2\b\u0010\u000f\u001a\u0004\u0018\u00010\bJ\u0010\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lnet/one97/storefront/view/util/TimerUtils;", "", "<init>", "()V", "ONE_MILLISECOND", "", "THRESHOLD_DIGIT_LIMIT", "SF_TIMER_OBJ_KEY", "", "SF_TIMER_OBJ_PULSE_KEY", "hasValidTimerData", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "checkForLessOrEqualThan99", SFMiYa.AUTOMATIC_EXPIRY_DATE, "dateFormat", "timerLogs", "", RkpDetection.RKP_TAG, "logMessage", "timerLogs$storefront_release", "calculateBannerHeight", "bannerImage", "Landroid/widget/ImageView;", "fireCustomPulseForTimer", "sfItem", "isClick", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getDateFormatterForDDHHMMSS", "timeInSeconds", "", "getHoursFormatterForDDHHMMSS", "getMinutesFormatterForDDHHMMSSorHHMMSS", "getHoursFormatterForHHMMSS", "getSecondsFormatterForMMSSorHHMMSSorDDHHMMSS", "getMinutesFormatterForMMSS", "getSecondsFormatterForSS", "stringFormatter", "data", "getTimeDifference", "getTimer", "Lnet/one97/storefront/view/customviews/TimerView;", "getDynamicTimeInFormat", "expiryTime", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TimerUtils {
    public static final int $stable = 0;
    public static final TimerUtils INSTANCE = new TimerUtils();
    public static final int ONE_MILLISECOND = 1000;
    public static final String SF_TIMER_OBJ_KEY = "sf_timer_view_obj";
    public static final String SF_TIMER_OBJ_PULSE_KEY = "sf_timer_pulse";
    public static final int THRESHOLD_DIGIT_LIMIT = 99;

    private TimerUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void calculateBannerHeight$lambda$0(ImageView imageView) {
        int height = imageView.getHeight();
        int i10 = (int) (height / imageView.getContext().getResources().getDisplayMetrics().density);
        timerLogs$storefront_release$default(INSTANCE, null, "bannerImage.height in px: " + height + ", in dp: " + i10, 1, null);
    }

    private final boolean checkForLessOrEqualThan99(String expiryDate, String dateFormat) {
        long timeDifference = getTimeDifference(expiryDate) / ((long) 1000);
        String upperCase = dateFormat.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase, TimerDateFormat.DAY.getFormat())) {
            return Integer.parseInt(getDateFormatterForDDHHMMSS(timeDifference)) <= 99;
        }
        if (Intrinsics.areEqual(upperCase, TimerDateFormat.MINUTE.getFormat())) {
            return Integer.parseInt(getMinutesFormatterForMMSS(timeDifference)) <= 99;
        }
        if (Intrinsics.areEqual(upperCase, TimerDateFormat.SECOND.getFormat())) {
            return Integer.parseInt(getSecondsFormatterForSS(timeDifference)) <= 99;
        }
        return Integer.parseInt(getHoursFormatterForHHMMSS(timeDifference)) <= 99;
    }

    public static /* synthetic */ void fireCustomPulseForTimer$default(TimerUtils timerUtils, Item item, boolean z10, IGAHandlerListener iGAHandlerListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        timerUtils.fireCustomPulseForTimer(item, z10, iGAHandlerListener);
    }

    private final String stringFormatter(long data) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(data)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ void timerLogs$storefront_release$default(TimerUtils timerUtils, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "TIMER_UTILS";
        }
        timerUtils.timerLogs$storefront_release(str, str2);
    }

    public final int calculateBannerHeight(final ImageView bannerImage) {
        Intrinsics.checkNotNullParameter(bannerImage, "bannerImage");
        bannerImage.post(new Runnable() { // from class: uq.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                TimerUtils.calculateBannerHeight$lambda$0(bannerImage);
            }
        });
        timerLogs$storefront_release$default(this, null, "Flow here", 1, null);
        return (int) (bannerImage.getHeight() / bannerImage.getContext().getResources().getDisplayMetrics().density);
    }

    public final void fireCustomPulseForTimer(Item sfItem, boolean isClick, IGAHandlerListener igaHandlerListener) {
        Intrinsics.checkNotNullParameter(sfItem, "sfItem");
        Intrinsics.checkNotNullParameter(igaHandlerListener, "igaHandlerListener");
        timerLogs$storefront_release("fireCustomPulseForTimer", "sfItem: " + sfItem + ", isClick: " + isClick);
        timerLogs$storefront_release("TimerPulse", "Pulse fired successfully" + sfItem.getmName() + " , " + sfItem.getPosition());
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_label", String.valueOf(getTimeDifference(sfItem.getmExpiryDate()) / ((long) 1000)));
        if (isClick) {
            map.put("event_action", "cdtimer_banner_clicked");
            igaHandlerListener.fireCustomClickImpression(sfItem, map);
        } else {
            map.put("event_action", "cdtimer_displayed");
            igaHandlerListener.fireCustomImpression(sfItem, map);
        }
    }

    public final String getDateFormatterForDDHHMMSS(long timeInSeconds) {
        return stringFormatter(timeInSeconds / ((long) SFMiYa.SMS_UPLOAD_FREQUENCY));
    }

    public final String getDynamicTimeInFormat(long expiryTime) {
        long j10 = expiryTime / ((long) 1000);
        long j11 = SFMiYa.SMS_UPLOAD_FREQUENCY;
        long j12 = j10 / j11;
        long j13 = 3600;
        long j14 = (j10 % j11) / j13;
        long j15 = 60;
        long j16 = (j10 % j13) / j15;
        long j17 = j10 % j15;
        StringBuilder sb2 = new StringBuilder();
        if (j12 > 0) {
            sb2.append(j12 + "d : ");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j14)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb2.append(str + "h : ");
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j16)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb2.append(str2 + "m : ");
        String str3 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j17)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        sb2.append(str3 + "s");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public final String getHoursFormatterForDDHHMMSS(long timeInSeconds) {
        return stringFormatter((timeInSeconds % ((long) SFMiYa.SMS_UPLOAD_FREQUENCY)) / ((long) 3600));
    }

    public final String getHoursFormatterForHHMMSS(long timeInSeconds) {
        return stringFormatter(timeInSeconds / ((long) 3600));
    }

    public final String getMinutesFormatterForDDHHMMSSorHHMMSS(long timeInSeconds) {
        return stringFormatter((timeInSeconds % ((long) 3600)) / ((long) 60));
    }

    public final String getMinutesFormatterForMMSS(long timeInSeconds) {
        return stringFormatter(timeInSeconds / ((long) 60));
    }

    public final String getSecondsFormatterForMMSSorHHMMSSorDDHHMMSS(long timeInSeconds) {
        return stringFormatter(timeInSeconds % ((long) 60));
    }

    public final String getSecondsFormatterForSS(long timeInSeconds) {
        return stringFormatter(timeInSeconds);
    }

    public final long getTimeDifference(String expiryDate) {
        try {
            Long lSfDateInUTCMillis = SFDateUtils.INSTANCE.sfDateInUTCMillis(expiryDate);
            if (lSfDateInUTCMillis == null) {
                return -1L;
            }
            long jLongValue = lSfDateInUTCMillis.longValue();
            Long currentTimerBasedOnSFResponse = SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse();
            Intrinsics.checkNotNullExpressionValue(currentTimerBasedOnSFResponse, "getCurrentTimerBasedOnSFResponse(...)");
            return jLongValue - currentTimerBasedOnSFResponse.longValue();
        } catch (Exception e10) {
            timerLogs$storefront_release$default(this, null, "getTimeDifference: Exception: " + e10.getMessage(), 1, null);
            return -1L;
        }
    }

    public final TimerView getTimer(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Object obj = item.getStateMap().get(SF_TIMER_OBJ_KEY);
        if (obj instanceof TimerView) {
            return (TimerView) obj;
        }
        return null;
    }

    public final boolean hasValidTimerData(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!item.isCacheResponse() && getTimeDifference(item.getmExpiryDate()) > 0) {
            timerLogs$storefront_release$default(this, null, "HANDLE TIMER ", 1, null);
            SFJsonObject customProperties = item.getCustomProperties();
            boolean z10 = (!customProperties.containsKey("show_label") || TextUtils.isEmpty(customProperties.getString("show_label"))) ? false : customProperties.getBoolean("show_label");
            String string = item.getCustomProperties().getString(SFMiYa.DATE_FORMAT);
            String string2 = item.getCustomProperties().getString("label_alignment");
            timerLogs$storefront_release("TimerValidation", "showLabel: " + z10 + ", dateFormat: " + string + ", timerPosition: " + string2);
            if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string) && !TextUtils.isEmpty(item.getmExpiryDate())) {
                String str = item.getmExpiryDate();
                Intrinsics.checkNotNull(string);
                if (checkForLessOrEqualThan99(str, string)) {
                    timerLogs$storefront_release("TimerValidationTime", "Timer is valid, totalComputation time == " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    return true;
                }
            }
        }
        timerLogs$storefront_release("TimerValidationTime", "Timer is invalid, totalComputation time == " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return false;
    }

    public final void timerLogs$storefront_release(String TAG, String logMessage) {
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
    }
}
