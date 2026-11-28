package fc6oya3h;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import p4g65ppv.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static Cursor aXYSYCVY(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, p4g65ppv.N1vNRFSd n1vNRFSd) {
        return eszJ2B0a(contentResolver, uri, strArr, str, strArr2, str2, n1vNRFSd != null ? (CancellationSignal) n1vNRFSd.aXYSYCVY() : null);
    }

    public static Cursor eszJ2B0a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) throws Exception {
        try {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        } catch (Exception e10) {
            if (e10 instanceof OperationCanceledException) {
                throw new VVpVRy();
            }
            throw e10;
        }
    }
}
