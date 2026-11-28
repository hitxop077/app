package net.one97.paytm.upi.transaction.common.models.payment.collectpayment;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw;
import net.one97.paytm.pluginupi.common.model.transaction.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import p176fn.XDu.zkhTrzmEWKTQ;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001QB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0005R$\u0010)\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010(R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00105\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010%\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u0010(R$\u00109\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010%\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u0010(R$\u0010?\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0015\"\u0004\b=\u0010>R$\u0010C\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010;\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010>R\u0018\u0010E\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010%R\u0018\u0010G\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010;R$\u0010K\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010%\u001a\u0004\bI\u0010\u0013\"\u0004\bJ\u0010(R$\u0010O\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010%\u001a\u0004\bM\u0010\u0013\"\u0004\bN\u0010(¨\u0006R"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/collectpayment/CollectPaymentModelClass;", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "Landroid/os/Parcel;", "parcel", "<init>", "(Landroid/os/Parcel;)V", "()V", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "", "aB0u11", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)Ljava/lang/String;", "sgCXktTD", "", "isFromChat", "", "jwHWK", "(Z)V", "zgyCN88q", "()Ljava/lang/String;", "oG3PNj", "()Ljava/lang/Boolean;", "asrpyB", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)Lnet/one97/paytm/upi/transaction/common/models/payment/collectpayment/CollectPaymentModelClass;", "dest", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "c7YX1WU9", "Landroid/os/Parcel;", "getParcel", "()Landroid/os/Parcel;", "setParcel", "unpHX", "Ljava/lang/String;", "pIeOLUO0", "setExpireAfter", "(Ljava/lang/String;)V", "expireAfter", "Lnet/one97/paytm/pluginupi/common/model/transaction/ZKBAd;", "jac3rpKK", "Lnet/one97/paytm/pluginupi/common/model/transaction/ZKBAd;", "cNOKsX", "()Lnet/one97/paytm/pluginupi/common/model/transaction/ZKBAd;", "setExtraInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/ZKBAd;)V", "extraInfo", "egwiL", "k1RnCK1W", "setDate", "date", "hPPIn", "pv6OM", "setTxnLogId", "txnLogId", "tEbMphw", "Ljava/lang/Boolean;", "gGesuy64", "pfHToxF", "(Ljava/lang/Boolean;)V", "isVerifiedMerchant", "vzUOf", "rE2D9ww", "setFromChatHelper", "isFromChatHelper", "tsE7SX", HicDZW.KEY_ACC_REF_ID, "rNBr2J6", "isMandateAFA", "gWHlGdCk", "u4hrVG5i", "r5PETn", "source", "mmRtg", "ax4dV", "setCollectInitiationTimeStamp", "collectInitiationTimeStamp", "iAc5tE", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollectPaymentModelClass extends PaymentBaseClass {

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Parcel parcel;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String date;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public String txnLogId;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public ZKBAd extraInfo;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public String collectInitiationTimeStamp;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public Boolean isMandateAFA;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public Boolean isVerifiedMerchant;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String accRefId;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public String expireAfter;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public Boolean isFromChatHelper;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<CollectPaymentModelClass> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final CollectPaymentModelClass[] newArray(int i10) {
            return new CollectPaymentModelClass[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final CollectPaymentModelClass createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return CollectPaymentModelClass.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(CollectPaymentModelClass collectPaymentModelClass, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(collectPaymentModelClass, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            collectPaymentModelClass.yRhi0ouT(parcel, i10);
            parcel.writeString(collectPaymentModelClass.getExpireAfter());
            parcel.writeString(collectPaymentModelClass.getDate());
            parcel.writeSerializable(collectPaymentModelClass.getExtraInfo());
            parcel.writeString(collectPaymentModelClass.getTxnLogId());
            parcel.writeValue(collectPaymentModelClass.getIsVerifiedMerchant());
            parcel.writeValue(collectPaymentModelClass.getIsFromChatHelper());
            parcel.writeString(collectPaymentModelClass.getSource());
            parcel.writeString(collectPaymentModelClass.accRefId);
            parcel.writeValue(collectPaymentModelClass.isMandateAFA);
            parcel.writeString(collectPaymentModelClass.getCollectInitiationTimeStamp());
        }

        public CollectPaymentModelClass eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CollectPaymentModelClass(parcel);
        }

        public Companion() {
        }
    }

    public CollectPaymentModelClass(Parcel parcel) {
        super(parcel);
        this.parcel = parcel;
        Boolean bool = Boolean.FALSE;
        this.isFromChatHelper = bool;
        this.isMandateAFA = bool;
        this.expireAfter = parcel != null ? parcel.readString() : null;
        Parcel parcel2 = this.parcel;
        this.date = parcel2 != null ? parcel2.readString() : null;
        Parcel parcel3 = this.parcel;
        this.extraInfo = (ZKBAd) (parcel3 != null ? parcel3.readSerializable() : null);
        Parcel parcel4 = this.parcel;
        this.txnLogId = parcel4 != null ? parcel4.readString() : null;
        Parcel parcel5 = this.parcel;
        Class cls = Boolean.TYPE;
        Object value = parcel5 != null ? parcel5.readValue(cls.getClassLoader()) : null;
        this.isVerifiedMerchant = value instanceof Boolean ? (Boolean) value : null;
        Parcel parcel6 = this.parcel;
        Object value2 = parcel6 != null ? parcel6.readValue(cls.getClassLoader()) : null;
        this.isFromChatHelper = value2 instanceof Boolean ? (Boolean) value2 : null;
        Parcel parcel7 = this.parcel;
        this.source = parcel7 != null ? parcel7.readString() : null;
        Parcel parcel8 = this.parcel;
        this.accRefId = parcel8 != null ? parcel8.readString() : null;
        Parcel parcel9 = this.parcel;
        Object value3 = parcel9 != null ? parcel9.readValue(cls.getClassLoader()) : null;
        this.isMandateAFA = value3 instanceof Boolean ? (Boolean) value3 : null;
        Parcel parcel10 = this.parcel;
        this.collectInitiationTimeStamp = parcel10 != null ? parcel10.readString() : null;
    }

    public final CollectPaymentModelClass asrpyB(QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        this.expireAfter = upiPendingRequestModel.getExpireAfter();
        this.extraInfo = upiPendingRequestModel.getExtraInfo();
        this.date = upiPendingRequestModel.getDate();
        this.txnLogId = sgCXktTD(upiPendingRequestModel);
        this.isVerifiedMerchant = Boolean.valueOf(upiPendingRequestModel.isVerifiedMerchant());
        UjGBKKw mandateDetails = upiPendingRequestModel.getMandateDetails();
        this.accRefId = mandateDetails != null ? mandateDetails.getAccRefId() : null;
        this.isMandateAFA = Boolean.valueOf(upiPendingRequestModel.getMandateDetails() != null);
        this.collectInitiationTimeStamp = upiPendingRequestModel.getCollectInitiationTimeStamp();
        yiLiUsMh(new InstrumentData(upiPendingRequestModel.getPayerVa(), upiPendingRequestModel.getPayeeVa(), null, null, null, null, 0, null, null, null, null, null, null, null, null, 32752, null));
        oqgjooY(new ReceiverData(upiPendingRequestModel.getPayeeName(), null, upiPendingRequestModel.getLogoUrl(), upiPendingRequestModel.getPayeeName(), null, Gyx10a.eszJ2B0a.mK94T(upiPendingRequestModel.getPayeeName()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108816, null));
        String strAB0u11 = aB0u11(upiPendingRequestModel);
        String amount = upiPendingRequestModel.getAmount();
        Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
        bzHsCEa(new PaymentData(strAB0u11, Double.valueOf(Double.parseDouble(amount)), upiPendingRequestModel.getAmount(), upiPendingRequestModel.getNote(), upiPendingRequestModel.getMcc(), null, upiPendingRequestModel.getPurpose(), null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217632, null));
        String note = upiPendingRequestModel.getNote();
        if (note != null && !StringsKt.isBlank(note)) {
            if (getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String() == null) {
                rrOpSI(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
            }
            ExtraDataPlugin extraData = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraData != null) {
                extraData.setCommentEditable(false);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: ax4dV, reason: from getter */
    public final String getCollectInitiationTimeStamp() {
        return this.collectInitiationTimeStamp;
    }

    /* JADX INFO: renamed from: cNOKsX, reason: from getter */
    public final ZKBAd getExtraInfo() {
        return this.extraInfo;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: gGesuy64, reason: from getter */
    public final Boolean getIsVerifiedMerchant() {
        return this.isVerifiedMerchant;
    }

    public final void jwHWK(boolean isFromChat) {
        this.isFromChatHelper = Boolean.valueOf(isFromChat);
    }

    /* JADX INFO: renamed from: k1RnCK1W, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: oG3PNj, reason: from getter */
    public final Boolean getIsMandateAFA() {
        return this.isMandateAFA;
    }

    /* JADX INFO: renamed from: pIeOLUO0, reason: from getter */
    public final String getExpireAfter() {
        return this.expireAfter;
    }

    public final void pfHToxF(Boolean bool) {
        this.isVerifiedMerchant = bool;
    }

    /* JADX INFO: renamed from: pv6OM, reason: from getter */
    public final String getTxnLogId() {
        return this.txnLogId;
    }

    public final void r5PETn(String str) {
        this.source = str;
    }

    /* JADX INFO: renamed from: rE2D9ww, reason: from getter */
    public final Boolean getIsFromChatHelper() {
        return this.isFromChatHelper;
    }

    public final String sgCXktTD(QChIE25g upiPendingRequestModel) {
        String upiTranlogId = upiPendingRequestModel.getUpiTranlogId();
        if (upiTranlogId == null || StringsKt.isBlank(upiTranlogId)) {
            String txnId = upiPendingRequestModel.getTxnId();
            Intrinsics.checkNotNullExpressionValue(txnId, "getTxnId(...)");
            return txnId;
        }
        String upiTranlogId2 = upiPendingRequestModel.getUpiTranlogId();
        Intrinsics.checkNotNullExpressionValue(upiTranlogId2, "getUpiTranlogId(...)");
        return upiTranlogId2;
    }

    /* JADX INFO: renamed from: u4hrVG5i, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    /* JADX INFO: renamed from: zgyCN88q, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String aB0u11(QChIE25g upiPendingRequestModel) {
        String seqNo = upiPendingRequestModel.getSeqNo();
        if (seqNo != null && !StringsKt.isBlank(seqNo)) {
            String seqNo2 = upiPendingRequestModel.getSeqNo();
            Intrinsics.checkNotNullExpressionValue(seqNo2, "getSeqNo(...)");
            return seqNo2;
        }
        String txnId = upiPendingRequestModel.getTxnId();
        Intrinsics.checkNotNullExpressionValue(txnId, zkhTrzmEWKTQ.ZJLcWoZhNXw);
        return txnId;
    }

    public CollectPaymentModelClass() {
        this(null);
    }
}
