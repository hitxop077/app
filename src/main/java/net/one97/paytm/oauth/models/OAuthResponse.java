package net.one97.paytm.oauth.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u000201BE\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\b\u0010,R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b\t\u0010,R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b\n\u0010,¨\u00062"}, d2 = {"Lnet/one97/paytm/oauth/models/OAuthResponse;", "Landroid/os/Parcelable;", "", "accessToken", "mobileNumber", "userName", "userImageUrl", "", "isSignUp", SFMiYa.KEY_IS_PASSWORD_SET, "isPasswordPolicyViolated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getAccessToken", "vo5p9AUA", "getMobileNumber", "gmzPK", "getUserName", "setUserName", "(Ljava/lang/String;)V", "zYD7SXW6", "getUserImageUrl", "setUserImageUrl", "xINpNt2d", "Z", "()Z", "fdmP9GD", "vskcqLTQ", "CREATOR", "AAnYcst", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OAuthResponse implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    @SerializedName(SFMiYa.KEY_IS_PASSWORD_SET)
    private final boolean isPasswordSet;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    @SerializedName("userName")
    private String userName;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    @SerializedName("accessToken")
    private final String AccessToken;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    @SerializedName("mobileNumber")
    private final String mobileNumber;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    @SerializedName("isPasswordPolicyViolated")
    private final boolean isPasswordPolicyViolated;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    @SerializedName("isSignUp")
    private final boolean isSignUp;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    @SerializedName("userImageUrl")
    private String userImageUrl;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.models.OAuthResponse$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public OAuthResponse[] newArray(int i10) {
            return new OAuthResponse[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public OAuthResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OAuthResponse(parcel);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.oauth.models.OAuthResponse$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\b\u0010(\"\u0004\b)\u0010*R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b\t\u0010(\"\u0004\b,\u0010*R\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b\n\u0010(\"\u0004\b.\u0010*¨\u0006/"}, d2 = {"Lnet/one97/paytm/oauth/models/OAuthResponse$MY3jR;", "", "", "accessToken", "mobileNumber", "userName", "userImageUrl", "", "isSignUp", SFMiYa.KEY_IS_PASSWORD_SET, "isPasswordPolicyViolated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "zDWsfFRp", "(Z)Lnet/one97/paytm/oauth/models/OAuthResponse$MY3jR;", "eLbhX59K", "aXYSYCVY", "Lnet/one97/paytm/oauth/models/OAuthResponse;", "eszJ2B0a", "()Lnet/one97/paytm/oauth/models/OAuthResponse;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessToken", "setAccessToken", "(Ljava/lang/String;)V", "getMobileNumber", "setMobileNumber", "getUserName", "setUserName", "getUserImageUrl", "setUserImageUrl", "ivfTYNl", "Z", "()Z", "setSignUp", "(Z)V", "osx7Pl0E", "setPasswordSet", "dUI84", "setPasswordPolicyViolated", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Builder {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("mobileNumber")
        private String mobileNumber;

        /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
        @SerializedName("isPasswordPolicyViolated")
        private boolean isPasswordPolicyViolated;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName("userName")
        private String userName;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("accessToken")
        private String accessToken;

        /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
        @SerializedName("isSignUp")
        private boolean isSignUp;

        /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
        @SerializedName(SFMiYa.KEY_IS_PASSWORD_SET)
        private boolean isPasswordSet;

        /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
        @SerializedName("userImageUrl")
        private String userImageUrl;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(String accessToken, String mobileNumber) {
            this(accessToken, mobileNumber, null, null, false, false, false, 124, null);
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        }

        public final Builder aXYSYCVY(boolean isPasswordPolicyViolated) {
            this.isPasswordPolicyViolated = isPasswordPolicyViolated;
            return this;
        }

        public final Builder eLbhX59K(boolean isPasswordSet) {
            this.isPasswordSet = isPasswordSet;
            return this;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.areEqual(this.accessToken, builder.accessToken) && Intrinsics.areEqual(this.mobileNumber, builder.mobileNumber) && Intrinsics.areEqual(this.userName, builder.userName) && Intrinsics.areEqual(this.userImageUrl, builder.userImageUrl) && this.isSignUp == builder.isSignUp && this.isPasswordSet == builder.isPasswordSet && this.isPasswordPolicyViolated == builder.isPasswordPolicyViolated;
        }

        public final OAuthResponse eszJ2B0a() {
            return new OAuthResponse(this.accessToken, this.mobileNumber, this.userName, this.userImageUrl, this.isSignUp, this.isPasswordSet, this.isPasswordPolicyViolated, null);
        }

        public int hashCode() {
            int iHashCode = ((this.accessToken.hashCode() * 31) + this.mobileNumber.hashCode()) * 31;
            String str = this.userName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.userImageUrl;
            return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSignUp)) * 31) + Boolean.hashCode(this.isPasswordSet)) * 31) + Boolean.hashCode(this.isPasswordPolicyViolated);
        }

        public String toString() {
            return "Builder(accessToken=" + this.accessToken + ", mobileNumber=" + this.mobileNumber + ", userName=" + this.userName + ", userImageUrl=" + this.userImageUrl + ", isSignUp=" + this.isSignUp + ", isPasswordSet=" + this.isPasswordSet + ", isPasswordPolicyViolated=" + this.isPasswordPolicyViolated + ")";
        }

        public final Builder zDWsfFRp(boolean isSignUp) {
            this.isSignUp = isSignUp;
            return this;
        }

        public Builder(String accessToken, String mobileNumber, String str, String str2, boolean z10, boolean z11, boolean z12) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
            this.accessToken = accessToken;
            this.mobileNumber = mobileNumber;
            this.userName = str;
            this.userImageUrl = str2;
            this.isSignUp = z10;
            this.isPasswordSet = z11;
            this.isPasswordPolicyViolated = z12;
        }

        public /* synthetic */ Builder(String str, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? true : z11, (i10 & 64) != 0 ? false : z12);
        }
    }

    public /* synthetic */ OAuthResponse(String str, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, z10, z11, z12);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OAuthResponse)) {
            return false;
        }
        OAuthResponse oAuthResponse = (OAuthResponse) other;
        return Intrinsics.areEqual(this.AccessToken, oAuthResponse.AccessToken) && Intrinsics.areEqual(this.mobileNumber, oAuthResponse.mobileNumber) && Intrinsics.areEqual(this.userName, oAuthResponse.userName) && Intrinsics.areEqual(this.userImageUrl, oAuthResponse.userImageUrl) && this.isSignUp == oAuthResponse.isSignUp && this.isPasswordSet == oAuthResponse.isPasswordSet && this.isPasswordPolicyViolated == oAuthResponse.isPasswordPolicyViolated;
    }

    public int hashCode() {
        int iHashCode = ((this.AccessToken.hashCode() * 31) + this.mobileNumber.hashCode()) * 31;
        String str = this.userName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.userImageUrl;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSignUp)) * 31) + Boolean.hashCode(this.isPasswordSet)) * 31) + Boolean.hashCode(this.isPasswordPolicyViolated);
    }

    public String toString() {
        return "Mobile Number=" + this.mobileNumber + ", AccessToken=" + this.AccessToken + ", isSignUp=" + this.isSignUp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.AccessToken);
        parcel.writeString(this.mobileNumber);
        parcel.writeString(this.userName);
        parcel.writeString(this.userImageUrl);
        parcel.writeByte(this.isSignUp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPasswordSet ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPasswordPolicyViolated ? (byte) 1 : (byte) 0);
    }

    public OAuthResponse(String str, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12) {
        this.AccessToken = str;
        this.mobileNumber = str2;
        this.userName = str3;
        this.userImageUrl = str4;
        this.isSignUp = z10;
        this.isPasswordSet = z11;
        this.isPasswordPolicyViolated = z12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OAuthResponse(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        this(str, string2 == null ? "" : string2, parcel.readString(), parcel.readString(), parcel.readByte() != 0, parcel.readByte() != 0, parcel.readByte() != 0);
    }
}
