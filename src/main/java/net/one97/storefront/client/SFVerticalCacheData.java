package net.one97.storefront.client;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000f\u001a\u00020\u0001J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/client/SFVerticalCacheData;", "", "dataKey", "", "dataValue", "Lnet/one97/storefront/client/SFCacheDataType;", "isPersistent", "", "<init>", "(Ljava/lang/String;Lnet/one97/storefront/client/SFCacheDataType;Z)V", "getDataKey", "()Ljava/lang/String;", "getDataValue", "()Lnet/one97/storefront/client/SFCacheDataType;", "()Z", "getFormattedValue", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SFVerticalCacheData {
    public static final int $stable = 0;
    private final String dataKey;
    private final SFCacheDataType dataValue;
    private final boolean isPersistent;

    public SFVerticalCacheData(String dataKey, SFCacheDataType dataValue, boolean z10) {
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        Intrinsics.checkNotNullParameter(dataValue, "dataValue");
        this.dataKey = dataKey;
        this.dataValue = dataValue;
        this.isPersistent = z10;
    }

    public static /* synthetic */ SFVerticalCacheData copy$default(SFVerticalCacheData sFVerticalCacheData, String str, SFCacheDataType sFCacheDataType, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sFVerticalCacheData.dataKey;
        }
        if ((i10 & 2) != 0) {
            sFCacheDataType = sFVerticalCacheData.dataValue;
        }
        if ((i10 & 4) != 0) {
            z10 = sFVerticalCacheData.isPersistent;
        }
        return sFVerticalCacheData.copy(str, sFCacheDataType, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDataKey() {
        return this.dataKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SFCacheDataType getDataValue() {
        return this.dataValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPersistent() {
        return this.isPersistent;
    }

    public final SFVerticalCacheData copy(String dataKey, SFCacheDataType dataValue, boolean isPersistent) {
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        Intrinsics.checkNotNullParameter(dataValue, "dataValue");
        return new SFVerticalCacheData(dataKey, dataValue, isPersistent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SFVerticalCacheData)) {
            return false;
        }
        SFVerticalCacheData sFVerticalCacheData = (SFVerticalCacheData) other;
        return Intrinsics.areEqual(this.dataKey, sFVerticalCacheData.dataKey) && Intrinsics.areEqual(this.dataValue, sFVerticalCacheData.dataValue) && this.isPersistent == sFVerticalCacheData.isPersistent;
    }

    public final String getDataKey() {
        return this.dataKey;
    }

    public final SFCacheDataType getDataValue() {
        return this.dataValue;
    }

    public final Object getFormattedValue() {
        SFCacheDataType sFCacheDataType = this.dataValue;
        if (sFCacheDataType instanceof SFCacheDataType.BooleanTypeSF) {
            return Boolean.valueOf(((SFCacheDataType.BooleanTypeSF) sFCacheDataType).getValue());
        }
        if (sFCacheDataType instanceof SFCacheDataType.StringTypeSF) {
            return ((SFCacheDataType.StringTypeSF) sFCacheDataType).getValue();
        }
        if (sFCacheDataType instanceof SFCacheDataType.IntTypeSF) {
            return Integer.valueOf(((SFCacheDataType.IntTypeSF) sFCacheDataType).getValue());
        }
        if (sFCacheDataType instanceof SFCacheDataType.FloatTypeSF) {
            return Float.valueOf(((SFCacheDataType.FloatTypeSF) sFCacheDataType).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        return (((this.dataKey.hashCode() * 31) + this.dataValue.hashCode()) * 31) + Boolean.hashCode(this.isPersistent);
    }

    public final boolean isPersistent() {
        return this.isPersistent;
    }

    public String toString() {
        return "SFVerticalCacheData(dataKey=" + this.dataKey + ", dataValue=" + this.dataValue + ", isPersistent=" + this.isPersistent + ")";
    }
}
