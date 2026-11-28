package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.actions.MetaCommandsSerializer;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0083\b\u0018\u0000 62\u00020\u0001:\u000276BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\t\u0010\nBY\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJV\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010)\u0012\u0004\b.\u0010,\u001a\u0004\b-\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b0\u0010,\u001a\u0004\b/\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b2\u0010,\u001a\u0004\b1\u0010\u001aR,\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00103\u0012\u0004\b5\u0010,\u001a\u0004\b4\u0010\u001f¨\u00068"}, d2 = {"Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "", "", "u", "ut", "t", "c", "", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getU", "getU$annotations", "()V", "getUt", "getUt$annotations", "getT", "getT$annotations", "getC", "getC$annotations", "Ljava/util/Map;", "getM", "getM$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class DeeplinkLayoutConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String c;
    private final Map<String, Object> m;
    private final String t;
    private final String u;
    private final String ut;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/DeeplinkLayoutConfig;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return DeeplinkLayoutConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DeeplinkLayoutConfig() {
        this((String) null, (String) null, (String) null, (String) null, (Map) null, 31, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeeplinkLayoutConfig copy$default(DeeplinkLayoutConfig deeplinkLayoutConfig, String str, String str2, String str3, String str4, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deeplinkLayoutConfig.u;
        }
        if ((i10 & 2) != 0) {
            str2 = deeplinkLayoutConfig.ut;
        }
        if ((i10 & 4) != 0) {
            str3 = deeplinkLayoutConfig.t;
        }
        if ((i10 & 8) != 0) {
            str4 = deeplinkLayoutConfig.c;
        }
        if ((i10 & 16) != 0) {
            map = deeplinkLayoutConfig.m;
        }
        Map map2 = map;
        String str5 = str3;
        return deeplinkLayoutConfig.copy(str, str2, str5, str4, map2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(DeeplinkLayoutConfig self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (output.rtsRj(serialDesc, 0) || self.u != null) {
            output.uTIfLNK0(serialDesc, 0, Cb.HUwff.eszJ2B0a, self.u);
        }
        if (output.rtsRj(serialDesc, 1) || self.ut != null) {
            output.uTIfLNK0(serialDesc, 1, Cb.HUwff.eszJ2B0a, self.ut);
        }
        if (output.rtsRj(serialDesc, 2) || self.t != null) {
            output.uTIfLNK0(serialDesc, 2, Cb.HUwff.eszJ2B0a, self.t);
        }
        if (output.rtsRj(serialDesc, 3) || self.c != null) {
            output.uTIfLNK0(serialDesc, 3, Cb.HUwff.eszJ2B0a, self.c);
        }
        if (!output.rtsRj(serialDesc, 4) && Intrinsics.areEqual(self.m, MapsKt.emptyMap())) {
            return;
        }
        output.wtGiK9b(serialDesc, 4, MetaCommandsSerializer.INSTANCE, self.m);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUt() {
        return this.ut;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getT() {
        return this.t;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final Map<String, Object> component5() {
        return this.m;
    }

    public final DeeplinkLayoutConfig copy(String u10, String ut2, String t10, String c10, Map<String, ? extends Object> m10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        return new DeeplinkLayoutConfig(u10, ut2, t10, c10, m10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeeplinkLayoutConfig)) {
            return false;
        }
        DeeplinkLayoutConfig deeplinkLayoutConfig = (DeeplinkLayoutConfig) other;
        return Intrinsics.areEqual(this.u, deeplinkLayoutConfig.u) && Intrinsics.areEqual(this.ut, deeplinkLayoutConfig.ut) && Intrinsics.areEqual(this.t, deeplinkLayoutConfig.t) && Intrinsics.areEqual(this.c, deeplinkLayoutConfig.c) && Intrinsics.areEqual(this.m, deeplinkLayoutConfig.m);
    }

    public final String getC() {
        return this.c;
    }

    public final Map<String, Object> getM() {
        return this.m;
    }

    public final String getT() {
        return this.t;
    }

    public final String getU() {
        return this.u;
    }

    public final String getUt() {
        return this.ut;
    }

    public int hashCode() {
        String str = this.u;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ut;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.t;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.c;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.m.hashCode();
    }

    public String toString() {
        return "DeeplinkLayoutConfig(u=" + this.u + ", ut=" + this.ut + ", t=" + this.t + ", c=" + this.c + ", m=" + this.m + ")";
    }

    public /* synthetic */ DeeplinkLayoutConfig(int i10, String str, String str2, String str3, String str4, Map map, Cb.FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.u = null;
        } else {
            this.u = str;
        }
        if ((i10 & 2) == 0) {
            this.ut = null;
        } else {
            this.ut = str2;
        }
        if ((i10 & 4) == 0) {
            this.t = null;
        } else {
            this.t = str3;
        }
        if ((i10 & 8) == 0) {
            this.c = null;
        } else {
            this.c = str4;
        }
        if ((i10 & 16) == 0) {
            this.m = MapsKt.emptyMap();
        } else {
            this.m = map;
        }
    }

    public DeeplinkLayoutConfig(String str, String str2, String str3, String str4, Map<String, ? extends Object> m10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        this.u = str;
        this.ut = str2;
        this.t = str3;
        this.c = str4;
        this.m = m10;
    }

    public /* synthetic */ DeeplinkLayoutConfig(String str, String str2, String str3, String str4, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? MapsKt.emptyMap() : map);
    }

    public static /* synthetic */ void getC$annotations() {
    }

    @p739yb.SFMiYa(with = MetaCommandsSerializer.class)
    public static /* synthetic */ void getM$annotations() {
    }

    public static /* synthetic */ void getT$annotations() {
    }

    public static /* synthetic */ void getU$annotations() {
    }

    public static /* synthetic */ void getUt$annotations() {
    }
}
