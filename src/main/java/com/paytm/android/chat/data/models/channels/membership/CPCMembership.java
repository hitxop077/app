package com.paytm.android.chat.data.models.channels.membership;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/paytm/android/chat/data/models/channels/membership/CPCMembership;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "MY3jR", "SELF", "CHAT", "GROUP", "GROUPP4B", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CPCMembership {
    SELF,
    CHAT,
    GROUP,
    GROUPP4B;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.data.models.channels.membership.CPCMembership$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.android.chat.data.models.channels.membership.CPCMembership$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0944MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[CPCMembership.values().length];
                try {
                    iArr[CPCMembership.SELF.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CPCMembership.CHAT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CPCMembership.GROUP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CPCMembership.GROUPP4B.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CPCMembership aXYSYCVY(String str) {
            for (CPCMembership cPCMembership : CPCMembership.values()) {
                if (StringsKt.equals(cPCMembership.toString(), str, true)) {
                    return cPCMembership;
                }
            }
            return null;
        }

        public final String eszJ2B0a(CPCMembership cPCMembership) {
            int i10 = cPCMembership == null ? -1 : C0944MY3jR.eszJ2B0a[cPCMembership.ordinal()];
            if (i10 == 1) {
                return "SELF";
            }
            if (i10 == 2) {
                return "CHAT";
            }
            if (i10 == 3) {
                return "GROUP";
            }
            if (i10 != 4) {
                return null;
            }
            return "GROUPP4B";
        }

        public Companion() {
        }
    }

    public static EnumEntries<CPCMembership> getEntries() {
        return $ENTRIES;
    }
}
