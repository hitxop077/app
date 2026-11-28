package net.one97.paytm.eventflux;

import androidx.camera.camera2.internal.compat.GU39Hcg;
import com.google.android.exoplayer2.OTtpwH;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.network.CellularNetworkHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b6\b\u0087\u0081\u0002\u0018\u0000 \u000b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8¨\u00069"}, d2 = {"Lnet/one97/paytm/eventflux/EventType;", "Lcom/paytm/eventflux/sdk/HicDZW;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "I", "getValue", "Companion", "STOREFRONT_EVENT", "KYC_ONBOARDING", "UPI_ONBOARDING", "HOME_EVENT", "SFEXTENSION_EVENT", "APP_IN_FOREGROUND", "APP_IN_BACKGROUND", "NATIVE_SHARE", "HAWKEYE_UPLOADS", "PERMISSIONS_STATE_CHANGE", "SMS_CONSENT_DISMISS", "SMS_FRAUD_SCAN_COMPLETE", "DARK_MODE_TOGGLE", "EVENT_PHOENIX", "EVENT_POSTPAID_ONBOARDING", "H5_TO_CASHBACK_CARDS", "UPDATE_CASHBACK_SUMMARY_EVENT", "H5_TO_ONBOARDING_JSON", "H5_TO_ONBOARDING_FOR_MAPPER", "MANDATE_INTENT_EVENT", "H5_UPI_PLUGIN_SDK_LITE_ONBOARDED", "H5_TO_NATIVE_FLOW", "H5_LAP_TO_NATIVE_JSON", "H5_TO_DISCOVERY", "PHOENIX_LANDING_PAGE_LOADED", "PHOENIX_ERROR_SCREEN_SHOWN", "OAUTH_USER_LOGGED_IN", "UPI_PROFILE_CHANGE_EVENT", "OAUTH_DEVICE_BINDING_SUCCESS", "OAUTH_SILENT_DEVICE_BINDING", "BIO_AUTH_DEREGISTER", "CHAT_EVENT", "CHAT_PPS_EVENT", "SUGGESTION_REFRESH", "WALLET_TRANSACTION_EVENT", "CASHBACK", "NATIVE_TO_H5_FLOW", "LITE_BALANCE_REFRESH", "POPUP_SHOW_OR_DISCARD_EVENT", "POPUP_FORCE_CLOSE_EVENT", "PPS_TO_PASSBOOK_EVENT", "PB_TAG_UPDATE", "MT_OFFLINE_TRANSACTION_STATUS_EVENT", "PASSBOOK_OFFLINE_TRANSACTION_STATUS_UI_EVENT", "KYC_DATA_UPDATE", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum EventType implements HicDZW {
    STOREFRONT_EVENT(1),
    KYC_ONBOARDING(6),
    UPI_ONBOARDING(3),
    HOME_EVENT(10),
    SFEXTENSION_EVENT(2),
    APP_IN_FOREGROUND(1001),
    APP_IN_BACKGROUND(1002),
    NATIVE_SHARE(1003),
    HAWKEYE_UPLOADS(1004),
    PERMISSIONS_STATE_CHANGE(1005),
    SMS_CONSENT_DISMISS(1006),
    SMS_FRAUD_SCAN_COMPLETE(1007),
    DARK_MODE_TOGGLE(1008),
    EVENT_PHOENIX(2000),
    EVENT_POSTPAID_ONBOARDING(2001),
    H5_TO_CASHBACK_CARDS(2009),
    UPDATE_CASHBACK_SUMMARY_EVENT(SFMiYa.READ_TEXT_MT_REQUEST_CODE),
    H5_TO_ONBOARDING_JSON(2100),
    H5_TO_ONBOARDING_FOR_MAPPER(2200),
    MANDATE_INTENT_EVENT(SDKConstants.REQUEST_LOCATION),
    H5_UPI_PLUGIN_SDK_LITE_ONBOARDED(2300),
    H5_TO_NATIVE_FLOW(2888),
    H5_LAP_TO_NATIVE_JSON(3222),
    H5_TO_DISCOVERY(2099),
    PHOENIX_LANDING_PAGE_LOADED(2400),
    PHOENIX_ERROR_SCREEN_SHOWN(2401),
    OAUTH_USER_LOGGED_IN(3000),
    UPI_PROFILE_CHANGE_EVENT(OTtpwH.ERROR_CODE_PARSING_CONTAINER_MALFORMED),
    OAUTH_DEVICE_BINDING_SUCCESS(OTtpwH.ERROR_CODE_PARSING_MANIFEST_MALFORMED),
    OAUTH_SILENT_DEVICE_BINDING(OTtpwH.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED),
    BIO_AUTH_DEREGISTER(OTtpwH.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED),
    CHAT_EVENT(4000),
    CHAT_PPS_EVENT(4100),
    SUGGESTION_REFRESH(4101),
    WALLET_TRANSACTION_EVENT(5000),
    CASHBACK(6000),
    NATIVE_TO_H5_FLOW(OTtpwH.ERROR_CODE_DRM_SCHEME_UNSUPPORTED),
    LITE_BALANCE_REFRESH(CellularNetworkHelper.DEFAULT_TIMEOUT_MS),
    POPUP_SHOW_OR_DISCARD_EVENT(8000),
    POPUP_FORCE_CLOSE_EVENT(8001),
    PPS_TO_PASSBOOK_EVENT(9000),
    PB_TAG_UPDATE(SearchTransactionHistory.SEARCH_REQUEST_CODE),
    MT_OFFLINE_TRANSACTION_STATUS_EVENT(9002),
    PASSBOOK_OFFLINE_TRANSACTION_STATUS_UI_EVENT(9003),
    KYC_DATA_UPDATE(GU39Hcg.CAMERA_UNAVAILABLE_DO_NOT_DISTURB);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/eventflux/EventType$Companion;", "", "<init>", "()V", "", "value", "Lcom/paytm/eventflux/sdk/HicDZW;", "fromValue", "(I)Lcom/paytm/eventflux/sdk/HicDZW;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW fromValue(int value) {
            for (EventType eventType : EventType.values()) {
                if (eventType.getValue() == value) {
                    return eventType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    EventType(int i10) {
        this.value = i10;
    }

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    @Override // com.paytm.eventflux.sdk.HicDZW
    /* JADX INFO: renamed from: getId, reason: from getter */
    public int getValue() {
        return this.value;
    }

    public final int getValue() {
        return this.value;
    }
}
