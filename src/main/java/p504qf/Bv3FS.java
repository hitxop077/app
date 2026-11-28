package p504qf;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public final ContactDetail eszJ2B0a(boolean z10, String receiverUserState, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(receiverUserState, "receiverUserState");
        if (!z10 && !Intrinsics.areEqual(receiverUserState, "2")) {
            return null;
        }
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
        contactDetail.setDisplayName(str);
        contactDetail.setPrimaryPhoneNumber(str2);
        contactDetail.setDisplayImageUrl(str3);
        return contactDetail;
    }
}
