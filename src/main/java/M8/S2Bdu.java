package M8;

import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class S2Bdu {
    public static boolean eszJ2B0a = true;

    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static void aXYSYCVY(BankPPSPostTransactionUIDataModel uiDataModel) {
        StringBuilder sbEszJ2B0a;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        StringBuilder sbEszJ2B0a2;
        String txnMessage;
        Intrinsics.checkNotNullParameter(uiDataModel, "uiDataModel");
        eszJ2B0a = true;
        int i10 = XcQi3GR2.eszJ2B0a[uiDataModel.getBankPPSTxnStatus().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                sbEszJ2B0a = eszJ2B0a(uiDataModel, new StringBuilder("Insufficient Data :: State -> Failure\n"));
                if (uiDataModel.getTimeStamp().length() == 0) {
                    sbEszJ2B0a.append("timeStamp can not be empty\n");
                    eszJ2B0a = false;
                }
                if (uiDataModel.getSource() != BankPPSSourceVertical.P2M && ((txnMessage = uiDataModel.getTxnMessage()) == null || txnMessage.length() == 0)) {
                    sbEszJ2B0a.append("txnMessage can not be null or empty\n");
                    eszJ2B0a = false;
                }
            } else if (i10 == 3 || i10 == 4) {
                sbEszJ2B0a2 = eszJ2B0a(uiDataModel, new StringBuilder("Insufficient Data :: State -> Pending\n"));
            } else {
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                sbEszJ2B0a2 = eszJ2B0a(uiDataModel, new StringBuilder("Insufficient Data :: State -> Processing\n"));
            }
            if (eszJ2B0a) {
            }
            sbEszJ2B0a2.toString();
        }
        sbEszJ2B0a = eszJ2B0a(uiDataModel, new StringBuilder("Insufficient Data :: State -> Success\n"));
        if (uiDataModel.getSource() == BankPPSSourceVertical.P2M) {
            String orderId = uiDataModel.getOrderId();
            if (orderId == null || orderId.length() == 0) {
                sbEszJ2B0a.append("orderId can not be null or empty\n");
                eszJ2B0a = false;
            }
        } else if (uiDataModel.getSource() == BankPPSSourceVertical.P2P) {
            BankPPSTxnMeta bankPPSTxnMeta = uiDataModel.getBankPPSTxnMeta();
            String referenceNo = (bankPPSTxnMeta == null || (bankPPSTxnReferenceInfo = bankPPSTxnMeta.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo.getReferenceNo();
            if (referenceNo == null || referenceNo.length() == 0) {
                sbEszJ2B0a.append("referenceNo can not be null or empty\n");
                eszJ2B0a = false;
            }
            String receiverInstrumentDesc = uiDataModel.getReceiverInstrumentDesc();
            if (receiverInstrumentDesc == null || receiverInstrumentDesc.length() == 0) {
                sbEszJ2B0a.append("receiverInstrumentDesc can not be null or empty\n");
                eszJ2B0a = false;
            }
        }
        if (uiDataModel.getTimeStamp().length() == 0) {
            sbEszJ2B0a.append("timeStamp can not be empty\n");
            eszJ2B0a = false;
        }
        sbEszJ2B0a2 = sbEszJ2B0a;
        if (eszJ2B0a) {
            sbEszJ2B0a2.toString();
        }
    }

    public static StringBuilder eszJ2B0a(BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, StringBuilder sb2) {
        if (bankPPSPostTransactionUIDataModel.getReceiversName().length() == 0) {
            sb2.append("Receiver name can not be empty\n");
            eszJ2B0a = false;
        }
        if (bankPPSPostTransactionUIDataModel.getAmountInInr().length() == 0) {
            sb2.append("amountInInr can not be empty\n");
            eszJ2B0a = false;
        }
        if (bankPPSPostTransactionUIDataModel.getPcColorCode().length() == 0) {
            sb2.append("pcColorCode can not be empty\n");
            eszJ2B0a = false;
        }
        return sb2;
    }
}
