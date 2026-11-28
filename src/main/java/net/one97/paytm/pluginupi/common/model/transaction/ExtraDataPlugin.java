package net.one97.paytm.pluginupi.common.model.transaction;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b4\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bû\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0010\u0010+\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b-\u0010,J\u0010\u0010.\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b.\u0010,J\u0010\u0010/\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b/\u0010,J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010)J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b3\u00102J\u0012\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b4\u0010)J\u0012\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b5\u0010)J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u0010)J\u0012\u00107\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010)J\u0012\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b:\u0010)J\u0012\u0010;\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b=\u0010)J\u0012\u0010>\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b>\u0010)J\u0012\u0010?\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b?\u0010)J\u0012\u0010@\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b@\u0010)J\u0012\u0010A\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0084\u0002\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bE\u0010)J\u0010\u0010F\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\bF\u0010'J\u001a\u0010I\u001a\u00020\u00072\b\u0010H\u001a\u0004\u0018\u00010GHÖ\u0003¢\u0006\u0004\bI\u0010JR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010K\u001a\u0004\bL\u0010)\"\u0004\bM\u0010NR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010K\u001a\u0004\bO\u0010)\"\u0004\bP\u0010NR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010Q\u001a\u0004\b\b\u0010,\"\u0004\bR\u0010SR\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010Q\u001a\u0004\b\t\u0010,\"\u0004\bT\u0010SR\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010Q\u001a\u0004\b\n\u0010,\"\u0004\bU\u0010SR\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010Q\u001a\u0004\b\u000b\u0010,\"\u0004\bV\u0010SR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010K\u001a\u0004\bW\u0010)\"\u0004\bX\u0010NR$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010Y\u001a\u0004\b\r\u00102\"\u0004\bZ\u0010[R$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010Y\u001a\u0004\b\u000e\u00102\"\u0004\b\\\u0010[R$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010K\u001a\u0004\b]\u0010)\"\u0004\b^\u0010NR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010K\u001a\u0004\b_\u0010)\"\u0004\b`\u0010NR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010K\u001a\u0004\ba\u0010)\"\u0004\bb\u0010NR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010c\u001a\u0004\bd\u00108\"\u0004\be\u0010fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010K\u001a\u0004\bg\u0010)\"\u0004\bh\u0010NR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010K\u001a\u0004\bi\u0010)\"\u0004\bj\u0010NR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010k\u001a\u0004\bl\u0010<\"\u0004\bm\u0010nR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010K\u001a\u0004\bo\u0010)\"\u0004\bp\u0010NR$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010K\u001a\u0004\bq\u0010)\"\u0004\br\u0010NR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010K\u001a\u0004\bs\u0010)\"\u0004\bt\u0010NR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010K\u001a\u0004\bu\u0010)\"\u0004\bv\u0010NR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010w\u001a\u0004\bx\u0010B\"\u0004\by\u0010z¨\u0006{"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "amount", "comment", "", "isAmountEditable", "isCommentEditable", "isGalleryScan", "isMidScan", "refId", "isMobileNumberMasked", "isVpaEntered", "displayName", "bankingName", "displayColorHex", "", "p2pEnterAmountScreenSource", "mobileNo", "vpa", "Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "customError", "contactBookName", "receiverType", Constants.EVENTS_BANK_NAME, "maskedAccountNumber", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "mpcChatSourceTracker", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "component10", "component11", "component12", "component13", "()Ljava/lang/Integer;", "component14", "component15", "component16", "()Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "component17", "component18", "component19", "component20", "component21", "()Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAmount", "setAmount", "(Ljava/lang/String;)V", "getComment", "setComment", "Z", "setAmountEditable", "(Z)V", "setCommentEditable", "setGalleryScan", "setMidScan", "getRefId", "setRefId", "Ljava/lang/Boolean;", "setMobileNumberMasked", "(Ljava/lang/Boolean;)V", "setVpaEntered", "getDisplayName", "setDisplayName", "getBankingName", "setBankingName", "getDisplayColorHex", "setDisplayColorHex", "Ljava/lang/Integer;", "getP2pEnterAmountScreenSource", "setP2pEnterAmountScreenSource", "(Ljava/lang/Integer;)V", "getMobileNo", "setMobileNo", "getVpa", "setVpa", "Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;", "getCustomError", "setCustomError", "(Lnet/one97/paytm/pluginupi/common/model/transaction/O5Z56VT6;)V", "getContactBookName", "setContactBookName", "getReceiverType", "setReceiverType", "getBankName", "setBankName", "getMaskedAccountNumber", "setMaskedAccountNumber", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "getMpcChatSourceTracker", "setMpcChatSourceTracker", "(Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExtraDataPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Parcelable, Cloneable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<ExtraDataPlugin> CREATOR = new MY3jR();

    @SerializedName("amount")
    private String amount;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("bankingName")
    private String bankingName;

    @SerializedName("comment")
    private String comment;

    @SerializedName("contactBookName")
    private String contactBookName;

    @SerializedName("customError")
    private PCError customError;

    @SerializedName("displayColorHex")
    private String displayColorHex;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("isAmountEditable")
    private boolean isAmountEditable;

    @SerializedName("isCommentEditable")
    private boolean isCommentEditable;

    @SerializedName("isGalleryScan")
    private boolean isGalleryScan;

    @SerializedName("isMidScan")
    private boolean isMidScan;

    @SerializedName("isMobileNumberMasked")
    private Boolean isMobileNumberMasked;

    @SerializedName("isVpaEntered")
    private Boolean isVpaEntered;

    @SerializedName("maskedNumber")
    private String maskedAccountNumber;

    @SerializedName("mobileNo")
    private String mobileNo;

    @SerializedName("mpcChatSourceTracker")
    private MPCChatSourceTracker mpcChatSourceTracker;

    @SerializedName("p2pEnterAmountScreenSource")
    private Integer p2pEnterAmountScreenSource;

    @SerializedName("receiverType")
    private String receiverType;

    @SerializedName("refId")
    private String refId;

    @SerializedName("vpa")
    private String vpa;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ExtraDataPlugin[] newArray(int i10) {
            return new ExtraDataPlugin[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ExtraDataPlugin createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z10 = false;
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z10 = true;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            if (parcel.readInt() == 0) {
                z11 = z10;
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? z11 : z10);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
                numValueOf = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
                numValueOf = null;
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ExtraDataPlugin(string, string2, z10, z11, z11, z11, string3, boolValueOf, boolValueOf2, string4, string5, string6, numValueOf, parcel.readString(), parcel.readString(), (PCError) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (MPCChatSourceTracker) parcel.readSerializable());
        }
    }

    public ExtraDataPlugin() {
        this(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    public static /* synthetic */ ExtraDataPlugin copy$default(ExtraDataPlugin extraDataPlugin, String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, String str3, Boolean bool, Boolean bool2, String str4, String str5, String str6, Integer num, String str7, String str8, PCError pCError, String str9, String str10, String str11, String str12, MPCChatSourceTracker mPCChatSourceTracker, int i10, Object obj) {
        MPCChatSourceTracker mPCChatSourceTracker2;
        String str13;
        String str14 = (i10 & 1) != 0 ? extraDataPlugin.amount : str;
        String str15 = (i10 & 2) != 0 ? extraDataPlugin.comment : str2;
        boolean z14 = (i10 & 4) != 0 ? extraDataPlugin.isAmountEditable : z10;
        boolean z15 = (i10 & 8) != 0 ? extraDataPlugin.isCommentEditable : z11;
        boolean z16 = (i10 & 16) != 0 ? extraDataPlugin.isGalleryScan : z12;
        boolean z17 = (i10 & 32) != 0 ? extraDataPlugin.isMidScan : z13;
        String str16 = (i10 & 64) != 0 ? extraDataPlugin.refId : str3;
        Boolean bool3 = (i10 & 128) != 0 ? extraDataPlugin.isMobileNumberMasked : bool;
        Boolean bool4 = (i10 & 256) != 0 ? extraDataPlugin.isVpaEntered : bool2;
        String str17 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? extraDataPlugin.displayName : str4;
        String str18 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? extraDataPlugin.bankingName : str5;
        String str19 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? extraDataPlugin.displayColorHex : str6;
        Integer num2 = (i10 & 4096) != 0 ? extraDataPlugin.p2pEnterAmountScreenSource : num;
        String str20 = (i10 & 8192) != 0 ? extraDataPlugin.mobileNo : str7;
        String str21 = str14;
        String str22 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? extraDataPlugin.vpa : str8;
        PCError pCError2 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? extraDataPlugin.customError : pCError;
        String str23 = (i10 & 65536) != 0 ? extraDataPlugin.contactBookName : str9;
        String str24 = (i10 & 131072) != 0 ? extraDataPlugin.receiverType : str10;
        String str25 = (i10 & 262144) != 0 ? extraDataPlugin.bankName : str11;
        String str26 = (i10 & 524288) != 0 ? extraDataPlugin.maskedAccountNumber : str12;
        if ((i10 & 1048576) != 0) {
            str13 = str26;
            mPCChatSourceTracker2 = extraDataPlugin.mpcChatSourceTracker;
        } else {
            mPCChatSourceTracker2 = mPCChatSourceTracker;
            str13 = str26;
        }
        return extraDataPlugin.copy(str21, str15, z14, z15, z16, z17, str16, bool3, bool4, str17, str18, str19, num2, str20, str22, pCError2, str23, str24, str25, str13, mPCChatSourceTracker2);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBankingName() {
        return this.bankingName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisplayColorHex() {
        return this.displayColorHex;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getP2pEnterAmountScreenSource() {
        return this.p2pEnterAmountScreenSource;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMobileNo() {
        return this.mobileNo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final PCError getCustomError() {
        return this.customError;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getContactBookName() {
        return this.contactBookName;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getReceiverType() {
        return this.receiverType;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final MPCChatSourceTracker getMpcChatSourceTracker() {
        return this.mpcChatSourceTracker;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAmountEditable() {
        return this.isAmountEditable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCommentEditable() {
        return this.isCommentEditable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsGalleryScan() {
        return this.isGalleryScan;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsMidScan() {
        return this.isMidScan;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsMobileNumberMasked() {
        return this.isMobileNumberMasked;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsVpaEntered() {
        return this.isVpaEntered;
    }

    public final ExtraDataPlugin copy(String amount, String comment, boolean isAmountEditable, boolean isCommentEditable, boolean isGalleryScan, boolean isMidScan, String refId, Boolean isMobileNumberMasked, Boolean isVpaEntered, String displayName, String bankingName, String displayColorHex, Integer p2pEnterAmountScreenSource, String mobileNo, String vpa, PCError customError, String contactBookName, String receiverType, String bankName, String maskedAccountNumber, MPCChatSourceTracker mpcChatSourceTracker) {
        return new ExtraDataPlugin(amount, comment, isAmountEditable, isCommentEditable, isGalleryScan, isMidScan, refId, isMobileNumberMasked, isVpaEntered, displayName, bankingName, displayColorHex, p2pEnterAmountScreenSource, mobileNo, vpa, customError, contactBookName, receiverType, bankName, maskedAccountNumber, mpcChatSourceTracker);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraDataPlugin)) {
            return false;
        }
        ExtraDataPlugin extraDataPlugin = (ExtraDataPlugin) other;
        return Intrinsics.areEqual(this.amount, extraDataPlugin.amount) && Intrinsics.areEqual(this.comment, extraDataPlugin.comment) && this.isAmountEditable == extraDataPlugin.isAmountEditable && this.isCommentEditable == extraDataPlugin.isCommentEditable && this.isGalleryScan == extraDataPlugin.isGalleryScan && this.isMidScan == extraDataPlugin.isMidScan && Intrinsics.areEqual(this.refId, extraDataPlugin.refId) && Intrinsics.areEqual(this.isMobileNumberMasked, extraDataPlugin.isMobileNumberMasked) && Intrinsics.areEqual(this.isVpaEntered, extraDataPlugin.isVpaEntered) && Intrinsics.areEqual(this.displayName, extraDataPlugin.displayName) && Intrinsics.areEqual(this.bankingName, extraDataPlugin.bankingName) && Intrinsics.areEqual(this.displayColorHex, extraDataPlugin.displayColorHex) && Intrinsics.areEqual(this.p2pEnterAmountScreenSource, extraDataPlugin.p2pEnterAmountScreenSource) && Intrinsics.areEqual(this.mobileNo, extraDataPlugin.mobileNo) && Intrinsics.areEqual(this.vpa, extraDataPlugin.vpa) && Intrinsics.areEqual(this.customError, extraDataPlugin.customError) && Intrinsics.areEqual(this.contactBookName, extraDataPlugin.contactBookName) && Intrinsics.areEqual(this.receiverType, extraDataPlugin.receiverType) && Intrinsics.areEqual(this.bankName, extraDataPlugin.bankName) && Intrinsics.areEqual(this.maskedAccountNumber, extraDataPlugin.maskedAccountNumber) && Intrinsics.areEqual(this.mpcChatSourceTracker, extraDataPlugin.mpcChatSourceTracker);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBankingName() {
        return this.bankingName;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getContactBookName() {
        return this.contactBookName;
    }

    public final PCError getCustomError() {
        return this.customError;
    }

    public final String getDisplayColorHex() {
        return this.displayColorHex;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getMobileNo() {
        return this.mobileNo;
    }

    public final MPCChatSourceTracker getMpcChatSourceTracker() {
        return this.mpcChatSourceTracker;
    }

    public final Integer getP2pEnterAmountScreenSource() {
        return this.p2pEnterAmountScreenSource;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.amount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.comment;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isAmountEditable)) * 31) + Boolean.hashCode(this.isCommentEditable)) * 31) + Boolean.hashCode(this.isGalleryScan)) * 31) + Boolean.hashCode(this.isMidScan)) * 31;
        String str3 = this.refId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isMobileNumberMasked;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isVpaEntered;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.displayName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bankingName;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.displayColorHex;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.p2pEnterAmountScreenSource;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.mobileNo;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vpa;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PCError pCError = this.customError;
        int iHashCode12 = (iHashCode11 + (pCError == null ? 0 : pCError.hashCode())) * 31;
        String str9 = this.contactBookName;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.receiverType;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.bankName;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.maskedAccountNumber;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        return iHashCode16 + (mPCChatSourceTracker != null ? mPCChatSourceTracker.hashCode() : 0);
    }

    public final boolean isAmountEditable() {
        return this.isAmountEditable;
    }

    public final boolean isCommentEditable() {
        return this.isCommentEditable;
    }

    public final boolean isGalleryScan() {
        return this.isGalleryScan;
    }

    public final boolean isMidScan() {
        return this.isMidScan;
    }

    public final Boolean isMobileNumberMasked() {
        return this.isMobileNumberMasked;
    }

    public final Boolean isVpaEntered() {
        return this.isVpaEntered;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setAmountEditable(boolean z10) {
        this.isAmountEditable = z10;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setBankingName(String str) {
        this.bankingName = str;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setCommentEditable(boolean z10) {
        this.isCommentEditable = z10;
    }

    public final void setContactBookName(String str) {
        this.contactBookName = str;
    }

    public final void setCustomError(PCError pCError) {
        this.customError = pCError;
    }

    public final void setDisplayColorHex(String str) {
        this.displayColorHex = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setGalleryScan(boolean z10) {
        this.isGalleryScan = z10;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setMidScan(boolean z10) {
        this.isMidScan = z10;
    }

    public final void setMobileNo(String str) {
        this.mobileNo = str;
    }

    public final void setMobileNumberMasked(Boolean bool) {
        this.isMobileNumberMasked = bool;
    }

    public final void setMpcChatSourceTracker(MPCChatSourceTracker mPCChatSourceTracker) {
        this.mpcChatSourceTracker = mPCChatSourceTracker;
    }

    public final void setP2pEnterAmountScreenSource(Integer num) {
        this.p2pEnterAmountScreenSource = num;
    }

    public final void setReceiverType(String str) {
        this.receiverType = str;
    }

    public final void setRefId(String str) {
        this.refId = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public final void setVpaEntered(Boolean bool) {
        this.isVpaEntered = bool;
    }

    public String toString() {
        return "ExtraDataPlugin(amount=" + this.amount + ", comment=" + this.comment + ", isAmountEditable=" + this.isAmountEditable + ", isCommentEditable=" + this.isCommentEditable + ", isGalleryScan=" + this.isGalleryScan + ", isMidScan=" + this.isMidScan + ", refId=" + this.refId + ", isMobileNumberMasked=" + this.isMobileNumberMasked + ", isVpaEntered=" + this.isVpaEntered + ", displayName=" + this.displayName + ", bankingName=" + this.bankingName + ", displayColorHex=" + this.displayColorHex + ", p2pEnterAmountScreenSource=" + this.p2pEnterAmountScreenSource + ", mobileNo=" + this.mobileNo + ", vpa=" + this.vpa + ", customError=" + this.customError + ", contactBookName=" + this.contactBookName + ", receiverType=" + this.receiverType + ", bankName=" + this.bankName + ", maskedAccountNumber=" + this.maskedAccountNumber + ", mpcChatSourceTracker=" + this.mpcChatSourceTracker + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.amount);
        dest.writeString(this.comment);
        dest.writeInt(this.isAmountEditable ? 1 : 0);
        dest.writeInt(this.isCommentEditable ? 1 : 0);
        dest.writeInt(this.isGalleryScan ? 1 : 0);
        dest.writeInt(this.isMidScan ? 1 : 0);
        dest.writeString(this.refId);
        Boolean bool = this.isMobileNumberMasked;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isVpaEntered;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.displayName);
        dest.writeString(this.bankingName);
        dest.writeString(this.displayColorHex);
        Integer num = this.p2pEnterAmountScreenSource;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.mobileNo);
        dest.writeString(this.vpa);
        dest.writeSerializable(this.customError);
        dest.writeString(this.contactBookName);
        dest.writeString(this.receiverType);
        dest.writeString(this.bankName);
        dest.writeString(this.maskedAccountNumber);
        dest.writeSerializable(this.mpcChatSourceTracker);
    }

    public /* synthetic */ ExtraDataPlugin(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, String str3, Boolean bool, Boolean bool2, String str4, String str5, String str6, Integer num, String str7, String str8, PCError pCError, String str9, String str10, String str11, String str12, MPCChatSourceTracker mPCChatSourceTracker, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? true : z10, (i10 & 8) == 0 ? z11 : true, (i10 & 16) != 0 ? false : z12, (i10 & 32) == 0 ? z13 : false, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? Boolean.FALSE : bool, (i10 & 256) != 0 ? Boolean.FALSE : bool2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6, (i10 & 4096) != 0 ? null : num, (i10 & 8192) != 0 ? null : str7, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : pCError, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? null : str10, (i10 & 262144) != 0 ? null : str11, (i10 & 524288) != 0 ? null : str12, (i10 & 1048576) != 0 ? null : mPCChatSourceTracker);
    }

    public ExtraDataPlugin(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, String str3, Boolean bool, Boolean bool2, String str4, String str5, String str6, Integer num, String str7, String str8, PCError pCError, String str9, String str10, String str11, String str12, MPCChatSourceTracker mPCChatSourceTracker) {
        this.amount = str;
        this.comment = str2;
        this.isAmountEditable = z10;
        this.isCommentEditable = z11;
        this.isGalleryScan = z12;
        this.isMidScan = z13;
        this.refId = str3;
        this.isMobileNumberMasked = bool;
        this.isVpaEntered = bool2;
        this.displayName = str4;
        this.bankingName = str5;
        this.displayColorHex = str6;
        this.p2pEnterAmountScreenSource = num;
        this.mobileNo = str7;
        this.vpa = str8;
        this.customError = pCError;
        this.contactBookName = str9;
        this.receiverType = str10;
        this.bankName = str11;
        this.maskedAccountNumber = str12;
        this.mpcChatSourceTracker = mPCChatSourceTracker;
    }
}
