package p054bl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.navigation.internal.BX.meAnPBps;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.util.MY3jR;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w implements RFQ3AA8 {
    public final Context eszJ2B0a;

    public LNd998w(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.eszJ2B0a = mContext;
    }

    public final boolean eLbhX59K(Set set) {
        Cursor cursorQuery;
        if (!set.isEmpty() && (cursorQuery = this.eszJ2B0a.getContentResolver().query(ContactsContract.RawContacts.CONTENT_URI, new String[]{PaytmDbTables$ContactLogColumns.CONTACT_ID}, "account_type= ?", new String[]{"com.whatsapp"}, null)) != null && cursorQuery.moveToNext()) {
            String string = cursorQuery.getString(0);
            cursorQuery.close();
            if (string != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p054bl.RFQ3AA8
    public Object eszJ2B0a(String str, Continuation continuation) {
        return Boxing.boxBoolean(eLbhX59K(aXYSYCVY(str)));
    }

    public final Set aXYSYCVY(String str) {
        Uri uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str));
        String[] strArr = {meAnPBps.eYdAyFB, "_id"};
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.eszJ2B0a.getContentResolver().query(uriWithAppendedPath, strArr, null, null, null);
                while (cursorQuery != null && cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                    Intrinsics.checkNotNull(string);
                    linkedHashSet.add(string);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return linkedHashSet;
                }
            } catch (Exception e10) {
                e10.getMessage();
                MY3jR.eLbhX59K(this.eszJ2B0a, e10, "ShareRepositoryImpl.getContactIdBasedOnPhone", "contact_lookup", MY3jR.EnumC1902MY3jR.MEDIUM);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return linkedHashSet;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }
}
