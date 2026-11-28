package Ef;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.CTAModelPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.CTATitleDetail;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.model.transaction.ExtendedInfo;
import net.one97.paytm.pluginupi.common.model.transaction.PassbookTimeline;
import net.one97.paytm.pluginupi.common.model.transaction.RNKsLmd;
import net.one97.paytm.pluginupi.common.model.transaction.TitleExtendedInfo;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.MetaInfo;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.Timeline;
import net.one97.paytm.postpaymentsdk.model.TitleDetail;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTAType;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.postpaymentsdk.model.p002enum.TimeLineNodeStatus;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static String aXYSYCVY = PostPaymentConstants.PPS_TAG;
    public static final int eLbhX59K = 8;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        if (r2.equals("LINK") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x009b, code lost:
    
        if (r2.equals("INLINE") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a0, code lost:
    
        return net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme.LINK;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme aXYSYCVY(java.lang.String r2, boolean r3) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ef.W7Cnq5.aXYSYCVY(java.lang.String, boolean):net.one97.paytm.postpaymentsdk.model.enum.PostPaymentCTATheme");
    }

    public final String dUI84(CWlPQz9u.MY3jR.W7Cnq5 w7Cnq5) {
        List<String> subTitle;
        List<String> subTitle2;
        List<String> subTitle3;
        String string = null;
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
                SpannableString spannableString = new SpannableString(Html.fromHtml("&#8226; " + ((String) obj)));
                if (string == null) {
                    string = ((Object) spannableString) + "\n";
                } else {
                    List<String> subTitle4 = w7Cnq5.getSubTitle();
                    if (subTitle4 != null && i10 == CollectionsKt.getLastIndex(subTitle4)) {
                        List<String> subTitle5 = w7Cnq5.getSubTitle();
                        if (subTitle5 != null && i10 == CollectionsKt.getLastIndex(subTitle5)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) string);
                            sb2.append((Object) spannableString);
                            string = sb2.toString();
                        }
                    } else {
                        string = ((Object) string) + ((Object) spannableString) + "\n\n";
                    }
                }
                i10 = i11;
            }
        }
        return string;
    }

    public final PostPaymentCTAType eLbhX59K(String str) {
        return (Intrinsics.areEqual(str, "LINK") || Intrinsics.areEqual(str, "INLINE")) ? PostPaymentCTAType.INLINE : PostPaymentCTAType.DEFAULT;
    }

    public final CTA eszJ2B0a(CTAModelPlugin ctaModel, boolean z10) {
        TitleExtendedInfo extendedInfo;
        List<CTATitleDetail> titleDetails;
        Intrinsics.checkNotNullParameter(ctaModel, "ctaModel");
        ctaModel.getTitle();
        ctaModel.getPosition();
        ctaModel.getLabel();
        ctaModel.getDeeplink();
        ArrayList arrayList = new ArrayList();
        ExtendedInfo extendedInfo2 = ctaModel.getExtendedInfo();
        if (extendedInfo2 != null && (extendedInfo = extendedInfo2.getExtendedInfo()) != null && (titleDetails = extendedInfo.getTitleDetails()) != null) {
            for (CTATitleDetail cTATitleDetail : titleDetails) {
                arrayList.add(new TitleDetail(cTATitleDetail.getTitle(), cTATitleDetail.getDuration(), cTATitleDetail.getAnimation(), cTATitleDetail.getAmount()));
            }
        }
        String deeplink = ctaModel.getDeeplink();
        String str = deeplink == null ? "" : deeplink;
        PostPaymentCTAType postPaymentCTATypeELbhX59K = eLbhX59K(ctaModel.getType());
        String label = ctaModel.getLabel();
        String str2 = label == null ? "" : label;
        String deeplink2 = ctaModel.getDeeplink();
        PostPaymentCTATheme postPaymentCTAThemeAXYSYCVY = aXYSYCVY(ctaModel.getType(), z10);
        String position = ctaModel.getPosition();
        ExtendedInfo extendedInfo3 = ctaModel.getExtendedInfo();
        return new CTA(str, str2, postPaymentCTATypeELbhX59K, deeplink2, postPaymentCTAThemeAXYSYCVY, position, extendedInfo3 != null ? extendedInfo3.getLogoUrl() : null, arrayList);
    }

    public final ArrayList ivfTYNl(boolean z10, List list, String str, String str2, boolean z11) {
        CTA ctaEszJ2B0a;
        CTA ctaEszJ2B0a2;
        CTA ctaEszJ2B0a3;
        CTA ctaEszJ2B0a4;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CTAModelPlugin cTAModelPlugin = (CTAModelPlugin) it2.next();
            cTAModelPlugin.getPosition();
            cTAModelPlugin.getType();
            cTAModelPlugin.getDeeplink();
            cTAModelPlugin.getLabel();
        }
        if (list != null) {
            Iterator it3 = list.iterator();
            ctaEszJ2B0a = null;
            ctaEszJ2B0a2 = null;
            ctaEszJ2B0a3 = null;
            ctaEszJ2B0a4 = null;
            while (it3.hasNext()) {
                CTAModelPlugin cTAModelPlugin2 = (CTAModelPlugin) it3.next();
                if (Je.GU39Hcg.c1pvtY(cTAModelPlugin2.getDeeplink(), z10)) {
                    if (StringsKt.equals(cTAModelPlugin2.getPosition(), "INLINE", true) || StringsKt.equals(cTAModelPlugin2.getPosition(), "LINK", true)) {
                        ctaEszJ2B0a4 = eszJ2B0a.eszJ2B0a(cTAModelPlugin2, z11);
                    } else if (StringsKt.equals(cTAModelPlugin2.getPosition(), SDKConstants.HYBRID_LEVEL_PRIMARY, true)) {
                        ctaEszJ2B0a = eszJ2B0a.eszJ2B0a(cTAModelPlugin2, z11);
                    } else if (StringsKt.equals(cTAModelPlugin2.getPosition(), SDKConstants.HYBRID_LEVEL_SECONDARY, true)) {
                        ctaEszJ2B0a2 = eszJ2B0a.eszJ2B0a(cTAModelPlugin2, z11);
                    } else if (StringsKt.equals(cTAModelPlugin2.getPosition(), "TERTIARY", true)) {
                        ctaEszJ2B0a3 = eszJ2B0a.eszJ2B0a(cTAModelPlugin2, z11);
                    }
                }
            }
        } else {
            ctaEszJ2B0a = null;
            ctaEszJ2B0a2 = null;
            ctaEszJ2B0a3 = null;
            ctaEszJ2B0a4 = null;
        }
        if (ctaEszJ2B0a != null) {
            arrayList.add(new MetaInfo("", ctaEszJ2B0a));
        }
        if (ctaEszJ2B0a2 != null) {
            arrayList.add(new MetaInfo("", ctaEszJ2B0a2));
        }
        if (ctaEszJ2B0a3 != null) {
            arrayList.add(new MetaInfo("", ctaEszJ2B0a3));
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(0, new MetaInfo(str, ctaEszJ2B0a4));
        } else if (str2 != null) {
            arrayList.add(0, new MetaInfo(str2, ctaEszJ2B0a4));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final TimeLineNodeStatus oZ7qYn(String str) {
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

    public final ArrayList osx7Pl0E(CTA cta, CTA cta2, CTA cta3) {
        ArrayList arrayList = new ArrayList();
        if (cta2 != null) {
            arrayList.add(cta2);
        }
        if (cta != null) {
            arrayList.add(cta);
        }
        if (cta3 != null) {
            arrayList.add(cta3);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0236  */
    /* JADX WARN: Code duplicated, block: B:111:0x025d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0269  */
    /* JADX WARN: Code duplicated, block: B:115:0x026d  */
    /* JADX WARN: Code duplicated, block: B:117:0x027b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0297  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:135:0x0301  */
    /* JADX WARN: Code duplicated, block: B:136:0x031d  */
    /* JADX WARN: Code duplicated, block: B:139:0x034a  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x0131  */
    /* JADX WARN: Code duplicated, block: B:67:0x0154  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x018f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final PostPaymentTransactionUIDataModel q1ORKN(Context context, CWlPQz9u statusModel, boolean z10) {
        String str;
        TransactionStatus transactionStatus;
        PostPaymentSDKUITheme postPaymentSDKUITheme;
        String str2;
        String str3;
        Pair pair;
        boolean z11;
        CTA cta;
        String str4;
        String name;
        String str5;
        String strCeTXybVl;
        String str6;
        String str7;
        String str8;
        String str9;
        CTA cta2;
        CTA cta3;
        String str10;
        boolean z12;
        String str11;
        HashMap map;
        Map map2;
        String str12;
        String str13;
        String str14;
        W7Cnq5 w7Cnq5;
        ArrayList arrayListZDWsfFRp;
        ArrayList arrayListArrayListOf;
        TransactionStatus transactionStatus2;
        String str15;
        String str16;
        String str17;
        String str18;
        String string;
        String string2;
        String txnId;
        List<CTAModelPlugin> ctasList;
        Iterator it2;
        PostPaymentSDKUITheme postPaymentSDKUITheme2;
        CWlPQz9u.MY3jR mY3jR;
        CTA cta4;
        CTA cta5;
        CTAModelPlugin cTAModelPlugin;
        String position;
        List<PassbookTimeline> timeline;
        String upperCase;
        TransactionStatus transactionStatus3;
        PostPaymentSDKUITheme postPaymentSDKUITheme3;
        Pair pair2;
        TransactionStatus transactionStatus4;
        Pair pair3;
        PostPaymentSDKUITheme postPaymentSDKUITheme4;
        String str19;
        List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList;
        String str20;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR;
        CWlPQz9u.MY3jR.W7Cnq5 message;
        String title;
        List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList2;
        boolean z13;
        T t10;
        List listFilterNotNull;
        String str21;
        String str22;
        boolean z14;
        ArrayList arrayListZDWsfFRp2;
        CWlPQz9u.MY3jR.N1vNRFSd language;
        CWlPQz9u.MY3jR.N1vNRFSd language2;
        CWlPQz9u.MY3jR.W7Cnq5 message2;
        List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList3;
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR2;
        List<CTAModelPlugin> ctasList2;
        TransactionStatus transactionStatus5;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(statusModel, "statusModel");
        ArrayList arrayList = new ArrayList();
        TransactionStatus transactionStatus6 = TransactionStatus.PROCESSING;
        PostPaymentSDKUITheme postPaymentSDKUITheme5 = PostPaymentSDKUITheme.UNIFIEDSHEET;
        ArrayList arrayList2 = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CWlPQz9u.MY3jR details = statusModel.getDetails();
        String str23 = "#FFF8E1";
        if (details != null) {
            CWlPQz9u.MY3jR.GU39Hcg payeeDetails = details.getPayeeDetails();
            if (payeeDetails == null || (name = payeeDetails.getName()) == null) {
                name = "";
            }
            str5 = details.subHeader;
            strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(details.getAmount());
            boolean zBooleanValue = details.getDisplayNewScreen().booleanValue();
            String header = details.getHeader();
            List<RNKsLmd> messageList = details.getMessageList();
            if (messageList != null) {
                String message3 = null;
                String message4 = null;
                String message5 = null;
                for (RNKsLmd rNKsLmd : messageList) {
                    String type = rNKsLmd.getType();
                    if (type != null) {
                        int iHashCode = type.hashCode();
                        transactionStatus5 = transactionStatus6;
                        if (iHashCode != -392169390) {
                            if (iHashCode != 403216866) {
                                if (iHashCode == 1968996692 && type.equals(SDKConstants.HYBRID_LEVEL_SECONDARY)) {
                                    message4 = rNKsLmd.getMessage();
                                }
                            } else if (type.equals(SDKConstants.HYBRID_LEVEL_PRIMARY)) {
                                message3 = rNKsLmd.getMessage();
                            }
                        } else if (type.equals("TERTIARY")) {
                            message5 = rNKsLmd.getMessage();
                        }
                    } else {
                        transactionStatus5 = transactionStatus6;
                    }
                    transactionStatus6 = transactionStatus5;
                }
                transactionStatus2 = transactionStatus6;
                Unit unit = Unit.INSTANCE;
                str15 = message3;
                str17 = message4;
                str16 = message5;
            } else {
                transactionStatus2 = transactionStatus6;
                str15 = null;
                str16 = null;
                str17 = null;
            }
            Boolean referralFlag = details.getReferralFlag();
            boolean zBooleanValue2 = referralFlag != null ? referralFlag.booleanValue() : false;
            String txnId2 = details.getTxnId();
            if (TextUtils.isEmpty(details.getRrn())) {
                str18 = str15;
                if (TextUtils.isEmpty(details.getTxnId())) {
                    if (TextUtils.isEmpty(txnId2) || TextUtils.isEmpty(details.getUmn())) {
                        string = null;
                        string2 = null;
                    } else {
                        details.getUmn();
                        string2 = context2.getString(XR9Xco.mt_post_txn_upi_umn);
                        string = null;
                    }
                    str8 = null;
                } else {
                    txnId = details.getTxnId();
                    string = context2.getString(XR9Xco.mt_post_txn_upi_transaction_id);
                }
                String str24 = "SECONDARY_CARD";
                if (zBooleanValue) {
                    bottomSheetList3 = details.getBottomSheetList();
                    if (bottomSheetList3 != null || (c1869MY3jR2 = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList3)) == null || (ctasList2 = c1869MY3jR2.getCtasList()) == null) {
                        str9 = string;
                    } else {
                        str9 = string;
                        arrayList.addAll(ctasList2);
                    }
                } else {
                    str9 = string;
                    if (details.getTimeline() != null && (timeline = details.getTimeline()) != null && !timeline.isEmpty()) {
                        arrayList2.addAll(details.getTimeline());
                    }
                    ctasList = details.getCtasList();
                    if (ctasList != null) {
                        it2 = ctasList.iterator();
                        CTA ctaEszJ2B0a = null;
                        CTA ctaEszJ2B0a2 = null;
                        CTA ctaEszJ2B0a3 = null;
                        while (it2.hasNext()) {
                            Iterator it3 = it2;
                            cTAModelPlugin = (CTAModelPlugin) it2.next();
                            PostPaymentSDKUITheme postPaymentSDKUITheme6 = postPaymentSDKUITheme5;
                            CWlPQz9u.MY3jR mY3jR2 = details;
                            if (!Je.GU39Hcg.c1pvtY(cTAModelPlugin.getDeeplink(), z10) && (position = cTAModelPlugin.getPosition()) != null) {
                                switch (position.hashCode()) {
                                    case -1354194606:
                                        if (position.equals("PRIMARY_CENTER")) {
                                            W7Cnq5 w7Cnq6 = eszJ2B0a;
                                            Intrinsics.checkNotNull(cTAModelPlugin);
                                            ctaEszJ2B0a = w7Cnq6.eszJ2B0a(cTAModelPlugin, zBooleanValue);
                                        }
                                        break;
                                    case -445360801:
                                        if (position.equals("PRIMARY_RIGHT")) {
                                            W7Cnq5 w7Cnq7 = eszJ2B0a;
                                            Intrinsics.checkNotNull(cTAModelPlugin);
                                            ctaEszJ2B0a3 = w7Cnq7.eszJ2B0a(cTAModelPlugin, zBooleanValue);
                                        }
                                        break;
                                    case 972906267:
                                        if (position.equals("SECONDARY_CARD")) {
                                            arrayList.add(cTAModelPlugin);
                                        }
                                        break;
                                    case 1232376900:
                                        if (position.equals("PRIMARY_LEFT")) {
                                            W7Cnq5 w7Cnq8 = eszJ2B0a;
                                            Intrinsics.checkNotNull(cTAModelPlugin);
                                            ctaEszJ2B0a2 = w7Cnq8.eszJ2B0a(cTAModelPlugin, zBooleanValue);
                                        }
                                        break;
                                }
                            }
                            it2 = it3;
                            postPaymentSDKUITheme5 = postPaymentSDKUITheme6;
                            details = mY3jR2;
                        }
                        postPaymentSDKUITheme2 = postPaymentSDKUITheme5;
                        mY3jR = details;
                        Unit unit2 = Unit.INSTANCE;
                        cta4 = ctaEszJ2B0a;
                        cta5 = ctaEszJ2B0a2;
                        cta3 = ctaEszJ2B0a3;
                    }
                    String status = mY3jR.getStatus();
                    String str25 = "getStatus(...)";
                    Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
                    cta2 = cta5;
                    upperCase = status.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue())) {
                        TransactionStatus transactionStatus7 = TransactionStatus.SUCCESS;
                        PostPaymentSDKUITheme postPaymentSDKUITheme7 = PostPaymentSDKUITheme.UNIFIEDSHEET;
                        transactionStatus4 = transactionStatus7;
                        Pair pair4 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_success), context2.getString(XR9Xco.mt_pay_details_txt));
                        Unit unit3 = Unit.INSTANCE;
                        str19 = "#def6ff";
                        pair2 = pair4;
                        postPaymentSDKUITheme3 = postPaymentSDKUITheme7;
                    } else {
                        if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue())) {
                            transactionStatus4 = TransactionStatus.FAILURE;
                            if (zBooleanValue) {
                                String string3 = context2.getString(XR9Xco.mt_post_txn_primary_status_failed);
                                bottomSheetList = mY3jR.getBottomSheetList();
                                if (bottomSheetList != null || (c1869MY3jR = (CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.firstOrNull((List) bottomSheetList)) == null || (message = c1869MY3jR.getMessage()) == null || (title = message.getTitle()) == null) {
                                    str20 = "";
                                } else {
                                    str20 = title;
                                }
                                pair3 = new Pair(string3, str20);
                                postPaymentSDKUITheme4 = PostPaymentSDKUITheme.MINIMILISTIC;
                            } else {
                                transactionStatus4 = transactionStatus4;
                                PostPaymentSDKUITheme postPaymentSDKUITheme8 = PostPaymentSDKUITheme.UNIFIEDCARD;
                                pair3 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_failed), context2.getString(XR9Xco.mt_post_txn_status_failed));
                                postPaymentSDKUITheme4 = postPaymentSDKUITheme8;
                            }
                            Unit unit4 = Unit.INSTANCE;
                            str19 = "#ffebef";
                            postPaymentSDKUITheme3 = postPaymentSDKUITheme4;
                            pair2 = pair3;
                        } else {
                            if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
                                TransactionStatus transactionStatus8 = TransactionStatus.PENDING;
                                PostPaymentSDKUITheme postPaymentSDKUITheme9 = PostPaymentSDKUITheme.UNIFIEDCARD;
                                cta3 = cta3;
                                new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_pending), context2.getString(XR9Xco.mt_post_txn_status_pending));
                                transactionStatus3 = transactionStatus8;
                                postPaymentSDKUITheme3 = postPaymentSDKUITheme9;
                            } else {
                                cta3 = cta3;
                                if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.DEEMED.getValue())) {
                                    TransactionStatus transactionStatus9 = TransactionStatus.DEEMED;
                                    int i10 = XR9Xco.mt_post_txn_status_processing;
                                    new Pair(context2.getString(i10), context2.getString(i10));
                                    PostPaymentSDKUITheme postPaymentSDKUITheme10 = PostPaymentSDKUITheme.UNIFIEDCARD;
                                    Unit unit5 = Unit.INSTANCE;
                                    postPaymentSDKUITheme3 = postPaymentSDKUITheme10;
                                    transactionStatus3 = transactionStatus9;
                                } else {
                                    Unit unit6 = Unit.INSTANCE;
                                    transactionStatus3 = transactionStatus2;
                                    postPaymentSDKUITheme3 = postPaymentSDKUITheme2;
                                }
                            }
                            pair2 = null;
                        }
                        String blntIdentifier = mY3jR.getBlntIdentifier();
                        HashMap mapNyeBEo = XbU7b.nyeBEo(mY3jR.getShareReceipt());
                        Map mapETQUrp = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
                        String refRrn = mY3jR.getRefRrn();
                        String payerLogoUrl = mY3jR.getPayerLogoUrl();
                        String timestamp = mY3jR.getTimestamp();
                        bottomSheetList2 = mY3jR.getBottomSheetList();
                        if (bottomSheetList2 != null || (listFilterNotNull = CollectionsKt.filterNotNull(bottomSheetList2)) == null) {
                            z13 = zBooleanValue;
                            t10 = 0;
                        } else {
                            List list = listFilterNotNull;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it4 = list.iterator();
                            while (it4.hasNext()) {
                                CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR3 = (CWlPQz9u.MY3jR.C1869MY3jR) it4.next();
                                String str26 = str24;
                                W7Cnq5 w7Cnq9 = eszJ2B0a;
                                String title2 = (c1869MY3jR3 == null || (message2 = c1869MY3jR3.getMessage()) == null) ? null : message2.getTitle();
                                String status2 = mY3jR.getStatus();
                                Intrinsics.checkNotNullExpressionValue(status2, str25);
                                String str27 = (String) w7Cnq9.qLLw0g(title2, status2, context2, zBooleanValue).getSecond();
                                TxnReferenceInfo txnReferenceInfo = new TxnReferenceInfo(str8 == null ? "" : str8, str16 == null ? "" : str16, str9 == null ? "" : str9, XbU7b.bsO5Vo(), string2, !TextUtils.isEmpty(str8), str17);
                                if (zBooleanValue) {
                                    List<CTAModelPlugin> ctasList3 = c1869MY3jR3.getCtasList();
                                    Intrinsics.checkNotNullExpressionValue(ctasList3, "getCtasList(...)");
                                    String strDUI84 = w7Cnq9.dUI84(c1869MY3jR3.getMessage());
                                    boolean z15 = zBooleanValue;
                                    str21 = str26;
                                    str22 = str25;
                                    arrayListZDWsfFRp2 = w7Cnq9.ivfTYNl(z10, ctasList3, strDUI84, str17, z15);
                                    z14 = z15;
                                } else {
                                    boolean z16 = zBooleanValue;
                                    str21 = str26;
                                    List<CTAModelPlugin> ctasList4 = c1869MY3jR3.getCtasList();
                                    Intrinsics.checkNotNullExpressionValue(ctasList4, "getCtasList(...)");
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj : ctasList4) {
                                        String str28 = str25;
                                        if (Intrinsics.areEqual(((CTAModelPlugin) obj).getPosition(), str21)) {
                                            arrayList4.add(obj);
                                        }
                                        str25 = str28;
                                    }
                                    str22 = str25;
                                    z14 = z16;
                                    arrayListZDWsfFRp2 = w7Cnq9.zDWsfFRp(z10, arrayList4, eszJ2B0a.dUI84(c1869MY3jR3.getMessage()), str17, z16);
                                }
                                ArrayList arrayListZPJpxWz = eszJ2B0a.zPJpxWz(arrayList2, z14);
                                String label = (c1869MY3jR3 == null || (language2 = c1869MY3jR3.getLanguage()) == null) ? null : language2.getLabel();
                                String locale = (c1869MY3jR3 == null || (language = c1869MY3jR3.getLanguage()) == null) ? null : language.getLocale();
                                String header2 = c1869MY3jR3.getHeader();
                                if (header2 == null) {
                                    header2 = mY3jR.getHeader();
                                }
                                arrayList3.add(new TxnMeta(str27, txnReferenceInfo, arrayListZDWsfFRp2, arrayListZPJpxWz, postPaymentSDKUITheme3, label, locale, header2, null, null, 768, null));
                                zBooleanValue = z14;
                                str24 = str21;
                                str25 = str22;
                                it4 = it4;
                                context2 = context;
                            }
                            z13 = zBooleanValue;
                            t10 = (ArrayList) CollectionsKt.toCollection(arrayList3, new ArrayList());
                        }
                        objectRef.element = t10;
                        Unit unit7 = Unit.INSTANCE;
                        z11 = z13;
                        str2 = str16;
                        str = str23;
                        z12 = zBooleanValue2;
                        str4 = header;
                        map = mapNyeBEo;
                        str6 = string2;
                        str10 = txnId2;
                        str3 = str18;
                        cta = cta4;
                        postPaymentSDKUITheme = postPaymentSDKUITheme3;
                        map2 = mapETQUrp;
                        str12 = refRrn;
                        str14 = payerLogoUrl;
                        str13 = timestamp;
                        transactionStatus = transactionStatus3;
                        pair = pair2;
                        str11 = blntIdentifier;
                        str7 = str17;
                    }
                    str23 = str19;
                    transactionStatus3 = transactionStatus4;
                    String blntIdentifier2 = mY3jR.getBlntIdentifier();
                    HashMap mapNyeBEo2 = XbU7b.nyeBEo(mY3jR.getShareReceipt());
                    Map mapETQUrp2 = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
                    String refRrn2 = mY3jR.getRefRrn();
                    String payerLogoUrl2 = mY3jR.getPayerLogoUrl();
                    String timestamp2 = mY3jR.getTimestamp();
                    bottomSheetList2 = mY3jR.getBottomSheetList();
                    if (bottomSheetList2 != null) {
                        z13 = zBooleanValue;
                        t10 = 0;
                    } else {
                        z13 = zBooleanValue;
                        t10 = 0;
                    }
                    objectRef.element = t10;
                    Unit unit8 = Unit.INSTANCE;
                    z11 = z13;
                    str2 = str16;
                    str = str23;
                    z12 = zBooleanValue2;
                    str4 = header;
                    map = mapNyeBEo2;
                    str6 = string2;
                    str10 = txnId2;
                    str3 = str18;
                    cta = cta4;
                    postPaymentSDKUITheme = postPaymentSDKUITheme3;
                    map2 = mapETQUrp2;
                    str12 = refRrn2;
                    str14 = payerLogoUrl2;
                    str13 = timestamp2;
                    transactionStatus = transactionStatus3;
                    pair = pair2;
                    str11 = blntIdentifier2;
                    str7 = str17;
                }
                postPaymentSDKUITheme2 = postPaymentSDKUITheme5;
                mY3jR = details;
                cta5 = null;
                cta3 = null;
                cta4 = null;
                String status3 = mY3jR.getStatus();
                String str29 = "getStatus(...)";
                Intrinsics.checkNotNullExpressionValue(status3, "getStatus(...)");
                cta2 = cta5;
                upperCase = status3.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue())) {
                    TransactionStatus transactionStatus10 = TransactionStatus.SUCCESS;
                    PostPaymentSDKUITheme postPaymentSDKUITheme11 = PostPaymentSDKUITheme.UNIFIEDSHEET;
                    transactionStatus4 = transactionStatus10;
                    Pair pair5 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_success), context2.getString(XR9Xco.mt_pay_details_txt));
                    Unit unit9 = Unit.INSTANCE;
                    str19 = "#def6ff";
                    pair2 = pair5;
                    postPaymentSDKUITheme3 = postPaymentSDKUITheme11;
                } else {
                    if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue())) {
                        transactionStatus4 = TransactionStatus.FAILURE;
                        if (zBooleanValue) {
                            String string4 = context2.getString(XR9Xco.mt_post_txn_primary_status_failed);
                            bottomSheetList = mY3jR.getBottomSheetList();
                            if (bottomSheetList != null) {
                                str20 = "";
                            } else {
                                str20 = "";
                            }
                            pair3 = new Pair(string4, str20);
                            postPaymentSDKUITheme4 = PostPaymentSDKUITheme.MINIMILISTIC;
                        } else {
                            transactionStatus4 = transactionStatus4;
                            PostPaymentSDKUITheme postPaymentSDKUITheme12 = PostPaymentSDKUITheme.UNIFIEDCARD;
                            pair3 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_failed), context2.getString(XR9Xco.mt_post_txn_status_failed));
                            postPaymentSDKUITheme4 = postPaymentSDKUITheme12;
                        }
                        Unit unit10 = Unit.INSTANCE;
                        str19 = "#ffebef";
                        postPaymentSDKUITheme3 = postPaymentSDKUITheme4;
                        pair2 = pair3;
                    } else {
                        if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
                            TransactionStatus transactionStatus11 = TransactionStatus.PENDING;
                            PostPaymentSDKUITheme postPaymentSDKUITheme13 = PostPaymentSDKUITheme.UNIFIEDCARD;
                            cta3 = cta3;
                            new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_pending), context2.getString(XR9Xco.mt_post_txn_status_pending));
                            transactionStatus3 = transactionStatus11;
                            postPaymentSDKUITheme3 = postPaymentSDKUITheme13;
                        } else {
                            cta3 = cta3;
                            if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.DEEMED.getValue())) {
                                TransactionStatus transactionStatus12 = TransactionStatus.DEEMED;
                                int i11 = XR9Xco.mt_post_txn_status_processing;
                                new Pair(context2.getString(i11), context2.getString(i11));
                                PostPaymentSDKUITheme postPaymentSDKUITheme14 = PostPaymentSDKUITheme.UNIFIEDCARD;
                                Unit unit11 = Unit.INSTANCE;
                                postPaymentSDKUITheme3 = postPaymentSDKUITheme14;
                                transactionStatus3 = transactionStatus12;
                            } else {
                                Unit unit12 = Unit.INSTANCE;
                                transactionStatus3 = transactionStatus2;
                                postPaymentSDKUITheme3 = postPaymentSDKUITheme2;
                            }
                        }
                        pair2 = null;
                    }
                    String blntIdentifier3 = mY3jR.getBlntIdentifier();
                    HashMap mapNyeBEo3 = XbU7b.nyeBEo(mY3jR.getShareReceipt());
                    Map mapETQUrp3 = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
                    String refRrn3 = mY3jR.getRefRrn();
                    String payerLogoUrl3 = mY3jR.getPayerLogoUrl();
                    String timestamp3 = mY3jR.getTimestamp();
                    bottomSheetList2 = mY3jR.getBottomSheetList();
                    if (bottomSheetList2 != null) {
                        z13 = zBooleanValue;
                        t10 = 0;
                    } else {
                        z13 = zBooleanValue;
                        t10 = 0;
                    }
                    objectRef.element = t10;
                    Unit unit13 = Unit.INSTANCE;
                    z11 = z13;
                    str2 = str16;
                    str = str23;
                    z12 = zBooleanValue2;
                    str4 = header;
                    map = mapNyeBEo3;
                    str6 = string2;
                    str10 = txnId2;
                    str3 = str18;
                    cta = cta4;
                    postPaymentSDKUITheme = postPaymentSDKUITheme3;
                    map2 = mapETQUrp3;
                    str12 = refRrn3;
                    str14 = payerLogoUrl3;
                    str13 = timestamp3;
                    transactionStatus = transactionStatus3;
                    pair = pair2;
                    str11 = blntIdentifier3;
                    str7 = str17;
                }
                str23 = str19;
                transactionStatus3 = transactionStatus4;
                String blntIdentifier4 = mY3jR.getBlntIdentifier();
                HashMap mapNyeBEo4 = XbU7b.nyeBEo(mY3jR.getShareReceipt());
                Map mapETQUrp4 = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
                String refRrn4 = mY3jR.getRefRrn();
                String payerLogoUrl4 = mY3jR.getPayerLogoUrl();
                String timestamp4 = mY3jR.getTimestamp();
                bottomSheetList2 = mY3jR.getBottomSheetList();
                if (bottomSheetList2 != null) {
                    z13 = zBooleanValue;
                    t10 = 0;
                } else {
                    z13 = zBooleanValue;
                    t10 = 0;
                }
                objectRef.element = t10;
                Unit unit14 = Unit.INSTANCE;
                z11 = z13;
                str2 = str16;
                str = str23;
                z12 = zBooleanValue2;
                str4 = header;
                map = mapNyeBEo4;
                str6 = string2;
                str10 = txnId2;
                str3 = str18;
                cta = cta4;
                postPaymentSDKUITheme = postPaymentSDKUITheme3;
                map2 = mapETQUrp4;
                str12 = refRrn4;
                str14 = payerLogoUrl4;
                str13 = timestamp4;
                transactionStatus = transactionStatus3;
                pair = pair2;
                str11 = blntIdentifier4;
                str7 = str17;
            } else {
                txnId = details.getRrn();
                str18 = str15;
                string = context2.getString(XR9Xco.mt_post_txn_upi_ref_id);
            }
            str8 = txnId;
            string2 = null;
            String str210 = "SECONDARY_CARD";
            if (zBooleanValue) {
                bottomSheetList3 = details.getBottomSheetList();
                if (bottomSheetList3 != null) {
                    str9 = string;
                } else {
                    str9 = string;
                }
            } else {
                str9 = string;
                if (details.getTimeline() != null) {
                    arrayList2.addAll(details.getTimeline());
                }
                ctasList = details.getCtasList();
                if (ctasList != null) {
                    it2 = ctasList.iterator();
                    CTA ctaEszJ2B0a4 = null;
                    CTA ctaEszJ2B0a5 = null;
                    CTA ctaEszJ2B0a6 = null;
                    while (it2.hasNext()) {
                        Iterator it5 = it2;
                        cTAModelPlugin = (CTAModelPlugin) it2.next();
                        PostPaymentSDKUITheme postPaymentSDKUITheme15 = postPaymentSDKUITheme5;
                        CWlPQz9u.MY3jR mY3jR3 = details;
                        if (!Je.GU39Hcg.c1pvtY(cTAModelPlugin.getDeeplink(), z10)) {
                        }
                        it2 = it5;
                        postPaymentSDKUITheme5 = postPaymentSDKUITheme15;
                        details = mY3jR3;
                    }
                    postPaymentSDKUITheme2 = postPaymentSDKUITheme5;
                    mY3jR = details;
                    Unit unit15 = Unit.INSTANCE;
                    cta4 = ctaEszJ2B0a4;
                    cta5 = ctaEszJ2B0a5;
                    cta3 = ctaEszJ2B0a6;
                }
                String status4 = mY3jR.getStatus();
                String str211 = "getStatus(...)";
                Intrinsics.checkNotNullExpressionValue(status4, "getStatus(...)");
                cta2 = cta5;
                upperCase = status4.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue())) {
                    TransactionStatus transactionStatus13 = TransactionStatus.SUCCESS;
                    PostPaymentSDKUITheme postPaymentSDKUITheme16 = PostPaymentSDKUITheme.UNIFIEDSHEET;
                    transactionStatus4 = transactionStatus13;
                    Pair pair6 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_success), context2.getString(XR9Xco.mt_pay_details_txt));
                    Unit unit16 = Unit.INSTANCE;
                    str19 = "#def6ff";
                    pair2 = pair6;
                    postPaymentSDKUITheme3 = postPaymentSDKUITheme16;
                } else {
                    if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue())) {
                        transactionStatus4 = TransactionStatus.FAILURE;
                        if (zBooleanValue) {
                            String string5 = context2.getString(XR9Xco.mt_post_txn_primary_status_failed);
                            bottomSheetList = mY3jR.getBottomSheetList();
                            if (bottomSheetList != null) {
                                str20 = "";
                            } else {
                                str20 = "";
                            }
                            pair3 = new Pair(string5, str20);
                            postPaymentSDKUITheme4 = PostPaymentSDKUITheme.MINIMILISTIC;
                        } else {
                            transactionStatus4 = transactionStatus4;
                            PostPaymentSDKUITheme postPaymentSDKUITheme17 = PostPaymentSDKUITheme.UNIFIEDCARD;
                            pair3 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_failed), context2.getString(XR9Xco.mt_post_txn_status_failed));
                            postPaymentSDKUITheme4 = postPaymentSDKUITheme17;
                        }
                        Unit unit17 = Unit.INSTANCE;
                        str19 = "#ffebef";
                        postPaymentSDKUITheme3 = postPaymentSDKUITheme4;
                        pair2 = pair3;
                    } else {
                        if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
                            TransactionStatus transactionStatus14 = TransactionStatus.PENDING;
                            PostPaymentSDKUITheme postPaymentSDKUITheme18 = PostPaymentSDKUITheme.UNIFIEDCARD;
                            cta3 = cta3;
                            new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_pending), context2.getString(XR9Xco.mt_post_txn_status_pending));
                            transactionStatus3 = transactionStatus14;
                            postPaymentSDKUITheme3 = postPaymentSDKUITheme18;
                        } else {
                            cta3 = cta3;
                            if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.DEEMED.getValue())) {
                                TransactionStatus transactionStatus15 = TransactionStatus.DEEMED;
                                int i12 = XR9Xco.mt_post_txn_status_processing;
                                new Pair(context2.getString(i12), context2.getString(i12));
                                PostPaymentSDKUITheme postPaymentSDKUITheme19 = PostPaymentSDKUITheme.UNIFIEDCARD;
                                Unit unit18 = Unit.INSTANCE;
                                postPaymentSDKUITheme3 = postPaymentSDKUITheme19;
                                transactionStatus3 = transactionStatus15;
                            } else {
                                Unit unit19 = Unit.INSTANCE;
                                transactionStatus3 = transactionStatus2;
                                postPaymentSDKUITheme3 = postPaymentSDKUITheme2;
                            }
                        }
                        pair2 = null;
                    }
                    String blntIdentifier5 = mY3jR.getBlntIdentifier();
                    HashMap mapNyeBEo5 = XbU7b.nyeBEo(mY3jR.getShareReceipt());
                    Map mapETQUrp5 = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
                    String refRrn5 = mY3jR.getRefRrn();
                    String payerLogoUrl5 = mY3jR.getPayerLogoUrl();
                    String timestamp5 = mY3jR.getTimestamp();
                    bottomSheetList2 = mY3jR.getBottomSheetList();
                    if (bottomSheetList2 != null) {
                        z13 = zBooleanValue;
                        t10 = 0;
                    } else {
                        z13 = zBooleanValue;
                        t10 = 0;
                    }
                    objectRef.element = t10;
                    Unit unit110 = Unit.INSTANCE;
                    z11 = z13;
                    str2 = str16;
                    str = str23;
                    z12 = zBooleanValue2;
                    str4 = header;
                    map = mapNyeBEo5;
                    str6 = string2;
                    str10 = txnId2;
                    str3 = str18;
                    cta = cta4;
                    postPaymentSDKUITheme = postPaymentSDKUITheme3;
                    map2 = mapETQUrp5;
                    str12 = refRrn5;
                    str14 = payerLogoUrl5;
                    str13 = timestamp5;
                    transactionStatus = transactionStatus3;
                    pair = pair2;
                    str11 = blntIdentifier5;
                    str7 = str17;
                }
                str23 = str19;
                transactionStatus3 = transactionStatus4;
                String blntIdentifier6 = mY3jR.getBlntIdentifier();
                HashMap mapNyeBEo6 = XbU7b.nyeBEo(mY3jR.getShareReceipt());
                Map mapETQUrp6 = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
                String refRrn6 = mY3jR.getRefRrn();
                String payerLogoUrl6 = mY3jR.getPayerLogoUrl();
                String timestamp6 = mY3jR.getTimestamp();
                bottomSheetList2 = mY3jR.getBottomSheetList();
                if (bottomSheetList2 != null) {
                    z13 = zBooleanValue;
                    t10 = 0;
                } else {
                    z13 = zBooleanValue;
                    t10 = 0;
                }
                objectRef.element = t10;
                Unit unit111 = Unit.INSTANCE;
                z11 = z13;
                str2 = str16;
                str = str23;
                z12 = zBooleanValue2;
                str4 = header;
                map = mapNyeBEo6;
                str6 = string2;
                str10 = txnId2;
                str3 = str18;
                cta = cta4;
                postPaymentSDKUITheme = postPaymentSDKUITheme3;
                map2 = mapETQUrp6;
                str12 = refRrn6;
                str14 = payerLogoUrl6;
                str13 = timestamp6;
                transactionStatus = transactionStatus3;
                pair = pair2;
                str11 = blntIdentifier6;
                str7 = str17;
            }
            postPaymentSDKUITheme2 = postPaymentSDKUITheme5;
            mY3jR = details;
            cta5 = null;
            cta3 = null;
            cta4 = null;
            String status5 = mY3jR.getStatus();
            String str212 = "getStatus(...)";
            Intrinsics.checkNotNullExpressionValue(status5, "getStatus(...)");
            cta2 = cta5;
            upperCase = status5.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue())) {
                TransactionStatus transactionStatus16 = TransactionStatus.SUCCESS;
                PostPaymentSDKUITheme postPaymentSDKUITheme110 = PostPaymentSDKUITheme.UNIFIEDSHEET;
                transactionStatus4 = transactionStatus16;
                Pair pair7 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_success), context2.getString(XR9Xco.mt_pay_details_txt));
                Unit unit112 = Unit.INSTANCE;
                str19 = "#def6ff";
                pair2 = pair7;
                postPaymentSDKUITheme3 = postPaymentSDKUITheme110;
            } else {
                if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue())) {
                    transactionStatus4 = TransactionStatus.FAILURE;
                    if (zBooleanValue) {
                        String string6 = context2.getString(XR9Xco.mt_post_txn_primary_status_failed);
                        bottomSheetList = mY3jR.getBottomSheetList();
                        if (bottomSheetList != null) {
                            str20 = "";
                        } else {
                            str20 = "";
                        }
                        pair3 = new Pair(string6, str20);
                        postPaymentSDKUITheme4 = PostPaymentSDKUITheme.MINIMILISTIC;
                    } else {
                        transactionStatus4 = transactionStatus4;
                        PostPaymentSDKUITheme postPaymentSDKUITheme111 = PostPaymentSDKUITheme.UNIFIEDCARD;
                        pair3 = new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_failed), context2.getString(XR9Xco.mt_post_txn_status_failed));
                        postPaymentSDKUITheme4 = postPaymentSDKUITheme111;
                    }
                    Unit unit113 = Unit.INSTANCE;
                    str19 = "#ffebef";
                    postPaymentSDKUITheme3 = postPaymentSDKUITheme4;
                    pair2 = pair3;
                } else {
                    if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
                        TransactionStatus transactionStatus17 = TransactionStatus.PENDING;
                        PostPaymentSDKUITheme postPaymentSDKUITheme112 = PostPaymentSDKUITheme.UNIFIEDCARD;
                        cta3 = cta3;
                        new Pair(context2.getString(XR9Xco.mt_post_txn_primary_status_pending), context2.getString(XR9Xco.mt_post_txn_status_pending));
                        transactionStatus3 = transactionStatus17;
                        postPaymentSDKUITheme3 = postPaymentSDKUITheme112;
                    } else {
                        cta3 = cta3;
                        if (Intrinsics.areEqual(upperCase, net.one97.paytm.upi.transaction.common.models.VVpVRy.DEEMED.getValue())) {
                            TransactionStatus transactionStatus18 = TransactionStatus.DEEMED;
                            int i13 = XR9Xco.mt_post_txn_status_processing;
                            new Pair(context2.getString(i13), context2.getString(i13));
                            PostPaymentSDKUITheme postPaymentSDKUITheme113 = PostPaymentSDKUITheme.UNIFIEDCARD;
                            Unit unit114 = Unit.INSTANCE;
                            postPaymentSDKUITheme3 = postPaymentSDKUITheme113;
                            transactionStatus3 = transactionStatus18;
                        } else {
                            Unit unit115 = Unit.INSTANCE;
                            transactionStatus3 = transactionStatus2;
                            postPaymentSDKUITheme3 = postPaymentSDKUITheme2;
                        }
                    }
                    pair2 = null;
                }
                String blntIdentifier7 = mY3jR.getBlntIdentifier();
                HashMap mapNyeBEo7 = XbU7b.nyeBEo(mY3jR.getShareReceipt());
                Map mapETQUrp7 = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
                String refRrn7 = mY3jR.getRefRrn();
                String payerLogoUrl7 = mY3jR.getPayerLogoUrl();
                String timestamp7 = mY3jR.getTimestamp();
                bottomSheetList2 = mY3jR.getBottomSheetList();
                if (bottomSheetList2 != null) {
                    z13 = zBooleanValue;
                    t10 = 0;
                } else {
                    z13 = zBooleanValue;
                    t10 = 0;
                }
                objectRef.element = t10;
                Unit unit116 = Unit.INSTANCE;
                z11 = z13;
                str2 = str16;
                str = str23;
                z12 = zBooleanValue2;
                str4 = header;
                map = mapNyeBEo7;
                str6 = string2;
                str10 = txnId2;
                str3 = str18;
                cta = cta4;
                postPaymentSDKUITheme = postPaymentSDKUITheme3;
                map2 = mapETQUrp7;
                str12 = refRrn7;
                str14 = payerLogoUrl7;
                str13 = timestamp7;
                transactionStatus = transactionStatus3;
                pair = pair2;
                str11 = blntIdentifier7;
                str7 = str17;
            }
            str23 = str19;
            transactionStatus3 = transactionStatus4;
            String blntIdentifier8 = mY3jR.getBlntIdentifier();
            HashMap mapNyeBEo8 = XbU7b.nyeBEo(mY3jR.getShareReceipt());
            Map mapETQUrp8 = XbU7b.eTQUrp(mY3jR.getPaymentSummaryCard());
            String refRrn8 = mY3jR.getRefRrn();
            String payerLogoUrl8 = mY3jR.getPayerLogoUrl();
            String timestamp8 = mY3jR.getTimestamp();
            bottomSheetList2 = mY3jR.getBottomSheetList();
            if (bottomSheetList2 != null) {
                z13 = zBooleanValue;
                t10 = 0;
            } else {
                z13 = zBooleanValue;
                t10 = 0;
            }
            objectRef.element = t10;
            Unit unit117 = Unit.INSTANCE;
            z11 = z13;
            str2 = str16;
            str = str23;
            z12 = zBooleanValue2;
            str4 = header;
            map = mapNyeBEo8;
            str6 = string2;
            str10 = txnId2;
            str3 = str18;
            cta = cta4;
            postPaymentSDKUITheme = postPaymentSDKUITheme3;
            map2 = mapETQUrp8;
            str12 = refRrn8;
            str14 = payerLogoUrl8;
            str13 = timestamp8;
            transactionStatus = transactionStatus3;
            pair = pair2;
            str11 = blntIdentifier8;
            str7 = str17;
        } else {
            str = "#FFF8E1";
            transactionStatus = transactionStatus6;
            postPaymentSDKUITheme = postPaymentSDKUITheme5;
            str2 = null;
            str3 = null;
            pair = null;
            z11 = false;
            cta = null;
            str4 = null;
            name = null;
            str5 = null;
            strCeTXybVl = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
            cta2 = null;
            cta3 = null;
            str10 = null;
            z12 = false;
            str11 = null;
            map = null;
            map2 = null;
            str12 = null;
            str13 = null;
            str14 = null;
        }
        PostPaymentSourceVertical postPaymentSourceVertical = PostPaymentSourceVertical.P2P;
        PPSTxnChannel pPSTxnChannel = PPSTxnChannel.UNKNOWN;
        String str30 = name == null ? "" : name;
        String str31 = str5 == null ? "" : str5;
        String str32 = strCeTXybVl == null ? "" : strCeTXybVl;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String str33 = pair != null ? (String) pair.getFirst() : null;
        String str34 = str3 == null ? "" : str3;
        Collection collection = (Collection) objectRef.element;
        if (collection == null || collection.isEmpty()) {
            String str35 = str4;
            String str36 = pair != null ? (String) pair.getSecond() : null;
            TxnReferenceInfo txnReferenceInfo2 = new TxnReferenceInfo(str8 == null ? "" : str8, str2 == null ? "" : str2, str9 == null ? "" : str9, XbU7b.bsO5Vo(), str6, !TextUtils.isEmpty(str8), str7);
            String str37 = str7;
            if (z11) {
                w7Cnq5 = this;
                arrayListZDWsfFRp = w7Cnq5.ivfTYNl(z10, arrayList, XbU7b.mTWLV(), str37, z11);
            } else {
                w7Cnq5 = this;
                arrayListZDWsfFRp = w7Cnq5.zDWsfFRp(z10, arrayList, XbU7b.mTWLV(), str37, z11);
            }
            arrayListArrayListOf = CollectionsKt.arrayListOf(new TxnMeta(str36, txnReferenceInfo2, arrayListZDWsfFRp, w7Cnq5.zPJpxWz(arrayList2, z11), postPaymentSDKUITheme, null, null, str35, null, null, 864, null));
        } else {
            arrayListArrayListOf = (ArrayList) objectRef.element;
            w7Cnq5 = this;
        }
        return new PostPaymentTransactionUIDataModel(postPaymentSourceVertical, str10, "", str30, "", null, str31, null, null, str32, null, null, strValueOf, true, transactionStatus, null, str, str33, str34, z12, null, arrayListArrayListOf, w7Cnq5.osx7Pl0E(cta, cta2, cta3), null, Boolean.valueOf(z12), null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, pPSTxnChannel, str11, null, null, map, map2, str12, str13, null, str14, null, false, null, null, null, 0, 131125184, null);
    }

    public final Pair qLLw0g(String str, String str2, Context context, boolean z10) {
        if (Intrinsics.areEqual(str2, net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue())) {
            return new Pair(context.getString(XR9Xco.mt_post_txn_primary_status_success), context.getString(XR9Xco.mt_pay_details_txt));
        }
        if (Intrinsics.areEqual(str2, net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue())) {
            if (!z10) {
                return new Pair(context.getString(XR9Xco.mt_post_txn_primary_status_failed), context.getString(XR9Xco.mt_post_txn_status_failed));
            }
            String string = context.getString(XR9Xco.mt_post_txn_primary_status_failed);
            if (str == null) {
                str = "";
            }
            return new Pair(string, str);
        }
        if (Intrinsics.areEqual(str2, net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue())) {
            return new Pair(context.getString(XR9Xco.mt_post_txn_primary_status_pending), context.getString(XR9Xco.mt_post_txn_status_pending));
        }
        if (!Intrinsics.areEqual(str2, net.one97.paytm.upi.transaction.common.models.VVpVRy.DEEMED.getValue())) {
            return new Pair("", "");
        }
        int i10 = XR9Xco.mt_post_txn_status_processing;
        return new Pair(context.getString(i10), context.getString(i10));
    }

    public final ArrayList rjljd6i(ArrayList arrayList, boolean z10) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(eszJ2B0a.eszJ2B0a((CTAModelPlugin) it2.next(), z10));
            }
        }
        return arrayList2;
    }

    public final ArrayList zDWsfFRp(boolean z10, List list, String str, String str2, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            CTA ctaEszJ2B0a = null;
            while (it2.hasNext()) {
                CTAModelPlugin cTAModelPlugin = (CTAModelPlugin) it2.next();
                if (Je.GU39Hcg.c1pvtY(cTAModelPlugin.getDeeplink(), z10)) {
                    if (StringsKt.equals(cTAModelPlugin.getPosition(), "INLINE", true) || StringsKt.equals(cTAModelPlugin.getPosition(), "LINK", true)) {
                        ctaEszJ2B0a = eszJ2B0a.eszJ2B0a(cTAModelPlugin, z11);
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
                    W7Cnq5 w7Cnq5 = eszJ2B0a;
                    PostPaymentCTAType postPaymentCTATypeELbhX59K = w7Cnq5.eLbhX59K(cTAModelPlugin.getType());
                    String deeplink2 = cTAModelPlugin.getDeeplink();
                    String str3 = deeplink2 != null ? deeplink2 : "";
                    PostPaymentCTATheme postPaymentCTAThemeAXYSYCVY = w7Cnq5.aXYSYCVY(cTAModelPlugin.getType(), z11);
                    String position = cTAModelPlugin.getPosition();
                    if (position == null) {
                        position = Ac.RFQ3AA8.GTM_EVENT_LABEL_ACCOUNT_TYPE_SECONDARY;
                    }
                    arrayList.add(new MetaInfo(title, new CTA(deeplink, label, postPaymentCTATypeELbhX59K, str3, postPaymentCTAThemeAXYSYCVY, position, null, null, 192, null)));
                }
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(0, new MetaInfo(str, ctaEszJ2B0a));
                } else if (str2 != null) {
                    arrayList.add(0, new MetaInfo(str2, ctaEszJ2B0a));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final ArrayList zPJpxWz(ArrayList arrayList, boolean z10) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                PassbookTimeline passbookTimeline = (PassbookTimeline) it2.next();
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
                W7Cnq5 w7Cnq5 = eszJ2B0a;
                arrayList2.add(new Timeline(imageurl, title, str, w7Cnq5.rjljd6i(passbookTimeline.getCtas(), z10), w7Cnq5.oZ7qYn(passbookTimeline.getNodeStatus())));
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }
}
