package p072c8;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum U080F {
    SCAN("Scan"),
    SEARCH_CONTACT("Search_Contact_Screen"),
    OTHER(QrScanSessionLogger.ACTION_OTHERS);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f705f = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f706a;

    U080F(String str) {
        this.f706a = str;
    }

    public final String b() {
        return this.f706a;
    }
}
