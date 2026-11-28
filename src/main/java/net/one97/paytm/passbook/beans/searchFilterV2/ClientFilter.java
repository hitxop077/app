package net.one97.paytm.passbook.beans.searchFilterV2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0005\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientFilter;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Landroid/os/Parcelable;", "clientName", "", "isActive", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getClientName", "()Ljava/lang/String;", "setClientName", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setActive", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientFilter;", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ClientFilter extends IJRPaytmDataModel implements Parcelable {

    @SerializedName("clientName")
    private String clientName;

    @SerializedName("isActive")
    private Boolean isActive;
    public static final Parcelable.Creator<ClientFilter> CREATOR = new MY3jR();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ClientFilter[] newArray(int i10) {
            return new ClientFilter[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ClientFilter createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ClientFilter(string, boolValueOf);
        }
    }

    public ClientFilter() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ClientFilter copy$default(ClientFilter clientFilter, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = clientFilter.clientName;
        }
        if ((i10 & 2) != 0) {
            bool = clientFilter.isActive;
        }
        return clientFilter.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientName() {
        return this.clientName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsActive() {
        return this.isActive;
    }

    public final ClientFilter copy(String clientName, Boolean isActive) {
        return new ClientFilter(clientName, isActive);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientFilter)) {
            return false;
        }
        ClientFilter clientFilter = (ClientFilter) other;
        return Intrinsics.areEqual(this.clientName, clientFilter.clientName) && Intrinsics.areEqual(this.isActive, clientFilter.isActive);
    }

    public final String getClientName() {
        return this.clientName;
    }

    public int hashCode() {
        String str = this.clientName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isActive;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isActive() {
        return this.isActive;
    }

    public final void setActive(Boolean bool) {
        this.isActive = bool;
    }

    public final void setClientName(String str) {
        this.clientName = str;
    }

    public String toString() {
        return "ClientFilter(clientName=" + this.clientName + ", isActive=" + this.isActive + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.clientName);
        Boolean bool = this.isActive;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ ClientFilter(String str, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool);
    }

    public ClientFilter(String str, Boolean bool) {
        this.clientName = str;
        this.isActive = bool;
    }
}
