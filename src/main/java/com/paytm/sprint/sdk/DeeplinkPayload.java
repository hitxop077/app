package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0083\b\u0018\u0000 82\u00020\u0001:\u000298B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\n\u0010\u000bBO\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003¢\u0006\u0004\b \u0010!JH\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b$\u0010\u001fJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b1\u0010.\u001a\u0004\b0\u0010\u001dR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00102\u0012\u0004\b4\u0010.\u001a\u0004\b3\u0010\u001fR,\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00105\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010!¨\u0006:"}, d2 = {"Lcom/paytm/sprint/sdk/DeeplinkPayload;", "", "Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "l", "Lcom/paytm/sprint/sdk/DeeplinkDataConfig;", "d", "", "t", "", "p", "<init>", "(Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;Lcom/paytm/sprint/sdk/DeeplinkDataConfig;Ljava/lang/String;Ljava/util/Map;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILcom/paytm/sprint/sdk/DeeplinkLayoutConfig;Lcom/paytm/sprint/sdk/DeeplinkDataConfig;Ljava/lang/String;Ljava/util/Map;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/DeeplinkPayload;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "component2", "()Lcom/paytm/sprint/sdk/DeeplinkDataConfig;", "component3", "()Ljava/lang/String;", "component4", "()Ljava/util/Map;", "copy", "(Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;Lcom/paytm/sprint/sdk/DeeplinkDataConfig;Ljava/lang/String;Ljava/util/Map;)Lcom/paytm/sprint/sdk/DeeplinkPayload;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "getL", "getL$annotations", "()V", "Lcom/paytm/sprint/sdk/DeeplinkDataConfig;", "getD", "getD$annotations", "Ljava/lang/String;", "getT", "getT$annotations", "Ljava/util/Map;", "getP", "getP$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class DeeplinkPayload {
    private static final p739yb.AAnYcst[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DeeplinkDataConfig d;
    private final DeeplinkLayoutConfig l;
    private final Map<String, String> p;
    private final String t;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/DeeplinkPayload$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/DeeplinkPayload;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return DeeplinkPayload$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Cb.HUwff hUwff = Cb.HUwff.eszJ2B0a;
        $childSerializers = new p739yb.AAnYcst[]{null, null, null, new Cb.QChIE25g(hUwff, hUwff)};
    }

    public /* synthetic */ DeeplinkPayload(int i10, DeeplinkLayoutConfig deeplinkLayoutConfig, DeeplinkDataConfig deeplinkDataConfig, String str, Map map, Cb.FjjWA4N fjjWA4N) {
        if (1 != (i10 & 1)) {
            Cb.Q5YIo.eszJ2B0a(i10, 1, DeeplinkPayload$$serializer.INSTANCE.getDescriptor());
        }
        this.l = deeplinkLayoutConfig;
        if ((i10 & 2) == 0) {
            this.d = null;
        } else {
            this.d = deeplinkDataConfig;
        }
        if ((i10 & 4) == 0) {
            this.t = null;
        } else {
            this.t = str;
        }
        if ((i10 & 8) == 0) {
            this.p = MapsKt.emptyMap();
        } else {
            this.p = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeeplinkPayload copy$default(DeeplinkPayload deeplinkPayload, DeeplinkLayoutConfig deeplinkLayoutConfig, DeeplinkDataConfig deeplinkDataConfig, String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            deeplinkLayoutConfig = deeplinkPayload.l;
        }
        if ((i10 & 2) != 0) {
            deeplinkDataConfig = deeplinkPayload.d;
        }
        if ((i10 & 4) != 0) {
            str = deeplinkPayload.t;
        }
        if ((i10 & 8) != 0) {
            map = deeplinkPayload.p;
        }
        return deeplinkPayload.copy(deeplinkLayoutConfig, deeplinkDataConfig, str, map);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(DeeplinkPayload self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
        output.wtGiK9b(serialDesc, 0, DeeplinkLayoutConfig$$serializer.INSTANCE, self.l);
        if (output.rtsRj(serialDesc, 1) || self.d != null) {
            output.uTIfLNK0(serialDesc, 1, DeeplinkDataConfig$$serializer.INSTANCE, self.d);
        }
        if (output.rtsRj(serialDesc, 2) || self.t != null) {
            output.uTIfLNK0(serialDesc, 2, Cb.HUwff.eszJ2B0a, self.t);
        }
        if (!output.rtsRj(serialDesc, 3) && Intrinsics.areEqual(self.p, MapsKt.emptyMap())) {
            return;
        }
        output.wtGiK9b(serialDesc, 3, aAnYcstArr[3], self.p);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeeplinkLayoutConfig getL() {
        return this.l;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeeplinkDataConfig getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getT() {
        return this.t;
    }

    public final Map<String, String> component4() {
        return this.p;
    }

    public final DeeplinkPayload copy(DeeplinkLayoutConfig l10, DeeplinkDataConfig d10, String t10, Map<String, String> p10) {
        Intrinsics.checkNotNullParameter(l10, "l");
        Intrinsics.checkNotNullParameter(p10, "p");
        return new DeeplinkPayload(l10, d10, t10, p10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeeplinkPayload)) {
            return false;
        }
        DeeplinkPayload deeplinkPayload = (DeeplinkPayload) other;
        return Intrinsics.areEqual(this.l, deeplinkPayload.l) && Intrinsics.areEqual(this.d, deeplinkPayload.d) && Intrinsics.areEqual(this.t, deeplinkPayload.t) && Intrinsics.areEqual(this.p, deeplinkPayload.p);
    }

    public final DeeplinkDataConfig getD() {
        return this.d;
    }

    public final DeeplinkLayoutConfig getL() {
        return this.l;
    }

    public final Map<String, String> getP() {
        return this.p;
    }

    public final String getT() {
        return this.t;
    }

    public int hashCode() {
        int iHashCode = this.l.hashCode() * 31;
        DeeplinkDataConfig deeplinkDataConfig = this.d;
        int iHashCode2 = (iHashCode + (deeplinkDataConfig == null ? 0 : deeplinkDataConfig.hashCode())) * 31;
        String str = this.t;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.p.hashCode();
    }

    public String toString() {
        return "DeeplinkPayload(l=" + this.l + ", d=" + this.d + ", t=" + this.t + ", p=" + this.p + ")";
    }

    public DeeplinkPayload(DeeplinkLayoutConfig l10, DeeplinkDataConfig deeplinkDataConfig, String str, Map<String, String> p10) {
        Intrinsics.checkNotNullParameter(l10, "l");
        Intrinsics.checkNotNullParameter(p10, "p");
        this.l = l10;
        this.d = deeplinkDataConfig;
        this.t = str;
        this.p = p10;
    }

    public /* synthetic */ DeeplinkPayload(DeeplinkLayoutConfig deeplinkLayoutConfig, DeeplinkDataConfig deeplinkDataConfig, String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(deeplinkLayoutConfig, (i10 & 2) != 0 ? null : deeplinkDataConfig, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? MapsKt.emptyMap() : map);
    }

    public static /* synthetic */ void getD$annotations() {
    }

    public static /* synthetic */ void getL$annotations() {
    }

    public static /* synthetic */ void getP$annotations() {
    }

    public static /* synthetic */ void getT$annotations() {
    }
}
