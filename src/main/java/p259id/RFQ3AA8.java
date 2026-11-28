package p259id;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.DarkModeEventModel;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.eventflux.model.H5ToDiscoveryModel;
import net.one97.paytm.eventflux.model.KYCDataUpdateModel;
import net.one97.paytm.eventflux.model.OBEventModel;
import net.one97.paytm.eventflux.model.PhoenixContainerEventModel;
import net.one97.paytm.eventflux.model.PhoenixEventModel;
import net.one97.paytm.eventflux.model.RefreshSuggestionModel;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.ScratchCardJsonFluxModel;
import net.one97.paytm.eventflux.model.UpdateCashbackSummaryEventModel;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventModel;
import net.one97.paytm.eventflux.model.passbook.PassbookTagUpdate;
import net.one97.paytm.eventflux.model.permission.PermissionEvent;
import p289jd.GU39Hcg;
import p289jd.JQAVH;
import p289jd.LNd998w;
import p289jd.N1vNRFSd;
import p289jd.W7Cnq5;
import p320kd.AAnYcst;
import p320kd.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static final Map eszJ2B0a = MapsKt.mapOf(TuplesKt.to(EventType.UPDATE_CASHBACK_SUMMARY_EVENT, UpdateCashbackSummaryEventModel.class), TuplesKt.to(EventType.STOREFRONT_EVENT, SFEventModel.class), TuplesKt.to(EventType.KYC_ONBOARDING, W7Cnq5.class), TuplesKt.to(EventType.UPI_ONBOARDING, OBEventModel.class), TuplesKt.to(EventType.EVENT_PHOENIX, PhoenixEventModel.class), TuplesKt.to(EventType.OAUTH_USER_LOGGED_IN, GU39Hcg.class), TuplesKt.to(EventType.OAUTH_DEVICE_BINDING_SUCCESS, GU39Hcg.class), TuplesKt.to(EventType.OAUTH_SILENT_DEVICE_BINDING, GU39Hcg.class), TuplesKt.to(EventType.EVENT_POSTPAID_ONBOARDING, JQAVH.class), TuplesKt.to(EventType.CHAT_EVENT, ChatEventModel.class), TuplesKt.to(EventType.HOME_EVENT, N1vNRFSd.class), TuplesKt.to(EventType.CHAT_PPS_EVENT, ChatPaymentEventModel.class), TuplesKt.to(EventType.NATIVE_SHARE, p289jd.RFQ3AA8.class), TuplesKt.to(EventType.H5_TO_ONBOARDING_JSON, PhoenixEventModel.class), TuplesKt.to(EventType.H5_TO_ONBOARDING_FOR_MAPPER, H5MapperUpiEventModel.class), TuplesKt.to(EventType.PERMISSIONS_STATE_CHANGE, PermissionEvent.class), TuplesKt.to(EventType.HAWKEYE_UPLOADS, p289jd.RFQ3AA8.class), TuplesKt.to(EventType.SMS_CONSENT_DISMISS, AAnYcst.class), TuplesKt.to(EventType.SMS_FRAUD_SCAN_COMPLETE, MY3jR.class), TuplesKt.to(EventType.UPI_PROFILE_CHANGE_EVENT, UpiProfileEventFluxModel.class), TuplesKt.to(EventType.CASHBACK, p289jd.MY3jR.class), TuplesKt.to(EventType.SFEXTENSION_EVENT, SFEventModel.class), TuplesKt.to(EventType.H5_TO_CASHBACK_CARDS, ScratchCardJsonFluxModel.class), TuplesKt.to(EventType.KYC_DATA_UPDATE, KYCDataUpdateModel.class), TuplesKt.to(EventType.MANDATE_INTENT_EVENT, PhoenixEventModel.class), TuplesKt.to(EventType.PB_TAG_UPDATE, PassbookTagUpdate.class), TuplesKt.to(EventType.H5_TO_NATIVE_FLOW, LNd998w.class), TuplesKt.to(EventType.H5_TO_DISCOVERY, H5ToDiscoveryModel.class), TuplesKt.to(EventType.PHOENIX_LANDING_PAGE_LOADED, PhoenixContainerEventModel.class), TuplesKt.to(EventType.PHOENIX_ERROR_SCREEN_SHOWN, PhoenixContainerEventModel.class), TuplesKt.to(EventType.SUGGESTION_REFRESH, RefreshSuggestionModel.class), TuplesKt.to(EventType.DARK_MODE_TOGGLE, DarkModeEventModel.class));

    public static final Map eszJ2B0a() {
        return eszJ2B0a;
    }
}
