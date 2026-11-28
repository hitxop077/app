package net.one97.paytm.deeplink;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u00100\u001a\u0004\u0018\u00010 J\b\u00101\u001a\u0004\u0018\u00010\bJ\b\u00102\u001a\u0004\u0018\u00010\bJ\b\u00103\u001a\u0004\u0018\u00010&J\u0018\u00104\u001a\u0002052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00106\u001a\u000207H\u0017J\b\u00108\u001a\u000207H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/¨\u0006:"}, d2 = {"Lnet/one97/paytm/deeplink/DeepLinkData;", "Landroid/os/Parcelable;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "mOriginalUrl", "", "getMOriginalUrl", "()Ljava/lang/String;", "setMOriginalUrl", "(Ljava/lang/String;)V", "mDeepLinkUrl", "getMDeepLinkUrl", "setMDeepLinkUrl", "mUrlType", "getMUrlType", "setMUrlType", "mFormattedDeeplink", "getMFormattedDeeplink", "setMFormattedDeeplink", "mFormattedUrl", "getMFormattedUrl", "setMFormattedUrl", "mFormattedUrlType", "getMFormattedUrlType", "setMFormattedUrlType", "mFeatureType", "getMFeatureType", "setMFeatureType", "mDeepLinkUri", "Landroid/net/Uri;", "getMDeepLinkUri", "()Landroid/net/Uri;", "setMDeepLinkUri", "(Landroid/net/Uri;)V", "mBundle", "Landroid/os/Bundle;", "getMBundle", "()Landroid/os/Bundle;", "setMBundle", "(Landroid/os/Bundle;)V", "isInternal", "", "()Z", "setInternal", "(Z)V", "getDeepLinkUri", "getUrlType", "getFeatureType", "getPushBundle", "writeToParcel", "", "flags", "", "describeContents", "CREATOR", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeepLinkData implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isInternal;
    private Bundle mBundle;
    private Uri mDeepLinkUri;
    private String mDeepLinkUrl;
    private String mFeatureType;
    private String mFormattedDeeplink;
    private String mFormattedUrl;
    private String mFormattedUrlType;
    private String mOriginalUrl;
    private String mUrlType;

    /* JADX INFO: renamed from: net.one97.paytm.deeplink.DeepLinkData$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/paytm/deeplink/DeepLinkData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lnet/one97/paytm/deeplink/DeepLinkData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lnet/one97/paytm/deeplink/DeepLinkData;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<DeepLinkData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Override // android.os.Parcelable.Creator
        public DeepLinkData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DeepLinkData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DeepLinkData[] newArray(int size) {
            return new DeepLinkData[size];
        }
    }

    public DeepLinkData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: getDeepLinkUri, reason: from getter */
    public final Uri getMDeepLinkUri() {
        return this.mDeepLinkUri;
    }

    /* JADX INFO: renamed from: getFeatureType, reason: from getter */
    public final String getMFeatureType() {
        return this.mFeatureType;
    }

    public final Bundle getMBundle() {
        return this.mBundle;
    }

    public final Uri getMDeepLinkUri() {
        return this.mDeepLinkUri;
    }

    public final String getMDeepLinkUrl() {
        return this.mDeepLinkUrl;
    }

    public final String getMFeatureType() {
        return this.mFeatureType;
    }

    public final String getMFormattedDeeplink() {
        return this.mFormattedDeeplink;
    }

    public final String getMFormattedUrl() {
        return this.mFormattedUrl;
    }

    public final String getMFormattedUrlType() {
        return this.mFormattedUrlType;
    }

    public final String getMOriginalUrl() {
        return this.mOriginalUrl;
    }

    public final String getMUrlType() {
        return this.mUrlType;
    }

    public final Bundle getPushBundle() {
        return this.mBundle;
    }

    public final String getUrlType() {
        return this.mUrlType;
    }

    /* JADX INFO: renamed from: isInternal, reason: from getter */
    public final boolean getIsInternal() {
        return this.isInternal;
    }

    public final void setInternal(boolean z10) {
        this.isInternal = z10;
    }

    public final void setMBundle(Bundle bundle) {
        this.mBundle = bundle;
    }

    public final void setMDeepLinkUri(Uri uri) {
        this.mDeepLinkUri = uri;
    }

    public final void setMDeepLinkUrl(String str) {
        this.mDeepLinkUrl = str;
    }

    public final void setMFeatureType(String str) {
        this.mFeatureType = str;
    }

    public final void setMFormattedDeeplink(String str) {
        this.mFormattedDeeplink = str;
    }

    public final void setMFormattedUrl(String str) {
        this.mFormattedUrl = str;
    }

    public final void setMFormattedUrlType(String str) {
        this.mFormattedUrlType = str;
    }

    public final void setMOriginalUrl(String str) {
        this.mOriginalUrl = str;
    }

    public final void setMUrlType(String str) {
        this.mUrlType = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.mOriginalUrl);
        parcel.writeString(this.mDeepLinkUrl);
        parcel.writeString(this.mUrlType);
        parcel.writeString(this.mFormattedDeeplink);
        parcel.writeString(this.mFormattedUrl);
        parcel.writeString(this.mFormattedUrlType);
        parcel.writeString(this.mFeatureType);
        parcel.writeParcelable(this.mDeepLinkUri, flags);
        parcel.writeBundle(this.mBundle);
        parcel.writeString(String.valueOf(this.isInternal));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeepLinkData(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.mOriginalUrl = parcel.readString();
        this.mDeepLinkUrl = parcel.readString();
        this.mUrlType = parcel.readString();
        this.mFormattedDeeplink = parcel.readString();
        this.mFormattedUrl = parcel.readString();
        this.mFormattedUrlType = parcel.readString();
        this.mFeatureType = parcel.readString();
        this.mDeepLinkUri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.mBundle = parcel.readBundle(Bundle.class.getClassLoader());
        this.isInternal = Boolean.parseBoolean(parcel.readString());
    }
}
