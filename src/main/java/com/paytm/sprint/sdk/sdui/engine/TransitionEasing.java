package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;", "", "<init>", "(Ljava/lang/String;I)V", "Linear", "EaseIn", "EaseOut", "EaseInOut", "Anticipate", "Overshoot", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TransitionEasing {
    Linear,
    EaseIn,
    EaseOut,
    EaseInOut,
    Anticipate,
    Overshoot;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing$Companion;", "", "<init>", "()V", "fromJson", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionEasing;", "raw", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
        
            if (r2.equals("easeInOut") == false) goto L31;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.paytm.sprint.sdk.sdui.engine.TransitionEasing fromJson(java.lang.String r2) {
            /*
                r1 = this;
                if (r2 == 0) goto L51
                int r0 = r2.hashCode()
                switch(r0) {
                    case -1965087616: goto L43;
                    case -1310316109: goto L37;
                    case -1197605014: goto L2b;
                    case -1102672091: goto L1f;
                    case -749065269: goto L13;
                    case 1330629787: goto La;
                    default: goto L9;
                }
            L9:
                goto L4b
            La:
                java.lang.String r0 = "easeInOut"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L51
                goto L4b
            L13:
                java.lang.String r0 = "overshoot"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L1c
                goto L4b
            L1c:
                com.paytm.sprint.sdk.sdui.engine.TransitionEasing r2 = com.paytm.sprint.sdk.sdui.engine.TransitionEasing.Overshoot
                return r2
            L1f:
                java.lang.String r0 = "linear"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L28
                goto L4b
            L28:
                com.paytm.sprint.sdk.sdui.engine.TransitionEasing r2 = com.paytm.sprint.sdk.sdui.engine.TransitionEasing.Linear
                return r2
            L2b:
                java.lang.String r0 = "anticipate"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L34
                goto L4b
            L34:
                com.paytm.sprint.sdk.sdui.engine.TransitionEasing r2 = com.paytm.sprint.sdk.sdui.engine.TransitionEasing.Anticipate
                return r2
            L37:
                java.lang.String r0 = "easeIn"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L40
                goto L4b
            L40:
                com.paytm.sprint.sdk.sdui.engine.TransitionEasing r2 = com.paytm.sprint.sdk.sdui.engine.TransitionEasing.EaseIn
                return r2
            L43:
                java.lang.String r0 = "easeOut"
                boolean r2 = r2.equals(r0)
                if (r2 != 0) goto L4e
            L4b:
                com.paytm.sprint.sdk.sdui.engine.TransitionEasing r2 = com.paytm.sprint.sdk.sdui.engine.TransitionEasing.EaseInOut
                return r2
            L4e:
                com.paytm.sprint.sdk.sdui.engine.TransitionEasing r2 = com.paytm.sprint.sdk.sdui.engine.TransitionEasing.EaseOut
                return r2
            L51:
                com.paytm.sprint.sdk.sdui.engine.TransitionEasing r2 = com.paytm.sprint.sdk.sdui.engine.TransitionEasing.EaseInOut
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.TransitionEasing.Companion.fromJson(java.lang.String):com.paytm.sprint.sdk.sdui.engine.TransitionEasing");
        }

        private Companion() {
        }
    }

    public static EnumEntries<TransitionEasing> getEntries() {
        return $ENTRIES;
    }
}
