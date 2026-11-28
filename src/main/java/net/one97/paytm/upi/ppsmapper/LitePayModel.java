package net.one97.paytm.upi.ppsmapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bS\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b+\u0010(J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010*\"\u0004\b4\u00105R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010*\"\u0004\b8\u00105R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\b:\u0010*\"\u0004\b;\u00105R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00102\u001a\u0004\b=\u0010*\"\u0004\b>\u00105R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00102\u001a\u0004\b@\u0010*\"\u0004\bA\u00105R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00102\u001a\u0004\bC\u0010*\"\u0004\bD\u00105R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00102\u001a\u0004\bF\u0010*\"\u0004\bG\u00105R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00102\u001a\u0004\bI\u0010*\"\u0004\bJ\u00105R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u00102\u001a\u0004\bL\u0010*\"\u0004\bM\u00105R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u00102\u001a\u0004\bO\u0010*\"\u0004\bP\u00105R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u00102\u001a\u0004\bR\u0010*\"\u0004\bS\u00105R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u00102\u001a\u0004\bU\u0010*\"\u0004\bV\u00105R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u00102\u001a\u0004\bX\u0010*\"\u0004\bY\u00105R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u00102\u001a\u0004\b[\u0010*\"\u0004\b\\\u00105R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u00102\u001a\u0004\b^\u0010*\"\u0004\b_\u00105R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u00102\u001a\u0004\ba\u0010*\"\u0004\bb\u00105R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u00102\u001a\u0004\bd\u0010*\"\u0004\be\u00105R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u00102\u001a\u0004\bg\u0010*\"\u0004\bh\u00105R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u00102\u001a\u0004\bj\u0010*\"\u0004\bk\u00105R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u00102\u001a\u0004\bm\u0010*\"\u0004\bn\u00105R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u00102\u001a\u0004\bp\u0010*\"\u0004\bq\u00105R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u00102\u001a\u0004\bs\u0010*\"\u0004\bt\u00105RB\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u00102\u001a\u0004\b|\u0010*\"\u0004\b}\u00105R%\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u00102\u001a\u0004\b\u007f\u0010*\"\u0005\b\u0080\u0001\u00105¨\u0006\u0081\u0001"}, d2 = {"Lnet/one97/paytm/upi/ppsmapper/LitePayModel;", "Landroid/os/Parcelable;", "", "txnId", "amount", "txnType", "payMode", SDKConstants.PAYER_VPA, "payerMobileNo", PayUtility.LRN, "payeeName", SDKConstants.PAYEE_VPA, "payeeMobileNo", CJRQRScanResultModel.KEY_PAYEE_TYPE, "payeeMcc", "arqc", "note", "initiationMode", "data", "merchantTxnId", "merchantOrderId", SDKConstants.KEY_MERCHANT_ID, "refId", "liteBalance", "purpose", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", "onusMerchant", "channelCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "c1pvtY", "setTxnId", "(Ljava/lang/String;)V", "vo5p9AUA", "eszJ2B0a", "setAmount", "gmzPK", "eImdmIyv", "setTxnType", "zYD7SXW6", "uYRSwDm", "setPayMode", "xINpNt2d", "n84TFkA9", "setPayerVpa", "fdmP9GD", "oyaOvpOs", "setPayerMobileNo", "vskcqLTQ", "oZ7qYn", "setLrn", "pz7TsV", "rJCQt16", "setPayeeName", "dNE3s", "rtsRj", "setPayeeVpa", "i2VlO", "mTWLV", "setPayeeMobileNo", "zigsCJW", "jAM6dcNA", "setPayeeType", "ca3iT", "yxejkub", "setPayeeMcc", "bBHqyf", "aXYSYCVY", "setArqc", "xnFvJEz", "q1ORKN", "setNote", "cOkM2", "osx7Pl0E", "setInitiationMode", "sRtu3PUY", "zDWsfFRp", "setData", "ytgMq", "qLLw0g", "setMerchantTxnId", "lw3QOa", "zPJpxWz", "setMerchantOrderId", "qLTwSRg", "rjljd6i", "setMerchantId", "kEFka3", "sMxPLer", "setRefId", "nhkrxQ", "dUI84", "setLiteBalance", "gzG2nSGx", "bsO5Vo", "setPurpose", "aunfN", "Ljava/util/HashMap;", "ivfTYNl", "()Ljava/util/HashMap;", "mK94T", "(Ljava/util/HashMap;)V", "lxTJQA", "uTIfLNK0", "setOnusMerchant", "c7YX1WU9", "eLbhX59K", "setChannelCode", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LitePayModel implements Parcelable {
    public static final Parcelable.Creator<LitePayModel> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata and from toString */
    public HashMap extendedInfo;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public String arqc;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata and from toString */
    public String channelCode;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public String initiationMode;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public String payeeMcc;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String payeeVpa;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String payerMobileNo;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String txnType;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata and from toString */
    public String purpose;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public String payeeMobileNo;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata and from toString */
    public String refId;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata and from toString */
    public String merchantOrderId;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata and from toString */
    public String onusMerchant;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata and from toString */
    public String liteBalance;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String txnId;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public String payeeName;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata and from toString */
    public String merchantId;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public String data;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String amount;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String lrn;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String payerVpa;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public String note;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public String merchantTxnId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String payMode;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public String payeeType;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final LitePayModel[] newArray(int i10) {
            return new LitePayModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final LitePayModel createFromParcel(Parcel parcel) {
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i10 = parcel.readInt();
                HashMap map2 = new HashMap(i10);
                int i11 = 0;
                while (i11 != i10) {
                    map2.put(parcel.readString(), parcel.readString());
                    i11++;
                    i10 = i10;
                }
                map = map2;
                string = string;
            }
            return new LitePayModel(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20, string21, string22, map, parcel.readString(), parcel.readString());
        }
    }

    public LitePayModel(String txnId, String amount, String txnType, String str, String payerVpa, String payerMobileNo, String lrn, String payeeName, String payeeVpa, String str2, String payeeType, String str3, String arqc, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, HashMap map, String str13, String str14) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(payerMobileNo, "payerMobileNo");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(payeeType, "payeeType");
        Intrinsics.checkNotNullParameter(arqc, "arqc");
        this.txnId = txnId;
        this.amount = amount;
        this.txnType = txnType;
        this.payMode = str;
        this.payerVpa = payerVpa;
        this.payerMobileNo = payerMobileNo;
        this.lrn = lrn;
        this.payeeName = payeeName;
        this.payeeVpa = payeeVpa;
        this.payeeMobileNo = str2;
        this.payeeType = payeeType;
        this.payeeMcc = str3;
        this.arqc = arqc;
        this.note = str4;
        this.initiationMode = str5;
        this.data = str6;
        this.merchantTxnId = str7;
        this.merchantOrderId = str8;
        this.merchantId = str9;
        this.refId = str10;
        this.liteBalance = str11;
        this.purpose = str12;
        this.extendedInfo = map;
        this.onusMerchant = str13;
        this.channelCode = str14;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getArqc() {
        return this.arqc;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getLiteBalance() {
        return this.liteBalance;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LitePayModel)) {
            return false;
        }
        LitePayModel litePayModel = (LitePayModel) other;
        return Intrinsics.areEqual(this.txnId, litePayModel.txnId) && Intrinsics.areEqual(this.amount, litePayModel.amount) && Intrinsics.areEqual(this.txnType, litePayModel.txnType) && Intrinsics.areEqual(this.payMode, litePayModel.payMode) && Intrinsics.areEqual(this.payerVpa, litePayModel.payerVpa) && Intrinsics.areEqual(this.payerMobileNo, litePayModel.payerMobileNo) && Intrinsics.areEqual(this.lrn, litePayModel.lrn) && Intrinsics.areEqual(this.payeeName, litePayModel.payeeName) && Intrinsics.areEqual(this.payeeVpa, litePayModel.payeeVpa) && Intrinsics.areEqual(this.payeeMobileNo, litePayModel.payeeMobileNo) && Intrinsics.areEqual(this.payeeType, litePayModel.payeeType) && Intrinsics.areEqual(this.payeeMcc, litePayModel.payeeMcc) && Intrinsics.areEqual(this.arqc, litePayModel.arqc) && Intrinsics.areEqual(this.note, litePayModel.note) && Intrinsics.areEqual(this.initiationMode, litePayModel.initiationMode) && Intrinsics.areEqual(this.data, litePayModel.data) && Intrinsics.areEqual(this.merchantTxnId, litePayModel.merchantTxnId) && Intrinsics.areEqual(this.merchantOrderId, litePayModel.merchantOrderId) && Intrinsics.areEqual(this.merchantId, litePayModel.merchantId) && Intrinsics.areEqual(this.refId, litePayModel.refId) && Intrinsics.areEqual(this.liteBalance, litePayModel.liteBalance) && Intrinsics.areEqual(this.purpose, litePayModel.purpose) && Intrinsics.areEqual(this.extendedInfo, litePayModel.extendedInfo) && Intrinsics.areEqual(this.onusMerchant, litePayModel.onusMerchant) && Intrinsics.areEqual(this.channelCode, litePayModel.channelCode);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public int hashCode() {
        int iHashCode = ((((this.txnId.hashCode() * 31) + this.amount.hashCode()) * 31) + this.txnType.hashCode()) * 31;
        String str = this.payMode;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.payerVpa.hashCode()) * 31) + this.payerMobileNo.hashCode()) * 31) + this.lrn.hashCode()) * 31) + this.payeeName.hashCode()) * 31) + this.payeeVpa.hashCode()) * 31;
        String str2 = this.payeeMobileNo;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.payeeType.hashCode()) * 31;
        String str3 = this.payeeMcc;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.arqc.hashCode()) * 31;
        String str4 = this.note;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.initiationMode;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.data;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.merchantTxnId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.merchantOrderId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.merchantId;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.refId;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.liteBalance;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.purpose;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        HashMap map = this.extendedInfo;
        int iHashCode14 = (iHashCode13 + (map == null ? 0 : map.hashCode())) * 31;
        String str13 = this.onusMerchant;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.channelCode;
        return iHashCode15 + (str14 != null ? str14.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final HashMap getExtendedInfo() {
        return this.extendedInfo;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getPayeeType() {
        return this.payeeType;
    }

    public final void mK94T(HashMap map) {
        this.extendedInfo = map;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    /* JADX INFO: renamed from: oyaOvpOs, reason: from getter */
    public final String getPayerMobileNo() {
        return this.payerMobileNo;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getMerchantTxnId() {
        return this.merchantTxnId;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    public String toString() {
        return "LitePayModel(txnId=" + this.txnId + ", amount=" + this.amount + ", txnType=" + this.txnType + ", payMode=" + this.payMode + ", payerVpa=" + this.payerVpa + ", payerMobileNo=" + this.payerMobileNo + ", lrn=" + this.lrn + ", payeeName=" + this.payeeName + ", payeeVpa=" + this.payeeVpa + ", payeeMobileNo=" + this.payeeMobileNo + ", payeeType=" + this.payeeType + ", payeeMcc=" + this.payeeMcc + ", arqc=" + this.arqc + ", note=" + this.note + ", initiationMode=" + this.initiationMode + ", data=" + this.data + ", merchantTxnId=" + this.merchantTxnId + ", merchantOrderId=" + this.merchantOrderId + ", merchantId=" + this.merchantId + ", refId=" + this.refId + ", liteBalance=" + this.liteBalance + ", purpose=" + this.purpose + ", extendedInfo=" + this.extendedInfo + ", onusMerchant=" + this.onusMerchant + ", channelCode=" + this.channelCode + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getOnusMerchant() {
        return this.onusMerchant;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.txnId);
        dest.writeString(this.amount);
        dest.writeString(this.txnType);
        dest.writeString(this.payMode);
        dest.writeString(this.payerVpa);
        dest.writeString(this.payerMobileNo);
        dest.writeString(this.lrn);
        dest.writeString(this.payeeName);
        dest.writeString(this.payeeVpa);
        dest.writeString(this.payeeMobileNo);
        dest.writeString(this.payeeType);
        dest.writeString(this.payeeMcc);
        dest.writeString(this.arqc);
        dest.writeString(this.note);
        dest.writeString(this.initiationMode);
        dest.writeString(this.data);
        dest.writeString(this.merchantTxnId);
        dest.writeString(this.merchantOrderId);
        dest.writeString(this.merchantId);
        dest.writeString(this.refId);
        dest.writeString(this.liteBalance);
        dest.writeString(this.purpose);
        HashMap map = this.extendedInfo;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                dest.writeString((String) entry.getKey());
                dest.writeString((String) entry.getValue());
            }
        }
        dest.writeString(this.onusMerchant);
        dest.writeString(this.channelCode);
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getMerchantOrderId() {
        return this.merchantOrderId;
    }
}
