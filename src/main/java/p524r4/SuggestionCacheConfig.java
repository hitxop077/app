package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.H8UuVVi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001!B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000bR\u0011\u0010\u001e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lr4/H8UuVVi;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "expiryEnabled", "", "ttlSeconds", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Long;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;)Lr4/H8UuVVi;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getExpiryEnabled", "Ljava/lang/Long;", "getTtlSeconds", "getEffectiveTtlSeconds", "effectiveTtlSeconds", "isCacheDisabled", "()Z", "Companion", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuggestionCacheConfig implements IJRDataModel {
    public static final int $stable = 0;
    public static final long DEFAULT_TTL_SECONDS = 86400;

    @SerializedName("expiryEnabled")
    private final Boolean expiryEnabled;

    @SerializedName("ttlSeconds")
    private final Long ttlSeconds;

    public SuggestionCacheConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SuggestionCacheConfig copy$default(SuggestionCacheConfig suggestionCacheConfig, Boolean bool, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = suggestionCacheConfig.expiryEnabled;
        }
        if ((i10 & 2) != 0) {
            l10 = suggestionCacheConfig.ttlSeconds;
        }
        return suggestionCacheConfig.copy(bool, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getExpiryEnabled() {
        return this.expiryEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getTtlSeconds() {
        return this.ttlSeconds;
    }

    public final SuggestionCacheConfig copy(Boolean expiryEnabled, Long ttlSeconds) {
        return new SuggestionCacheConfig(expiryEnabled, ttlSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionCacheConfig)) {
            return false;
        }
        SuggestionCacheConfig suggestionCacheConfig = (SuggestionCacheConfig) other;
        return Intrinsics.areEqual(this.expiryEnabled, suggestionCacheConfig.expiryEnabled) && Intrinsics.areEqual(this.ttlSeconds, suggestionCacheConfig.ttlSeconds);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public final Long getEffectiveTtlSeconds() {
        long jLongValue;
        if (!Intrinsics.areEqual(this.expiryEnabled, Boolean.TRUE)) {
            return null;
        }
        Long l10 = this.ttlSeconds;
        if (l10 == null) {
            jLongValue = DEFAULT_TTL_SECONDS;
        } else {
            Long l11 = l10.longValue() >= 0 ? l10 : null;
            if (l11 != null) {
                jLongValue = l11.longValue();
            } else {
                jLongValue = DEFAULT_TTL_SECONDS;
            }
        }
        return Long.valueOf(jLongValue);
    }

    public final Boolean getExpiryEnabled() {
        return this.expiryEnabled;
    }

    public final Long getTtlSeconds() {
        return this.ttlSeconds;
    }

    public int hashCode() {
        Boolean bool = this.expiryEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l10 = this.ttlSeconds;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public final boolean isCacheDisabled() {
        Long effectiveTtlSeconds = getEffectiveTtlSeconds();
        return effectiveTtlSeconds != null && effectiveTtlSeconds.longValue() == 0;
    }

    public String toString() {
        return "SuggestionCacheConfig(expiryEnabled=" + this.expiryEnabled + ", ttlSeconds=" + this.ttlSeconds + ")";
    }

    public SuggestionCacheConfig(Boolean bool, Long l10) {
        this.expiryEnabled = bool;
        this.ttlSeconds = l10;
    }

    public /* synthetic */ SuggestionCacheConfig(Boolean bool, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : l10);
    }
}
