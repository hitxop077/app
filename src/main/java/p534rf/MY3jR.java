package p534rf;

import Ac.RFQ3AA8;
import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.model.Gyx10a;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: rf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C2221MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Gyx10a.values().length];
            try {
                iArr[Gyx10a.UPI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Gyx10a.UPI_LITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public MY3jR(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.eszJ2B0a = application;
    }

    public final boolean aXYSYCVY(PaymentBaseClass paymentBaseClass) {
        ExtraDataPlugin extraDataPlugin;
        if (paymentBaseClass == null || (extraDataPlugin = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) == null || !extraDataPlugin.isGalleryScan()) {
            ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass : null;
            if (!(scanPaymentModelClass != null ? Intrinsics.areEqual(scanPaymentModelClass.getIsFromGalleryScan(), Boolean.TRUE) : false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b  */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x019b, please report this as an issue */
    public final double eszJ2B0a(Gyx10a txnType, PaymentBaseClass paymentBaseClass, Map map) {
        double dJdF33N;
        String purpose;
        Double d10;
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        if (paymentBaseClass == null && (txnType == Gyx10a.UPI || txnType == Gyx10a.UPI_LITE)) {
            eLbhX59K("PaymentBaseClass is null, returning most default UPI limit for " + txnType);
            return ZTkvew3.jdF33N(this.eszJ2B0a);
        }
        int i10 = C2221MY3jR.eszJ2B0a[txnType.ordinal()];
        if (i10 == 1) {
            if (paymentBaseClass != null) {
                PaymentData paymentData = paymentBaseClass.getPaymentData();
                String mcc = paymentData != null ? paymentData.getMcc() : null;
                if (mcc != null && !StringsKt.isBlank(mcc)) {
                    IntentPaymentModelClass intentPaymentModelClass = paymentBaseClass instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClass : null;
                    if (intentPaymentModelClass == null || !intentPaymentModelClass.hFmLjv()) {
                        CollectPaymentModelClass collectPaymentModelClass = paymentBaseClass instanceof CollectPaymentModelClass ? (CollectPaymentModelClass) paymentBaseClass : null;
                        if (!(collectPaymentModelClass != null ? Intrinsics.areEqual(collectPaymentModelClass.getIsVerifiedMerchant(), Boolean.TRUE) : false)) {
                            if (paymentBaseClass == null) {
                                eLbhX59K("UPI - Default max limit : " + ZTkvew3.jdF33N(this.eszJ2B0a));
                                dJdF33N = ZTkvew3.jdF33N(this.eszJ2B0a);
                            } else {
                                eLbhX59K("UPI - Default max limit : " + ZTkvew3.jdF33N(this.eszJ2B0a));
                                dJdF33N = ZTkvew3.jdF33N(this.eszJ2B0a);
                            }
                        }
                    }
                    PaymentData paymentData2 = paymentBaseClass.getPaymentData();
                    String mcc2 = paymentData2 != null ? paymentData2.getMcc() : null;
                    PaymentData paymentData3 = paymentBaseClass.getPaymentData();
                    if (paymentData3 == null || (purpose = paymentData3.getPurpose()) == null) {
                        purpose = "-1";
                    }
                    String str = mcc2 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + purpose;
                    PaymentData paymentData4 = paymentBaseClass.getPaymentData();
                    String str2 = (paymentData4 != null ? paymentData4.getMcc() : null) + "--1";
                    eLbhX59K("limitKey 1 - " + str + ", limitKey 2 - " + str2);
                    if (map == null || (d10 = (Double) map.get(str)) == null) {
                        Double d11 = map != null ? (Double) map.get(str2) : null;
                        dJdF33N = d11 != null ? d11.doubleValue() : ZTkvew3.jdF33N(this.eszJ2B0a);
                    } else {
                        dJdF33N = d10.doubleValue();
                    }
                } else if (paymentBaseClass == null) {
                    eLbhX59K("UPI - Default max limit : " + ZTkvew3.jdF33N(this.eszJ2B0a));
                    dJdF33N = ZTkvew3.jdF33N(this.eszJ2B0a);
                } else {
                    eLbhX59K("UPI - Default max limit : " + ZTkvew3.jdF33N(this.eszJ2B0a));
                    dJdF33N = ZTkvew3.jdF33N(this.eszJ2B0a);
                }
            } else if (paymentBaseClass == null && aXYSYCVY(paymentBaseClass)) {
                ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass : null;
                if (scanPaymentModelClass != null && scanPaymentModelClass.hFmLjv()) {
                    eLbhX59K("UPI - Default max limit : " + ZTkvew3.jdF33N(this.eszJ2B0a));
                    dJdF33N = ZTkvew3.jdF33N(this.eszJ2B0a);
                } else {
                    UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
                    eLbhX59K("Gallery Scan - Default max limit : " + mY3jR.q1ORKN().gWHlGdCk());
                    dJdF33N = (double) mY3jR.q1ORKN().gWHlGdCk();
                }
            } else {
                eLbhX59K("UPI - Default max limit : " + ZTkvew3.jdF33N(this.eszJ2B0a));
                dJdF33N = ZTkvew3.jdF33N(this.eszJ2B0a);
            }
        } else if (i10 != 2) {
            eLbhX59K("Default max limit for " + txnType + " : " + ZTkvew3.jdF33N(this.eszJ2B0a));
            dJdF33N = ZTkvew3.jdF33N(this.eszJ2B0a);
        } else {
            eLbhX59K("UPI LITE - Default max limit :  " + ZTkvew3.aNB31q(this.eszJ2B0a));
            dJdF33N = ZTkvew3.aNB31q(this.eszJ2B0a);
        }
        txnType.toString();
        return dJdF33N;
    }

    public final void eLbhX59K(String str) {
    }
}
