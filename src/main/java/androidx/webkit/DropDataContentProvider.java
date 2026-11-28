package androidx.webkit;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import eti6s88.U080F;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DropDataContentProvider extends ContentProvider {
    public DropDataContentProviderBoundaryInterface njNibPNp;

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return eszJ2B0a().call(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("delete method is not supported.");
    }

    public final DropDataContentProviderBoundaryInterface eszJ2B0a() {
        if (this.njNibPNp == null) {
            DropDataContentProviderBoundaryInterface dropDataProvider = U080F.eLbhX59K().getDropDataProvider();
            this.njNibPNp = dropDataProvider;
            dropDataProvider.onCreate();
        }
        return this.njNibPNp;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return eszJ2B0a().getType(uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("Insert method is not supported.");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        return eszJ2B0a().openFile(this, uri);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return eszJ2B0a().query(uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("update method is not supported.");
    }
}
