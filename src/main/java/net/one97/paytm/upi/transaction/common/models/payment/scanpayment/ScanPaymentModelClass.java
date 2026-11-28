package net.one97.paytm.upi.transaction.common.models.payment.scanpayment;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\b\u0017\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0001\\B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J7\u0010\u0010\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b \u0010\u001eJW\u0010%\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010#\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b%\u0010&JS\u0010(\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\n2\b\u0010#\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b5\u00100J\u000f\u00106\u001a\u00020-H\u0016¢\u0006\u0004\b6\u00107R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R$\u0010<\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u001e\"\u0004\b=\u0010>R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010@R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010;R\u0018\u0010M\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010;R\u0018\u0010O\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010@R\u0018\u0010'\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010@R\u0018\u0010R\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010;R\u0018\u0010T\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010;R\u0018\u0010V\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010;R$\u0010Z\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010;\u001a\u0004\bX\u0010\u001e\"\u0004\bY\u0010>¨\u0006]"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/scanpayment/ScanPaymentModelClass;", "Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/IntentPaymentModelClass;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "scanPaymentParcel", "<init>", "(Landroid/os/Parcel;)V", "()V", "", "eS7gMnr", "", "isMidScan", "isFromGalleryScan", "", "eventStartTime", "eventScanTime", "p5ixf7A", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)V", "wsnPLH", "()Ljava/lang/Boolean;", "q621agW", "()Z", "hdY4U1I", "tLvuDX9", "()Ljava/lang/Long;", "pCNha", "vBYu1", "mdZSo", "", "ksKCnVS", "()Ljava/lang/String;", "iH2Sq1o7", "hykDcAq", "Landroid/net/Uri;", "uri", "isProprietaryQr", "opaqueUri", "ueK9oLv", "(Landroid/net/Uri;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Landroid/net/Uri;)Lnet/one97/paytm/upi/transaction/common/models/payment/scanpayment/ScanPaymentModelClass;", "isReferrerFlow", "vY04b", "(Landroid/net/Uri;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/one97/paytm/upi/transaction/common/models/payment/scanpayment/ScanPaymentModelClass;", "hk3cm", "(Landroid/net/Uri;)V", "parcel", "", "flags", "bbHLTg0", "(Landroid/os/Parcel;I)V", "Lnet/one97/paytm/pluginupi/common/utils/UpiUtilsKT$RFQ3AA8;", "pRC4y", "()Lnet/one97/paytm/pluginupi/common/utils/UpiUtilsKT$RFQ3AA8;", "dest", "writeToParcel", "describeContents", "()I", "lMYBjm1Z", "Landroid/os/Parcel;", "fhDfH", "Ljava/lang/String;", "isBharatQR", "setBharatQR", "(Ljava/lang/String;)V", "xKNXp", "Ljava/lang/Boolean;", "w8CBmK", "Z", "isGlobalQRScan", "yTL1Gt", "isProprietaryQrScan", "cYUiV", "v89owQ", "Ljava/lang/Long;", "pJRO5", "t6vEnjR", "paytmSource", "gCEutX", "paytmUtmTag", "fuOP47Cb", "isDynamicQRCode", "rpQQ1bZ", "j22Ow9vN", "invoiceNum", "e6J7pX", "invoiceDate", "n9X1Hwmn", "invoiceName", "fUgw8K", "vZ7b2", "pYrsb", "taskSegment", "vuQglJb", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ScanPaymentModelClass extends IntentPaymentModelClass implements Parcelable {

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public Boolean isFromGalleryScan;

    /* JADX INFO: renamed from: e6J7pX, reason: from kotlin metadata */
    public String invoiceDate;

    /* JADX INFO: renamed from: fUgw8K, reason: from kotlin metadata */
    public String taskSegment;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public String isBharatQR;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public Boolean isDynamicQRCode;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public String paytmUtmTag;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public String invoiceNum;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public final Parcel scanPaymentParcel;

    /* JADX INFO: renamed from: n9X1Hwmn, reason: from kotlin metadata */
    public String invoiceName;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public Long eventScanTime;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public Boolean isReferrerFlow;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public String paytmSource;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public Long eventStartTime;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public boolean isGlobalQRScan;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public Boolean isMidScan;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public boolean isProprietaryQrScan;

    /* JADX INFO: renamed from: vuQglJb, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ScanPaymentModelClass> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ScanPaymentModelClass[] newArray(int i10) {
            return new ScanPaymentModelClass[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ScanPaymentModelClass createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return ScanPaymentModelClass.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(ScanPaymentModelClass scanPaymentModelClass, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(scanPaymentModelClass, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            scanPaymentModelClass.bbHLTg0(parcel, i10);
        }

        public ScanPaymentModelClass eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ScanPaymentModelClass(parcel);
        }

        public Companion() {
        }
    }

    public ScanPaymentModelClass(Parcel parcel) {
        super(parcel);
        this.scanPaymentParcel = parcel;
        Boolean bool = Boolean.FALSE;
        this.isDynamicQRCode = bool;
        this.isReferrerFlow = bool;
        Class cls = Boolean.TYPE;
        this.isMidScan = (Boolean) (parcel != null ? parcel.readValue(cls.getClassLoader()) : null);
        this.isFromGalleryScan = (Boolean) (parcel != null ? parcel.readValue(cls.getClassLoader()) : null);
        this.eventStartTime = parcel != null ? Long.valueOf(parcel.readLong()) : null;
        this.eventScanTime = parcel != null ? Long.valueOf(parcel.readLong()) : null;
        this.isBharatQR = parcel != null ? parcel.readString() : null;
        this.paytmSource = parcel != null ? parcel.readString() : null;
        this.isDynamicQRCode = (Boolean) (parcel != null ? parcel.readValue(cls.getClassLoader()) : null);
        this.isReferrerFlow = (Boolean) (parcel != null ? parcel.readValue(cls.getClassLoader()) : null);
        this.paytmUtmTag = parcel != null ? parcel.readString() : null;
        Object value = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        Boolean bool2 = value instanceof Boolean ? (Boolean) value : null;
        this.isGlobalQRScan = bool2 != null ? bool2.booleanValue() : false;
        this.invoiceNum = parcel != null ? parcel.readString() : null;
        this.invoiceDate = parcel != null ? parcel.readString() : null;
        this.invoiceName = parcel != null ? parcel.readString() : null;
        this.taskSegment = parcel != null ? parcel.readString() : null;
    }

    public static /* synthetic */ ScanPaymentModelClass i8UtiT(ScanPaymentModelClass scanPaymentModelClass, Uri uri, Boolean bool, Boolean bool2, Long l10, Long l11, Boolean bool3, Uri uri2, int i10, Object obj) {
        if (obj == null) {
            return scanPaymentModelClass.ueK9oLv(uri, bool, bool2, l10, l11, bool3, (i10 & 64) != 0 ? null : uri2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getScanRequestModel");
    }

    public final void bbHLTg0(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        leZeY(parcel, flags);
        parcel.writeValue(this.isMidScan);
        parcel.writeValue(this.isFromGalleryScan);
        Long l10 = this.eventStartTime;
        parcel.writeLong(l10 != null ? l10.longValue() : 0L);
        Long l11 = this.eventScanTime;
        parcel.writeLong(l11 != null ? l11.longValue() : 0L);
        parcel.writeString(this.isBharatQR);
        parcel.writeString(this.paytmSource);
        parcel.writeValue(this.isDynamicQRCode);
        parcel.writeValue(this.isReferrerFlow);
        parcel.writeString(this.paytmUtmTag);
        parcel.writeValue(Boolean.valueOf(this.isGlobalQRScan));
        parcel.writeString(this.invoiceNum);
        parcel.writeString(this.invoiceDate);
        parcel.writeString(this.invoiceName);
        parcel.writeString(this.taskSegment);
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void eS7gMnr() {
        yeAakhkZ(WebLogin.RESPONSE_CODE_SUCCESS);
        Uri uriPwNLHN6 = pwNLHN6();
        String queryParameter = uriPwNLHN6 != null ? uriPwNLHN6.getQueryParameter("am") : null;
        if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
            yeAakhkZ("15");
        }
        String str = this.isBharatQR;
        if (str != null && !StringsKt.isBlank(str) && StringsKt.equals$default(this.isBharatQR, "1", false, 2, null)) {
            yeAakhkZ("03");
        }
        String str2 = this.paytmSource;
        if (str2 == null || StringsKt.isBlank(str2) || !StringsKt.equals(this.paytmSource, "uth", true)) {
            return;
        }
        yeAakhkZ(WebLogin.RESPONSE_CODE_SUCCESS);
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final Boolean getIsFromGalleryScan() {
        return this.isFromGalleryScan;
    }

    public final void hk3cm(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.isBharatQR = uri.getQueryParameter("bharatqr");
        this.paytmSource = uri.getQueryParameter("paytmUtmSource");
        this.paytmUtmTag = uri.getQueryParameter("paytmUtmTag");
        this.invoiceNum = uri.getQueryParameter("invoiceNo");
        this.invoiceDate = uri.getQueryParameter("invoiceDate");
        this.invoiceName = uri.getQueryParameter("invoiceName");
        String strCSo0B = getRefId();
        if (strCSo0B == null || strCSo0B.length() == 0) {
            return;
        }
        PaymentData paymentDataBsO5Vo = getPaymentData();
        if (Intrinsics.areEqual(paymentDataBsO5Vo != null ? paymentDataBsO5Vo.getAmount() : null, 0.0d)) {
            return;
        }
        this.isDynamicQRCode = Boolean.TRUE;
    }

    /* JADX INFO: renamed from: hykDcAq, reason: from getter */
    public final String getInvoiceName() {
        return this.invoiceName;
    }

    /* JADX INFO: renamed from: iH2Sq1o7, reason: from getter */
    public final String getInvoiceDate() {
        return this.invoiceDate;
    }

    /* JADX INFO: renamed from: ksKCnVS, reason: from getter */
    public final String getInvoiceNum() {
        return this.invoiceNum;
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final Boolean getIsReferrerFlow() {
        return this.isReferrerFlow;
    }

    public final ScanPaymentModelClass n40GqHTQ(Uri uri, Boolean bool, Boolean bool2, Long l10, Long l11, Boolean bool3) {
        return i8UtiT(this, uri, bool, bool2, l10, l11, bool3, null, 64, null);
    }

    public final void p5ixf7A(Boolean isMidScan, Boolean isFromGalleryScan, Long eventStartTime, Long eventScanTime) {
        this.isMidScan = isMidScan;
        this.isFromGalleryScan = isFromGalleryScan;
        this.eventStartTime = eventStartTime;
        this.eventScanTime = eventScanTime;
    }

    /* JADX INFO: renamed from: pCNha, reason: from getter */
    public final Long getEventScanTime() {
        return this.eventScanTime;
    }

    public final UpiUtilsKT.RFQ3AA8 pRC4y() {
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        byte b19 = 0;
        byte b20 = 0;
        byte b21 = 0;
        byte b22 = 0;
        byte b23 = 0;
        byte b24 = 0;
        byte b25 = 0;
        byte b26 = 0;
        byte b27 = 0;
        byte b28 = 0;
        byte b29 = 0;
        int i10 = 1;
        if (StringsKt.equals(this.paytmSource, new UpiUtilsKT.RFQ3AA8.AAnYcst(null, i10, 0 == true ? 1 : 0).eszJ2B0a(), true)) {
            return new UpiUtilsKT.RFQ3AA8.AAnYcst(b29 == true ? 1 : 0, i10, b28 == true ? 1 : 0);
        }
        if (StringsKt.equals(this.paytmSource, new UpiUtilsKT.RFQ3AA8.N1vNRFSd(b27 == true ? 1 : 0, i10, b26 == true ? 1 : 0).eszJ2B0a(), true)) {
            return new UpiUtilsKT.RFQ3AA8.N1vNRFSd(b25 == true ? 1 : 0, i10, b24 == true ? 1 : 0);
        }
        if (StringsKt.equals(this.paytmSource, new UpiUtilsKT.RFQ3AA8.XbU7b(b23 == true ? 1 : 0, i10, b22 == true ? 1 : 0).eszJ2B0a(), true)) {
            return new UpiUtilsKT.RFQ3AA8.XbU7b(b21 == true ? 1 : 0, i10, b20 == true ? 1 : 0);
        }
        if (StringsKt.equals(this.paytmSource, new UpiUtilsKT.RFQ3AA8.C1879RFQ3AA8(b19 == true ? 1 : 0, i10, b18 == true ? 1 : 0).eszJ2B0a(), true)) {
            return new UpiUtilsKT.RFQ3AA8.C1879RFQ3AA8(b17 == true ? 1 : 0, i10, b16 == true ? 1 : 0);
        }
        return StringsKt.equals(this.paytmSource, new UpiUtilsKT.RFQ3AA8.MY3jR(b15 == true ? 1 : 0, i10, b14 == true ? 1 : 0).eszJ2B0a(), true) ? new UpiUtilsKT.RFQ3AA8.MY3jR(b13 == true ? 1 : 0, i10, b12 == true ? 1 : 0) : new UpiUtilsKT.RFQ3AA8.LNd998w(b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0);
    }

    public final void pYrsb(String str) {
        this.taskSegment = str;
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final boolean getIsGlobalQRScan() {
        return this.isGlobalQRScan;
    }

    /* JADX INFO: renamed from: tLvuDX9, reason: from getter */
    public final Long getEventStartTime() {
        return this.eventStartTime;
    }

    public final ScanPaymentModelClass ueK9oLv(Uri uri, Boolean isMidScan, Boolean isFromGalleryScan, Long eventStartTime, Long eventScanTime, Boolean isProprietaryQr, Uri opaqueUri) {
        Uri uriUYRSwDm;
        String scheme;
        boolean zAreEqual = Intrinsics.areEqual(isProprietaryQr, Boolean.TRUE);
        this.isProprietaryQrScan = zAreEqual;
        if (zAreEqual || !(uri == null || (scheme = uri.getScheme()) == null || !scheme.equals("upiGlobal"))) {
            iqeJCB(uri);
            fJF5ikJ(opaqueUri);
            this.isGlobalQRScan = true;
        } else {
            pjLCAo(uri);
            Uri uriPwNLHN6 = pwNLHN6();
            if (uriPwNLHN6 != null && (uriUYRSwDm = ExtensionsKt.uYRSwDm(uriPwNLHN6)) != null) {
                hk3cm(uriUYRSwDm);
            }
        }
        p5ixf7A(isMidScan, isFromGalleryScan, eventStartTime, eventScanTime);
        eS7gMnr();
        if (getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String() == null) {
            rrOpSI(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
        }
        ExtraDataPlugin extraDataPluginYxejkub = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPluginYxejkub != null) {
            extraDataPluginYxejkub.setGalleryScan(isFromGalleryScan != null ? isFromGalleryScan.booleanValue() : false);
        }
        ExtraDataPlugin extraDataPluginYxejkub2 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPluginYxejkub2 != null) {
            extraDataPluginYxejkub2.setMidScan(isMidScan != null ? isMidScan.booleanValue() : false);
        }
        return this;
    }

    /* JADX INFO: renamed from: vBYu1, reason: from getter */
    public final Boolean getIsDynamicQRCode() {
        return this.isDynamicQRCode;
    }

    public final ScanPaymentModelClass vY04b(Uri uri, Boolean isMidScan, Boolean isFromGalleryScan, Long eventStartTime, Long eventScanTime, Boolean isReferrerFlow, Boolean isProprietaryQr) {
        this.isReferrerFlow = isReferrerFlow;
        return i8UtiT(this, uri, isMidScan, isFromGalleryScan, eventStartTime, eventScanTime, isProprietaryQr, null, 64, null);
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final String getTaskSegment() {
        return this.taskSegment;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final Boolean getIsMidScan() {
        return this.isMidScan;
    }

    public ScanPaymentModelClass() {
        this(null);
    }
}
