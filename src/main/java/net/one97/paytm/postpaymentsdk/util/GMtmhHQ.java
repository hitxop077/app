package net.one97.paytm.postpaymentsdk.util;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GMtmhHQ {
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();
    public static boolean aXYSYCVY = true;
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final StringBuilder aXYSYCVY(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, StringBuilder sb2) {
        if (postPaymentTransactionUIDataModel.getReceiversName().length() == 0) {
            sb2.append("Receiver name can not be empty\n");
            aXYSYCVY = false;
        }
        if (postPaymentTransactionUIDataModel.getAmountInInr().length() == 0) {
            sb2.append("amountInInr can not be empty\n");
            aXYSYCVY = false;
        }
        if (postPaymentTransactionUIDataModel.getPcColorCode().length() == 0) {
            sb2.append("pcColorCode can not be empty\n");
            aXYSYCVY = false;
        }
        return sb2;
    }

    public final StringBuilder dUI84(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, StringBuilder sb2) {
        TxnMeta txnMeta;
        TxnReferenceInfo txnReferenceInfo;
        ArrayList<TxnMeta> txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta();
        String referenceNo = (txnMeta2 == null || (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) == null || (txnReferenceInfo = txnMeta.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo.getReferenceNo();
        if (referenceNo != null && referenceNo.length() != 0) {
            return sb2;
        }
        sb2.append("referenceNo can not be null or empty\n");
        aXYSYCVY = false;
        return sb2;
    }

    public final StringBuilder eLbhX59K(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        StringBuilder sbRjljd6i = rjljd6i(postPaymentTransactionUIDataModel, aXYSYCVY(postPaymentTransactionUIDataModel, new StringBuilder("Insufficient Data :: State -> Failure\n")));
        return postPaymentTransactionUIDataModel.getSource() != PostPaymentSourceVertical.P2M ? zPJpxWz(postPaymentTransactionUIDataModel, sbRjljd6i) : sbRjljd6i;
    }

    public final boolean eszJ2B0a(PostPaymentTransactionUIDataModel uiDataModel) {
        StringBuilder sbOZ7qYn;
        Intrinsics.checkNotNullParameter(uiDataModel, "uiDataModel");
        aXYSYCVY = true;
        int i10 = MY3jR.eszJ2B0a[uiDataModel.getTxnStatus().ordinal()];
        if (i10 == 1) {
            sbOZ7qYn = oZ7qYn(uiDataModel);
        } else if (i10 == 2) {
            sbOZ7qYn = eLbhX59K(uiDataModel);
        } else if (i10 == 3 || i10 == 4) {
            sbOZ7qYn = ivfTYNl(uiDataModel);
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            sbOZ7qYn = osx7Pl0E(uiDataModel);
        }
        if (!aXYSYCVY) {
            sbOZ7qYn.toString();
        }
        p297jl.XbU7b.eszJ2B0a.rjljd6i(uiDataModel);
        return aXYSYCVY;
    }

    public final StringBuilder ivfTYNl(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        return aXYSYCVY(postPaymentTransactionUIDataModel, new StringBuilder("Insufficient Data :: State -> Pending\n"));
    }

    public final StringBuilder oZ7qYn(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        StringBuilder sbAXYSYCVY = aXYSYCVY(postPaymentTransactionUIDataModel, new StringBuilder("Insufficient Data :: State -> Success\n"));
        if (postPaymentTransactionUIDataModel.getSource() == PostPaymentSourceVertical.P2M) {
            String orderId = postPaymentTransactionUIDataModel.getOrderId();
            if (orderId == null || orderId.length() == 0) {
                sbAXYSYCVY.append("orderId can not be null or empty\n");
                aXYSYCVY = false;
            }
        } else if (postPaymentTransactionUIDataModel.getSource() == PostPaymentSourceVertical.P2P) {
            sbAXYSYCVY = zDWsfFRp(postPaymentTransactionUIDataModel, dUI84(postPaymentTransactionUIDataModel, sbAXYSYCVY));
        }
        return rjljd6i(postPaymentTransactionUIDataModel, sbAXYSYCVY);
    }

    public final StringBuilder osx7Pl0E(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        return aXYSYCVY(postPaymentTransactionUIDataModel, new StringBuilder("Insufficient Data :: State -> Processing\n"));
    }

    public final StringBuilder rjljd6i(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, StringBuilder sb2) {
        if (postPaymentTransactionUIDataModel.getTimeStamp().length() == 0) {
            sb2.append("timeStamp can not be empty\n");
            aXYSYCVY = false;
        }
        return sb2;
    }

    public final StringBuilder zDWsfFRp(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, StringBuilder sb2) {
        String receiverInstrumentDesc = postPaymentTransactionUIDataModel.getReceiverInstrumentDesc();
        if (receiverInstrumentDesc != null && receiverInstrumentDesc.length() != 0) {
            return sb2;
        }
        sb2.append("receiverInstrumentDesc can not be null or empty\n");
        aXYSYCVY = false;
        return sb2;
    }

    public final StringBuilder zPJpxWz(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, StringBuilder sb2) {
        String txnMessage = postPaymentTransactionUIDataModel.getTxnMessage();
        if (txnMessage != null && txnMessage.length() != 0) {
            return sb2;
        }
        sb2.append("txnMessage can not be null or empty\n");
        aXYSYCVY = false;
        return sb2;
    }
}
