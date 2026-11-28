package Sb;

import Yb.ItemTable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Sb.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ@\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001fR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010#R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b$\u0010\r\"\u0004\b%\u0010#¨\u0006&"}, d2 = {"LSb/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LSb/AAnYcst;", "metaData", "", "LYb/Bv3FS;", "list", "deletedList", "<init>", "(LSb/AAnYcst;[LYb/Bv3FS;[LYb/Bv3FS;)V", "component1", "()LSb/AAnYcst;", "component2", "()[LYb/Bv3FS;", "component3", "copy", "(LSb/AAnYcst;[LYb/Bv3FS;[LYb/Bv3FS;)LSb/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LSb/AAnYcst;", "getMetaData", "setMetaData", "(LSb/AAnYcst;)V", "[LYb/Bv3FS;", "getList", "setList", "([LYb/Bv3FS;)V", "getDeletedList", "setDeletedList", "appmanager_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Data extends IJRPaytmDataModel {

    @SerializedName("deleted_list")
    private ItemTable[] deletedList;

    @SerializedName("list")
    private ItemTable[] list;

    @SerializedName("meta_data")
    private MetaInfo metaData;

    public Data() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Data copy$default(Data data, MetaInfo metaInfo, ItemTable[] itemTableArr, ItemTable[] itemTableArr2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            metaInfo = data.metaData;
        }
        if ((i10 & 2) != 0) {
            itemTableArr = data.list;
        }
        if ((i10 & 4) != 0) {
            itemTableArr2 = data.deletedList;
        }
        return data.copy(metaInfo, itemTableArr, itemTableArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MetaInfo getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemTable[] getList() {
        return this.list;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ItemTable[] getDeletedList() {
        return this.deletedList;
    }

    public final Data copy(MetaInfo metaData, ItemTable[] list, ItemTable[] deletedList) {
        return new Data(metaData, list, deletedList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Data)) {
            return false;
        }
        Data data = (Data) other;
        return Intrinsics.areEqual(this.metaData, data.metaData) && Intrinsics.areEqual(this.list, data.list) && Intrinsics.areEqual(this.deletedList, data.deletedList);
    }

    public final ItemTable[] getDeletedList() {
        return this.deletedList;
    }

    public final ItemTable[] getList() {
        return this.list;
    }

    public final MetaInfo getMetaData() {
        return this.metaData;
    }

    public int hashCode() {
        MetaInfo metaInfo = this.metaData;
        int iHashCode = (metaInfo == null ? 0 : metaInfo.hashCode()) * 31;
        ItemTable[] itemTableArr = this.list;
        int iHashCode2 = (iHashCode + (itemTableArr == null ? 0 : Arrays.hashCode(itemTableArr))) * 31;
        ItemTable[] itemTableArr2 = this.deletedList;
        return iHashCode2 + (itemTableArr2 != null ? Arrays.hashCode(itemTableArr2) : 0);
    }

    public final void setDeletedList(ItemTable[] itemTableArr) {
        this.deletedList = itemTableArr;
    }

    public final void setList(ItemTable[] itemTableArr) {
        this.list = itemTableArr;
    }

    public final void setMetaData(MetaInfo metaInfo) {
        this.metaData = metaInfo;
    }

    public String toString() {
        return "Data(metaData=" + this.metaData + ", list=" + Arrays.toString(this.list) + ", deletedList=" + Arrays.toString(this.deletedList) + ")";
    }

    public /* synthetic */ Data(MetaInfo metaInfo, ItemTable[] itemTableArr, ItemTable[] itemTableArr2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : metaInfo, (i10 & 2) != 0 ? null : itemTableArr, (i10 & 4) != 0 ? null : itemTableArr2);
    }

    public Data(MetaInfo metaInfo, ItemTable[] itemTableArr, ItemTable[] itemTableArr2) {
        this.metaData = metaInfo;
        this.list = itemTableArr;
        this.deletedList = itemTableArr2;
    }
}
