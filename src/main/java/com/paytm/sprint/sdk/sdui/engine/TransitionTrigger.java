package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger;", "", "<init>", "(Ljava/lang/String;I)V", "OnBindingChange", "OnAppear", "OnDisappear", "OnTap", "OnLongPress", "OnPressDown", "OnPressUp", "OnFocus", "OnBlur", "OnScroll", "OnVisibilityChange", "Manual", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TransitionTrigger {
    OnBindingChange,
    OnAppear,
    OnDisappear,
    OnTap,
    OnLongPress,
    OnPressDown,
    OnPressUp,
    OnFocus,
    OnBlur,
    OnScroll,
    OnVisibilityChange,
    Manual;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger$Companion;", "", "<init>", "()V", "fromJson", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionTrigger;", "raw", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        
            if (r2.equals("onBindingChange") != false) goto L65;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.paytm.sprint.sdk.sdui.engine.TransitionTrigger fromJson(java.lang.String r2) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.TransitionTrigger.Companion.fromJson(java.lang.String):com.paytm.sprint.sdk.sdui.engine.TransitionTrigger");
        }

        private Companion() {
        }
    }

    public static EnumEntries<TransitionTrigger> getEntries() {
        return $ENTRIES;
    }
}
