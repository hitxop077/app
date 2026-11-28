package net.one97.paytm.eventflux.model.chat;

import com.paytm.android.chat.bean.jsonbean.VVpVRy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/chat/ChatPaymentStatus;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "MY3jR", "SUCCESS", "FAILURE", "PENDING", "EXPIRE", "DECLINE", VVpVRy.UPI_STATUS_MARK_AS_SPAM, "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ChatPaymentStatus {
    SUCCESS(0),
    FAILURE(1),
    PENDING(2),
    EXPIRE(3),
    DECLINE(4),
    MARK_AS_SPAM(5);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.eventflux.model.chat.ChatPaymentStatus$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChatPaymentStatus eszJ2B0a(int i10) {
            for (ChatPaymentStatus chatPaymentStatus : ChatPaymentStatus.values()) {
                if (chatPaymentStatus.getValue() == i10) {
                    return chatPaymentStatus;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    ChatPaymentStatus(int i10) {
        this.value = i10;
    }

    public static EnumEntries<ChatPaymentStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
