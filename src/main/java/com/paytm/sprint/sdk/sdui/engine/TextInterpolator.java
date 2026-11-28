package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator;", "", "<init>", "(Ljava/lang/String;I)V", "None", "CrossFade", "Numeric", "Typewriter", "SlideUp", "SlideDown", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TextInterpolator {
    None,
    CrossFade,
    Numeric,
    Typewriter,
    SlideUp,
    SlideDown;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator$Companion;", "", "<init>", "()V", "fromJson", "Lcom/paytm/sprint/sdk/sdui/engine/TextInterpolator;", "raw", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final TextInterpolator fromJson(String raw) {
            if (raw != null) {
                switch (raw.hashCode()) {
                    case -2119262164:
                        if (raw.equals("slideUp")) {
                            return TextInterpolator.SlideUp;
                        }
                        break;
                    case -2000413939:
                        if (raw.equals("numeric")) {
                            return TextInterpolator.Numeric;
                        }
                        break;
                    case -796944909:
                        if (raw.equals("slideDown")) {
                            return TextInterpolator.SlideDown;
                        }
                        break;
                    case -394174419:
                        if (raw.equals("typewriter")) {
                            return TextInterpolator.Typewriter;
                        }
                        break;
                    case 1396949724:
                        if (raw.equals("crossFade")) {
                            return TextInterpolator.CrossFade;
                        }
                        break;
                }
            }
            return TextInterpolator.None;
        }

        private Companion() {
        }
    }

    public static EnumEntries<TextInterpolator> getEntries() {
        return $ENTRIES;
    }
}
