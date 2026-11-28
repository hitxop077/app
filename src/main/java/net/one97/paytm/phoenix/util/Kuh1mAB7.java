package net.one97.paytm.phoenix.util;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Base64;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Kuh1mAB7 {
    public final ContentResolver aXYSYCVY;
    public final Uri eszJ2B0a;

    public Kuh1mAB7(Uri uri, ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.eszJ2B0a = uri;
        this.aXYSYCVY = contentResolver;
        contentResolver.takePersistableUriPermission(uri, 1);
    }

    public final String aXYSYCVY(String str) {
        if (str.length() > 0) {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 1) {
                YcaGN.eszJ2B0a.eszJ2B0a("PhoenixURIUtil", "file name : " + str + ",extension :" + CollectionsKt.last((List<? extends Object>) listSplit$default));
                return (String) CollectionsKt.last(listSplit$default);
            }
        }
        return null;
    }

    public final String eLbhX59K() {
        String strZDWsfFRp = zDWsfFRp();
        if (strZDWsfFRp == null || strZDWsfFRp.length() == 0) {
            return null;
        }
        return aXYSYCVY(strZDWsfFRp);
    }

    public final String eszJ2B0a() throws FileNotFoundException {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixURIUtil", "Thread for base 64 to string operation  : " + Thread.currentThread().getName());
        byte[] bArrOsx7Pl0E = osx7Pl0E();
        ycaGN.eszJ2B0a("PhoenixURIUtil", "File read completed");
        String strEncodeToString = bArrOsx7Pl0E != null ? Base64.encodeToString(bArrOsx7Pl0E, 0, bArrOsx7Pl0E.length, 2) : null;
        ycaGN.eszJ2B0a("PhoenixURIUtil", "File converted to base64");
        return strEncodeToString;
    }

    public final Long ivfTYNl() {
        try {
            Cursor cursorQuery = this.aXYSYCVY.query(this.eszJ2B0a, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_size");
                    cursorQuery.moveToFirst();
                    YcaGN.eszJ2B0a.eszJ2B0a("PhoenixURIUtil", "file size " + cursorQuery.getLong(columnIndex));
                    Long lValueOf = Long.valueOf(cursorQuery.getLong(columnIndex));
                    CloseableKt.closeFinally(cursorQuery, null);
                    return lValueOf;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(cursorQuery, th2);
                        throw th3;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final byte[] osx7Pl0E() throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = this.aXYSYCVY.openInputStream(this.eszJ2B0a);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpenInputStream);
            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            return bytes;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(inputStreamOpenInputStream, th2);
                throw th3;
            }
        }
    }

    public final String zDWsfFRp() {
        Cursor cursorQuery = this.aXYSYCVY.query(this.eszJ2B0a, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            int columnIndex = cursorQuery.getColumnIndex("_display_name");
            cursorQuery.moveToFirst();
            String string = cursorQuery.getString(columnIndex);
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixURIUtil", "file name " + string);
            CloseableKt.closeFinally(cursorQuery, null);
            return string;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(cursorQuery, th2);
                throw th3;
            }
        }
    }
}
