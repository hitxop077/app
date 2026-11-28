package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/Contacts;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "isContactSyncWithServer", "", "contacts", "", "Lnet/one97/paytm/common/entity/wallet/ContactInfo;", "<init>", "(ZLjava/util/List;)V", "()Z", "setContactSyncWithServer", "(Z)V", "getContacts", "()Ljava/util/List;", "setContacts", "(Ljava/util/List;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Contacts implements IJRDataModel {

    @SerializedName("contacts")
    private List<ContactInfo> contacts;

    @SerializedName("isContactSyncWithServer")
    private boolean isContactSyncWithServer;

    public Contacts(boolean z10, List<ContactInfo> list) {
        this.isContactSyncWithServer = z10;
        this.contacts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Contacts copy$default(Contacts contacts, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = contacts.isContactSyncWithServer;
        }
        if ((i10 & 2) != 0) {
            list = contacts.contacts;
        }
        return contacts.copy(z10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsContactSyncWithServer() {
        return this.isContactSyncWithServer;
    }

    public final List<ContactInfo> component2() {
        return this.contacts;
    }

    public final Contacts copy(boolean isContactSyncWithServer, List<ContactInfo> contacts) {
        return new Contacts(isContactSyncWithServer, contacts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contacts)) {
            return false;
        }
        Contacts contacts = (Contacts) other;
        return this.isContactSyncWithServer == contacts.isContactSyncWithServer && Intrinsics.areEqual(this.contacts, contacts.contacts);
    }

    public final List<ContactInfo> getContacts() {
        return this.contacts;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isContactSyncWithServer) * 31;
        List<ContactInfo> list = this.contacts;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final boolean isContactSyncWithServer() {
        return this.isContactSyncWithServer;
    }

    public final void setContactSyncWithServer(boolean z10) {
        this.isContactSyncWithServer = z10;
    }

    public final void setContacts(List<ContactInfo> list) {
        this.contacts = list;
    }

    public String toString() {
        return "Contacts(isContactSyncWithServer=" + this.isContactSyncWithServer + ", contacts=" + this.contacts + ")";
    }
}
