package net.one97.paytm.phoenix.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0003J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006#"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;", "Landroid/os/Parcelable;", "uniqueID", "", "image", "", SFMiYa.UTILITY_KEY_DESCRIPTION, "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getUniqueID", "()I", "setUniqueID", "(I)V", "getImage", "()Ljava/lang/String;", "setImage", "(Ljava/lang/String;)V", "getDescription", "setDescription", "component1", "component2", "component3", "copy", "describeContents", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoenixMenuDialogItems implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<PhoenixMenuDialogItems> CREATOR = new Creator();
    private String description;
    private String image;
    private int uniqueID;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PhoenixMenuDialogItems> {
        @Override // android.os.Parcelable.Creator
        public final PhoenixMenuDialogItems createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhoenixMenuDialogItems(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PhoenixMenuDialogItems[] newArray(int i10) {
            return new PhoenixMenuDialogItems[i10];
        }
    }

    public PhoenixMenuDialogItems(int i10, String str, String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.uniqueID = i10;
        this.image = str;
        this.description = description;
    }

    public static /* synthetic */ PhoenixMenuDialogItems copy$default(PhoenixMenuDialogItems phoenixMenuDialogItems, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = phoenixMenuDialogItems.uniqueID;
        }
        if ((i11 & 2) != 0) {
            str = phoenixMenuDialogItems.image;
        }
        if ((i11 & 4) != 0) {
            str2 = phoenixMenuDialogItems.description;
        }
        return phoenixMenuDialogItems.copy(i10, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUniqueID() {
        return this.uniqueID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final PhoenixMenuDialogItems copy(int uniqueID, String image, String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new PhoenixMenuDialogItems(uniqueID, image, description);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixMenuDialogItems)) {
            return false;
        }
        PhoenixMenuDialogItems phoenixMenuDialogItems = (PhoenixMenuDialogItems) other;
        return this.uniqueID == phoenixMenuDialogItems.uniqueID && Intrinsics.areEqual(this.image, phoenixMenuDialogItems.image) && Intrinsics.areEqual(this.description, phoenixMenuDialogItems.description);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getUniqueID() {
        return this.uniqueID;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.uniqueID) * 31;
        String str = this.image;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.description.hashCode();
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setUniqueID(int i10) {
        this.uniqueID = i10;
    }

    public String toString() {
        return "PhoenixMenuDialogItems(uniqueID=" + this.uniqueID + ", image=" + this.image + ", description=" + this.description + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.uniqueID);
        dest.writeString(this.image);
        dest.writeString(this.description);
    }
}
