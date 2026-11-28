package net.one97.paytm.upi.transaction.common.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.model.transaction.CurrencyConversionData;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInternationalTxnReqDetails;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bj\b\u0087\b\u0018\u0000  \u00012\u00020\u0001:\u0002¡\u0001Bã\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\u001c\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b&\u0010'B\u0013\b\u0016\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b&\u0010*J\u001d\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\u00020,2\u0006\u0010/\u001a\u00020(2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b0\u0010.J\r\u00101\u001a\u00020\u000b¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b5\u00102J\u001a\u00109\u001a\u0002082\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b9\u0010:R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u00104\"\u0004\b>\u0010?R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010<\u001a\u0004\bG\u00104\"\u0004\bH\u0010?R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010<\u001a\u0004\bJ\u00104\"\u0004\bK\u0010?R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010<\u001a\u0004\bM\u00104\"\u0004\bN\u0010?R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010<\u001a\u0004\bP\u00104\"\u0004\bQ\u0010?R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010<\u001a\u0004\bS\u00104\"\u0004\bT\u0010?R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010<\u001a\u0004\b\\\u00104\"\u0004\b]\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010<\u001a\u0004\b_\u00104\"\u0004\b`\u0010?R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010<\u001a\u0004\bb\u00104\"\u0004\bc\u0010?R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010\u0012\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010e\u001a\u0004\bk\u0010g\"\u0004\bl\u0010iR\"\u0010\u0013\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010e\u001a\u0004\bn\u0010g\"\u0004\bo\u0010iR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010<\u001a\u0004\bq\u00104\"\u0004\br\u0010?R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010<\u001a\u0004\bt\u00104\"\u0004\bu\u0010?R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010<\u001a\u0004\b}\u00104\"\u0004\b~\u0010?RG\u0010\u001c\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R'\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010<\u001a\u0005\b\u0086\u0001\u00104\"\u0005\b\u0087\u0001\u0010?R'\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010<\u001a\u0005\b\u0089\u0001\u00104\"\u0005\b\u008a\u0001\u0010?R'\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010<\u001a\u0005\b\u008c\u0001\u00104\"\u0005\b\u008d\u0001\u0010?R*\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R'\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010V\u001a\u0005\b\u0095\u0001\u0010X\"\u0005\b\u0096\u0001\u0010ZR'\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010<\u001a\u0005\b\u0098\u0001\u00104\"\u0005\b\u0099\u0001\u0010?R'\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010<\u001a\u0005\b\u009b\u0001\u00104\"\u0005\b\u009c\u0001\u0010?R'\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010<\u001a\u0005\b\u009e\u0001\u00104\"\u0005\b\u009f\u0001\u0010?¨\u0006¢\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentData;", "Landroid/os/Parcelable;", "", "txnId", "", "amount", "amountInString", "notes", "mcc", PayUtility.CURRENCY, "purpose", "", "bgColor", "bankFlowType", "txnNote", "destinationMessage", "", "paymentScanTime", "paymentStartTime", "processStartTime", "globalAddressType", HicDZW.KEY_TXN_CATEGORY, "Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;", "currentConversionData", "foreignAmount", "Ljava/util/LinkedHashMap;", "Lnet/one97/paytm/pluginupi/common/model/transaction/PromoOfferInfo;", "Lkotlin/collections/LinkedHashMap;", "promoOfferInfo", "orderId", "mPin", "txnSubType", "Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "intlTxnReqDetails", "displayTextColor", "arqc", "walletToken", "bioAuthCred", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;Ljava/lang/String;Ljava/util/LinkedHashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "bzHsCEa", "(Landroid/os/Parcel;I)V", "dest", "writeToParcel", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "sMxPLer", "rrOpSI", "(Ljava/lang/String;)V", "vo5p9AUA", "Ljava/lang/Double;", "aXYSYCVY", "()Ljava/lang/Double;", "eTQUrp", "(Ljava/lang/Double;)V", "gmzPK", "eLbhX59K", "nyeBEo", "zYD7SXW6", "rJCQt16", "myMyVU", "xINpNt2d", "mTWLV", "f4bPf", "fdmP9GD", "oZ7qYn", "setCurrency", "vskcqLTQ", "bsO5Vo", "setPurpose", "pz7TsV", "Ljava/lang/Integer;", "osx7Pl0E", "()Ljava/lang/Integer;", "setBgColor", "(Ljava/lang/Integer;)V", "dNE3s", "ivfTYNl", "setBankFlowType", "i2VlO", "c1pvtY", "hOK23P5", "zigsCJW", "zPJpxWz", "fk0tr", "ca3iT", "J", "jAM6dcNA", "()J", "ydGaB1bU", "(J)V", "bBHqyf", "rtsRj", "aNB31q", "xnFvJEz", "oyaOvpOs", "fIz14cTt", "cOkM2", "uTIfLNK0", "egsKh", "sRtu3PUY", "getTxnCategory", "m7KrVcu", "ytgMq", "Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;", "rjljd6i", "()Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;", "gA0EO", "(Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;)V", "lw3QOa", "q1ORKN", "z3luKc", "qLTwSRg", "Ljava/util/LinkedHashMap;", "n84TFkA9", "()Ljava/util/LinkedHashMap;", "sVizei", "(Ljava/util/LinkedHashMap;)V", "kEFka3", "getOrderId", "sgXstV", "nhkrxQ", "yxejkub", "d3penA", "gzG2nSGx", "eImdmIyv", "yiLiUsMh", "aunfN", "Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "uYRSwDm", "()Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;", "ceTXybVl", "(Lnet/one97/paytm/pluginupi/common/model/transaction/UpiPluginInternationalTxnReqDetails;)V", "lxTJQA", "qLLw0g", "setDisplayTextColor", "c7YX1WU9", "zDWsfFRp", "wtGiK9b", "unpHX", "mK94T", "gOqrBax", "jac3rpKK", "dUI84", "jdF33N", "egwiL", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentData implements Parcelable {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata and from toString */
    public UpiPluginInternationalTxnReqDetails intlTxnReqDetails;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public long paymentStartTime;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata and from toString */
    public String arqc;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public String globalAddressType;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public long paymentScanTime;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String bankFlowType;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String currency;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String amountInString;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata and from toString */
    public String txnSubType;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public String txnNote;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata and from toString */
    public String bioAuthCred;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata and from toString */
    public String orderId;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata and from toString */
    public String foreignAmount;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata and from toString */
    public Integer displayTextColor;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata and from toString */
    public String mPin;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String txnId;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public Integer bgColor;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata and from toString */
    public LinkedHashMap promoOfferInfo;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public String txnCategory;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata and from toString */
    public String walletToken;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public Double amount;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String purpose;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String mcc;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public long processStartTime;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public CurrencyConversionData currentConversionData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String notes;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public String destinationMessage;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PaymentData> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaymentData[] newArray(int i10) {
            return new PaymentData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaymentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PaymentData.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.PaymentData$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(PaymentData paymentData, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(paymentData, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            paymentData.bzHsCEa(parcel, i10);
        }

        public PaymentData eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentData(parcel);
        }

        public Companion() {
        }
    }

    public PaymentData() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
    }

    public final void aNB31q(long j10) {
        this.paymentStartTime = j10;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    public final void bzHsCEa(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.txnId);
        Double d10 = this.amount;
        parcel.writeDouble(d10 != null ? d10.doubleValue() : 0.0d);
        parcel.writeString(this.amountInString);
        parcel.writeString(this.notes);
        parcel.writeString(this.mcc);
        parcel.writeString(this.currency);
        parcel.writeString(this.purpose);
        parcel.writeValue(this.bgColor);
        parcel.writeString(this.bankFlowType);
        parcel.writeString(this.txnNote);
        parcel.writeString(this.destinationMessage);
        parcel.writeLong(this.paymentScanTime);
        parcel.writeLong(this.paymentStartTime);
        parcel.writeLong(this.processStartTime);
        parcel.writeString(this.globalAddressType);
        parcel.writeString(this.txnCategory);
        parcel.writeParcelable(this.currentConversionData, flags);
        parcel.writeString(this.foreignAmount);
        parcel.writeSerializable(this.promoOfferInfo);
        parcel.writeString(this.orderId);
        parcel.writeString(this.mPin);
        parcel.writeString(this.txnSubType);
        parcel.writeParcelable(this.intlTxnReqDetails, flags);
        parcel.writeValue(this.displayTextColor);
        parcel.writeString(this.arqc);
        parcel.writeString(this.walletToken);
        parcel.writeString(this.bioAuthCred);
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final String getTxnNote() {
        return this.txnNote;
    }

    public final void ceTXybVl(UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails) {
        this.intlTxnReqDetails = upiPluginInternationalTxnReqDetails;
    }

    public final void d3penA(String str) {
        this.mPin = str;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getBioAuthCred() {
        return this.bioAuthCred;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final String getTxnSubType() {
        return this.txnSubType;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getAmountInString() {
        return this.amountInString;
    }

    public final void eTQUrp(Double d10) {
        this.amount = d10;
    }

    public final void egsKh(String str) {
        this.globalAddressType = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentData)) {
            return false;
        }
        PaymentData paymentData = (PaymentData) other;
        return Intrinsics.areEqual(this.txnId, paymentData.txnId) && Intrinsics.areEqual((Object) this.amount, (Object) paymentData.amount) && Intrinsics.areEqual(this.amountInString, paymentData.amountInString) && Intrinsics.areEqual(this.notes, paymentData.notes) && Intrinsics.areEqual(this.mcc, paymentData.mcc) && Intrinsics.areEqual(this.currency, paymentData.currency) && Intrinsics.areEqual(this.purpose, paymentData.purpose) && Intrinsics.areEqual(this.bgColor, paymentData.bgColor) && Intrinsics.areEqual(this.bankFlowType, paymentData.bankFlowType) && Intrinsics.areEqual(this.txnNote, paymentData.txnNote) && Intrinsics.areEqual(this.destinationMessage, paymentData.destinationMessage) && this.paymentScanTime == paymentData.paymentScanTime && this.paymentStartTime == paymentData.paymentStartTime && this.processStartTime == paymentData.processStartTime && Intrinsics.areEqual(this.globalAddressType, paymentData.globalAddressType) && Intrinsics.areEqual(this.txnCategory, paymentData.txnCategory) && Intrinsics.areEqual(this.currentConversionData, paymentData.currentConversionData) && Intrinsics.areEqual(this.foreignAmount, paymentData.foreignAmount) && Intrinsics.areEqual(this.promoOfferInfo, paymentData.promoOfferInfo) && Intrinsics.areEqual(this.orderId, paymentData.orderId) && Intrinsics.areEqual(this.mPin, paymentData.mPin) && Intrinsics.areEqual(this.txnSubType, paymentData.txnSubType) && Intrinsics.areEqual(this.intlTxnReqDetails, paymentData.intlTxnReqDetails) && Intrinsics.areEqual(this.displayTextColor, paymentData.displayTextColor) && Intrinsics.areEqual(this.arqc, paymentData.arqc) && Intrinsics.areEqual(this.walletToken, paymentData.walletToken) && Intrinsics.areEqual(this.bioAuthCred, paymentData.bioAuthCred);
    }

    public final void f4bPf(String str) {
        this.mcc = str;
    }

    public final void fIz14cTt(long j10) {
        this.processStartTime = j10;
    }

    public final void fk0tr(String str) {
        this.destinationMessage = str;
    }

    public final void gA0EO(CurrencyConversionData currencyConversionData) {
        this.currentConversionData = currencyConversionData;
    }

    public final void gOqrBax(String str) {
        this.walletToken = str;
    }

    public final void hOK23P5(String str) {
        this.txnNote = str;
    }

    public int hashCode() {
        String str = this.txnId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.amount;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.amountInString;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.notes;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mcc;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.currency;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.purpose;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.bgColor;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.bankFlowType;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.txnNote;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.destinationMessage;
        int iHashCode11 = (((((((iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31) + Long.hashCode(this.paymentScanTime)) * 31) + Long.hashCode(this.paymentStartTime)) * 31) + Long.hashCode(this.processStartTime)) * 31;
        String str10 = this.globalAddressType;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.txnCategory;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        CurrencyConversionData currencyConversionData = this.currentConversionData;
        int iHashCode14 = (iHashCode13 + (currencyConversionData == null ? 0 : currencyConversionData.hashCode())) * 31;
        String str12 = this.foreignAmount;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        LinkedHashMap linkedHashMap = this.promoOfferInfo;
        int iHashCode16 = (iHashCode15 + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31;
        String str13 = this.orderId;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.mPin;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.txnSubType;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = this.intlTxnReqDetails;
        int iHashCode20 = (iHashCode19 + (upiPluginInternationalTxnReqDetails == null ? 0 : upiPluginInternationalTxnReqDetails.hashCode())) * 31;
        Integer num2 = this.displayTextColor;
        int iHashCode21 = (iHashCode20 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str16 = this.arqc;
        int iHashCode22 = (iHashCode21 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.walletToken;
        int iHashCode23 = (iHashCode22 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.bioAuthCred;
        return iHashCode23 + (str18 != null ? str18.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getBankFlowType() {
        return this.bankFlowType;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final long getPaymentScanTime() {
        return this.paymentScanTime;
    }

    public final void jdF33N(String str) {
        this.bioAuthCred = str;
    }

    public final void m7KrVcu(String str) {
        this.txnCategory = str;
    }

    /* JADX INFO: renamed from: mK94T, reason: from getter */
    public final String getWalletToken() {
        return this.walletToken;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getMcc() {
        return this.mcc;
    }

    public final void myMyVU(String str) {
        this.notes = str;
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final LinkedHashMap getPromoOfferInfo() {
        return this.promoOfferInfo;
    }

    public final void nyeBEo(String str) {
        this.amountInString = str;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Integer getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: oyaOvpOs, reason: from getter */
    public final long getProcessStartTime() {
        return this.processStartTime;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getForeignAmount() {
        return this.foreignAmount;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final Integer getDisplayTextColor() {
        return this.displayTextColor;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final CurrencyConversionData getCurrentConversionData() {
        return this.currentConversionData;
    }

    public final void rrOpSI(String str) {
        this.txnId = str;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final long getPaymentStartTime() {
        return this.paymentStartTime;
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    public final void sVizei(LinkedHashMap linkedHashMap) {
        this.promoOfferInfo = linkedHashMap;
    }

    public final void sgXstV(String str) {
        this.orderId = str;
    }

    public String toString() {
        return "PaymentData(txnId=" + this.txnId + ", amount=" + this.amount + ", amountInString=" + this.amountInString + ", notes=" + this.notes + ", mcc=" + this.mcc + ", currency=" + this.currency + ", purpose=" + this.purpose + ", bgColor=" + this.bgColor + ", bankFlowType=" + this.bankFlowType + ", txnNote=" + this.txnNote + ", destinationMessage=" + this.destinationMessage + ", paymentScanTime=" + this.paymentScanTime + ", paymentStartTime=" + this.paymentStartTime + ", processStartTime=" + this.processStartTime + ", globalAddressType=" + this.globalAddressType + ", txnCategory=" + this.txnCategory + ", currentConversionData=" + this.currentConversionData + ", foreignAmount=" + this.foreignAmount + ", promoOfferInfo=" + this.promoOfferInfo + ", orderId=" + this.orderId + ", mPin=" + this.mPin + ", txnSubType=" + this.txnSubType + ", intlTxnReqDetails=" + this.intlTxnReqDetails + ", displayTextColor=" + this.displayTextColor + ", arqc=" + this.arqc + ", walletToken=" + this.walletToken + ", bioAuthCred=" + this.bioAuthCred + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getGlobalAddressType() {
        return this.globalAddressType;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final UpiPluginInternationalTxnReqDetails getIntlTxnReqDetails() {
        return this.intlTxnReqDetails;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    public final void wtGiK9b(String str) {
        this.arqc = str;
    }

    public final void ydGaB1bU(long j10) {
        this.paymentScanTime = j10;
    }

    public final void yiLiUsMh(String str) {
        this.txnSubType = str;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getMPin() {
        return this.mPin;
    }

    public final void z3luKc(String str) {
        this.foreignAmount = str;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getArqc() {
        return this.arqc;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getDestinationMessage() {
        return this.destinationMessage;
    }

    public PaymentData(String str, Double d10, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, long j10, long j11, long j12, String str10, String str11, CurrencyConversionData currencyConversionData, String str12, LinkedHashMap linkedHashMap, String str13, String str14, String str15, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, Integer num2, String str16, String str17, String str18) {
        this.txnId = str;
        this.amount = d10;
        this.amountInString = str2;
        this.notes = str3;
        this.mcc = str4;
        this.currency = str5;
        this.purpose = str6;
        this.bgColor = num;
        this.bankFlowType = str7;
        this.txnNote = str8;
        this.destinationMessage = str9;
        this.paymentScanTime = j10;
        this.paymentStartTime = j11;
        this.processStartTime = j12;
        this.globalAddressType = str10;
        this.txnCategory = str11;
        this.currentConversionData = currencyConversionData;
        this.foreignAmount = str12;
        this.promoOfferInfo = linkedHashMap;
        this.orderId = str13;
        this.mPin = str14;
        this.txnSubType = str15;
        this.intlTxnReqDetails = upiPluginInternationalTxnReqDetails;
        this.displayTextColor = num2;
        this.arqc = str16;
        this.walletToken = str17;
        this.bioAuthCred = str18;
    }

    public /* synthetic */ PaymentData(String str, Double d10, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, long j10, long j11, long j12, String str10, String str11, CurrencyConversionData currencyConversionData, String str12, LinkedHashMap linkedHashMap, String str13, String str14, String str15, UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails, Integer num2, String str16, String str17, String str18, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : d10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? "" : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? -1L : j10, (i10 & 4096) != 0 ? -1L : j11, (i10 & 8192) == 0 ? j12 : -1L, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str10, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str11, (i10 & 65536) != 0 ? null : currencyConversionData, (i10 & 131072) != 0 ? null : str12, (i10 & 262144) != 0 ? null : linkedHashMap, (i10 & 524288) != 0 ? null : str13, (i10 & 1048576) != 0 ? null : str14, (i10 & 2097152) != 0 ? null : str15, (i10 & 4194304) != 0 ? null : upiPluginInternationalTxnReqDetails, (i10 & 8388608) != 0 ? null : num2, (i10 & 16777216) != 0 ? null : str16, (i10 & 33554432) != 0 ? null : str17, (i10 & 67108864) != 0 ? null : str18);
    }

    public PaymentData(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
        this.txnId = parcel != null ? parcel.readString() : null;
        this.amount = parcel != null ? Double.valueOf(parcel.readDouble()) : null;
        this.amountInString = parcel != null ? parcel.readString() : null;
        this.notes = parcel != null ? parcel.readString() : null;
        this.mcc = parcel != null ? parcel.readString() : null;
        this.currency = parcel != null ? parcel.readString() : null;
        this.purpose = parcel != null ? parcel.readString() : null;
        Class cls = Integer.TYPE;
        this.bgColor = (Integer) (parcel != null ? parcel.readValue(cls.getClassLoader()) : null);
        this.bankFlowType = parcel != null ? parcel.readString() : null;
        this.txnNote = parcel != null ? parcel.readString() : null;
        this.destinationMessage = parcel != null ? parcel.readString() : null;
        this.paymentScanTime = parcel != null ? parcel.readLong() : -1L;
        this.paymentStartTime = parcel != null ? parcel.readLong() : -1L;
        this.processStartTime = parcel != null ? parcel.readLong() : -1L;
        this.globalAddressType = parcel != null ? parcel.readString() : null;
        this.txnCategory = parcel != null ? parcel.readString() : null;
        this.currentConversionData = parcel != null ? (CurrencyConversionData) parcel.readParcelable(CurrencyConversionData.class.getClassLoader()) : null;
        this.foreignAmount = parcel != null ? parcel.readString() : null;
        Serializable linkedHashMap = (parcel == null || (linkedHashMap = parcel.readSerializable()) == null) ? new LinkedHashMap() : linkedHashMap;
        this.promoOfferInfo = linkedHashMap instanceof LinkedHashMap ? (LinkedHashMap) linkedHashMap : null;
        this.orderId = parcel != null ? parcel.readString() : null;
        this.mPin = parcel != null ? parcel.readString() : null;
        this.txnSubType = parcel != null ? parcel.readString() : null;
        this.intlTxnReqDetails = parcel != null ? (UpiPluginInternationalTxnReqDetails) parcel.readParcelable(UpiPluginInternationalTxnReqDetails.class.getClassLoader()) : null;
        this.displayTextColor = (Integer) (parcel != null ? parcel.readValue(cls.getClassLoader()) : null);
        this.arqc = parcel != null ? parcel.readString() : null;
        this.walletToken = parcel != null ? parcel.readString() : null;
        this.bioAuthCred = parcel != null ? parcel.readString() : null;
    }
}
