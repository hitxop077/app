package com.paytm.android.chat.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/paytm/android/chat/bean/CtaType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "MY3jR", "DEEPLINK", "UPI_PAY", "UPI_MARK_AS_SPAM", "UPI_DECLINE", "UPI_CANCEL", "UPI_EXPIRED", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CtaType {
    DEEPLINK,
    UPI_PAY,
    UPI_MARK_AS_SPAM,
    UPI_DECLINE,
    UPI_CANCEL,
    UPI_EXPIRED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.bean.CtaType$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CtaType eszJ2B0a(String str) {
            for (CtaType ctaType : CtaType.values()) {
                if (StringsKt.equals(ctaType.toString(), str, true)) {
                    return ctaType;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    public static EnumEntries<CtaType> getEntries() {
        return $ENTRIES;
    }
}
