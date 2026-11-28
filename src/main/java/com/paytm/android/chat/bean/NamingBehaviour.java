package com.paytm.android.chat.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/paytm/android/chat/bean/NamingBehaviour;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "MY3jR", SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "STATIC", "TEMPLATE", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum NamingBehaviour {
    DEFAULT(0),
    STATIC(1),
    TEMPLATE(2);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.bean.NamingBehaviour$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NamingBehaviour eszJ2B0a(Integer num) {
            try {
                for (NamingBehaviour namingBehaviour : NamingBehaviour.values()) {
                    int value = namingBehaviour.getValue();
                    if (num != null && value == num.intValue()) {
                        return namingBehaviour;
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        }

        public Companion() {
        }
    }

    NamingBehaviour(int i10) {
        this.value = i10;
    }

    public static EnumEntries<NamingBehaviour> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
