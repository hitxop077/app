package net.one97.paytm.postpaymentsdk.util.constants;

import Ac.RFQ3AA8;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\bA\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\"\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0099\u0001\u001a\u00020\u00052\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00050r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00050r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020QX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u009d\u0001"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/util/constants/PostPaymentConstants;", "", "<init>", "()V", "PPS_DATA_MODEL", "", "PPS_FRAGMENT_TAG", "KEY_TOKEN_OVERLAY_HINT", "KEY_CONVIENCE_FEE_HINT", "KEY_PROFILE_BG_COLOR", "KEY_PROFILE_TEXT_COLOR", "KEY_HAS_SOUND_PLAYED", "KEY_HAS_FULL_SUCCESS_ANIM_PLAYED", "KEY_UI_MODEL_DATA", "PRIMARY_CARD_VIEWTYPE", "", "PRIMARY_CARD_TYPE", "SECONDARY_CARD_VIEWTYPE", "SECONDARY_CARD_TYPE", "UPI_LOGO_VIEWTYPE", "UPI_LOGO_TYPE", "EMPTY_VIEWTYPE", "EMPTY_LOGO_TYPE", "BOTTOM_LOGO_VIEWTYPE", "BOTTOM_LOGO_TYPE", "MINIMILISTIC_PRIMARY_CARD_VIEWTYPE", "MINIMILISTIC_PRIMARY_CARD_TYPE", "SF_CUSTOM_TYPE", "PRIMARY_CARD_MANDATE", "PRIMARY_CARD_MANDATE_TYPE", "PRIMARY_CARD_VIEWTYPE_V2", "PRIMARY_CARD_VIEWTYPE_REVAMP", "PRIMARY_CARD_V2_TYPE", "PRIMARY_CARD_REVAMP_TYPE", "CASHBACK_CARD_VIEW_TYPE", "CASHBACK_CARD_TYPE", "SF_CUSTOM_PROPERTIES_TYPE", "SF_ADS_BANNER_TYPE", "SF_PROMO_BANNER_TYPE", "SF_PROMO_BANNER_VIEWTYPE", "CHECK_BALANCE_CTA_ACTION", "REENTER_PIN_CTA_ACTION", "SET_MPIN_CTA_ACTION", "RESET_MPIN_CTA_ACTION", "ADD_ACCOUNT_CTA_ACTION", "RETRY_CTA_ACTION", "PAY_FROM_OTHER_ACCOUNT_CTA_ACTION", "REPEAT_PAYMENT_CTA_ACTION", "SHARE_RECEIPT_CTA_ACTION", "DONE_CTA_ACTION", "RETRY_TXN_STATUS_API_CTA_ACTION", "RETRY_COMMON_PAY_API_CTA_ACTION", "VERTICAL_PPS", "PPS_REFID_COPYTEXT_KEY", "TIME_FORMAT_DD_MMM_YYYY_HH_MM_AA", "TIME_FORMAT_DD_MMM_HH_MM_AA", "TIME_FORMAT_HH_MM_AA_DD_MMM_YYYY", "BLANK", "ONE_SPACE", "MT_V4_POST_TRANSACTION_SCREEN_NAME_SUFFIX", "KEY_TXNSTATUS", "KEY_CTASIZE", "KEY_TIMELINES", PostPaymentConstants.SPLIT_BILL, "POLLING_TIME", "PPS_TAG", "MANDATE_TYPE_LITE", "MANDATE_TYPE_RM", "PAYMENT_MODE_UPI_LITE_TOPUP", "MANDATE_SUBTYPE_CREATE", "MANDATE_SUBTYPE_LITE_CREATE", "CONTENT_TYPE", "APPLICATION_JSON", "ACCEPT", "ACCEPT_ENCODING", "TEXT_PLAIN", "CONTENT_ENCODING", "GZIP", "WHATS_APP_PACKAGE_NAME", "INTENT_TYPE_PNG", "TIMER_INTERVAL", "", "TXN_PROCESS_TIME", "ANIMATION_DEFAULT_DURATION", "ROCKET_ANIMATION_DURATION", "ROCKET_ANIMATION_DELAY", "ROCKET_ANIMATION_MAX_TIME", "CACHBACK_STRIP_TRANSLATION_Y", "ROCKET_ANIMATION_TRANSLATION_Y", "SHARE_SUBJECT", RFQ3AA8.GTM_KEY_TITLE, "SHARE_TITLE", "MORE_ACTION", "INTENT_ACTION_MAIN", "SHARE", "NA", "WHATS_APP_POSTFIX", "WHATS_APP_PREFIX", "JID", PostPaymentConstants.IS_UPI_LITE_EXP_ENABLE, "ACTION_MENU_CLOSE_CTA_TAG", "ACTION_MENU_VIEW_DETIALS_CTA_TAG", "ACTION_MENU_HELP_CTA_TAG", "ACTION_MENU_HELP_CTA_TAG_SF", "ACTION_MENU_CHANGE_TAG", "RIVE_STATE_MACHINE", "RIVE_ANIMATION_STATE", "RIVE_ANIM_FINAL_STATE", "SF_CACHE_KEY_IS_P2P", "SF_CACHE_KEY_IS_P2M", "SF_PPS_MENU_FRAGMENT_TAG", "SF_MENU_CANCEL_TAG", "SF_THREE_DOT_MENU_OPTION_PREFIX", "POST_TXN_CTA_ACTIONS", "", "INVALID_POST_TXN_CTAS_WHEN_EXISTING_TXN_ID", "CIRCULAR_ROUNDED_PERCENT", "ROUNDED_PERCENT", "DOT_PROGRESS_ANIM_TIME", "BOTTOM_SHEET_ROUNDED_CORNER_PERCENT", "LITE_PROCESSING_ANIMATION_DELAY", "LITE_PROCESSING_TO_SUCCESS_MOVE_ANIMATION_DURATION", "LITE_PROCESSING_MESSAGES_DURATION", "LITE_PC_SPARK_ANIM_REPEAT_COUNT", "PPS_BASE_SCREEN_NAME", "PPS_CATEGORY", "PPS_SCREEN_NAME", "PPS_WP_SHARE", "PAYMENT_SUCCESS_GOLD_TIME_FORMAT", "CST_ORDER_DATE_TIME_FORMAT", "VERTICAL_UPI", PostPaymentConstants.OFFLINE_PAYMENTS, "PPS_SOURCE_POSITION", "FETCHED_BALANCE_VIEW_TAG", "HAWK_PPS_SCREEN", "HAWK_PPS_FLOW_FRAGMENT", "HAWK_PPS_FLOW_ADD_LITE_MONEY", "HAWK_PPS_FLOW_PRIMARY_CARD", "HAWK_PPS_FLOW_SECONDARY_CARD", "HAWK_PPS_FLOW_BOTTOM_SHEET", "HAWK_PPS_FLOW_ACTION_MENU_BS", "HAWK_PPS_FLOW_PUSH_NOTIFICATION_ALERT_BS", "HAWK_PPS_FLOW_MINI_PRIMARY_CARD", "HAWK_PPS_FLOW_MANDATE_PRIMARY_CARD", "HAWK_PPS_FLOW_BLANK_SCREEN", "HAWK_PPS_FLOW_RIVE_TICK_V1", "HAWK_PPS_FLOW_UI_UPDATE", "EVENT_LABEL2_SEARCH_TERM", "EVENT_NAME", "CLASSIC_TIER", "PRO_TIER", "PROMAX_TIER", "CONVERSION_RATE", "getVerticalName", "source", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "KEY_STICKY_HEADER_SHOWING", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostPaymentConstants {
    public static final String ACCEPT = "Accept";
    public static final String ACCEPT_ENCODING = "Accept-Encoding";
    public static final String ACTION_MENU_CHANGE_TAG = "change_tag";
    public static final String ACTION_MENU_CLOSE_CTA_TAG = "action_close";
    public static final String ACTION_MENU_HELP_CTA_TAG = "view_report_issue";
    public static final String ACTION_MENU_HELP_CTA_TAG_SF = "report_an_issue";
    public static final String ACTION_MENU_VIEW_DETIALS_CTA_TAG = "view_payment_details";
    private static final String ADD_ACCOUNT_CTA_ACTION = "ADD_OTHER_ACCOUNT";
    public static final long ANIMATION_DEFAULT_DURATION = 700;
    public static final String APPLICATION_JSON = "application/json";
    public static final String BLANK = "";
    public static final String BOTTOM_LOGO_TYPE = "bottom-logos-view";
    public static final int BOTTOM_LOGO_VIEWTYPE = 100155;
    public static final int BOTTOM_SHEET_ROUNDED_CORNER_PERCENT = 5;
    public static final int CACHBACK_STRIP_TRANSLATION_Y = 50;
    public static final String CASHBACK_CARD_TYPE = "cashback-card";
    public static final int CASHBACK_CARD_VIEW_TYPE = 100159;
    public static final String CHECK_BALANCE_CTA_ACTION = "CHECK_BALANCE";
    public static final int CIRCULAR_ROUNDED_PERCENT = 50;
    public static final String CLASSIC_TIER = "CLASSIC_TIER";
    public static final String CONTENT_ENCODING = "content-encoding";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CONVERSION_RATE = "Conversion Rate";
    public static final String CST_ORDER_DATE_TIME_FORMAT = "dd MMM, hh:mm a";
    private static final String DONE_CTA_ACTION = "DONE";
    public static final long DOT_PROGRESS_ANIM_TIME = 400;
    public static final String EMPTY_LOGO_TYPE = "custom-empty-card";
    public static final int EMPTY_VIEWTYPE = 100154;
    public static final String EVENT_LABEL2_SEARCH_TERM = "event_label2_search_term";
    public static final String EVENT_NAME = "eventname";
    public static final String FETCHED_BALANCE_VIEW_TAG = "FETCHED_BALANCE_VIEW";
    public static final String GZIP = "gzip";
    public static final String HAWK_PPS_FLOW_ACTION_MENU_BS = "ThreeDotActionMenu";
    public static final String HAWK_PPS_FLOW_ADD_LITE_MONEY = "AddLiteMoney";
    public static final String HAWK_PPS_FLOW_BLANK_SCREEN = "pps_blank_screen";
    public static final String HAWK_PPS_FLOW_BOTTOM_SHEET = "BottomSheet";
    public static final String HAWK_PPS_FLOW_FRAGMENT = "PostFragment";
    public static final String HAWK_PPS_FLOW_MANDATE_PRIMARY_CARD = "MandatePrimaryCard";
    public static final String HAWK_PPS_FLOW_MINI_PRIMARY_CARD = "MinimalisticPrimaryCardView";
    public static final String HAWK_PPS_FLOW_PRIMARY_CARD = "PrimaryCard";
    public static final String HAWK_PPS_FLOW_PUSH_NOTIFICATION_ALERT_BS = "PushNotificationAlertBS";
    public static final String HAWK_PPS_FLOW_RIVE_TICK_V1 = "pps_rive_tick_v1";
    public static final String HAWK_PPS_FLOW_SECONDARY_CARD = "SecondaryCard";
    public static final String HAWK_PPS_FLOW_UI_UPDATE = "mt_pps_ui_update";
    public static final String HAWK_PPS_SCREEN = "PPS";
    public static final String INTENT_ACTION_MAIN = "android.intent.action.MAIN";
    public static final String INTENT_TYPE_PNG = "image/png";
    public static final String IS_UPI_LITE_EXP_ENABLE = "IS_UPI_LITE_EXP_ENABLE";
    public static final String JID = "jid";
    public static final String KEY_CONVIENCE_FEE_HINT = "convenience_fee_hint";
    public static final String KEY_CTASIZE = "CTASIZE";
    public static final String KEY_HAS_FULL_SUCCESS_ANIM_PLAYED = "has_full_success_anim_played";
    public static final String KEY_HAS_SOUND_PLAYED = "has_sound_played";
    public static final String KEY_PROFILE_BG_COLOR = "profile_bg_color";
    public static final String KEY_PROFILE_TEXT_COLOR = "profile_text_color";
    public static final String KEY_STICKY_HEADER_SHOWING = "key_sticky_header_showing";
    public static final String KEY_TIMELINES = "TIMELINES_INFO";
    public static final String KEY_TOKEN_OVERLAY_HINT = "token_overlay_hint";
    public static final String KEY_TXNSTATUS = "TXNSTATUS";
    public static final String KEY_UI_MODEL_DATA = "ui_model_data";
    public static final int LITE_PC_SPARK_ANIM_REPEAT_COUNT = 50;
    public static final long LITE_PROCESSING_ANIMATION_DELAY = 200;
    public static final long LITE_PROCESSING_MESSAGES_DURATION = 400;
    public static final long LITE_PROCESSING_TO_SUCCESS_MOVE_ANIMATION_DURATION = 500;
    public static final String MANDATE_SUBTYPE_CREATE = "CREATE";
    public static final String MANDATE_SUBTYPE_LITE_CREATE = "LITECREATE";
    public static final String MANDATE_TYPE_LITE = "LITE";
    public static final String MANDATE_TYPE_RM = "RECURRING";
    public static final String MINIMILISTIC_PRIMARY_CARD_TYPE = "custom-fail-primary-card";
    public static final int MINIMILISTIC_PRIMARY_CARD_VIEWTYPE = 100156;
    public static final String MORE_ACTION = "MORE";
    public static final String MT_V4_POST_TRANSACTION_SCREEN_NAME_SUFFIX = "post-transaction";
    public static final String NA = "NA";
    public static final String OFFLINE_PAYMENTS = "OFFLINE_PAYMENTS";
    public static final String ONE_SPACE = " ";
    public static final String PAYMENT_MODE_UPI_LITE_TOPUP = "UPI_LITE_TOPUP";
    public static final String PAYMENT_SUCCESS_GOLD_TIME_FORMAT = "dd MMM yyyy , hh:mm aa";
    private static final String PAY_FROM_OTHER_ACCOUNT_CTA_ACTION = "PAY_FROM_OTHER_ACCOUNT";
    public static final int POLLING_TIME = 45;
    private static final String PPS_BASE_SCREEN_NAME = "/mt_p2p_";
    public static final String PPS_CATEGORY = "mt_p2p_new_v99";
    public static final String PPS_DATA_MODEL = "post_txn_uimodel";
    public static final String PPS_FRAGMENT_TAG = "fragment_post_txn";
    public static final String PPS_REFID_COPYTEXT_KEY = "ref_id";
    public static final String PPS_SCREEN_NAME = "/mt_p2p_post-transaction";
    public static final String PPS_SOURCE_POSITION = "Post txn";
    public static final String PPS_TAG = "POSTPAYMENTSDK";
    public static final String PPS_WP_SHARE = "WhatsappShare";
    public static final int PRIMARY_CARD_MANDATE = 100157;
    public static final String PRIMARY_CARD_MANDATE_TYPE = "mandate-primary-card";
    public static final String PRIMARY_CARD_REVAMP_TYPE = "custom-primary-card_revamp";
    public static final String PRIMARY_CARD_TYPE = "custom-primary-card";
    public static final String PRIMARY_CARD_V2_TYPE = "custom-primary-card_v2";
    public static final int PRIMARY_CARD_VIEWTYPE = 100151;
    public static final int PRIMARY_CARD_VIEWTYPE_REVAMP = 100160;
    public static final int PRIMARY_CARD_VIEWTYPE_V2 = 100158;
    public static final String PROMAX_TIER = "PROMAX_TIER";
    public static final String PRO_TIER = "PRO_TIER";
    private static final String REENTER_PIN_CTA_ACTION = "REENTER_PIN";
    private static final String REPEAT_PAYMENT_CTA_ACTION = "REPEAT_PAYMENT";
    private static final String RESET_MPIN_CTA_ACTION = "RESET_MPIN";
    private static final String RETRY_CTA_ACTION = "RETRY";
    public static final String RIVE_ANIMATION_STATE = "Payment done";
    public static final String RIVE_ANIM_FINAL_STATE = "Animation Completed";
    public static final String RIVE_STATE_MACHINE = "Processing";
    public static final long ROCKET_ANIMATION_DELAY = 4000;
    public static final long ROCKET_ANIMATION_DURATION = 2000;
    public static final int ROCKET_ANIMATION_MAX_TIME = 5000;
    public static final int ROCKET_ANIMATION_TRANSLATION_Y = 100;
    public static final int ROUNDED_PERCENT = 15;
    public static final String SECONDARY_CARD_TYPE = "custom-secondary-card";
    public static final int SECONDARY_CARD_VIEWTYPE = 100152;
    private static final String SET_MPIN_CTA_ACTION = "SET_MPIN";
    public static final String SF_ADS_BANNER_TYPE = "banner-curtain";
    public static final String SF_CACHE_KEY_IS_P2M = "isP2M";
    public static final String SF_CACHE_KEY_IS_P2P = "isP2P";
    public static final String SF_CUSTOM_PROPERTIES_TYPE = "custom_type";
    public static final String SF_CUSTOM_TYPE = "custom";
    public static final String SF_MENU_CANCEL_TAG = "cancel_button_tag";
    public static final String SF_PPS_MENU_FRAGMENT_TAG = "sf_pps_menu_fragment";
    public static final String SF_PROMO_BANNER_TYPE = "pps-sf-banner";
    public static final int SF_PROMO_BANNER_VIEWTYPE = 100161;
    public static final String SF_THREE_DOT_MENU_OPTION_PREFIX = "3_dot_menu_SF_option_";
    public static final String SHARE = "SHARE";
    public static final String SHARE_RECEIPT_CTA_ACTION = "SHARE_RECEIPT";
    public static final String SHARE_SUBJECT = "#PaytmKaro";
    public static final String SHARE_TITLE = "Share Transaction";
    public static final String TEXT_PLAIN = "text/plain";
    public static final long TIMER_INTERVAL = 1000;
    public static final String TIME_FORMAT_DD_MMM_HH_MM_AA = "dd MMM, hh:mm aa";
    public static final String TIME_FORMAT_DD_MMM_YYYY_HH_MM_AA = "dd MMM yyyy , hh:mm aa";
    public static final String TIME_FORMAT_HH_MM_AA_DD_MMM_YYYY = "hh:mm aa, dd MMM YYYY";
    public static final String TITLE = "Title";
    public static final long TXN_PROCESS_TIME = 2000;
    public static final String UPI_LOGO_TYPE = "custom-upi-card";
    public static final int UPI_LOGO_VIEWTYPE = 100153;
    public static final String VERTICAL_PPS = "PostPayment";
    public static final String VERTICAL_UPI = "TPAP_MONEYTRANSFER";
    public static final String WHATS_APP_PACKAGE_NAME = "com.whatsapp";
    public static final String WHATS_APP_POSTFIX = "@s.whatsapp.net";
    public static final String WHATS_APP_PREFIX = "91";
    public static final PostPaymentConstants INSTANCE = new PostPaymentConstants();
    private static final String RETRY_TXN_STATUS_API_CTA_ACTION = "RETRY_TXN_STATUS_API";
    private static final String RETRY_COMMON_PAY_API_CTA_ACTION = "RETRY_COMMON_PAY_API";
    private static final String SPLIT_BILL = "SPLIT_BILL";
    public static final Set<String> POST_TXN_CTA_ACTIONS = SetsKt.setOf((Object[]) new String[]{"CHECK_BALANCE", "REENTER_PIN", "SET_MPIN", "RESET_MPIN", "ADD_OTHER_ACCOUNT", "RETRY", "PAY_FROM_OTHER_ACCOUNT", RETRY_TXN_STATUS_API_CTA_ACTION, RETRY_COMMON_PAY_API_CTA_ACTION, "REPEAT_PAYMENT", "SHARE_RECEIPT", "DONE", SPLIT_BILL});
    public static final Set<String> INVALID_POST_TXN_CTAS_WHEN_EXISTING_TXN_ID = SetsKt.setOf((Object[]) new String[]{"REENTER_PIN", "RETRY", "PAY_FROM_OTHER_ACCOUNT", RETRY_TXN_STATUS_API_CTA_ACTION, RETRY_COMMON_PAY_API_CTA_ACTION, "REPEAT_PAYMENT"});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PostPaymentSourceVertical.values().length];
            try {
                iArr[PostPaymentSourceVertical.P2M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PostPaymentSourceVertical.P2P.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    private PostPaymentConstants() {
    }

    public final String getVerticalName(PostPaymentSourceVertical source) {
        int i10 = source == null ? -1 : MY3jR.eszJ2B0a[source.ordinal()];
        if (i10 == 1) {
            String str = CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS.value;
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (i10 != 2) {
            String str2 = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value;
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        String str3 = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value;
        Intrinsics.checkNotNull(str3);
        return str3;
    }
}
