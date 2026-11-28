package net.one97.paytm.trustlogin;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.pairip.VMRunner;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class TrustLoginContentProvider extends ContentProvider {
    public static final UriMatcher njNibPNp;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        njNibPNp = uriMatcher;
        uriMatcher.addURI("net.one97.paytm.trustlogin.TrustInfo", PaytmDbTables$ContactLogColumns.USER, 1);
        uriMatcher.addURI("net.one97.paytm.trustlogin.TrustInfo", "user/token", 2);
        uriMatcher.addURI("net.one97.paytm.trustlogin.TrustInfo", "user/token/v2", 3);
        uriMatcher.addURI("net.one97.paytm.trustlogin.TrustInfo", "user/loggedIn/status", 4);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return (Cursor) VMRunner.invoke("UU937GSv9WcndhW4", new Object[]{this, uri, strArr, str, strArr2, str2});
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
