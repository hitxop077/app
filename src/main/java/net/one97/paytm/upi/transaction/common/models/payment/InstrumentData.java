package net.one97.paytm.upi.transaction.common.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bM\b\u0087\b\u0018\u0000 u2\u00020\u0001:\u0001vB÷\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010\u00120\b\u0002\u0010\u0016\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001`\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019B\u0013\b\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0018\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\"\u0010 J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b'\u0010$J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&\"\u0004\b0\u00101R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u0010&\"\u0004\b4\u00101R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010.\u001a\u0004\b6\u0010&\"\u0004\b7\u00101R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u0010&\"\u0004\b:\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010.\u001a\u0004\b<\u0010&\"\u0004\b=\u00101R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010$\"\u0004\bG\u0010HR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010.\u001a\u0004\bJ\u0010&\"\u0004\bK\u00101R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010.\u001a\u0004\bM\u0010&\"\u0004\bN\u00101R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010.\u001a\u0004\bP\u0010&\"\u0004\bQ\u00101R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010?\u001a\u0004\bS\u0010A\"\u0004\bT\u0010CR0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR0\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010ZRJ\u0010\u0016\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001`\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010.\u001a\u0004\be\u0010&\"\u0004\bf\u00101R\"\u0010m\u001a\u00020*8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010o\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010h\u001a\u0004\bo\u0010j\"\u0004\bp\u0010lR$\u0010t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010.\u001a\u0004\br\u0010&\"\u0004\bs\u00101¨\u0006w"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/InstrumentData;", "Landroid/os/Parcelable;", "", "senderVPA", "receiverVPA", "receiverIfsc", "receiverAccountNumber", "receiverBankName", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;", "selectedSenderInstrument", "", "index", "receiverAccountRefId", "receiverCustId", "senderCustId", "selectedReceiverInstrument", "", "sourceInstruments", "destinationInstruments", "Ljava/util/HashMap;", "Lnet/one97/paytm/pluginupi/common/model/transaction/ErrorCodeInfo;", "Lkotlin/collections/HashMap;", "errCodeInfo", "receiverMid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;Ljava/util/Map;Ljava/util/Map;Ljava/util/HashMap;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "f4bPf", "(Landroid/os/Parcel;I)V", "dest", "writeToParcel", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "jAM6dcNA", "ceTXybVl", "(Ljava/lang/String;)V", "vo5p9AUA", "yxejkub", "gA0EO", "gmzPK", "q1ORKN", "nyeBEo", "zYD7SXW6", "oZ7qYn", "c1pvtY", "xINpNt2d", "zPJpxWz", "mK94T", "fdmP9GD", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;", "rJCQt16", "()Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;", "z3luKc", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;)V", "vskcqLTQ", "I", "getIndex", "setIndex", "(I)V", "pz7TsV", "rjljd6i", "eImdmIyv", "dNE3s", "qLLw0g", "eTQUrp", "i2VlO", "getSenderCustId", "egsKh", "zigsCJW", "mTWLV", "fk0tr", "ca3iT", "Ljava/util/Map;", "rtsRj", "()Ljava/util/Map;", "d3penA", "(Ljava/util/Map;)V", "bBHqyf", "osx7Pl0E", "n84TFkA9", "xnFvJEz", "Ljava/util/HashMap;", "dUI84", "()Ljava/util/HashMap;", "bsO5Vo", "(Ljava/util/HashMap;)V", "cOkM2", "uTIfLNK0", "wtGiK9b", "sRtu3PUY", "Z", "oyaOvpOs", "()Z", "jdF33N", "(Z)V", "isReceiverPaytmMerchant", "ytgMq", "isQrOrDeeplinkOfPaytmMerchant", "sMxPLer", "lw3QOa", "uYRSwDm", "setReceiverPayeeAddress", "receiverPayeeAddress", "qLTwSRg", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentData implements Parcelable {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public Map destinationInstruments;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public String receiverMid;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public Map sourceInstruments;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String receiverCustId;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public PaymentInstrumentItem selectedSenderInstrument;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String receiverIfsc;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public String senderCustId;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String receiverPayeeAddress;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String senderVPA;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public String receiverAccountRefId;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean isReceiverPaytmMerchant;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String receiverVPA;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public int index;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String receiverBankName;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public HashMap errCodeInfo;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isQrOrDeeplinkOfPaytmMerchant;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String receiverAccountNumber;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public PaymentInstrumentItem selectedReceiverInstrument;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<InstrumentData> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final InstrumentData[] newArray(int i10) {
            return new InstrumentData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final InstrumentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return InstrumentData.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.InstrumentData$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(InstrumentData instrumentData, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(instrumentData, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            instrumentData.f4bPf(parcel, i10);
        }

        public InstrumentData eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InstrumentData(parcel);
        }

        public Companion() {
        }
    }

    public InstrumentData(String str, String str2, String str3, String str4, String str5, PaymentInstrumentItem paymentInstrumentItem, int i10, String str6, String str7, String str8, PaymentInstrumentItem paymentInstrumentItem2, Map map, Map map2, HashMap map3, String str9) {
        this.senderVPA = str;
        this.receiverVPA = str2;
        this.receiverIfsc = str3;
        this.receiverAccountNumber = str4;
        this.receiverBankName = str5;
        this.selectedSenderInstrument = paymentInstrumentItem;
        this.index = i10;
        this.receiverAccountRefId = str6;
        this.receiverCustId = str7;
        this.senderCustId = str8;
        this.selectedReceiverInstrument = paymentInstrumentItem2;
        this.sourceInstruments = map;
        this.destinationInstruments = map2;
        this.errCodeInfo = map3;
        this.receiverMid = str9;
        this.isQrOrDeeplinkOfPaytmMerchant = true;
    }

    public static final Unit eLbhX59K(InstrumentData instrumentData, List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Map map = instrumentData.destinationInstruments;
        if (map != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem");
        }
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(InstrumentData instrumentData, List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Map map = instrumentData.sourceInstruments;
        if (map != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem");
        }
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(HashMap map) {
        this.errCodeInfo = map;
    }

    public final void c1pvtY(String str) {
        this.receiverAccountNumber = str;
    }

    public final void ceTXybVl(String str) {
        this.senderVPA = str;
    }

    public final void d3penA(Map map) {
        this.sourceInstruments = map;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final HashMap getErrCodeInfo() {
        return this.errCodeInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void eImdmIyv(String str) {
        this.receiverAccountRefId = str;
    }

    public final void eTQUrp(String str) {
        this.receiverCustId = str;
    }

    public final void egsKh(String str) {
        this.senderCustId = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentData)) {
            return false;
        }
        InstrumentData instrumentData = (InstrumentData) other;
        return Intrinsics.areEqual(this.senderVPA, instrumentData.senderVPA) && Intrinsics.areEqual(this.receiverVPA, instrumentData.receiverVPA) && Intrinsics.areEqual(this.receiverIfsc, instrumentData.receiverIfsc) && Intrinsics.areEqual(this.receiverAccountNumber, instrumentData.receiverAccountNumber) && Intrinsics.areEqual(this.receiverBankName, instrumentData.receiverBankName) && Intrinsics.areEqual(this.selectedSenderInstrument, instrumentData.selectedSenderInstrument) && this.index == instrumentData.index && Intrinsics.areEqual(this.receiverAccountRefId, instrumentData.receiverAccountRefId) && Intrinsics.areEqual(this.receiverCustId, instrumentData.receiverCustId) && Intrinsics.areEqual(this.senderCustId, instrumentData.senderCustId) && Intrinsics.areEqual(this.selectedReceiverInstrument, instrumentData.selectedReceiverInstrument) && Intrinsics.areEqual(this.sourceInstruments, instrumentData.sourceInstruments) && Intrinsics.areEqual(this.destinationInstruments, instrumentData.destinationInstruments) && Intrinsics.areEqual(this.errCodeInfo, instrumentData.errCodeInfo) && Intrinsics.areEqual(this.receiverMid, instrumentData.receiverMid);
    }

    public final void f4bPf(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.senderVPA);
        parcel.writeString(this.receiverVPA);
        parcel.writeString(this.receiverIfsc);
        parcel.writeString(this.receiverAccountNumber);
        parcel.writeString(this.receiverBankName);
        parcel.writeString(this.receiverCustId);
        parcel.writeString(this.senderCustId);
        parcel.writeParcelable(this.selectedSenderInstrument, flags);
        parcel.writeInt(this.index);
        parcel.writeString(this.receiverAccountRefId);
        parcel.writeParcelable(this.selectedReceiverInstrument, flags);
        Map map = this.destinationInstruments;
        parcel.writeInt(map != null ? map.size() : 0);
        Map map2 = this.destinationInstruments;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeParcelable((Parcelable) entry.getValue(), flags);
            }
        }
        Map map3 = this.sourceInstruments;
        parcel.writeInt(map3 != null ? map3.size() : 0);
        Map map4 = this.sourceInstruments;
        if (map4 != null) {
            for (Map.Entry entry2 : map4.entrySet()) {
                parcel.writeString((String) entry2.getKey());
                parcel.writeParcelable((Parcelable) entry2.getValue(), flags);
            }
        }
        parcel.writeString(this.receiverMid);
        parcel.writeValue(Boolean.valueOf(oyaOvpOs()));
        parcel.writeValue(Boolean.valueOf(this.isQrOrDeeplinkOfPaytmMerchant));
        parcel.writeString(this.receiverPayeeAddress);
    }

    public final void fk0tr(PaymentInstrumentItem paymentInstrumentItem) {
        this.selectedReceiverInstrument = paymentInstrumentItem;
    }

    public final void gA0EO(String str) {
        this.receiverVPA = str;
    }

    public int hashCode() {
        String str = this.senderVPA;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.receiverVPA;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.receiverIfsc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.receiverAccountNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.receiverBankName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PaymentInstrumentItem paymentInstrumentItem = this.selectedSenderInstrument;
        int iHashCode6 = (((iHashCode5 + (paymentInstrumentItem == null ? 0 : paymentInstrumentItem.hashCode())) * 31) + Integer.hashCode(this.index)) * 31;
        String str6 = this.receiverAccountRefId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.receiverCustId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.senderCustId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PaymentInstrumentItem paymentInstrumentItem2 = this.selectedReceiverInstrument;
        int iHashCode10 = (iHashCode9 + (paymentInstrumentItem2 == null ? 0 : paymentInstrumentItem2.hashCode())) * 31;
        Map map = this.sourceInstruments;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.destinationInstruments;
        int iHashCode12 = (iHashCode11 + (map2 == null ? 0 : map2.hashCode())) * 31;
        HashMap map3 = this.errCodeInfo;
        int iHashCode13 = (iHashCode12 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str9 = this.receiverMid;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getSenderVPA() {
        return this.senderVPA;
    }

    public final void jdF33N(boolean z10) {
        this.isReceiverPaytmMerchant = z10;
    }

    public final void mK94T(String str) {
        this.receiverBankName = str;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final PaymentInstrumentItem getSelectedReceiverInstrument() {
        return this.selectedReceiverInstrument;
    }

    public final void n84TFkA9(Map map) {
        this.destinationInstruments = map;
    }

    public final void nyeBEo(String str) {
        this.receiverIfsc = str;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getReceiverAccountNumber() {
        return this.receiverAccountNumber;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Map getDestinationInstruments() {
        return this.destinationInstruments;
    }

    public final boolean oyaOvpOs() {
        String str;
        return (this.isReceiverPaytmMerchant || !((str = this.receiverMid) == null || StringsKt.isBlank(str))) && this.isQrOrDeeplinkOfPaytmMerchant;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getReceiverIfsc() {
        return this.receiverIfsc;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getReceiverCustId() {
        return this.receiverCustId;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final PaymentInstrumentItem getSelectedSenderInstrument() {
        return this.selectedSenderInstrument;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getReceiverAccountRefId() {
        return this.receiverAccountRefId;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final Map getSourceInstruments() {
        return this.sourceInstruments;
    }

    public final void sMxPLer(boolean z10) {
        this.isQrOrDeeplinkOfPaytmMerchant = z10;
    }

    public String toString() {
        return "InstrumentData(senderVPA=" + this.senderVPA + ", receiverVPA=" + this.receiverVPA + ", receiverIfsc=" + this.receiverIfsc + ", receiverAccountNumber=" + this.receiverAccountNumber + ", receiverBankName=" + this.receiverBankName + ", selectedSenderInstrument=" + this.selectedSenderInstrument + ", index=" + this.index + ", receiverAccountRefId=" + this.receiverAccountRefId + ", receiverCustId=" + this.receiverCustId + ", senderCustId=" + this.senderCustId + ", selectedReceiverInstrument=" + this.selectedReceiverInstrument + ", sourceInstruments=" + this.sourceInstruments + ", destinationInstruments=" + this.destinationInstruments + ", errCodeInfo=" + this.errCodeInfo + ", receiverMid=" + this.receiverMid + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getReceiverMid() {
        return this.receiverMid;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getReceiverPayeeAddress() {
        return this.receiverPayeeAddress;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    public final void wtGiK9b(String str) {
        this.receiverMid = str;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getReceiverVPA() {
        return this.receiverVPA;
    }

    public final void z3luKc(PaymentInstrumentItem paymentInstrumentItem) {
        this.selectedSenderInstrument = paymentInstrumentItem;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getReceiverBankName() {
        return this.receiverBankName;
    }

    public /* synthetic */ InstrumentData(String str, String str2, String str3, String str4, String str5, PaymentInstrumentItem paymentInstrumentItem, int i10, String str6, String str7, String str8, PaymentInstrumentItem paymentInstrumentItem2, Map map, Map map2, HashMap map3, String str9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : paymentInstrumentItem, (i11 & 64) != 0 ? -1 : i10, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : paymentInstrumentItem2, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : map, (i11 & 4096) != 0 ? null : map2, (i11 & 8192) != 0 ? null : map3, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9);
    }

    public InstrumentData(Parcel parcel) {
        this(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, 32767, null);
        this.senderVPA = parcel != null ? parcel.readString() : null;
        this.receiverVPA = parcel != null ? parcel.readString() : null;
        this.receiverIfsc = parcel != null ? parcel.readString() : null;
        this.receiverAccountNumber = parcel != null ? parcel.readString() : null;
        this.receiverBankName = parcel != null ? parcel.readString() : null;
        this.receiverCustId = parcel != null ? parcel.readString() : null;
        this.senderCustId = parcel != null ? parcel.readString() : null;
        this.selectedSenderInstrument = parcel != null ? (PaymentInstrumentItem) parcel.readParcelable(PaymentInstrumentItem.class.getClassLoader()) : null;
        this.index = parcel != null ? parcel.readInt() : -1;
        this.receiverAccountRefId = parcel != null ? parcel.readString() : null;
        this.selectedReceiverInstrument = parcel != null ? (PaymentInstrumentItem) parcel.readParcelable(PaymentInstrumentItem.class.getClassLoader()) : null;
        int i10 = parcel != null ? parcel.readInt() : 0;
        this.destinationInstruments = new LinkedHashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            UpiUtilsKT.eszJ2B0a.aB0u11(new Object[]{parcel != null ? parcel.readString() : null, parcel != null ? (PaymentInstrumentItem) parcel.readParcelable(PaymentInstrumentItem.class.getClassLoader()) : null}, new Function1() { // from class: yo.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InstrumentData.eLbhX59K(this.njNibPNp, (List) obj);
                }
            });
        }
        int i12 = parcel != null ? parcel.readInt() : 0;
        this.sourceInstruments = new LinkedHashMap();
        for (int i13 = 0; i13 < i12; i13++) {
            UpiUtilsKT.eszJ2B0a.aB0u11(new Object[]{parcel != null ? parcel.readString() : null, parcel != null ? (PaymentInstrumentItem) parcel.readParcelable(PaymentInstrumentItem.class.getClassLoader()) : null}, new Function1() { // from class: yo.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InstrumentData.zDWsfFRp(this.njNibPNp, (List) obj);
                }
            });
        }
        this.receiverMid = parcel != null ? parcel.readString() : null;
        Class cls = Boolean.TYPE;
        Object value = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        this.isReceiverPaytmMerchant = bool != null ? bool.booleanValue() : false;
        Object value2 = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        Boolean bool2 = value2 instanceof Boolean ? (Boolean) value2 : null;
        this.isQrOrDeeplinkOfPaytmMerchant = bool2 != null ? bool2.booleanValue() : true;
        this.receiverPayeeAddress = parcel != null ? parcel.readString() : null;
    }
}
