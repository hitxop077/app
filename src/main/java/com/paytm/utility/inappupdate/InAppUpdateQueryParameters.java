package com.paytm.utility.inappupdate;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u0000 22\u00020\u0001:\u00013BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002H×\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0011H×\u0001¢\u0006\u0004\b\u001a\u0010\u0017J\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH×\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/paytm/utility/inappupdate/InAppUpdateQueryParameters;", "Landroid/os/Parcelable;", "", "featureType", "position", SDKConstants.KEY_UTM_SOURCE_MANDATE, "source", "campaign", "medium", "screenName", "", "skipDefaultUi", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "vo5p9AUA", "aXYSYCVY", "gmzPK", "ivfTYNl", "zYD7SXW6", "getSource", "xINpNt2d", "getCampaign", "fdmP9GD", "getMedium", "vskcqLTQ", "eLbhX59K", "pz7TsV", "Z", "zDWsfFRp", "()Z", "CREATOR", "MY3jR", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InAppUpdateQueryParameters implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public final String medium;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public final String utmSource;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public final String featureType;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public final boolean skipDefaultUi;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public final String position;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public final String screenName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public final String campaign;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public final String source;

    /* JADX INFO: renamed from: com.paytm.utility.inappupdate.InAppUpdateQueryParameters$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public InAppUpdateQueryParameters[] newArray(int i10) {
            return new InAppUpdateQueryParameters[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public InAppUpdateQueryParameters createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InAppUpdateQueryParameters(parcel);
        }

        public Companion() {
        }
    }

    public InAppUpdateQueryParameters(String featureType, String position, String utmSource, String source, String campaign, String medium, String screenName, boolean z10) {
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(utmSource, "utmSource");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.featureType = featureType;
        this.position = position;
        this.utmSource = utmSource;
        this.source = source;
        this.campaign = campaign;
        this.medium = medium;
        this.screenName = screenName;
        this.skipDefaultUi = z10;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InAppUpdateQueryParameters)) {
            return false;
        }
        InAppUpdateQueryParameters inAppUpdateQueryParameters = (InAppUpdateQueryParameters) other;
        return Intrinsics.areEqual(this.featureType, inAppUpdateQueryParameters.featureType) && Intrinsics.areEqual(this.position, inAppUpdateQueryParameters.position) && Intrinsics.areEqual(this.utmSource, inAppUpdateQueryParameters.utmSource) && Intrinsics.areEqual(this.source, inAppUpdateQueryParameters.source) && Intrinsics.areEqual(this.campaign, inAppUpdateQueryParameters.campaign) && Intrinsics.areEqual(this.medium, inAppUpdateQueryParameters.medium) && Intrinsics.areEqual(this.screenName, inAppUpdateQueryParameters.screenName) && this.skipDefaultUi == inAppUpdateQueryParameters.skipDefaultUi;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getFeatureType() {
        return this.featureType;
    }

    public int hashCode() {
        return (((((((((((((this.featureType.hashCode() * 31) + this.position.hashCode()) * 31) + this.utmSource.hashCode()) * 31) + this.source.hashCode()) * 31) + this.campaign.hashCode()) * 31) + this.medium.hashCode()) * 31) + this.screenName.hashCode()) * 31) + Boolean.hashCode(this.skipDefaultUi);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getUtmSource() {
        return this.utmSource;
    }

    public String toString() {
        return "InAppUpdateQueryParameters(featureType=" + this.featureType + ", position=" + this.position + ", utmSource=" + this.utmSource + ", source=" + this.source + ", campaign=" + this.campaign + ", medium=" + this.medium + ", screenName=" + this.screenName + ", skipDefaultUi=" + this.skipDefaultUi + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.featureType);
        parcel.writeString(this.position);
        parcel.writeString(this.utmSource);
        parcel.writeString(this.source);
        parcel.writeString(this.campaign);
        parcel.writeString(this.medium);
        parcel.writeString(this.screenName);
        parcel.writeByte(this.skipDefaultUi ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final boolean getSkipDefaultUi() {
        return this.skipDefaultUi;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InAppUpdateQueryParameters(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String str4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        String str5 = string5 == null ? "" : string5;
        String string6 = parcel.readString();
        String str6 = string6 == null ? "" : string6;
        String string7 = parcel.readString();
        this(str, str2, str3, str4, str5, str6, string7 == null ? "" : string7, parcel.readByte() != 0);
    }
}
