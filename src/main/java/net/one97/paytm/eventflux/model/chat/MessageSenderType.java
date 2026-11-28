package net.one97.paytm.eventflux.model.chat;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/eventflux/model/chat/MessageSenderType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NA", "CURRENT_USER_SENDER", "OTHER_USER_SENDER", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum MessageSenderType {
    NA(0),
    CURRENT_USER_SENDER(1),
    OTHER_USER_SENDER(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    MessageSenderType(int i10) {
        this.value = i10;
    }

    public static EnumEntries<MessageSenderType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
