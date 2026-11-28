package net.one97.paytm.common.entity.chat.moneytransfer;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatUserType;", "", "<init>", "(Ljava/lang/String;I)V", "VPA", SDKConstants.TYPE_BANK, "CUSTOMER", "MERCHANT", "MOBILE_NUMBER", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ChatUserType {
    VPA,
    BANK,
    CUSTOMER,
    MERCHANT,
    MOBILE_NUMBER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ChatUserType> getEntries() {
        return $ENTRIES;
    }
}
