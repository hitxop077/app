package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRProductList;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "metaInfo", "Lnet/one97/paytm/recharge/model/v4/CJRMetaInfo;", SFMiYa.UTILITY_KEY_PRODUCTS, "", "Lnet/one97/paytm/recharge/model/v4/CJRProductsItem;", "<init>", "(Lnet/one97/paytm/recharge/model/v4/CJRMetaInfo;Ljava/util/List;)V", "getMetaInfo", "()Lnet/one97/paytm/recharge/model/v4/CJRMetaInfo;", "getProducts", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRProductList extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("metaInfo")
    private final CJRMetaInfo metaInfo;

    @SerializedName(SFMiYa.UTILITY_KEY_PRODUCTS)
    private final List<CJRProductsItem> products;

    public CJRProductList() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRProductList copy$default(CJRProductList cJRProductList, CJRMetaInfo cJRMetaInfo, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cJRMetaInfo = cJRProductList.metaInfo;
        }
        if ((i10 & 2) != 0) {
            list = cJRProductList.products;
        }
        return cJRProductList.copy(cJRMetaInfo, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CJRMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    public final List<CJRProductsItem> component2() {
        return this.products;
    }

    public final CJRProductList copy(CJRMetaInfo metaInfo, List<CJRProductsItem> products) {
        return new CJRProductList(metaInfo, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRProductList)) {
            return false;
        }
        CJRProductList cJRProductList = (CJRProductList) other;
        return Intrinsics.areEqual(this.metaInfo, cJRProductList.metaInfo) && Intrinsics.areEqual(this.products, cJRProductList.products);
    }

    public final CJRMetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    public final List<CJRProductsItem> getProducts() {
        return this.products;
    }

    public int hashCode() {
        CJRMetaInfo cJRMetaInfo = this.metaInfo;
        int iHashCode = (cJRMetaInfo == null ? 0 : cJRMetaInfo.hashCode()) * 31;
        List<CJRProductsItem> list = this.products;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CJRProductList(metaInfo=" + this.metaInfo + ", products=" + this.products + ")";
    }

    public /* synthetic */ CJRProductList(CJRMetaInfo cJRMetaInfo, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : cJRMetaInfo, (i10 & 2) != 0 ? null : list);
    }

    public CJRProductList(CJRMetaInfo cJRMetaInfo, List<CJRProductsItem> list) {
        this.metaInfo = cJRMetaInfo;
        this.products = list;
    }
}
