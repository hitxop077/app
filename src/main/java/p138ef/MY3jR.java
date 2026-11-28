package p138ef;

import Vn.Bak36;
import Vn.Eu8HaRy;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.content.Context;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.moneytransfer.eas.model.UpiPluginBankHealthAccount;
import net.one97.paytm.moneytransfer.eas.model.UpiPluginBankHealthMsgInfo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.CampaignInfo;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.UvR31Td;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.MTSenderDisplayInfo;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p012a8.QSF.unxpZGuGQEiNMG;
import p199gf.NUIvmoc;
import p713xf.XbU7b;
import p751yo.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements LNd998w {
    public final String aXYSYCVY;
    public boolean dUI84;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public boolean osx7Pl0E;
    public final String zDWsfFRp;

    public MY3jR(Context context, String category, String screenName, String verticalId, String str, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.eszJ2B0a = context;
        this.aXYSYCVY = category;
        this.eLbhX59K = screenName;
        this.zDWsfFRp = verticalId;
        this.ivfTYNl = str;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
    }

    public static /* synthetic */ void nCkWf(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            str6 = null;
        }
        if ((i10 & 64) != 0) {
            str7 = null;
        }
        if ((i10 & 128) != 0) {
            str8 = null;
        }
        if ((i10 & 256) != 0) {
            str9 = Eu8HaRy.eszJ2B0a.myMyVU();
        }
        mY3jR.yeAakhkZ(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    @Override // p138ef.LNd998w
    public void aNB31q() {
        new AnalyticsEventBuilder("Back Confirmation Shown").action(ZbNvtLI.eszJ2B0a.ciOei64V()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void aXYSYCVY(String txnType) {
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        new AnalyticsEventBuilder("Cashier page p2p p2m pulse").action(ZbNvtLI.eszJ2B0a.lHvFAKOX()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, txnType).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void ajI4U(String str) {
        new AnalyticsEventBuilder("User clicks on CTA on error bottom sheet").action(ZbNvtLI.eszJ2B0a.mlp5Ez()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void akPTh9t(String imageLoadedVia) {
        Intrinsics.checkNotNullParameter(imageLoadedVia, "imageLoadedVia");
        new AnalyticsEventBuilder("Merchant logo is visible on EAS").action(ZbNvtLI.eszJ2B0a.mC5zBiS2()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(0, imageLoadedVia).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void asrpyB(String str, String str2, String str3) {
        new AnalyticsEventBuilder("Alert Interaction").action(ZbNvtLI.eszJ2B0a.rtIwDL()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).label(2, str2).label(3, str3).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void ax4dV() {
        new AnalyticsEventBuilder("Process kill recovery attempted - CL callback polling started").action(ZbNvtLI.eszJ2B0a.rhd4zG()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void bJd1xA(PaymentBaseClass paymentBaseClass, String position, boolean z10) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(position, "position");
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        Map sourceInstruments = instrumentData != null ? instrumentData.getSourceInstruments() : null;
        int i10 = 0;
        if (sourceInstruments != null) {
            for (Map.Entry entry : sourceInstruments.entrySet()) {
                if (StringsKt.equals(((PaymentInstrumentItem) entry.getValue()).getPaymentType(), UvR31Td.PAYMENT_TYPE_UPI.getType(), true)) {
                    i10++;
                }
            }
        }
        new AnalyticsEventBuilder("user clicks on add bank").action(ZbNvtLI.eszJ2B0a.b4iD7lts()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, position).label(2, z10 ? PYiNAdIe.eszJ2B0a.ucHdsF6K() : i10 > 0 ? PYiNAdIe.eszJ2B0a.ntbC2Y() : PYiNAdIe.eszJ2B0a.ooeq5BJc()).label(3, String.valueOf(i10)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void baBvqf(PaymentInstrumentItem itemClicked, List list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(itemClicked, "itemClicked");
        Object obj = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                UpiPluginBankHealthAccount upiPluginBankHealthAccount = (UpiPluginBankHealthAccount) obj2;
                UpiPluginBankHealthMsgInfo msgInfo = upiPluginBankHealthAccount.getMsgInfo();
                if (!Intrinsics.areEqual(msgInfo != null ? msgInfo.getType() : null, "SENDER_BANK_HEALTH_RED")) {
                    UpiPluginBankHealthMsgInfo msgInfo2 = upiPluginBankHealthAccount.getMsgInfo();
                    if (Intrinsics.areEqual(msgInfo2 != null ? msgInfo2.getType() : null, "RECEIVER_BANK_HEALTH_RED")) {
                    }
                }
                arrayList.add(obj2);
            }
        } else {
            arrayList = null;
        }
        if (list != null) {
            arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (Intrinsics.areEqual(((UpiPluginBankHealthAccount) obj3).getStatus(), "ENABLED")) {
                    arrayList2.add(obj3);
                }
            }
        } else {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            for (Object obj4 : arrayList2) {
                if (Intrinsics.areEqual(((UpiPluginBankHealthAccount) obj4).getIfsc(), itemClicked.getIfsc())) {
                    obj = obj4;
                    break;
                }
            }
            obj = (UpiPluginBankHealthAccount) obj;
        }
        boolean z10 = obj != null;
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("refresh cta response").action(ZbNvtLI.eszJ2B0a.gqm6ckrZ()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        String str = "0";
        if (arrayList == null || (string = Integer.valueOf(arrayList.size()).toString()) == null) {
            string = "0";
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(1, string).label(2, z10 ? PYiNAdIe.eszJ2B0a.ntbC2Y() : PYiNAdIe.eszJ2B0a.ucHdsF6K());
        if (arrayList2 != null && (string2 = Integer.valueOf(arrayList2.size()).toString()) != null) {
            str = string2;
        }
        analyticsEventBuilderLabel.label(3, str).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void bsO5Vo() {
        new AnalyticsEventBuilder("user clicks on add card").screenName(this.eLbhX59K).category(this.aXYSYCVY).action(ZbNvtLI.eszJ2B0a.o1ATe()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void bzHsCEa(PaymentBaseClass paymentBaseClass, String amount, boolean z10) {
        String strNtbC2Y;
        String label;
        PaymentInstrumentItem selectedSenderInstrument;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(amount, "amount");
        if (this.osx7Pl0E) {
            strNtbC2Y = PYiNAdIe.eszJ2B0a.gJxKGyhj();
        } else {
            strNtbC2Y = z10 ? PYiNAdIe.eszJ2B0a.ntbC2Y() : PYiNAdIe.eszJ2B0a.ucHdsF6K();
        }
        if (paymentBaseClass instanceof CollectPaymentModelClass) {
            label = ((CollectPaymentModelClass) paymentBaseClass).getSource();
        } else {
            LNd998w tracker = paymentBaseClass.getTracker();
            label = tracker != null ? tracker.getLabel(5) : null;
        }
        AnalyticsEventBuilder analyticsEventBuilder = new AnalyticsEventBuilder("Proceed Clicked When Two Step Is Enabled");
        Bak36 bak36 = Bak36.eszJ2B0a;
        String strOyaOvpOs = bak36.oyaOvpOs();
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilder.addEvent(strOyaOvpOs, (instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPspName()).action(ZbNvtLI.eszJ2B0a.dOa1Vk()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, amount).label(3, strNtbC2Y);
        LNd998w tracker2 = paymentBaseClass.getTracker();
        AnalyticsEventBuilder analyticsEventBuilderLabel2 = analyticsEventBuilderLabel.label(4, tracker2 != null ? tracker2.getLabel(4) : null).label(5, label).label(6, jQ1un5PA(this.aXYSYCVY, paymentBaseClass, paymentBaseClass.getTracker()));
        String strRtsRj = bak36.rtsRj();
        ReceiverData receiverData = paymentBaseClass.getReceiverData();
        AnalyticsEventBuilder analyticsEventBuilderAddEvent = analyticsEventBuilderLabel2.addEvent(strRtsRj, receiverData != null ? Intrinsics.areEqual(receiverData.getIsDataUpdatedByValAdd(), Boolean.TRUE) : false ? "yes" : "no");
        String strOyaOvpOs2 = bak36.oyaOvpOs();
        ReceiverData receiverData2 = paymentBaseClass.getReceiverData();
        analyticsEventBuilderAddEvent.addEvent(strOyaOvpOs2, receiverData2 != null ? Intrinsics.areEqual(receiverData2.getIsDataUpdatedByClientCache(), Boolean.TRUE) : false ? "yes" : "no").logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void c1pvtY(String vpa, String status, Boolean bool, String str, String str2) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("Validate Success").action(ZbNvtLI.eszJ2B0a.cCskHr()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, status).label(2, bool != null ? bool.toString() : null).label(4, str).label(5, str2).label(6, vpa).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void cNOKsX() {
        new AnalyticsEventBuilder("Dead click on calculator, that is the first dead click , plus button clicked without any number").action(ZbNvtLI.eszJ2B0a.m6vg7Z2j()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void cSo0B(String str, List list) {
        String strJoinToString$default;
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("refresh cta clicked").action(ZbNvtLI.eszJ2B0a.nLAgXRtO()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str);
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            strJoinToString$default = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String ifsc = ((PaymentInstrumentItem) it2.next()).getIfsc();
                if (ifsc != null) {
                    arrayList.add(ifsc);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
        }
        analyticsEventBuilderLabel.label(2, strJoinToString$default).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void ceTXybVl(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("add cc successful").screenName(this.eLbhX59K).category(this.aXYSYCVY).action(ZbNvtLI.eszJ2B0a.uVuh9VFA()).label(1, status).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void cn2fu(double d10) {
        new AnalyticsEventBuilder("Balance should be recorded whenever we show balance for any instrument on cashier page").action(ZbNvtLI.eszJ2B0a.duWev1h()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, PYiNAdIe.eszJ2B0a.p8U3urI()).label(2, hFmLjv(d10)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void d3penA(boolean z10, String str, boolean z11, String str2, String str3) {
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("Alert Bottomsheet Shown").action(ZbNvtLI.eszJ2B0a.bAWPvA()).category(this.aXYSYCVY).screenName(this.eLbhX59K).value(str3).label(1, z10 ? PYiNAdIe.eszJ2B0a.dP3Vd() : PYiNAdIe.eszJ2B0a.nZd4AE()).label(3, str);
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        analyticsEventBuilderLabel.label(4, z11 ? pYiNAdIe.aQeOwm2D() : pYiNAdIe.owhAmkM()).label(5, str2).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void dUI84(String reason, String errorCode, String apiErrorCode) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(apiErrorCode, "apiErrorCode");
        new AnalyticsEventBuilder("Pin Aborted").action(ZbNvtLI.eszJ2B0a.xK57Pq()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, reason).label(2, errorCode).label(3, apiErrorCode).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void dhljW(String status, String str, String str2, long j10) {
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("PMS Instruments received in fallback").action(ZbNvtLI.eszJ2B0a.wh4NEL()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, status).label(3, str).label(2, str2).label(4, String.valueOf(j10)).label(5, Gyx10a.eszJ2B0a.gA0EO((int) (j10 / ((long) 1000)))).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void e13FQ6(boolean z10, boolean z11) {
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("Device binding for wallet and postpaid txns").action(ZbNvtLI.eszJ2B0a.ds7V5l()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, z10 ? PYiNAdIe.eszJ2B0a.tgls5xml() : PYiNAdIe.eszJ2B0a.mbFAeip());
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        analyticsEventBuilderLabel.label(2, pYiNAdIe.p8U3urI()).label(3, z11 ? pYiNAdIe.b8TYR() : pYiNAdIe.u0DzFNGd()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void eImdmIyv() {
        new AnalyticsEventBuilder("User invoked profile fallback").action(ZbNvtLI.eszJ2B0a.ucH1C()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void eLbhX59K(String instrument) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        new AnalyticsEventBuilder("App shield bottomsheet shown").action(ZbNvtLI.eszJ2B0a.tIhTLZm1()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, instrument).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void eTQUrp(PaymentBaseClass paymentBaseClass, String ctaStyle) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("Pay CTA Clicked").action(ZbNvtLI.eszJ2B0a.ubdQqMyP()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).label(2, ctaStyle).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void egsKh(int i10) {
        new AnalyticsEventBuilder("Amount is calculated (that is the amount is a summation of the calculator string)").action(ZbNvtLI.eszJ2B0a.rBh3F()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, String.valueOf(i10)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    public final String elpzZmY(long j10) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - j10) / ((long) 1000);
        if (jCurrentTimeMillis < 3) {
            return "less than 3 sec";
        }
        if (jCurrentTimeMillis < 5) {
            return "less than 5 sec";
        }
        if (jCurrentTimeMillis < 10) {
            return "less than 10 sec";
        }
        if (jCurrentTimeMillis < 20) {
            return "less than 20 sec";
        }
        if (jCurrentTimeMillis < 30) {
            return "less than 30 sec";
        }
        return jCurrentTimeMillis < 60 ? "less than 1 min" : "greater than 1 min";
    }

    @Override // p138ef.LNd998w
    public void eszJ2B0a(String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("postpaid disabled reason").action(ZbNvtLI.eszJ2B0a.q8NbyM()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, source);
        if (str == null) {
            str = "";
        }
        analyticsEventBuilderLabel.label(2, str).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void f4bPf(String str, String str2) {
        new AnalyticsEventBuilder("User Closes Error Bottom Sheet").action(ZbNvtLI.eszJ2B0a.nQsEPV5B()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).label(2, str2).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void fIz14cTt() {
        new AnalyticsEventBuilder("User enters calculator (first time plus click)").action(ZbNvtLI.eszJ2B0a.kMsy29Bg()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void fk0tr(String str) {
        new AnalyticsEventBuilder("when a campaign is updated in app cache").action(ZbNvtLI.eszJ2B0a.wPa3aKv()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(2, str).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void gA0EO(CampaignInfo campaignInfo, String str, Long l10) {
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        new AnalyticsEventBuilder("Campaign h5 flux event received").action(ZbNvtLI.eszJ2B0a.o9Sy5U()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(2, campaignInfo.getId()).label(3, campaignInfo.getRedirectionDeeplink()).label(4, campaignInfo.getResetTimeInHrs()).label(5, str).label(6, l10 != null ? String.valueOf(System.currentTimeMillis() - l10.longValue()) : null).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void gGesuy64() {
        new AnalyticsEventBuilder("User closes calculator by clicking on backspace").action(ZbNvtLI.eszJ2B0a.d10oaU30()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void gOqrBax(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Long eventStartTime = ((ScanPaymentModelClass) paymentBaseClass).getEventStartTime();
        if (eventStartTime != null) {
            new AnalyticsEventBuilder("scan time").action(ZbNvtLI.eszJ2B0a.sIewS()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(2, String.valueOf(System.currentTimeMillis() - eventStartTime.longValue())).logMoneyTransferEvent(this.eszJ2B0a);
        }
    }

    @Override // p138ef.LNd998w
    public void gbFHS2() {
        new AnalyticsEventBuilder("Pin Success").action(ZbNvtLI.eszJ2B0a.qkT1Yev()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void h50zL1N(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("EAS intent auto-click redirected to auth").action(ZbNvtLI.eszJ2B0a.beUusN9Z()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    public final String hFmLjv(double d10) {
        if (d10 == 0.0d) {
            return "0";
        }
        if (0.0d <= d10 && d10 <= 1.0d) {
            return "0-1";
        }
        if (1.0d <= d10 && d10 <= 10.0d) {
            return "1-10";
        }
        if (11.0d <= d10 && d10 <= 50.0d) {
            return "11-50";
        }
        if (51.0d > d10 || d10 > 100.0d) {
            return (101.0d > d10 || d10 > 200.0d) ? "200+" : "101-200";
        }
        return "51-100";
    }

    @Override // p138ef.LNd998w
    public void hOK23P5(PaymentBaseClass paymentBaseClass, String str, String segmentTimeout, String amount, boolean z10) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(segmentTimeout, "segmentTimeout");
        Intrinsics.checkNotNullParameter(amount, "amount");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("Pay Clicked SuccessFully").action(ZbNvtLI.eszJ2B0a.uaWRkESX()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).label(2, String.valueOf(z10)).label(3, str).label(4, segmentTimeout);
        ReceiverData receiverData = paymentBaseClass.getReceiverData();
        AnalyticsEventBuilder analyticsEventBuilderLabel2 = analyticsEventBuilderLabel.label(5, receiverData != null ? Intrinsics.areEqual(receiverData.getIsDataUpdatedByValAdd(), Boolean.TRUE) : false ? "yes" : "no").label(6, jQ1un5PA(this.aXYSYCVY, paymentBaseClass, paymentBaseClass.getTracker()));
        String strOyaOvpOs = Bak36.eszJ2B0a.oyaOvpOs();
        ReceiverData receiverData2 = paymentBaseClass.getReceiverData();
        analyticsEventBuilderLabel2.addEvent(strOyaOvpOs, receiverData2 != null ? Intrinsics.areEqual(receiverData2.getIsDataUpdatedByClientCache(), Boolean.TRUE) : false ? "yes" : "no").value(amount).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void htsFy(String str, String str2, String str3, String str4) {
        new AnalyticsEventBuilder("ARQC error").action(ZbNvtLI.eszJ2B0a.yNamUCt()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).label(2, str2).label(3, str3).label(4, str4).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void iQPti(Pair pair) {
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("API onError").action(ZbNvtLI.eszJ2B0a.jq5Vp9()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        analyticsEventBuilderScreenName.label(1, pYiNAdIe.tgls5xml()).label(5, pair != null ? (String) pair.getFirst() : null).label(3, pair != null ? (String) pair.getSecond() : null).label(4, pYiNAdIe.ucHdsF6K()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void ivfTYNl(boolean z10, boolean z11) {
        new AnalyticsEventBuilder("BioAuth changed via HSS").action(ZbNvtLI.eszJ2B0a.yUyMZu()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, String.valueOf(z10)).label(2, String.valueOf(z11)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    public void ixFdeR(PaymentBaseClass paymentBaseClass, String str) {
        int i10;
        int i11;
        int i12;
        PaymentInstrumentItem selectedSenderInstrument;
        Map sourceInstruments;
        Collection collectionValues;
        PaymentInstrumentItem selectedSenderInstrument2;
        PaymentInstrumentItem selectedReceiverInstrument;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        String bioAuthRef = null;
        String strU4hrVG5i = paymentBaseClass instanceof CollectPaymentModelClass ? ((CollectPaymentModelClass) paymentBaseClass).getSource() : null;
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("EAS ScreeN Rendered").action(ZbNvtLI.eszJ2B0a.eXYOA()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedReceiverInstrument() : null));
        HashMap extendedInfo = paymentBaseClass.getExtendedInfo();
        AnalyticsEventBuilder analyticsEventBuilderLabel2 = analyticsEventBuilderLabel.label(2, extendedInfo != null ? (String) extendedInfo.getOrDefault("combinationRequestId", null) : null).label(3, pjLCAo(paymentBaseClass));
        LNd998w tracker = paymentBaseClass.getTracker();
        AnalyticsEventBuilder analyticsEventBuilderLabel3 = analyticsEventBuilderLabel2.label(4, tracker != null ? tracker.getLabel(4) : null);
        if (strU4hrVG5i == null || StringsKt.isBlank(strU4hrVG5i)) {
            LNd998w tracker2 = paymentBaseClass.getTracker();
            strU4hrVG5i = tracker2 != null ? tracker2.getLabel(5) : null;
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel4 = analyticsEventBuilderLabel3.label(5, strU4hrVG5i).label(6, jQ1un5PA(this.aXYSYCVY, paymentBaseClass, paymentBaseClass.getTracker()));
        InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
        String bankLogoUrl = (instrumentData2 == null || (selectedReceiverInstrument = instrumentData2.getSelectedReceiverInstrument()) == null) ? null : selectedReceiverInstrument.getBankLogoUrl();
        analyticsEventBuilderLabel4.value((bankLogoUrl == null || StringsKt.isBlank(bankLogoUrl)) ? PYiNAdIe.eszJ2B0a.ucHdsF6K() : PYiNAdIe.eszJ2B0a.ntbC2Y()).logMoneyTransferEvent(this.eszJ2B0a);
        InstrumentData instrumentData3 = paymentBaseClass.getInstrumentData();
        Map sourceInstruments2 = instrumentData3 != null ? instrumentData3.getSourceInstruments() : null;
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        String strUcHdsF6K = pYiNAdIe.ucHdsF6K();
        String strUcHdsF6K2 = pYiNAdIe.ucHdsF6K();
        int i13 = 0;
        if (sourceInstruments2 != null) {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            for (Map.Entry entry : sourceInstruments2.entrySet()) {
                PaymentInstrumentItem paymentInstrumentItem = (PaymentInstrumentItem) entry.getValue();
                String paymentType = paymentInstrumentItem.getPaymentType();
                UvR31Td uvR31Td = UvR31Td.PAYMENT_TYPE_UPI;
                if (StringsKt.equals(paymentType, uvR31Td.getType(), true)) {
                    i10++;
                }
                if (StringsKt.equals(paymentInstrumentItem.getPaymentType(), uvR31Td.getType(), true) && !StringsKt.equals$default(paymentInstrumentItem.getPaymentMode(), "UPI_LITE", false, 2, null) && !StringsKt.equals$default(paymentInstrumentItem.getPaymentMode(), "UPI_CC", false, 2, null) && !StringsKt.equals$default(paymentInstrumentItem.getAccountType(), "CREDITLINE", false, 2, null)) {
                    i11++;
                }
                if (StringsKt.equals$default(paymentInstrumentItem.getPaymentMode(), "UPI_CC", false, 2, null)) {
                    i12++;
                }
                if (StringsKt.equals$default(paymentInstrumentItem.getPaymentMode(), "UPI_LITE", false, 2, null)) {
                    strUcHdsF6K = PYiNAdIe.eszJ2B0a.ntbC2Y();
                }
            }
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        AnalyticsEventBuilder analyticsEventBuilder = new AnalyticsEventBuilder("EAS ScreeN Rendered");
        ZbNvtLI zbNvtLI = ZbNvtLI.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderScreenName2 = analyticsEventBuilder.action(zbNvtLI.kStsjK()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData4 = paymentBaseClass.getInstrumentData();
        AnalyticsEventBuilder analyticsEventBuilderLabel5 = analyticsEventBuilderScreenName2.label(1, rxiMtKDl(instrumentData4 != null ? instrumentData4.getSelectedSenderInstrument() : null)).label(2, String.valueOf(i10)).label(3, String.valueOf(i11)).label(4, String.valueOf(i12)).label(5, strUcHdsF6K).label(6, strUcHdsF6K2);
        InstrumentData instrumentData5 = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderLabel5.value((instrumentData5 == null || (selectedSenderInstrument2 = instrumentData5.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getBankName()).logMoneyTransferEvent(this.eszJ2B0a);
        AnalyticsEventBuilder analyticsEventBuilderLabel6 = new AnalyticsEventBuilder("EAS ScreeN Rendered").action(zbNvtLI.izYke()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).label(2, String.valueOf(i10)).label(3, String.valueOf(i11)).label(4, String.valueOf(i12));
        InstrumentData instrumentData6 = paymentBaseClass.getInstrumentData();
        if (instrumentData6 != null && (sourceInstruments = instrumentData6.getSourceInstruments()) != null && (collectionValues = sourceInstruments.values()) != null) {
            Collection collection = collectionValues;
            if (!collection.isEmpty()) {
                Iterator it2 = collection.iterator();
                int i14 = 0;
                while (it2.hasNext()) {
                    String bioAuthRef2 = ((PaymentInstrumentItem) it2.next()).getBioAuthRef();
                    if (!(bioAuthRef2 == null || bioAuthRef2.length() == 0) && (i14 = i14 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i13 = i14;
            }
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel7 = analyticsEventBuilderLabel6.label(5, String.valueOf(i13));
        InstrumentData instrumentData7 = paymentBaseClass.getInstrumentData();
        if (instrumentData7 != null && (selectedSenderInstrument = instrumentData7.getSelectedSenderInstrument()) != null) {
            bioAuthRef = selectedSenderInstrument.getBioAuthRef();
        }
        analyticsEventBuilderLabel7.label(6, (bioAuthRef == null || StringsKt.isBlank(bioAuthRef)) ? PYiNAdIe.eszJ2B0a.hebmIOk() : PYiNAdIe.eszJ2B0a.tcDqrv()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void jAM6dcNA(long j10, long j11, long j12, String renderType, long j13, boolean z10, boolean z11, long j14) {
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        String strAXYSYCVY = XbU7b.aXYSYCVY(j10);
        String strAXYSYCVY2 = XbU7b.aXYSYCVY(j14);
        String strAXYSYCVY3 = j12 != 0 ? XbU7b.aXYSYCVY(j12) : "-1";
        String strAXYSYCVY4 = j11 != 0 ? XbU7b.aXYSYCVY(j11) : "-1";
        String strGA0EO = Gyx10a.eszJ2B0a.gA0EO((int) (j13 / ((long) 1000)));
        AnalyticsEventBuilder analyticsEventBuilder = new AnalyticsEventBuilder("EAS Performance log");
        ZbNvtLI zbNvtLI = ZbNvtLI.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderValue = analyticsEventBuilder.action(zbNvtLI.sBDQw()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, strAXYSYCVY).label(2, strAXYSYCVY2).label(3, strAXYSYCVY3).label(4, strAXYSYCVY4).label(5, strGA0EO).label(6, renderType).value(z10 ? "localTimeExecuted" : "localTimeNotExecuted");
        Bak36 bak36 = Bak36.eszJ2B0a;
        analyticsEventBuilderValue.addEvent(bak36.rtsRj(), z11 ? "prehit" : "nonPrehit").logMoneyTransferEvent(this.eszJ2B0a);
        new AnalyticsEventBuilder("EAS Performance log").action(zbNvtLI.t7ntMvl6()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, String.valueOf(j10)).label(2, String.valueOf(j14)).label(3, j12 != 0 ? String.valueOf(j12) : "-1").label(4, j11 != 0 ? String.valueOf(j11) : "-1").label(5, String.valueOf(j13)).label(6, renderType).value(z10 ? "localTimeExecuted" : "localTimeNotExecuted").addEvent(bak36.rtsRj(), z11 ? "prehit" : "nonPrehit").logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void jNLC3lHE(boolean z10, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        new AnalyticsEventBuilder("VPA creation consent shown").category(this.aXYSYCVY).screenName(this.eLbhX59K).action(ZbNvtLI.eszJ2B0a.jx8RG()).label(1, z10 ? PYiNAdIe.eszJ2B0a.mllOPx() : PYiNAdIe.eszJ2B0a.pssTvWN()).label(2, reason).logMoneyTransferEvent(this.eszJ2B0a);
    }

    public final String jQ1un5PA(String str, PaymentBaseClass paymentBaseClass, LNd998w lNd998w) {
        String receiverVPA;
        Eu8HaRy eu8HaRy = Eu8HaRy.eszJ2B0a;
        if (!Intrinsics.areEqual(str, eu8HaRy.egsKh()) && !Intrinsics.areEqual(str, eu8HaRy.jdF33N()) && !Intrinsics.areEqual(str, eu8HaRy.sgXstV())) {
            if (lNd998w != null) {
                return lNd998w.getLabel(6);
            }
            return null;
        }
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        if (instrumentData != null && (receiverVPA = instrumentData.getReceiverVPA()) != null) {
            return receiverVPA;
        }
        if (lNd998w != null) {
            return lNd998w.getLabel(6);
        }
        return null;
    }

    @Override // p138ef.LNd998w
    public void jdF33N(String message, String typeOfMessage) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(typeOfMessage, "typeOfMessage");
        new AnalyticsEventBuilder("cross click").action(ZbNvtLI.eszJ2B0a.q4v0tnx()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, message).label(3, typeOfMessage).logMoneyTransferEvent(this.eszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    @Override // p138ef.LNd998w
    public void jwHWK(PaymentBaseClass paymentBaseClass, boolean z10) {
        String strUcHdsF6K;
        String strUcHdsF6K2;
        String label;
        LNd998w tracker;
        String label2;
        Map<String, String> extraInfo;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        PaymentData paymentData = paymentBaseClass.getPaymentData();
        String str = null;
        String amountInString = paymentData != null ? paymentData.getAmountInString() : null;
        if (amountInString == null) {
            strUcHdsF6K = PYiNAdIe.eszJ2B0a.ucHdsF6K();
        } else {
            if (StringsKt.isBlank(amountInString)) {
                amountInString = null;
            }
            if (amountInString == null) {
                strUcHdsF6K = PYiNAdIe.eszJ2B0a.ucHdsF6K();
            } else {
                strUcHdsF6K = !z10 ? PYiNAdIe.eszJ2B0a.r4LY0evH() : PYiNAdIe.eszJ2B0a.zTPJA();
                if (strUcHdsF6K == null) {
                    strUcHdsF6K = PYiNAdIe.eszJ2B0a.ucHdsF6K();
                }
            }
        }
        PaymentData paymentData2 = paymentBaseClass.getPaymentData();
        String notes = paymentData2 != null ? paymentData2.getNotes() : null;
        if (notes == null || notes.length() == 0) {
            strUcHdsF6K2 = PYiNAdIe.eszJ2B0a.ucHdsF6K();
        } else {
            ExtraDataPlugin extraData = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            strUcHdsF6K2 = (extraData == null || !extraData.isCommentEditable()) ? PYiNAdIe.eszJ2B0a.zTPJA() : PYiNAdIe.eszJ2B0a.r4LY0evH();
        }
        if (paymentBaseClass instanceof CollectPaymentModelClass) {
            label = ((CollectPaymentModelClass) paymentBaseClass).getSource();
        } else {
            LNd998w tracker2 = paymentBaseClass.getTracker();
            String label3 = tracker2 != null ? tracker2.getLabel(5) : null;
            label = (label3 == null || label3.length() == 0 || (tracker = paymentBaseClass.getTracker()) == null) ? null : tracker.getLabel(5);
        }
        String str2 = this.aXYSYCVY;
        Eu8HaRy eu8HaRy = Eu8HaRy.eszJ2B0a;
        if (Intrinsics.areEqual(str2, eu8HaRy.egsKh()) || Intrinsics.areEqual(str2, eu8HaRy.jdF33N()) || Intrinsics.areEqual(str2, eu8HaRy.sgXstV())) {
            InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
            if (instrumentData == null || (label2 = instrumentData.getReceiverVPA()) == null) {
                LNd998w tracker3 = paymentBaseClass.getTracker();
                if (tracker3 != null) {
                    label2 = tracker3.getLabel(6);
                } else {
                    label2 = null;
                }
            }
        } else {
            LNd998w tracker4 = paymentBaseClass.getTracker();
            if (tracker4 != null) {
                label2 = tracker4.getLabel(6);
            } else {
                label2 = null;
            }
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("EAS Is open").action(ZbNvtLI.eszJ2B0a.qwNwr2s()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(2, strUcHdsF6K).label(3, strUcHdsF6K2);
        LNd998w tracker5 = paymentBaseClass.getTracker();
        AnalyticsEventBuilder analyticsEventBuilderLabel2 = analyticsEventBuilderLabel.label(4, tracker5 != null ? tracker5.getLabel(4) : null).label(5, label).label(6, label2);
        LNd998w tracker6 = paymentBaseClass.getTracker();
        if (tracker6 != null && (extraInfo = tracker6.getExtraInfo()) != null) {
            str = extraInfo.get("p2mt_source");
        }
        analyticsEventBuilderLabel2.value(str).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void k1RnCK1W(PaymentBaseClass paymentBaseClass, boolean z10, boolean z11, String str, Pair pair, boolean z12) {
        String strNtbC2Y;
        String strNtbC2Y2;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        if (this.osx7Pl0E) {
            strNtbC2Y = PYiNAdIe.eszJ2B0a.gJxKGyhj();
        } else {
            strNtbC2Y = z10 ? PYiNAdIe.eszJ2B0a.ntbC2Y() : PYiNAdIe.eszJ2B0a.ucHdsF6K();
        }
        if (this.dUI84) {
            strNtbC2Y2 = PYiNAdIe.eszJ2B0a.gJxKGyhj();
        } else {
            strNtbC2Y2 = z11 ? PYiNAdIe.eszJ2B0a.ntbC2Y() : PYiNAdIe.eszJ2B0a.ucHdsF6K();
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("user clicks on back arrow on EAS").action(ZbNvtLI.eszJ2B0a.kJtkA()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, "").label(2, strNtbC2Y).label(3, strNtbC2Y2).label(4, str).label(5, pair != null ? (String) pair.getFirst() : null).label(6, pair != null ? (String) pair.getSecond() : null);
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        analyticsEventBuilderLabel.value(z12 ? pYiNAdIe.xYodmQ85() : pYiNAdIe.vV87N()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    public final String k85yoboL(PaymentBaseClass paymentBaseClass) {
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        Map sourceInstruments = instrumentData != null ? instrumentData.getSourceInstruments() : null;
        ArrayList arrayList = new ArrayList();
        if (sourceInstruments != null) {
            Iterator it2 = sourceInstruments.entrySet().iterator();
            while (it2.hasNext()) {
                String strRxiMtKDl = rxiMtKDl((PaymentInstrumentItem) ((Map.Entry) it2.next()).getValue());
                if (!Intrinsics.areEqual(strRxiMtKDl, "UPI_NEW_INSTRUMENT_ADDITION") && !Intrinsics.areEqual(strRxiMtKDl, "UPI_ONBOARDING")) {
                    arrayList.add(strRxiMtKDl);
                }
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    @Override // p138ef.LNd998w
    public void kOOHmYh(boolean z10, boolean z11, boolean z12, boolean z13) {
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("User click on pay button for wallet instrument").action(ZbNvtLI.eszJ2B0a.pLtJR()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, z13 ? PYiNAdIe.eszJ2B0a.fxOlW3() : PYiNAdIe.eszJ2B0a.eBAmV5()).label(2, z10 ? PYiNAdIe.eszJ2B0a.kXjdq() : PYiNAdIe.eszJ2B0a.mdS92mg()).label(3, z11 ? PYiNAdIe.eszJ2B0a.b8TYR() : PYiNAdIe.eszJ2B0a.u0DzFNGd());
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        analyticsEventBuilderLabel.label(4, z12 ? pYiNAdIe.pbChm() : pYiNAdIe.rDTPR()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void m7KrVcu(PaymentBaseClass paymentBaseClass, boolean z10, String reason, int i10) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(reason, "reason");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("EAS intent auto-click eligibility evaluated").action(ZbNvtLI.eszJ2B0a.oLd0jsRV()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).label(2, String.valueOf(z10)).label(3, reason).label(4, String.valueOf(i10)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void mK94T(String variantTag, String str) {
        Intrinsics.checkNotNullParameter(variantTag, "variantTag");
        nCkWf(this, "BioAuth bottomsheet initiated", ZbNvtLI.eszJ2B0a.wsyZI(), "tpap_enter_amount_screen", variantTag, str, null, null, null, this.aXYSYCVY, 224, null);
    }

    @Override // p138ef.LNd998w
    public void mTWLV(boolean z10) {
        new AnalyticsEventBuilder("Back Confirmation Selected").screenName(this.eLbhX59K).category(this.aXYSYCVY).action(ZbNvtLI.eszJ2B0a.w9iRcFks()).label(1, z10 ? PYiNAdIe.eszJ2B0a.ntbC2Y() : PYiNAdIe.eszJ2B0a.ucHdsF6K()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void myMyVU(PaymentInstrumentItem paymentInstrumentItem) {
        new AnalyticsEventBuilder("user clicks on check balance").action(ZbNvtLI.eszJ2B0a.whVxs()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(2, rxiMtKDl(paymentInstrumentItem)).label(3, paymentInstrumentItem != null ? paymentInstrumentItem.getBankName() : null).label(4, paymentInstrumentItem != null ? paymentInstrumentItem.getPspName() : null).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void n84TFkA9(String variantTag, String str, String str2, long j10, NUIvmoc analyticsState) {
        Intrinsics.checkNotNullParameter(variantTag, "variantTag");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        if (analyticsState.oZ7qYn() || analyticsState.aXYSYCVY()) {
            return;
        }
        analyticsState.myMyVU(true);
        nCkWf(this, "BioAuth experiment impression on EAS", ZbNvtLI.eszJ2B0a.fXuqcNo(), "tpap_enter_amount_screen", variantTag, str2, null, str, String.valueOf(j10), this.aXYSYCVY, 32, null);
    }

    @Override // p138ef.LNd998w
    public void nZaGFW(String statusLabel, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(statusLabel, "statusLabel");
        new AnalyticsEventBuilder("postpaid eligibility auto response").action(ZbNvtLI.eszJ2B0a.yHirl()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, statusLabel).label(2, str).label(3, str2).label(4, str3).label(5, str4).label(6, str5).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void nyeBEo(PaymentInstrumentItem paymentInstrumentItem, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("user clicks on check balance").action(ZbNvtLI.eszJ2B0a.xFkkNTvT()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, status).label(2, rxiMtKDl(paymentInstrumentItem)).label(3, paymentInstrumentItem != null ? paymentInstrumentItem.getBankName() : null).label(4, paymentInstrumentItem != null ? paymentInstrumentItem.getPspName() : null).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void o2Yc6s8(String str, String useCaseName, boolean z10) {
        Intrinsics.checkNotNullParameter(useCaseName, "useCaseName");
        ZbNvtLI zbNvtLI = ZbNvtLI.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder(zbNvtLI.e5gPaDTm()).action(zbNvtLI.e5gPaDTm()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).label(2, useCaseName);
        if (z10) {
            analyticsEventBuilderLabel = analyticsEventBuilderLabel.label(3, "gallery_scan");
        }
        analyticsEventBuilderLabel.logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void oFBLnx7(boolean z10, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        new AnalyticsEventBuilder("VPA creation consent shown").category(this.aXYSYCVY).screenName(this.eLbhX59K).action(ZbNvtLI.eszJ2B0a.g8EgkExf()).label(1, z10 ? PYiNAdIe.eszJ2B0a.rKCSI() : PYiNAdIe.eszJ2B0a.igVK9D()).label(2, reason).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void oG3PNj(String str) {
        new AnalyticsEventBuilder("Process kill recovery succeeded - CL callback polling succeeded").action(ZbNvtLI.eszJ2B0a.zxMefF8u()).category(this.aXYSYCVY).label(1, str).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void oZ7qYn(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("BottomSheet Exapanded").action(ZbNvtLI.eszJ2B0a.zq6V6ss()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, k85yoboL(paymentBaseClass));
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderLabel.label(2, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).label(6, jQ1un5PA(this.aXYSYCVY, paymentBaseClass, paymentBaseClass.getTracker())).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void oZuW0(CampaignInfo campaignInfo) {
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        new AnalyticsEventBuilder("Campaign deeplink fired").action(ZbNvtLI.eszJ2B0a.lHFRx()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, PYiNAdIe.eszJ2B0a.z3Y7cdcO()).label(2, campaignInfo.getId()).label(3, campaignInfo.getRedirectionDeeplink()).label(4, campaignInfo.getResetTimeInHrs()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void oqgjooY(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("Completed 401").action(ZbNvtLI.eszJ2B0a.j7OSme1y()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, status).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void osx7Pl0E(String variantTag, String str, String str2, String str3, NUIvmoc analyticsState) {
        Intrinsics.checkNotNullParameter(variantTag, "variantTag");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        if (analyticsState.aXYSYCVY() || analyticsState.dUI84() || str == null || StringsKt.isBlank(str)) {
            return;
        }
        analyticsState.f4bPf(true);
        nCkWf(this, "BioAuth bottomsheet impression on EAS", ZbNvtLI.eszJ2B0a.zf8FpS1(), "tpap_enter_amount_screen", variantTag, str, null, str2, str3, this.aXYSYCVY, 32, null);
    }

    @Override // p138ef.LNd998w
    public void oyaOvpOs(PaymentInstrumentItem instrument) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("Alert section cta clicked").action(ZbNvtLI.eszJ2B0a.q5Y9H()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        MTSenderDisplayInfo senderDisplayInformation = instrument.getSenderDisplayInformation();
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(1, senderDisplayInformation != null ? senderDisplayInformation.getDisplayMessage() : null).label(2, rxiMtKDl(instrument));
        MTSenderDisplayInfo senderDisplayInformation2 = instrument.getSenderDisplayInformation();
        AnalyticsEventBuilder analyticsEventBuilderLabel2 = analyticsEventBuilderLabel.label(3, senderDisplayInformation2 != null ? senderDisplayInformation2.getCtaText() : null);
        MTSenderDisplayInfo senderDisplayInformation3 = instrument.getSenderDisplayInformation();
        analyticsEventBuilderLabel2.label(4, senderDisplayInformation3 != null ? senderDisplayInformation3.getCta() : null).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void pGHyP(String vpa) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        new AnalyticsEventBuilder("Validate VPA called").action(ZbNvtLI.eszJ2B0a.kdI4ea()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(6, vpa).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void pIeOLUO0(boolean z10, String msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        new AnalyticsEventBuilder("Education widget impression").action(ZbNvtLI.eszJ2B0a.lyH8ExB8()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, z10 ? PYiNAdIe.eszJ2B0a.sk3LOS() : PYiNAdIe.eszJ2B0a.jBZWFilU()).label(2, msgId).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void pXVfQS(String str, Long l10, String str2, String str3, String str4, String str5, String str6) {
        new AnalyticsEventBuilder("Alert Bottomsheet CTA Clicked").action(str).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(2, str2).label(3, str3).label(4, str4).label(5, str5).label(6, l10 != null ? elpzZmY(l10.longValue()) : null).value(str6).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void pfHToxF(String variantTag, String str, String str2, NUIvmoc analyticsState) {
        Intrinsics.checkNotNullParameter(variantTag, "variantTag");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        if (!analyticsState.eszJ2B0a() || analyticsState.zPJpxWz() || str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        analyticsState.ydGaB1bU(true);
        analyticsState.nyeBEo(false);
        nCkWf(this, "BioAuth secured banner impression", ZbNvtLI.eszJ2B0a.pl75G(), "tpap_enter_amount_screen", variantTag, str, str2, null, null, this.aXYSYCVY, 192, null);
    }

    public final String pjLCAo(PaymentBaseClass paymentBaseClass) {
        Map sourceInstruments;
        String strMvlNT9;
        String ruleCode;
        String ruleCode2;
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        if (instrumentData != null && (sourceInstruments = instrumentData.getSourceInstruments()) != null) {
            Iterator it2 = sourceInstruments.entrySet().iterator();
            boolean z10 = false;
            boolean z11 = false;
            while (it2.hasNext()) {
                PaymentInstrumentItem paymentInstrumentItem = (PaymentInstrumentItem) ((Map.Entry) it2.next()).getValue();
                if (z10 && z11) {
                    break;
                }
                if (!z10 && (ruleCode2 = paymentInstrumentItem.getRuleCode()) != null && StringsKt.startsWith(ruleCode2, PYiNAdIe.eszJ2B0a.sk2IcObj(), true)) {
                    z10 = true;
                } else if (!z11 && (ruleCode = paymentInstrumentItem.getRuleCode()) != null && StringsKt.startsWith(ruleCode, PYiNAdIe.eszJ2B0a.hae7z(), true)) {
                    z11 = true;
                }
            }
            if (z11 && z10) {
                strMvlNT9 = PYiNAdIe.eszJ2B0a.tY6BBoK();
            } else if (z10 || z11) {
                strMvlNT9 = z10 ? PYiNAdIe.eszJ2B0a.mvlNT9() : PYiNAdIe.eszJ2B0a.ctugL();
            } else {
                strMvlNT9 = PYiNAdIe.eszJ2B0a.pRNtis();
            }
            if (strMvlNT9 != null) {
                return strMvlNT9;
            }
        }
        return PYiNAdIe.eszJ2B0a.pRNtis();
    }

    @Override // p138ef.LNd998w
    public void pv6OM(List list) {
        ArrayList arrayList;
        String string;
        String strJoinToString$default = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                PaymentInstrumentItem paymentInstrumentItem = (PaymentInstrumentItem) obj;
                if (Intrinsics.areEqual(paymentInstrumentItem.getExpandedSubHeadingType(), "SENDER_BANK_HEALTH_RED") || Intrinsics.areEqual(paymentInstrumentItem.getExpandedSubHeadingType(), "RECEIVER_BANK_HEALTH_RED")) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("refresh cta shown to user").action(ZbNvtLI.eszJ2B0a.kf6c151X()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        if (arrayList == null || (string = Integer.valueOf(arrayList.size()).toString()) == null) {
            string = "0";
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(1, string);
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String ifsc = ((PaymentInstrumentItem) it2.next()).getIfsc();
                if (ifsc != null) {
                    arrayList2.add(ifsc);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null);
        }
        analyticsEventBuilderLabel.label(2, strJoinToString$default).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void pwNLHN6(boolean z10, boolean z11, NUIvmoc analyticsState) {
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        if (analyticsState.osx7Pl0E()) {
            return;
        }
        analyticsState.d3penA(true);
        new AnalyticsEventBuilder("BioAuth animation shown").action(ZbNvtLI.eszJ2B0a.aZjgV67()).category(this.aXYSYCVY).label(1, z10 ? PYiNAdIe.eszJ2B0a.k2DqOkZ() : PYiNAdIe.eszJ2B0a.g0OIq()).label(2, z11 ? PYiNAdIe.eszJ2B0a.h0HAf() : PYiNAdIe.eszJ2B0a.cwiN8()).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:6:0x001a A[PHI: r1 r10
  0x001a: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v4 java.lang.String), (r1v8 java.lang.String) binds: [B:14:0x0037, B:9:0x0026, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
  0x001a: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v0 java.lang.String), (r10v0 java.lang.String) binds: [B:14:0x0037, B:9:0x0026, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    @Override // p138ef.LNd998w
    public void q1ORKN(String userAction, String errorLocation, String errorType, String str, String str2) {
        String str3;
        PYiNAdIe pYiNAdIe;
        String strRemoveSuffix;
        Intrinsics.checkNotNullParameter(userAction, "userAction");
        Intrinsics.checkNotNullParameter(errorLocation, "errorLocation");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (str2 != null) {
            strRemoveSuffix = "PTL";
            if (StringsKt.startsWith(str2, "PTL", true)) {
                String str4 = strRemoveSuffix;
                str3 = str2;
                str2 = str4;
            } else if (str2 != null) {
                strRemoveSuffix = "RISK";
                if (StringsKt.startsWith(str2, "RISK", true)) {
                    String str5 = strRemoveSuffix;
                    str3 = str2;
                    str2 = str5;
                } else {
                    if (str2 != null) {
                        pYiNAdIe = PYiNAdIe.eszJ2B0a;
                        if (StringsKt.startsWith(str2, pYiNAdIe.yqjleRO(), true)) {
                            str2 = StringsKt.removePrefix(str2, (CharSequence) pYiNAdIe.yqjleRO());
                            strRemoveSuffix = StringsKt.removeSuffix(pYiNAdIe.yqjleRO(), (CharSequence) "_");
                            String str6 = strRemoveSuffix;
                            str3 = str2;
                            str2 = str6;
                        }
                    }
                    str3 = null;
                }
            } else {
                if (str2 != null) {
                    pYiNAdIe = PYiNAdIe.eszJ2B0a;
                    if (StringsKt.startsWith(str2, pYiNAdIe.yqjleRO(), true)) {
                        str2 = StringsKt.removePrefix(str2, (CharSequence) pYiNAdIe.yqjleRO());
                        strRemoveSuffix = StringsKt.removeSuffix(pYiNAdIe.yqjleRO(), (CharSequence) "_");
                        String str7 = strRemoveSuffix;
                        str3 = str2;
                        str2 = str7;
                    }
                }
                str3 = null;
            }
        } else if (str2 != null) {
            strRemoveSuffix = "RISK";
            if (StringsKt.startsWith(str2, "RISK", true)) {
                String str8 = strRemoveSuffix;
                str3 = str2;
                str2 = str8;
            } else {
                if (str2 != null) {
                    pYiNAdIe = PYiNAdIe.eszJ2B0a;
                    if (StringsKt.startsWith(str2, pYiNAdIe.yqjleRO(), true)) {
                        str2 = StringsKt.removePrefix(str2, (CharSequence) pYiNAdIe.yqjleRO());
                        strRemoveSuffix = StringsKt.removeSuffix(pYiNAdIe.yqjleRO(), (CharSequence) "_");
                        String str9 = strRemoveSuffix;
                        str3 = str2;
                        str2 = str9;
                    }
                }
                str3 = null;
            }
        } else {
            if (str2 != null) {
                pYiNAdIe = PYiNAdIe.eszJ2B0a;
                if (StringsKt.startsWith(str2, pYiNAdIe.yqjleRO(), true)) {
                    str2 = StringsKt.removePrefix(str2, (CharSequence) pYiNAdIe.yqjleRO());
                    strRemoveSuffix = StringsKt.removeSuffix(pYiNAdIe.yqjleRO(), (CharSequence) "_");
                    String str10 = strRemoveSuffix;
                    str3 = str2;
                    str2 = str10;
                }
            }
            str3 = null;
        }
        new AnalyticsEventBuilder("Error Shown anywhere").action(ZbNvtLI.eszJ2B0a.hza9qIC()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, userAction).label(2, errorLocation).label(3, errorType).label(4, str3).label(5, str).label(6, str2).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void qCP0O(PaymentInstrumentItem paymentInstrumentItem, String str) {
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("user clicks on check balance").action(ZbNvtLI.eszJ2B0a.oHohqlH()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        if (str != null) {
            analyticsEventBuilderScreenName = analyticsEventBuilderScreenName.label(1, str);
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(2, rxiMtKDl(paymentInstrumentItem)).label(3, paymentInstrumentItem != null ? paymentInstrumentItem.getBankName() : null).label(4, paymentInstrumentItem != null ? paymentInstrumentItem.getPspName() : null);
        String bioAuthRef = paymentInstrumentItem != null ? paymentInstrumentItem.getBioAuthRef() : null;
        analyticsEventBuilderLabel.label(5, (bioAuthRef == null || StringsKt.isBlank(bioAuthRef)) ? PYiNAdIe.eszJ2B0a.hebmIOk() : PYiNAdIe.eszJ2B0a.tcDqrv()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void qLLw0g(PaymentBaseClass paymentBaseClass, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        new AnalyticsEventBuilder("BottomSheet Dismissed").action(ZbNvtLI.eszJ2B0a.fgYey()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, k85yoboL(paymentBaseClass)).label(3, String.valueOf(j10)).label(4, z10 ? PYiNAdIe.eszJ2B0a.lAdpY() : PYiNAdIe.eszJ2B0a.xwl7UCL()).label(5, Gyx10a.eszJ2B0a.gA0EO((int) (j10 / ((long) 1000)))).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void r5PETn(Pair pair, String str) {
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("API onError").action(ZbNvtLI.eszJ2B0a.jq5Vp9()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        analyticsEventBuilderScreenName.label(1, pYiNAdIe.yfbtP4sn()).label(3, pair != null ? (String) pair.getSecond() : null).label(4, pYiNAdIe.ucHdsF6K()).label(5, pair != null ? (String) pair.getFirst() : null).label(6, str != null ? str.toString() : null).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void rCZ0V(PaymentBaseClass paymentBaseClass, boolean z10, NUIvmoc analyticsState) {
        String upperCase;
        String str;
        PaymentInstrumentItem selectedSenderInstrument;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        HashMap transactionMatrix = paymentBaseClass.getTransactionMatrix();
        if (z10 || transactionMatrix == null || transactionMatrix.isEmpty()) {
            analyticsState.mTWLV().zDWsfFRp(false);
            return;
        }
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        String paymentItemIdentifier = (instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPaymentItemIdentifier();
        for (Map.Entry entry : transactionMatrix.entrySet()) {
            String str2 = (String) entry.getKey();
            Iterator it2 = ((ArrayList) entry.getValue()).iterator();
            while (it2.hasNext()) {
                HashMap<String, String> extendedInfo = ((p604to.LNd998w) it2.next()).getExtendedInfo();
                if (extendedInfo == null || (str = extendedInfo.get("upiBankHealthCategory")) == null) {
                    upperCase = null;
                } else {
                    upperCase = str.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
                if (upperCase != null) {
                    int iHashCode = upperCase.hashCode();
                    if (iHashCode != -1680910220) {
                        if (iHashCode != 81009) {
                            if (iHashCode == 68081379 && upperCase.equals("GREEN")) {
                                analyticsState.mTWLV().zDWsfFRp(false);
                            }
                        } else if (upperCase.equals("RED") && Intrinsics.areEqual(str2, paymentItemIdentifier)) {
                            analyticsState.mTWLV().ivfTYNl(true);
                        }
                    } else if (upperCase.equals("YELLOW") && Intrinsics.areEqual(str2, paymentItemIdentifier)) {
                        analyticsState.mTWLV().osx7Pl0E(true);
                    }
                }
            }
        }
    }

    @Override // p138ef.LNd998w
    public void rD35B() {
        new AnalyticsEventBuilder("Message Typed").action(ZbNvtLI.eszJ2B0a.oI1gQ9()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void rE2D9ww(List list) {
        ArrayList arrayList;
        String string;
        String strJoinToString$default = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                PaymentInstrumentItem paymentInstrumentItem = (PaymentInstrumentItem) obj;
                if (Intrinsics.areEqual(paymentInstrumentItem.getExpandedSubHeadingType(), "SENDER_BANK_HEALTH_RED") || Intrinsics.areEqual(paymentInstrumentItem.getExpandedSubHeadingType(), "RECEIVER_BANK_HEALTH_RED")) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("number of red bank shown to user").action(ZbNvtLI.eszJ2B0a.aCxWR()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        if (arrayList == null || (string = Integer.valueOf(arrayList.size()).toString()) == null) {
            string = "0";
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderScreenName.label(1, string);
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String ifsc = ((PaymentInstrumentItem) it2.next()).getIfsc();
                if (ifsc != null) {
                    arrayList2.add(ifsc);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null);
        }
        analyticsEventBuilderLabel.label(2, strJoinToString$default).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public Pair rJCQt16(NUIvmoc analyticsState) {
        String strHB2P6yU;
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        if (analyticsState.mTWLV().aXYSYCVY()) {
            strHB2P6yU = PYiNAdIe.eszJ2B0a.i2lBI();
        } else {
            strHB2P6yU = analyticsState.mTWLV().eLbhX59K() ? PYiNAdIe.eszJ2B0a.hB2P6yU() : null;
        }
        return new Pair(strHB2P6yU, analyticsState.mTWLV().eszJ2B0a() ? PYiNAdIe.eszJ2B0a.k0eH9s() : null);
    }

    @Override // p138ef.LNd998w
    public void rjljd6i(PaymentBaseClass paymentBaseClass, String amount, Boolean bool, boolean z10, String str, boolean z11) {
        String label;
        String strXrBya;
        PaymentInstrumentItem selectedSenderInstrument;
        PaymentInstrumentItem selectedSenderInstrument2;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(amount, "amount");
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        String strRxiMtKDl = rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null);
        if (paymentBaseClass instanceof CollectPaymentModelClass) {
            label = ((CollectPaymentModelClass) paymentBaseClass).getSource();
        } else {
            LNd998w tracker = paymentBaseClass.getTracker();
            label = tracker != null ? tracker.getLabel(5) : null;
        }
        AnalyticsEventBuilder analyticsEventBuilder = new AnalyticsEventBuilder("Pay Clicked");
        Bak36 bak36 = Bak36.eszJ2B0a;
        String strOyaOvpOs = bak36.oyaOvpOs();
        InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilder.addEvent(strOyaOvpOs, (instrumentData2 == null || (selectedSenderInstrument2 = instrumentData2.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getPspName()).action(ZbNvtLI.eszJ2B0a.f9mKYivh()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, strRxiMtKDl).label(2, z11 ? PYiNAdIe.eszJ2B0a.kRalU() : PYiNAdIe.eszJ2B0a.x35p4()).label(3, (str == null || StringsKt.isBlank(str)) ? PYiNAdIe.eszJ2B0a.x0tOZ() : PYiNAdIe.eszJ2B0a.m3shKMV0());
        LNd998w tracker2 = paymentBaseClass.getTracker();
        AnalyticsEventBuilder analyticsEventBuilderLabel2 = analyticsEventBuilderLabel.label(4, tracker2 != null ? tracker2.getLabel(4) : null).label(5, label).label(6, jQ1un5PA(this.aXYSYCVY, paymentBaseClass, paymentBaseClass.getTracker()));
        String strBsO5Vo = bak36.bsO5Vo();
        InstrumentData instrumentData3 = paymentBaseClass.getInstrumentData();
        if (instrumentData3 == null || (selectedSenderInstrument = instrumentData3.getSelectedSenderInstrument()) == null || (strXrBya = selectedSenderInstrument.getOfferStatus()) == null) {
            strXrBya = PYiNAdIe.eszJ2B0a.xrBya();
        }
        AnalyticsEventBuilder analyticsEventBuilderValue = analyticsEventBuilderLabel2.addEvent(strBsO5Vo, strXrBya).value(amount);
        if (z10) {
            analyticsEventBuilderValue.addEvent(bak36.n84TFkA9(), Intrinsics.areEqual(bool, Boolean.TRUE) ? PYiNAdIe.eszJ2B0a.lYMrZ() : PYiNAdIe.eszJ2B0a.s3jxtuN9());
        }
        analyticsEventBuilderValue.logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void rrOpSI(boolean z10) {
        new AnalyticsEventBuilder("Pin Success").action(ZbNvtLI.eszJ2B0a.zDCKM()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, z10 ? PYiNAdIe.eszJ2B0a.v09KCMQ() : PYiNAdIe.eszJ2B0a.t2UfVpR()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void rtsRj(PaymentBaseClass paymentBaseClass, long j10, String reason) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(reason, "reason");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("EAS intent auto-click stopped").action(ZbNvtLI.eszJ2B0a.v7YrX3()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).label(2, String.valueOf(j10)).label(3, reason).logMoneyTransferEvent(this.eszJ2B0a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String rxiMtKDl(PaymentInstrumentItem paymentInstrumentItem) {
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        String strOoeq5BJc = pYiNAdIe.ooeq5BJc();
        if (paymentInstrumentItem == null) {
            return strOoeq5BJc;
        }
        String paymentType = paymentInstrumentItem.getPaymentType();
        if (paymentType != null) {
            switch (paymentType.hashCode()) {
                case -1455030556:
                    if (paymentType.equals("UPI_NEW_INSTRUMENT_ADDITION")) {
                        return Intrinsics.areEqual(paymentInstrumentItem.getAccountType(), SDKConstants.SAVINGS) ? pYiNAdIe.wdKERGIE() : pYiNAdIe.bfpHpoJ8();
                    }
                    break;
                case 76284:
                    if (paymentType.equals("MGV")) {
                        return pYiNAdIe.dr2r39vH();
                    }
                    break;
                case 84238:
                    if (paymentType.equals("UPI")) {
                        if (Intrinsics.areEqual(paymentInstrumentItem.getPaymentMode(), "UPI_CC")) {
                            return pYiNAdIe.oW2zFm();
                        }
                        if (Intrinsics.areEqual(paymentInstrumentItem.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE)) {
                            return pYiNAdIe.dAI7L();
                        }
                        if (Intrinsics.areEqual(paymentInstrumentItem.getPaymentMode(), "UPI_LITE")) {
                            return pYiNAdIe.dzJzh();
                        }
                        return Intrinsics.areEqual(paymentInstrumentItem.getIsUpiCreditLine(), Boolean.TRUE) ? pYiNAdIe.fRhnF() : pYiNAdIe.rk5ag();
                    }
                    break;
                case 378796732:
                    if (paymentType.equals("BALANCE")) {
                        return pYiNAdIe.p8U3urI();
                    }
                    break;
                case 407411180:
                    if (paymentType.equals("UPI_ONBOARDING")) {
                        return pYiNAdIe.mNFYPs();
                    }
                    break;
            }
        }
        return pYiNAdIe.ooeq5BJc();
    }

    @Override // p138ef.LNd998w
    public void sMxPLer(String str, String str2) {
        new AnalyticsEventBuilder("EAS Is open for replay intent").action(ZbNvtLI.eszJ2B0a.stYLxr()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).label(2, str2).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void sVizei(String status, String str, long j10) {
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("Availability Instruments received in fallback").action(ZbNvtLI.eszJ2B0a.t5MTdd()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, status).label(2, str).label(3, String.valueOf(j10)).label(4, Gyx10a.eszJ2B0a.gA0EO((int) (j10 / ((long) 1000)))).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void sgCXktTD(String typeOfMessage) {
        Intrinsics.checkNotNullParameter(typeOfMessage, "typeOfMessage");
        new AnalyticsEventBuilder("msg present").action(ZbNvtLI.eszJ2B0a.cmX42grb()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(3, typeOfMessage).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void sgXstV(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        new AnalyticsEventBuilder("Pay Button Disabled").action(ZbNvtLI.eszJ2B0a.xJ8JYB4()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, reason).logMoneyTransferEvent(this.eszJ2B0a);
    }

    public void sxIF4R1(String pspList) {
        Intrinsics.checkNotNullParameter(pspList, "pspList");
        new AnalyticsEventBuilder("DeB to be initiated, received from combination").action(ZbNvtLI.eszJ2B0a.pZBMPZgl()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, pspList).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void tV9jQB5(String statusLabel, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(statusLabel, "statusLabel");
        new AnalyticsEventBuilder("postpaid check balance response").action(ZbNvtLI.eszJ2B0a.ycA86()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, statusLabel).label(2, str).label(3, str2).label(4, str3).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void u4hrVG5i(PaymentBaseClass paymentBaseClass, PaymentInstrumentItem paymentInstrumentItem, PaymentInstrumentItem paymentInstrumentItem2) {
        String strVs5uTCM;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        String bioAuthRef = paymentInstrumentItem != null ? paymentInstrumentItem.getBioAuthRef() : null;
        boolean z10 = bioAuthRef == null || StringsKt.isBlank(bioAuthRef);
        String bioAuthRef2 = paymentInstrumentItem2 != null ? paymentInstrumentItem2.getBioAuthRef() : null;
        boolean z11 = bioAuthRef2 == null || StringsKt.isBlank(bioAuthRef2);
        if (z10 && z11) {
            strVs5uTCM = PYiNAdIe.eszJ2B0a.rPglqkd();
        } else if (!z10 || z11) {
            strVs5uTCM = (z10 || !z11) ? PYiNAdIe.eszJ2B0a.vs5uTCM() : PYiNAdIe.eszJ2B0a.dmiLhb3();
        } else {
            strVs5uTCM = PYiNAdIe.eszJ2B0a.cQMCFw();
        }
        new AnalyticsEventBuilder("Instrument Changed").action(ZbNvtLI.eszJ2B0a.x6z7VInV()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, k85yoboL(paymentBaseClass)).label(2, rxiMtKDl(paymentInstrumentItem2)).label(3, rxiMtKDl(paymentInstrumentItem)).label(4, strVs5uTCM).label(6, jQ1un5PA(this.aXYSYCVY, paymentBaseClass, paymentBaseClass.getTracker())).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void uTIfLNK0(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("user gets response from set add a new bank").action(ZbNvtLI.eszJ2B0a.f90vzB()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, status).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void uYRSwDm(int i10, String commaSeparatedTagNames) {
        Intrinsics.checkNotNullParameter(commaSeparatedTagNames, "commaSeparatedTagNames");
        new AnalyticsEventBuilder("Suggested tags shown").action(ZbNvtLI.eszJ2B0a.zwL9Fxol()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, String.valueOf(i10)).label(2, commaSeparatedTagNames).logMoneyTransferEvent(this.eszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
    @Override // p138ef.LNd998w
    public void wZvYQ(String timeout, boolean z10, boolean z11, String str, PaymentBaseClass paymentBaseClass, long j10, String txnType, NUIvmoc analyticsState) {
        String strUjZ4Q;
        String strM3shKMV0;
        String strMYWoAuZ;
        String str2;
        String split;
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        boolean z12 = false;
        boolean z13 = !z10 && analyticsState.sMxPLer();
        if (z10) {
            strUjZ4Q = PYiNAdIe.eszJ2B0a.v9pjM();
        } else if (z13) {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            if (txnType.equals(pYiNAdIe.lbvd5O0k())) {
                strUjZ4Q = pYiNAdIe.bI1g5E();
            } else {
                strUjZ4Q = PYiNAdIe.eszJ2B0a.ujZ4Q();
            }
        } else {
            strUjZ4Q = PYiNAdIe.eszJ2B0a.ujZ4Q();
        }
        int i10 = (int) (j10 / ((long) 1000));
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("EAS ScreeN Rendered").category(this.aXYSYCVY).screenName(this.eLbhX59K).action(ZbNvtLI.eszJ2B0a.fYi0lNM()).label(1, k85yoboL(paymentBaseClass)).label(2, txnType).label(3, str).label(4, timeout).label(5, strUjZ4Q).label(6, jQ1un5PA(this.aXYSYCVY, paymentBaseClass, paymentBaseClass.getTracker()));
        IntentPaymentModelClass intentPaymentModelClass = paymentBaseClass instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClass : null;
        if (intentPaymentModelClass == null || (split = intentPaymentModelClass.getSplit()) == null) {
            strM3shKMV0 = PYiNAdIe.eszJ2B0a.m3shKMV0();
        } else {
            if (!(split.length() == 0)) {
                strM3shKMV0 = PYiNAdIe.eszJ2B0a.x0tOZ();
            } else {
                strM3shKMV0 = PYiNAdIe.eszJ2B0a.m3shKMV0();
            }
        }
        AnalyticsEventBuilder analyticsEventBuilderValue = analyticsEventBuilderLabel.label(7, strM3shKMV0).value(Gyx10a.eszJ2B0a.gA0EO(i10));
        Bak36 bak36 = Bak36.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderAddEvent = analyticsEventBuilderValue.addEvent(bak36.rtsRj(), p497q7.LNd998w.akPTh9t().booleanValue() ? PYiNAdIe.eszJ2B0a.bmeJj() : PYiNAdIe.eszJ2B0a.sEkE1mj9());
        String strOyaOvpOs = bak36.oyaOvpOs();
        if (z11) {
            strMYWoAuZ = PYiNAdIe.eszJ2B0a.wY91ZIZ();
        } else {
            CampaignInfo campaignInfo = paymentBaseClass.getCampaignInfo();
            String redirectionDeeplink = campaignInfo != null ? campaignInfo.getRedirectionDeeplink() : null;
            if (redirectionDeeplink == null || redirectionDeeplink.length() == 0) {
                ixFdeR(paymentBaseClass, str);
                strMYWoAuZ = PYiNAdIe.eszJ2B0a.mYWoAuZ();
            } else {
                strMYWoAuZ = PYiNAdIe.eszJ2B0a.jGyk1V2N();
            }
        }
        analyticsEventBuilderAddEvent.addEvent(strOyaOvpOs, strMYWoAuZ).logMoneyTransferEvent(this.eszJ2B0a);
        if (str != null && StringsKt.startsWith$default(str, PYiNAdIe.eszJ2B0a.r2nv7JNL(), false, 2, (Object) null)) {
            z12 = true;
        }
        rCZ0V(paymentBaseClass, z12, analyticsState);
        HashMap extendedInfo = paymentBaseClass.getExtendedInfo();
        if (extendedInfo == null || (str2 = (String) extendedInfo.get("initiateDeb")) == null) {
            return;
        }
        sxIF4R1(str2);
    }

    @Override // p138ef.LNd998w
    public void wtGiK9b(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        new AnalyticsEventBuilder("User interacts with app shield bottomsheet").action(ZbNvtLI.eszJ2B0a.qIu9rR4o()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, action).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void xAepMXB(PaymentBaseClass paymentBaseClass, String ctaStyle) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("Pay CTA Shown").action(ZbNvtLI.eszJ2B0a.f1iP4()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).label(2, ctaStyle).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void yRhi0ouT(String profileType) {
        Intrinsics.checkNotNullParameter(profileType, "profileType");
        new AnalyticsEventBuilder("Profile section shown").action(ZbNvtLI.eszJ2B0a.xPVGQCf()).category(this.aXYSYCVY).label(1, profileType).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void ydGaB1bU(boolean z10, long j10) {
        new AnalyticsEventBuilder("Auth token recieved for wallet (Yes/No)").action(ZbNvtLI.eszJ2B0a.fJY40()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, z10 ? PYiNAdIe.eszJ2B0a.tgls5xml() : PYiNAdIe.eszJ2B0a.mbFAeip()).label(2, PYiNAdIe.eszJ2B0a.p8U3urI()).label(5, Gyx10a.eszJ2B0a.gA0EO((int) j10)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    public final void yeAakhkZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        AnalyticsEventBuilder analyticsEventBuilderValue = new AnalyticsEventBuilder(str).action(str2).category(str9).screenName(str3).verticalId(this.zDWsfFRp).label(1, str4).value(str4);
        if (str5 != null) {
            analyticsEventBuilderValue.label(2, str5);
        }
        if (str6 != null) {
            analyticsEventBuilderValue.label(3, str6);
        }
        if (str7 != null) {
            analyticsEventBuilderValue.label(4, str7);
        }
        if (str8 != null) {
            analyticsEventBuilderValue.label(5, str8);
        }
        analyticsEventBuilderValue.logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void yiLiUsMh(String txnType) {
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        new AnalyticsEventBuilder("EAS Loads in Red State").action(ZbNvtLI.eszJ2B0a.p5haE()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(2, txnType).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void yxejkub(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        AnalyticsEventBuilder analyticsEventBuilderScreenName = new AnalyticsEventBuilder("EAS intent auto-click countdown started").action(ZbNvtLI.eszJ2B0a.emls58()).category(this.aXYSYCVY).screenName(this.eLbhX59K);
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        analyticsEventBuilderScreenName.label(1, rxiMtKDl(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null)).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void z3luKc(boolean z10) {
        new AnalyticsEventBuilder("conversion detail clicked").action(ZbNvtLI.eszJ2B0a.zJ92UHD()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, z10 ? PYiNAdIe.eszJ2B0a.t9ZxVRlA() : PYiNAdIe.eszJ2B0a.eLE43Zj()).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void zDWsfFRp(PaymentInstrumentItem paymentInstrumentItem, String status, Integer num) {
        Intrinsics.checkNotNullParameter(status, "status");
        new AnalyticsEventBuilder("user completes on check balance").action(ZbNvtLI.eszJ2B0a.zM4BwO6()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, status).label(2, rxiMtKDl(paymentInstrumentItem)).label(3, paymentInstrumentItem != null ? paymentInstrumentItem.getBankName() : null).label(4, paymentInstrumentItem != null ? paymentInstrumentItem.getPspName() : null).value(num != null ? num.toString() : null).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void zPJpxWz(String enteredAmount, String handleUsed, String operation) {
        Intrinsics.checkNotNullParameter(enteredAmount, "enteredAmount");
        Intrinsics.checkNotNullParameter(handleUsed, "handleUsed");
        Intrinsics.checkNotNullParameter(operation, "operation");
        new AnalyticsEventBuilder("VPA changed basis amount").action(ZbNvtLI.eszJ2B0a.ysuR0()).screenName(this.eLbhX59K).category(this.aXYSYCVY).label(1, enteredAmount).label(2, handleUsed).label(3, operation).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void zgyCN88q() {
        new AnalyticsEventBuilder("Amount Typed").action(ZbNvtLI.eszJ2B0a.fEcEORqe()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void zlPyDfl() {
        new AnalyticsEventBuilder("CalButtomAnimationShown").action(ZbNvtLI.eszJ2B0a.jEEShM()).category(this.aXYSYCVY).screenName(this.eLbhX59K).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void aB0u11(PaymentInstrumentItem paymentInstrument, String str, String str2, String str3, boolean z10) {
        String strQTS1Pct;
        Intrinsics.checkNotNullParameter(paymentInstrument, "paymentInstrument");
        Intrinsics.checkNotNullParameter(str, fhlIYZ.tqCimvFNSeC);
        Intrinsics.checkNotNullParameter(str2, meAnPBps.qgrbhagWGBMPc);
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("Promo Offer Shown").action(ZbNvtLI.eszJ2B0a.vqHdWA()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, str).label(2, rxiMtKDl(paymentInstrument)).label(3, str2).label(4, str3);
        if (Intrinsics.areEqual(str2, "not_eligible_not_shown")) {
            strQTS1Pct = null;
        } else {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            strQTS1Pct = z10 ? pYiNAdIe.qTS1Pct() : pYiNAdIe.qdhm92();
        }
        analyticsEventBuilderLabel.label(5, strQTS1Pct).logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.LNd998w
    public void supclA(String message, int i10, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(str, unxpZGuGQEiNMG.mzdQibPAkQ);
        new AnalyticsEventBuilder("Suggested click").action(ZbNvtLI.eszJ2B0a.lLgL3XS()).category(this.aXYSYCVY).screenName(this.eLbhX59K).label(1, message).label(2, String.valueOf(i10)).label(3, str).logMoneyTransferEvent(this.eszJ2B0a);
    }
}
