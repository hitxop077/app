package G8;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum FtRxP0tp {
    BANK_TRANSACTION("bank_txn"),
    RESET_SECRET("reset_secret"),
    DC_TXN(SDKConstants.DC_TXN_SCOPE),
    LOGIN("login");


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f105g = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f106a;

    FtRxP0tp(String str) {
        this.f106a = str;
    }

    public final String b() {
        return this.f106a;
    }
}
