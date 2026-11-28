package net.one97.paytm.upi.ppsmapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bB\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020%¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020%HÖ\u0001¢\u0006\u0004\b.\u0010+J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010-R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b8\u0010-R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b:\u0010-R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u0010-R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u0010-R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u00105\u001a\u0004\b@\u0010-R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u00105\u001a\u0004\bB\u0010-R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u00105\u001a\u0004\bD\u0010-R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u00105\u001a\u0004\bF\u0010-R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u00105\u001a\u0004\bH\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u00105\u001a\u0004\bJ\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u00105\u001a\u0004\bL\u0010-R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u00105\u001a\u0004\bN\u0010-R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u00105\u001a\u0004\bP\u0010-R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u00105\u001a\u0004\bR\u0010-R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u00105\u001a\u0004\bT\u0010-R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u00105\u001a\u0004\bV\u0010-R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u00105\u001a\u0004\bX\u0010-R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bY\u00105\u001a\u0004\bZ\u0010-R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u00105\u001a\u0004\b\\\u0010-R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b]\u00105\u001a\u0004\b^\u0010-R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b_\u00105\u001a\u0004\b`\u0010-R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\ba\u00105\u001a\u0004\bb\u0010-R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bc\u00105\u001a\u0004\bd\u0010-R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\be\u00105\u001a\u0004\bf\u0010-R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bg\u00105\u001a\u0004\bh\u0010-R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bi\u00105\u001a\u0004\bj\u0010-R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bk\u00105\u001a\u0004\bl\u0010-R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bm\u00105\u001a\u0004\bn\u0010-R$\u0010 \u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u00105\u001a\u0004\bp\u0010-\"\u0004\bq\u0010r¨\u0006s"}, d2 = {"Lnet/one97/paytm/upi/ppsmapper/CreateMandateModel;", "Landroid/os/Parcelable;", "", HicDZW.KEY_ACC_REF_ID, "amount", "amountRule", CJRConstants.APP, "data", "deviceId", "frequencyPattern", "frequencyRule", "frequencyType", "initiationMode", "mandateName", "minimumAmount", "mobileNo", "mpin", "note", "payeeMcc", "payeeName", "payeeVa", "payerVa", "qrExpire", "qrTs", SFMiYa.INTENT_QUERY, "refCategory", "refId", "refUrl", SDKConstants.SEQUENCE_NUMBER, "purpose", "validityEndDate", "validityStartDate", "channelCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "vo5p9AUA", "aXYSYCVY", "gmzPK", "eLbhX59K", "zYD7SXW6", "zDWsfFRp", "xINpNt2d", "osx7Pl0E", "fdmP9GD", "dUI84", "vskcqLTQ", "oZ7qYn", "pz7TsV", "rjljd6i", "dNE3s", "zPJpxWz", "i2VlO", "qLLw0g", "zigsCJW", "q1ORKN", "ca3iT", "uTIfLNK0", "bBHqyf", "uYRSwDm", "xnFvJEz", "yxejkub", "cOkM2", "mTWLV", "sRtu3PUY", "rJCQt16", "ytgMq", "jAM6dcNA", "lw3QOa", "rtsRj", "qLTwSRg", "oyaOvpOs", "kEFka3", "bsO5Vo", "nhkrxQ", "sMxPLer", "gzG2nSGx", "c1pvtY", "aunfN", "eImdmIyv", "lxTJQA", "mK94T", "c7YX1WU9", "eTQUrp", "unpHX", "nyeBEo", "jac3rpKK", "n84TFkA9", "egwiL", "wtGiK9b", "hPPIn", "jdF33N", "tEbMphw", "ivfTYNl", "setChannelCode", "(Ljava/lang/String;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateMandateModel implements Parcelable {
    public static final Parcelable.Creator<CreateMandateModel> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata and from toString */
    public final String refCategory;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public final String mobileNo;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata and from toString */
    public final String refUrl;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public final String note;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public final String minimumAmount;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final String frequencyType;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata and from toString */
    public final String validityEndDate;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String deviceId;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String amountRule;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata and from toString */
    public final String query;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata and from toString */
    public final String validityStartDate;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final String initiationMode;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata and from toString */
    public final String purpose;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata and from toString */
    public final String qrExpire;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata and from toString */
    public final String payeeVa;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata and from toString */
    public final String refId;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata and from toString */
    public final String qrTs;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String accRefId;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final String frequencyRule;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata and from toString */
    public final String payerVa;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public final String payeeMcc;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata and from toString */
    public String channelCode;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata and from toString */
    public final String seqNo;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String amount;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String frequencyPattern;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String data;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public final String mpin;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public final String payeeName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String app;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public final String mandateName;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final CreateMandateModel[] newArray(int i10) {
            return new CreateMandateModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final CreateMandateModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreateMandateModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public CreateMandateModel(String str, String amount, String str2, String app2, String str3, String deviceId, String frequencyPattern, String frequencyRule, String frequencyType, String initiationMode, String str4, String str5, String str6, String mpin, String str7, String payeeMcc, String payeeName, String payeeVa, String payerVa, String str8, String str9, String str10, String str11, String str12, String str13, String seqNo, String purpose, String validityEndDate, String str14, String str15) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(frequencyPattern, "frequencyPattern");
        Intrinsics.checkNotNullParameter(frequencyRule, "frequencyRule");
        Intrinsics.checkNotNullParameter(frequencyType, "frequencyType");
        Intrinsics.checkNotNullParameter(initiationMode, "initiationMode");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(payeeMcc, "payeeMcc");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(validityEndDate, "validityEndDate");
        this.accRefId = str;
        this.amount = amount;
        this.amountRule = str2;
        this.app = app2;
        this.data = str3;
        this.deviceId = deviceId;
        this.frequencyPattern = frequencyPattern;
        this.frequencyRule = frequencyRule;
        this.frequencyType = frequencyType;
        this.initiationMode = initiationMode;
        this.mandateName = str4;
        this.minimumAmount = str5;
        this.mobileNo = str6;
        this.mpin = mpin;
        this.note = str7;
        this.payeeMcc = payeeMcc;
        this.payeeName = payeeName;
        this.payeeVa = payeeVa;
        this.payerVa = payerVa;
        this.qrExpire = str8;
        this.qrTs = str9;
        this.query = str10;
        this.refCategory = str11;
        this.refId = str12;
        this.refUrl = str13;
        this.seqNo = seqNo;
        this.purpose = purpose;
        this.validityEndDate = validityEndDate;
        this.validityStartDate = str14;
        this.channelCode = str15;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final String getQrExpire() {
        return this.qrExpire;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final String getRefCategory() {
        return this.refCategory;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getAmountRule() {
        return this.amountRule;
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final String getRefUrl() {
        return this.refUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateMandateModel)) {
            return false;
        }
        CreateMandateModel createMandateModel = (CreateMandateModel) other;
        return Intrinsics.areEqual(this.accRefId, createMandateModel.accRefId) && Intrinsics.areEqual(this.amount, createMandateModel.amount) && Intrinsics.areEqual(this.amountRule, createMandateModel.amountRule) && Intrinsics.areEqual(this.app, createMandateModel.app) && Intrinsics.areEqual(this.data, createMandateModel.data) && Intrinsics.areEqual(this.deviceId, createMandateModel.deviceId) && Intrinsics.areEqual(this.frequencyPattern, createMandateModel.frequencyPattern) && Intrinsics.areEqual(this.frequencyRule, createMandateModel.frequencyRule) && Intrinsics.areEqual(this.frequencyType, createMandateModel.frequencyType) && Intrinsics.areEqual(this.initiationMode, createMandateModel.initiationMode) && Intrinsics.areEqual(this.mandateName, createMandateModel.mandateName) && Intrinsics.areEqual(this.minimumAmount, createMandateModel.minimumAmount) && Intrinsics.areEqual(this.mobileNo, createMandateModel.mobileNo) && Intrinsics.areEqual(this.mpin, createMandateModel.mpin) && Intrinsics.areEqual(this.note, createMandateModel.note) && Intrinsics.areEqual(this.payeeMcc, createMandateModel.payeeMcc) && Intrinsics.areEqual(this.payeeName, createMandateModel.payeeName) && Intrinsics.areEqual(this.payeeVa, createMandateModel.payeeVa) && Intrinsics.areEqual(this.payerVa, createMandateModel.payerVa) && Intrinsics.areEqual(this.qrExpire, createMandateModel.qrExpire) && Intrinsics.areEqual(this.qrTs, createMandateModel.qrTs) && Intrinsics.areEqual(this.query, createMandateModel.query) && Intrinsics.areEqual(this.refCategory, createMandateModel.refCategory) && Intrinsics.areEqual(this.refId, createMandateModel.refId) && Intrinsics.areEqual(this.refUrl, createMandateModel.refUrl) && Intrinsics.areEqual(this.seqNo, createMandateModel.seqNo) && Intrinsics.areEqual(this.purpose, createMandateModel.purpose) && Intrinsics.areEqual(this.validityEndDate, createMandateModel.validityEndDate) && Intrinsics.areEqual(this.validityStartDate, createMandateModel.validityStartDate) && Intrinsics.areEqual(this.channelCode, createMandateModel.channelCode);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    public int hashCode() {
        String str = this.accRefId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.amount.hashCode()) * 31;
        String str2 = this.amountRule;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.app.hashCode()) * 31;
        String str3 = this.data;
        int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.deviceId.hashCode()) * 31) + this.frequencyPattern.hashCode()) * 31) + this.frequencyRule.hashCode()) * 31) + this.frequencyType.hashCode()) * 31) + this.initiationMode.hashCode()) * 31;
        String str4 = this.mandateName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.minimumAmount;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mobileNo;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.mpin.hashCode()) * 31;
        String str7 = this.note;
        int iHashCode7 = (((((((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.payeeMcc.hashCode()) * 31) + this.payeeName.hashCode()) * 31) + this.payeeVa.hashCode()) * 31) + this.payerVa.hashCode()) * 31;
        String str8 = this.qrExpire;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.qrTs;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.query;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.refCategory;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.refId;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.refUrl;
        int iHashCode13 = (((((((iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31) + this.seqNo.hashCode()) * 31) + this.purpose.hashCode()) * 31) + this.validityEndDate.hashCode()) * 31;
        String str14 = this.validityStartDate;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.channelCode;
        return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: jdF33N, reason: from getter */
    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    /* JADX INFO: renamed from: mK94T, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: nyeBEo, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getFrequencyPattern() {
        return this.frequencyPattern;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: oyaOvpOs, reason: from getter */
    public final String getPayerVa() {
        return this.payerVa;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getMandateName() {
        return this.mandateName;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final String getPayeeMcc() {
        return this.payeeMcc;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getFrequencyRule() {
        return this.frequencyRule;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final String getPayeeVa() {
        return this.payeeVa;
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final String getQrTs() {
        return this.qrTs;
    }

    public String toString() {
        return "CreateMandateModel(accRefId=" + this.accRefId + ", amount=" + this.amount + ", amountRule=" + this.amountRule + ", app=" + this.app + ", data=" + this.data + ", deviceId=" + this.deviceId + ", frequencyPattern=" + this.frequencyPattern + ", frequencyRule=" + this.frequencyRule + ", frequencyType=" + this.frequencyType + ", initiationMode=" + this.initiationMode + ", mandateName=" + this.mandateName + ", minimumAmount=" + this.minimumAmount + ", mobileNo=" + this.mobileNo + ", mpin=" + this.mpin + ", note=" + this.note + ", payeeMcc=" + this.payeeMcc + ", payeeName=" + this.payeeName + ", payeeVa=" + this.payeeVa + ", payerVa=" + this.payerVa + ", qrExpire=" + this.qrExpire + ", qrTs=" + this.qrTs + ", query=" + this.query + ", refCategory=" + this.refCategory + ", refId=" + this.refId + ", refUrl=" + this.refUrl + ", seqNo=" + this.seqNo + ", purpose=" + this.purpose + ", validityEndDate=" + this.validityEndDate + ", validityStartDate=" + this.validityStartDate + ", channelCode=" + this.channelCode + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getMinimumAmount() {
        return this.minimumAmount;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getMobileNo() {
        return this.mobileNo;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.accRefId);
        dest.writeString(this.amount);
        dest.writeString(this.amountRule);
        dest.writeString(this.app);
        dest.writeString(this.data);
        dest.writeString(this.deviceId);
        dest.writeString(this.frequencyPattern);
        dest.writeString(this.frequencyRule);
        dest.writeString(this.frequencyType);
        dest.writeString(this.initiationMode);
        dest.writeString(this.mandateName);
        dest.writeString(this.minimumAmount);
        dest.writeString(this.mobileNo);
        dest.writeString(this.mpin);
        dest.writeString(this.note);
        dest.writeString(this.payeeMcc);
        dest.writeString(this.payeeName);
        dest.writeString(this.payeeVa);
        dest.writeString(this.payerVa);
        dest.writeString(this.qrExpire);
        dest.writeString(this.qrTs);
        dest.writeString(this.query);
        dest.writeString(this.refCategory);
        dest.writeString(this.refId);
        dest.writeString(this.refUrl);
        dest.writeString(this.seqNo);
        dest.writeString(this.purpose);
        dest.writeString(this.validityEndDate);
        dest.writeString(this.validityStartDate);
        dest.writeString(this.channelCode);
    }

    /* JADX INFO: renamed from: wtGiK9b, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getMpin() {
        return this.mpin;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getFrequencyType() {
        return this.frequencyType;
    }
}
