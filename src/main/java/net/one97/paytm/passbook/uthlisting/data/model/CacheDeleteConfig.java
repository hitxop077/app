package net.one97.paytm.passbook.uthlisting.data.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p202gi.Memory;
import p202gi.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/data/model/CacheDeleteConfig;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lgi/MY3jR;", "memory", "Lgi/AAnYcst;", "count", "", "cacheRemovalTTL", "<init>", "(Lgi/MY3jR;Lgi/AAnYcst;I)V", "component1", "()Lgi/MY3jR;", "component2", "()Lgi/AAnYcst;", "component3", "()I", "copy", "(Lgi/MY3jR;Lgi/AAnYcst;I)Lnet/one97/paytm/passbook/uthlisting/data/model/CacheDeleteConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lgi/MY3jR;", "getMemory", "Lgi/AAnYcst;", "getCount", "I", "getCacheRemovalTTL", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CacheDeleteConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("cacheRemovalTTL")
    private final int cacheRemovalTTL;

    @SerializedName("count")
    private final Range count;

    @SerializedName("memory")
    private final Memory memory;

    public CacheDeleteConfig(Memory memory, Range count, int i10) {
        Intrinsics.checkNotNullParameter(memory, "memory");
        Intrinsics.checkNotNullParameter(count, "count");
        this.memory = memory;
        this.count = count;
        this.cacheRemovalTTL = i10;
    }

    public static /* synthetic */ CacheDeleteConfig copy$default(CacheDeleteConfig cacheDeleteConfig, Memory memory, Range range, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            memory = cacheDeleteConfig.memory;
        }
        if ((i11 & 2) != 0) {
            range = cacheDeleteConfig.count;
        }
        if ((i11 & 4) != 0) {
            i10 = cacheDeleteConfig.cacheRemovalTTL;
        }
        return cacheDeleteConfig.copy(memory, range, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Memory getMemory() {
        return this.memory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Range getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCacheRemovalTTL() {
        return this.cacheRemovalTTL;
    }

    public final CacheDeleteConfig copy(Memory memory, Range count, int cacheRemovalTTL) {
        Intrinsics.checkNotNullParameter(memory, "memory");
        Intrinsics.checkNotNullParameter(count, "count");
        return new CacheDeleteConfig(memory, count, cacheRemovalTTL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheDeleteConfig)) {
            return false;
        }
        CacheDeleteConfig cacheDeleteConfig = (CacheDeleteConfig) other;
        return Intrinsics.areEqual(this.memory, cacheDeleteConfig.memory) && Intrinsics.areEqual(this.count, cacheDeleteConfig.count) && this.cacheRemovalTTL == cacheDeleteConfig.cacheRemovalTTL;
    }

    public final int getCacheRemovalTTL() {
        return this.cacheRemovalTTL;
    }

    public final Range getCount() {
        return this.count;
    }

    public final Memory getMemory() {
        return this.memory;
    }

    public int hashCode() {
        return (((this.memory.hashCode() * 31) + this.count.hashCode()) * 31) + Integer.hashCode(this.cacheRemovalTTL);
    }

    public String toString() {
        return "CacheDeleteConfig(memory=" + this.memory + ", count=" + this.count + ", cacheRemovalTTL=" + this.cacheRemovalTTL + ")";
    }
}
