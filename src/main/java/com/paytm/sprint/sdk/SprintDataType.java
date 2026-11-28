package com.paytm.sprint.sdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/SprintDataType;", "", "<init>", "(Ljava/lang/String;I)V", "NETWORK", "LOCAL_JSON", "INLINE", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SprintDataType {
    NETWORK,
    LOCAL_JSON,
    INLINE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/SprintDataType$Companion;", "", "<init>", "()V", "detect", "Lcom/paytm/sprint/sdk/SprintDataType;", "url", "", "fromString", "value", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SprintDataType detect(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (StringsKt.startsWith$default(url, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "https://", false, 2, (Object) null)) {
                return SprintDataType.NETWORK;
            }
            return StringsKt.endsWith$default(url, ".json", false, 2, (Object) null) ? SprintDataType.LOCAL_JSON : SprintDataType.NETWORK;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        
            if (r3.equals("local_json") == false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        
            if (r3.equals(com.paytm.sprint.sdk.sdui.engine.DataProviderConfigKt.DATASOURCE_TYPE_LOCAL) == false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
        
            if (r3.equals("localjson") == false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
        
            return com.paytm.sprint.sdk.SprintDataType.LOCAL_JSON;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.paytm.sprint.sdk.SprintDataType fromString(java.lang.String r3) {
            /*
                r2 = this;
                r0 = 0
                if (r3 == 0) goto Lf
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r3 = r3.toLowerCase(r1)
                java.lang.String r1 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
                goto L10
            Lf:
                r3 = r0
            L10:
                if (r3 == 0) goto L43
                int r1 = r3.hashCode()
                switch(r1) {
                    case -1204543789: goto L37;
                    case 103145323: goto L2e;
                    case 1303425340: goto L25;
                    case 1843485230: goto L1a;
                    default: goto L19;
                }
            L19:
                goto L43
            L1a:
                java.lang.String r1 = "network"
                boolean r3 = r3.equals(r1)
                if (r3 == 0) goto L43
                com.paytm.sprint.sdk.SprintDataType r3 = com.paytm.sprint.sdk.SprintDataType.NETWORK
                return r3
            L25:
                java.lang.String r1 = "local_json"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L40
                goto L43
            L2e:
                java.lang.String r1 = "local"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L40
                goto L43
            L37:
                java.lang.String r1 = "localjson"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L40
                goto L43
            L40:
                com.paytm.sprint.sdk.SprintDataType r3 = com.paytm.sprint.sdk.SprintDataType.LOCAL_JSON
                return r3
            L43:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintDataType.Companion.fromString(java.lang.String):com.paytm.sprint.sdk.SprintDataType");
        }

        private Companion() {
        }
    }

    public static EnumEntries<SprintDataType> getEntries() {
        return $ENTRIES;
    }
}
