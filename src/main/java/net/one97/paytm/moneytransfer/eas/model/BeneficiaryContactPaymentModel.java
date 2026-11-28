package net.one97.paytm.moneytransfer.eas.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.PCError;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.SenderInfo;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 q2\u00020\u00012\u00020\u0002:\u0001rB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010#J5\u0010(\u001a\u00020\u00012\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020 H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\r¢\u0006\u0004\b,\u0010-J\u001d\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\r¢\u0006\u0004\b/\u0010-R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u0010\u0006R\u0016\u00107\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0016\u0010=\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0018\u0010@\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010?R\u0016\u0010G\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00106R\u0018\u0010I\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010?R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010?R\u0018\u0010L\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010?R\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR$\u0010S\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010X\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010R\u001a\u0004\bX\u0010T\"\u0004\bY\u0010VR$\u0010[\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010R\u001a\u0004\b[\u0010T\"\u0004\b\\\u0010VR$\u0010`\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010?\u001a\u0004\b^\u0010\u0018\"\u0004\b_\u0010\u0016R$\u0010h\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010l\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010?\u001a\u0004\bj\u0010\u0018\"\u0004\bk\u0010\u0016R\"\u0010n\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u00106\u001a\u0004\bn\u0010o\"\u0004\bp\u0010#¨\u0006s"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/BeneficiaryContactPaymentModel;", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "beneficiaryParcel", "<init>", "(Landroid/os/Parcel;)V", "()V", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "paymentCombResponse", "", "k1RnCK1W", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)V", "", "zgyCN88q", "()Ljava/lang/Integer;", "transferMode", "rE2D9ww", "(I)V", "", "cmId", "cNOKsX", "(Ljava/lang/String;)V", "pGHyP", "()Ljava/lang/String;", "LNf/AAnYcst;", "bankAccount", "imgURL", "iQPti", "(LNf/AAnYcst;Ljava/lang/String;)Lnet/one97/paytm/moneytransfer/eas/model/BeneficiaryContactPaymentModel;", "rCZ0V", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)Lnet/one97/paytm/moneytransfer/eas/model/BeneficiaryContactPaymentModel;", "", "editable", "aB0u11", "(Z)V", "pIeOLUO0", "Lkotlin/Pair;", "newSelectedCombination", "isCollectRequest", "f4bPf", "(Lkotlin/Pair;Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;Z)Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "parcel", "flags", "pfHToxF", "(Landroid/os/Parcel;I)V", "dest", "writeToParcel", "c7YX1WU9", "Landroid/os/Parcel;", "getBeneficiaryParcel", "()Landroid/os/Parcel;", "setBeneficiaryParcel", "unpHX", "Z", "isGalleryScan", "jac3rpKK", "isMidScan", "egwiL", "isAmountEditable", "hPPIn", "isCommentEditable", "tEbMphw", "Ljava/lang/String;", "displayName", "vzUOf", "Ljava/lang/Integer;", "p2pEASMode", "tsE7SX", "senderName", "rNBr2J6", "isSplitWiseFlow", "gWHlGdCk", "receiverCustId", "mmRtg", "iAc5tE", "mid", "Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "jjhZYMmG", "Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "pcError", "xDFeab8G", "Ljava/lang/Boolean;", "isFromPostTxn", "()Ljava/lang/Boolean;", "sgCXktTD", "(Ljava/lang/Boolean;)V", "kTQyJgB", "isScanFlowFromPostTxn", "gGesuy64", "qfNLGfG", "isCollectFlowFromPostTxn", "u4hrVG5i", "iKLSkMU1", "getSelectedPaymentModeIdentifier", "jwHWK", "selectedPaymentModeIdentifier", "Lnet/one97/paytm/pluginupi/common/utils/ZTkvew3$AAnYcst;", "pl7gz", "Lnet/one97/paytm/pluginupi/common/utils/ZTkvew3$AAnYcst;", "ax4dV", "()Lnet/one97/paytm/pluginupi/common/utils/ZTkvew3$AAnYcst;", "oG3PNj", "(Lnet/one97/paytm/pluginupi/common/utils/ZTkvew3$AAnYcst;)V", "postTxnFlowIdentifier", "dUMDR3", "asrpyB", "r5PETn", "txnErrorCode", "utI2b6", "isNewEASFlow", "()Z", "pv6OM", "qIFPdAS", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BeneficiaryContactPaymentModel extends PaymentBaseClass implements Parcelable {

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Parcel beneficiaryParcel;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public String txnErrorCode;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean isAmountEditable;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public String receiverCustId;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean isCommentEditable;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public String mid;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public String selectedPaymentModeIdentifier;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean isMidScan;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public PCError pcError;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public Boolean isScanFlowFromPostTxn;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public String cmId;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public ZTkvew3.AAnYcst postTxnFlowIdentifier;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public Boolean isCollectFlowFromPostTxn;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean isSplitWiseFlow;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String displayName;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String senderName;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean isGalleryScan;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public boolean isNewEASFlow;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public Integer p2pEASMode;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public Boolean isFromPostTxn;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<BeneficiaryContactPaymentModel> CREATOR = new AAnYcst();
    public static final int rIHX3 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final BeneficiaryContactPaymentModel[] newArray(int i10) {
            return new BeneficiaryContactPaymentModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final BeneficiaryContactPaymentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return BeneficiaryContactPaymentModel.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(BeneficiaryContactPaymentModel beneficiaryContactPaymentModel, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(beneficiaryContactPaymentModel, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            beneficiaryContactPaymentModel.pfHToxF(parcel, i10);
        }

        public BeneficiaryContactPaymentModel eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BeneficiaryContactPaymentModel(parcel);
        }

        public Companion() {
        }
    }

    public BeneficiaryContactPaymentModel(Parcel parcel) {
        super(parcel);
        this.beneficiaryParcel = parcel;
        this.isAmountEditable = true;
        this.isCommentEditable = true;
        Class cls = Boolean.TYPE;
        Object value = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        this.isGalleryScan = bool != null ? bool.booleanValue() : false;
        Parcel parcel2 = this.beneficiaryParcel;
        Object value2 = parcel2 != null ? parcel2.readValue(cls.getClassLoader()) : null;
        Boolean bool2 = value2 instanceof Boolean ? (Boolean) value2 : null;
        this.isMidScan = bool2 != null ? bool2.booleanValue() : false;
        Parcel parcel3 = this.beneficiaryParcel;
        Object value3 = parcel3 != null ? parcel3.readValue(cls.getClassLoader()) : null;
        Boolean bool3 = value3 instanceof Boolean ? (Boolean) value3 : null;
        this.isAmountEditable = bool3 != null ? bool3.booleanValue() : true;
        Parcel parcel4 = this.beneficiaryParcel;
        Object value4 = parcel4 != null ? parcel4.readValue(cls.getClassLoader()) : null;
        Boolean bool4 = value4 instanceof Boolean ? (Boolean) value4 : null;
        this.isCommentEditable = bool4 != null ? bool4.booleanValue() : true;
        Parcel parcel5 = this.beneficiaryParcel;
        this.displayName = parcel5 != null ? parcel5.readString() : null;
        Parcel parcel6 = this.beneficiaryParcel;
        this.p2pEASMode = parcel6 != null ? Integer.valueOf(parcel6.readInt()) : null;
        Parcel parcel7 = this.beneficiaryParcel;
        this.senderName = parcel7 != null ? parcel7.readString() : null;
        Parcel parcel8 = this.beneficiaryParcel;
        Object value5 = parcel8 != null ? parcel8.readValue(cls.getClassLoader()) : null;
        Boolean bool5 = value5 instanceof Boolean ? (Boolean) value5 : null;
        this.isSplitWiseFlow = bool5 != null ? bool5.booleanValue() : false;
        Parcel parcel9 = this.beneficiaryParcel;
        this.receiverCustId = parcel9 != null ? parcel9.readString() : null;
        Parcel parcel10 = this.beneficiaryParcel;
        Object value6 = parcel10 != null ? parcel10.readValue(cls.getClassLoader()) : null;
        Boolean bool6 = value6 instanceof Boolean ? (Boolean) value6 : null;
        this.isFromPostTxn = bool6 == null ? Boolean.FALSE : bool6;
        Parcel parcel11 = this.beneficiaryParcel;
        Object value7 = parcel11 != null ? parcel11.readValue(cls.getClassLoader()) : null;
        Boolean bool7 = value7 instanceof Boolean ? (Boolean) value7 : null;
        this.isScanFlowFromPostTxn = bool7 == null ? Boolean.FALSE : bool7;
        Parcel parcel12 = this.beneficiaryParcel;
        Object value8 = parcel12 != null ? parcel12.readValue(cls.getClassLoader()) : null;
        Boolean bool8 = value8 instanceof Boolean ? (Boolean) value8 : null;
        this.isCollectFlowFromPostTxn = bool8 == null ? Boolean.FALSE : bool8;
        Parcel parcel13 = this.beneficiaryParcel;
        this.selectedPaymentModeIdentifier = parcel13 != null ? parcel13.readString() : null;
        Parcel parcel14 = this.beneficiaryParcel;
        Object value9 = parcel14 != null ? parcel14.readValue(PCError.class.getClassLoader()) : null;
        this.pcError = value9 instanceof PCError ? (PCError) value9 : null;
        Parcel parcel15 = this.beneficiaryParcel;
        this.cmId = parcel15 != null ? parcel15.readString() : null;
        Parcel parcel16 = this.beneficiaryParcel;
        this.txnErrorCode = parcel16 != null ? parcel16.readString() : null;
        Parcel parcel17 = this.beneficiaryParcel;
        this.mid = parcel17 != null ? parcel17.readString() : null;
        Parcel parcel18 = this.beneficiaryParcel;
        Object value10 = parcel18 != null ? parcel18.readValue(cls.getClassLoader()) : null;
        Boolean bool9 = value10 instanceof Boolean ? (Boolean) value10 : null;
        this.isNewEASFlow = bool9 != null ? bool9.booleanValue() : false;
    }

    public final void aB0u11(boolean editable) {
        this.isCommentEditable = editable;
        if (getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String() == null) {
            rrOpSI(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
        }
        ExtraDataPlugin extraDataPlugin = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPlugin != null) {
            extraDataPlugin.setCommentEditable(editable);
        }
    }

    /* JADX INFO: renamed from: asrpyB, reason: from getter */
    public final String getTxnErrorCode() {
        return this.txnErrorCode;
    }

    /* JADX INFO: renamed from: ax4dV, reason: from getter */
    public final ZTkvew3.AAnYcst getPostTxnFlowIdentifier() {
        return this.postTxnFlowIdentifier;
    }

    public final void cNOKsX(String cmId) {
        this.cmId = cmId;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass
    public PaymentBaseClass f4bPf(Pair newSelectedCombination, PaymentCombinationAPIResponse paymentCombResponse, boolean isCollectRequest) {
        Intrinsics.checkNotNullParameter(paymentCombResponse, "paymentCombResponse");
        if (getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String() == null) {
            rrOpSI(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
        }
        ExtraDataPlugin extraData = paymentCombResponse.getExtraData();
        if (extraData != null) {
            ExtraDataPlugin extraDataPlugin = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin != null) {
                extraDataPlugin.setGalleryScan(extraData.isGalleryScan());
            }
            ExtraDataPlugin extraDataPlugin2 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin2 != null) {
                extraDataPlugin2.setMidScan(extraData.isMidScan());
            }
            ExtraDataPlugin extraDataPlugin3 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin3 != null) {
                extraDataPlugin3.setAmountEditable(extraData.isAmountEditable());
            }
            ExtraDataPlugin extraDataPlugin4 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin4 != null) {
                extraDataPlugin4.setCommentEditable(extraData.isCommentEditable());
            }
            ExtraDataPlugin extraDataPlugin5 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin5 != null) {
                extraDataPlugin5.setDisplayName(extraData.getDisplayName());
            }
            ExtraDataPlugin extraDataPlugin6 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin6 != null) {
                extraDataPlugin6.setMobileNo(extraData.getMobileNo());
            }
            ExtraDataPlugin extraDataPlugin7 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin7 != null) {
                extraDataPlugin7.setVpa(extraData.getVpa());
            }
            this.p2pEASMode = extraData.getP2pEnterAmountScreenSource();
            SenderInfo senderInfo = paymentCombResponse.getSenderInfo();
            this.senderName = senderInfo != null ? senderInfo.getName() : null;
            ExtraDataPlugin extraDataPlugin8 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin8 != null) {
                extraDataPlugin8.setRefId(extraData.getRefId());
            }
            ExtraDataPlugin extraDataPlugin9 = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin9 != null) {
                extraDataPlugin9.setVpaEntered(Boolean.valueOf(Intrinsics.areEqual(extraData.isVpaEntered(), Boolean.TRUE)));
            }
        }
        super.f4bPf(newSelectedCombination, paymentCombResponse, isCollectRequest);
        return this;
    }

    public final void gGesuy64(Boolean bool) {
        this.isScanFlowFromPostTxn = bool;
    }

    public final BeneficiaryContactPaymentModel iQPti(Nf.AAnYcst bankAccount, String imgURL) {
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        dhljW(true);
        String vpa = bankAccount.getVpa();
        String accRefId = bankAccount.getAccRefId();
        String titleOfAccount = bankAccount.getTitleOfAccount();
        PaymentInstrumentItem paymentInstrumentItem = new PaymentInstrumentItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, 0, false, null, null, null, null, null, -1, 1048575, null);
        paymentInstrumentItem.setPaymentItemIdentifier("D1");
        paymentInstrumentItem.setBankLogoUrl(bankAccount.getBankLogoUrl());
        paymentInstrumentItem.setNameSubHeader(bankAccount.getTitleOfAccount());
        paymentInstrumentItem.setHeading(bankAccount.getTitleOfAccount());
        paymentInstrumentItem.setTitle(bankAccount.getTitleOfAccount());
        Unit unit = Unit.INSTANCE;
        yiLiUsMh(new InstrumentData(null, vpa, null, null, titleOfAccount, null, 0, accRefId, null, null, null, null, MapsKt.hashMapOf(new Pair("D1", paymentInstrumentItem)), null, null, 28525, null));
        String customerName = bankAccount.getCustomerName();
        String titleOfAccount2 = bankAccount.getTitleOfAccount();
        if (titleOfAccount2 == null) {
            titleOfAccount2 = "";
        }
        oqgjooY(new ReceiverData(customerName, titleOfAccount2, imgURL, null, null, ZTkvew3.egsKh(bankAccount.getCustomerName()), null, null, null, null, null, null, Boolean.TRUE, null, null, null, null, null, null, null, null, null, null, null, null, null, 67104728, null));
        bzHsCEa(new PaymentData(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null));
        return this;
    }

    public final void jwHWK(String str) {
        this.selectedPaymentModeIdentifier = str;
    }

    public final void k1RnCK1W(PaymentCombinationAPIResponse paymentCombResponse) {
        ExtraDataPlugin extraData = paymentCombResponse.getExtraData();
        pIeOLUO0(extraData != null ? extraData.isAmountEditable() : true);
        ExtraDataPlugin extraData2 = paymentCombResponse.getExtraData();
        aB0u11(extraData2 != null ? extraData2.isCommentEditable() : true);
    }

    public final void oG3PNj(ZTkvew3.AAnYcst aAnYcst) {
        this.postTxnFlowIdentifier = aAnYcst;
    }

    /* JADX INFO: renamed from: pGHyP, reason: from getter */
    public final String getCmId() {
        return this.cmId;
    }

    public final void pIeOLUO0(boolean editable) {
        this.isAmountEditable = editable;
        if (getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String() == null) {
            rrOpSI(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
        }
        ExtraDataPlugin extraDataPlugin = getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPlugin != null) {
            extraDataPlugin.setAmountEditable(editable);
        }
    }

    public final void pfHToxF(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        yRhi0ouT(parcel, flags);
        parcel.writeValue(Boolean.valueOf(this.isGalleryScan));
        parcel.writeValue(Boolean.valueOf(this.isMidScan));
        parcel.writeValue(Boolean.valueOf(this.isAmountEditable));
        parcel.writeValue(Boolean.valueOf(this.isCommentEditable));
        parcel.writeString(this.displayName);
        Integer num = this.p2pEASMode;
        parcel.writeInt(num != null ? num.intValue() : -1);
        parcel.writeString(this.senderName);
        parcel.writeValue(Boolean.valueOf(this.isSplitWiseFlow));
        parcel.writeString(this.receiverCustId);
        parcel.writeValue(this.isFromPostTxn);
        parcel.writeValue(this.isScanFlowFromPostTxn);
        parcel.writeValue(this.isCollectFlowFromPostTxn);
        parcel.writeString(this.selectedPaymentModeIdentifier);
        parcel.writeValue(this.pcError);
        parcel.writeString(this.cmId);
        parcel.writeString(this.txnErrorCode);
        parcel.writeString(this.mid);
        parcel.writeValue(Boolean.valueOf(this.isNewEASFlow));
    }

    public final void pv6OM(boolean z10) {
        this.isNewEASFlow = z10;
    }

    public final void r5PETn(String str) {
        this.txnErrorCode = str;
    }

    public final BeneficiaryContactPaymentModel rCZ0V(PaymentCombinationAPIResponse paymentCombResponse) {
        Intrinsics.checkNotNullParameter(paymentCombResponse, "paymentCombResponse");
        super.zDWsfFRp(paymentCombResponse, false);
        k1RnCK1W(paymentCombResponse);
        return this;
    }

    public final void rE2D9ww(int transferMode) {
        this.p2pEASMode = Integer.valueOf(transferMode);
    }

    public final void sgCXktTD(Boolean bool) {
        this.isFromPostTxn = bool;
    }

    public final void u4hrVG5i(Boolean bool) {
        this.isCollectFlowFromPostTxn = bool;
    }

    @Override // net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    /* JADX INFO: renamed from: zgyCN88q, reason: from getter */
    public final Integer getP2pEASMode() {
        return this.p2pEASMode;
    }

    public BeneficiaryContactPaymentModel() {
        this(null);
    }
}
