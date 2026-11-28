package p596tg;

import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum Bv3FS {
    USER_TYPED_EMPTY(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, DataTraceBuffer.STATUS_EMPTY),
    PHONE_HINT_PICKER("auto_mobile_number", DataTraceBuffer.STATUS_EMPTY),
    FROM_KEYBOARD("auto_mobile_number_keyboard", DataTraceBuffer.STATUS_EMPTY),
    CACHED_LEFT_ALONE(SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE),
    CACHED_THEN_EDITED(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE),
    CALLER_PREFILLED(SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "pre-filled");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String mobileFieldState;
    private final String mobileNumberSource;

    Bv3FS(String str, String str2) {
        this.mobileNumberSource = str;
        this.mobileFieldState = str2;
    }

    public static EnumEntries<Bv3FS> getEntries() {
        return $ENTRIES;
    }

    public final String getMobileFieldState() {
        return this.mobileFieldState;
    }

    public final String getMobileNumberSource() {
        return this.mobileNumberSource;
    }
}
