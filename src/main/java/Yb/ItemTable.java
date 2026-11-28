package Yb;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Yb.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"LYb/Bv3FS;", "", "", "id", "", "keyValue", "value", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "zDWsfFRp", "(Ljava/lang/Integer;)V", "aXYSYCVY", "Ljava/lang/String;", "setKeyValue", "(Ljava/lang/String;)V", "eLbhX59K", "setValue", "appmanager_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ItemTable {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("key")
    private String keyValue;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("value")
    private String value;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    public Integer id;

    public ItemTable(Integer num, String keyValue, String value) {
        Intrinsics.checkNotNullParameter(keyValue, "keyValue");
        Intrinsics.checkNotNullParameter(value, "value");
        this.id = num;
        this.keyValue = keyValue;
        this.value = value;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getKeyValue() {
        return this.keyValue;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemTable)) {
            return false;
        }
        ItemTable itemTable = (ItemTable) other;
        return Intrinsics.areEqual(this.id, itemTable.id) && Intrinsics.areEqual(this.keyValue, itemTable.keyValue) && Intrinsics.areEqual(this.value, itemTable.value);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    public int hashCode() {
        Integer num = this.id;
        return ((((num == null ? 0 : num.hashCode()) * 31) + this.keyValue.hashCode()) * 31) + this.value.hashCode();
    }

    public String toString() {
        return "ItemTable(id=" + this.id + ", keyValue=" + this.keyValue + ", value=" + this.value + ")";
    }

    public final void zDWsfFRp(Integer num) {
        this.id = num;
    }

    public /* synthetic */ ItemTable(Integer num, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, str, str2);
    }
}
