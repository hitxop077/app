package net.one97.paytm.upi.transaction.common.models.payment.intentpayment;

import Ao.XbU7b;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b@\n\u0002\u0010\t\n\u0002\b\n\b\u0017\u0018\u0000 \u0093\u00012\u00020\u00012\u00020\u0002:\u0002\u0094\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b \u0010\u0015J\u000f\u0010!\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b!\u0010\u0015J\u0017\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b&\u0010$J#\u0010+\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u000e¢\u0006\u0004\b.\u0010$J\u0015\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u001a¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u000e¢\u0006\u0004\b3\u0010$J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u0010\u0007J\u0017\u00105\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b7\u0010\fJ\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u001a¢\u0006\u0004\b9\u00101J\u0017\u0010:\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b:\u0010\fJ\u0017\u0010;\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b;\u0010\fJ\u0015\u0010=\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u001a¢\u0006\u0004\b=\u00101J\u0015\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020\u001a¢\u0006\u0004\b?\u00101J\u0019\u0010B\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\u000e2\b\u0010@\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\bH\u0010GJ\u001d\u0010L\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u001aH\u0007¢\u0006\u0004\bN\u0010\u001eJ\r\u0010O\u001a\u00020\u001a¢\u0006\u0004\bO\u0010\u001eJ\u000f\u0010P\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bP\u0010\u0015J\u0015\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u000e¢\u0006\u0004\bR\u0010$J\u000f\u0010S\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bS\u0010\u0015J\u000f\u0010T\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bT\u0010\u001cJ\u000f\u0010U\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bU\u0010\u0015J\u0015\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u001a¢\u0006\u0004\bW\u00101J\r\u0010X\u001a\u00020\u001a¢\u0006\u0004\bX\u0010\u001eJ\u001f\u0010Z\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\u00032\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bZ\u0010MJ\u000f\u0010[\u001a\u00020JH\u0016¢\u0006\u0004\b[\u0010\\R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010dR\u0018\u0010k\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010dR\u0018\u00102\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010dR\u0018\u0010-\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010dR\u0018\u0010/\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010oR\u0018\u0010s\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010dR\u0018\u0010u\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010oR\u0018\u0010w\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010dR\u0018\u0010y\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010dR\u0018\u0010Q\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010dR\u0018\u0010|\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010oR\u0016\u0010\u007f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010dR(\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010d\u001a\u0005\b\u0083\u0001\u0010\u0015\"\u0005\b\u0084\u0001\u0010$R\u0019\u0010V\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010oR\u0018\u0010\u0088\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010~R\u0019\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010dR\u0019\u0010%\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010dR*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0095\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/IntentPaymentModelClass;", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "intentParcel", "<init>", "(Landroid/os/Parcel;)V", "()V", "Landroid/net/Uri;", "uri", "", "rxiMtKDl", "(Landroid/net/Uri;)V", "k85yoboL", "", "r5PETn", "(Landroid/net/Uri;)Ljava/lang/String;", "pfHToxF", "()Landroid/net/Uri;", "pwNLHN6", "jwHWK", "()Ljava/lang/String;", "ax4dV", "h50zL1N", "cSo0B", "pIeOLUO0", "", "u4hrVG5i", "()Ljava/lang/Boolean;", "oG3PNj", "()Z", "gGesuy64", "bJd1xA", "oZuW0", "referrer", "iQJlO", "(Ljava/lang/String;)V", "referrerName", "pe41HzYS", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/content/Context;", "context", "rCZ0V", "(Landroid/os/Bundle;Landroid/content/Context;)V", "initiationMode", "yeAakhkZ", "isAmountEditable", "nCkWf", "(Z)V", "refId", "kuaYnerb", "zgyCN88q", "cNOKsX", "(Landroid/net/Uri;)Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/IntentPaymentModelClass;", "pjLCAo", "isInternal", "wzitIAJ8", "iqeJCB", "fJF5ikJ", "isTransparent", "fDw2PHn", "isReplay", "bYzRfh", "amount", "", "asrpyB", "(Ljava/lang/String;)D", "k1RnCK1W", "(Ljava/lang/String;)Ljava/lang/String;", "aB0u11", "(Landroid/net/Uri;)Z", "sgCXktTD", "parcel", "", "flags", "leZeY", "(Landroid/os/Parcel;I)V", "elpzZmY", "pv6OM", "sxIF4R1", "utmMedium", "yRR2N", "xAepMXB", "rE2D9ww", "rD35B", "isVerifiedMerchant", "tF6en9aP", "hFmLjv", "dest", "writeToParcel", "describeContents", "()I", "c7YX1WU9", "Landroid/os/Parcel;", "unpHX", "Landroid/net/Uri;", "jac3rpKK", "opaqueUri", "egwiL", "Ljava/lang/String;", "imgUrl", "hPPIn", "minAmount", "tEbMphw", "am", "vzUOf", "url", "tsE7SX", "rNBr2J6", "gWHlGdCk", "Ljava/lang/Boolean;", "mmRtg", "isCommentEditable", "iAc5tE", "isFinishOnSuccess", "jjhZYMmG", "isInternalDeeplink", "xDFeab8G", SDKConstants.KEY_UTM_SOURCE_MANDATE, "kTQyJgB", "uthSource", "qfNLGfG", "iKLSkMU1", "onusFlow", "pl7gz", "Z", "isTransparentFlow", "dUMDR3", "split", "utI2b6", "o2Yc6s8", "setQrId", "qrId", "qIFPdAS", "rIHX3", "isReplayIntent", "rVVCuD", "jG3Kcwxd", "", "pLwVUFgf", "J", "getBgTimeInMillis", "()J", "ixFdeR", "(J)V", "bgTimeInMillis", "x7Pg0Y", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class IntentPaymentModelClass extends PaymentBaseClass implements Parcelable {

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Parcel intentParcel;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public String split;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String imgUrl;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public Boolean isAmountEditable;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public String minAmount;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public String isFinishOnSuccess;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public Boolean onusFlow;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public String referrerName;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public Uri opaqueUri;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public Boolean isInternalDeeplink;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String uthSource;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public Boolean isCommentEditable;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public long bgTimeInMillis;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isTransparentFlow;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public Boolean isVerifiedMerchant;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public String utmMedium;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public boolean isReplayIntent;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public String initiationMode;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public String referrer;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String am;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String refId;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Uri uri;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public String qrId;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public String utmSource;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<IntentPaymentModelClass> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final IntentPaymentModelClass[] newArray(int i10) {
            return new IntentPaymentModelClass[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final IntentPaymentModelClass createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return IntentPaymentModelClass.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(IntentPaymentModelClass intentPaymentModelClass, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(intentPaymentModelClass, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            intentPaymentModelClass.leZeY(parcel, i10);
        }

        public IntentPaymentModelClass eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IntentPaymentModelClass(parcel);
        }

        public Companion() {
        }
    }

    public IntentPaymentModelClass(Parcel parcel) {
        String string;
        super(parcel);
        this.intentParcel = parcel;
        this.initiationMode = "00";
        Boolean bool = Boolean.FALSE;
        this.isAmountEditable = bool;
        this.isCommentEditable = bool;
        String str = SDKConstants.FALSE;
        this.isFinishOnSuccess = SDKConstants.FALSE;
        this.isInternalDeeplink = bool;
        this.uri = parcel != null ? (Uri) parcel.readParcelable(Uri.class.getClassLoader()) : null;
        Parcel parcel2 = this.intentParcel;
        this.opaqueUri = parcel2 != null ? (Uri) parcel2.readParcelable(Uri.class.getClassLoader()) : null;
        Parcel parcel3 = this.intentParcel;
        this.minAmount = parcel3 != null ? parcel3.readString() : null;
        Parcel parcel4 = this.intentParcel;
        this.url = parcel4 != null ? parcel4.readString() : null;
        Parcel parcel5 = this.intentParcel;
        this.refId = parcel5 != null ? parcel5.readString() : null;
        Parcel parcel6 = this.intentParcel;
        this.initiationMode = parcel6 != null ? parcel6.readString() : null;
        Parcel parcel7 = this.intentParcel;
        this.bgTimeInMillis = parcel7 != null ? parcel7.readLong() : 0L;
        Parcel parcel8 = this.intentParcel;
        Class cls = Boolean.TYPE;
        Object value = parcel8 != null ? parcel8.readValue(cls.getClassLoader()) : null;
        Boolean bool2 = value instanceof Boolean ? (Boolean) value : null;
        this.isAmountEditable = bool2 == null ? Boolean.TRUE : bool2;
        Parcel parcel9 = this.intentParcel;
        if (parcel9 != null && (string = parcel9.readString()) != null) {
            str = string;
        }
        this.isFinishOnSuccess = str;
        Parcel parcel10 = this.intentParcel;
        this.utmSource = parcel10 != null ? parcel10.readString() : null;
        Parcel parcel11 = this.intentParcel;
        Object value2 = parcel11 != null ? parcel11.readValue(cls.getClassLoader()) : null;
        Boolean bool3 = value2 instanceof Boolean ? (Boolean) value2 : null;
        this.onusFlow = bool3 == null ? bool : bool3;
        Parcel parcel12 = this.intentParcel;
        this.am = parcel12 != null ? parcel12.readString() : null;
        Parcel parcel13 = this.intentParcel;
        Object value3 = parcel13 != null ? parcel13.readValue(cls.getClassLoader()) : null;
        Boolean bool4 = value3 instanceof Boolean ? (Boolean) value3 : null;
        this.isTransparentFlow = bool4 != null ? bool4.booleanValue() : false;
        Parcel parcel14 = this.intentParcel;
        this.qrId = parcel14 != null ? parcel14.readString() : null;
        Parcel parcel15 = this.intentParcel;
        this.uthSource = parcel15 != null ? parcel15.readString() : null;
        Parcel parcel16 = this.intentParcel;
        this.utmMedium = parcel16 != null ? parcel16.readString() : null;
        Parcel parcel17 = this.intentParcel;
        this.imgUrl = parcel17 != null ? parcel17.readString() : null;
        Parcel parcel18 = this.intentParcel;
        this.split = parcel18 != null ? parcel18.readString() : null;
        Parcel parcel19 = this.intentParcel;
        Object value4 = parcel19 != null ? parcel19.readValue(cls.getClassLoader()) : null;
        Boolean bool5 = value4 instanceof Boolean ? (Boolean) value4 : null;
        this.isVerifiedMerchant = bool5 != null ? bool5 : bool;
        Parcel parcel20 = this.intentParcel;
        Object value5 = parcel20 != null ? parcel20.readValue(cls.getClassLoader()) : null;
        Boolean bool6 = value5 instanceof Boolean ? (Boolean) value5 : null;
        this.isReplayIntent = bool6 != null ? bool6.booleanValue() : false;
        Parcel parcel21 = this.intentParcel;
        this.referrer = parcel21 != null ? parcel21.readString() : null;
        Parcel parcel22 = this.intentParcel;
        this.referrerName = parcel22 != null ? parcel22.readString() : null;
    }

    public static /* synthetic */ void pGHyP(IntentPaymentModelClass intentPaymentModelClass, Bundle bundle, Context context, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyReferrerFromBundle");
        }
        if ((i10 & 2) != 0) {
            context = null;
        }
        intentPaymentModelClass.rCZ0V(bundle, context);
    }

    public boolean aB0u11(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("paytmEt");
        if (queryParameter != null && !StringsKt.isBlank(queryParameter) && Intrinsics.areEqual(this.isInternalDeeplink, Boolean.TRUE)) {
            return StringsKt.equals(queryParameter, "Y", true);
        }
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        PaymentData paymentData = getPaymentData();
        if (upiUtilsKT.zlPyDfl(paymentData != null ? paymentData.getAmountInString() : null) <= 0.0d) {
            return true;
        }
        try {
            return upiUtilsKT.cn2fu(uri.toString());
        } catch (Exception unused) {
            return false;
        }
    }

    public final double asrpyB(String amount) {
        if (amount != null) {
            return UpiUtilsKT.eszJ2B0a.zlPyDfl(StringsKt.trim((CharSequence) amount).toString());
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: ax4dV, reason: from getter */
    public final String getAm() {
        return this.am;
    }

    /* JADX INFO: renamed from: bJd1xA, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    public final void bYzRfh(boolean isReplay) {
        this.isReplayIntent = isReplay;
    }

    public final IntentPaymentModelClass cNOKsX(Uri uri) {
        pjLCAo(uri);
        yeAakhkZ("04");
        return this;
    }

    /* JADX INFO: renamed from: cSo0B, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean elpzZmY() {
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        Uri uri = this.uri;
        String queryParameter = uri != null ? uri.getQueryParameter("am") : null;
        Uri uri2 = this.uri;
        return upiUtilsKT.pGHyP(queryParameter, uri2 != null ? uri2.getQueryParameter("mam") : null);
    }

    public final void fDw2PHn(boolean isTransparent) {
        this.isTransparentFlow = isTransparent;
    }

    public final void fJF5ikJ(Uri uri) {
        this.opaqueUri = uri;
    }

    /* JADX INFO: renamed from: gGesuy64, reason: from getter */
    public final boolean getIsReplayIntent() {
        return this.isReplayIntent;
    }

    /* JADX INFO: renamed from: h50zL1N, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final boolean hFmLjv() {
        Boolean bool = this.isVerifiedMerchant;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void iQJlO(String referrer) {
        this.referrer = referrer;
    }

    public final void iqeJCB(Uri uri) {
        this.uri = uri;
    }

    public final void ixFdeR(long j10) {
        this.bgTimeInMillis = j10;
    }

    /* JADX INFO: renamed from: jwHWK, reason: from getter */
    public final String getMinAmount() {
        return this.minAmount;
    }

    public final String k1RnCK1W(String amount) {
        return String.valueOf(asrpyB(amount));
    }

    public final void k85yoboL(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        InstrumentData instrumentData = getInstrumentData();
        if (instrumentData != null) {
            String receiverIfsc = instrumentData.getReceiverIfsc();
            if (receiverIfsc == null || StringsKt.isBlank(receiverIfsc) || ((queryParameter6 = uri.getQueryParameter("paytmIfsc")) != null && !StringsKt.isBlank(queryParameter6))) {
                instrumentData.nyeBEo(uri.getQueryParameter("paytmIfsc"));
            }
            String receiverAccountNumber = instrumentData.getReceiverAccountNumber();
            if (receiverAccountNumber == null || StringsKt.isBlank(receiverAccountNumber) || ((queryParameter5 = uri.getQueryParameter("paytmAcc")) != null && !StringsKt.isBlank(queryParameter5))) {
                instrumentData.c1pvtY(uri.getQueryParameter("paytmAcc"));
            }
            String receiverAccountRefId = instrumentData.getReceiverAccountRefId();
            if (receiverAccountRefId == null || StringsKt.isBlank(receiverAccountRefId) || ((queryParameter4 = uri.getQueryParameter("paytmAr")) != null && !StringsKt.isBlank(queryParameter4))) {
                instrumentData.eImdmIyv(uri.getQueryParameter("paytmAr"));
            }
            String receiverCustId = instrumentData.getReceiverCustId();
            if (receiverCustId == null || StringsKt.isBlank(receiverCustId) || ((queryParameter3 = uri.getQueryParameter("pyUid")) != null && !StringsKt.isBlank(queryParameter3))) {
                instrumentData.eTQUrp(uri.getQueryParameter("pyUid"));
            }
        }
        ReceiverData receiverData = getReceiverData();
        if (receiverData != null) {
            String bankName = receiverData.getBankName();
            if (bankName == null || StringsKt.isBlank(bankName) || ((queryParameter2 = uri.getQueryParameter("paytmBn")) != null && !StringsKt.isBlank(queryParameter2))) {
                receiverData.rtsRj(uri.getQueryParameter("paytmBn"));
            }
            String phoneNumber = receiverData.getPhoneNumber();
            if (phoneNumber == null || StringsKt.isBlank(phoneNumber) || ((queryParameter = uri.getQueryParameter("pyPh")) != null && !StringsKt.isBlank(queryParameter))) {
                receiverData.gA0EO(uri.getQueryParameter("pyPh"));
            }
        }
        String queryParameter7 = uri.getQueryParameter("isFOS");
        if (queryParameter7 == null) {
            queryParameter7 = SDKConstants.FALSE;
        }
        this.isFinishOnSuccess = queryParameter7;
        this.utmSource = uri.getQueryParameter(SDKConstants.KEY_UTM_SOURCE);
        String queryParameter8 = uri.getQueryParameter("onus");
        this.onusFlow = queryParameter8 != null ? Boolean.valueOf(StringsKt.equals(queryParameter8, "true", true)) : null;
        this.uthSource = uri.getQueryParameter("uthSrc");
        this.utmMedium = uri.getQueryParameter("utm_medium");
    }

    public final void kuaYnerb(String refId) {
        Intrinsics.checkNotNullParameter(refId, "refId");
        this.refId = refId;
    }

    public final void leZeY(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        yRhi0ouT(parcel, flags);
        parcel.writeParcelable(this.uri, flags);
        parcel.writeParcelable(this.opaqueUri, flags);
        parcel.writeString(this.minAmount);
        parcel.writeString(this.url);
        parcel.writeString(this.refId);
        parcel.writeString(this.initiationMode);
        parcel.writeLong(this.bgTimeInMillis);
        parcel.writeValue(this.isAmountEditable);
        parcel.writeString(this.isFinishOnSuccess);
        parcel.writeString(this.utmSource);
        parcel.writeValue(this.onusFlow);
        parcel.writeString(this.am);
        parcel.writeValue(Boolean.valueOf(this.isTransparentFlow));
        parcel.writeString(this.qrId);
        parcel.writeString(this.uthSource);
        parcel.writeString(this.utmMedium);
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.split);
        parcel.writeValue(this.isVerifiedMerchant);
        parcel.writeValue(Boolean.valueOf(this.isReplayIntent));
        parcel.writeString(this.referrer);
        parcel.writeString(this.referrerName);
    }

    public final void nCkWf(boolean isAmountEditable) {
        this.isAmountEditable = Boolean.valueOf(isAmountEditable);
    }

    /* JADX INFO: renamed from: o2Yc6s8, reason: from getter */
    public final String getQrId() {
        return this.qrId;
    }

    public final boolean oG3PNj() {
        String str = this.isFinishOnSuccess;
        return str != null && StringsKt.equals(str, "true", true);
    }

    /* JADX INFO: renamed from: oZuW0, reason: from getter */
    public final String getReferrerName() {
        return this.referrerName;
    }

    /* JADX INFO: renamed from: pIeOLUO0, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    public final void pe41HzYS(String referrerName) {
        this.referrerName = referrerName;
    }

    public final Uri pfHToxF() {
        Uri uri = this.opaqueUri;
        if (uri != null) {
            return ExtensionsKt.uYRSwDm(uri);
        }
        return null;
    }

    public final void pjLCAo(Uri uri) {
        Uri uriUYRSwDm;
        this.uri = uri;
        if (uri == null || (uriUYRSwDm = ExtensionsKt.uYRSwDm(uri)) == null) {
            return;
        }
        rxiMtKDl(uriUYRSwDm);
    }

    public final boolean pv6OM() {
        return Intrinsics.areEqual(this.isInternalDeeplink, Boolean.TRUE);
    }

    public final Uri pwNLHN6() {
        Uri uri = this.uri;
        if (uri != null) {
            return ExtensionsKt.uYRSwDm(uri);
        }
        return null;
    }

    public final String r5PETn(Uri uri) {
        if (uri != null) {
            String queryParameter = uri.getQueryParameter("mam");
            String string = queryParameter != null ? StringsKt.trim((CharSequence) queryParameter).toString() : null;
            if (string != null && !StringsKt.isBlank(string)) {
                double dOyaOvpOs = UpiUtilsKT.eszJ2B0a.oyaOvpOs(string);
                if (dOyaOvpOs != 0.0d) {
                    return String.valueOf(dOyaOvpOs);
                }
            }
        }
        return null;
    }

    public final void rCZ0V(Bundle bundle, Context context) {
        XbU7b.eszJ2B0a(this, bundle, context);
    }

    /* JADX INFO: renamed from: rD35B, reason: from getter */
    public final String getSplit() {
        return this.split;
    }

    /* JADX INFO: renamed from: rE2D9ww, reason: from getter */
    public final Boolean getOnusFlow() {
        return this.onusFlow;
    }

    public final void rxiMtKDl(Uri uri) {
        String lowerCase;
        this.minAmount = r5PETn(uri);
        this.am = uri.getQueryParameter("am");
        this.url = uri.getQueryParameter("url");
        this.imgUrl = uri.getQueryParameter("imgUrl");
        this.refId = uri.getQueryParameter("tr");
        this.qrId = uri.getQueryParameter(SFMiYa.QR_KEY_IN_UPI_DL);
        this.split = uri.getQueryParameter("split");
        String queryParameter = uri.getQueryParameter("pn");
        String queryParameter2 = uri.getQueryParameter("pa");
        if (queryParameter2 != null) {
            lowerCase = queryParameter2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        yiLiUsMh(new InstrumentData("", lowerCase, null, null, null, null, 0, null, null, null, null, null, null, null, uri.getQueryParameter(UpiGTMLoader.pv6OM().z4RQA() ? "pyMid" : "mid"), 16368, null));
        InstrumentData instrumentData = getInstrumentData();
        boolean z10 = true;
        if (instrumentData != null) {
            instrumentData.jdF33N(StringsKt.equals(uri.getQueryParameter("paytmIsM"), "Y", true));
        }
        InstrumentData instrumentData2 = getInstrumentData();
        if (instrumentData2 != null) {
            if (!StringsKt.equals(uri.getQueryParameter("paytmIsM"), "Y", true) && !QChIE25g.zDWsfFRp().ivfTYNl().yiLiUsMh(uri.toString())) {
                z10 = false;
            }
            instrumentData2.sMxPLer(z10);
        }
        oqgjooY(new ReceiverData(queryParameter, null, this.imgUrl, null, null, ZTkvew3.egsKh(queryParameter), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108816, null));
        bzHsCEa(new PaymentData(uri.getQueryParameter(SFMiYa.EDC_TID), Double.valueOf(asrpyB(this.am)), k1RnCK1W(this.am), uri.getQueryParameter("tn"), uri.getQueryParameter("mc"), uri.getQueryParameter("cu"), uri.getQueryParameter("purpose"), null, null, null, null, 0L, 0L, 0L, null, null, null, k1RnCK1W(uri.getQueryParameter("bAm")), null, null, null, null, null, null, null, null, null, 134086528, null));
        String queryParameter3 = uri.getQueryParameter("tn");
        if (queryParameter3 != null && !StringsKt.isBlank(queryParameter3)) {
            if (getExtraData() == null) {
                rrOpSI(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
            }
            ExtraDataPlugin extraData = getExtraData();
            if (extraData != null) {
                extraData.setCommentEditable(sgCXktTD(uri));
            }
        }
        k85yoboL(uri);
        nCkWf(aB0u11(uri));
    }

    public boolean sgCXktTD(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("paytmCEt");
        if (queryParameter == null || StringsKt.isBlank(queryParameter) || !Intrinsics.areEqual(this.isInternalDeeplink, Boolean.TRUE)) {
            return false;
        }
        return StringsKt.equals(queryParameter, "Y", true);
    }

    /* JADX INFO: renamed from: sxIF4R1, reason: from getter */
    public final String getUtmSource() {
        return this.utmSource;
    }

    public final void tF6en9aP(boolean isVerifiedMerchant) {
        this.isVerifiedMerchant = Boolean.valueOf(isVerifiedMerchant);
    }

    /* JADX INFO: renamed from: u4hrVG5i, reason: from getter */
    public final Boolean getIsAmountEditable() {
        return this.isAmountEditable;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    public final void wzitIAJ8(boolean isInternal) {
        this.isInternalDeeplink = Boolean.valueOf(isInternal);
    }

    /* JADX INFO: renamed from: xAepMXB, reason: from getter */
    public final String getUtmMedium() {
        return this.utmMedium;
    }

    public final void yRR2N(String utmMedium) {
        Intrinsics.checkNotNullParameter(utmMedium, "utmMedium");
        this.utmMedium = utmMedium;
    }

    public final void yeAakhkZ(String initiationMode) {
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        this.initiationMode = initiationMode;
    }

    public final void zgyCN88q() throws IllegalAccessException {
        Uri uriUYRSwDm;
        Uri uri = this.uri;
        if (uri == null || (uriUYRSwDm = ExtensionsKt.uYRSwDm(uri)) == null) {
            return;
        }
        String authority = uriUYRSwDm.getAuthority();
        if (authority == null || !StringsKt.equals(authority, "mandate", true)) {
            String string = uriUYRSwDm.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!StringsKt.contains$default((CharSequence) string, (CharSequence) SDKConstants.DEEP_LINK_UPI_MANDATE_QUERY, false, 2, (Object) null)) {
                return;
            }
        }
        throw new IllegalAccessException("Mandate payment not supported in this flow.");
    }

    public IntentPaymentModelClass() {
        this(null);
    }
}
