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
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rR \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientDetails;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Landroid/os/Parcelable;", "clientUPI", "Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientFilter;", "<init>", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientFilter;)V", "getClientUPI", "()Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientFilter;", "setClientUPI", "component1", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ClientDetails extends IJRPaytmDataModel implements Parcelable {

    @SerializedName("UPI")
    private ClientFilter clientUPI;
    public static final Parcelable.Creator<ClientDetails> CREATOR = new MY3jR();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ClientDetails[] newArray(int i10) {
            return new ClientDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ClientDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ClientDetails(parcel.readInt() == 0 ? null : ClientFilter.CREATOR.createFromParcel(parcel));
        }
    }

    public ClientDetails() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ClientDetails copy$default(ClientDetails clientDetails, ClientFilter clientFilter, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            clientFilter = clientDetails.clientUPI;
        }
        return clientDetails.copy(clientFilter);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClientFilter getClientUPI() {
        return this.clientUPI;
    }

    public final ClientDetails copy(ClientFilter clientUPI) {
        return new ClientDetails(clientUPI);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ClientDetails) && Intrinsics.areEqual(this.clientUPI, ((ClientDetails) other).clientUPI);
    }

    public final ClientFilter getClientUPI() {
        return this.clientUPI;
    }

    public int hashCode() {
        ClientFilter clientFilter = this.clientUPI;
        if (clientFilter == null) {
            return 0;
        }
        return clientFilter.hashCode();
    }

    public final void setClientUPI(ClientFilter clientFilter) {
        this.clientUPI = clientFilter;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ClientFilter clientFilter = this.clientUPI;
        if (clientFilter == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            clientFilter.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ ClientDetails(ClientFilter clientFilter, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : clientFilter);
    }

    public String toString() {
        return gVZkz.FmOAMhSLGJnbM + this.clientUPI + ")";
    }

    public ClientDetails(ClientFilter clientFilter) {
        this.clientUPI = clientFilter;
    }
}
