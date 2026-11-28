package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012&\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&RB\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/StoreFrontEventsMeta;", "Landroid/os/Parcelable;", "", "priority", "", "isEncrypted", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "metaDataMap", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/HashMap;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/Integer;", "aXYSYCVY", "()Ljava/lang/Integer;", "setPriority", "(Ljava/lang/Integer;)V", "vo5p9AUA", "Ljava/lang/Boolean;", "eLbhX59K", "()Ljava/lang/Boolean;", "setEncrypted", "(Ljava/lang/Boolean;)V", "gmzPK", "Ljava/util/HashMap;", "eszJ2B0a", "()Ljava/util/HashMap;", "setMetaDataMap", "(Ljava/util/HashMap;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StoreFrontEventsMeta implements Parcelable {
    public static final Parcelable.Creator<StoreFrontEventsMeta> CREATOR = new MY3jR();
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public HashMap metaDataMap;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public Integer priority;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public Boolean isEncrypted;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final StoreFrontEventsMeta[] newArray(int i10) {
            return new StoreFrontEventsMeta[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final StoreFrontEventsMeta createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            HashMap map = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() != 0) {
                int i10 = parcel.readInt();
                HashMap map2 = new HashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    map2.put(parcel.readString(), parcel.readString());
                }
                map = map2;
            }
            return new StoreFrontEventsMeta(numValueOf, boolValueOf, map);
        }
    }

    public StoreFrontEventsMeta(Integer num, Boolean bool, HashMap map) {
        this.priority = num;
        this.isEncrypted = bool;
        this.metaDataMap = map;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Boolean getIsEncrypted() {
        return this.isEncrypted;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreFrontEventsMeta)) {
            return false;
        }
        StoreFrontEventsMeta storeFrontEventsMeta = (StoreFrontEventsMeta) other;
        return Intrinsics.areEqual(this.priority, storeFrontEventsMeta.priority) && Intrinsics.areEqual(this.isEncrypted, storeFrontEventsMeta.isEncrypted) && Intrinsics.areEqual(this.metaDataMap, storeFrontEventsMeta.metaDataMap);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final HashMap getMetaDataMap() {
        return this.metaDataMap;
    }

    public int hashCode() {
        Integer num = this.priority;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.isEncrypted;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        HashMap map = this.metaDataMap;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "StoreFrontEventsMeta(priority=" + this.priority + ", isEncrypted=" + this.isEncrypted + ", metaDataMap=" + this.metaDataMap + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.priority;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.isEncrypted;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        HashMap map = this.metaDataMap;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            dest.writeString((String) entry.getKey());
            dest.writeString((String) entry.getValue());
        }
    }
}
