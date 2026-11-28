package net.one97.paytm.upi.transaction.common.models.payment.intentpayment;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0017\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0012B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/UpiMerchantIntentPaymentModelClass;", "Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/IntentPaymentModelClass;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "upiMerchantParcel", "<init>", "(Landroid/os/Parcel;)V", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "lMYBjm1Z", "Landroid/os/Parcel;", "fhDfH", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UpiMerchantIntentPaymentModelClass extends IntentPaymentModelClass implements Parcelable {

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public Parcel upiMerchantParcel;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<UpiMerchantIntentPaymentModelClass> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final UpiMerchantIntentPaymentModelClass[] newArray(int i10) {
            return new UpiMerchantIntentPaymentModelClass[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final UpiMerchantIntentPaymentModelClass createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return UpiMerchantIntentPaymentModelClass.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.intentpayment.UpiMerchantIntentPaymentModelClass$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(UpiMerchantIntentPaymentModelClass upiMerchantIntentPaymentModelClass, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(upiMerchantIntentPaymentModelClass, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            upiMerchantIntentPaymentModelClass.leZeY(parcel, i10);
        }

        public UpiMerchantIntentPaymentModelClass eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UpiMerchantIntentPaymentModelClass(parcel);
        }

        public Companion() {
        }
    }

    public UpiMerchantIntentPaymentModelClass(Parcel parcel) {
        super(parcel);
        this.upiMerchantParcel = parcel;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }
}
