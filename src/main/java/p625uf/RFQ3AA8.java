package p625uf;

import Je.JQAVH;
import android.content.Context;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import p078cf.GU39Hcg;
import p291jf.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final Context aXYSYCVY;
    public final JQAVH eszJ2B0a;

    public static final void ivfTYNl(PaymentInstrumentItem paymentInstrumentItem, String str, String str2, RFQ3AA8 rfq3aa8) {
        paymentInstrumentItem.setErrorSubHeading(str);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("#%06x", Arrays.copyOf(new Object[]{Integer.valueOf(GU39Hcg.eszJ2B0a.uTIfLNK0(str2, rfq3aa8.aXYSYCVY) & 16777215)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        paymentInstrumentItem.setErrorSubHeadingColorCode(str3);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, jf.VVpVRy] */
    public static final Unit zDWsfFRp(RFQ3AA8 rfq3aa8, Ref.ObjectRef objectRef, List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        objectRef.element = new VVpVRy((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public final Pair aXYSYCVY(PaymentInstrumentItem paymentInstrumentItem, Context context) {
        Integer numValueOf;
        String ifsc;
        String strUYRSwDm = null;
        if (Intrinsics.areEqual(paymentInstrumentItem.getPaymentMode(), "UPI_LITE")) {
            numValueOf = Integer.valueOf(NUIvmoc.ic_upi_lite);
        } else if (Intrinsics.areEqual(paymentInstrumentItem.getPaymentType(), "BALANCE")) {
            numValueOf = Integer.valueOf(NUIvmoc.ic_mt_paytm_wallet);
        } else {
            numValueOf = Intrinsics.areEqual(paymentInstrumentItem.getPaymentType(), "MGV") ? Integer.valueOf(NUIvmoc.ic_gift_voucher) : null;
        }
        if (numValueOf == null) {
            String bankLogoUrl = paymentInstrumentItem.getBankLogoUrl();
            if (bankLogoUrl == null || StringsKt.isBlank(bankLogoUrl)) {
                String ifsc2 = paymentInstrumentItem.getIfsc();
                if (ifsc2 != null && !StringsKt.isBlank(ifsc2) && (ifsc = paymentInstrumentItem.getIfsc()) != null) {
                    strUYRSwDm = Gyx10a.uYRSwDm(context, ifsc);
                }
            } else {
                strUYRSwDm = paymentInstrumentItem.getBankLogoUrl();
            }
        }
        return TuplesKt.to(numValueOf, strUYRSwDm);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f1, code lost:
    
        if (r3 != null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f3, code lost:
    
        r22 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f6, code lost:
    
        r22 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f8, code lost:
    
        r18 = new p291jf.Bv3FS(r19, r1, true, r22, !net.one97.paytm.moneytransfer.base.helper.UhFXwfhx.pOWyalWZ.q1ORKN().eYV4OT());
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x020c, code lost:
    
        r18 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x020e, code lost:
    
        r1 = r35.getMetaDataJson();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0212, code lost:
    
        if (r1 == null) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0214, code lost:
    
        r3 = p604to.MY3jR.eszJ2B0a(r1, "expandedSubHeading", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x021a, code lost:
    
        if (r3 != null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x021c, code lost:
    
        r3 = r35.getExpandedSubHeading();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0220, code lost:
    
        if (r1 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0222, code lost:
    
        r1 = p604to.MY3jR.eszJ2B0a(r1, "expandedSubHeadingType", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0228, code lost:
    
        if (r1 != null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x022a, code lost:
    
        r1 = r35.getExpandedSubHeadingType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0235, code lost:
    
        if (kotlin.text.StringsKt.equals$default(r1, "SENDER_BANK_HEALTH_RED", false, 2, null) == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0237, code lost:
    
        r4 = r35.getRefreshBankHealthUIData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x023b, code lost:
    
        if (r4 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0241, code lost:
    
        if (r4.getShowShimmer() != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0243, code lost:
    
        ivfTYNl(r35, r3, r1, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x024a, code lost:
    
        if (r4.getShowTimer() != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0250, code lost:
    
        if (r4.getShowRefreshCTA() != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0256, code lost:
    
        if (r4.getShowShimmer() == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0259, code lost:
    
        r19 = new p291jf.U080F(p291jf.VI3TfJlk.REFRESH_STATUS, "", null, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r14.equals("BALANCE") == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0270, code lost:
    
        if (r4.getShowRefreshCTA() == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0272, code lost:
    
        r19 = new p291jf.U080F(p291jf.VI3TfJlk.REFRESH_STATUS, "", null, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0289, code lost:
    
        if (r4.getShowShimmer() == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x028b, code lost:
    
        r19 = new p291jf.U080F(p291jf.VI3TfJlk.SHIMMER, "", null, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x029e, code lost:
    
        r21 = p291jf.VI3TfJlk.COMBINATION_SUB_HEADER;
        r1 = r4.getTimerText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02a6, code lost:
    
        if (r1 != null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02a8, code lost:
    
        r22 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02ab, code lost:
    
        r22 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02ad, code lost:
    
        r20 = new p291jf.U080F(r21, r22, null, Ac.RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_INFO, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02b9, code lost:
    
        ivfTYNl(r35, r3, r1, r34);
        r20 = new p291jf.U080F(p291jf.VI3TfJlk.REFRESH_STATUS, "", null, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02cd, code lost:
    
        r19 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02d1, code lost:
    
        if (r3 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02d3, code lost:
    
        r19 = new p291jf.U080F(p291jf.VI3TfJlk.COMBINATION_SUB_HEADER, r3, null, r1, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02e6, code lost:
    
        r1 = r35.getBalanceData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02ea, code lost:
    
        if (r1 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02ec, code lost:
    
        r1 = r1.getTotalBalanceInString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02f0, code lost:
    
        if (r1 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02f6, code lost:
    
        if (kotlin.text.StringsKt.toFloatOrNull(r1) == null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02f9, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02fa, code lost:
    
        if (r1 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02fc, code lost:
    
        r4 = p291jf.VI3TfJlk.AVAILABLE_BALANCE;
        r5 = r35.getBalanceData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0304, code lost:
    
        if (r5 == null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0306, code lost:
    
        r5 = r5.getTotalBalancePrefix();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x030b, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x030c, code lost:
    
        r19 = new p291jf.U080F(r4, r1, r5, Ac.RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_INFO);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0319, code lost:
    
        if (r35.getLoadingBalance() == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r14.equals("UPI") == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x031b, code lost:
    
        r19 = new p291jf.U080F(p291jf.VI3TfJlk.LOADING, "", null, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0337, code lost:
    
        if (kotlin.text.StringsKt.equals$default(r35.getMpinSet(), "Y", false, 2, null) != false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0341, code lost:
    
        if (kotlin.text.StringsKt.equals$default(r35.getPaymentMode(), "UPI_LITE", false, 2, null) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x034e, code lost:
    
        if (kotlin.text.StringsKt.equals$default(r35.getPaymentMode(), "GIFTVOUCHER", false, 2, null) != false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0358, code lost:
    
        if (kotlin.text.StringsKt.equals$default(r35.getPaymentMode(), net.one97.paytm.nativesdk.Constants.SDKConstants.KEY_UPI_CIRCLE, false, 2, null) == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x035b, code lost:
    
        r19 = new p291jf.U080F(p291jf.VI3TfJlk.RESET_MPIN, r34.eszJ2B0a.eszJ2B0a(net.one97.paytm.moneytransfer.XR9Xco.upi_set_mpin, new java.lang.Object[0]), null, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0375, code lost:
    
        r19 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0378, code lost:
    
        r20 = new p291jf.U080F(p291jf.VI3TfJlk.CHECK_BALANCE, r34.eszJ2B0a.eszJ2B0a(net.one97.paytm.moneytransfer.XR9Xco.check_balance, new java.lang.Object[0]), null, null, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03ab, code lost:
    
        if (kotlin.collections.CollectionsKt.contains(kotlin.collections.SetsKt.setOf((java.lang.Object[]) new java.lang.String[]{"CREDIT", net.one97.paytm.nativesdk.Constants.SDKConstants.CURRENT, net.one97.paytm.nativesdk.Constants.SDKConstants.SAVINGS}), r35.getSubHeadingType2()) != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03ad, code lost:
    
        r20 = r35.getSubHeading2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03b4, code lost:
    
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03b6, code lost:
    
        if (r20 == null) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03bc, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r20) == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03bf, code lost:
    
        r5 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        r8 = java.lang.String.format("#%06x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(p078cf.GU39Hcg.eszJ2B0a.uYRSwDm(r35.getSubHeadingType2(), r34.aXYSYCVY) & 16777215)}, r16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "format(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03ea, code lost:
    
        r21 = r8;
        r5 = new kotlin.jvm.internal.Ref.ObjectRef();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0403, code lost:
    
        if (kotlin.collections.CollectionsKt.contains(kotlin.collections.SetsKt.setOf((java.lang.Object[]) new java.lang.String[]{"CREDIT", net.one97.paytm.nativesdk.Constants.SDKConstants.CURRENT, net.one97.paytm.nativesdk.Constants.SDKConstants.SAVINGS}), r35.getSubHeadingType2()) == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0405, code lost:
    
        net.one97.paytm.pluginupi.common.utils.UpiUtilsKT.eszJ2B0a.aB0u11(new java.lang.Object[]{r35.getSubHeading2(), r35.getSubHeadingType2()}, new p625uf.AAnYcst(r34, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x041b, code lost:
    
        r1 = r35.getHeading();
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x041f, code lost:
    
        if (r1 != null) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0421, code lost:
    
        r3 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0423, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r14.equals("MGV") == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0473, code lost:
    
        return new p291jf.HicDZW(r3, r35.getBankLogoUrl(), (java.lang.Integer) aXYSYCVY(r35, r34.aXYSYCVY).getFirst(), (java.lang.String) aXYSYCVY(r35, r34.aXYSYCVY).getSecond(), r35.getIfsc(), r19, r35.getErrorSubHeading(), r35.getErrorSubHeadingColorCode(), r18, r17, r15, r14, r35.getPaymentMode(), r11, r36.eLbhX59K(), r35.getPaymentItemIdentifier(), null, r20, r21, (p291jf.VVpVRy) r5.element, 65536, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x04ba, code lost:
    
        if (r14.equals("UPI_NEW_INSTRUMENT_ADDITION") == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x04bd, code lost:
    
        r1 = r35.getHeading();
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04c1, code lost:
    
        if (r1 != null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x04c3, code lost:
    
        r3 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04c5, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04c6, code lost:
    
        r4 = r35.getBankLogoUrl();
        r9 = r35.getCollapsedSubHeading();
        r16 = p291jf.VI3TfJlk.COMBINATION_SUB_HEADER;
        r5 = r35.getSourceCta();
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04d7, code lost:
    
        if (r5 == null) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04d9, code lost:
    
        r5 = r5.getText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x04dd, code lost:
    
        if (r5 != null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04e0, code lost:
    
        r17 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r11 = new p291jf.SFMiYa(false, false, false, false);
        r1 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x04e3, code lost:
    
        r17 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0519, code lost:
    
        return new p291jf.HicDZW(r3, r4, null, null, null, new p291jf.U080F(r16, r17, null, null, 4, null), r9, null, null, null, null, r14, r35.getPaymentMode(), null, r36.eLbhX59K(), r35.getPaymentItemIdentifier(), r35.getStyle(), null, null, null, 917516, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r1 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r1.getType().equals("EDU_INFO") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        r17 = null;
        r16 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        r5 = r35.getPaymentMode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r5 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (kotlin.text.StringsKt.equals(r5, net.one97.paytm.nativesdk.Constants.SDKConstants.KEY_UPI_CIRCLE, true) != true) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r5 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
    
        r16 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r36.eLbhX59K() != p291jf.JQAVH.DISABLED) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008d, code lost:
    
        r16 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        if (r5 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        if (r36.eLbhX59K() != p291jf.JQAVH.ENABLED) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        r17 = new p291jf.GU39Hcg("  " + kotlin.text.StringsKt.trimStart((java.lang.CharSequence) r1.getDisplayMessage()).toString(), r1.getMsgId(), null, r1.getLogoUrl(), java.lang.Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.edu_bg_upi_circle));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cc, code lost:
    
        r17 = new p291jf.GU39Hcg(r1.getDisplayMessage(), r1.getMsgId(), java.lang.Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.mt_bulb), r1.getLogoUrl(), java.lang.Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.edu_bg));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00eb, code lost:
    
        if (r17 != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ee, code lost:
    
        r16 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f8, code lost:
    
        if (kotlin.text.StringsKt.equals$default(r35.getPaymentMode(), "UPI_LITE", false, 2, null) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fa, code lost:
    
        if (r39 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fc, code lost:
    
        r18 = r34.eszJ2B0a.eszJ2B0a(net.one97.paytm.moneytransfer.XR9Xco.mt_upi_lite_pin_free, new java.lang.Object[0]);
        r1 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
    
        if (r1 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010c, code lost:
    
        r19 = r1.getMsgId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0113, code lost:
    
        r19 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0115, code lost:
    
        r1 = net.one97.paytm.moneytransfer.NUIvmoc.thunder_upi_lite;
        r5 = net.one97.paytm.moneytransfer.NUIvmoc.edu_bg;
        r6 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011d, code lost:
    
        if (r6 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011f, code lost:
    
        r21 = r6.getLogoUrl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0126, code lost:
    
        r21 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0128, code lost:
    
        r17 = new p291jf.GU39Hcg(r18, r19, java.lang.Integer.valueOf(r1), r21, java.lang.Integer.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0136, code lost:
    
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0138, code lost:
    
        r1 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013c, code lost:
    
        if (r1 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0146, code lost:
    
        if (r1.getType().equals("EDU_INFO") != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0148, code lost:
    
        r3 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014e, code lost:
    
        if (r3 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0150, code lost:
    
        r3 = r3.getHeading();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0155, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0156, code lost:
    
        r5 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x015a, code lost:
    
        if (r5 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x015c, code lost:
    
        r5 = r5.getDisplayMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0161, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0162, code lost:
    
        r6 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0166, code lost:
    
        if (r6 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0168, code lost:
    
        r6 = r6.getCtaText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016d, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016e, code lost:
    
        r15 = r35.getSenderDisplayInformation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0172, code lost:
    
        if (r15 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0174, code lost:
    
        r15 = r15.getCta();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0179, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017a, code lost:
    
        r1 = new p291jf.Lx1jI(r3, r5, r6, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017e, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017f, code lost:
    
        if (r1 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0182, code lost:
    
        r15 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0184, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0185, code lost:
    
        r1 = r36.aXYSYCVY();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0189, code lost:
    
        if (r1 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x018b, code lost:
    
        r19 = (java.lang.String) r1.getSecond();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0193, code lost:
    
        if (r19 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0195, code lost:
    
        r1 = (net.one97.paytm.pluginupi.common.model.transaction.Gyx10a) r36.aXYSYCVY().getFirst();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x019f, code lost:
    
        if (r1 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a3, code lost:
    
        if (r1 != net.one97.paytm.pluginupi.common.model.transaction.Gyx10a.INELIGIBLE) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a5, code lost:
    
        if (r38 == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a7, code lost:
    
        r3 = (java.lang.String) r36.aXYSYCVY().getThird();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b3, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b5, code lost:
    
        r22 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b8, code lost:
    
        r22 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ba, code lost:
    
        r18 = new p291jf.Bv3FS(r19, r1, true, r22, false, 16, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c8, code lost:
    
        if (r37 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ca, code lost:
    
        r37.aB0u11(r35, r19, r1.getStatusLabel(false), (java.lang.String) r36.aXYSYCVY().getThird(), false);
        r1 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e5, code lost:
    
        r3 = (java.lang.String) r36.aXYSYCVY().getThird();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        if (r14.equals("UPI_ONBOARDING") == false) goto L199;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p291jf.HicDZW eLbhX59K(net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem r35, p291jf.RFQ3AA8 r36, p138ef.LNd998w r37, boolean r38, boolean r39) {
        /*
            Method dump skipped, instruction units count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p625uf.RFQ3AA8.eLbhX59K(net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem, jf.RFQ3AA8, ef.LNd998w, boolean, boolean):jf.HicDZW");
    }

    public RFQ3AA8(JQAVH resourceProvider, Context context) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(context, tqdchUKWAvwgVj.cWF);
        this.eszJ2B0a = resourceProvider;
        this.aXYSYCVY = context;
    }
}
