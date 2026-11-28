package com.paytmbank.contactDiscovery;

import android.content.Context;
import android.content.Intent;
import android.widget.ImageView;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.p2pDiscovery.activities.MTExperienceSearchActivityPBContact;
import com.paytmbank.contactDiscovery.p2pDiscovery.activities.PBMTExperienceScanSearchActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p072c8.SvaBAkIt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();
    public static List aXYSYCVY = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(AAnYcst.PHONEBOOK.b()), Integer.valueOf(AAnYcst.PAY_RECENTS_WITH_PHONEBOOK.b())});

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        PHONEBOOK(1),
        TRANSFER_BENEFICIARY(2),
        GROUPED_SEARCH_TYPE(7),
        CUST_ID(9),
        PAY_RECENTS_WITH_PHONEBOOK(14);


        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1736h = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1737a;

        AAnYcst(int i10) {
            this.f1737a = i10;
        }

        public final int b() {
            return this.f1737a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum GU39Hcg {
        PHONEBOOK_SERVER_SYNC(1),
        PHONEBOOK_NO_SERVER_SYNC(5),
        NONE(6);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1742f = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1743a;

        GU39Hcg(int i10) {
            this.f1743a = i10;
        }

        public final int b() {
            return this.f1743a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum HicDZW {
        NONE(0),
        LOCAL_DB_SYNC_DONE(1),
        CONTACT_UPLOAD_CALL_DONE(3),
        CONTACT_DELETE_CALL_DONE(4),
        ABORT(6),
        GET_PHONE_BOOK_CALL_DONE(5);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1751i = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1752a;

        HicDZW(int i10) {
            this.f1752a = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        PAY(1),
        MONEY_TRANSFER(2),
        MONEY_TRANSFER_VIEW_ALL(3),
        CONTACT_ONLY_WITH_RESULT(6),
        SEND_MONEY_TO_MOBILE(7),
        SEND_MONEY_TO_CONTACT(9),
        MONEY_TRANSFER_GROUPED_SEARCH(11),
        WALLET_POST_TXN(14),
        PAYTM_HOME(15),
        SCAN_SEARCH_SCREEN(16),
        SEARCH_CONTACT_SCREEN(17),
        SAVED_BANK_SCREEN(18);


        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1766o = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1767a;

        LNd998w(int i10) {
            this.f1767a = i10;
        }

        public final int b() {
            return this.f1767a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NONE(0),
        IN_PROCESS(1),
        COMPLETED(2);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1772f = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1773a;

        MY3jR(int i10) {
            this.f1773a = i10;
        }

        public final int b() {
            return this.f1773a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        SEARCH_CONTACT(1),
        NEW_MOBILE_NUMBER(1);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1777e = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1778a;

        N1vNRFSd(int i10) {
            this.f1778a = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        SCANNER(1),
        MT(2),
        VIEWALL(3),
        SEND_MONEY_TO_MOBILE(4),
        SEND_MONEY_TO_CONTACT(5),
        SEND_MONEY_TO_MOBILE_WITH_RESULT(7),
        SEND_MONEY_TO_CONTACT_WITH_RESULT(8),
        SCAN_SEARCH_SCREEN(9),
        SEARCH_CONTACT_SCREEN(10);


        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1789l = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1790a;

        RFQ3AA8(int i10) {
            this.f1790a = i10;
        }

        public final int b() {
            return this.f1790a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        TRANSFER_BEN_HEALTH(0),
        PHONEBOOK_HEALTH(1),
        PHONEBOOK(2),
        PHONEBOOK_CONTACT_UPLOAD(5),
        PHONEBOOK_CONTACT_DELETE(6),
        NONE(8),
        PHONEBOOK_CLEANUP_CHECK(10);


        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1799j = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1800a;

        W7Cnq5(int i10) {
            this.f1800a = i10;
        }

        public final int b() {
            return this.f1800a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        TO_CONTACT(3);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1803d = EnumEntriesKt.enumEntries(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1804a;

        XbU7b(int i10) {
            this.f1804a = i10;
        }

        public final int b() {
            return this.f1804a;
        }
    }

    public static /* synthetic */ Intent eLbhX59K(O5Z56VT6 o5z56vt6, Context context, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return o5z56vt6.aXYSYCVY(context, i10, z10);
    }

    public final Intent aXYSYCVY(Context context, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = null;
        if (i10 == RFQ3AA8.SCANNER.b()) {
            Intent intent2 = new Intent(context, (Class<?>) PBMTExperienceScanSearchActivity.class);
            intent2.putExtra("launch_from", LNd998w.PAY.b());
            ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
            intent2.putExtra("syncData", contactDiscoveryCommunicator != null ? Boolean.valueOf(contactDiscoveryCommunicator.getBooleanFromGTM("pbContactSyncOnScannerEnabled", false)) : null);
            intent = intent2;
        } else if (i10 == RFQ3AA8.SEND_MONEY_TO_CONTACT.b()) {
            intent = eszJ2B0a(context, XbU7b.TO_CONTACT.b());
            if (intent != null) {
                intent.putExtra("syncData", z10);
            }
        } else if (i10 == RFQ3AA8.SEND_MONEY_TO_MOBILE_WITH_RESULT.b()) {
            intent = new Intent(context, (Class<?>) MTExperienceSearchActivityPBContact.class);
            intent.putExtra("launch_from", LNd998w.CONTACT_ONLY_WITH_RESULT.b());
            intent.putExtra("syncData", z10);
        } else if (i10 == RFQ3AA8.SEND_MONEY_TO_CONTACT_WITH_RESULT.b()) {
            intent = new Intent(context, (Class<?>) MTExperienceSearchActivityPBContact.class);
            intent.putExtra("launch_from", LNd998w.CONTACT_ONLY_WITH_RESULT.b());
            intent.putExtra("syncData", z10);
        } else if (i10 == RFQ3AA8.SCAN_SEARCH_SCREEN.b()) {
            intent = new Intent(context, (Class<?>) PBMTExperienceScanSearchActivity.class);
            intent.putExtra("launch_from", LNd998w.PAY.b());
            intent.putExtra("syncData", z10);
        } else if (i10 == RFQ3AA8.SEARCH_CONTACT_SCREEN.b()) {
            intent = new Intent(context, (Class<?>) MTExperienceSearchActivityPBContact.class);
            intent.putExtra("launch_from", LNd998w.SEARCH_CONTACT_SCREEN.b());
            intent.putExtra("syncData", z10);
        }
        return intent == null ? new Intent(context, (Class<?>) PBMTExperienceScanSearchActivity.class) : intent;
    }

    public final void dUI84(String url, Context context, ImageView imageView) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        com.bumptech.glide.RFQ3AA8.oyaOvpOs(context).qLLw0g(url).oZuW0(imageView);
    }

    public final Intent eszJ2B0a(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 == XbU7b.TO_CONTACT.b()) {
            return new Intent(context, (Class<?>) MTExperienceSearchActivityPBContact.class);
        }
        return null;
    }

    public final String ivfTYNl(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (StringsKt.startsWith$default(phoneNumber, "+91", false, 2, (Object) null)) {
            return phoneNumber;
        }
        if (!StringsKt.startsWith$default(phoneNumber, "91", false, 2, (Object) null)) {
            return "+91 " + phoneNumber;
        }
        String strSubstring = phoneNumber.substring(2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "+91 " + strSubstring;
    }

    public final boolean oZ7qYn(ArrayList arrayList, int i10) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return i10 == arrayList.size() - 1 || (i10 < arrayList.size() && (arrayList.get(i10 + 1) instanceof SvaBAkIt));
    }

    public final List osx7Pl0E() {
        return aXYSYCVY;
    }

    public final String rjljd6i(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        String strReplace = new Regex("[^0-9]").replace(number, "");
        if (StringsKt.startsWith$default(strReplace, "0", false, 2, (Object) null)) {
            strReplace = new Regex("^0+(?!$)").replaceFirst(strReplace, "");
        }
        if (strReplace.length() != 10) {
            return strReplace;
        }
        return "91" + strReplace;
    }

    public final String zDWsfFRp(int i10) {
        if (i10 == LNd998w.PAY.b()) {
            return "Pay";
        }
        return i10 == LNd998w.MONEY_TRANSFER.b() ? "Search" : StateTabSnapshotBuilder.GROUP_OTHER;
    }

    public final Integer[] zPJpxWz(int i10) {
        if (i10 == GU39Hcg.PHONEBOOK_SERVER_SYNC.b()) {
            return new Integer[]{Integer.valueOf(W7Cnq5.PHONEBOOK_CLEANUP_CHECK.b()), Integer.valueOf(W7Cnq5.PHONEBOOK.b())};
        }
        return (i10 == GU39Hcg.NONE.b() || i10 == GU39Hcg.PHONEBOOK_NO_SERVER_SYNC.b()) ? new Integer[]{Integer.valueOf(W7Cnq5.NONE.b())} : new Integer[]{Integer.valueOf(W7Cnq5.PHONEBOOK_CLEANUP_CHECK.b()), Integer.valueOf(W7Cnq5.PHONEBOOK.b())};
    }
}
