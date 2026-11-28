package com.paytm.network;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/paytm/network/IPvMode;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "SYSTEM", "IPV6_FIRST", "IPV4_FIRST", "IPV6_ONLY", "IPV4_ONLY", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum IPvMode {
    SYSTEM("system"),
    IPV6_FIRST("ipv6"),
    IPV4_FIRST("ipv4"),
    IPV6_ONLY("ipv6only"),
    IPV4_ONLY("ipv4only");

    private final String code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/IPvMode$Companion;", "", "<init>", "()V", "fromString", "Lcom/paytm/network/IPvMode;", "ipMode", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final IPvMode fromString(String ipMode) throws Exception {
            IPvMode iPvMode;
            Intrinsics.checkNotNullParameter(ipMode, "ipMode");
            IPvMode[] iPvModeArrValues = IPvMode.values();
            int length = iPvModeArrValues.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    iPvMode = null;
                    break;
                }
                iPvMode = iPvModeArrValues[i10];
                if (Intrinsics.areEqual(iPvMode.getCode(), ipMode)) {
                    break;
                }
                i10++;
            }
            if (iPvMode != null) {
                return iPvMode;
            }
            throw new Exception("Unknown value " + ipMode);
        }

        private Companion() {
        }
    }

    IPvMode(String str) {
        this.code = str;
    }

    @JvmStatic
    public static final IPvMode fromString(String str) {
        return INSTANCE.fromString(str);
    }

    public static EnumEntries<IPvMode> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }
}
