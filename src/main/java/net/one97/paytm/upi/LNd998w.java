package net.one97.paytm.upi;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.eventflux.model.chat.ChatEnrichedData;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventEnrichData;
import net.one97.paytm.eventflux.model.chat.ChatPaymentStatus;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatPaymentStatus.values().length];
            try {
                iArr[ChatPaymentStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatPaymentStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatPaymentStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean bsO5Vo(ChatPaymentStatus chatPaymentStatus, boolean z10) {
        if (z10) {
            return false;
        }
        return chatPaymentStatus == null || !chatPaymentStatus.equals(ChatPaymentStatus.SUCCESS);
    }

    public static final int jAM6dcNA(ChatEnrichedData chatEnrichedData) {
        return chatEnrichedData.isCurrentUserSender() ? UpiGTMLoader.pv6OM().bYzRfh() : UpiGTMLoader.pv6OM().g6RGH0();
    }

    public static final String mTWLV(ChatEnrichedData chatEnrichedData, Context context) {
        int i10;
        ChatPaymentEventEnrichData paymentEventEnrichData = chatEnrichedData.getPaymentEventEnrichData();
        if (paymentEventEnrichData == null) {
            return null;
        }
        if (chatEnrichedData.isCurrentUserSender()) {
            ChatPaymentStatus paymentStatus = paymentEventEnrichData.getPaymentStatus();
            i10 = paymentStatus != null ? MY3jR.eszJ2B0a[paymentStatus.ordinal()] : -1;
            if (i10 == 1) {
                return context.getString(R.string.payment_widget_pending_payment_successful);
            }
            if (i10 == 2) {
                return context.getString(R.string.payment_widget_pending_payment_failed);
            }
            if (i10 != 3) {
                return null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = context.getString(R.string.payment_widget_pending_payment, UpiUtilsKT.eszJ2B0a.eTQUrp(paymentEventEnrichData.getAmount()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        ChatPaymentStatus paymentStatus2 = paymentEventEnrichData.getPaymentStatus();
        i10 = paymentStatus2 != null ? MY3jR.eszJ2B0a[paymentStatus2.ordinal()] : -1;
        if (i10 != 1) {
            if (i10 == 2) {
                return context.getString(R.string.payment_widget_subheading_attempt_to_pay_failed);
            }
            if (i10 != 3) {
                return null;
            }
            return context.getString(R.string.payment_widget_payment_initiated);
        }
        if (Intrinsics.areEqual(chatEnrichedData.getEventType().name(), "REFUND")) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = context.getString(R.string.payment_widget_title_refund_received, UpiUtilsKT.eszJ2B0a.myMyVU(chatEnrichedData.getEventCreationTimestamp()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        Date date = new Date(chatEnrichedData.getEventCreationTimestamp());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.mmm'Z'");
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String string3 = context.getString(R.string.payment_widget_subheading_money_received, p497q7.Lx1jI.akPTh9t(simpleDateFormat.format(date), "yyyy-MM-dd'T'HH:mm:ss.mmm'Z'", "dd MMM, hh:mm a", "dd MMM", context));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    public static final void n84TFkA9(Context context, String customMessage, String screenName, String flow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        MoneyTransferImplProvider moneyTransferImplProviderEszJ2B0a = MoneyTransferImplProvider.INSTANCE.eszJ2B0a();
        if (moneyTransferImplProviderEszJ2B0a != null) {
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(moneyTransferImplProviderEszJ2B0a, context, customMessage, screenName, flow, null, 16, null);
        }
    }

    public static final boolean oyaOvpOs(String str) {
        if (str != null) {
            return StringsKt.equals(str, "1", true);
        }
        return false;
    }

    public static final String q1ORKN(ChatPaymentStatus chatPaymentStatus, boolean z10) {
        String strKsKCnVS = UpiGTMLoader.pv6OM().ksKCnVS();
        Intrinsics.checkNotNull(strKsKCnVS);
        List listSplit$default = StringsKt.split$default((CharSequence) strKsKCnVS, new String[]{","}, false, 0, 6, (Object) null);
        int i10 = chatPaymentStatus == null ? -1 : MY3jR.eszJ2B0a[chatPaymentStatus.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return (i10 == 3 && listSplit$default.size() > 2) ? (String) listSplit$default.get(2) : "#00B8F5";
            }
            return listSplit$default.size() > 3 ? (String) listSplit$default.get(3) : "#00B8F5";
        }
        if (z10) {
            return listSplit$default.size() > 1 ? (String) listSplit$default.get(1) : "#00B8F5";
        }
        return !listSplit$default.isEmpty() ? (String) listSplit$default.get(0) : "#00B8F5";
    }

    public static final String qLLw0g(ChatEnrichedData chatEnrichedData, Context context) {
        ChatPaymentEventEnrichData paymentEventEnrichData = chatEnrichedData.getPaymentEventEnrichData();
        if (paymentEventEnrichData == null) {
            return null;
        }
        return context.getString(R.string.payment_widget_cta_label, UpiUtilsKT.eszJ2B0a.eTQUrp(paymentEventEnrichData.getAmount()));
    }

    public static final String rJCQt16(ChatPaymentStatus chatPaymentStatus, boolean z10, String str, Context context) {
        if (z10 || chatPaymentStatus == null || !chatPaymentStatus.equals(ChatPaymentStatus.SUCCESS)) {
            return str;
        }
        String string = context.getString(R.string.payment_widget_From, str);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final Integer rtsRj(ChatEnrichedData chatEnrichedData) {
        ChatPaymentStatus paymentStatus;
        ChatPaymentEventEnrichData paymentEventEnrichData = chatEnrichedData.getPaymentEventEnrichData();
        if (paymentEventEnrichData == null || (paymentStatus = paymentEventEnrichData.getPaymentStatus()) == null) {
            return null;
        }
        return Integer.valueOf(paymentStatus.getValue());
    }

    public static final String uTIfLNK0(ChatEnrichedData chatEnrichedData, String str) {
        String str2;
        String rrn;
        ChatPaymentEventEnrichData paymentEventEnrichData = chatEnrichedData.getPaymentEventEnrichData();
        if (paymentEventEnrichData == null || (rrn = paymentEventEnrichData.getRrn()) == null) {
            str2 = null;
        } else {
            str2 = "&rrn=" + rrn;
        }
        return str + str2;
    }

    public static final String uYRSwDm(ChatEnrichedData chatEnrichedData) {
        String deeplink = chatEnrichedData.getDeeplink();
        if (deeplink != null && deeplink.length() != 0) {
            String deeplink2 = chatEnrichedData.getDeeplink();
            return deeplink2 == null ? "" : deeplink2;
        }
        return UpiGTMLoader.pv6OM().hykDcAq() + chatEnrichedData.getChannelURL();
    }

    public static final String yxejkub(String str, boolean z10) {
        if (z10) {
            UpiUtilsKT.AAnYcst aAnYcstC1pvtY = UpiUtilsKT.eszJ2B0a.c1pvtY(str);
            if (aAnYcstC1pvtY != null) {
                return aAnYcstC1pvtY.aXYSYCVY();
            }
            return null;
        }
        UpiUtilsKT.AAnYcst aAnYcstC1pvtY2 = UpiUtilsKT.eszJ2B0a.c1pvtY(str);
        if (aAnYcstC1pvtY2 != null) {
            return aAnYcstC1pvtY2.eszJ2B0a();
        }
        return null;
    }
}
