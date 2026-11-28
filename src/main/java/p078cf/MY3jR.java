package p078cf;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMobileUser;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p664vo.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        START_EAS_MEASURE,
        EAS_SETTLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: cf.MY3jR$MY3jR, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b \u0010\u000eR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcf/MY3jR$MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "transferDetail", "", "vpaType", "cmId", "mccCode", "<init>", "(Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcf/MY3jR$MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "getTransferDetail", "Ljava/lang/String;", "getVpaType", "getCmId", "getMccCode", "setMccCode", "(Ljava/lang/String;)V", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MTSDKPaymentInformation extends IJRPaytmDataModel implements IJRDataModel {
        public static final int $stable = 8;

        @SerializedName("cmId")
        private final String cmId;

        @SerializedName("mccCode")
        private String mccCode;

        @SerializedName("transferDetail")
        private final MTSDKTransferDetail transferDetail;

        @SerializedName("vpaType")
        private final String vpaType;

        public /* synthetic */ MTSDKPaymentInformation(MTSDKTransferDetail mTSDKTransferDetail, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(mTSDKTransferDetail, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
        }

        public static /* synthetic */ MTSDKPaymentInformation copy$default(MTSDKPaymentInformation mTSDKPaymentInformation, MTSDKTransferDetail mTSDKTransferDetail, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mTSDKTransferDetail = mTSDKPaymentInformation.transferDetail;
            }
            if ((i10 & 2) != 0) {
                str = mTSDKPaymentInformation.vpaType;
            }
            if ((i10 & 4) != 0) {
                str2 = mTSDKPaymentInformation.cmId;
            }
            if ((i10 & 8) != 0) {
                str3 = mTSDKPaymentInformation.mccCode;
            }
            return mTSDKPaymentInformation.copy(mTSDKTransferDetail, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MTSDKTransferDetail getTransferDetail() {
            return this.transferDetail;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVpaType() {
            return this.vpaType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCmId() {
            return this.cmId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMccCode() {
            return this.mccCode;
        }

        public final MTSDKPaymentInformation copy(MTSDKTransferDetail transferDetail, String vpaType, String cmId, String mccCode) {
            Intrinsics.checkNotNullParameter(transferDetail, "transferDetail");
            return new MTSDKPaymentInformation(transferDetail, vpaType, cmId, mccCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MTSDKPaymentInformation)) {
                return false;
            }
            MTSDKPaymentInformation mTSDKPaymentInformation = (MTSDKPaymentInformation) other;
            return Intrinsics.areEqual(this.transferDetail, mTSDKPaymentInformation.transferDetail) && Intrinsics.areEqual(this.vpaType, mTSDKPaymentInformation.vpaType) && Intrinsics.areEqual(this.cmId, mTSDKPaymentInformation.cmId) && Intrinsics.areEqual(this.mccCode, mTSDKPaymentInformation.mccCode);
        }

        public final String getCmId() {
            return this.cmId;
        }

        public final String getMccCode() {
            return this.mccCode;
        }

        public final MTSDKTransferDetail getTransferDetail() {
            return this.transferDetail;
        }

        public final String getVpaType() {
            return this.vpaType;
        }

        public int hashCode() {
            int iHashCode = this.transferDetail.hashCode() * 31;
            String str = this.vpaType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.cmId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mccCode;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final void setMccCode(String str) {
            this.mccCode = str;
        }

        public String toString() {
            return "MTSDKPaymentInformation(transferDetail=" + this.transferDetail + ", vpaType=" + this.vpaType + ", cmId=" + this.cmId + ", mccCode=" + this.mccCode + ")";
        }

        public MTSDKPaymentInformation(MTSDKTransferDetail transferDetail, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(transferDetail, "transferDetail");
            this.transferDetail = transferDetail;
            this.vpaType = str;
            this.cmId = str2;
            this.mccCode = str3;
        }
    }

    public final MTSDKPaymentInformation aXYSYCVY(int i10, ContactDetail payee) {
        Intrinsics.checkNotNullParameter(payee, "payee");
        if (i10 == RFQ3AA8.BANK_ACCOUNT.getMode() || i10 == RFQ3AA8.VPA.getMode()) {
            return new MTSDKPaymentInformation(new MTSDKTransferDetail(i10, payee.getCustomerId(), payee.getPrimaryPhoneNumber(), payee.getIfsc(), payee.getVpa(), payee.getMerchantId(), payee.getBankName(), payee.getAccountRefId(), payee.getReceiverType(), null, ConstantsKt.MINIMUM_BLOCK_SIZE, null), payee.getVpaType(), payee.getCmId(), payee.getMccCode());
        }
        return null;
    }

    public final String dUI84(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (TextUtils.isEmpty(number)) {
            return number;
        }
        int length = number.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) number.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(new Regex("[^\\d+]").replace(number.subSequence(i10, length + 1).toString(), ""), "");
    }

    public final Pair eLbhX59K(ContactDetail payee, Context context) {
        Intrinsics.checkNotNullParameter(payee, "payee");
        Intrinsics.checkNotNullParameter(context, "context");
        String primaryPhoneNumber = payee.getPrimaryPhoneNumber();
        if (primaryPhoneNumber == null) {
            return null;
        }
        MY3jR mY3jR = eszJ2B0a;
        return new Pair(primaryPhoneNumber, new ChatMobileUser(mY3jR.eszJ2B0a(context, primaryPhoneNumber), payee.getContactName(), mY3jR.zDWsfFRp(payee)));
    }

    public final String eszJ2B0a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return "";
        }
        String strDUI84 = dUI84(str);
        if (strDUI84 == null || strDUI84.length() <= 10) {
            return strDUI84;
        }
        String string = context.getString(XR9Xco.mobile_number_prefix_91);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i10 = 2;
        if (StringsKt.startsWith$default(strDUI84, string, false, 2, (Object) null)) {
            i10 = 3;
        } else {
            String string2 = context.getString(XR9Xco.mobile_number_prefix_91_without_plus);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!StringsKt.startsWith$default(strDUI84, string2, false, 2, (Object) null)) {
                String string3 = context.getString(XR9Xco.mobile_number_prefix_0);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                i10 = StringsKt.startsWith$default(strDUI84, string3, false, 2, (Object) null) ? 1 : 0;
            }
        }
        String strSubstring = strDUI84.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length = strSubstring.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            boolean z11 = Intrinsics.compare((int) strSubstring.charAt(!z10 ? i11 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i11++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(strSubstring.subSequence(i11, length + 1).toString(), "");
    }

    public final boolean ivfTYNl(Context context, String str) {
        String strJHZuq = UhFXwfhx.pOWyalWZ.q1ORKN().jHZuq();
        if (strJHZuq == null || strJHZuq.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strJHZuq, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return arrayList.contains(str);
    }

    public final void oZ7qYn(Activity activity, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        callback.invoke(activity);
    }

    public final boolean osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strMdZSo = Lx1jI.mdZSo(context);
        if (!TextUtils.isEmpty(strMdZSo) && TextUtils.isDigitsOnly(strMdZSo)) {
            Intrinsics.checkNotNull(strMdZSo);
            if (ivfTYNl(context, strMdZSo) || Long.parseLong(strMdZSo) % ((long) 100) <= UhFXwfhx.pOWyalWZ.q1ORKN().vOPeUOp()) {
                return true;
            }
        }
        return false;
    }

    public final String zDWsfFRp(ContactDetail payee) {
        Intrinsics.checkNotNullParameter(payee, "payee");
        String imageUrl = payee.getImageUrl();
        return (imageUrl == null || imageUrl.length() == 0) ? payee.getLocalImageUrl() : payee.getImageUrl();
    }
}
