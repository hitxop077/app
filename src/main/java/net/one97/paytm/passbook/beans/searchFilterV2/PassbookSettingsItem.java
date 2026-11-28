package net.one97.paytm.passbook.beans.searchFilterV2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0010\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R \u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006!"}, d2 = {"Lnet/one97/paytm/passbook/beans/searchFilterV2/PassbookSettingsItem;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Landroid/os/Parcelable;", "entries", "", "Lnet/one97/paytm/passbook/beans/searchFilterV2/Entry;", "title", "", "sectionItemKey", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getEntries", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getSectionItemKey", "component1", "component2", "component3", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PassbookSettingsItem extends IJRPaytmDataModel implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<PassbookSettingsItem> CREATOR = new MY3jR();

    @SerializedName("entries")
    private final List<Entry> entries;

    @SerializedName("sectionItemKey")
    private final String sectionItemKey;

    @SerializedName("title")
    private final String title;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PassbookSettingsItem[] newArray(int i10) {
            return new PassbookSettingsItem[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PassbookSettingsItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() != 0) {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(parcel.readInt() == 0 ? null : Entry.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PassbookSettingsItem(arrayList, parcel.readString(), parcel.readString());
        }
    }

    public PassbookSettingsItem(List<Entry> list, String str, String str2) {
        this.entries = list;
        this.title = str;
        this.sectionItemKey = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PassbookSettingsItem copy$default(PassbookSettingsItem passbookSettingsItem, List list, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = passbookSettingsItem.entries;
        }
        if ((i10 & 2) != 0) {
            str = passbookSettingsItem.title;
        }
        if ((i10 & 4) != 0) {
            str2 = passbookSettingsItem.sectionItemKey;
        }
        return passbookSettingsItem.copy(list, str, str2);
    }

    public final List<Entry> component1() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSectionItemKey() {
        return this.sectionItemKey;
    }

    public final PassbookSettingsItem copy(List<Entry> entries, String title, String sectionItemKey) {
        return new PassbookSettingsItem(entries, title, sectionItemKey);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassbookSettingsItem)) {
            return false;
        }
        PassbookSettingsItem passbookSettingsItem = (PassbookSettingsItem) other;
        return Intrinsics.areEqual(this.entries, passbookSettingsItem.entries) && Intrinsics.areEqual(this.title, passbookSettingsItem.title) && Intrinsics.areEqual(this.sectionItemKey, passbookSettingsItem.sectionItemKey);
    }

    public final List<Entry> getEntries() {
        return this.entries;
    }

    public final String getSectionItemKey() {
        return this.sectionItemKey;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        List<Entry> list = this.entries;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sectionItemKey;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PassbookSettingsItem(entries=" + this.entries + ", title=" + this.title + ", sectionItemKey=" + this.sectionItemKey + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Entry> list = this.entries;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            for (Entry entry : list) {
                if (entry == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    entry.writeToParcel(dest, flags);
                }
            }
        }
        dest.writeString(this.title);
        dest.writeString(this.sectionItemKey);
    }
}
