package com.paytm.android.chat.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/paytm/android/chat/utils/ChatMessageState;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "MY3jR", "UNKNOWN", "SENDING", "FAILED", "SENT", "CANCELED", p497q7.SFMiYa.KEY_MSG_DELIVERED, "READ", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ChatMessageState {
    UNKNOWN(0),
    SENDING(1),
    FAILED(2),
    SENT(3),
    CANCELED(4),
    DELIVERED(5),
    READ(6);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.utils.ChatMessageState$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.android.chat.utils.ChatMessageState$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1039MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[ChatMessageState.values().length];
                try {
                    iArr[ChatMessageState.UNKNOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChatMessageState.SENDING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChatMessageState.FAILED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChatMessageState.SENT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ChatMessageState.CANCELED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ChatMessageState.DELIVERED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ChatMessageState.READ.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChatMessageState aXYSYCVY(Integer num) {
            if (num != null && num.intValue() == 0) {
                return ChatMessageState.UNKNOWN;
            }
            if (num != null && num.intValue() == 1) {
                return ChatMessageState.SENDING;
            }
            if (num != null && num.intValue() == 2) {
                return ChatMessageState.FAILED;
            }
            if (num != null && num.intValue() == 3) {
                return ChatMessageState.SENT;
            }
            if (num != null && num.intValue() == 4) {
                return ChatMessageState.CANCELED;
            }
            if (num != null && num.intValue() == 5) {
                return ChatMessageState.DELIVERED;
            }
            return (num != null && num.intValue() == 6) ? ChatMessageState.READ : ChatMessageState.UNKNOWN;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ChatMessageState eLbhX59K(String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1750699932:
                        if (str.equals(p497q7.SFMiYa.KEY_MSG_DELIVERED)) {
                            return ChatMessageState.DELIVERED;
                        }
                        break;
                    case -1597061318:
                        if (str.equals("SENDING")) {
                            return ChatMessageState.SENDING;
                        }
                        break;
                    case 2511254:
                        if (str.equals("READ")) {
                            return ChatMessageState.READ;
                        }
                        break;
                    case 2541464:
                        if (str.equals("SENT")) {
                            return ChatMessageState.SENT;
                        }
                        break;
                    case 433141802:
                        if (str.equals("UNKNOWN")) {
                            return ChatMessageState.UNKNOWN;
                        }
                        break;
                    case 659453081:
                        if (str.equals("CANCELED")) {
                            return ChatMessageState.CANCELED;
                        }
                        break;
                    case 2066319421:
                        if (str.equals("FAILED")) {
                            return ChatMessageState.FAILED;
                        }
                        break;
                }
            }
            return ChatMessageState.UNKNOWN;
        }

        public final String eszJ2B0a(ChatMessageState chatMessageState) {
            switch (chatMessageState == null ? -1 : C1039MY3jR.eszJ2B0a[chatMessageState.ordinal()]) {
                case 1:
                    return "UNKNOWN";
                case 2:
                    return "SENDING";
                case 3:
                    return "FAILED";
                case 4:
                    return "SENT";
                case 5:
                    return "CANCELED";
                case 6:
                    return p497q7.SFMiYa.KEY_MSG_DELIVERED;
                case 7:
                    return "READ";
                default:
                    return "UNKNOWN";
            }
        }

        public Companion() {
        }
    }

    ChatMessageState(int i10) {
        this.value = i10;
    }

    public static EnumEntries<ChatMessageState> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final ChatMessageState intToEnum(Integer num) {
        return INSTANCE.aXYSYCVY(num);
    }

    public final int getValue() {
        return this.value;
    }
}
