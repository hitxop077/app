package net.one97.paytm.postpaymentsdk.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/model/ShareToWhatsAppModel;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/postpaymentsdk/share/model/UserModel;", "userDetails", "Landroid/net/Uri;", "bitmapUri", "", "shareableMsg", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "sourceVertical", "<init>", "(Lnet/one97/paytm/postpaymentsdk/share/model/UserModel;Landroid/net/Uri;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Lnet/one97/paytm/postpaymentsdk/share/model/UserModel;", "zDWsfFRp", "()Lnet/one97/paytm/postpaymentsdk/share/model/UserModel;", "vo5p9AUA", "Landroid/net/Uri;", "eszJ2B0a", "()Landroid/net/Uri;", "gmzPK", "Ljava/lang/String;", "aXYSYCVY", "zYD7SXW6", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "eLbhX59K", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareToWhatsAppModel implements Parcelable {
    public static final Parcelable.Creator<ShareToWhatsAppModel> CREATOR = new MY3jR();
    public static final int xINpNt2d = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String shareableMsg;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final UserModel userDetails;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final Uri bitmapUri;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final PostPaymentSourceVertical sourceVertical;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ShareToWhatsAppModel[] newArray(int i10) {
            return new ShareToWhatsAppModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ShareToWhatsAppModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareToWhatsAppModel(UserModel.CREATOR.createFromParcel(parcel), (Uri) parcel.readParcelable(ShareToWhatsAppModel.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : PostPaymentSourceVertical.CREATOR.createFromParcel(parcel));
        }
    }

    public ShareToWhatsAppModel(UserModel userDetails, Uri uri, String str, PostPaymentSourceVertical postPaymentSourceVertical) {
        Intrinsics.checkNotNullParameter(userDetails, "userDetails");
        this.userDetails = userDetails;
        this.bitmapUri = uri;
        this.shareableMsg = str;
        this.sourceVertical = postPaymentSourceVertical;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getShareableMsg() {
        return this.shareableMsg;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final PostPaymentSourceVertical getSourceVertical() {
        return this.sourceVertical;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareToWhatsAppModel)) {
            return false;
        }
        ShareToWhatsAppModel shareToWhatsAppModel = (ShareToWhatsAppModel) other;
        return Intrinsics.areEqual(this.userDetails, shareToWhatsAppModel.userDetails) && Intrinsics.areEqual(this.bitmapUri, shareToWhatsAppModel.bitmapUri) && Intrinsics.areEqual(this.shareableMsg, shareToWhatsAppModel.shareableMsg) && this.sourceVertical == shareToWhatsAppModel.sourceVertical;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Uri getBitmapUri() {
        return this.bitmapUri;
    }

    public int hashCode() {
        int iHashCode = this.userDetails.hashCode() * 31;
        Uri uri = this.bitmapUri;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        String str = this.shareableMsg;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        PostPaymentSourceVertical postPaymentSourceVertical = this.sourceVertical;
        return iHashCode3 + (postPaymentSourceVertical != null ? postPaymentSourceVertical.hashCode() : 0);
    }

    public String toString() {
        return "ShareToWhatsAppModel(userDetails=" + this.userDetails + ", bitmapUri=" + this.bitmapUri + ", shareableMsg=" + this.shareableMsg + ", sourceVertical=" + this.sourceVertical + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.userDetails.writeToParcel(dest, flags);
        dest.writeParcelable(this.bitmapUri, flags);
        dest.writeString(this.shareableMsg);
        PostPaymentSourceVertical postPaymentSourceVertical = this.sourceVertical;
        if (postPaymentSourceVertical == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            postPaymentSourceVertical.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final UserModel getUserDetails() {
        return this.userDetails;
    }
}
