package com.paytm.android.chat.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/paytm/android/chat/bean/ChatType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "MY3jR", "P2P", SDKConstants.P2M, "P2C", "P2VPA", "P2VPAM", "P2BK", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ChatType {
    P2P,
    P2M,
    P2C,
    P2VPA,
    P2VPAM,
    P2BK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.bean.ChatType$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.android.chat.bean.ChatType$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0922MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[ChatType.values().length];
                try {
                    iArr[ChatType.P2P.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChatType.P2M.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChatType.P2C.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChatType.P2VPA.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ChatType.P2VPAM.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ChatType.P2BK.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChatType aXYSYCVY(String str) {
            for (ChatType chatType : ChatType.values()) {
                if (StringsKt.equals(chatType.toString(), str, true)) {
                    return chatType;
                }
            }
            return null;
        }

        public final String eszJ2B0a(ChatType chatType) {
            switch (chatType == null ? -1 : C0922MY3jR.eszJ2B0a[chatType.ordinal()]) {
                case 1:
                    return "P2P";
                case 2:
                    return SDKConstants.P2M;
                case 3:
                    return "P2C";
                case 4:
                    return "P2VPA";
                case 5:
                    return "P2VPAM";
                case 6:
                    return "P2BK";
                default:
                    return null;
            }
        }

        public Companion() {
        }
    }

    public static EnumEntries<ChatType> getEntries() {
        return $ENTRIES;
    }
}
