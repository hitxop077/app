package net.one97.paytm.common.entity.passbook;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/common/entity/passbook/PassbookAccountType;", "", "accountName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAccountName", "()Ljava/lang/String;", SDKConstants.SAVINGS, SDKConstants.CURRENT, "Companion", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum PassbookAccountType {
    SAVINGS("savings"),
    CURRENT("current");

    private final String accountName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/common/entity/passbook/PassbookAccountType$Companion;", "", "<init>", "()V", "getPassbookAccountType", "Lnet/one97/paytm/common/entity/passbook/PassbookAccountType;", "accountName", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PassbookAccountType getPassbookAccountType(String accountName) {
            Intrinsics.checkNotNullParameter(accountName, "accountName");
            for (PassbookAccountType passbookAccountType : PassbookAccountType.values()) {
                if (Intrinsics.areEqual(passbookAccountType.getAccountName(), accountName)) {
                    return passbookAccountType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    PassbookAccountType(String str) {
        this.accountName = str;
    }

    public static EnumEntries<PassbookAccountType> getEntries() {
        return $ENTRIES;
    }

    public final String getAccountName() {
        return this.accountName;
    }
}
