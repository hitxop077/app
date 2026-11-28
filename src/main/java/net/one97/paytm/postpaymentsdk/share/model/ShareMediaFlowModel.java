package net.one97.paytm.postpaymentsdk.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u001a\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010(\u001a\u0004\b+\u0010!\"\u0004\b,\u0010-R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b5\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b9\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b;\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010(\u001a\u0004\b=\u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010AR%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u0010(\u001a\u0004\bM\u0010!¨\u0006N"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/model/ShareMediaFlowModel;", "Landroid/os/Parcelable;", "", "userName", "userPhone", "Landroid/net/Uri;", "shareBitmapUri", "originalBitmapUri", "profileImgUrl", "profileImgBgColor", "shareableMsg", "chooserTitle", "chooserSubject", "", "isSelfTransfer", "isNormalFlow", "Lkotlin/Pair;", "statusAndError", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "sourceVertical", "profileImgTextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/Pair;Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "zPJpxWz", "vo5p9AUA", "qLLw0g", "setUserPhone", "(Ljava/lang/String;)V", "gmzPK", "Landroid/net/Uri;", "dUI84", "()Landroid/net/Uri;", "zYD7SXW6", "eLbhX59K", "xINpNt2d", "osx7Pl0E", "fdmP9GD", "zDWsfFRp", "vskcqLTQ", "oZ7qYn", "pz7TsV", "aXYSYCVY", "dNE3s", "eszJ2B0a", "i2VlO", "Z", "uTIfLNK0", "()Z", "zigsCJW", "q1ORKN", "ca3iT", "Lkotlin/Pair;", "getStatusAndError", "()Lkotlin/Pair;", "bBHqyf", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "rjljd6i", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "xnFvJEz", "ivfTYNl", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareMediaFlowModel implements Parcelable {
    public static final Parcelable.Creator<ShareMediaFlowModel> CREATOR = new MY3jR();
    public static final int cOkM2 = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata and from toString */
    public final PostPaymentSourceVertical sourceVertical;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public final Pair statusAndError;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public final String chooserSubject;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String profileImgBgColor;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final Uri shareBitmapUri;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public final boolean isSelfTransfer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String userName;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final String chooserTitle;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String userPhone;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String shareableMsg;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String profileImgUrl;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata and from toString */
    public final String profileImgTextColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final Uri originalBitmapUri;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public final boolean isNormalFlow;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ShareMediaFlowModel[] newArray(int i10) {
            return new ShareMediaFlowModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ShareMediaFlowModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Uri uri = (Uri) parcel.readParcelable(ShareMediaFlowModel.class.getClassLoader());
            Uri uri2 = (Uri) parcel.readParcelable(ShareMediaFlowModel.class.getClassLoader());
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            boolean z10 = false;
            if (parcel.readInt() != 0) {
                z10 = true;
            }
            return new ShareMediaFlowModel(string, string2, uri, uri2, string3, string4, string5, string6, string7, z10, parcel.readInt() != 0, (Pair) parcel.readSerializable(), parcel.readInt() == 0 ? null : PostPaymentSourceVertical.CREATOR.createFromParcel(parcel), parcel.readString());
        }
    }

    public ShareMediaFlowModel(String str, String str2, Uri uri, Uri uri2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, Pair pair, PostPaymentSourceVertical postPaymentSourceVertical, String str8) {
        this.userName = str;
        this.userPhone = str2;
        this.shareBitmapUri = uri;
        this.originalBitmapUri = uri2;
        this.profileImgUrl = str3;
        this.profileImgBgColor = str4;
        this.shareableMsg = str5;
        this.chooserTitle = str6;
        this.chooserSubject = str7;
        this.isSelfTransfer = z10;
        this.isNormalFlow = z11;
        this.statusAndError = pair;
        this.sourceVertical = postPaymentSourceVertical;
        this.profileImgTextColor = str8;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getChooserTitle() {
        return this.chooserTitle;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Uri getShareBitmapUri() {
        return this.shareBitmapUri;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Uri getOriginalBitmapUri() {
        return this.originalBitmapUri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareMediaFlowModel)) {
            return false;
        }
        ShareMediaFlowModel shareMediaFlowModel = (ShareMediaFlowModel) other;
        return Intrinsics.areEqual(this.userName, shareMediaFlowModel.userName) && Intrinsics.areEqual(this.userPhone, shareMediaFlowModel.userPhone) && Intrinsics.areEqual(this.shareBitmapUri, shareMediaFlowModel.shareBitmapUri) && Intrinsics.areEqual(this.originalBitmapUri, shareMediaFlowModel.originalBitmapUri) && Intrinsics.areEqual(this.profileImgUrl, shareMediaFlowModel.profileImgUrl) && Intrinsics.areEqual(this.profileImgBgColor, shareMediaFlowModel.profileImgBgColor) && Intrinsics.areEqual(this.shareableMsg, shareMediaFlowModel.shareableMsg) && Intrinsics.areEqual(this.chooserTitle, shareMediaFlowModel.chooserTitle) && Intrinsics.areEqual(this.chooserSubject, shareMediaFlowModel.chooserSubject) && this.isSelfTransfer == shareMediaFlowModel.isSelfTransfer && this.isNormalFlow == shareMediaFlowModel.isNormalFlow && Intrinsics.areEqual(this.statusAndError, shareMediaFlowModel.statusAndError) && this.sourceVertical == shareMediaFlowModel.sourceVertical && Intrinsics.areEqual(this.profileImgTextColor, shareMediaFlowModel.profileImgTextColor);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getChooserSubject() {
        return this.chooserSubject;
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userPhone;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Uri uri = this.shareBitmapUri;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.originalBitmapUri;
        int iHashCode4 = (iHashCode3 + (uri2 == null ? 0 : uri2.hashCode())) * 31;
        String str3 = this.profileImgUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.profileImgBgColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.shareableMsg;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.chooserTitle;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.chooserSubject;
        int iHashCode9 = (((((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.isSelfTransfer)) * 31) + Boolean.hashCode(this.isNormalFlow)) * 31;
        Pair pair = this.statusAndError;
        int iHashCode10 = (iHashCode9 + (pair == null ? 0 : pair.hashCode())) * 31;
        PostPaymentSourceVertical postPaymentSourceVertical = this.sourceVertical;
        int iHashCode11 = (iHashCode10 + (postPaymentSourceVertical == null ? 0 : postPaymentSourceVertical.hashCode())) * 31;
        String str8 = this.profileImgTextColor;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getProfileImgTextColor() {
        return this.profileImgTextColor;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getShareableMsg() {
        return this.shareableMsg;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getProfileImgUrl() {
        return this.profileImgUrl;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final boolean getIsNormalFlow() {
        return this.isNormalFlow;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getUserPhone() {
        return this.userPhone;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final PostPaymentSourceVertical getSourceVertical() {
        return this.sourceVertical;
    }

    public String toString() {
        return "ShareMediaFlowModel(userName=" + this.userName + ", userPhone=" + this.userPhone + ", shareBitmapUri=" + this.shareBitmapUri + ", originalBitmapUri=" + this.originalBitmapUri + ", profileImgUrl=" + this.profileImgUrl + ", profileImgBgColor=" + this.profileImgBgColor + ", shareableMsg=" + this.shareableMsg + ", chooserTitle=" + this.chooserTitle + ", chooserSubject=" + this.chooserSubject + ", isSelfTransfer=" + this.isSelfTransfer + ", isNormalFlow=" + this.isNormalFlow + ", statusAndError=" + this.statusAndError + ", sourceVertical=" + this.sourceVertical + ", profileImgTextColor=" + this.profileImgTextColor + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.userName);
        dest.writeString(this.userPhone);
        dest.writeParcelable(this.shareBitmapUri, flags);
        dest.writeParcelable(this.originalBitmapUri, flags);
        dest.writeString(this.profileImgUrl);
        dest.writeString(this.profileImgBgColor);
        dest.writeString(this.shareableMsg);
        dest.writeString(this.chooserTitle);
        dest.writeString(this.chooserSubject);
        dest.writeInt(this.isSelfTransfer ? 1 : 0);
        dest.writeInt(this.isNormalFlow ? 1 : 0);
        dest.writeSerializable(this.statusAndError);
        PostPaymentSourceVertical postPaymentSourceVertical = this.sourceVertical;
        if (postPaymentSourceVertical == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            postPaymentSourceVertical.writeToParcel(dest, flags);
        }
        dest.writeString(this.profileImgTextColor);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getProfileImgBgColor() {
        return this.profileImgBgColor;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    public /* synthetic */ ShareMediaFlowModel(String str, String str2, Uri uri, Uri uri2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, Pair pair, PostPaymentSourceVertical postPaymentSourceVertical, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, uri, uri2, (i10 & 16) != 0 ? "" : str3, str4, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? "" : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : pair, postPaymentSourceVertical, str8);
    }
}
