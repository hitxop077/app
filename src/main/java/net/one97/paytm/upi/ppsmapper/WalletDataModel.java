package net.one97.paytm.upi.ppsmapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bE\b\u0087\b\u0018\u00002\u00020\u0001B×\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012.\u0010\u000f\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u0001`\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b&\u0010#J\u001a\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010%\"\u0004\b.\u0010/R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010,\u001a\u0004\b1\u0010%\"\u0004\b2\u0010/R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010,\u001a\u0004\b4\u0010%\"\u0004\b5\u0010/R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010,\u001a\u0004\b=\u0010%\"\u0004\b>\u0010/R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010,\u001a\u0004\b@\u0010%\"\u0004\bA\u0010/R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010%\"\u0004\bD\u0010/R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010,\u001a\u0004\bF\u0010%\"\u0004\bG\u0010/R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010,\u001a\u0004\bI\u0010%\"\u0004\bJ\u0010/RJ\u0010\u000f\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u0001`\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010,\u001a\u0004\bR\u0010%\"\u0004\bS\u0010/R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010,\u001a\u0004\bU\u0010%\"\u0004\bV\u0010/R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010,\u001a\u0004\bX\u0010%\"\u0004\bY\u0010/R\"\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u00107\u001a\u0004\b[\u00109\"\u0004\b\\\u0010;R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010,\u001a\u0004\b^\u0010%\"\u0004\b_\u0010/R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010,\u001a\u0004\ba\u0010%\"\u0004\bb\u0010/R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010,\u001a\u0004\bd\u0010%\"\u0004\be\u0010/R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010,\u001a\u0004\bg\u0010%\"\u0004\bh\u0010/R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010,\u001a\u0004\bj\u0010%\"\u0004\bk\u0010/¨\u0006l"}, d2 = {"Lnet/one97/paytm/upi/ppsmapper/WalletDataModel;", "Landroid/os/Parcelable;", "", "mid", "orderId", "refId", "", "createNonQRDeepLink", "channelId", "paymentMode", "deviceId", PayUtility.WEBSITE, "requestType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", PayUtility.RISK_INFO_NATIVE_PLUS, PayUtility.CURRENCY, "amount", SDKConstants.TWOFA_REQUIRED, SDKConstants.PASSCODE_TOKEN, "addMoneyTxnId", "version", "mvpa", "qrCodeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "oZ7qYn", "setMid", "(Ljava/lang/String;)V", "vo5p9AUA", "zPJpxWz", "setOrderId", "gmzPK", "uYRSwDm", "setRefId", "zYD7SXW6", "Z", "zDWsfFRp", "()Z", "setCreateNonQRDeepLink", "(Z)V", "xINpNt2d", "eLbhX59K", "setChannelId", "fdmP9GD", "q1ORKN", "setPaymentMode", "vskcqLTQ", "osx7Pl0E", "setDeviceId", "pz7TsV", "rtsRj", "setWebsite", "dNE3s", "yxejkub", "setRequestType", "i2VlO", "Ljava/util/HashMap;", "dUI84", "()Ljava/util/HashMap;", "setExtendedInfo", "(Ljava/util/HashMap;)V", "zigsCJW", "mTWLV", "setRiskExtendInfo", "ca3iT", "ivfTYNl", "setCurrency", "bBHqyf", "aXYSYCVY", "setAmount", "xnFvJEz", "rJCQt16", "setTwoFARequired", "cOkM2", "qLLw0g", "setPassCodeToken", "sRtu3PUY", "eszJ2B0a", "setAddMoneyTxnId", "ytgMq", "jAM6dcNA", "setVersion", "lw3QOa", "rjljd6i", "setMvpa", "qLTwSRg", "uTIfLNK0", "setQrCodeId", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletDataModel implements Parcelable {
    public static final Parcelable.Creator<WalletDataModel> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public String amount;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata and from toString */
    public String passCodeToken;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public String currency;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String requestType;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String paymentMode;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String refId;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public HashMap extendedInfo;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata and from toString */
    public String mvpa;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String mid;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public String website;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata and from toString */
    public String qrCodeId;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata and from toString */
    public String addMoneyTxnId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String orderId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String deviceId;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String channelId;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public boolean twoFARequired;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata and from toString */
    public String version;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public boolean createNonQRDeepLink;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public String riskExtendInfo;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final WalletDataModel[] newArray(int i10) {
            return new WalletDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final WalletDataModel createFromParcel(Parcel parcel) {
            boolean z10;
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
            }
            String string4 = parcel.readString();
            boolean z12 = z10;
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i10 = parcel.readInt();
                HashMap map2 = new HashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    map2.put(parcel.readString(), parcel.readString());
                }
                map = map2;
            }
            return new WalletDataModel(string, string2, string3, z11, string4, string5, string6, string7, string8, map, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? z12 : false, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public WalletDataModel(String mid, String str, String str2, boolean z10, String channelId, String paymentMode, String deviceId, String website, String requestType, HashMap map, String str3, String currency, String str4, boolean z11, String str5, String str6, String version, String str7, String str8) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(website, "website");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(version, "version");
        this.mid = mid;
        this.orderId = str;
        this.refId = str2;
        this.createNonQRDeepLink = z10;
        this.channelId = channelId;
        this.paymentMode = paymentMode;
        this.deviceId = deviceId;
        this.website = website;
        this.requestType = requestType;
        this.extendedInfo = map;
        this.riskExtendInfo = str3;
        this.currency = currency;
        this.amount = str4;
        this.twoFARequired = z11;
        this.passCodeToken = str5;
        this.addMoneyTxnId = str6;
        this.version = version;
        this.mvpa = str7;
        this.qrCodeId = str8;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final HashMap getExtendedInfo() {
        return this.extendedInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletDataModel)) {
            return false;
        }
        WalletDataModel walletDataModel = (WalletDataModel) other;
        return Intrinsics.areEqual(this.mid, walletDataModel.mid) && Intrinsics.areEqual(this.orderId, walletDataModel.orderId) && Intrinsics.areEqual(this.refId, walletDataModel.refId) && this.createNonQRDeepLink == walletDataModel.createNonQRDeepLink && Intrinsics.areEqual(this.channelId, walletDataModel.channelId) && Intrinsics.areEqual(this.paymentMode, walletDataModel.paymentMode) && Intrinsics.areEqual(this.deviceId, walletDataModel.deviceId) && Intrinsics.areEqual(this.website, walletDataModel.website) && Intrinsics.areEqual(this.requestType, walletDataModel.requestType) && Intrinsics.areEqual(this.extendedInfo, walletDataModel.extendedInfo) && Intrinsics.areEqual(this.riskExtendInfo, walletDataModel.riskExtendInfo) && Intrinsics.areEqual(this.currency, walletDataModel.currency) && Intrinsics.areEqual(this.amount, walletDataModel.amount) && this.twoFARequired == walletDataModel.twoFARequired && Intrinsics.areEqual(this.passCodeToken, walletDataModel.passCodeToken) && Intrinsics.areEqual(this.addMoneyTxnId, walletDataModel.addMoneyTxnId) && Intrinsics.areEqual(this.version, walletDataModel.version) && Intrinsics.areEqual(this.mvpa, walletDataModel.mvpa) && Intrinsics.areEqual(this.qrCodeId, walletDataModel.qrCodeId);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAddMoneyTxnId() {
        return this.addMoneyTxnId;
    }

    public int hashCode() {
        int iHashCode = this.mid.hashCode() * 31;
        String str = this.orderId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.refId;
        int iHashCode3 = (((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.createNonQRDeepLink)) * 31) + this.channelId.hashCode()) * 31) + this.paymentMode.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.website.hashCode()) * 31) + this.requestType.hashCode()) * 31;
        HashMap map = this.extendedInfo;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.riskExtendInfo;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.currency.hashCode()) * 31;
        String str4 = this.amount;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.twoFARequired)) * 31;
        String str5 = this.passCodeToken;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.addMoneyTxnId;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.version.hashCode()) * 31;
        String str7 = this.mvpa;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.qrCodeId;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getRiskExtendInfo() {
        return this.riskExtendInfo;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getPassCodeToken() {
        return this.passCodeToken;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final boolean getTwoFARequired() {
        return this.twoFARequired;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getMvpa() {
        return this.mvpa;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final String getWebsite() {
        return this.website;
    }

    public String toString() {
        return "WalletDataModel(mid=" + this.mid + ", orderId=" + this.orderId + ", refId=" + this.refId + ", createNonQRDeepLink=" + this.createNonQRDeepLink + ", channelId=" + this.channelId + ", paymentMode=" + this.paymentMode + ", deviceId=" + this.deviceId + ", website=" + this.website + ", requestType=" + this.requestType + ", extendedInfo=" + this.extendedInfo + ", riskExtendInfo=" + this.riskExtendInfo + ", currency=" + this.currency + ", amount=" + this.amount + ", twoFARequired=" + this.twoFARequired + ", passCodeToken=" + this.passCodeToken + ", addMoneyTxnId=" + this.addMoneyTxnId + ", version=" + this.version + ", mvpa=" + this.mvpa + ", qrCodeId=" + this.qrCodeId + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getQrCodeId() {
        return this.qrCodeId;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mid);
        dest.writeString(this.orderId);
        dest.writeString(this.refId);
        dest.writeInt(this.createNonQRDeepLink ? 1 : 0);
        dest.writeString(this.channelId);
        dest.writeString(this.paymentMode);
        dest.writeString(this.deviceId);
        dest.writeString(this.website);
        dest.writeString(this.requestType);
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
        dest.writeString(this.riskExtendInfo);
        dest.writeString(this.currency);
        dest.writeString(this.amount);
        dest.writeInt(this.twoFARequired ? 1 : 0);
        dest.writeString(this.passCodeToken);
        dest.writeString(this.addMoneyTxnId);
        dest.writeString(this.version);
        dest.writeString(this.mvpa);
        dest.writeString(this.qrCodeId);
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final String getRequestType() {
        return this.requestType;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final boolean getCreateNonQRDeepLink() {
        return this.createNonQRDeepLink;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }
}
