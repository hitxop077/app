package net.one97.paytm.upi.transaction.common.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b]\b\u0087\b\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008b\u0001B¿\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 B\u0013\b\u0016\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001f\u0010#J\u001d\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020%2\u0006\u0010(\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001d¢\u0006\u0004\b)\u0010'J\r\u0010*\u001a\u00020\u001d¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b.\u0010+J\u001a\u00101\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b1\u00102R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010-\"\u0004\b6\u00107R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00104\u001a\u0004\b9\u0010-\"\u0004\b:\u00107R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u0010-\"\u0004\b=\u00107R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b?\u0010-\"\u0004\b@\u00107R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00104\u001a\u0004\bB\u0010-\"\u0004\bC\u00107R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00104\u001a\u0004\bE\u0010-\"\u0004\bF\u00107R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00104\u001a\u0004\bH\u0010-\"\u0004\bI\u00107R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u00104\u001a\u0004\bK\u0010-\"\u0004\bL\u00107R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u00104\u001a\u0004\bN\u0010-\"\u0004\bO\u00107R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\b\r\u0010R\"\u0004\bS\u0010TR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u00104\u001a\u0004\bV\u0010-\"\u0004\bW\u00107R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u00104\u001a\u0004\bY\u0010-\"\u0004\bZ\u00107R$\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010R\"\u0004\b]\u0010TR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u00104\u001a\u0004\b_\u0010-\"\u0004\b`\u00107R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u00104\u001a\u0004\bb\u0010-\"\u0004\bc\u00107R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u00104\u001a\u0004\be\u0010-\"\u0004\bf\u00107R$\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010Q\u001a\u0004\b\u0014\u0010R\"\u0004\bh\u0010TR$\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010Q\u001a\u0004\b\u0015\u0010R\"\u0004\bj\u0010TR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u00104\u001a\u0004\bl\u0010-\"\u0004\bm\u00107R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u00104\u001a\u0004\bo\u0010-\"\u0004\bp\u00107R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u00104\u001a\u0004\br\u0010-\"\u0004\bs\u00107R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u00104\u001a\u0004\bu\u0010-\"\u0004\bv\u00107R$\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010Q\u001a\u0004\bx\u0010R\"\u0004\by\u0010TR$\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010Q\u001a\u0004\b{\u0010R\"\u0004\b|\u0010TR$\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010Q\u001a\u0004\b~\u0010R\"\u0004\b\u007f\u0010TR*\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R(\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u00104\u001a\u0005\b\u0087\u0001\u0010-\"\u0005\b\u0088\u0001\u00107¨\u0006\u008c\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/ReceiverData;", "Landroid/os/Parcelable;", "", "name", Constants.EVENTS_BANK_NAME, "imageURL", "userVerifiedName", "userVerifiedNameInfo", "userInitials", "phoneNumber", "nameSubHeader", "contactBookName", "", "isMobileNumberMasked", "type", "nickName", "isSelfTransfer", "userType", "receiverMaxLimit", "receiverLimitBreachMsg", "isUnverifiedPopup", "isInactive", "channelId", "subHeaderFromApi", "initialsBackgroundColor", "initialsTextColor", "isDataUpdatedByClientCache", "isDataUpdatedByValAdd", "verifiedTag", "", "userVerifiedIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "m7KrVcu", "(Landroid/os/Parcel;I)V", "dest", "writeToParcel", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "ivfTYNl", "wtGiK9b", "(Ljava/lang/String;)V", "vo5p9AUA", "aXYSYCVY", "rtsRj", "gmzPK", "zDWsfFRp", "eImdmIyv", "zYD7SXW6", "uYRSwDm", "aNB31q", "xINpNt2d", "getUserVerifiedNameInfo", "fIz14cTt", "fdmP9GD", "getUserInitials", "myMyVU", "vskcqLTQ", "dUI84", "gA0EO", "pz7TsV", "osx7Pl0E", "jdF33N", "dNE3s", "eLbhX59K", "n84TFkA9", "i2VlO", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "nyeBEo", "(Ljava/lang/Boolean;)V", "zigsCJW", "qLLw0g", "d3penA", "ca3iT", "getNickName", "setNickName", "bBHqyf", "jAM6dcNA", "egsKh", "xnFvJEz", "q1ORKN", "sgXstV", "cOkM2", "rjljd6i", "z3luKc", "sRtu3PUY", "oZ7qYn", "fk0tr", "ytgMq", "f4bPf", "lw3QOa", "setInactive", "qLTwSRg", "getChannelId", "oyaOvpOs", "kEFka3", "zPJpxWz", "ceTXybVl", "nhkrxQ", "getInitialsBackgroundColor", "mK94T", "gzG2nSGx", "getInitialsTextColor", "eTQUrp", "aunfN", "mTWLV", "bsO5Vo", "lxTJQA", "rJCQt16", "sMxPLer", "c7YX1WU9", "yxejkub", "sVizei", "unpHX", "Ljava/lang/Integer;", "uTIfLNK0", "()Ljava/lang/Integer;", "ydGaB1bU", "(Ljava/lang/Integer;)V", "jac3rpKK", "getImageType", "c1pvtY", "imageType", "egwiL", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReceiverData implements Parcelable {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata and from toString */
    public Boolean isDataUpdatedByClientCache;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public Boolean isSelfTransfer;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata and from toString */
    public Boolean verifiedTag;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public String receiverMaxLimit;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public String nickName;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String contactBookName;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String userInitials;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String imageURL;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata and from toString */
    public String initialsTextColor;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public Boolean isMobileNumberMasked;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public String imageType;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata and from toString */
    public String subHeaderFromApi;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata and from toString */
    public Boolean isInactive;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata and from toString */
    public Boolean isDataUpdatedByValAdd;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata and from toString */
    public String initialsBackgroundColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public String nameSubHeader;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata and from toString */
    public String channelId;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public String receiverLimitBreachMsg;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata and from toString */
    public Integer userVerifiedIcon;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String bankName;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String phoneNumber;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String userVerifiedNameInfo;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public String userType;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public Boolean isUnverifiedPopup;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String userVerifiedName;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public String type;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ReceiverData> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ReceiverData[] newArray(int i10) {
            return new ReceiverData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ReceiverData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return ReceiverData.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.ReceiverData$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(ReceiverData receiverData, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(receiverData, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            receiverData.m7KrVcu(parcel, i10);
        }

        public ReceiverData eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ReceiverData(parcel);
        }

        public Companion() {
        }
    }

    public ReceiverData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
    }

    public final void aNB31q(String str) {
        this.userVerifiedName = str;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    public final void bsO5Vo(Boolean bool) {
        this.isDataUpdatedByClientCache = bool;
    }

    public final void c1pvtY(String str) {
        this.imageType = str;
    }

    public final void ceTXybVl(String str) {
        this.subHeaderFromApi = str;
    }

    public final void d3penA(String str) {
        this.type = str;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void eImdmIyv(String str) {
        this.imageURL = str;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getContactBookName() {
        return this.contactBookName;
    }

    public final void eTQUrp(String str) {
        this.initialsTextColor = str;
    }

    public final void egsKh(Boolean bool) {
        this.isSelfTransfer = bool;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiverData)) {
            return false;
        }
        ReceiverData receiverData = (ReceiverData) other;
        return Intrinsics.areEqual(this.name, receiverData.name) && Intrinsics.areEqual(this.bankName, receiverData.bankName) && Intrinsics.areEqual(this.imageURL, receiverData.imageURL) && Intrinsics.areEqual(this.userVerifiedName, receiverData.userVerifiedName) && Intrinsics.areEqual(this.userVerifiedNameInfo, receiverData.userVerifiedNameInfo) && Intrinsics.areEqual(this.userInitials, receiverData.userInitials) && Intrinsics.areEqual(this.phoneNumber, receiverData.phoneNumber) && Intrinsics.areEqual(this.nameSubHeader, receiverData.nameSubHeader) && Intrinsics.areEqual(this.contactBookName, receiverData.contactBookName) && Intrinsics.areEqual(this.isMobileNumberMasked, receiverData.isMobileNumberMasked) && Intrinsics.areEqual(this.type, receiverData.type) && Intrinsics.areEqual(this.nickName, receiverData.nickName) && Intrinsics.areEqual(this.isSelfTransfer, receiverData.isSelfTransfer) && Intrinsics.areEqual(this.userType, receiverData.userType) && Intrinsics.areEqual(this.receiverMaxLimit, receiverData.receiverMaxLimit) && Intrinsics.areEqual(this.receiverLimitBreachMsg, receiverData.receiverLimitBreachMsg) && Intrinsics.areEqual(this.isUnverifiedPopup, receiverData.isUnverifiedPopup) && Intrinsics.areEqual(this.isInactive, receiverData.isInactive) && Intrinsics.areEqual(this.channelId, receiverData.channelId) && Intrinsics.areEqual(this.subHeaderFromApi, receiverData.subHeaderFromApi) && Intrinsics.areEqual(this.initialsBackgroundColor, receiverData.initialsBackgroundColor) && Intrinsics.areEqual(this.initialsTextColor, receiverData.initialsTextColor) && Intrinsics.areEqual(this.isDataUpdatedByClientCache, receiverData.isDataUpdatedByClientCache) && Intrinsics.areEqual(this.isDataUpdatedByValAdd, receiverData.isDataUpdatedByValAdd) && Intrinsics.areEqual(this.verifiedTag, receiverData.verifiedTag) && Intrinsics.areEqual(this.userVerifiedIcon, receiverData.userVerifiedIcon);
    }

    public final void f4bPf(Boolean bool) {
        this.isUnverifiedPopup = bool;
    }

    public final void fIz14cTt(String str) {
        this.userVerifiedNameInfo = str;
    }

    public final void fk0tr(String str) {
        this.receiverLimitBreachMsg = str;
    }

    public final void gA0EO(String str) {
        this.phoneNumber = str;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bankName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageURL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userVerifiedName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.userVerifiedNameInfo;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.userInitials;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.phoneNumber;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.nameSubHeader;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.contactBookName;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.isMobileNumberMasked;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.type;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.nickName;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool2 = this.isSelfTransfer;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str12 = this.userType;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.receiverMaxLimit;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.receiverLimitBreachMsg;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool3 = this.isUnverifiedPopup;
        int iHashCode17 = (iHashCode16 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isInactive;
        int iHashCode18 = (iHashCode17 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str15 = this.channelId;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.subHeaderFromApi;
        int iHashCode20 = (iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.initialsBackgroundColor;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.initialsTextColor;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool5 = this.isDataUpdatedByClientCache;
        int iHashCode23 = (iHashCode22 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isDataUpdatedByValAdd;
        int iHashCode24 = (iHashCode23 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.verifiedTag;
        int iHashCode25 = (iHashCode24 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Integer num = this.userVerifiedIcon;
        return iHashCode25 + (num != null ? num.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final Boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void jdF33N(String str) {
        this.nameSubHeader = str;
    }

    public final void m7KrVcu(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.bankName);
        parcel.writeString(this.imageURL);
        parcel.writeString(this.userVerifiedName);
        parcel.writeString(this.userVerifiedNameInfo);
        parcel.writeString(this.userInitials);
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.nameSubHeader);
        parcel.writeString(this.contactBookName);
        Boolean bool = this.isMobileNumberMasked;
        Boolean bool2 = Boolean.TRUE;
        parcel.writeByte(Intrinsics.areEqual(bool, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.type);
        parcel.writeString(this.nickName);
        parcel.writeByte(Intrinsics.areEqual(this.isSelfTransfer, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.userType);
        parcel.writeString(this.receiverMaxLimit);
        parcel.writeString(this.receiverLimitBreachMsg);
        parcel.writeString(this.channelId);
        parcel.writeByte(Intrinsics.areEqual(this.isUnverifiedPopup, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.isInactive, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeString(this.imageType);
        parcel.writeString(this.subHeaderFromApi);
        parcel.writeString(this.initialsBackgroundColor);
        parcel.writeString(this.initialsTextColor);
        parcel.writeByte(Intrinsics.areEqual(this.isDataUpdatedByClientCache, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.isDataUpdatedByValAdd, bool2) ? (byte) 1 : (byte) 0);
        parcel.writeByte(Intrinsics.areEqual(this.verifiedTag, bool2) ? (byte) 1 : (byte) 0);
        Integer num = this.userVerifiedIcon;
        parcel.writeInt(num != null ? num.intValue() : -1);
    }

    public final void mK94T(String str) {
        this.initialsBackgroundColor = str;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final Boolean getIsDataUpdatedByClientCache() {
        return this.isDataUpdatedByClientCache;
    }

    public final void myMyVU(String str) {
        this.userInitials = str;
    }

    public final void n84TFkA9(String str) {
        this.contactBookName = str;
    }

    public final void nyeBEo(Boolean bool) {
        this.isMobileNumberMasked = bool;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getReceiverLimitBreachMsg() {
        return this.receiverLimitBreachMsg;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getNameSubHeader() {
        return this.nameSubHeader;
    }

    public final void oyaOvpOs(String str) {
        this.channelId = str;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final Boolean getIsDataUpdatedByValAdd() {
        return this.isDataUpdatedByValAdd;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getReceiverMaxLimit() {
        return this.receiverMaxLimit;
    }

    public final void rtsRj(String str) {
        this.bankName = str;
    }

    public final void sMxPLer(Boolean bool) {
        this.isDataUpdatedByValAdd = bool;
    }

    public final void sVizei(Boolean bool) {
        this.verifiedTag = bool;
    }

    public final void sgXstV(String str) {
        this.userType = str;
    }

    public String toString() {
        return "ReceiverData(name=" + this.name + ", bankName=" + this.bankName + ", imageURL=" + this.imageURL + ", userVerifiedName=" + this.userVerifiedName + ", userVerifiedNameInfo=" + this.userVerifiedNameInfo + ", userInitials=" + this.userInitials + ", phoneNumber=" + this.phoneNumber + ", nameSubHeader=" + this.nameSubHeader + ", contactBookName=" + this.contactBookName + ", isMobileNumberMasked=" + this.isMobileNumberMasked + ", type=" + this.type + ", nickName=" + this.nickName + ", isSelfTransfer=" + this.isSelfTransfer + ", userType=" + this.userType + ", receiverMaxLimit=" + this.receiverMaxLimit + ", receiverLimitBreachMsg=" + this.receiverLimitBreachMsg + ", isUnverifiedPopup=" + this.isUnverifiedPopup + ", isInactive=" + this.isInactive + ", channelId=" + this.channelId + ", subHeaderFromApi=" + this.subHeaderFromApi + ", initialsBackgroundColor=" + this.initialsBackgroundColor + ", initialsTextColor=" + this.initialsTextColor + ", isDataUpdatedByClientCache=" + this.isDataUpdatedByClientCache + ", isDataUpdatedByValAdd=" + this.isDataUpdatedByValAdd + ", verifiedTag=" + this.verifiedTag + ", userVerifiedIcon=" + this.userVerifiedIcon + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final Integer getUserVerifiedIcon() {
        return this.userVerifiedIcon;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getUserVerifiedName() {
        return this.userVerifiedName;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    public final void wtGiK9b(String str) {
        this.name = str;
    }

    public final void ydGaB1bU(Integer num) {
        this.userVerifiedIcon = num;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final Boolean getVerifiedTag() {
        return this.verifiedTag;
    }

    public final void z3luKc(String str) {
        this.receiverMaxLimit = str;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getSubHeaderFromApi() {
        return this.subHeaderFromApi;
    }

    public ReceiverData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, Boolean bool2, String str12, String str13, String str14, Boolean bool3, Boolean bool4, String str15, String str16, String str17, String str18, Boolean bool5, Boolean bool6, Boolean bool7, Integer num) {
        this.name = str;
        this.bankName = str2;
        this.imageURL = str3;
        this.userVerifiedName = str4;
        this.userVerifiedNameInfo = str5;
        this.userInitials = str6;
        this.phoneNumber = str7;
        this.nameSubHeader = str8;
        this.contactBookName = str9;
        this.isMobileNumberMasked = bool;
        this.type = str10;
        this.nickName = str11;
        this.isSelfTransfer = bool2;
        this.userType = str12;
        this.receiverMaxLimit = str13;
        this.receiverLimitBreachMsg = str14;
        this.isUnverifiedPopup = bool3;
        this.isInactive = bool4;
        this.channelId = str15;
        this.subHeaderFromApi = str16;
        this.initialsBackgroundColor = str17;
        this.initialsTextColor = str18;
        this.isDataUpdatedByClientCache = bool5;
        this.isDataUpdatedByValAdd = bool6;
        this.verifiedTag = bool7;
        this.userVerifiedIcon = num;
    }

    public /* synthetic */ ReceiverData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, Boolean bool2, String str12, String str13, String str14, Boolean bool3, Boolean bool4, String str15, String str16, String str17, String str18, Boolean bool5, Boolean bool6, Boolean bool7, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? Boolean.FALSE : bool2, (i10 & 8192) != 0 ? null : str12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str14, (i10 & 65536) != 0 ? Boolean.FALSE : bool3, (i10 & 131072) != 0 ? null : bool4, (i10 & 262144) != 0 ? null : str15, (i10 & 524288) != 0 ? null : str16, (i10 & 1048576) != 0 ? null : str17, (i10 & 2097152) != 0 ? null : str18, (i10 & 4194304) != 0 ? Boolean.FALSE : bool5, (i10 & 8388608) != 0 ? Boolean.FALSE : bool6, (i10 & 16777216) != 0 ? Boolean.FALSE : bool7, (i10 & 33554432) != 0 ? null : num);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public ReceiverData(Parcel parcel) {
        Integer num = 0;
        num = 0;
        this(num, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
        this.name = parcel != null ? parcel.readString() : null;
        this.bankName = parcel != null ? parcel.readString() : null;
        this.imageURL = parcel != null ? parcel.readString() : null;
        this.userVerifiedName = parcel != null ? parcel.readString() : null;
        this.userVerifiedNameInfo = parcel != null ? parcel.readString() : null;
        this.userInitials = parcel != null ? parcel.readString() : null;
        this.phoneNumber = parcel != null ? parcel.readString() : null;
        this.nameSubHeader = parcel != null ? parcel.readString() : null;
        this.contactBookName = parcel != null ? parcel.readString() : null;
        this.isMobileNumberMasked = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.type = parcel != null ? parcel.readString() : null;
        this.nickName = parcel != null ? parcel.readString() : null;
        this.isSelfTransfer = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.userType = parcel != null ? parcel.readString() : null;
        this.receiverMaxLimit = parcel != null ? parcel.readString() : null;
        this.receiverLimitBreachMsg = parcel != null ? parcel.readString() : null;
        this.channelId = parcel != null ? parcel.readString() : null;
        this.isUnverifiedPopup = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.isInactive = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.imageType = parcel != null ? parcel.readString() : null;
        this.subHeaderFromApi = parcel != null ? parcel.readString() : null;
        this.initialsBackgroundColor = parcel != null ? parcel.readString() : null;
        this.initialsTextColor = parcel != null ? parcel.readString() : null;
        this.isDataUpdatedByClientCache = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.isDataUpdatedByValAdd = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        this.verifiedTag = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
        if (parcel != null) {
            Integer numValueOf = Integer.valueOf(parcel.readInt());
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        this.userVerifiedIcon = num;
    }
}
