package com.paytmbank.ppssdk.model;

import M8.GUko5pr;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J)\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003JP\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0003J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0004\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSSFEventsMeta;", "Landroid/os/Parcelable;", "priority", "", "isEncrypted", "", "metaDataMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/HashMap;)V", "getPriority", "()Ljava/lang/Integer;", "setPriority", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "setEncrypted", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMetaDataMap", "()Ljava/util/HashMap;", "setMetaDataMap", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/HashMap;)Lcom/paytmbank/ppssdk/model/BankPPSSFEventsMeta;", "describeContents", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSSFEventsMeta implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSSFEventsMeta> CREATOR = new GUko5pr();
    private Boolean isEncrypted;
    private HashMap<String, String> metaDataMap;
    private Integer priority;

    public BankPPSSFEventsMeta(Integer num, Boolean bool, HashMap<String, String> map) {
        this.priority = num;
        this.isEncrypted = bool;
        this.metaDataMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankPPSSFEventsMeta copy$default(BankPPSSFEventsMeta bankPPSSFEventsMeta, Integer num, Boolean bool, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = bankPPSSFEventsMeta.priority;
        }
        if ((i10 & 2) != 0) {
            bool = bankPPSSFEventsMeta.isEncrypted;
        }
        if ((i10 & 4) != 0) {
            map = bankPPSSFEventsMeta.metaDataMap;
        }
        return bankPPSSFEventsMeta.copy(num, bool, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsEncrypted() {
        return this.isEncrypted;
    }

    public final HashMap<String, String> component3() {
        return this.metaDataMap;
    }

    public final BankPPSSFEventsMeta copy(Integer priority, Boolean isEncrypted, HashMap<String, String> metaDataMap) {
        return new BankPPSSFEventsMeta(priority, isEncrypted, metaDataMap);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSSFEventsMeta)) {
            return false;
        }
        BankPPSSFEventsMeta bankPPSSFEventsMeta = (BankPPSSFEventsMeta) other;
        return Intrinsics.areEqual(this.priority, bankPPSSFEventsMeta.priority) && Intrinsics.areEqual(this.isEncrypted, bankPPSSFEventsMeta.isEncrypted) && Intrinsics.areEqual(this.metaDataMap, bankPPSSFEventsMeta.metaDataMap);
    }

    public final HashMap<String, String> getMetaDataMap() {
        return this.metaDataMap;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public int hashCode() {
        Integer num = this.priority;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.isEncrypted;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        HashMap<String, String> map = this.metaDataMap;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final Boolean isEncrypted() {
        return this.isEncrypted;
    }

    public final void setEncrypted(Boolean bool) {
        this.isEncrypted = bool;
    }

    public final void setMetaDataMap(HashMap<String, String> map) {
        this.metaDataMap = map;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public String toString() {
        return "BankPPSSFEventsMeta(priority=" + this.priority + ", isEncrypted=" + this.isEncrypted + ", metaDataMap=" + this.metaDataMap + ")";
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
        HashMap<String, String> map = this.metaDataMap;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }
}
