package net.one97.paytm.upi.transaction.common.models.payment.deeplink;

import Zj.JQAVH;
import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\"\b\u0007\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001?B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u001d\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u001a\u0010)\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u001a\u0010,\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"R\u001a\u0010/\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R\u001a\u00102\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b1\u0010\"R\"\u00108\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u0012R$\u0010=\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010 \u001a\u0004\b:\u0010\"\"\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/deeplink/DeeplinkPaymentModel;", "Lnet/one97/paytm/upi/transaction/common/models/payment/scanpayment/ScanPaymentModelClass;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "deeplinkPaymentParcel", "<init>", "(Landroid/os/Parcel;)V", "()V", "Landroid/net/Uri;", "uri", "Landroid/content/Context;", "context", "vtWRdB6", "(Landroid/net/Uri;Landroid/content/Context;)Lnet/one97/paytm/upi/transaction/common/models/payment/deeplink/DeeplinkPaymentModel;", "", "flag", "", "rOicYIrx", "(Z)V", "dest", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "lLajV96G", "(Landroid/net/Uri;Landroid/content/Context;)V", "iSYsk6K", "Landroid/os/Parcel;", "", "p6iT88D", "Ljava/lang/String;", "getBANK_NAME_KEY", "()Ljava/lang/String;", "BANK_NAME_KEY", "wF4dOnYr", "getACCOUNT_KEY", "ACCOUNT_KEY", "mMP995", "getIFSC_KEY", "IFSC_KEY", "v5dmPkk", "getPROFILE_IMAGE_KEY", "PROFILE_IMAGE_KEY", "qOG2riO", "getPMS_ACCREF_ID", "PMS_ACCREF_ID", "b1ifR025", "getBANK_DETAILS", "BANK_DETAILS", "jLPNJQ", "Z", "lAA5v0F", "()Z", "setBankDetailsSelfFlow", "isBankDetailsSelfFlow", "x1WJE9FH", "fxjjp3L", "setBankDetailForSelfTransfer", "(Ljava/lang/String;)V", "bankDetailForSelfTransfer", "vdTItb1", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeeplinkPaymentModel extends ScanPaymentModelClass implements Parcelable {

    /* JADX INFO: renamed from: b1ifR025, reason: from kotlin metadata */
    public final String BANK_DETAILS;

    /* JADX INFO: renamed from: iSYsk6K, reason: from kotlin metadata */
    public final Parcel deeplinkPaymentParcel;

    /* JADX INFO: renamed from: jLPNJQ, reason: from kotlin metadata */
    public boolean isBankDetailsSelfFlow;

    /* JADX INFO: renamed from: mMP995, reason: from kotlin metadata */
    public final String IFSC_KEY;

    /* JADX INFO: renamed from: p6iT88D, reason: from kotlin metadata */
    public final String BANK_NAME_KEY;

    /* JADX INFO: renamed from: qOG2riO, reason: from kotlin metadata */
    public final String PMS_ACCREF_ID;

    /* JADX INFO: renamed from: v5dmPkk, reason: from kotlin metadata */
    public final String PROFILE_IMAGE_KEY;

    /* JADX INFO: renamed from: wF4dOnYr, reason: from kotlin metadata */
    public final String ACCOUNT_KEY;

    /* JADX INFO: renamed from: x1WJE9FH, reason: from kotlin metadata */
    public String bankDetailForSelfTransfer;

    /* JADX INFO: renamed from: vdTItb1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<DeeplinkPaymentModel> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final DeeplinkPaymentModel[] newArray(int i10) {
            return new DeeplinkPaymentModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final DeeplinkPaymentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return DeeplinkPaymentModel.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(DeeplinkPaymentModel deeplinkPaymentModel, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(deeplinkPaymentModel, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            deeplinkPaymentModel.bbHLTg0(parcel, i10);
        }

        public DeeplinkPaymentModel eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DeeplinkPaymentModel(parcel);
        }

        public Companion() {
        }
    }

    public DeeplinkPaymentModel(Parcel parcel) {
        super(parcel);
        this.deeplinkPaymentParcel = parcel;
        this.BANK_NAME_KEY = "bank_name";
        this.ACCOUNT_KEY = "account";
        this.IFSC_KEY = "ifsc";
        this.PROFILE_IMAGE_KEY = "receiver_profile_image";
        this.PMS_ACCREF_ID = "pmsAccRefId";
        this.BANK_DETAILS = "bankdt";
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final String getBankDetailForSelfTransfer() {
        return this.bankDetailForSelfTransfer;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final boolean getIsBankDetailsSelfFlow() {
        return this.isBankDetailsSelfFlow;
    }

    public final void lLajV96G(Uri uri, Context context) {
        Uri uriUYRSwDm;
        if (uri == null || (uriUYRSwDm = ExtensionsKt.uYRSwDm(uri)) == null) {
            return;
        }
        ReceiverData receiverData = getReceiverData();
        if (receiverData != null) {
            receiverData.rtsRj(uriUYRSwDm.getQueryParameter(this.BANK_NAME_KEY));
        }
        InstrumentData instrumentData = getInstrumentData();
        if (instrumentData != null) {
            instrumentData.mK94T(uriUYRSwDm.getQueryParameter(this.BANK_NAME_KEY));
        }
        InstrumentData instrumentData2 = getInstrumentData();
        if (instrumentData2 != null) {
            instrumentData2.c1pvtY(uriUYRSwDm.getQueryParameter(this.ACCOUNT_KEY));
        }
        InstrumentData instrumentData3 = getInstrumentData();
        if (instrumentData3 != null) {
            instrumentData3.nyeBEo(uriUYRSwDm.getQueryParameter(this.IFSC_KEY));
        }
        ReceiverData receiverData2 = getReceiverData();
        if (receiverData2 != null) {
            receiverData2.eImdmIyv(uriUYRSwDm.getQueryParameter(this.PROFILE_IMAGE_KEY));
        }
        dhljW((uriUYRSwDm.getQueryParameter(this.PMS_ACCREF_ID) == null && uriUYRSwDm.getQueryParameter(this.BANK_DETAILS) == null) ? false : true);
        rOicYIrx(uriUYRSwDm.getQueryParameter(this.BANK_DETAILS) != null);
        if (ceTXybVl()) {
            InstrumentData instrumentData4 = getInstrumentData();
            if (instrumentData4 != null) {
                instrumentData4.eImdmIyv(uriUYRSwDm.getQueryParameter(this.PMS_ACCREF_ID));
            }
            ReceiverData receiverData3 = getReceiverData();
            if (receiverData3 != null) {
                receiverData3.wtGiK9b(JQAVH.eLbhX59K(context));
            }
        }
        if (this.isBankDetailsSelfFlow) {
            this.bankDetailForSelfTransfer = uriUYRSwDm.getQueryParameter(this.BANK_DETAILS);
        }
    }

    public final void rOicYIrx(boolean flag) {
        this.isBankDetailsSelfFlow = flag;
    }

    public final DeeplinkPaymentModel vtWRdB6(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        pjLCAo(uri);
        lLajV96G(uri, context);
        return this;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    public DeeplinkPaymentModel() {
        this(null);
    }
}
