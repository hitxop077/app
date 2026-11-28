package net.one97.paytm.upi.transaction.common.combinationV2;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0087\b\u0018\u0000 62\u00020\u0001:\u00017BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\n\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0017J\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102¨\u00068"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/combinationV2/SenderData;", "Landroid/os/Parcelable;", "", "name", "imageURL", "phoneNumber", "email", "", "kyc", "isUserSilentDebCBChecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "rjljd6i", "(Landroid/os/Parcel;I)V", "dest", "writeToParcel", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "aXYSYCVY", "dUI84", "(Ljava/lang/String;)V", "vo5p9AUA", "getImageURL", "ivfTYNl", "gmzPK", "getPhoneNumber", "oZ7qYn", "zYD7SXW6", "getEmail", "zDWsfFRp", "xINpNt2d", "Ljava/lang/Boolean;", "getKyc", "()Ljava/lang/Boolean;", "osx7Pl0E", "(Ljava/lang/Boolean;)V", "fdmP9GD", "eLbhX59K", "setUserSilentDebCBChecked", "vskcqLTQ", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SenderData implements Parcelable {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public Boolean isUserSilentDebCBChecked;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String phoneNumber;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String imageURL;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public Boolean kyc;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String email;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<SenderData> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final SenderData[] newArray(int i10) {
            return new SenderData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final SenderData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return SenderData.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.combinationV2.SenderData$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(SenderData senderData, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(senderData, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            senderData.rjljd6i(parcel, i10);
        }

        public SenderData eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SenderData(parcel);
        }

        public Companion() {
        }
    }

    public SenderData(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2) {
        this.name = str;
        this.imageURL = str2;
        this.phoneNumber = str3;
        this.email = str4;
        this.kyc = bool;
        this.isUserSilentDebCBChecked = bool2;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final void dUI84(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Boolean getIsUserSilentDebCBChecked() {
        return this.isUserSilentDebCBChecked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SenderData)) {
            return false;
        }
        SenderData senderData = (SenderData) other;
        return Intrinsics.areEqual(this.name, senderData.name) && Intrinsics.areEqual(this.imageURL, senderData.imageURL) && Intrinsics.areEqual(this.phoneNumber, senderData.phoneNumber) && Intrinsics.areEqual(this.email, senderData.email) && Intrinsics.areEqual(this.kyc, senderData.kyc) && Intrinsics.areEqual(this.isUserSilentDebCBChecked, senderData.isUserSilentDebCBChecked);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageURL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.phoneNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.kyc;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isUserSilentDebCBChecked;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final void ivfTYNl(String str) {
        this.imageURL = str;
    }

    public final void oZ7qYn(String str) {
        this.phoneNumber = str;
    }

    public final void osx7Pl0E(Boolean bool) {
        this.kyc = bool;
    }

    public final void rjljd6i(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.imageURL);
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.email);
        parcel.writeValue(this.kyc);
        parcel.writeByte(Intrinsics.areEqual(this.isUserSilentDebCBChecked, Boolean.TRUE) ? (byte) 1 : (byte) 0);
    }

    public String toString() {
        return "SenderData(name=" + this.name + ", imageURL=" + this.imageURL + ", phoneNumber=" + this.phoneNumber + ", email=" + this.email + ", kyc=" + this.kyc + ", isUserSilentDebCBChecked=" + this.isUserSilentDebCBChecked + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    public final void zDWsfFRp(String str) {
        this.email = str;
    }

    public /* synthetic */ SenderData(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : bool2);
    }

    public SenderData(Parcel parcel) {
        this(0 == true ? 1 : 0, null, null, null, null, null, 63, null);
        this.name = parcel != null ? parcel.readString() : null;
        this.imageURL = parcel != null ? parcel.readString() : null;
        this.phoneNumber = parcel != null ? parcel.readString() : null;
        this.email = parcel != null ? parcel.readString() : null;
        Object value = parcel != null ? parcel.readValue(Boolean.TYPE.getClassLoader()) : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        this.kyc = bool == null ? Boolean.FALSE : bool;
        this.isUserSilentDebCBChecked = Boolean.valueOf((parcel != null ? parcel.readByte() : (byte) 0) > 0);
    }
}
