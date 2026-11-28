package com.paytm.android.chat.data.db.room.entry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/android/chat/data/db/room/entry/MarkAsReadUpdateState;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "MY3jR", "LOCAL", "REMOTE", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MarkAsReadUpdateState {
    LOCAL,
    REMOTE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0942MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[MarkAsReadUpdateState.values().length];
                try {
                    iArr[MarkAsReadUpdateState.LOCAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MarkAsReadUpdateState.REMOTE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MarkAsReadUpdateState aXYSYCVY(String str) {
            for (MarkAsReadUpdateState markAsReadUpdateState : MarkAsReadUpdateState.values()) {
                if (StringsKt.equals(markAsReadUpdateState.toString(), str, true)) {
                    return markAsReadUpdateState;
                }
            }
            return null;
        }

        public final String eszJ2B0a(MarkAsReadUpdateState markAsReadUpdateState) {
            int i10 = markAsReadUpdateState == null ? -1 : C0942MY3jR.eszJ2B0a[markAsReadUpdateState.ordinal()];
            if (i10 == 1) {
                return "LOCAL";
            }
            if (i10 != 2) {
                return null;
            }
            return "REMOTE";
        }

        public Companion() {
        }
    }

    public static EnumEntries<MarkAsReadUpdateState> getEntries() {
        return $ENTRIES;
    }
}
