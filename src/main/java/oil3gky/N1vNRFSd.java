package oil3gky;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd {
    public static final MY3jR osx7Pl0E = new MY3jR();
    public final LNd998w aXYSYCVY;
    public final hw7y7j.AAnYcst eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final List ivfTYNl;
    public final ContentResolver zDWsfFRp;

    public N1vNRFSd(List list, LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst, ContentResolver contentResolver) {
        this(list, osx7Pl0E, lNd998w, aAnYcst, contentResolver);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    public final String aXYSYCVY(Uri uri) throws Throwable {
        Cursor cursorEszJ2B0a;
        Cursor cursor = null;
        try {
            cursorEszJ2B0a = this.aXYSYCVY.eszJ2B0a(uri);
            if (cursorEszJ2B0a != null) {
                try {
                    try {
                        if (cursorEszJ2B0a.moveToFirst()) {
                            String string = cursorEszJ2B0a.getString(0);
                            cursorEszJ2B0a.close();
                            return string;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorEszJ2B0a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SecurityException unused) {
                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                        Objects.toString(uri);
                    }
                    if (cursorEszJ2B0a != null) {
                        cursorEszJ2B0a.close();
                    }
                    return null;
                }
            }
            if (cursorEszJ2B0a != null) {
                cursorEszJ2B0a.close();
            }
            return null;
        } catch (SecurityException unused2) {
            cursorEszJ2B0a = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final boolean eLbhX59K(File file) {
        return this.eszJ2B0a.eszJ2B0a(file) && 0 < this.eszJ2B0a.eLbhX59K(file);
    }

    public int eszJ2B0a(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            inputStreamOpenInputStream = this.zDWsfFRp.openInputStream(uri);
            return com.bumptech.glide.load.MY3jR.aXYSYCVY(this.ivfTYNl, inputStreamOpenInputStream, this.eLbhX59K);
        } catch (IOException | NullPointerException unused) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Objects.toString(uri);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        } finally {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                }
            }
        }
    }

    public InputStream zDWsfFRp(Uri uri) throws Throwable {
        String strAXYSYCVY = aXYSYCVY(uri);
        if (TextUtils.isEmpty(strAXYSYCVY)) {
            return null;
        }
        File fileAXYSYCVY = this.eszJ2B0a.aXYSYCVY(strAXYSYCVY);
        if (!eLbhX59K(fileAXYSYCVY)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileAXYSYCVY);
        try {
            return this.zDWsfFRp.openInputStream(uriFromFile);
        } catch (NullPointerException e10) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e10));
        }
    }

    public N1vNRFSd(List list, MY3jR mY3jR, LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst, ContentResolver contentResolver) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = contentResolver;
        this.ivfTYNl = list;
    }
}
