package Ef;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.postpayment.viewmodel.MTPPSAnalyticsViewModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.CTAModelPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.CTATitleDetail;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.model.transaction.ExtendedInfo;
import net.one97.paytm.pluginupi.common.model.transaction.PassbookTimeline;
import net.one97.paytm.pluginupi.common.model.transaction.RNKsLmd;
import net.one97.paytm.pluginupi.common.model.transaction.TitleExtendedInfo;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInternationalTxnReqDetails;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.ConvenienceFeeDetails;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.model.MetaInfo;
import net.one97.paytm.postpaymentsdk.model.PairDetails;
import net.one97.paytm.postpaymentsdk.model.PostPaymentAnalyticsDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateItemList;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.StoreFrontEventsMeta;
import net.one97.paytm.postpaymentsdk.model.Timeline;
import net.one97.paytm.postpaymentsdk.model.TitleDetail;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTAType;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.postpaymentsdk.model.p002enum.TimeLineNodeStatus;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class XbU7b {
    public static String aNB31q;
    public static boolean aXYSYCVY;
    public static boolean bsO5Vo;
    public static String c1pvtY;
    public static String ceTXybVl;
    public static String d3penA;
    public static String dUI84;
    public static String eImdmIyv;
    public static InternationalTxnDetails eTQUrp;
    public static String egsKh;
    public static ArrayList f4bPf;
    public static String fk0tr;
    public static String ivfTYNl;
    public static CTA jAM6dcNA;
    public static String jdF33N;
    public static StoreFrontEventsMeta mK94T;
    public static String myMyVU;
    public static String n84TFkA9;
    public static boolean oZ7qYn;
    public static String osx7Pl0E;
    public static CTA oyaOvpOs;
    public static CTA q1ORKN;
    public static CTA qLLw0g;
    public static CTA rJCQt16;
    public static String rjljd6i;
    public static CTA rtsRj;
    public static boolean sMxPLer;
    public static CWlPQz9u.MY3jR.AAnYcst sgXstV;
    public static CTA uTIfLNK0;
    public static String uYRSwDm;
    public static String wtGiK9b;
    public static String ydGaB1bU;
    public static String z3luKc;
    public static String zPJpxWz;
    public static TransactionStatus eszJ2B0a = TransactionStatus.PROCESSING;
    public static String eLbhX59K = "#FFF8E1";
    public static PostPaymentSDKUITheme zDWsfFRp = PostPaymentSDKUITheme.UNIFIEDSHEET;
    public static ArrayList yxejkub = new ArrayList();
    public static ArrayList mTWLV = new ArrayList();
    public static final ArrayList nyeBEo = new ArrayList();
    public static String gA0EO = "";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.upi.transaction.common.models.VVpVRy.values().length];
            try {
                iArr[net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[net.one97.paytm.upi.transaction.common.models.VVpVRy.PROCESSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[net.one97.paytm.upi.transaction.common.models.VVpVRy.DEEMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final CTA aXYSYCVY(CTAModelPlugin ctaModel) {
        TitleExtendedInfo extendedInfo;
        List<CTATitleDetail> titleDetails;
        Intrinsics.checkNotNullParameter(ctaModel, "ctaModel");
        ArrayList arrayList = new ArrayList();
        ExtendedInfo extendedInfo2 = ctaModel.getExtendedInfo();
        if (extendedInfo2 != null && (extendedInfo = extendedInfo2.getExtendedInfo()) != null && (titleDetails = extendedInfo.getTitleDetails()) != null) {
            for (CTATitleDetail cTATitleDetail : titleDetails) {
                arrayList.add(new TitleDetail(cTATitleDetail.getTitle(), cTATitleDetail.getDuration(), cTATitleDetail.getAnimation(), cTATitleDetail.getAmount()));
            }
        }
        String deeplink = ctaModel.getDeeplink();
        String str = deeplink == null ? "" : deeplink;
        PostPaymentCTAType postPaymentCTATypeIvfTYNl = ivfTYNl(ctaModel.getType());
        String label = ctaModel.getLabel();
        String str2 = label == null ? "" : label;
        String deeplink2 = ctaModel.getDeeplink();
        PostPaymentCTATheme postPaymentCTAThemeZDWsfFRp = zDWsfFRp(ctaModel.getType());
        String position = ctaModel.getPosition();
        ExtendedInfo extendedInfo3 = ctaModel.getExtendedInfo();
        return new CTA(str, str2, postPaymentCTATypeIvfTYNl, deeplink2, postPaymentCTAThemeZDWsfFRp, position, extendedInfo3 != null ? extendedInfo3.getLogoUrl() : null, arrayList);
    }

    public static final String bsO5Vo() {
        return fk0tr;
    }

    public static final void c1pvtY() {
        ivfTYNl = null;
        osx7Pl0E = null;
        dUI84 = null;
        rjljd6i = null;
        zPJpxWz = null;
        aNB31q = null;
        bsO5Vo = false;
        sMxPLer = false;
        n84TFkA9 = null;
        c1pvtY = null;
        eImdmIyv = null;
        mK94T = null;
        wtGiK9b = null;
        jdF33N = null;
        gA0EO = "";
        fk0tr = null;
        z3luKc = null;
        eTQUrp = null;
        ceTXybVl = null;
        f4bPf = null;
        myMyVU = null;
        ydGaB1bU = null;
        sgXstV = null;
    }

    public static final String dUI84(Context context, String str, String str2) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str2 == null || StringsKt.isBlank(str2)) {
            string = context.getString(XR9Xco.mt_p2m_your);
        } else {
            string = str2 + "'s";
        }
        Intrinsics.checkNotNull(string);
        return ZKBAd.dUI84(string) + " " + str;
    }

    public static final Pair eImdmIyv(Context context, boolean z10, String str, String str2) {
        if (str2 == null || str2.length() == 0 || z10) {
            return new Pair(null, null);
        }
        if (str == null || str.length() == 0) {
            return new Pair(null, null);
        }
        if (StringsKt.equals(str, "UPI", true)) {
            return new Pair(Integer.valueOf(NUIvmoc.ic_bhim), null);
        }
        if (CollectionsKt.listOf((Object[]) new String[]{"UPIPMS", "MWPMS"}).contains(StringsKt.trim((CharSequence) str).toString())) {
            return new Pair(null, null);
        }
        String strUYRSwDm = Gyx10a.uYRSwDm(context, str);
        return (strUYRSwDm == null || strUYRSwDm.length() == 0) ? new Pair(null, null) : new Pair(null, strUYRSwDm);
    }

    public static final ArrayList eLbhX59K(Context context, String status, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        if (!Intrinsics.areEqual(status, "SUCCESS")) {
            if (z10) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int i10 = XR9Xco.mt_post_success_wallet_repeat_payment;
            arrayList.add(new CTAModelPlugin(context.getString(i10), "BUTTON_PRIMARY_WHITE", BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION, context.getString(i10), "PRIMARY_LEFT", null, 32, null));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i11 = XR9Xco.mt_post_success_wallet_share;
        arrayList2.add(new CTAModelPlugin(context.getString(i11), "BUTTON_PRIMARY_WHITE", "SHARE_RECEIPT", context.getString(i11), "PRIMARY_LEFT", null, 32, null));
        if (!z10) {
            int i12 = XR9Xco.mt_post_success_wallet_repeat_payment;
            arrayList2.add(new CTAModelPlugin(context.getString(i12), "BUTTON_PRIMARY_WHITE", BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION, context.getString(i12), "PRIMARY_CENTER", null, 32, null));
        }
        return arrayList2;
    }

    public static final Map eTQUrp(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
            linkedHashMap2.put(key, value);
        }
        return new HashMap(linkedHashMap2);
    }

    public static final void eszJ2B0a(boolean z10) {
        nyeBEo.clear();
        qLLw0g = null;
        q1ORKN = null;
        uTIfLNK0 = null;
        rJCQt16 = null;
        jAM6dcNA = null;
        rtsRj = null;
        oyaOvpOs = null;
        yxejkub.clear();
        if (z10) {
            mTWLV.clear();
        }
    }

    public static final PostPaymentCTAType ivfTYNl(String str) {
        return (Intrinsics.areEqual(str, "LINK") || Intrinsics.areEqual(str, "INLINE")) ? PostPaymentCTAType.INLINE : PostPaymentCTAType.DEFAULT;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final TimeLineNodeStatus jAM6dcNA(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1149187101:
                    if (str.equals("SUCCESS")) {
                        return TimeLineNodeStatus.SUCCESS;
                    }
                    break;
                case 35394935:
                    if (str.equals("PENDING")) {
                        return TimeLineNodeStatus.PENDING;
                    }
                    break;
                case 2066319421:
                    if (str.equals("FAILED")) {
                        return TimeLineNodeStatus.FAILED;
                    }
                    break;
                case 2085126595:
                    if (str.equals("FUTURE")) {
                        return TimeLineNodeStatus.FUTURE;
                    }
                    break;
            }
        }
        return TimeLineNodeStatus.PENDING;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:507:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:508:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:521:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:523:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:524:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:537:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:539:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:540:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:542:0x0b61  */
    /* JADX WARN: Code duplicated, block: B:543:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:546:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:547:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:549:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:550:0x0b78  */
    /* JADX WARN: Code duplicated, block: B:552:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:553:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:555:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:556:0x0b8e  */
    /* JADX WARN: Code duplicated, block: B:558:0x0b92  */
    /* JADX WARN: Code duplicated, block: B:559:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:562:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:563:0x0bbb  */
    /* JADX WARN: Code duplicated, block: B:568:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:571:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:572:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:574:0x0bec  */
    /* JADX WARN: Code duplicated, block: B:575:0x0bf8  */
    /* JADX WARN: Code duplicated, block: B:578:0x0c19  */
    /* JADX WARN: Code duplicated, block: B:579:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:584:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:586:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:587:0x0c38  */
    /* JADX WARN: Code duplicated, block: B:589:0x0c46  */
    /* JADX WARN: Code duplicated, block: B:590:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:593:0x0c4f  */
    /* JADX WARN: Code duplicated, block: B:596:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:599:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:601:0x0c89  */
    /* JADX WARN: Code duplicated, block: B:604:0x0ca2  */
    /* JADX WARN: Code duplicated, block: B:606:0x0cb1  */
    /* JADX WARN: Code duplicated, block: B:609:0x0cc8 A[LOOP:6: B:607:0x0cc2->B:609:0x0cc8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:611:0x0cf4  */
    /* JADX WARN: Code duplicated, block: B:614:0x0d02  */
    /* JADX WARN: Code duplicated, block: B:617:0x0d19 A[LOOP:7: B:615:0x0d13->B:617:0x0d19, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:619:0x0d41  */
    /* JADX WARN: Code duplicated, block: B:61:0x0159  */
    /* JADX WARN: Code duplicated, block: B:621:0x0d4f  */
    /* JADX WARN: Code duplicated, block: B:626:0x0d93  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:65:0x016c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0172  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0278  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r49v0 */
    /* JADX WARN: Type inference failed for: r49v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r49v2 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [net.one97.paytm.pluginupi.common.model.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v129 */
    /* JADX WARN: Type inference failed for: r4v13, types: [net.one97.paytm.pluginupi.common.model.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v130 */
    /* JADX WARN: Type inference failed for: r4v131 */
    /* JADX WARN: Type inference failed for: r4v132 */
    /* JADX WARN: Type inference failed for: r4v133 */
    /* JADX WARN: Type inference failed for: r4v134 */
    /* JADX WARN: Type inference failed for: r4v135 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u$MY3jR] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v59, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [net.one97.paytm.pluginupi.common.model.AAnYcst] */
    /* JADX WARN: Type inference failed for: r50v0 */
    /* JADX WARN: Type inference failed for: r50v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r50v2 */
    /* JADX WARN: Type inference failed for: r64v0 */
    /* JADX WARN: Type inference failed for: r64v1, types: [net.one97.paytm.postpaymentsdk.model.ConvenienceFeeDetails] */
    /* JADX WARN: Type inference failed for: r64v2 */
    public static final PostPaymentTransactionUIDataModel mK94T(Context context, IJRPaytmDataModel iJRPaytmDataModel, net.one97.paytm.upi.transaction.common.models.VVpVRy status, long j10, boolean z10, String str, String str2, ArrayList arrayList, String str3, PostPaymentAnalyticsDataModel analyticsDataModel, String str4, String str5, boolean z11, PaymentInstrumentTypes paymentInstrumentType, String str6, boolean z12, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z13, boolean z14, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, String str14, PostPaymentSourceVertical sourceVertical, PPSTxnChannel txnChannel, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, String str17, boolean z19, boolean z20, MTPPSAnalyticsViewModel mTPPSAnalyticsViewModel, boolean z21, String str18, String str19, Integer num, String str20, boolean z22) {
        boolean z23;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z24;
        boolean z25;
        boolean z26;
        String str26;
        String str27;
        Pair pairN84TFkA9;
        ?? r10;
        ?? r49;
        ?? r11;
        ?? r50;
        ?? r12;
        Object mobileAppData;
        ?? r13;
        ?? details;
        String refRrn;
        String payerLogoUrl;
        String timestamp;
        String str28;
        String str29;
        String strCeTXybVl;
        String foreignAmount;
        String foreignCurrency;
        String str30;
        String str31;
        ArrayList arrayList2;
        String str32;
        String str33;
        String str34;
        String str35;
        ArrayList arrayListOZ7qYn;
        CWlPQz9u.MY3jR.AAnYcst aAnYcst;
        String str36;
        ?? convenienceFeeDetails;
        ArrayList arrayListArrayListOf;
        List<CWlPQz9u.MY3jR.RFQ3AA8> convertedDetails;
        CWlPQz9u.MY3jR.AAnYcst aAnYcst2;
        List listEmptyList;
        List<CWlPQz9u.MY3jR.RFQ3AA8> totalAmountDetails;
        List listEmptyList2;
        Iterator it2;
        Iterator it3;
        Object mobileAppData2;
        Object objETQUrp;
        Object mobileAppData3;
        Object objNyeBEo;
        CWlPQz9u.MY3jR details2;
        ArrayList arrayList3;
        List listFilterNotNull;
        String title;
        String str37;
        ?? arrayList4;
        ArrayList arrayListOZ7qYn2;
        String orderId;
        String poweredByLogo;
        String str38;
        String title2;
        CWlPQz9u.MY3jR details3;
        String position;
        ArrayList arrayList5;
        ArrayList arrayList6;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR;
        CWlPQz9u.MY3jR.W7Cnq5 message;
        List<String> subTitle;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR2;
        List<CTAModelPlugin> ctasList;
        ArrayList arrayList7;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR3;
        CWlPQz9u.MY3jR.W7Cnq5 message2;
        List<String> subTitle2;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR4;
        CWlPQz9u.MY3jR.W7Cnq5 message3;
        List<String> subTitle3;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR5;
        CWlPQz9u.MY3jR.W7Cnq5 message4;
        List<String> subTitle4;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR6;
        CWlPQz9u.MY3jR.W7Cnq5 message5;
        List<String> subTitle5;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR7;
        CWlPQz9u.MY3jR.W7Cnq5 message6;
        List<CWlPQz9u.MY3jR.HicDZW> paymentDetails;
        List<CWlPQz9u.MY3jR.RFQ3AA8> convertedDetails2;
        String string;
        String str39;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(analyticsDataModel, "analyticsDataModel");
        Intrinsics.checkNotNullParameter(paymentInstrumentType, "paymentInstrumentType");
        Intrinsics.checkNotNullParameter(sourceVertical, "sourceVertical");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
        eszJ2B0a(true);
        c1pvtY();
        gA0EO = str6 == null ? "" : str6;
        egsKh = str12;
        ceTXybVl = str15;
        wtGiK9b = str16;
        String string2 = (!UhFXwfhx.pOWyalWZ.q1ORKN().hbAvDA5() || z15 || z11 || upiPluginInternationalTxnReqDetails != null || z12) ? null : context2.getString(XR9Xco.mt_pps_receiver_prefix_title);
        boolean z27 = iJRPaytmDataModel instanceof net.one97.paytm.pluginupi.common.model.AAnYcst;
        String str40 = "SECONDARY_CARD";
        String str41 = "getValue(...)";
        String str42 = "getField(...)";
        String str43 = "getString(...)";
        if (z27) {
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst3 = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
            if (TextUtils.isEmpty(aAnYcst3.getResponse()) || status != net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE || !aAnYcst3.isCommonPayApi() || z10) {
                z23 = z27;
            } else {
                ivfTYNl = aAnYcst3.getMessage();
                String response = aAnYcst3.getResponse();
                if (response != null) {
                    z23 = z27;
                    switch (response.hashCode()) {
                        case -2130456339:
                            if (response.equals("INT-RA")) {
                                PostPaymentCTAType postPaymentCTAType = PostPaymentCTAType.DEFAULT;
                                String string3 = context2.getString(XR9Xco.mt_pay_from_another_account_txt);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, string3, postPaymentCTAType, BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case -1812914985:
                            if (response.equals("U30-51")) {
                                PostPaymentCTAType postPaymentCTAType2 = PostPaymentCTAType.DEFAULT;
                                String string4 = context2.getString(XR9Xco.money_transfer_check_acc_bal);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                qLLw0g = new CTA("CHECK_BALANCE", string4, postPaymentCTAType2, "CHECK_BALANCE", PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case -1812913830:
                            if (response.equals("U30-Z9")) {
                                PostPaymentCTAType postPaymentCTAType3 = PostPaymentCTAType.DEFAULT;
                                String string5 = context2.getString(XR9Xco.money_transfer_check_acc_bal);
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                qLLw0g = new CTA("CHECK_BALANCE", string5, postPaymentCTAType3, "CHECK_BALANCE", PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 2092:
                            if (response.equals("AM")) {
                                PostPaymentCTAType postPaymentCTAType4 = PostPaymentCTAType.DEFAULT;
                                String string6 = context2.getString(XR9Xco.upi_set_mpin);
                                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.SET_MPIN_CTA_ACTION, string6, postPaymentCTAType4, BankPPSCTAAction.SET_MPIN_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 2844:
                            if (response.equals("Z6")) {
                                PostPaymentCTAType postPaymentCTAType5 = PostPaymentCTAType.DEFAULT;
                                String string7 = context2.getString(XR9Xco.money_transfer_dont_know_your_upi_pin);
                                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.RESET_MPIN_CTA_ACTION, string7, postPaymentCTAType5, BankPPSCTAAction.RESET_MPIN_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 2847:
                            if (response.equals("Z9")) {
                                PostPaymentCTAType postPaymentCTAType6 = PostPaymentCTAType.DEFAULT;
                                String string8 = context2.getString(XR9Xco.money_transfer_check_acc_bal);
                                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                qLLw0g = new CTA("CHECK_BALANCE", string8, postPaymentCTAType6, "CHECK_BALANCE", PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 2867:
                            if (response.equals("ZM")) {
                                PostPaymentCTAType postPaymentCTAType7 = PostPaymentCTAType.DEFAULT;
                                String string9 = context2.getString(XR9Xco.money_transfer_re_enter_upi_pin);
                                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.REENTER_PIN_CTA_ACTION, string9, postPaymentCTAType7, BankPPSCTAAction.REENTER_PIN_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 54393:
                            if (response.equals("702")) {
                                PostPaymentCTAType postPaymentCTAType8 = PostPaymentCTAType.DEFAULT;
                                String string10 = context2.getString(XR9Xco.retry);
                                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                                qLLw0g = new CTA("RETRY_COMMON_PAY_API", string10, postPaymentCTAType8, "RETRY_COMMON_PAY_API", PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 83258:
                            if (response.equals("U16")) {
                                if (Intrinsics.areEqual(response, "INT-1460")) {
                                    string = context2.getString(XR9Xco.mt_pay_from_another_account_txt);
                                    str39 = BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION;
                                } else if (Intrinsics.areEqual(response, "INT-1461")) {
                                    string = context2.getString(XR9Xco.mt_try_with_lower_amt_txt);
                                    str39 = BankPPSCTAAction.RETRY_CTA_ACTION;
                                } else {
                                    string = context2.getString(XR9Xco.money_transfer_add_bank_account);
                                    str39 = BankPPSCTAAction.ADD_ACCOUNT_CTA_ACTION;
                                }
                                String str44 = str39;
                                qLLw0g = new CTA(str44, string, PostPaymentCTAType.DEFAULT, str44, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1656378:
                            if (response.equals("6000")) {
                                PostPaymentCTAType postPaymentCTAType9 = PostPaymentCTAType.DEFAULT;
                                String string11 = context2.getString(XR9Xco.retry);
                                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.RETRY_CTA_ACTION, string11, postPaymentCTAType9, BankPPSCTAAction.RETRY_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1656379:
                            if (response.equals("6001")) {
                                PostPaymentCTAType postPaymentCTAType10 = PostPaymentCTAType.DEFAULT;
                                String string12 = context2.getString(XR9Xco.retry);
                                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.RETRY_CTA_ACTION, string12, postPaymentCTAType10, BankPPSCTAAction.RETRY_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1329862435:
                            if (response.equals("INT-1204")) {
                                if (Intrinsics.areEqual(response, "INT-1460")) {
                                    string = context2.getString(XR9Xco.mt_pay_from_another_account_txt);
                                    str39 = BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION;
                                } else if (Intrinsics.areEqual(response, "INT-1461")) {
                                    string = context2.getString(XR9Xco.mt_try_with_lower_amt_txt);
                                    str39 = BankPPSCTAAction.RETRY_CTA_ACTION;
                                } else {
                                    string = context2.getString(XR9Xco.money_transfer_add_bank_account);
                                    str39 = BankPPSCTAAction.ADD_ACCOUNT_CTA_ACTION;
                                }
                                String str45 = str39;
                                qLLw0g = new CTA(str45, string, PostPaymentCTAType.DEFAULT, str45, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1329864510:
                            if (response.equals("INT-1452")) {
                                PostPaymentCTAType postPaymentCTAType11 = PostPaymentCTAType.DEFAULT;
                                String string13 = context2.getString(XR9Xco.mt_try_again);
                                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.RETRY_CTA_ACTION, string13, postPaymentCTAType11, BankPPSCTAAction.RETRY_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1329864539:
                            if (response.equals("INT-1460")) {
                                if (Intrinsics.areEqual(response, "INT-1460")) {
                                    string = context2.getString(XR9Xco.mt_pay_from_another_account_txt);
                                    str39 = BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION;
                                } else if (Intrinsics.areEqual(response, "INT-1461")) {
                                    string = context2.getString(XR9Xco.mt_try_with_lower_amt_txt);
                                    str39 = BankPPSCTAAction.RETRY_CTA_ACTION;
                                } else {
                                    string = context2.getString(XR9Xco.money_transfer_add_bank_account);
                                    str39 = BankPPSCTAAction.ADD_ACCOUNT_CTA_ACTION;
                                }
                                String str46 = str39;
                                qLLw0g = new CTA(str46, string, PostPaymentCTAType.DEFAULT, str46, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1329864540:
                            if (response.equals("INT-1461")) {
                                if (Intrinsics.areEqual(response, "INT-1460")) {
                                    string = context2.getString(XR9Xco.mt_pay_from_another_account_txt);
                                    str39 = BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION;
                                } else if (Intrinsics.areEqual(response, "INT-1461")) {
                                    string = context2.getString(XR9Xco.mt_try_with_lower_amt_txt);
                                    str39 = BankPPSCTAAction.RETRY_CTA_ACTION;
                                } else {
                                    string = context2.getString(XR9Xco.money_transfer_add_bank_account);
                                    str39 = BankPPSCTAAction.ADD_ACCOUNT_CTA_ACTION;
                                }
                                String str47 = str39;
                                qLLw0g = new CTA(str47, string, PostPaymentCTAType.DEFAULT, str47, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1329864545:
                            if (response.equals("INT-1466")) {
                                PostPaymentCTAType postPaymentCTAType12 = PostPaymentCTAType.DEFAULT;
                                String string14 = context2.getString(XR9Xco.mt_pay_from_another_account_txt);
                                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, string14, postPaymentCTAType12, BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1329865322:
                            if (response.equals("INT-1508")) {
                                PostPaymentCTAType postPaymentCTAType13 = PostPaymentCTAType.DEFAULT;
                                String string15 = context2.getString(XR9Xco.mt_try_again);
                                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.RETRY_CTA_ACTION, string15, postPaymentCTAType13, BankPPSCTAAction.RETRY_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                        case 1329865323:
                            if (response.equals("INT-1509")) {
                                PostPaymentCTAType postPaymentCTAType14 = PostPaymentCTAType.DEFAULT;
                                String string16 = context2.getString(XR9Xco.mt_try_again);
                                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                                qLLw0g = new CTA(BankPPSCTAAction.RETRY_CTA_ACTION, string16, postPaymentCTAType14, BankPPSCTAAction.RETRY_CTA_ACTION, PostPaymentCTATheme.RECT_DEFAULT, PassbookAppUtils.CTA_PRIMARY, null, null, 192, null);
                            }
                            break;
                    }
                } else {
                    z23 = z27;
                }
            }
            if (!TextUtils.isEmpty(aAnYcst3.getBankRRN())) {
                rjljd6i = aAnYcst3.getBankRRN();
                if (z15) {
                    zPJpxWz = context2.getString(XR9Xco.mt_post_txn_mandate_rnn);
                } else {
                    zPJpxWz = context2.getString(XR9Xco.mt_post_txn_upi_ref_id);
                }
            } else if (!TextUtils.isEmpty(aAnYcst3.getUpiTranlogId())) {
                rjljd6i = aAnYcst3.getUpiTranlogId();
                zPJpxWz = context2.getString(XR9Xco.mt_post_txn_upi_transaction_id);
            } else if (z17 && (orderId = aAnYcst3.getOrderId()) != null && orderId.length() != 0) {
                rjljd6i = aAnYcst3.getOrderId();
                zPJpxWz = context2.getString(XR9Xco.mt_post_txn_order_id_prefix);
            } else if (!TextUtils.isEmpty(str4)) {
                rjljd6i = str4;
                zPJpxWz = context2.getString(XR9Xco.mt_post_txn_upi_transaction_id);
            }
            Object mobileAppData4 = aAnYcst3.getMobileAppData();
            CWlPQz9u cWlPQz9u = mobileAppData4 instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData4 : null;
            if (cWlPQz9u == null || (details3 = cWlPQz9u.getDetails()) == null) {
                str21 = "getString(...)";
                str22 = "getField(...)";
                poweredByLogo = null;
                str38 = null;
                title2 = null;
            } else {
                myMyVU = details3.getHeader();
                aNB31q = details3.getBlntIdentifier();
                Boolean referralFlag = details3.getReferralFlag();
                oZ7qYn = referralFlag != null ? referralFlag.booleanValue() : false;
                String str48 = rjljd6i;
                if ((str48 == null || StringsKt.isBlank(str48)) && !z17) {
                    rjljd6i = details3.getTxnId();
                    zPJpxWz = context2.getString(XR9Xco.mt_post_txn_upi_transaction_id);
                }
                CWlPQz9u.MY3jR.GU39Hcg payeeDetails = details3.getPayeeDetails();
                if (payeeDetails != null) {
                    String name = payeeDetails.getName();
                    if (name != null && !StringsKt.isBlank(name) && sourceVertical != PostPaymentSourceVertical.P2M) {
                        gA0EO = payeeDetails.getName();
                    }
                    Unit unit = Unit.INSTANCE;
                }
                if (details3.getIntlTxnDetails() != null) {
                    ArrayList arrayList8 = new ArrayList();
                    CWlPQz9u.MY3jR.LNd998w intlTxnDetails = details3.getIntlTxnDetails();
                    if (intlTxnDetails == null || (convertedDetails2 = intlTxnDetails.getConvertedDetails()) == null) {
                        str21 = "getString(...)";
                    } else {
                        Iterator it4 = convertedDetails2.iterator();
                        int i10 = 0;
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            CWlPQz9u.MY3jR.RFQ3AA8 rfq3aa8 = (CWlPQz9u.MY3jR.RFQ3AA8) next;
                            Iterator it5 = it4;
                            String field = rfq3aa8.getField();
                            Intrinsics.checkNotNullExpressionValue(field, "getField(...)");
                            String str49 = str43;
                            String value = rfq3aa8.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            arrayList8.add(new PairDetails(field, value));
                            it4 = it5;
                            str43 = str49;
                            i10 = i11;
                        }
                        str21 = str43;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    CWlPQz9u.MY3jR.LNd998w intlTxnDetails2 = details3.getIntlTxnDetails();
                    if (intlTxnDetails2 == null || (paymentDetails = intlTxnDetails2.getPaymentDetails()) == null) {
                        str22 = "getField(...)";
                    } else {
                        Iterator it6 = paymentDetails.iterator();
                        int i12 = 0;
                        while (it6.hasNext()) {
                            Object next2 = it6.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            CWlPQz9u.MY3jR.HicDZW hicDZW = (CWlPQz9u.MY3jR.HicDZW) next2;
                            Iterator it7 = it6;
                            String field2 = hicDZW.getField();
                            Intrinsics.checkNotNullExpressionValue(field2, str42);
                            String str50 = str42;
                            String value2 = hicDZW.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                            arrayList9.add(new PairDetails(field2, value2));
                            it6 = it7;
                            str42 = str50;
                            i12 = i13;
                        }
                        str22 = str42;
                        Unit unit3 = Unit.INSTANCE;
                    }
                    String foreignAmount2 = details3.getIntlTxnDetails().getForeignAmount();
                    Intrinsics.checkNotNullExpressionValue(foreignAmount2, "getForeignAmount(...)");
                    String foreignCurrency2 = details3.getIntlTxnDetails().getForeignCurrency();
                    Intrinsics.checkNotNullExpressionValue(foreignCurrency2, "getForeignCurrency(...)");
                    eTQUrp = new InternationalTxnDetails(foreignAmount2, foreignCurrency2, arrayList9, arrayList8);
                } else {
                    str21 = "getString(...)";
                    str22 = "getField(...)";
                }
                if (Intrinsics.areEqual(details3.getDisplayNewScreen(), Boolean.TRUE)) {
                    sMxPLer = true;
                    List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList = details3.getBottomSheetList();
                    uYRSwDm = (bottomSheetList == null || (c1869MY3jR7 = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList)) == null || (message6 = c1869MY3jR7.getMessage()) == null) ? null : message6.getTitle();
                    List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList2 = details3.getBottomSheetList();
                    if (((bottomSheetList2 == null || (c1869MY3jR6 = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList2)) == null || (message5 = c1869MY3jR6.getMessage()) == null || (subTitle5 = message5.getSubTitle()) == null) ? 0 : subTitle5.size()) > 1) {
                        List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList3 = details3.getBottomSheetList();
                        if (bottomSheetList3 != null && (c1869MY3jR3 = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList3)) != null && (message2 = c1869MY3jR3.getMessage()) != null && (subTitle2 = message2.getSubTitle()) != null) {
                            Iterator it8 = subTitle2.iterator();
                            int i14 = 0;
                            while (it8.hasNext()) {
                                Object next3 = it8.next();
                                int i15 = i14 + 1;
                                if (i14 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                StringBuilder sb2 = new StringBuilder();
                                Iterator it9 = it8;
                                sb2.append("&#8226; ");
                                sb2.append((String) next3);
                                String string17 = sb2.toString();
                                if (n84TFkA9 == null) {
                                    n84TFkA9 = string17 + "<br>";
                                } else {
                                    List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList4 = details3.getBottomSheetList();
                                    if ((bottomSheetList4 == null || (c1869MY3jR5 = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList4)) == null || (message4 = c1869MY3jR5.getMessage()) == null || (subTitle4 = message4.getSubTitle()) == null || i14 != CollectionsKt.getLastIndex(subTitle4)) ? false : true) {
                                        List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList5 = details3.getBottomSheetList();
                                        if ((bottomSheetList5 == null || (c1869MY3jR4 = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList5)) == null || (message3 = c1869MY3jR4.getMessage()) == null || (subTitle3 = message3.getSubTitle()) == null || i14 != CollectionsKt.getLastIndex(subTitle3)) ? false : true) {
                                            n84TFkA9 = n84TFkA9 + string17;
                                        }
                                    } else {
                                        n84TFkA9 = n84TFkA9 + string17 + "<br>";
                                    }
                                }
                                it8 = it9;
                                i14 = i15;
                            }
                            Unit unit4 = Unit.INSTANCE;
                        }
                    } else {
                        List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList6 = details3.getBottomSheetList();
                        n84TFkA9 = (bottomSheetList6 == null || (c1869MY3jR = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList6)) == null || (message = c1869MY3jR.getMessage()) == null || (subTitle = message.getSubTitle()) == null) ? null : subTitle.get(0);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList7 = details3.getBottomSheetList();
                    if (bottomSheetList7 != null && (c1869MY3jR2 = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList7)) != null && (ctasList = c1869MY3jR2.getCtasList()) != null && (arrayList7 = yxejkub) != null) {
                        arrayList7.addAll(ctasList);
                    }
                    if (yxejkub.isEmpty() && mTPPSAnalyticsViewModel != null) {
                        mTPPSAnalyticsViewModel.hk3cm(analyticsDataModel.getLabelPaymentMode(), analyticsDataModel.getLabelTxnCategory(), analyticsDataModel.getLabelErrorCode());
                        Unit unit6 = Unit.INSTANCE;
                    }
                    Unit unit7 = Unit.INSTANCE;
                } else {
                    sMxPLer = false;
                    if (details3.getTimeline() != null) {
                        List<PassbookTimeline> timeline = details3.getTimeline();
                        if (!(timeline == null || timeline.isEmpty()) && (arrayList6 = mTWLV) != null) {
                            arrayList6.addAll(details3.getTimeline());
                        }
                    }
                    List<RNKsLmd> messageList = details3.getMessageList();
                    if (messageList != null) {
                        for (RNKsLmd rNKsLmd : messageList) {
                            String type = rNKsLmd.getType();
                            if (type != null) {
                                int iHashCode = type.hashCode();
                                if (iHashCode != -392169390) {
                                    if (iHashCode != 403216866) {
                                        if (iHashCode == 1968996692 && type.equals(SDKConstants.HYBRID_LEVEL_SECONDARY)) {
                                            osx7Pl0E = rNKsLmd.getMessage();
                                        }
                                    } else if (type.equals(SDKConstants.HYBRID_LEVEL_PRIMARY)) {
                                        ivfTYNl = rNKsLmd.getMessage();
                                    }
                                } else if (type.equals("TERTIARY")) {
                                    dUI84 = rNKsLmd.getMessage();
                                }
                            }
                        }
                        Unit unit8 = Unit.INSTANCE;
                    }
                    List<CTAModelPlugin> ctasList2 = details3.getCtasList();
                    if (ctasList2 != null) {
                        for (CTAModelPlugin cTAModelPlugin : ctasList2) {
                            if (Je.GU39Hcg.c1pvtY(cTAModelPlugin.getDeeplink(), z13) && (position = cTAModelPlugin.getPosition()) != null) {
                                switch (position.hashCode()) {
                                    case -1354194606:
                                        if (position.equals("PRIMARY_CENTER")) {
                                            Intrinsics.checkNotNull(cTAModelPlugin);
                                            qLLw0g = aXYSYCVY(cTAModelPlugin);
                                        }
                                        break;
                                    case -445360801:
                                        if (position.equals("PRIMARY_RIGHT")) {
                                            Intrinsics.checkNotNull(cTAModelPlugin);
                                            uTIfLNK0 = aXYSYCVY(cTAModelPlugin);
                                        }
                                        break;
                                    case 972906267:
                                        if (position.equals("SECONDARY_CARD") && (arrayList5 = yxejkub) != null) {
                                            arrayList5.add(cTAModelPlugin);
                                        }
                                        break;
                                    case 1232376900:
                                        if (position.equals("PRIMARY_LEFT")) {
                                            Intrinsics.checkNotNull(cTAModelPlugin);
                                            q1ORKN = aXYSYCVY(cTAModelPlugin);
                                        }
                                        break;
                                }
                            }
                        }
                        Unit unit9 = Unit.INSTANCE;
                    }
                }
                CWlPQz9u.MY3jR.Lx1jI txnMetaInfo = details3.getTxnMetaInfo();
                Map<String, String> sfEvents = txnMetaInfo != null ? txnMetaInfo.getSfEvents() : null;
                if (!(sfEvents == null || sfEvents.isEmpty())) {
                    Integer numValueOf = Integer.valueOf(details3.getTxnMetaInfo().getPriority());
                    Boolean isEncrypted = details3.getTxnMetaInfo().getIsEncrypted();
                    CWlPQz9u.MY3jR.Lx1jI txnMetaInfo2 = details3.getTxnMetaInfo();
                    mK94T = new StoreFrontEventsMeta(numValueOf, isEncrypted, (HashMap) (txnMetaInfo2 != null ? txnMetaInfo2.getSfEvents() : null));
                }
                nyeBEo.clear();
                ArrayList<CWlPQz9u.MY3jR.XbU7b> arrayList10 = details3.mandateInfo;
                if (arrayList10 != null) {
                    int i16 = 0;
                    for (Object obj : arrayList10) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        CWlPQz9u.MY3jR.XbU7b xbU7b = (CWlPQz9u.MY3jR.XbU7b) obj;
                        nyeBEo.add(new PostPaymentMandateItemList(xbU7b.getTitle(), xbU7b.getValue(), xbU7b.getSubTitle(), xbU7b.getLogo(), xbU7b.getDefaultLogo()));
                        i16 = i17;
                    }
                    Unit unit10 = Unit.INSTANCE;
                }
                String mandateType = details3.getMandateType();
                if (!(mandateType == null || StringsKt.isBlank(mandateType))) {
                    ceTXybVl = details3.getMandateType();
                }
                String mandateHeader = details3.getMandateHeader();
                if (!(mandateHeader == null || StringsKt.isBlank(mandateHeader))) {
                    String mandateType2 = details3.getMandateType();
                    if (!(mandateType2 == null || StringsKt.isBlank(mandateType2))) {
                        wtGiK9b = details3.getMandateHeader();
                    }
                }
                jdF33N = details3.headerLogo;
                str38 = details3.subHeader;
                if (!TextUtils.isEmpty(details3.getUmn())) {
                    fk0tr = details3.getUmn();
                    z3luKc = context2.getString(XR9Xco.mt_post_txn_upi_umn);
                }
                CWlPQz9u.MY3jR.JQAVH referenceInfoHeaderDetails = details3.getReferenceInfoHeaderDetails();
                title2 = referenceInfoHeaderDetails != null ? referenceInfoHeaderDetails.getTitle() : null;
                d3penA = (z17 && StringsKt.equals(aAnYcst3.getMerchantStatus(), "SUCCESS", true)) ? sMxPLer(context2, aAnYcst3.getOrderId(), null) : null;
                sgXstV = details3.getCcConvenienceFeeDetails();
                if (StringsKt.equals(net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue(), status.getValue(), true)) {
                    ydGaB1bU = details3.getPrimaryCardNote();
                }
                poweredByLogo = details3.getPoweredByLogo();
                Unit unit11 = Unit.INSTANCE;
            }
            str25 = poweredByLogo;
            str24 = str38;
            str23 = title2;
        } else {
            z23 = z27;
            str21 = "getString(...)";
            str22 = "getField(...)";
            str23 = null;
            str24 = null;
            str25 = null;
        }
        int i18 = MY3jR.eszJ2B0a[status.ordinal()];
        if (i18 != 1) {
            if (i18 == 2) {
                z24 = false;
                eszJ2B0a = TransactionStatus.FAILURE;
                aXYSYCVY = true;
                eLbhX59K = "#ffebef";
                if (sMxPLer) {
                    zDWsfFRp = PostPaymentSDKUITheme.MINIMILISTIC;
                } else {
                    zDWsfFRp = PostPaymentSDKUITheme.UNIFIEDCARD;
                }
                Unit unit12 = Unit.INSTANCE;
            } else if (i18 == 3) {
                z24 = false;
                eszJ2B0a = TransactionStatus.PENDING;
                aXYSYCVY = true;
                eLbhX59K = "#FFF8E1";
                zDWsfFRp = z15 ? PostPaymentSDKUITheme.UNIFIEDSHEET : PostPaymentSDKUITheme.UNIFIEDCARD;
                Unit unit13 = Unit.INSTANCE;
            } else if (i18 != 4) {
                if (i18 != 5) {
                    eszJ2B0a = TransactionStatus.PROCESSING;
                    aXYSYCVY = false;
                    eLbhX59K = "#FFF8E1";
                    zDWsfFRp = PostPaymentSDKUITheme.MINIMILISTIC;
                    Unit unit14 = Unit.INSTANCE;
                } else {
                    eszJ2B0a = TransactionStatus.DEEMED;
                    aXYSYCVY = true;
                    eLbhX59K = "#FFF8E1";
                    zDWsfFRp = PostPaymentSDKUITheme.UNIFIEDCARD;
                    Unit unit15 = Unit.INSTANCE;
                }
                z24 = false;
            } else {
                z24 = false;
                eszJ2B0a(false);
                eszJ2B0a = TransactionStatus.PROCESSING;
                aXYSYCVY = false;
                eLbhX59K = "#FFF8E1";
                zDWsfFRp = PostPaymentSDKUITheme.UNIFIEDSHEET;
                Unit unit16 = Unit.INSTANCE;
            }
            z25 = true;
        } else {
            z24 = false;
            eszJ2B0a = TransactionStatus.SUCCESS;
            z25 = true;
            aXYSYCVY = true;
            eLbhX59K = "#def6ff";
            zDWsfFRp = PostPaymentSDKUITheme.UNIFIEDSHEET;
            Unit unit17 = Unit.INSTANCE;
        }
        if (z23) {
            Object mobileAppData5 = ((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel).getMobileAppData();
            CWlPQz9u cWlPQz9u2 = mobileAppData5 instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData5 : null;
            if (cWlPQz9u2 == null || (details2 = cWlPQz9u2.getDetails()) == null) {
                str26 = null;
                z26 = false;
            } else {
                List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList8 = details2.getBottomSheetList();
                if (bottomSheetList8 == null || (listFilterNotNull = CollectionsKt.filterNotNull(bottomSheetList8)) == null) {
                    str21 = str21;
                    str22 = str22;
                    str41 = "getValue(...)";
                    str24 = str24;
                    z25 = z25;
                    z23 = z23;
                    str26 = null;
                    z26 = false;
                    str27 = str23;
                    arrayList3 = null;
                } else {
                    List list = listFilterNotNull;
                    ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (Iterator it10 = list.iterator(); it10.hasNext(); it10 = it10) {
                        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR8 = (CWlPQz9u.MY3jR.C1869MY3jR) it10.next();
                        CWlPQz9u.MY3jR.W7Cnq5 message7 = c1869MY3jR8.getMessage();
                        if (message7 != null) {
                            title = message7.getTitle();
                            str37 = null;
                        } else {
                            title = null;
                            str37 = null;
                        }
                        Pair pairN84TFkA10 = n84TFkA9(z15, z11, context2, status, str23, str5, title, str24);
                        String str51 = str24;
                        String str52 = str23;
                        String header = c1869MY3jR8.getHeader();
                        if (header == null) {
                            header = (String) pairN84TFkA10.getFirst();
                        }
                        String str53 = header;
                        String str54 = (String) pairN84TFkA10.getSecond();
                        String str55 = rjljd6i;
                        String str56 = str55 == null ? "" : str55;
                        String str57 = dUI84;
                        String str58 = str57 == null ? "" : str57;
                        String str59 = zPJpxWz;
                        TxnReferenceInfo txnReferenceInfo = new TxnReferenceInfo(str56, str58, str59 == null ? "" : str59, fk0tr, z3luKc, !TextUtils.isEmpty(str55), osx7Pl0E);
                        if (sMxPLer) {
                            arrayListOZ7qYn2 = rjljd6i(z13, c1869MY3jR8.getCtasList(), rJCQt16(c1869MY3jR8.getMessage()), mTPPSAnalyticsViewModel, analyticsDataModel);
                        } else {
                            List<CTAModelPlugin> ctasList3 = c1869MY3jR8.getCtasList();
                            if (ctasList3 != null) {
                                arrayList4 = new ArrayList();
                                for (Object obj2 : ctasList3) {
                                    if (Intrinsics.areEqual(((CTAModelPlugin) obj2).getPosition(), str40)) {
                                        arrayList4.add(obj2);
                                    }
                                }
                            } else {
                                arrayList4 = str37;
                            }
                            arrayListOZ7qYn2 = oZ7qYn(z13, arrayList4, rJCQt16(c1869MY3jR8.getMessage()));
                        }
                        ArrayList arrayList12 = arrayListOZ7qYn2;
                        ArrayList arrayListOyaOvpOs = oyaOvpOs();
                        PostPaymentSDKUITheme postPaymentSDKUITheme = zDWsfFRp;
                        CWlPQz9u.MY3jR.N1vNRFSd language = c1869MY3jR8.getLanguage();
                        String label = language != null ? language.getLabel() : str37;
                        CWlPQz9u.MY3jR.N1vNRFSd language2 = c1869MY3jR8.getLanguage();
                        arrayList11.add(new TxnMeta(str54, txnReferenceInfo, arrayList12, arrayListOyaOvpOs, postPaymentSDKUITheme, label, language2 != null ? language2.getLocale() : str37, str53, null, c1869MY3jR8.getNote(), 256, null));
                        context2 = context;
                        str23 = str52;
                        str40 = str40;
                        arrayList11 = arrayList11;
                        str22 = str22;
                        str21 = str21;
                        z23 = z23;
                        str41 = str41;
                        str24 = str51;
                    }
                    str21 = str21;
                    str22 = str22;
                    str41 = str41;
                    str24 = str24;
                    z23 = z23;
                    z25 = true;
                    str26 = null;
                    z26 = false;
                    str27 = str23;
                    arrayList3 = (ArrayList) CollectionsKt.toCollection(arrayList11, new ArrayList());
                }
                f4bPf = arrayList3;
                Unit unit18 = Unit.INSTANCE;
            }
            Pair pairYxejkub = yxejkub(context, z12, z15, z14, str7, str13);
            String str60 = str27;
            String str61 = str24;
            pairN84TFkA9 = n84TFkA9(z15, z11, context, status, str60, str5, uYRSwDm, str61);
            HashMap map = new HashMap();
            map.put("profile_bg_color", str3);
            map.put(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR, str17);
            map.put("convenience_fee_hint", ydGaB1bU);
            if (z23) {
                r10 = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
            } else {
                r10 = str26;
            }
            if (r10 != 0 || (mobileAppData3 = r10.getMobileAppData()) == null) {
                r49 = str26;
            } else {
                if (mobileAppData3 instanceof CWlPQz9u) {
                    CWlPQz9u.MY3jR details4 = ((CWlPQz9u) mobileAppData3).getDetails();
                    objNyeBEo = nyeBEo(details4 != null ? details4.getShareReceipt() : str26);
                } else {
                    objNyeBEo = str26;
                }
                r49 = objNyeBEo;
            }
            if (z23) {
                r11 = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
            } else {
                r11 = str26;
            }
            if (r11 != 0 || (mobileAppData2 = r11.getMobileAppData()) == null) {
                r50 = str26;
            } else {
                if (mobileAppData2 instanceof CWlPQz9u) {
                    CWlPQz9u.MY3jR details5 = ((CWlPQz9u) mobileAppData2).getDetails();
                    objETQUrp = eTQUrp(details5 != null ? details5.getPaymentSummaryCard() : str26);
                } else {
                    objETQUrp = str26;
                }
                r50 = objETQUrp;
            }
            if (z23) {
                r12 = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
            } else {
                r12 = str26;
            }
            if (r12 != 0) {
                mobileAppData = r12.getMobileAppData();
            } else {
                mobileAppData = str26;
            }
            if (mobileAppData instanceof CWlPQz9u) {
                r13 = (CWlPQz9u) mobileAppData;
            } else {
                r13 = str26;
            }
            if (r13 != 0) {
                details = r13.getDetails();
            } else {
                details = str26;
            }
            if (details != 0) {
                refRrn = details.getRefRrn();
            } else {
                refRrn = str26;
            }
            if (details != 0) {
                payerLogoUrl = details.getPayerLogoUrl();
            } else {
                payerLogoUrl = str26;
            }
            if (details != 0) {
                timestamp = details.getTimestamp();
            } else {
                timestamp = str26;
            }
            O0DWnU.eszJ2B0a(BankMTPpsConstants.BANK_PPS_TAG, "PostUnificationModelMapper Transaction id : " + str4);
            String str62 = d3penA;
            String str63 = gA0EO;
            if (str2 == null) {
                str28 = "";
            } else {
                str28 = str2;
            }
            if (status == net.one97.paytm.upi.transaction.common.models.VVpVRy.PROCESSING || !z18) {
                str29 = egsKh;
            } else {
                str29 = "";
            }
            String str64 = (String) pairYxejkub.getSecond();
            Integer num2 = (Integer) pairYxejkub.getFirst();
            strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(str9);
            Intrinsics.checkNotNullExpressionValue(strCeTXybVl, "priceToString(...)");
            if (upiPluginInternationalTxnReqDetails != null) {
                foreignAmount = upiPluginInternationalTxnReqDetails.getForeignAmount();
            } else {
                foreignAmount = str26;
            }
            if (upiPluginInternationalTxnReqDetails != null) {
                foreignCurrency = upiPluginInternationalTxnReqDetails.getForeignCurrency();
            } else {
                foreignCurrency = str26;
            }
            String strValueOf = String.valueOf(j10);
            boolean z28 = aXYSYCVY;
            TransactionStatus transactionStatus = eszJ2B0a;
            String strOsx7Pl0E = osx7Pl0E(str11);
            String str65 = eLbhX59K;
            String str66 = (String) pairN84TFkA9.getFirst();
            str30 = ivfTYNl;
            if (str30 == null) {
                str31 = "";
            } else {
                str31 = str30;
            }
            boolean z29 = oZ7qYn;
            arrayList2 = f4bPf;
            if (arrayList2 != null || arrayList2.isEmpty()) {
                z26 = z25;
            }
            if (z26) {
                String str67 = (String) pairN84TFkA9.getSecond();
                str32 = rjljd6i;
                if (str32 == null) {
                    str33 = "";
                } else {
                    str33 = str32;
                }
                str34 = dUI84;
                if (str34 == null) {
                    str34 = "";
                }
                str35 = zPJpxWz;
                if (str35 == null) {
                    str35 = "";
                }
                TxnReferenceInfo txnReferenceInfo2 = new TxnReferenceInfo(str33, str34, str35, fk0tr, z3luKc, !TextUtils.isEmpty(str32), osx7Pl0E);
                if (sMxPLer) {
                    arrayListOZ7qYn = rjljd6i(z13, yxejkub, uYRSwDm, mTPPSAnalyticsViewModel, analyticsDataModel);
                } else {
                    arrayListOZ7qYn = oZ7qYn(z13, yxejkub, uYRSwDm);
                }
                ArrayList arrayList13 = arrayListOZ7qYn;
                ArrayList arrayListOyaOvpOs2 = oyaOvpOs();
                PostPaymentSDKUITheme postPaymentSDKUITheme2 = zDWsfFRp;
                String str68 = myMyVU;
                aAnYcst = sgXstV;
                if (aAnYcst != null) {
                    String string18 = context.getString(XR9Xco.mt_amount_breakup);
                    Intrinsics.checkNotNullExpressionValue(string18, str21);
                    convertedDetails = aAnYcst.getConvertedDetails();
                    if (convertedDetails != null) {
                        List<CWlPQz9u.MY3jR.RFQ3AA8> list2 = convertedDetails;
                        listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (it3 = list2.iterator(); it3.hasNext(); it3 = it3) {
                            CWlPQz9u.MY3jR.RFQ3AA8 rfq3aa9 = (CWlPQz9u.MY3jR.RFQ3AA8) it3.next();
                            CWlPQz9u.MY3jR.AAnYcst aAnYcst4 = aAnYcst;
                            String field3 = rfq3aa9.getField();
                            Intrinsics.checkNotNullExpressionValue(field3, str22);
                            String value3 = rfq3aa9.getValue();
                            Intrinsics.checkNotNullExpressionValue(value3, str41);
                            listEmptyList.add(new PairDetails(field3, value3));
                            aAnYcst = aAnYcst4;
                        }
                        aAnYcst2 = aAnYcst;
                    } else {
                        aAnYcst2 = aAnYcst;
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    totalAmountDetails = aAnYcst2.getTotalAmountDetails();
                    if (totalAmountDetails != null) {
                        List<CWlPQz9u.MY3jR.RFQ3AA8> list3 = totalAmountDetails;
                        listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        it2 = list3.iterator();
                        while (it2.hasNext()) {
                            CWlPQz9u.MY3jR.RFQ3AA8 rfq3aa10 = (CWlPQz9u.MY3jR.RFQ3AA8) it2.next();
                            String str69 = str29;
                            String field4 = rfq3aa10.getField();
                            Intrinsics.checkNotNullExpressionValue(field4, str22);
                            String value4 = rfq3aa10.getValue();
                            Intrinsics.checkNotNullExpressionValue(value4, str41);
                            listEmptyList2.add(new PairDetails(field4, value4));
                            it2 = it2;
                            str29 = str69;
                        }
                        str36 = str29;
                    } else {
                        str36 = str29;
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    convenienceFeeDetails = new ConvenienceFeeDetails(string18, listEmptyList, listEmptyList2);
                } else {
                    str36 = str29;
                    convenienceFeeDetails = str26;
                }
                arrayListArrayListOf = CollectionsKt.arrayListOf(new TxnMeta(str67, txnReferenceInfo2, arrayList13, arrayListOyaOvpOs2, postPaymentSDKUITheme2, null, null, str68, convenienceFeeDetails, null, 608, null));
            } else {
                arrayListArrayListOf = f4bPf;
                strCeTXybVl = strCeTXybVl;
                foreignAmount = foreignAmount;
                str36 = str29;
            }
            ArrayList arrayListUYRSwDm = uYRSwDm();
            boolean z30 = oZ7qYn;
            boolean z31 = bsO5Vo;
            StoreFrontEventsMeta storeFrontEventsMeta = mK94T;
            InternationalTxnDetails internationalTxnDetails = eTQUrp;
            UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
            return new PostPaymentTransactionUIDataModel(sourceVertical, str4 != null ? str4 : "", str62, str63, str28, null, str36, str64, num2, strCeTXybVl, foreignAmount, foreignCurrency, strValueOf, z28, transactionStatus, strOsx7Pl0E, str65, str66, str31, z29, str, arrayListArrayListOf, arrayListUYRSwDm, arrayList, Boolean.valueOf(z30), null, analyticsDataModel, null, z31, map, storeFrontEventsMeta, mY3jR.q1ORKN().cVvgdo(), mY3jR.q1ORKN().d2pAT(), false, internationalTxnDetails, new PostPaymentMandateInfoDataModel(wtGiK9b, jdF33N, str61, str5, nyeBEo, ceTXybVl), paymentInstrumentType, str14, z16, string2, str25, z19, z20, z21, txnChannel, aNB31q, str18, str19, r49, r50, refRrn, timestamp, num, payerLogoUrl, str20, z22, null, null, null, 0, 117440512, null);
        }
        z26 = z24;
        str26 = null;
        str27 = str23;
        Pair pairYxejkub2 = yxejkub(context, z12, z15, z14, str7, str13);
        String str610 = str27;
        String str611 = str24;
        pairN84TFkA9 = n84TFkA9(z15, z11, context, status, str610, str5, uYRSwDm, str611);
        HashMap map2 = new HashMap();
        map2.put("profile_bg_color", str3);
        map2.put(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR, str17);
        map2.put("convenience_fee_hint", ydGaB1bU);
        if (z23) {
            r10 = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
        } else {
            r10 = str26;
        }
        if (r10 != 0) {
            r49 = str26;
        } else {
            r49 = str26;
        }
        if (z23) {
            r11 = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
        } else {
            r11 = str26;
        }
        if (r11 != 0) {
            r50 = str26;
        } else {
            r50 = str26;
        }
        if (z23) {
            r12 = (net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel;
        } else {
            r12 = str26;
        }
        if (r12 != 0) {
            mobileAppData = r12.getMobileAppData();
        } else {
            mobileAppData = str26;
        }
        if (mobileAppData instanceof CWlPQz9u) {
            r13 = (CWlPQz9u) mobileAppData;
        } else {
            r13 = str26;
        }
        if (r13 != 0) {
            details = r13.getDetails();
        } else {
            details = str26;
        }
        if (details != 0) {
            refRrn = details.getRefRrn();
        } else {
            refRrn = str26;
        }
        if (details != 0) {
            payerLogoUrl = details.getPayerLogoUrl();
        } else {
            payerLogoUrl = str26;
        }
        if (details != 0) {
            timestamp = details.getTimestamp();
        } else {
            timestamp = str26;
        }
        O0DWnU.eszJ2B0a(BankMTPpsConstants.BANK_PPS_TAG, "PostUnificationModelMapper Transaction id : " + str4);
        String str612 = d3penA;
        String str613 = gA0EO;
        if (str2 == null) {
            str28 = "";
        } else {
            str28 = str2;
        }
        if (status == net.one97.paytm.upi.transaction.common.models.VVpVRy.PROCESSING) {
            str29 = egsKh;
        } else {
            str29 = egsKh;
        }
        String str614 = (String) pairYxejkub2.getSecond();
        Integer num3 = (Integer) pairYxejkub2.getFirst();
        strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(str9);
        Intrinsics.checkNotNullExpressionValue(strCeTXybVl, "priceToString(...)");
        if (upiPluginInternationalTxnReqDetails != null) {
            foreignAmount = upiPluginInternationalTxnReqDetails.getForeignAmount();
        } else {
            foreignAmount = str26;
        }
        if (upiPluginInternationalTxnReqDetails != null) {
            foreignCurrency = upiPluginInternationalTxnReqDetails.getForeignCurrency();
        } else {
            foreignCurrency = str26;
        }
        String strValueOf2 = String.valueOf(j10);
        boolean z210 = aXYSYCVY;
        TransactionStatus transactionStatus2 = eszJ2B0a;
        String strOsx7Pl0E2 = osx7Pl0E(str11);
        String str615 = eLbhX59K;
        String str616 = (String) pairN84TFkA9.getFirst();
        str30 = ivfTYNl;
        if (str30 == null) {
            str31 = "";
        } else {
            str31 = str30;
        }
        boolean z211 = oZ7qYn;
        arrayList2 = f4bPf;
        if (arrayList2 != null) {
            z26 = z25;
        } else {
            z26 = z25;
        }
        if (z26) {
            arrayListArrayListOf = f4bPf;
            strCeTXybVl = strCeTXybVl;
            foreignAmount = foreignAmount;
            str36 = str29;
        } else {
            String str617 = (String) pairN84TFkA9.getSecond();
            str32 = rjljd6i;
            if (str32 == null) {
                str33 = "";
            } else {
                str33 = str32;
            }
            str34 = dUI84;
            if (str34 == null) {
                str34 = "";
            }
            str35 = zPJpxWz;
            if (str35 == null) {
                str35 = "";
            }
            TxnReferenceInfo txnReferenceInfo3 = new TxnReferenceInfo(str33, str34, str35, fk0tr, z3luKc, !TextUtils.isEmpty(str32), osx7Pl0E);
            if (sMxPLer) {
                arrayListOZ7qYn = rjljd6i(z13, yxejkub, uYRSwDm, mTPPSAnalyticsViewModel, analyticsDataModel);
            } else {
                arrayListOZ7qYn = oZ7qYn(z13, yxejkub, uYRSwDm);
            }
            ArrayList arrayList14 = arrayListOZ7qYn;
            ArrayList arrayListOyaOvpOs3 = oyaOvpOs();
            PostPaymentSDKUITheme postPaymentSDKUITheme3 = zDWsfFRp;
            String str618 = myMyVU;
            aAnYcst = sgXstV;
            if (aAnYcst != null) {
                String string19 = context.getString(XR9Xco.mt_amount_breakup);
                Intrinsics.checkNotNullExpressionValue(string19, str21);
                convertedDetails = aAnYcst.getConvertedDetails();
                if (convertedDetails != null) {
                    List<CWlPQz9u.MY3jR.RFQ3AA8> list4 = convertedDetails;
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    while (it3.hasNext()) {
                        CWlPQz9u.MY3jR.RFQ3AA8 rfq3aa11 = (CWlPQz9u.MY3jR.RFQ3AA8) it3.next();
                        CWlPQz9u.MY3jR.AAnYcst aAnYcst5 = aAnYcst;
                        String field5 = rfq3aa11.getField();
                        Intrinsics.checkNotNullExpressionValue(field5, str22);
                        String value5 = rfq3aa11.getValue();
                        Intrinsics.checkNotNullExpressionValue(value5, str41);
                        listEmptyList.add(new PairDetails(field5, value5));
                        aAnYcst = aAnYcst5;
                    }
                    aAnYcst2 = aAnYcst;
                } else {
                    aAnYcst2 = aAnYcst;
                    listEmptyList = CollectionsKt.emptyList();
                }
                totalAmountDetails = aAnYcst2.getTotalAmountDetails();
                if (totalAmountDetails != null) {
                    List<CWlPQz9u.MY3jR.RFQ3AA8> list5 = totalAmountDetails;
                    listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                    it2 = list5.iterator();
                    while (it2.hasNext()) {
                        CWlPQz9u.MY3jR.RFQ3AA8 rfq3aa12 = (CWlPQz9u.MY3jR.RFQ3AA8) it2.next();
                        String str619 = str29;
                        String field6 = rfq3aa12.getField();
                        Intrinsics.checkNotNullExpressionValue(field6, str22);
                        String value6 = rfq3aa12.getValue();
                        Intrinsics.checkNotNullExpressionValue(value6, str41);
                        listEmptyList2.add(new PairDetails(field6, value6));
                        it2 = it2;
                        str29 = str619;
                    }
                    str36 = str29;
                } else {
                    str36 = str29;
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                convenienceFeeDetails = new ConvenienceFeeDetails(string19, listEmptyList, listEmptyList2);
            } else {
                str36 = str29;
                convenienceFeeDetails = str26;
            }
            arrayListArrayListOf = CollectionsKt.arrayListOf(new TxnMeta(str617, txnReferenceInfo3, arrayList14, arrayListOyaOvpOs3, postPaymentSDKUITheme3, null, null, str618, convenienceFeeDetails, null, 608, null));
        }
        ArrayList arrayListUYRSwDm2 = uYRSwDm();
        boolean z32 = oZ7qYn;
        boolean z33 = bsO5Vo;
        StoreFrontEventsMeta storeFrontEventsMeta2 = mK94T;
        InternationalTxnDetails internationalTxnDetails2 = eTQUrp;
        UhFXwfhx.MY3jR mY3jR2 = UhFXwfhx.pOWyalWZ;
        return new PostPaymentTransactionUIDataModel(sourceVertical, str4 != null ? str4 : "", str612, str613, str28, null, str36, str614, num3, strCeTXybVl, foreignAmount, foreignCurrency, strValueOf2, z210, transactionStatus2, strOsx7Pl0E2, str615, str616, str31, z211, str, arrayListArrayListOf, arrayListUYRSwDm2, arrayList, Boolean.valueOf(z32), null, analyticsDataModel, null, z33, map2, storeFrontEventsMeta2, mY3jR2.q1ORKN().cVvgdo(), mY3jR2.q1ORKN().d2pAT(), false, internationalTxnDetails2, new PostPaymentMandateInfoDataModel(wtGiK9b, jdF33N, str611, str5, nyeBEo, ceTXybVl), paymentInstrumentType, str14, z16, string2, str25, z19, z20, z21, txnChannel, aNB31q, str18, str19, r49, r50, refRrn, timestamp, num, payerLogoUrl, str20, z22, null, null, null, 0, 117440512, null);
    }

    public static final String mTWLV() {
        return n84TFkA9;
    }

    public static final Pair n84TFkA9(boolean z10, boolean z11, Context context, net.one97.paytm.upi.transaction.common.models.VVpVRy vVpVRy, String str, String str2, String str3, String str4) {
        String str5;
        return (z11 || z10 || !((str5 = ceTXybVl) == null || StringsKt.isBlank(str5))) ? uTIfLNK0(vVpVRy, sMxPLer, str3, str, str4) : q1ORKN(context, vVpVRy, sMxPLer, str3);
    }

    public static final HashMap nyeBEo(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        return new HashMap(map);
    }

    public static final ArrayList oZ7qYn(boolean z10, List list, String str) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CTAModelPlugin cTAModelPlugin = (CTAModelPlugin) it2.next();
                if (Je.GU39Hcg.c1pvtY(cTAModelPlugin.getDeeplink(), z10)) {
                    if (StringsKt.equals(cTAModelPlugin.getPosition(), "INLINE", true) || StringsKt.equals(cTAModelPlugin.getPosition(), "LINK", true)) {
                        rJCQt16 = aXYSYCVY(cTAModelPlugin);
                    }
                    String title = cTAModelPlugin.getTitle();
                    String deeplink = cTAModelPlugin.getDeeplink();
                    if (deeplink == null) {
                        deeplink = "";
                    }
                    String label = cTAModelPlugin.getLabel();
                    if (label == null) {
                        label = "";
                    }
                    PostPaymentCTAType postPaymentCTATypeIvfTYNl = ivfTYNl(cTAModelPlugin.getType());
                    String deeplink2 = cTAModelPlugin.getDeeplink();
                    String str2 = deeplink2 != null ? deeplink2 : "";
                    PostPaymentCTATheme postPaymentCTAThemeZDWsfFRp = zDWsfFRp(cTAModelPlugin.getType());
                    String position = cTAModelPlugin.getPosition();
                    if (position == null) {
                        position = Ac.RFQ3AA8.GTM_EVENT_LABEL_ACCOUNT_TYPE_SECONDARY;
                    }
                    arrayList.add(new MetaInfo(title, new CTA(deeplink, label, postPaymentCTATypeIvfTYNl, str2, postPaymentCTAThemeZDWsfFRp, position, null, null, 192, null)));
                }
                if (TextUtils.isEmpty(str)) {
                    String str3 = osx7Pl0E;
                    if (str3 != null) {
                        arrayList.add(0, new MetaInfo(str3, rJCQt16));
                    }
                } else {
                    arrayList.add(0, new MetaInfo(str, rJCQt16));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final String osx7Pl0E(String str) {
        return (TextUtils.isEmpty(str) || StringsKt.equals(str, "NA", true)) ? "" : String.valueOf(str);
    }

    public static final ArrayList oyaOvpOs() {
        ArrayList arrayList = new ArrayList();
        ArrayList<PassbookTimeline> arrayList2 = mTWLV;
        if (arrayList2 != null) {
            for (PassbookTimeline passbookTimeline : arrayList2) {
                String imageurl = passbookTimeline.getImageurl();
                String title = passbookTimeline.getTitle();
                String str = "";
                if (title == null) {
                    title = "";
                }
                String message = passbookTimeline.getMessage();
                if (message != null || (message = passbookTimeline.getDescription()) != null) {
                    str = message;
                }
                arrayList.add(new Timeline(imageurl, title, str, rtsRj(passbookTimeline.getCtas()), jAM6dcNA(passbookTimeline.getNodeStatus())));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public static final Pair q1ORKN(Context context, net.one97.paytm.upi.transaction.common.models.VVpVRy status, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        int i10 = MY3jR.eszJ2B0a[status.ordinal()];
        if (i10 == 1) {
            return new Pair(context.getString(XR9Xco.mt_post_txn_primary_status_success), context.getString(XR9Xco.mt_pay_details_txt));
        }
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    int i11 = XR9Xco.mt_post_txn_status_processing;
                    return new Pair(context.getString(i11), context.getString(i11));
                }
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return new Pair(context.getString(XR9Xco.mt_post_txn_primary_status_pending), context.getString(XR9Xco.mt_post_txn_status_pending));
        }
        String string = context.getString(XR9Xco.mt_post_txn_primary_status_failed);
        if (!z10 || str == null) {
            str = context.getString(XR9Xco.mt_post_txn_status_failed);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        } else {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str == null) {
                str = context.getString(XR9Xco.mt_post_txn_status_failed);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
        }
        return new Pair(string, str);
    }

    public static final String qLLw0g() {
        return egsKh;
    }

    public static final String rJCQt16(CWlPQz9u.MY3jR.W7Cnq5 w7Cnq5) {
        List<String> subTitle;
        List<String> subTitle2;
        List<String> subTitle3;
        String str = null;
        if (((w7Cnq5 == null || (subTitle3 = w7Cnq5.getSubTitle()) == null) ? 0 : subTitle3.size()) <= 1) {
            if (w7Cnq5 == null || (subTitle = w7Cnq5.getSubTitle()) == null) {
                return null;
            }
            return subTitle.get(0);
        }
        if (w7Cnq5 != null && (subTitle2 = w7Cnq5.getSubTitle()) != null) {
            int i10 = 0;
            for (Object obj : subTitle2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str2 = "&#8226; " + ((String) obj);
                if (str == null) {
                    str = str2 + "<br>";
                } else {
                    List<String> subTitle4 = w7Cnq5.getSubTitle();
                    if (subTitle4 != null && i10 == CollectionsKt.getLastIndex(subTitle4)) {
                        List<String> subTitle5 = w7Cnq5.getSubTitle();
                        if (subTitle5 != null && i10 == CollectionsKt.getLastIndex(subTitle5)) {
                            str = ((Object) str) + str2;
                        }
                    } else {
                        str = ((Object) str) + str2 + "<br>";
                    }
                }
                i10 = i11;
            }
        }
        return str;
    }

    public static final ArrayList rjljd6i(boolean z10, List list, String str, MTPPSAnalyticsViewModel mTPPSAnalyticsViewModel, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel) {
        boolean z11;
        MTPPSAnalyticsViewModel mTPPSAnalyticsViewModel2;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CTAModelPlugin cTAModelPlugin = (CTAModelPlugin) it2.next();
                if (!Je.GU39Hcg.c1pvtY(cTAModelPlugin.getDeeplink(), z10)) {
                    if (mTPPSAnalyticsViewModel != null) {
                        z11 = z10;
                        mTPPSAnalyticsViewModel2 = mTPPSAnalyticsViewModel;
                        mTPPSAnalyticsViewModel2.vY04b(postPaymentAnalyticsDataModel.getLabelPaymentMode(), postPaymentAnalyticsDataModel.getLabelTxnCategory(), postPaymentAnalyticsDataModel.getLabelErrorCode(), cTAModelPlugin.getDeeplink(), z11);
                    }
                    mTPPSAnalyticsViewModel = mTPPSAnalyticsViewModel2;
                    z10 = z11;
                } else if (StringsKt.equals(cTAModelPlugin.getPosition(), "INLINE", true) || StringsKt.equals(cTAModelPlugin.getPosition(), "LINK", true)) {
                    rJCQt16 = aXYSYCVY(cTAModelPlugin);
                } else if (StringsKt.equals(cTAModelPlugin.getPosition(), SDKConstants.HYBRID_LEVEL_PRIMARY, true)) {
                    jAM6dcNA = aXYSYCVY(cTAModelPlugin);
                } else if (StringsKt.equals(cTAModelPlugin.getPosition(), SDKConstants.HYBRID_LEVEL_SECONDARY, true)) {
                    rtsRj = aXYSYCVY(cTAModelPlugin);
                } else if (StringsKt.equals(cTAModelPlugin.getPosition(), "TERTIARY", true)) {
                    oyaOvpOs = aXYSYCVY(cTAModelPlugin);
                }
                z11 = z10;
                mTPPSAnalyticsViewModel2 = mTPPSAnalyticsViewModel;
                mTPPSAnalyticsViewModel = mTPPSAnalyticsViewModel2;
                z10 = z11;
            }
        }
        if (jAM6dcNA != null) {
            arrayList.add(new MetaInfo("", jAM6dcNA));
        }
        if (rtsRj != null) {
            arrayList.add(new MetaInfo("", rtsRj));
        }
        if (oyaOvpOs != null) {
            arrayList.add(new MetaInfo("", oyaOvpOs));
        }
        if (TextUtils.isEmpty(str)) {
            String str2 = osx7Pl0E;
            if (str2 != null) {
                arrayList.add(0, new MetaInfo(str2, rJCQt16));
            }
        } else {
            arrayList.add(0, new MetaInfo(str, rJCQt16));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final ArrayList rtsRj(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(aXYSYCVY((CTAModelPlugin) it2.next()));
            }
        }
        return arrayList2;
    }

    public static final String sMxPLer(Context context, String str, String str2) {
        Integer numValueOf;
        if (str != null && !StringsKt.isBlank(str)) {
            numValueOf = str != null ? Integer.valueOf(str.length()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 4) {
                str = str.substring(str.length() - 4, str.length());
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
            return context.getString(XR9Xco.mt_payment_order_id, str);
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        numValueOf = str2 != null ? Integer.valueOf(str2.length()) : null;
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 4) {
            str2 = str2.substring(str2.length() - 4, str2.length());
            Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
        }
        return context.getString(XR9Xco.mt_wallet_txn_id, str2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0046  */
    public static final Pair uTIfLNK0(net.one97.paytm.upi.transaction.common.models.VVpVRy status, boolean z10, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(status, "status");
        int i10 = MY3jR.eszJ2B0a[status.ordinal()];
        if (i10 == 1) {
            if (str3 == null) {
                str3 = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            return new Pair(str3, str2);
        }
        if (i10 == 2) {
            if (str3 == null) {
                str3 = "";
            }
            if (z10) {
                if (str == null) {
                    str = "";
                }
            } else if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            return new Pair(str3, str);
        }
        if (i10 != 3) {
            if (i10 == 4) {
                if (str3 == null) {
                    str3 = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                return new Pair(str3, str2);
            }
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (str3 == null) {
            str3 = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return new Pair(str3, str2);
    }

    public static final ArrayList uYRSwDm() {
        ArrayList arrayList = new ArrayList();
        CTA cta = q1ORKN;
        if (cta != null) {
            arrayList.add(cta);
        }
        CTA cta2 = qLLw0g;
        if (cta2 != null) {
            arrayList.add(cta2);
        }
        CTA cta3 = uTIfLNK0;
        if (cta3 != null) {
            arrayList.add(cta3);
        }
        return arrayList;
    }

    public static final Pair yxejkub(Context context, boolean z10, boolean z11, boolean z12, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (z10 || z11 || Intrinsics.areEqual(ceTXybVl, "LITE")) ? new Pair(null, str) : eImdmIyv(context, z12, str2, egsKh);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        if (r1.equals("LINK") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x009d, code lost:
    
        if (r1.equals("INLINE") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a2, code lost:
    
        return net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme.LINK;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme zDWsfFRp(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ef.XbU7b.zDWsfFRp(java.lang.String):net.one97.paytm.postpaymentsdk.model.enum.PostPaymentCTATheme");
    }

    public static final ArrayList zPJpxWz(Context context, String str, boolean z10) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        String string2 = z10 ? context.getString(XR9Xco.mt_p2m_timeline_gv, p497q7.Lx1jI.jQ1un5PA(context)) : context.getString(XR9Xco.mt_p2m_timeline_wallet, p497q7.Lx1jI.jQ1un5PA(context));
        Intrinsics.checkNotNull(string2);
        String strSupclA = p497q7.Lx1jI.supclA(context);
        if (strSupclA == null || StringsKt.isBlank(strSupclA)) {
            strSupclA = context.getString(XR9Xco.mt_p2m_you);
        }
        String string3 = context.getString(XR9Xco.payment_started_by, ZKBAd.dUI84(strSupclA));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strDUI84 = dUI84(context, string2, p497q7.Lx1jI.supclA(context));
        String string4 = z10 ? context.getString(XR9Xco.mt_p2m_deduct_money_from_gv, strDUI84) : context.getString(XR9Xco.mt_p2m_deduct_money_from_paymode, strDUI84);
        Intrinsics.checkNotNull(string4);
        ArrayList arrayListArrayListOf = null;
        String string5 = context.getString(XR9Xco.mt_payment_confirmation_sent_to_merchant, str != null ? ZKBAd.dUI84(str) : null);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        if (UhFXwfhx.pOWyalWZ.q1ORKN().zJbzlQN()) {
            string = context.getString(XR9Xco.mt_p2m_timeline_confirmation_text, str != null ? ZKBAd.dUI84(str) : null);
        } else {
            string = "";
        }
        if (!z10) {
            int i10 = XR9Xco.mt_p2p_post_success_wallet_balance;
            arrayListArrayListOf = CollectionsKt.arrayListOf(new CTAModelPlugin(context.getString(i10), PassbookAppUtils.CTA_SECONDARY, "CHECK_BALANCE", context.getString(i10), null, null, 48, null));
        }
        ArrayList arrayList2 = arrayListArrayListOf;
        arrayList.add(new PassbookTimeline(null, null, string3, null, null, null, null, "SUCCESS", 56, null));
        arrayList.add(new PassbookTimeline(null, null, string4, null, null, null, arrayList2, "SUCCESS", 56, null));
        arrayList.add(new PassbookTimeline(null, string, string5, null, null, null, null, "SUCCESS", 56, null));
        return arrayList;
    }
}
