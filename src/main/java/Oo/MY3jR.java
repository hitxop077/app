package Oo;

import Bo.AAnYcst;
import Hj.XbU7b;
import Io.MandateItem;
import Io.MandatePayee;
import Io.MandatePayer;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.common.util.U080F;
import net.one97.storefront.utils.SFConstants;
import p363lp.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static /* synthetic */ AAnYcst dUI84(MY3jR mY3jR, MandateItem mandateItem, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return mY3jR.osx7Pl0E(mandateItem, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String ivfTYNl(Context context, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z10) {
            String string = context.getString(GU39Hcg.upi_one_time);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case -1738378111:
                if (!str.equals("WEEKLY")) {
                    return "";
                }
                String string2 = context.getString(GU39Hcg.lable_every_week);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case -1681232246:
                if (!str.equals("YEARLY")) {
                    return "";
                }
                String string3 = context.getString(GU39Hcg.lable_every_yearly);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case -602281453:
                if (!str.equals("ONETIME")) {
                    return "";
                }
                break;
            case 78600:
                if (!str.equals("OTM")) {
                    return "";
                }
                break;
            case 64808441:
                if (!str.equals("DAILY")) {
                    return "";
                }
                String string4 = context.getString(GU39Hcg.lable_daily);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 1134556285:
                if (!str.equals("HALFYEARLY")) {
                    return "";
                }
                String string5 = context.getString(GU39Hcg.lable_every_six_month);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 1271097434:
                if (!str.equals("FORTNIGHTLY")) {
                    return "";
                }
                String string6 = context.getString(GU39Hcg.lable_every_for_nightly);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 1297843654:
                if (!str.equals("BIMONTHLY")) {
                    return "";
                }
                String string7 = context.getString(GU39Hcg.lable_every_two_month);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            case 1720567065:
                if (!str.equals("QUARTERLY")) {
                    return "";
                }
                String string8 = context.getString(GU39Hcg.lable_every_four_month);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
            case 1896178312:
                if (!str.equals("ASPRESENTED")) {
                    return "";
                }
                String string9 = context.getString(GU39Hcg.label_as_presented);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return string9;
            case 1954618349:
                if (!str.equals("MONTHLY")) {
                    return "";
                }
                String string10 = context.getString(GU39Hcg.lable_every_month);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                return string10;
            default:
                return "";
        }
        String string11 = context.getString(GU39Hcg.upi_one_time);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        return string11;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String zDWsfFRp(Context context, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z10) {
            String string = context.getString(GU39Hcg.upi_ipo_frequency);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1738378111:
                    if (str.equals("WEEKLY")) {
                        String string2 = context.getString(GU39Hcg.upi_weekly_frequency);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        return string2;
                    }
                    break;
                case -1681232246:
                    if (str.equals("YEARLY")) {
                        String string3 = context.getString(GU39Hcg.upi_yearly_frequency);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        return string3;
                    }
                    break;
                case -602281453:
                    if (str.equals("ONETIME")) {
                        String string4 = context.getString(GU39Hcg.upi_onetime_frequency);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        return string4;
                    }
                    break;
                case 78600:
                    if (str.equals("OTM")) {
                        String string5 = context.getString(GU39Hcg.upi_otm_frequency);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        return string5;
                    }
                    break;
                case 64808441:
                    if (str.equals("DAILY")) {
                        String string6 = context.getString(GU39Hcg.upi_daily_frequency);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        return string6;
                    }
                    break;
                case 1134556285:
                    if (str.equals("HALFYEARLY")) {
                        String string7 = context.getString(GU39Hcg.upi_half_yearly_frequency);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        return string7;
                    }
                    break;
                case 1271097434:
                    if (str.equals("FORTNIGHTLY")) {
                        String string8 = context.getString(GU39Hcg.upi_fortnightly_frequency);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        return string8;
                    }
                    break;
                case 1297843654:
                    if (str.equals("BIMONTHLY")) {
                        String string9 = context.getString(GU39Hcg.upi_bimonthly_frequency);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        return string9;
                    }
                    break;
                case 1720567065:
                    if (str.equals("QUARTERLY")) {
                        String string10 = context.getString(GU39Hcg.upi_quarterly_frequency);
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        return string10;
                    }
                    break;
                case 1896178312:
                    if (str.equals("ASPRESENTED")) {
                        String string11 = context.getString(GU39Hcg.upi_mandate_as_presented_frequency);
                        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                        return string11;
                    }
                    break;
                case 1954618349:
                    if (str.equals("MONTHLY")) {
                        String string12 = context.getString(GU39Hcg.upi_monthly_frequency);
                        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                        return string12;
                    }
                    break;
            }
        }
        String string13 = context.getString(GU39Hcg.upi_nan_frequency);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        return string13;
    }

    public final C0149MY3jR aXYSYCVY(MandateItem mandateItem, Context context, String accRefId) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        return new C0149MY3jR(context, osx7Pl0E(mandateItem, accRefId), false);
    }

    public final String eLbhX59K(Context context, String str, String str2, String str3, String str4) {
        if (context == null) {
            return "";
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            if (Intrinsics.areEqual(str2, "DAILY")) {
                String string = context.getString(GU39Hcg.upi_daily);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (Intrinsics.areEqual(str2, "ASPRESENTED")) {
                String string2 = context.getString(GU39Hcg.mandate_as_presented);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
        }
        if (str2 == null || StringsKt.isBlank(str2) || str4 == null || StringsKt.isBlank(str4) || str == null || StringsKt.isBlank(str)) {
            return "";
        }
        MY3jR mY3jR = eszJ2B0a;
        Intrinsics.checkNotNull(str2);
        return mY3jR.qLLw0g(context, str2);
    }

    public final MandateItem eszJ2B0a(QChIE25g upiPendingRequestModel) {
        String validityStartDate;
        String validityEndDate;
        String type;
        String umn;
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        UjGBKKw mandateDetails = upiPendingRequestModel.getMandateDetails();
        String str = (mandateDetails == null || (umn = mandateDetails.getUmn()) == null) ? "" : umn;
        String note = upiPendingRequestModel.getNote();
        String amount = upiPendingRequestModel.getAmount();
        U080F u080f = U080F.eszJ2B0a;
        UjGBKKw mandateDetails2 = upiPendingRequestModel.getMandateDetails();
        if (mandateDetails2 == null || (validityStartDate = mandateDetails2.getValidityStartDate()) == null) {
            validityStartDate = "";
        }
        String strZPJpxWz = u080f.zPJpxWz(validityStartDate);
        UjGBKKw mandateDetails3 = upiPendingRequestModel.getMandateDetails();
        if (mandateDetails3 == null || (validityEndDate = mandateDetails3.getValidityEndDate()) == null) {
            validityEndDate = "";
        }
        String strZPJpxWz2 = u080f.zPJpxWz(validityEndDate);
        String refUrl = upiPendingRequestModel.getRefUrl();
        String refCategory = upiPendingRequestModel.getRefCategory();
        UjGBKKw mandateDetails4 = upiPendingRequestModel.getMandateDetails();
        String recurrence = mandateDetails4 != null ? mandateDetails4.getRecurrence() : null;
        UjGBKKw mandateDetails5 = upiPendingRequestModel.getMandateDetails();
        String amountRule = mandateDetails5 != null ? mandateDetails5.getAmountRule() : null;
        MandatePayer mandatePayer = new MandatePayer(null, upiPendingRequestModel.getPayeeName(), null, null, null, upiPendingRequestModel.getPayerVa(), null, "", "");
        MandatePayee mandatePayee = new MandatePayee(null, upiPendingRequestModel.getPayeeName(), null, null, null, upiPendingRequestModel.getPayeeVa(), upiPendingRequestModel.getMcc(), upiPendingRequestModel.getLogoUrl(), "", "");
        String txnId = upiPendingRequestModel.getTxnId();
        Intrinsics.checkNotNullExpressionValue(txnId, "getTxnId(...)");
        UjGBKKw mandateDetails6 = upiPendingRequestModel.getMandateDetails();
        String recurrenceType = mandateDetails6 != null ? mandateDetails6.getRecurrenceType() : null;
        UjGBKKw mandateDetails7 = upiPendingRequestModel.getMandateDetails();
        String recurrenceRule = mandateDetails7 != null ? mandateDetails7.getRecurrenceRule() : null;
        UjGBKKw mandateDetails8 = upiPendingRequestModel.getMandateDetails();
        String accRefId = mandateDetails8 != null ? mandateDetails8.getAccRefId() : null;
        UjGBKKw mandateDetails9 = upiPendingRequestModel.getMandateDetails();
        String lastAmount = mandateDetails9 != null ? mandateDetails9.getLastAmount() : null;
        UjGBKKw mandateDetails10 = upiPendingRequestModel.getMandateDetails();
        String str2 = (mandateDetails10 == null || (type = mandateDetails10.getType()) == null) ? "" : type;
        String purpose = upiPendingRequestModel.getPurpose();
        String isIpoTxn = upiPendingRequestModel.getIsIpoTxn();
        UjGBKKw mandateDetails11 = upiPendingRequestModel.getMandateDetails();
        List<String> operationsAllowed = mandateDetails11 != null ? mandateDetails11.getOperationsAllowed() : null;
        String impInfo = upiPendingRequestModel.getImpInfo();
        UjGBKKw mandateDetails12 = upiPendingRequestModel.getMandateDetails();
        String maxDebitAmount = mandateDetails12 != null ? mandateDetails12.getMaxDebitAmount() : null;
        String firstDebitAmount = upiPendingRequestModel.getFirstDebitAmount();
        String isAmountLimit = upiPendingRequestModel.getIsAmountLimit();
        UjGBKKw mandateDetails13 = upiPendingRequestModel.getMandateDetails();
        String pauseStartDate = mandateDetails13 != null ? mandateDetails13.getPauseStartDate() : null;
        UjGBKKw mandateDetails14 = upiPendingRequestModel.getMandateDetails();
        return new MandateItem(accRefId, str, null, note, amount, maxDebitAmount, null, strZPJpxWz, strZPJpxWz2, null, null, null, null, operationsAllowed, refUrl, refCategory, recurrence, amountRule, mandatePayer, mandatePayee, SDKConstants.P2M, null, null, null, txnId, null, null, pauseStartDate, mandateDetails14 != null ? mandateDetails14.getPauseEndDate() : null, null, recurrenceType, recurrenceRule, lastAmount, str2, purpose, isIpoTxn, impInfo, null, null, null, firstDebitAmount, isAmountLimit, null, false, false, 0, 6144, null);
    }

    public final MandateItem oZ7qYn(AAnYcst mandateConfirmationUiModel, UpiSinglePspBankAccount defaultBank) {
        Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
        Intrinsics.checkNotNullParameter(defaultBank, "defaultBank");
        String str = mandateConfirmationUiModel.getMandateTransactionType() == XbU7b.RECURRING ? PostPaymentConstants.MANDATE_TYPE_RM : "ONETIME";
        String accRefId = mandateConfirmationUiModel.getAccRefId();
        String umn = mandateConfirmationUiModel.getUmn();
        Intrinsics.checkNotNull(umn);
        String comment = mandateConfirmationUiModel.getComment();
        String amount = mandateConfirmationUiModel.getAmount();
        String maxDebitAmount = mandateConfirmationUiModel.getMaxDebitAmount();
        String startDate = mandateConfirmationUiModel.getStartDate();
        String endDate = mandateConfirmationUiModel.getEndDate();
        List<String> operationsAllowed = mandateConfirmationUiModel.getOperationsAllowed();
        String refUrl = mandateConfirmationUiModel.getRefUrl();
        String recurrencePattern = mandateConfirmationUiModel.getRecurrencePattern();
        String amountRule = mandateConfirmationUiModel.getAmountRule();
        String name = defaultBank.getName();
        String ifsc = defaultBank.getIfsc();
        String bank = defaultBank.getBank();
        UpiBankPspDetail pspLinkedAccount = defaultBank.getPspLinkedAccount();
        MandatePayer mandatePayer = new MandatePayer(null, name, "", ifsc, bank, pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null, null, "", "");
        MandatePayee mandatePayee = new MandatePayee(null, mandateConfirmationUiModel.getPayeeName(), null, null, null, mandateConfirmationUiModel.getPayeeVpa(), mandateConfirmationUiModel.getMcc(), null, "", "");
        String category = mandateConfirmationUiModel.getCategory();
        String transactionRefId = mandateConfirmationUiModel.getTransactionRefId();
        if (transactionRefId == null) {
            transactionRefId = "";
        }
        return new MandateItem(accRefId, umn, null, comment, amount, maxDebitAmount, null, startDate, endDate, null, null, null, null, operationsAllowed, refUrl, null, recurrencePattern, amountRule, mandatePayer, mandatePayee, category, null, null, null, transactionRefId, mandateConfirmationUiModel.getQrData(), null, mandateConfirmationUiModel.getPauseStartDate(), mandateConfirmationUiModel.getPauseEndDate(), null, mandateConfirmationUiModel.getRecurrenceType(), mandateConfirmationUiModel.getRecurrenceRule(), null, str, mandateConfirmationUiModel.getPurpose(), null, mandateConfirmationUiModel.getImpInfo(), null, null, null, mandateConfirmationUiModel.getFirstDebitAmount(), mandateConfirmationUiModel.getIsAmountLimit(), null, false, false, 0, 6144, null);
    }

    public final AAnYcst osx7Pl0E(MandateItem mandateItem, String str) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        String accRefId = mandateItem.getAccRefId();
        return new AAnYcst(mandateItem.getPayee().getVpa(), mandateItem.getPayee().getUserName(), mandateItem.getAmount(), mandateItem.getValidityStartDate(), mandateItem.getValidityEndDate(), mandateItem.getMandateName(), mandateItem.getNote(), mandateItem.getAmountRule(), mandateItem.getRecurrence(), mandateItem.getRecurrenceRule(), mandateItem.getRecurrenceType(), mandateItem.getTxnId(), mandateItem.getPayee().getMcc(), mandateItem.getRefUrl(), mandateItem.getPurpose(), (str == null || StringsKt.isBlank(str)) ? (accRefId == null || StringsKt.isBlank(accRefId)) ? null : mandateItem.getAccRefId() : str, mandateItem.getUmn(), null, mandateItem.getPayer().getVpa(), null, mandateItem.getOperationsAllowed(), mandateItem.isIpoTxn(), mandateItem.getImpInfo(), null, mandateItem.getMaxDebitAmount(), mandateItem.getFirstDebitAmount(), mandateItem.isAmountLimit(), mandateItem.getCategory(), mandateItem.getTxnId(), mandateItem.getPauseStartDate(), mandateItem.getPauseEndDate(), mandateItem.isQRScanRequest(), null, null, null, false, mandateItem.getType(), 9043968, 15, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    public final String qLLw0g(Context context, String str) {
        String string;
        switch (str) {
            case "WEEKLY":
                string = context.getString(GU39Hcg.upi_mandate_debit_msg_weekly_updated);
                break;
            case "YEARLY":
                string = context.getString(GU39Hcg.upi_mandate_debit_msg_yearly_updated);
                break;
            case "HALFYEARLY":
                string = context.getString(GU39Hcg.upi_mandate_debit_msg_half_yearly_updated);
                break;
            case "FORTNIGHTLY":
                string = context.getString(GU39Hcg.upi_mandate_debit_msg_fortnightly_updated);
                break;
            case "BIMONTHLY":
                string = context.getString(GU39Hcg.upi_mandate_debit_msg_bimonthly_updated);
                break;
            case "QUARTERLY":
                string = context.getString(GU39Hcg.upi_mandate_debit_msg_quarterly_updated);
                break;
            case "MONTHLY":
                string = context.getString(GU39Hcg.upi_mandate_debit_msg_monthly_updated);
                break;
            default:
                string = "";
                break;
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final XbU7b rjljd6i(String str, String str2, String str3) {
        if (StringsKt.equals(str, "ONETIME", true)) {
            return (StringsKt.equals(str, "ONETIME", true) && Intrinsics.areEqual(str2, "6211") && Intrinsics.areEqual(str3, WebLogin.RESPONSE_CODE_SUCCESS)) ? XbU7b.ASBA : XbU7b.ONE_TIME;
        }
        return XbU7b.RECURRING;
    }

    public final QChIE25g zPJpxWz(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        QChIE25g qChIE25g = new QChIE25g();
        qChIE25g.setAmount(mandateItem.getAmount());
        qChIE25g.setNote(mandateItem.getNote());
        qChIE25g.setmUpiTranlogId(mandateItem.getTxnId());
        qChIE25g.setPayeeVa(mandateItem.getPayee().getVpa());
        qChIE25g.setPayeeName(mandateItem.getPayee().getUserName());
        qChIE25g.setTxnId(mandateItem.getTxnId());
        qChIE25g.setType(SFConstants.COLLECT);
        qChIE25g.setPayerVa(mandateItem.getPayer().getVpa());
        qChIE25g.setPayerName(mandateItem.getPayer().getUserName());
        UjGBKKw ujGBKKw = new UjGBKKw();
        ujGBKKw.setUmn(mandateItem.getUmn());
        qChIE25g.setMandateDetails(ujGBKKw);
        qChIE25g.setRefUrl(mandateItem.getRefUrl());
        return qChIE25g;
    }

    /* JADX INFO: renamed from: Oo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0149MY3jR {
        public final AAnYcst aXYSYCVY;
        public final boolean eLbhX59K;
        public final Context eszJ2B0a;

        public C0149MY3jR(Context context, AAnYcst mandateConfirmationUiModel, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
            this.eszJ2B0a = context;
            this.aXYSYCVY = mandateConfirmationUiModel;
            this.eLbhX59K = z10;
        }

        public final Context aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final AAnYcst eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return this.eLbhX59K;
        }

        public /* synthetic */ C0149MY3jR(Context context, AAnYcst aAnYcst, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, aAnYcst, (i10 & 4) != 0 ? false : z10);
        }
    }
}
