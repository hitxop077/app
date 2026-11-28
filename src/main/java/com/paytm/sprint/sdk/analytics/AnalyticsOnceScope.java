package com.paytm.sprint.sdk.analytics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsOnceScope;", "", "<init>", "(Ljava/lang/String;I)V", "RENDER_CYCLE", "SCREEN", "SESSION", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AnalyticsOnceScope {
    RENDER_CYCLE,
    SCREEN,
    SESSION;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsOnceScope$Companion;", "", "<init>", "()V", "from", "Lcom/paytm/sprint/sdk/analytics/AnalyticsOnceScope;", "value", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        
            if (r3.equals("session") == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        
            if (r3.equals(com.paytm.sprint.sdk.analytics.SprintAnalyticsParams.RENDER_CYCLE) == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            if (r3.equals("cycle") == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
        
            if (r3.equals(Ac.RFQ3AA8.GTM_KEY_PAGE) == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
        
            if (r3.equals(com.paytmbank.walletnew.passbook.utility.CJRConstants.APP) == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
        
            if (r3.equals("process") == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
        
            return com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.SESSION;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
        
            if (r3.equals("screen") == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
        
            return com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.SCREEN;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
        
            if (r3.equals("render") == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x007e, code lost:
        
            if (r3.equals("rendercycle") == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
        
            return com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.RENDER_CYCLE;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.paytm.sprint.sdk.analytics.AnalyticsOnceScope from(java.lang.String r3) {
            /*
                r2 = this;
                r0 = 0
                if (r3 == 0) goto L19
                java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r3)
                java.lang.String r3 = r3.toString()
                if (r3 == 0) goto L19
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r3 = r3.toLowerCase(r1)
                java.lang.String r1 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
                goto L1a
            L19:
                r3 = r0
            L1a:
                if (r3 == 0) goto L84
                int r1 = r3.hashCode()
                switch(r1) {
                    case -1623726832: goto L78;
                    case -934592106: goto L6f;
                    case -907689876: goto L63;
                    case -309518737: goto L57;
                    case 0: goto L51;
                    case 96801: goto L48;
                    case 3433103: goto L3f;
                    case 95131878: goto L36;
                    case 1069888765: goto L2d;
                    case 1984987798: goto L24;
                    default: goto L23;
                }
            L23:
                goto L80
            L24:
                java.lang.String r1 = "session"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L60
                goto L80
            L2d:
                java.lang.String r1 = "render_cycle"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L81
                goto L80
            L36:
                java.lang.String r1 = "cycle"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L81
                goto L80
            L3f:
                java.lang.String r1 = "page"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L6c
                goto L80
            L48:
                java.lang.String r1 = "app"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L60
                goto L80
            L51:
                java.lang.String r1 = ""
                r3.equals(r1)
                goto L80
            L57:
                java.lang.String r1 = "process"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L60
                goto L80
            L60:
                com.paytm.sprint.sdk.analytics.AnalyticsOnceScope r3 = com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.SESSION
                return r3
            L63:
                java.lang.String r1 = "screen"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L6c
                goto L80
            L6c:
                com.paytm.sprint.sdk.analytics.AnalyticsOnceScope r3 = com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.SCREEN
                return r3
            L6f:
                java.lang.String r1 = "render"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L81
                goto L80
            L78:
                java.lang.String r1 = "rendercycle"
                boolean r3 = r3.equals(r1)
                if (r3 != 0) goto L81
            L80:
                return r0
            L81:
                com.paytm.sprint.sdk.analytics.AnalyticsOnceScope r3 = com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.RENDER_CYCLE
                return r3
            L84:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.Companion.from(java.lang.String):com.paytm.sprint.sdk.analytics.AnalyticsOnceScope");
        }

        private Companion() {
        }
    }

    public static EnumEntries<AnalyticsOnceScope> getEntries() {
        return $ENTRIES;
    }
}
