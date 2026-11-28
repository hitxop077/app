package net.one97.paytm.pluginupi.common.model.ptc;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B¯\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00120\b\u0002\u0010\n\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ8\u0010\"\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJº\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u000320\b\u0002\u0010\n\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b-\u0010\u001eJ\u0010\u0010.\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b.\u0010\u001cJ\u001a\u00101\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b1\u00102R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00103\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u00106R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00103\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u00106R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00103\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u00106R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00103\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u00106RJ\u0010\n\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010#\"\u0004\b?\u0010@R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010A\u001a\u0004\bB\u0010%\"\u0004\bC\u0010DR$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00103\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u00106R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00103\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u00106R$\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00103\u001a\u0004\bI\u0010\u001e\"\u0004\bJ\u00106R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00103\u001a\u0004\bK\u0010\u001e\"\u0004\bL\u00106R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00103\u001a\u0004\bM\u0010\u001e\"\u0004\bN\u00106¨\u0006O"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/ptc/CJRPTCRequestModel;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Landroid/os/Parcelable;", "", "mid", SFMiYa.EXTRA_INTENT_ORDER_ID, "deviceID", "mAmount", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", "", SDKConstants.TWOFA_REQUIRED, PayUtility.CURRENCY, "payMode", "apiTag", "screenName", SDKConstants.KEY_REFERENCE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/HashMap;", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/ptc/CJRPTCRequestModel;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMid", "setMid", "(Ljava/lang/String;)V", "getOrderID", "setOrderID", "getDeviceID", "setDeviceID", "getMAmount", "setMAmount", "Ljava/util/HashMap;", "getExtendedInfo", "setExtendedInfo", "(Ljava/util/HashMap;)V", "Ljava/lang/Boolean;", "getTwoFARequired", "setTwoFARequired", "(Ljava/lang/Boolean;)V", "getCurrency", "setCurrency", "getPayMode", "setPayMode", "getApiTag", "setApiTag", "getScreenName", "setScreenName", "getReferenceId", "setReferenceId", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJRPTCRequestModel extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<CJRPTCRequestModel> CREATOR = new MY3jR();
    private String apiTag;
    private String currency;
    private String deviceID;
    private HashMap<String, String> extendedInfo;
    private String mAmount;
    private String mid;
    private String orderID;
    private String payMode;
    private String referenceId;
    private String screenName;
    private Boolean twoFARequired;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final CJRPTCRequestModel[] newArray(int i10) {
            return new CJRPTCRequestModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final CJRPTCRequestModel createFromParcel(Parcel parcel) {
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i10 = parcel.readInt();
                map = new HashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    map.put(parcel.readString(), parcel.readString());
                }
            }
            return new CJRPTCRequestModel(string, string2, string3, string4, map, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public /* synthetic */ CJRPTCRequestModel(String str, String str2, String str3, String str4, HashMap map, Boolean bool, String str5, String str6, String str7, String str8, String str9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : map, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRPTCRequestModel copy$default(CJRPTCRequestModel cJRPTCRequestModel, String str, String str2, String str3, String str4, HashMap map, Boolean bool, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRPTCRequestModel.mid;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRPTCRequestModel.orderID;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRPTCRequestModel.deviceID;
        }
        if ((i10 & 8) != 0) {
            str4 = cJRPTCRequestModel.mAmount;
        }
        if ((i10 & 16) != 0) {
            map = cJRPTCRequestModel.extendedInfo;
        }
        if ((i10 & 32) != 0) {
            bool = cJRPTCRequestModel.twoFARequired;
        }
        if ((i10 & 64) != 0) {
            str5 = cJRPTCRequestModel.currency;
        }
        if ((i10 & 128) != 0) {
            str6 = cJRPTCRequestModel.payMode;
        }
        if ((i10 & 256) != 0) {
            str7 = cJRPTCRequestModel.apiTag;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str8 = cJRPTCRequestModel.screenName;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str9 = cJRPTCRequestModel.referenceId;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        Boolean bool2 = bool;
        String str14 = str5;
        HashMap map2 = map;
        String str15 = str3;
        return cJRPTCRequestModel.copy(str, str2, str15, str4, map2, bool2, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderID() {
        return this.orderID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceID() {
        return this.deviceID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMAmount() {
        return this.mAmount;
    }

    public final HashMap<String, String> component5() {
        return this.extendedInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getTwoFARequired() {
        return this.twoFARequired;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getApiTag() {
        return this.apiTag;
    }

    public final CJRPTCRequestModel copy(String mid, String orderID, String deviceID, String mAmount, HashMap<String, String> extendedInfo, Boolean twoFARequired, String currency, String payMode, String apiTag, String screenName, String referenceId) {
        return new CJRPTCRequestModel(mid, orderID, deviceID, mAmount, extendedInfo, twoFARequired, currency, payMode, apiTag, screenName, referenceId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPTCRequestModel)) {
            return false;
        }
        CJRPTCRequestModel cJRPTCRequestModel = (CJRPTCRequestModel) other;
        return Intrinsics.areEqual(this.mid, cJRPTCRequestModel.mid) && Intrinsics.areEqual(this.orderID, cJRPTCRequestModel.orderID) && Intrinsics.areEqual(this.deviceID, cJRPTCRequestModel.deviceID) && Intrinsics.areEqual(this.mAmount, cJRPTCRequestModel.mAmount) && Intrinsics.areEqual(this.extendedInfo, cJRPTCRequestModel.extendedInfo) && Intrinsics.areEqual(this.twoFARequired, cJRPTCRequestModel.twoFARequired) && Intrinsics.areEqual(this.currency, cJRPTCRequestModel.currency) && Intrinsics.areEqual(this.payMode, cJRPTCRequestModel.payMode) && Intrinsics.areEqual(this.apiTag, cJRPTCRequestModel.apiTag) && Intrinsics.areEqual(this.screenName, cJRPTCRequestModel.screenName) && Intrinsics.areEqual(this.referenceId, cJRPTCRequestModel.referenceId);
    }

    public final String getApiTag() {
        return this.apiTag;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getDeviceID() {
        return this.deviceID;
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getMAmount() {
        return this.mAmount;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getOrderID() {
        return this.orderID;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final Boolean getTwoFARequired() {
        return this.twoFARequired;
    }

    public int hashCode() {
        String str = this.mid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceID;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mAmount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, String> map = this.extendedInfo;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.twoFARequired;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.currency;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payMode;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.apiTag;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.screenName;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.referenceId;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public final void setApiTag(String str) {
        this.apiTag = str;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setDeviceID(String str) {
        this.deviceID = str;
    }

    public final void setExtendedInfo(HashMap<String, String> map) {
        this.extendedInfo = map;
    }

    public final void setMAmount(String str) {
        this.mAmount = str;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setOrderID(String str) {
        this.orderID = str;
    }

    public final void setPayMode(String str) {
        this.payMode = str;
    }

    public final void setReferenceId(String str) {
        this.referenceId = str;
    }

    public final void setScreenName(String str) {
        this.screenName = str;
    }

    public final void setTwoFARequired(Boolean bool) {
        this.twoFARequired = bool;
    }

    public String toString() {
        return "CJRPTCRequestModel(mid=" + this.mid + ", orderID=" + this.orderID + ", deviceID=" + this.deviceID + ", mAmount=" + this.mAmount + ", extendedInfo=" + this.extendedInfo + ", twoFARequired=" + this.twoFARequired + ", currency=" + this.currency + ", payMode=" + this.payMode + ", apiTag=" + this.apiTag + ", screenName=" + this.screenName + ", referenceId=" + this.referenceId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mid);
        dest.writeString(this.orderID);
        dest.writeString(this.deviceID);
        dest.writeString(this.mAmount);
        HashMap<String, String> map = this.extendedInfo;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        Boolean bool = this.twoFARequired;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.currency);
        dest.writeString(this.payMode);
        dest.writeString(this.apiTag);
        dest.writeString(this.screenName);
        dest.writeString(this.referenceId);
    }

    public CJRPTCRequestModel(String str, String str2, String str3, String str4, HashMap<String, String> map, Boolean bool, String str5, String str6, String str7, String str8, String str9) {
        this.mid = str;
        this.orderID = str2;
        this.deviceID = str3;
        this.mAmount = str4;
        this.extendedInfo = map;
        this.twoFARequired = bool;
        this.currency = str5;
        this.payMode = str6;
        this.apiTag = str7;
        this.screenName = str8;
        this.referenceId = str9;
    }
}
