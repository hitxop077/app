package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u001f¨\u0006,"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateItemList;", "Landroid/os/Parcelable;", "", "title", "value", "subTitle", "logo", "defaultLogo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "zDWsfFRp", "setTitle", "(Ljava/lang/String;)V", "vo5p9AUA", "ivfTYNl", "setValue", "gmzPK", "eLbhX59K", "setSubTitle", "zYD7SXW6", "aXYSYCVY", "setLogo", "xINpNt2d", "eszJ2B0a", "setDefaultLogo", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostPaymentMandateItemList implements Parcelable {
    public static final Parcelable.Creator<PostPaymentMandateItemList> CREATOR = new MY3jR();
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String subTitle;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String value;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String defaultLogo;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String logo;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PostPaymentMandateItemList[] newArray(int i10) {
            return new PostPaymentMandateItemList[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PostPaymentMandateItemList createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PostPaymentMandateItemList(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public PostPaymentMandateItemList(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.value = str2;
        this.subTitle = str3;
        this.logo = str4;
        this.defaultLogo = str5;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPaymentMandateItemList)) {
            return false;
        }
        PostPaymentMandateItemList postPaymentMandateItemList = (PostPaymentMandateItemList) other;
        return Intrinsics.areEqual(this.title, postPaymentMandateItemList.title) && Intrinsics.areEqual(this.value, postPaymentMandateItemList.value) && Intrinsics.areEqual(this.subTitle, postPaymentMandateItemList.subTitle) && Intrinsics.areEqual(this.logo, postPaymentMandateItemList.logo) && Intrinsics.areEqual(this.defaultLogo, postPaymentMandateItemList.defaultLogo);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getDefaultLogo() {
        return this.defaultLogo;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.defaultLogo;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public String toString() {
        return "PostPaymentMandateItemList(title=" + this.title + ", value=" + this.value + ", subTitle=" + this.subTitle + ", logo=" + this.logo + ", defaultLogo=" + this.defaultLogo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.value);
        dest.writeString(this.subTitle);
        dest.writeString(this.logo);
        dest.writeString(this.defaultLogo);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getTitle() {
        return this.title;
    }
}
