package com.paytm.android.chat.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/paytm/android/chat/bean/UserType;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "MY3jR", "CUSTOMER", "CHANNEL", "MERCHANT", "VPA", "VPAM", SDKConstants.TYPE_BANK, "STOCKS", "STORE", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UserType {
    CUSTOMER(1),
    CHANNEL(2),
    MERCHANT(3),
    VPA(4),
    VPAM(5),
    BANK(6),
    STOCKS(7),
    STORE(8);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.bean.UserType$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserType aXYSYCVY(String str) {
            try {
                for (UserType userType : UserType.values()) {
                    if (str != null && userType.getValue() == Integer.parseInt(str)) {
                        return userType;
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        }

        public final UserType eszJ2B0a(Integer num) {
            for (UserType userType : UserType.values()) {
                int value = userType.getValue();
                if (num != null && value == num.intValue()) {
                    return userType;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    UserType(int i10) {
        this.value = i10;
    }

    public static EnumEntries<UserType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
