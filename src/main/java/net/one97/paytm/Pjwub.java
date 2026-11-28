package net.one97.paytm;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Pjwub {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final Map aXYSYCVY = MapsKt.hashMapOf(TuplesKt.to(2L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(6L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(7L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(8L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(9L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(10L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(11L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(12L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(13L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(14L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(15L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(18L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(19L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(20L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(22L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(23L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(24L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(25L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(30L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(31L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(33L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(34L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(35L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(36L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(37L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(38L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(41L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(42L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(43L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(44L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(45L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(46L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(47L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(49L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(50L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(51L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(53L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(58L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(63L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(67L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(68L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(69L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(78L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(80L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(99L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(107L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(117L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(118L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(125L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(127L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(129L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(132L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(133L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(134L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(135L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(136L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(137L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(138L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(139L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(140L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(141L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(142L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(143L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(144L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(145L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(146L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(147L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(148L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(149L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(150L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(151L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(152L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(153L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(154L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(156L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(157L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(159L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(162L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(163L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(166L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(169L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(170L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(171L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(178L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(182L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(186L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(203L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(204L, p497q7.SFMiYa.ORDER_TYPE_SHOPPING), TuplesKt.to(16L, "wallet"), TuplesKt.to(187L, "recharge"), TuplesKt.to(4L, "recharge"), TuplesKt.to(17L, "recharge"), TuplesKt.to(56L, "recharge"), TuplesKt.to(71L, "recharge"), TuplesKt.to(76L, "recharge"), TuplesKt.to(84L, "billpayments"), TuplesKt.to(86L, "billpayments"), TuplesKt.to(90L, "billpayments"), TuplesKt.to(105L, "billpayments"), TuplesKt.to(155L, "billpayments"), TuplesKt.to(26L, "bus"), TuplesKt.to(60L, "hotels"), TuplesKt.to(64L, "flights"), TuplesKt.to(72L, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS), TuplesKt.to(126L, "bus"), TuplesKt.to(167L, p497q7.SFMiYa.FS_NAME_TRAVEL_PASS), TuplesKt.to(181L, "bus"), TuplesKt.to(40L, "entertainment"), TuplesKt.to(55L, "entertainment"), TuplesKt.to(73L, "entertainment"), TuplesKt.to(70L, "movies"), TuplesKt.to(74L, "ap"), TuplesKt.to(5L, "cards"), TuplesKt.to(85L, "cards"), TuplesKt.to(66L, "deals"), TuplesKt.to(82L, "goldDelivery"), TuplesKt.to(83L, "gold"), TuplesKt.to(91L, "gold"), TuplesKt.to(79L, p497q7.SFMiYa.URL_TYPE_INSURANCE), TuplesKt.to(172L, p497q7.SFMiYa.URL_TYPE_INSURANCE), TuplesKt.to(173L, p497q7.SFMiYa.URL_TYPE_INSURANCE), TuplesKt.to(174L, "inStore"), TuplesKt.to(120L, "inStore"), TuplesKt.to(180L, "inStore"), TuplesKt.to(191L, "inStore"), TuplesKt.to(190L, "inStore"), TuplesKt.to(194L, "inStore"), TuplesKt.to(131L, "paytmFirst"), TuplesKt.to(212L, "kyc"), TuplesKt.to(122L, "kyc"), TuplesKt.to(199L, "fastTag"), TuplesKt.to(87L, "cityBus"), TuplesKt.to(201L, "ncmc"));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(Context context, CJROrderSummary orderSummary) {
            String deeplink;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
            if (orderedCartList != null && !orderedCartList.isEmpty()) {
                long verticalId = orderSummary.getOrderedCartList().get(0).getProductDetail().getVerticalId();
                long id2 = orderSummary.getOrderedCartList().get(0).getId();
                String str = (String) Pjwub.aXYSYCVY.get(Long.valueOf(verticalId));
                if (str != null && str.length() != 0) {
                    JyjRhy jyjRhyEszJ2B0a = JyjRhy.Companion.eszJ2B0a(str);
                    if (jyjRhyEszJ2B0a == JyjRhy.SHOPPING) {
                        String id3 = orderSummary.getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                        deeplink = jyjRhyEszJ2B0a.getDeeplink(id3, String.valueOf(id2));
                    } else {
                        deeplink = null;
                    }
                    String str2 = deeplink;
                    if (str2 != null && str2.length() != 0) {
                        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, str2, null, null, 8, null);
                        return true;
                    }
                }
            }
            return false;
        }

        public MY3jR() {
        }
    }
}
