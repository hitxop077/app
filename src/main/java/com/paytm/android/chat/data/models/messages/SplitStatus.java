package com.paytm.android.chat.data.models.messages;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/SplitStatus;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "MY3jR", "PENDING", "PARTIAL_PAID", "PAID", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SplitStatus {
    PENDING(0),
    PARTIAL_PAID(1),
    PAID(2);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.data.models.messages.SplitStatus$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SplitStatus eszJ2B0a(int i10) {
            SplitStatus splitStatus;
            SplitStatus[] splitStatusArrValues = SplitStatus.values();
            int length = splitStatusArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    splitStatus = null;
                    break;
                }
                splitStatus = splitStatusArrValues[i11];
                if (splitStatus.getValue() == i10) {
                    break;
                }
                i11++;
            }
            if (splitStatus != null) {
                return splitStatus;
            }
            throw new IllegalStateException(("Status code '" + i10 + "' is not valid Split Status").toString());
        }

        public Companion() {
        }
    }

    SplitStatus(int i10) {
        this.value = i10;
    }

    public static EnumEntries<SplitStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
