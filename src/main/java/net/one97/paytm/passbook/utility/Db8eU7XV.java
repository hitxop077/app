package net.one97.paytm.passbook.utility;

import Hg.SecondPartyInfo;
import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import android.text.format.DateUtils;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.ptl.utility.ppsevent.PPSUtility;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Db8eU7XV {
    public static final Db8eU7XV eszJ2B0a = new Db8eU7XV();

    public final String aXYSYCVY(long j10, String str, String str2) {
        JQAVH jqavh = JQAVH.rtsRj;
        String strCD2sVQK = jqavh.cD2sVQK(j10, str + ", " + str2);
        if (RNKsLmd.eszJ2B0a.bsO5Vo(j10)) {
            strCD2sVQK = new Regex(jqavh.cD2sVQK(j10, str)).replaceFirst(strCD2sVQK, ivfTYNl(j10));
        }
        return StringsKt.replace$default(StringsKt.replace$default(p497q7.Lx1jI.f65E22u(strCD2sVQK, new Date(j10)), "am", "AM", false, 4, (Object) null), "pm", "PM", false, 4, (Object) null);
    }

    public final void dUI84(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        Integer numValueOf;
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal != null) {
            Integer txnIndicator = paymentHistoryTransactionItems.getTxnIndicator();
            int value = p141ei.RFQ3AA8.DEBIT.getValue();
            if (txnIndicator != null && txnIndicator.intValue() == value) {
                numValueOf = Integer.valueOf(net.one97.paytm.passbook.SFMiYa.pass_ic_money_sent);
            } else {
                numValueOf = (txnIndicator != null && txnIndicator.intValue() == p141ei.RFQ3AA8.CREDIT.getValue()) ? Integer.valueOf(net.one97.paytm.passbook.SFMiYa.pass_ic_money_received) : null;
            }
            uthLocal.mK94T(numValueOf);
        }
    }

    public final String eLbhX59K(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        String strIvfTYNl;
        Long txnDate = paymentHistoryTransactionItems.getTxnDate();
        if (txnDate == null || txnDate.longValue() <= 0) {
            Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
            strIvfTYNl = uthLocal != null ? uthLocal.ivfTYNl() : null;
            if (strIvfTYNl == null) {
                strIvfTYNl = "";
            }
        } else {
            strIvfTYNl = aXYSYCVY(txnDate.longValue(), uTIfLNK0(), "hh:mm a");
        }
        String txnActionLabel = paymentHistoryTransactionItems.getTxnActionLabel();
        String string = StringsKt.trim((CharSequence) (txnActionLabel != null ? txnActionLabel : "")).toString();
        return (!StringsKt.isBlank(string) && StringsKt.startsWith(strIvfTYNl, string, true)) ? StringsKt.trim((CharSequence) StringsKt.removePrefix(strIvfTYNl, (CharSequence) string)).toString() : strIvfTYNl;
    }

    public final void eszJ2B0a(PaymentHistoryTransactionItems transactionItem, boolean z10) {
        Intrinsics.checkNotNullParameter(transactionItem, "transactionItem");
        if (transactionItem.getUthLocal() == null) {
            transactionItem.setUthLocal(new Mg.Jg4Z0Io9(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 2097151, null));
        }
        dUI84(transactionItem);
        oZ7qYn(transactionItem);
        osx7Pl0E(transactionItem);
        q1ORKN(transactionItem);
        qLLw0g(transactionItem, z10);
        yxejkub(transactionItem);
        uYRSwDm(transactionItem);
        rjljd6i(transactionItem);
        zPJpxWz(transactionItem);
    }

    public final String ivfTYNl(long j10) {
        return DateUtils.getRelativeTimeSpanString(j10, BgOcqi.eszJ2B0a.eszJ2B0a(), BonusExtensionDefaults.MILLIS_PER_DAY, 2).toString();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    public final void oZ7qYn(PaymentHistoryTransactionItems paymentHistoryTransactionItems) throws IOException {
        String strOFBLnx7;
        String strReplace;
        Double amount = paymentHistoryTransactionItems.getAmount();
        if (amount != null) {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            int i10 = net.one97.paytm.passbook.Gyx10a.passbook_pass_rupee;
            String strIvfTYNl = NUIvmoc.ivfTYNl(amount.doubleValue());
            String str = "";
            if (strIvfTYNl == null) {
                strIvfTYNl = "";
            }
            String strDhljW = rNKsLmd.dhljW(i10, strIvfTYNl);
            Integer statusKey = paymentHistoryTransactionItems.getStatusKey();
            int value = p141ei.LNd998w.SUCCESS.getValue();
            if (statusKey != null && statusKey.intValue() == value) {
                Integer txnIndicator = paymentHistoryTransactionItems.getTxnIndicator();
                int value2 = p141ei.RFQ3AA8.DEBIT.getValue();
                if (txnIndicator != null && txnIndicator.intValue() == value2) {
                    strOFBLnx7 = GTMLoader.eszJ2B0a.gbFHS2();
                } else {
                    int value3 = p141ei.RFQ3AA8.CREDIT.getValue();
                    if (txnIndicator != null && txnIndicator.intValue() == value3) {
                        strOFBLnx7 = GTMLoader.eszJ2B0a.oFBLnx7();
                    } else {
                        strOFBLnx7 = "";
                    }
                }
            } else {
                strOFBLnx7 = "";
            }
            Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal != null) {
                uthLocal.eTQUrp(strOFBLnx7 + strDhljW);
            }
            Mg.Jg4Z0Io9 uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal2 != null) {
                AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                if (strDhljW != null) {
                    StringBuilder sb2 = new StringBuilder();
                    int length = strDhljW.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        char cCharAt = strDhljW.charAt(i11);
                        if (!CharsKt.isWhitespace(cCharAt)) {
                            sb2.append(cCharAt);
                        }
                    }
                    String string = sb2.toString();
                    if (string != null && (strReplace = StringsKt.replace(string, "₹", "", true)) != null) {
                        str = strReplace;
                    }
                }
                uthLocal2.sMxPLer(aAnYcst.eLbhX59K(str));
            }
        }
    }

    public final void osx7Pl0E(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        Integer txnIndicator = paymentHistoryTransactionItems.getTxnIndicator();
        int i10 = (txnIndicator != null && txnIndicator.intValue() == p141ei.RFQ3AA8.CREDIT.getValue()) ? net.one97.paytm.passbook.Bv3FS.textPositiveStrong : net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal != null) {
            uthLocal.d3penA(Integer.valueOf(i10));
        }
    }

    public final void q1ORKN(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        try {
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            String strD3penA = rNKsLmd.d3penA();
            String str = ("en".equals(strD3penA) || CJRConstants.HINGLISH_CODE.equals(strD3penA)) ? "dd MMM" : p497q7.SFMiYa.BUS_SEARCH_JOURNEY_DATE_FORMAT;
            Long txnDate = paymentHistoryTransactionItems.getTxnDate();
            long jLongValue = txnDate != null ? txnDate.longValue() : 0L;
            JQAVH jqavh = JQAVH.rtsRj;
            String strCD2sVQK = jqavh.cD2sVQK(jLongValue, str + ", hh:mm a");
            paymentHistoryTransactionItems.getTxnActionLabel();
            if (rNKsLmd.bsO5Vo(jLongValue)) {
                try {
                    strCD2sVQK = new Regex(jqavh.cD2sVQK(jLongValue, str)).replaceFirst(strCD2sVQK, ivfTYNl(jLongValue));
                } catch (Exception e10) {
                    e = e10;
                    Ac.HicDZW.zDWsfFRp(e);
                    return;
                }
            }
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(p497q7.Lx1jI.f65E22u(strCD2sVQK, new Date(jLongValue)), "am", "AM", false, 4, (Object) null), "pm", "PM", false, 4, (Object) null);
            Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal != null) {
                uthLocal.eImdmIyv(StringsKt.trim((CharSequence) strReplace$default).toString());
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x013d  */
    public final void qLLw0g(PaymentHistoryTransactionItems paymentHistoryTransactionItems, boolean z10) {
        String strHtsFy;
        Integer numValueOf;
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal != null) {
            uthLocal.c1pvtY(Integer.valueOf(net.one97.paytm.passbook.SFMiYa.pass_circle_white_bg));
        }
        Mg.Jg4Z0Io9 uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
        ArrayList arrayList = null;
        if (uthLocal2 != null) {
            uthLocal2.egsKh(null);
        }
        Mg.Jg4Z0Io9 uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal3 != null) {
            Integer statusKey = paymentHistoryTransactionItems.getStatusKey();
            int value = p141ei.LNd998w.FAILED.getValue();
            if (statusKey != null && statusKey.intValue() == value) {
                numValueOf = Integer.valueOf(net.one97.paytm.passbook.Gyx10a.pb_failed);
            } else {
                int value2 = p141ei.LNd998w.SUCCESS.getValue();
                if (statusKey != null && statusKey.intValue() == value2) {
                    numValueOf = Integer.valueOf(net.one97.paytm.passbook.Gyx10a.pb_success);
                } else {
                    numValueOf = (statusKey != null && statusKey.intValue() == p141ei.LNd998w.PENDING.getValue()) ? Integer.valueOf(net.one97.paytm.passbook.Gyx10a.pb_pending) : null;
                }
            }
            uthLocal3.fk0tr(numValueOf);
        }
        Integer statusKey2 = paymentHistoryTransactionItems.getStatusKey();
        int value3 = p141ei.LNd998w.FAILED.getValue();
        if (statusKey2 != null && statusKey2.intValue() == value3) {
            Mg.Jg4Z0Io9 uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal4 != null) {
                uthLocal4.egsKh(Integer.valueOf(net.one97.paytm.passbook.Bv3FS.textNegativeStrong));
                uthLocal4.z3luKc(Integer.valueOf(net.one97.paytm.passbook.SFMiYa.failed_themed));
                uthLocal4.c1pvtY(null);
                return;
            }
            return;
        }
        int value4 = p141ei.LNd998w.PENDING.getValue();
        if (statusKey2 != null && statusKey2.intValue() == value4) {
            Mg.Jg4Z0Io9 uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal5 != null) {
                uthLocal5.egsKh(Integer.valueOf(net.one97.paytm.passbook.Bv3FS.textNoticeStrong));
                uthLocal5.z3luKc(Integer.valueOf(net.one97.paytm.passbook.SFMiYa.pending_themed));
                uthLocal5.c1pvtY(null);
                return;
            }
            return;
        }
        int value5 = p141ei.LNd998w.SUCCESS.getValue();
        if (statusKey2 != null && statusKey2.intValue() == value5 && z10) {
            Mg.Jg4Z0Io9 uthLocal6 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal6 != null) {
                uthLocal6.egsKh(Integer.valueOf(net.one97.paytm.passbook.Bv3FS.textNeutralMedium));
            }
            Integer txnType = paymentHistoryTransactionItems.getTxnType();
            if (txnType != null) {
                strHtsFy = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.uTIfLNK0(txnType.intValue());
            } else {
                strHtsFy = null;
            }
            if (strHtsFy == null || strHtsFy.length() == 0) {
                Integer txnIndicator = paymentHistoryTransactionItems.getTxnIndicator();
                int value6 = p141ei.RFQ3AA8.CREDIT.getValue();
                if (txnIndicator != null && txnIndicator.intValue() == value6) {
                    strHtsFy = RNKsLmd.eszJ2B0a.htsFy(net.one97.paytm.passbook.Gyx10a.passbook_uth_rec_in_1);
                } else {
                    int value7 = p141ei.RFQ3AA8.ALL_SELF.getValue();
                    if (txnIndicator != null && txnIndicator.intValue() == value7) {
                        strHtsFy = RNKsLmd.eszJ2B0a.htsFy(net.one97.paytm.passbook.Gyx10a.passbook_uth_sent_from_1);
                    } else {
                        int value8 = p141ei.RFQ3AA8.DEBIT.getValue();
                        if (txnIndicator != null && txnIndicator.intValue() == value8) {
                            strHtsFy = RNKsLmd.eszJ2B0a.htsFy(net.one97.paytm.passbook.Gyx10a.passbook_uth_sent_from_1);
                        } else {
                            strHtsFy = "";
                        }
                    }
                }
            }
            Mg.Jg4Z0Io9 uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal7 != null) {
                uthLocal7.sgXstV(strHtsFy);
            }
            Mg.Jg4Z0Io9 uthLocal8 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal8 != null) {
                List<Mg.LksRT6> userInstrumentInfo = paymentHistoryTransactionItems.getUserInstrumentInfo();
                if (userInstrumentInfo != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = userInstrumentInfo.iterator();
                    while (it2.hasNext()) {
                        String logoUrl = ((Mg.LksRT6) it2.next()).getLogoUrl();
                        if (logoUrl == null || StringsKt.isBlank(logoUrl)) {
                            logoUrl = null;
                        }
                        if (logoUrl != null) {
                            arrayList2.add(logoUrl);
                        }
                    }
                    arrayList = arrayList2;
                }
                uthLocal8.myMyVU(arrayList);
            }
            List<Mg.LksRT6> userInstrumentInfo2 = paymentHistoryTransactionItems.getUserInstrumentInfo();
            String str = " ";
            if (userInstrumentInfo2 != null) {
                if (userInstrumentInfo2.size() == 1) {
                    str = ((Object) " ") + userInstrumentInfo2.get(0).getInstrumentName();
                } else if (userInstrumentInfo2.size() > 1) {
                    str = ((Object) " ") + userInstrumentInfo2.get(0).getInstrumentName() + " and " + userInstrumentInfo2.get(1).getInstrumentName();
                }
            }
            Mg.Jg4Z0Io9 uthLocal9 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal9 != null) {
                String strOyaOvpOs = uthLocal9.oyaOvpOs();
                uthLocal9.f4bPf((strOyaOvpOs != null ? strOyaOvpOs : "") + ((Object) str));
            }
        }
    }

    public final void rjljd6i(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        String name;
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal != null) {
            String narration = paymentHistoryTransactionItems.getNarration();
            if (narration == null || narration.length() == 0) {
                SecondPartyInfo secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
                name = secondPartyInfo != null ? secondPartyInfo.getName() : null;
            } else {
                name = paymentHistoryTransactionItems.getNarration();
            }
            uthLocal.wtGiK9b(name);
        }
    }

    public final String uTIfLNK0() {
        String strD3penA = RNKsLmd.eszJ2B0a.d3penA();
        return AAnYcst.eszJ2B0a.rjljd6i(("en".equals(strD3penA) || CJRConstants.HINGLISH_CODE.equals(strD3penA)) ? "dd MMM" : p497q7.SFMiYa.BUS_SEARCH_JOURNEY_DATE_FORMAT);
    }

    public final void uYRSwDm(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal != null) {
            uthLocal.jdF33N(Intrinsics.areEqual(PPSUtility.eszJ2B0a.zDWsfFRp(paymentHistoryTransactionItems.getVerticalID()), net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst.MY3jR.eszJ2B0a));
        }
    }

    public final void yxejkub(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal != null) {
            uthLocal.gA0EO(GTMLoader.eszJ2B0a.rjEcYLh() && Intrinsics.areEqual(PPSUtility.eszJ2B0a.zDWsfFRp(paymentHistoryTransactionItems.getVerticalID()), net.one97.paytm.passbook.ptl.utility.ppsevent.AAnYcst.MY3jR.eszJ2B0a));
        }
    }

    public final String zDWsfFRp(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        String txnActionLabel = paymentHistoryTransactionItems.getTxnActionLabel();
        if (txnActionLabel == null) {
            txnActionLabel = "";
        }
        String string = StringsKt.trim((CharSequence) new Regex("\\s+on$").replace(StringsKt.trim((CharSequence) txnActionLabel).toString(), "")).toString();
        if (!StringsKt.isBlank(string)) {
            return string;
        }
        Integer txnIndicator = paymentHistoryTransactionItems.getTxnIndicator();
        return (txnIndicator != null && txnIndicator.intValue() == p141ei.RFQ3AA8.CREDIT.getValue()) ? RNKsLmd.eszJ2B0a.htsFy(net.one97.paytm.passbook.Gyx10a.a11y_credited) : RNKsLmd.eszJ2B0a.htsFy(net.one97.paytm.passbook.Gyx10a.a11y_debited);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    public final void zPJpxWz(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        String strHtsFy;
        String string;
        Integer numUTIfLNK0;
        String strHtsFy2;
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
        String strRjljd6i = uthLocal != null ? uthLocal.rjljd6i() : null;
        if (strRjljd6i == null) {
            strRjljd6i = "";
        }
        if (StringsKt.isBlank(strRjljd6i)) {
            SecondPartyInfo secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
            strRjljd6i = secondPartyInfo != null ? secondPartyInfo.getName() : null;
            if (strRjljd6i == null) {
                strRjljd6i = "";
            }
        }
        Mg.Jg4Z0Io9 uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
        String strELbhX59K = uthLocal2 != null ? uthLocal2.eLbhX59K() : null;
        String str = strELbhX59K != null ? strELbhX59K : "";
        String strELbhX59K2 = eLbhX59K(paymentHistoryTransactionItems);
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        String strHtsFy3 = rNKsLmd.htsFy(net.one97.paytm.passbook.Gyx10a.a11y_double_tap_for_details);
        if (StringsKt.isBlank(strRjljd6i) || StringsKt.isBlank(str) || StringsKt.isBlank(strELbhX59K2)) {
            Mg.Jg4Z0Io9 uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal3 != null) {
                uthLocal3.ceTXybVl(null);
                return;
            }
            return;
        }
        Integer statusKey = paymentHistoryTransactionItems.getStatusKey();
        int value = p141ei.LNd998w.SUCCESS.getValue();
        if (statusKey != null && statusKey.intValue() == value) {
            String strZDWsfFRp = zDWsfFRp(paymentHistoryTransactionItems);
            int i10 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_success_item;
            AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
            string = applicationContext.getString(i10, aAnYcst.zDWsfFRp(strRjljd6i), str, strZDWsfFRp, aAnYcst.osx7Pl0E(strELbhX59K2), strHtsFy3);
        } else {
            Mg.Jg4Z0Io9 uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal4 == null || (numUTIfLNK0 = uthLocal4.uTIfLNK0()) == null || (strHtsFy2 = rNKsLmd.htsFy(numUTIfLNK0.intValue())) == null || (strHtsFy = StringsKt.trim((CharSequence) strHtsFy2).toString()) == null) {
                strHtsFy = rNKsLmd.htsFy(net.one97.paytm.passbook.Gyx10a.pb_pending);
            } else {
                if (StringsKt.isBlank(strHtsFy)) {
                    strHtsFy = rNKsLmd.htsFy(net.one97.paytm.passbook.Gyx10a.pb_pending);
                }
                if (strHtsFy == null) {
                    strHtsFy = rNKsLmd.htsFy(net.one97.paytm.passbook.Gyx10a.pb_pending);
                }
            }
            int i11 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_failed_or_pending_item;
            AAnYcst aAnYcst2 = AAnYcst.eszJ2B0a;
            string = applicationContext.getString(i11, strHtsFy, aAnYcst2.zDWsfFRp(strRjljd6i), str, aAnYcst2.osx7Pl0E(strELbhX59K2), strHtsFy3);
        }
        Intrinsics.checkNotNull(string);
        Mg.Jg4Z0Io9 uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
        if (uthLocal5 != null) {
            uthLocal5.ceTXybVl(string);
        }
    }
}
