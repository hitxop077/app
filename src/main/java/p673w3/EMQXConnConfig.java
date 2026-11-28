package p673w3;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: w3.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u001e\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J¬\u0001\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b5\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b6\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b7\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b8\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b9\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b:\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b;\u0010\u001aR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b<\u0010\u0016R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\b>\u0010$¨\u0006?"}, d2 = {"Lw3/XbU7b;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "looperIntervalSec", "", "automaticReconnect", "", "automaticReconnectMinDelaySec", "automaticReconnectMaxDelaySec", "keepAliveIntervalSec", "connectionTimeoutSec", "maxReconnectDelayMillis", "cleanStart", "sessionExpiryIntervalSec", "receiveMaximum", "maximumPacketSize", "", "", "customWebSocketHeaders", "<init>", "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/Map;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/Boolean;", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/util/Map;", "copy", "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/Map;)Lw3/XbU7b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getLooperIntervalSec", "Ljava/lang/Boolean;", "getAutomaticReconnect", "Ljava/lang/Integer;", "getAutomaticReconnectMinDelaySec", "getAutomaticReconnectMaxDelaySec", "getKeepAliveIntervalSec", "getConnectionTimeoutSec", "getMaxReconnectDelayMillis", "getCleanStart", "getSessionExpiryIntervalSec", "getReceiveMaximum", "getMaximumPacketSize", "Ljava/util/Map;", "getCustomWebSocketHeaders", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EMQXConnConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("automaticReconnect")
    private final Boolean automaticReconnect;

    @SerializedName("automaticReconnectMaxDelaySec")
    private final Integer automaticReconnectMaxDelaySec;

    @SerializedName("automaticReconnectMinDelaySec")
    private final Integer automaticReconnectMinDelaySec;

    @SerializedName("cleanStart")
    private final Boolean cleanStart;

    @SerializedName("connectionTimeoutSec")
    private final Integer connectionTimeoutSec;

    @SerializedName("customWebSocketHeaders")
    private final Map<String, String> customWebSocketHeaders;

    @SerializedName("keepAliveIntervalSec")
    private final Integer keepAliveIntervalSec;

    @SerializedName("looperIntervalSec")
    private final Long looperIntervalSec;

    @SerializedName("maxReconnectDelayMillis")
    private final Integer maxReconnectDelayMillis;

    @SerializedName("maximumPacketSize")
    private final Long maximumPacketSize;

    @SerializedName("receiveMaximum")
    private final Integer receiveMaximum;

    @SerializedName("sessionExpiryIntervalSec")
    private final Long sessionExpiryIntervalSec;

    public EMQXConnConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EMQXConnConfig copy$default(EMQXConnConfig eMQXConnConfig, Long l10, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Boolean bool2, Long l11, Integer num6, Long l12, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = eMQXConnConfig.looperIntervalSec;
        }
        if ((i10 & 2) != 0) {
            bool = eMQXConnConfig.automaticReconnect;
        }
        if ((i10 & 4) != 0) {
            num = eMQXConnConfig.automaticReconnectMinDelaySec;
        }
        if ((i10 & 8) != 0) {
            num2 = eMQXConnConfig.automaticReconnectMaxDelaySec;
        }
        if ((i10 & 16) != 0) {
            num3 = eMQXConnConfig.keepAliveIntervalSec;
        }
        if ((i10 & 32) != 0) {
            num4 = eMQXConnConfig.connectionTimeoutSec;
        }
        if ((i10 & 64) != 0) {
            num5 = eMQXConnConfig.maxReconnectDelayMillis;
        }
        if ((i10 & 128) != 0) {
            bool2 = eMQXConnConfig.cleanStart;
        }
        if ((i10 & 256) != 0) {
            l11 = eMQXConnConfig.sessionExpiryIntervalSec;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            num6 = eMQXConnConfig.receiveMaximum;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            l12 = eMQXConnConfig.maximumPacketSize;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            map = eMQXConnConfig.customWebSocketHeaders;
        }
        Long l13 = l12;
        Map map2 = map;
        Long l14 = l11;
        Integer num7 = num6;
        Integer num8 = num5;
        Boolean bool3 = bool2;
        Integer num9 = num3;
        Integer num10 = num4;
        return eMQXConnConfig.copy(l10, bool, num, num2, num9, num10, num8, bool3, l14, num7, l13, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getLooperIntervalSec() {
        return this.looperIntervalSec;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getReceiveMaximum() {
        return this.receiveMaximum;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getMaximumPacketSize() {
        return this.maximumPacketSize;
    }

    public final Map<String, String> component12() {
        return this.customWebSocketHeaders;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAutomaticReconnect() {
        return this.automaticReconnect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getAutomaticReconnectMinDelaySec() {
        return this.automaticReconnectMinDelaySec;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAutomaticReconnectMaxDelaySec() {
        return this.automaticReconnectMaxDelaySec;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getKeepAliveIntervalSec() {
        return this.keepAliveIntervalSec;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getConnectionTimeoutSec() {
        return this.connectionTimeoutSec;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxReconnectDelayMillis() {
        return this.maxReconnectDelayMillis;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getCleanStart() {
        return this.cleanStart;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getSessionExpiryIntervalSec() {
        return this.sessionExpiryIntervalSec;
    }

    public final EMQXConnConfig copy(Long looperIntervalSec, Boolean automaticReconnect, Integer automaticReconnectMinDelaySec, Integer automaticReconnectMaxDelaySec, Integer keepAliveIntervalSec, Integer connectionTimeoutSec, Integer maxReconnectDelayMillis, Boolean cleanStart, Long sessionExpiryIntervalSec, Integer receiveMaximum, Long maximumPacketSize, Map<String, String> customWebSocketHeaders) {
        return new EMQXConnConfig(looperIntervalSec, automaticReconnect, automaticReconnectMinDelaySec, automaticReconnectMaxDelaySec, keepAliveIntervalSec, connectionTimeoutSec, maxReconnectDelayMillis, cleanStart, sessionExpiryIntervalSec, receiveMaximum, maximumPacketSize, customWebSocketHeaders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EMQXConnConfig)) {
            return false;
        }
        EMQXConnConfig eMQXConnConfig = (EMQXConnConfig) other;
        return Intrinsics.areEqual(this.looperIntervalSec, eMQXConnConfig.looperIntervalSec) && Intrinsics.areEqual(this.automaticReconnect, eMQXConnConfig.automaticReconnect) && Intrinsics.areEqual(this.automaticReconnectMinDelaySec, eMQXConnConfig.automaticReconnectMinDelaySec) && Intrinsics.areEqual(this.automaticReconnectMaxDelaySec, eMQXConnConfig.automaticReconnectMaxDelaySec) && Intrinsics.areEqual(this.keepAliveIntervalSec, eMQXConnConfig.keepAliveIntervalSec) && Intrinsics.areEqual(this.connectionTimeoutSec, eMQXConnConfig.connectionTimeoutSec) && Intrinsics.areEqual(this.maxReconnectDelayMillis, eMQXConnConfig.maxReconnectDelayMillis) && Intrinsics.areEqual(this.cleanStart, eMQXConnConfig.cleanStart) && Intrinsics.areEqual(this.sessionExpiryIntervalSec, eMQXConnConfig.sessionExpiryIntervalSec) && Intrinsics.areEqual(this.receiveMaximum, eMQXConnConfig.receiveMaximum) && Intrinsics.areEqual(this.maximumPacketSize, eMQXConnConfig.maximumPacketSize) && Intrinsics.areEqual(this.customWebSocketHeaders, eMQXConnConfig.customWebSocketHeaders);
    }

    public final Boolean getAutomaticReconnect() {
        return this.automaticReconnect;
    }

    public final Integer getAutomaticReconnectMaxDelaySec() {
        return this.automaticReconnectMaxDelaySec;
    }

    public final Integer getAutomaticReconnectMinDelaySec() {
        return this.automaticReconnectMinDelaySec;
    }

    public final Boolean getCleanStart() {
        return this.cleanStart;
    }

    public final Integer getConnectionTimeoutSec() {
        return this.connectionTimeoutSec;
    }

    public final Map<String, String> getCustomWebSocketHeaders() {
        return this.customWebSocketHeaders;
    }

    public final Integer getKeepAliveIntervalSec() {
        return this.keepAliveIntervalSec;
    }

    public final Long getLooperIntervalSec() {
        return this.looperIntervalSec;
    }

    public final Integer getMaxReconnectDelayMillis() {
        return this.maxReconnectDelayMillis;
    }

    public final Long getMaximumPacketSize() {
        return this.maximumPacketSize;
    }

    public final Integer getReceiveMaximum() {
        return this.receiveMaximum;
    }

    public final Long getSessionExpiryIntervalSec() {
        return this.sessionExpiryIntervalSec;
    }

    public int hashCode() {
        Long l10 = this.looperIntervalSec;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Boolean bool = this.automaticReconnect;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.automaticReconnectMinDelaySec;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.automaticReconnectMaxDelaySec;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.keepAliveIntervalSec;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.connectionTimeoutSec;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.maxReconnectDelayMillis;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool2 = this.cleanStart;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l11 = this.sessionExpiryIntervalSec;
        int iHashCode9 = (iHashCode8 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num6 = this.receiveMaximum;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l12 = this.maximumPacketSize;
        int iHashCode11 = (iHashCode10 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Map<String, String> map = this.customWebSocketHeaders;
        return iHashCode11 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "EMQXConnConfig(looperIntervalSec=" + this.looperIntervalSec + ", automaticReconnect=" + this.automaticReconnect + ", automaticReconnectMinDelaySec=" + this.automaticReconnectMinDelaySec + ", automaticReconnectMaxDelaySec=" + this.automaticReconnectMaxDelaySec + ", keepAliveIntervalSec=" + this.keepAliveIntervalSec + ", connectionTimeoutSec=" + this.connectionTimeoutSec + ", maxReconnectDelayMillis=" + this.maxReconnectDelayMillis + ", cleanStart=" + this.cleanStart + ", sessionExpiryIntervalSec=" + this.sessionExpiryIntervalSec + ", receiveMaximum=" + this.receiveMaximum + ", maximumPacketSize=" + this.maximumPacketSize + ", customWebSocketHeaders=" + this.customWebSocketHeaders + ")";
    }

    public EMQXConnConfig(Long l10, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Boolean bool2, Long l11, Integer num6, Long l12, Map<String, String> map) {
        this.looperIntervalSec = l10;
        this.automaticReconnect = bool;
        this.automaticReconnectMinDelaySec = num;
        this.automaticReconnectMaxDelaySec = num2;
        this.keepAliveIntervalSec = num3;
        this.connectionTimeoutSec = num4;
        this.maxReconnectDelayMillis = num5;
        this.cleanStart = bool2;
        this.sessionExpiryIntervalSec = l11;
        this.receiveMaximum = num6;
        this.maximumPacketSize = l12;
        this.customWebSocketHeaders = map;
    }

    public /* synthetic */ EMQXConnConfig(Long l10, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Boolean bool2, Long l11, Integer num6, Long l12, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2, (i10 & 16) != 0 ? null : num3, (i10 & 32) != 0 ? null : num4, (i10 & 64) != 0 ? null : num5, (i10 & 128) != 0 ? null : bool2, (i10 & 256) != 0 ? null : l11, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num6, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l12, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : map);
    }
}
