package net.one97.paytm.moneytransfer.eas.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum VI3TfJlk {
    CAMERA_SCAN,
    GALLERY_SCAN,
    MID_SCAN,
    DEEPLINK_INTENT,
    NON_SCAN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk eszJ2B0a(PaymentBaseClass paymentBaseClass) {
            ExtraDataPlugin extraDataPlugin;
            ScanPaymentModelClass scanPaymentModelClass;
            ExtraDataPlugin extraDataPlugin2;
            if (paymentBaseClass instanceof DeeplinkPaymentModel) {
                return VI3TfJlk.DEEPLINK_INTENT;
            }
            boolean z10 = paymentBaseClass instanceof ScanPaymentModelClass;
            if (z10 && (((extraDataPlugin2 = (scanPaymentModelClass = (ScanPaymentModelClass) paymentBaseClass).getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null && extraDataPlugin2.isGalleryScan()) || Intrinsics.areEqual(scanPaymentModelClass.getIsFromGalleryScan(), Boolean.TRUE))) {
                return VI3TfJlk.GALLERY_SCAN;
            }
            if (z10) {
                ScanPaymentModelClass scanPaymentModelClass2 = (ScanPaymentModelClass) paymentBaseClass;
                if (!scanPaymentModelClass2.getIsGlobalQRScan() && (((extraDataPlugin = scanPaymentModelClass2.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null && extraDataPlugin.isMidScan()) || Intrinsics.areEqual(scanPaymentModelClass2.getIsMidScan(), Boolean.TRUE))) {
                    return VI3TfJlk.MID_SCAN;
                }
            }
            if (z10) {
                return VI3TfJlk.CAMERA_SCAN;
            }
            return paymentBaseClass instanceof IntentPaymentModelClass ? VI3TfJlk.DEEPLINK_INTENT : VI3TfJlk.NON_SCAN;
        }

        public MY3jR() {
        }
    }

    @JvmStatic
    public static final VI3TfJlk from(PaymentBaseClass paymentBaseClass) {
        return Companion.eszJ2B0a(paymentBaseClass);
    }

    public static EnumEntries<VI3TfJlk> getEntries() {
        return $ENTRIES;
    }
}
