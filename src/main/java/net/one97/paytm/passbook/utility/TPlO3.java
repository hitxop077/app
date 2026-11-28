package net.one97.paytm.passbook.utility;

import Ig.Details;
import Ig.Instrument;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TPlO3 extends androidx.recyclerview.widget.JQAVH.AAnYcst {
    public final ArrayList aXYSYCVY;
    public final ArrayList eszJ2B0a;

    public TPlO3(ArrayList arrayList, ArrayList arrayList2) {
        this.eszJ2B0a = arrayList;
        this.aXYSYCVY = arrayList2;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areContentsTheSame(int i10, int i11) {
        Mg.U080F u080f;
        Mg.U080F u080f2;
        Mg.U080F u080f3;
        Mg.U080F u080f4;
        Mg.U080F u080f5;
        Mg.U080F u080f6;
        Mg.U080F u080f7;
        Mg.U080F u080f8;
        Mg.U080F u080f9;
        Mg.U080F u080f10;
        Mg.U080F u080f11;
        Mg.U080F u080f12;
        Mg.U080F u080f13;
        Mg.U080F u080f14;
        Mg.U080F u080f15;
        Mg.U080F u080f16;
        Mg.U080F u080f17;
        Mg.U080F u080f18;
        Mg.U080F u080f19;
        Mg.U080F u080f20;
        Mg.U080F u080f21;
        Mg.U080F u080f22;
        Mg.U080F u080f23;
        Mg.U080F u080f24;
        Mg.U080F u080f25;
        Mg.U080F u080f26;
        Mg.U080F u080f27;
        Mg.U080F u080f28;
        Mg.U080F u080f29;
        Mg.U080F u080f30;
        Mg.U080F u080f31;
        Mg.U080F u080f32;
        Mg.U080F u080f33;
        Mg.U080F u080f34;
        String subHeaderText;
        UthSearchFilterMetaDataModel metaDataModel;
        Mg.U080F u080f35;
        Mg.U080F u080f36;
        Mg.U080F u080f37;
        Mg.U080F u080f38;
        Mg.U080F u080f39;
        Mg.U080F u080f40;
        Mg.U080F u080f41;
        Mg.U080F u080f42;
        Mg.U080F u080f43;
        Mg.U080F u080f44;
        Mg.U080F u080f45;
        Mg.U080F u080f46;
        ArrayList arrayList = this.eszJ2B0a;
        Mg.JmXmcSi jmXmcSiELbhX59K = null;
        jmXmcSiELbhX59K = null;
        if (((arrayList == null || (u080f46 = (Mg.U080F) arrayList.get(i10)) == null) ? null : u080f46.eLbhX59K()) instanceof Instrument) {
            ArrayList arrayList2 = this.aXYSYCVY;
            if (((arrayList2 == null || (u080f45 = (Mg.U080F) arrayList2.get(i11)) == null) ? null : u080f45.eLbhX59K()) instanceof Instrument) {
                ArrayList arrayList3 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K2 = (arrayList3 == null || (u080f44 = (Mg.U080F) arrayList3.get(i10)) == null) ? null : u080f44.eLbhX59K();
                Instrument instrument = jmXmcSiELbhX59K2 instanceof Instrument ? (Instrument) jmXmcSiELbhX59K2 : null;
                if (instrument == null) {
                    return false;
                }
                ArrayList arrayList4 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K3 = (arrayList4 == null || (u080f43 = (Mg.U080F) arrayList4.get(i11)) == null) ? null : u080f43.eLbhX59K();
                Instrument instrument2 = jmXmcSiELbhX59K3 instanceof Instrument ? (Instrument) jmXmcSiELbhX59K3 : null;
                if (instrument2 == null || instrument.getOrder() != instrument2.getOrder() || instrument.isExpanded() != instrument2.isExpanded() || instrument.isSubInstrumentExpanded() != instrument2.isSubInstrumentExpanded() || !Intrinsics.areEqual(instrument.isLoading(), instrument2.isLoading())) {
                    return false;
                }
                Details instrumentDetails = instrument.getInstrumentDetails();
                Boolean boolValueOf = instrumentDetails != null ? Boolean.valueOf(instrumentDetails.getHidden()) : null;
                Details instrumentDetails2 = instrument2.getInstrumentDetails();
                return Intrinsics.areEqual(boolValueOf, instrumentDetails2 != null ? Boolean.valueOf(instrumentDetails2.getHidden()) : null);
            }
        }
        ArrayList arrayList5 = this.eszJ2B0a;
        if (((arrayList5 == null || (u080f42 = (Mg.U080F) arrayList5.get(i10)) == null) ? null : u080f42.eLbhX59K()) instanceof PaymentHistoryTransactionItems) {
            ArrayList arrayList6 = this.aXYSYCVY;
            if (((arrayList6 == null || (u080f41 = (Mg.U080F) arrayList6.get(i11)) == null) ? null : u080f41.eLbhX59K()) instanceof PaymentHistoryTransactionItems) {
                ArrayList arrayList7 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K4 = (arrayList7 == null || (u080f40 = (Mg.U080F) arrayList7.get(i10)) == null) ? null : u080f40.eLbhX59K();
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K4 instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K4 : null;
                if (paymentHistoryTransactionItems == null) {
                    return false;
                }
                ArrayList arrayList8 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K5 = (arrayList8 == null || (u080f39 = (Mg.U080F) arrayList8.get(i11)) == null) ? null : u080f39.eLbhX59K();
                PaymentHistoryTransactionItems paymentHistoryTransactionItems2 = jmXmcSiELbhX59K5 instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K5 : null;
                if (paymentHistoryTransactionItems2 == null || !Intrinsics.areEqual(paymentHistoryTransactionItems.getSourceTxnId(), paymentHistoryTransactionItems2.getSourceTxnId()) || !Intrinsics.areEqual(paymentHistoryTransactionItems.getStatusKey(), paymentHistoryTransactionItems2.getStatusKey())) {
                    return false;
                }
                Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
                String strRjljd6i = uthLocal != null ? uthLocal.rjljd6i() : null;
                Mg.Jg4Z0Io9 uthLocal2 = paymentHistoryTransactionItems2.getUthLocal();
                if (!Intrinsics.areEqual(strRjljd6i, uthLocal2 != null ? uthLocal2.rjljd6i() : null)) {
                    return false;
                }
                Mg.Jg4Z0Io9 uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                Integer numOsx7Pl0E = uthLocal3 != null ? uthLocal3.osx7Pl0E() : null;
                Mg.Jg4Z0Io9 uthLocal4 = paymentHistoryTransactionItems2.getUthLocal();
                if (!Intrinsics.areEqual(numOsx7Pl0E, uthLocal4 != null ? uthLocal4.osx7Pl0E() : null)) {
                    return false;
                }
                Mg.Jg4Z0Io9 uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
                Object objQ1ORKN = uthLocal5 != null ? uthLocal5.q1ORKN() : null;
                Mg.Jg4Z0Io9 uthLocal6 = paymentHistoryTransactionItems2.getUthLocal();
                if (!Intrinsics.areEqual(objQ1ORKN, uthLocal6 != null ? uthLocal6.q1ORKN() : null)) {
                    return false;
                }
                Mg.Jg4Z0Io9 uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
                String strQLLw0g = uthLocal7 != null ? uthLocal7.qLLw0g() : null;
                Mg.Jg4Z0Io9 uthLocal8 = paymentHistoryTransactionItems2.getUthLocal();
                return Intrinsics.areEqual(strQLLw0g, uthLocal8 != null ? uthLocal8.qLLw0g() : null) && Intrinsics.areEqual(paymentHistoryTransactionItems.getTxnTag(), paymentHistoryTransactionItems2.getTxnTag());
            }
        }
        ArrayList arrayList9 = this.eszJ2B0a;
        if (((arrayList9 == null || (u080f38 = (Mg.U080F) arrayList9.get(i10)) == null) ? null : u080f38.eLbhX59K()) instanceof Mg.XbU7b) {
            ArrayList arrayList10 = this.aXYSYCVY;
            if (((arrayList10 == null || (u080f37 = (Mg.U080F) arrayList10.get(i11)) == null) ? null : u080f37.eLbhX59K()) instanceof Mg.XbU7b) {
                ArrayList arrayList11 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K6 = (arrayList11 == null || (u080f36 = (Mg.U080F) arrayList11.get(i10)) == null) ? null : u080f36.eLbhX59K();
                Mg.XbU7b xbU7b = jmXmcSiELbhX59K6 instanceof Mg.XbU7b ? (Mg.XbU7b) jmXmcSiELbhX59K6 : null;
                if (xbU7b == null) {
                    return false;
                }
                ArrayList arrayList12 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K7 = (arrayList12 == null || (u080f35 = (Mg.U080F) arrayList12.get(i11)) == null) ? null : u080f35.eLbhX59K();
                Mg.XbU7b xbU7b2 = jmXmcSiELbhX59K7 instanceof Mg.XbU7b ? (Mg.XbU7b) jmXmcSiELbhX59K7 : null;
                return xbU7b2 != null && xbU7b.getUthFilterLogoEnabled() == xbU7b2.getUthFilterLogoEnabled() && (subHeaderText = xbU7b.getSubHeaderText()) != null && subHeaderText.equals(xbU7b2.getSubHeaderText()) && (metaDataModel = xbU7b.getMetaDataModel()) != null && metaDataModel.equals(xbU7b2.getMetaDataModel()) && xbU7b.getRefreshStripState() == xbU7b2.getRefreshStripState() && xbU7b.isTransactionVisible() == xbU7b2.isTransactionVisible() && Intrinsics.areEqual(xbU7b.getAccountFilters(), xbU7b2.getAccountFilters()) && xbU7b.isDownloadCtaVisible() == xbU7b2.isDownloadCtaVisible();
            }
        }
        ArrayList arrayList13 = this.eszJ2B0a;
        if (((arrayList13 == null || (u080f34 = (Mg.U080F) arrayList13.get(i10)) == null) ? null : u080f34.eLbhX59K()) instanceof Lg.RFQ3AA8) {
            ArrayList arrayList14 = this.aXYSYCVY;
            if (((arrayList14 == null || (u080f33 = (Mg.U080F) arrayList14.get(i11)) == null) ? null : u080f33.eLbhX59K()) instanceof Lg.RFQ3AA8) {
                ArrayList arrayList15 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K8 = (arrayList15 == null || (u080f32 = (Mg.U080F) arrayList15.get(i10)) == null) ? null : u080f32.eLbhX59K();
                Lg.RFQ3AA8 rfq3aa8 = jmXmcSiELbhX59K8 instanceof Lg.RFQ3AA8 ? (Lg.RFQ3AA8) jmXmcSiELbhX59K8 : null;
                if (rfq3aa8 == null) {
                    return false;
                }
                ArrayList arrayList16 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K9 = (arrayList16 == null || (u080f31 = (Mg.U080F) arrayList16.get(i11)) == null) ? null : u080f31.eLbhX59K();
                Lg.RFQ3AA8 rfq3aa9 = jmXmcSiELbhX59K9 instanceof Lg.RFQ3AA8 ? (Lg.RFQ3AA8) jmXmcSiELbhX59K9 : null;
                if (rfq3aa9 == null || !Intrinsics.areEqual(rfq3aa8.isPrimary(), rfq3aa9.isPrimary())) {
                    return false;
                }
                Lg.MY3jR checkBalanceStatus = rfq3aa8.getCheckBalanceStatus();
                Boolean boolValueOf2 = checkBalanceStatus != null ? Boolean.valueOf(checkBalanceStatus.isLoading()) : null;
                Lg.MY3jR checkBalanceStatus2 = rfq3aa9.getCheckBalanceStatus();
                if (!Intrinsics.areEqual(boolValueOf2, checkBalanceStatus2 != null ? Boolean.valueOf(checkBalanceStatus2.isLoading()) : null)) {
                    return false;
                }
                Lg.MY3jR checkBalanceStatus3 = rfq3aa8.getCheckBalanceStatus();
                String errorConstant = checkBalanceStatus3 != null ? checkBalanceStatus3.getErrorConstant() : null;
                Lg.MY3jR checkBalanceStatus4 = rfq3aa9.getCheckBalanceStatus();
                if (!Intrinsics.areEqual(errorConstant, checkBalanceStatus4 != null ? checkBalanceStatus4.getErrorConstant() : null)) {
                    return false;
                }
                Lg.MY3jR checkBalanceStatus5 = rfq3aa8.getCheckBalanceStatus();
                String message = checkBalanceStatus5 != null ? checkBalanceStatus5.getMessage() : null;
                Lg.MY3jR checkBalanceStatus6 = rfq3aa9.getCheckBalanceStatus();
                if (!Intrinsics.areEqual(message, checkBalanceStatus6 != null ? checkBalanceStatus6.getMessage() : null)) {
                    return false;
                }
                Lg.MY3jR checkBalanceStatus7 = rfq3aa8.getCheckBalanceStatus();
                String availableBalance = checkBalanceStatus7 != null ? checkBalanceStatus7.getAvailableBalance() : null;
                Lg.MY3jR checkBalanceStatus8 = rfq3aa9.getCheckBalanceStatus();
                if (!Intrinsics.areEqual(availableBalance, checkBalanceStatus8 != null ? checkBalanceStatus8.getAvailableBalance() : null)) {
                    return false;
                }
                Lg.MY3jR checkBalanceStatus9 = rfq3aa8.getCheckBalanceStatus();
                String totalBalance = checkBalanceStatus9 != null ? checkBalanceStatus9.getTotalBalance() : null;
                Lg.MY3jR checkBalanceStatus10 = rfq3aa9.getCheckBalanceStatus();
                return Intrinsics.areEqual(totalBalance, checkBalanceStatus10 != null ? checkBalanceStatus10.getTotalBalance() : null) && Intrinsics.areEqual(rfq3aa8.getUpiBanner(), rfq3aa9.getUpiBanner());
            }
        }
        ArrayList arrayList17 = this.eszJ2B0a;
        if (((arrayList17 == null || (u080f30 = (Mg.U080F) arrayList17.get(i10)) == null) ? null : u080f30.eLbhX59K()) instanceof Mg.W7Cnq5) {
            ArrayList arrayList18 = this.aXYSYCVY;
            if (((arrayList18 == null || (u080f29 = (Mg.U080F) arrayList18.get(i11)) == null) ? null : u080f29.eLbhX59K()) instanceof Mg.W7Cnq5) {
                ArrayList arrayList19 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K10 = (arrayList19 == null || (u080f28 = (Mg.U080F) arrayList19.get(i10)) == null) ? null : u080f28.eLbhX59K();
                Mg.W7Cnq5 w7Cnq5 = jmXmcSiELbhX59K10 instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K10 : null;
                if (w7Cnq5 == null) {
                    return false;
                }
                ArrayList arrayList20 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K11 = (arrayList20 == null || (u080f27 = (Mg.U080F) arrayList20.get(i11)) == null) ? null : u080f27.eLbhX59K();
                Mg.W7Cnq5 w7Cnq6 = jmXmcSiELbhX59K11 instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K11 : null;
                return w7Cnq6 != null && Intrinsics.areEqual(w7Cnq5.getTxnDate(), w7Cnq6.getTxnDate()) && Intrinsics.areEqual(w7Cnq5.getSpendSummaryState(), w7Cnq6.getSpendSummaryState()) && Intrinsics.areEqual(w7Cnq5.getMonthlySpendBar(), w7Cnq6.getMonthlySpendBar());
            }
        }
        ArrayList arrayList21 = this.eszJ2B0a;
        if (((arrayList21 == null || (u080f26 = (Mg.U080F) arrayList21.get(i10)) == null) ? null : u080f26.eLbhX59K()) instanceof Mg.MY3jR) {
            ArrayList arrayList22 = this.aXYSYCVY;
            if (((arrayList22 == null || (u080f25 = (Mg.U080F) arrayList22.get(i11)) == null) ? null : u080f25.eLbhX59K()) instanceof Mg.MY3jR) {
                ArrayList arrayList23 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K12 = (arrayList23 == null || (u080f24 = (Mg.U080F) arrayList23.get(i10)) == null) ? null : u080f24.eLbhX59K();
                Mg.MY3jR mY3jR = jmXmcSiELbhX59K12 instanceof Mg.MY3jR ? (Mg.MY3jR) jmXmcSiELbhX59K12 : null;
                if (mY3jR == null) {
                    return false;
                }
                ArrayList arrayList24 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K13 = (arrayList24 == null || (u080f23 = (Mg.U080F) arrayList24.get(i11)) == null) ? null : u080f23.eLbhX59K();
                Mg.MY3jR mY3jR2 = jmXmcSiELbhX59K13 instanceof Mg.MY3jR ? (Mg.MY3jR) jmXmcSiELbhX59K13 : null;
                return mY3jR2 != null && Intrinsics.areEqual(mY3jR.getUrl(), mY3jR2.getUrl()) && mY3jR.getOrder() == mY3jR2.getOrder();
            }
        }
        ArrayList arrayList25 = this.eszJ2B0a;
        if (((arrayList25 == null || (u080f22 = (Mg.U080F) arrayList25.get(i10)) == null) ? null : u080f22.eLbhX59K()) instanceof Mg.Lx1jI) {
            ArrayList arrayList26 = this.aXYSYCVY;
            if (((arrayList26 == null || (u080f21 = (Mg.U080F) arrayList26.get(i11)) == null) ? null : u080f21.eLbhX59K()) instanceof Mg.Lx1jI) {
                ArrayList arrayList27 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K14 = (arrayList27 == null || (u080f20 = (Mg.U080F) arrayList27.get(i10)) == null) ? null : u080f20.eLbhX59K();
                Mg.Lx1jI lx1jI = jmXmcSiELbhX59K14 instanceof Mg.Lx1jI ? (Mg.Lx1jI) jmXmcSiELbhX59K14 : null;
                if (lx1jI == null) {
                    return false;
                }
                ArrayList arrayList28 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K15 = (arrayList28 == null || (u080f19 = (Mg.U080F) arrayList28.get(i11)) == null) ? null : u080f19.eLbhX59K();
                Mg.Lx1jI lx1jI2 = jmXmcSiELbhX59K15 instanceof Mg.Lx1jI ? (Mg.Lx1jI) jmXmcSiELbhX59K15 : null;
                return lx1jI2 != null && lx1jI.getShow() == lx1jI2.getShow();
            }
        }
        ArrayList arrayList29 = this.eszJ2B0a;
        if (((arrayList29 == null || (u080f18 = (Mg.U080F) arrayList29.get(i10)) == null) ? null : u080f18.eLbhX59K()) instanceof Mg.AAnYcst) {
            ArrayList arrayList30 = this.aXYSYCVY;
            if (((arrayList30 == null || (u080f17 = (Mg.U080F) arrayList30.get(i11)) == null) ? null : u080f17.eLbhX59K()) instanceof Mg.AAnYcst) {
                ArrayList arrayList31 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K16 = (arrayList31 == null || (u080f16 = (Mg.U080F) arrayList31.get(i10)) == null) ? null : u080f16.eLbhX59K();
                Mg.AAnYcst aAnYcst = jmXmcSiELbhX59K16 instanceof Mg.AAnYcst ? (Mg.AAnYcst) jmXmcSiELbhX59K16 : null;
                if (aAnYcst == null) {
                    return false;
                }
                ArrayList arrayList32 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K17 = (arrayList32 == null || (u080f15 = (Mg.U080F) arrayList32.get(i11)) == null) ? null : u080f15.eLbhX59K();
                Mg.AAnYcst aAnYcst2 = jmXmcSiELbhX59K17 instanceof Mg.AAnYcst ? (Mg.AAnYcst) jmXmcSiELbhX59K17 : null;
                return aAnYcst2 != null && Intrinsics.areEqual(aAnYcst.getErrorMessage(), aAnYcst2.getErrorMessage());
            }
        }
        ArrayList arrayList33 = this.eszJ2B0a;
        if (((arrayList33 == null || (u080f14 = (Mg.U080F) arrayList33.get(i10)) == null) ? null : u080f14.eLbhX59K()) instanceof p744yh.MY3jR) {
            ArrayList arrayList34 = this.aXYSYCVY;
            if (((arrayList34 == null || (u080f13 = (Mg.U080F) arrayList34.get(i11)) == null) ? null : u080f13.eLbhX59K()) instanceof p744yh.MY3jR) {
                ArrayList arrayList35 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K18 = (arrayList35 == null || (u080f12 = (Mg.U080F) arrayList35.get(i10)) == null) ? null : u080f12.eLbhX59K();
                p744yh.MY3jR mY3jR3 = jmXmcSiELbhX59K18 instanceof p744yh.MY3jR ? (p744yh.MY3jR) jmXmcSiELbhX59K18 : null;
                if (mY3jR3 == null) {
                    return false;
                }
                ArrayList arrayList36 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K19 = (arrayList36 == null || (u080f11 = (Mg.U080F) arrayList36.get(i11)) == null) ? null : u080f11.eLbhX59K();
                p744yh.MY3jR mY3jR4 = jmXmcSiELbhX59K19 instanceof p744yh.MY3jR ? (p744yh.MY3jR) jmXmcSiELbhX59K19 : null;
                return mY3jR4 != null && Intrinsics.areEqual(mY3jR3.getErrorMsg(), mY3jR4.getErrorMsg());
            }
        }
        ArrayList arrayList37 = this.eszJ2B0a;
        if (((arrayList37 == null || (u080f10 = (Mg.U080F) arrayList37.get(i10)) == null) ? null : u080f10.eLbhX59K()) instanceof Mg.Bv3FS) {
            ArrayList arrayList38 = this.aXYSYCVY;
            if (((arrayList38 == null || (u080f9 = (Mg.U080F) arrayList38.get(i11)) == null) ? null : u080f9.eLbhX59K()) instanceof Mg.Bv3FS) {
                ArrayList arrayList39 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K20 = (arrayList39 == null || (u080f8 = (Mg.U080F) arrayList39.get(i10)) == null) ? null : u080f8.eLbhX59K();
                Mg.Bv3FS bv3FS = jmXmcSiELbhX59K20 instanceof Mg.Bv3FS ? (Mg.Bv3FS) jmXmcSiELbhX59K20 : null;
                if (bv3FS == null) {
                    return false;
                }
                ArrayList arrayList40 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K21 = (arrayList40 == null || (u080f7 = (Mg.U080F) arrayList40.get(i11)) == null) ? null : u080f7.eLbhX59K();
                Mg.Bv3FS bv3FS2 = jmXmcSiELbhX59K21 instanceof Mg.Bv3FS ? (Mg.Bv3FS) jmXmcSiELbhX59K21 : null;
                return bv3FS2 != null && bv3FS.getShow() == bv3FS2.getShow();
            }
        }
        ArrayList arrayList41 = this.eszJ2B0a;
        if (((arrayList41 == null || (u080f6 = (Mg.U080F) arrayList41.get(i10)) == null) ? null : u080f6.eLbhX59K()) instanceof p716xi.AAnYcst) {
            ArrayList arrayList42 = this.aXYSYCVY;
            if (((arrayList42 == null || (u080f5 = (Mg.U080F) arrayList42.get(i11)) == null) ? null : u080f5.eLbhX59K()) instanceof p716xi.AAnYcst) {
                return Intrinsics.areEqual(((Mg.U080F) this.eszJ2B0a.get(i10)).eLbhX59K(), ((Mg.U080F) this.aXYSYCVY.get(i11)).eLbhX59K());
            }
        }
        ArrayList arrayList43 = this.eszJ2B0a;
        if (((arrayList43 == null || (u080f4 = (Mg.U080F) arrayList43.get(i10)) == null) ? null : u080f4.eLbhX59K()) instanceof Mg.RFQ3AA8) {
            ArrayList arrayList44 = this.aXYSYCVY;
            if (((arrayList44 == null || (u080f3 = (Mg.U080F) arrayList44.get(i11)) == null) ? null : u080f3.eLbhX59K()) instanceof Mg.RFQ3AA8) {
                return Intrinsics.areEqual(((Mg.U080F) this.eszJ2B0a.get(i10)).eLbhX59K(), ((Mg.U080F) this.aXYSYCVY.get(i11)).eLbhX59K());
            }
        }
        ArrayList arrayList45 = this.eszJ2B0a;
        if (!(((arrayList45 == null || (u080f2 = (Mg.U080F) arrayList45.get(i10)) == null) ? null : u080f2.eLbhX59K()) instanceof Mg.N1vNRFSd)) {
            return false;
        }
        ArrayList arrayList46 = this.aXYSYCVY;
        if (arrayList46 != null && (u080f = (Mg.U080F) arrayList46.get(i11)) != null) {
            jmXmcSiELbhX59K = u080f.eLbhX59K();
        }
        if (jmXmcSiELbhX59K instanceof Mg.N1vNRFSd) {
            return Intrinsics.areEqual(((Mg.U080F) this.eszJ2B0a.get(i10)).eLbhX59K(), ((Mg.U080F) this.aXYSYCVY.get(i11)).eLbhX59K());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areItemsTheSame(int i10, int i11) {
        Mg.U080F u080f;
        Mg.U080F u080f2;
        Mg.U080F u080f3;
        Mg.U080F u080f4;
        Mg.U080F u080f5;
        Mg.U080F u080f6;
        Mg.U080F u080f7;
        Mg.U080F u080f8;
        Mg.U080F u080f9;
        Mg.U080F u080f10;
        Mg.U080F u080f11;
        Mg.U080F u080f12;
        Mg.U080F u080f13;
        Mg.U080F u080f14;
        Mg.U080F u080f15;
        Mg.U080F u080f16;
        Mg.U080F u080f17;
        Mg.U080F u080f18;
        Mg.U080F u080f19;
        Mg.U080F u080f20;
        Mg.U080F u080f21;
        Mg.U080F u080f22;
        Mg.U080F u080f23;
        Mg.U080F u080f24;
        Mg.U080F u080f25;
        Mg.U080F u080f26;
        Mg.U080F u080f27;
        Mg.U080F u080f28;
        Mg.U080F u080f29;
        Mg.U080F u080f30;
        ArrayList arrayList = this.eszJ2B0a;
        Mg.JmXmcSi jmXmcSiELbhX59K = null;
        jmXmcSiELbhX59K = null;
        if (((arrayList == null || (u080f30 = (Mg.U080F) CollectionsKt.getOrNull(arrayList, i10)) == null) ? null : u080f30.eLbhX59K()) instanceof Instrument) {
            ArrayList arrayList2 = this.aXYSYCVY;
            if (((arrayList2 == null || (u080f29 = (Mg.U080F) CollectionsKt.getOrNull(arrayList2, i11)) == null) ? null : u080f29.eLbhX59K()) instanceof Instrument) {
                ArrayList arrayList3 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K2 = (arrayList3 == null || (u080f28 = (Mg.U080F) CollectionsKt.getOrNull(arrayList3, i10)) == null) ? null : u080f28.eLbhX59K();
                Instrument instrument = jmXmcSiELbhX59K2 instanceof Instrument ? (Instrument) jmXmcSiELbhX59K2 : null;
                if (instrument == null) {
                    return false;
                }
                ArrayList arrayList4 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K3 = (arrayList4 == null || (u080f27 = (Mg.U080F) CollectionsKt.getOrNull(arrayList4, i11)) == null) ? null : u080f27.eLbhX59K();
                Instrument instrument2 = jmXmcSiELbhX59K3 instanceof Instrument ? (Instrument) jmXmcSiELbhX59K3 : null;
                return instrument2 != null && instrument.getOrder() == instrument2.getOrder();
            }
        }
        ArrayList arrayList5 = this.eszJ2B0a;
        if (((arrayList5 == null || (u080f26 = (Mg.U080F) CollectionsKt.getOrNull(arrayList5, i10)) == null) ? null : u080f26.eLbhX59K()) instanceof PaymentHistoryTransactionItems) {
            ArrayList arrayList6 = this.aXYSYCVY;
            if (((arrayList6 == null || (u080f25 = (Mg.U080F) CollectionsKt.getOrNull(arrayList6, i11)) == null) ? null : u080f25.eLbhX59K()) instanceof PaymentHistoryTransactionItems) {
                ArrayList arrayList7 = this.eszJ2B0a;
                Mg.JmXmcSi jmXmcSiELbhX59K4 = (arrayList7 == null || (u080f24 = (Mg.U080F) CollectionsKt.getOrNull(arrayList7, i10)) == null) ? null : u080f24.eLbhX59K();
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K4 instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K4 : null;
                if (paymentHistoryTransactionItems == null) {
                    return false;
                }
                ArrayList arrayList8 = this.aXYSYCVY;
                Mg.JmXmcSi jmXmcSiELbhX59K5 = (arrayList8 == null || (u080f23 = (Mg.U080F) CollectionsKt.getOrNull(arrayList8, i11)) == null) ? null : u080f23.eLbhX59K();
                PaymentHistoryTransactionItems paymentHistoryTransactionItems2 = jmXmcSiELbhX59K5 instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K5 : null;
                return paymentHistoryTransactionItems2 != null && Intrinsics.areEqual(paymentHistoryTransactionItems.getSourceTxnId(), paymentHistoryTransactionItems2.getSourceTxnId());
            }
        }
        ArrayList arrayList9 = this.eszJ2B0a;
        if (((arrayList9 == null || (u080f22 = (Mg.U080F) CollectionsKt.getOrNull(arrayList9, i10)) == null) ? null : u080f22.eLbhX59K()) instanceof Mg.XbU7b) {
            ArrayList arrayList10 = this.aXYSYCVY;
            if (((arrayList10 == null || (u080f21 = (Mg.U080F) CollectionsKt.getOrNull(arrayList10, i11)) == null) ? null : u080f21.eLbhX59K()) instanceof Mg.XbU7b) {
                return true;
            }
        }
        ArrayList arrayList11 = this.eszJ2B0a;
        if (((arrayList11 == null || (u080f20 = (Mg.U080F) CollectionsKt.getOrNull(arrayList11, i10)) == null) ? null : u080f20.eLbhX59K()) instanceof Lg.RFQ3AA8) {
            ArrayList arrayList12 = this.aXYSYCVY;
            if (((arrayList12 == null || (u080f19 = (Mg.U080F) CollectionsKt.getOrNull(arrayList12, i11)) == null) ? null : u080f19.eLbhX59K()) instanceof Lg.RFQ3AA8) {
                return true;
            }
        }
        ArrayList arrayList13 = this.eszJ2B0a;
        if (((arrayList13 == null || (u080f18 = (Mg.U080F) CollectionsKt.getOrNull(arrayList13, i10)) == null) ? null : u080f18.eLbhX59K()) instanceof Mg.W7Cnq5) {
            ArrayList arrayList14 = this.aXYSYCVY;
            if (((arrayList14 == null || (u080f17 = (Mg.U080F) CollectionsKt.getOrNull(arrayList14, i11)) == null) ? null : u080f17.eLbhX59K()) instanceof Mg.W7Cnq5) {
                return true;
            }
        }
        ArrayList arrayList15 = this.eszJ2B0a;
        if (((arrayList15 == null || (u080f16 = (Mg.U080F) CollectionsKt.getOrNull(arrayList15, i10)) == null) ? null : u080f16.eLbhX59K()) instanceof Mg.MY3jR) {
            ArrayList arrayList16 = this.aXYSYCVY;
            if (((arrayList16 == null || (u080f15 = (Mg.U080F) CollectionsKt.getOrNull(arrayList16, i11)) == null) ? null : u080f15.eLbhX59K()) instanceof Mg.MY3jR) {
                return true;
            }
        }
        ArrayList arrayList17 = this.eszJ2B0a;
        if (((arrayList17 == null || (u080f14 = (Mg.U080F) CollectionsKt.getOrNull(arrayList17, i10)) == null) ? null : u080f14.eLbhX59K()) instanceof Mg.Lx1jI) {
            ArrayList arrayList18 = this.aXYSYCVY;
            if (((arrayList18 == null || (u080f13 = (Mg.U080F) CollectionsKt.getOrNull(arrayList18, i11)) == null) ? null : u080f13.eLbhX59K()) instanceof Mg.Lx1jI) {
                return true;
            }
        }
        ArrayList arrayList19 = this.eszJ2B0a;
        if (((arrayList19 == null || (u080f12 = (Mg.U080F) CollectionsKt.getOrNull(arrayList19, i10)) == null) ? null : u080f12.eLbhX59K()) instanceof Mg.AAnYcst) {
            ArrayList arrayList20 = this.aXYSYCVY;
            if (((arrayList20 == null || (u080f11 = (Mg.U080F) CollectionsKt.getOrNull(arrayList20, i11)) == null) ? null : u080f11.eLbhX59K()) instanceof Mg.AAnYcst) {
                return true;
            }
        }
        ArrayList arrayList21 = this.eszJ2B0a;
        if (((arrayList21 == null || (u080f10 = (Mg.U080F) CollectionsKt.getOrNull(arrayList21, i10)) == null) ? null : u080f10.eLbhX59K()) instanceof p744yh.MY3jR) {
            ArrayList arrayList22 = this.aXYSYCVY;
            if (((arrayList22 == null || (u080f9 = (Mg.U080F) CollectionsKt.getOrNull(arrayList22, i11)) == null) ? null : u080f9.eLbhX59K()) instanceof p744yh.MY3jR) {
                return true;
            }
        }
        ArrayList arrayList23 = this.eszJ2B0a;
        if (((arrayList23 == null || (u080f8 = (Mg.U080F) CollectionsKt.getOrNull(arrayList23, i10)) == null) ? null : u080f8.eLbhX59K()) instanceof Mg.Bv3FS) {
            ArrayList arrayList24 = this.aXYSYCVY;
            if (((arrayList24 == null || (u080f7 = (Mg.U080F) CollectionsKt.getOrNull(arrayList24, i11)) == null) ? null : u080f7.eLbhX59K()) instanceof Mg.Bv3FS) {
                return true;
            }
        }
        ArrayList arrayList25 = this.eszJ2B0a;
        if (((arrayList25 == null || (u080f6 = (Mg.U080F) CollectionsKt.getOrNull(arrayList25, i10)) == null) ? null : u080f6.eLbhX59K()) instanceof p716xi.AAnYcst) {
            ArrayList arrayList26 = this.aXYSYCVY;
            if (((arrayList26 == null || (u080f5 = (Mg.U080F) CollectionsKt.getOrNull(arrayList26, i11)) == null) ? null : u080f5.eLbhX59K()) instanceof p716xi.AAnYcst) {
                return true;
            }
        }
        ArrayList arrayList27 = this.eszJ2B0a;
        if (((arrayList27 == null || (u080f4 = (Mg.U080F) CollectionsKt.getOrNull(arrayList27, i10)) == null) ? null : u080f4.eLbhX59K()) instanceof Mg.RFQ3AA8) {
            ArrayList arrayList28 = this.aXYSYCVY;
            if (((arrayList28 == null || (u080f3 = (Mg.U080F) CollectionsKt.getOrNull(arrayList28, i11)) == null) ? null : u080f3.eLbhX59K()) instanceof Mg.RFQ3AA8) {
                return true;
            }
        }
        ArrayList arrayList29 = this.eszJ2B0a;
        if (!(((arrayList29 == null || (u080f2 = (Mg.U080F) CollectionsKt.getOrNull(arrayList29, i10)) == null) ? null : u080f2.eLbhX59K()) instanceof Mg.N1vNRFSd)) {
            return false;
        }
        ArrayList arrayList30 = this.aXYSYCVY;
        if (arrayList30 != null && (u080f = (Mg.U080F) CollectionsKt.getOrNull(arrayList30, i11)) != null) {
            jmXmcSiELbhX59K = u080f.eLbhX59K();
        }
        return jmXmcSiELbhX59K instanceof Mg.N1vNRFSd;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public Object getChangePayload(int i10, int i11) {
        ArrayList arrayList = this.aXYSYCVY;
        if (arrayList != null) {
            return (Mg.U080F) arrayList.get(i11);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getNewListSize() {
        ArrayList arrayList = this.aXYSYCVY;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getOldListSize() {
        ArrayList arrayList = this.eszJ2B0a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }
}
