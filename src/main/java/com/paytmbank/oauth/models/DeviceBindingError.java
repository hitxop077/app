package com.paytmbank.oauth.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.SdkException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/paytmbank/oauth/models/DeviceBindingError;", "", "<init>", "(Ljava/lang/String;I)V", "VERIFICATION_FAILED", "APP_SWITCHED", "SMS_SENDING_FAILED", "SINGLE_SIM_MISMATCH", "DUAL_SIM_MISMATCH", "ACCOUNT_BLOCKED", "NETWORK_FAILED", SdkException.NETWORK_TIMEOUT, "LIMIT_REACHED", "NO_SIM_CARD_FOUND", "DEB_DOES_NOT_EXIST", "PHONE_STATE_PERMISSION_NOT_AVAILABLE", "SIM_MISMATCH", "POPUP_CLOSED", "NOT_LOGGED_IN", "AIRPLANE_MODE_ON", SDKConstants.API_ERROR, "LOGIN_WITH_OTHER_MOBILE_NUMBER", "NO_MOBILE_NUMBER", "USER_BACK_PRESSED", "UNDEFINED", "INTERVENE_FAIL", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum DeviceBindingError {
    VERIFICATION_FAILED,
    APP_SWITCHED,
    SMS_SENDING_FAILED,
    SINGLE_SIM_MISMATCH,
    DUAL_SIM_MISMATCH,
    ACCOUNT_BLOCKED,
    NETWORK_FAILED,
    NETWORK_TIMEOUT,
    LIMIT_REACHED,
    NO_SIM_CARD_FOUND,
    DEB_DOES_NOT_EXIST,
    PHONE_STATE_PERMISSION_NOT_AVAILABLE,
    SIM_MISMATCH,
    POPUP_CLOSED,
    NOT_LOGGED_IN,
    AIRPLANE_MODE_ON,
    API_ERROR,
    LOGIN_WITH_OTHER_MOBILE_NUMBER,
    NO_MOBILE_NUMBER,
    USER_BACK_PRESSED,
    UNDEFINED,
    INTERVENE_FAIL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DeviceBindingError> getEntries() {
        return $ENTRIES;
    }
}
