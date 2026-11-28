package androidx.core.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import wodoxfe.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {
    public String gmzPK;
    public final Object njNibPNp;
    public final int vo5p9AUA;
    public AAnYcst zYD7SXW6;
    public static final String[] xINpNt2d = {"_display_name", "_size"};
    public static final File fdmP9GD = new File("/");
    public static final HashMap vskcqLTQ = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        File aXYSYCVY(Uri uri);

        Uri eszJ2B0a(File file);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static File[] eszJ2B0a(Context context) {
            return context.getExternalMediaDirs();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 implements AAnYcst {
        public final HashMap aXYSYCVY = new HashMap();
        public final String eszJ2B0a;

        public RFQ3AA8(String str) {
            this.eszJ2B0a = str;
        }

        @Override // androidx.core.content.FileProvider.AAnYcst
        public File aXYSYCVY(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Unable to find path from root: " + uri);
            }
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = (File) this.aXYSYCVY.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (zDWsfFRp(canonicalFile.getPath(), file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        public void eLbhX59K(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.aXYSYCVY.put(str, file.getCanonicalFile());
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e10);
            }
        }

        @Override // androidx.core.content.FileProvider.AAnYcst
        public Uri eszJ2B0a(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry entry = null;
                for (Map.Entry entry2 : this.aXYSYCVY.entrySet()) {
                    String path = ((File) entry2.getValue()).getPath();
                    if (zDWsfFRp(canonicalPath, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = ((File) entry.getValue()).getPath();
                return new Uri.Builder().scheme("content").authority(this.eszJ2B0a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }

        public final boolean zDWsfFRp(String str, String str2) {
            return FileProvider.qLLw0g(str).startsWith(FileProvider.qLLw0g(str2) + '/');
        }
    }

    public FileProvider() {
        this(0);
    }

    public static File aXYSYCVY(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    public static AAnYcst dUI84(Context context, String str, int i10) {
        AAnYcst aAnYcstZPJpxWz;
        HashMap map = vskcqLTQ;
        synchronized (map) {
            try {
                aAnYcstZPJpxWz = (AAnYcst) map.get(str);
                if (aAnYcstZPJpxWz == null) {
                    try {
                        try {
                            aAnYcstZPJpxWz = zPJpxWz(context, str, i10);
                            map.put(str, aAnYcstZPJpxWz);
                        } catch (XmlPullParserException e10) {
                            throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e10);
                        }
                    } catch (IOException e11) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcstZPJpxWz;
    }

    public static Object[] eLbhX59K(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[i10];
        System.arraycopy(objArr, 0, objArr2, 0, i10);
        return objArr2;
    }

    public static XmlResourceParser ivfTYNl(Context context, String str, ProviderInfo providerInfo, int i10) {
        if (providerInfo == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        if (providerInfo.metaData == null && i10 != 0) {
            Bundle bundle = new Bundle(1);
            providerInfo.metaData = bundle;
            bundle.putInt("android.support.FILE_PROVIDER_PATHS", i10);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData != null) {
            return xmlResourceParserLoadXmlMetaData;
        }
        throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    }

    public static Uri oZ7qYn(Context context, String str, File file) {
        return dUI84(context, str, 0).eszJ2B0a(file);
    }

    public static String qLLw0g(String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '/') ? str : str.substring(0, str.length() - 1);
    }

    public static int rjljd6i(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    public static String[] zDWsfFRp(String[] strArr, int i10) {
        String[] strArr2 = new String[i10];
        System.arraycopy(strArr, 0, strArr2, 0, i10);
        return strArr2;
    }

    public static AAnYcst zPJpxWz(Context context, String str, int i10) throws XmlPullParserException, IOException {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(str);
        XmlResourceParser xmlResourceParserIvfTYNl = ivfTYNl(context, str, context.getPackageManager().resolveContentProvider(str, 128), i10);
        while (true) {
            int next = xmlResourceParserIvfTYNl.next();
            if (next == 1) {
                return rfq3aa8;
            }
            if (next == 2) {
                String name = xmlResourceParserIvfTYNl.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserIvfTYNl.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserIvfTYNl.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    externalStorageDirectory = fdmP9GD;
                } else if ("files-path".equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] fileArrOZ7qYn = fc6oya3h.RFQ3AA8.oZ7qYn(context, null);
                    if (fileArrOZ7qYn.length > 0) {
                        externalStorageDirectory = fileArrOZ7qYn[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] fileArrDUI84 = fc6oya3h.RFQ3AA8.dUI84(context);
                    if (fileArrDUI84.length > 0) {
                        externalStorageDirectory = fileArrDUI84[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] fileArrEszJ2B0a = MY3jR.eszJ2B0a(context);
                    if (fileArrEszJ2B0a.length > 0) {
                        externalStorageDirectory = fileArrEszJ2B0a[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    rfq3aa8.eLbhX59K(attributeValue, aXYSYCVY(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority;
        if (str == null || str.trim().isEmpty()) {
            throw new SecurityException("Provider must have a non-empty authority");
        }
        String str2 = providerInfo.authority.split(";")[0];
        synchronized (this.njNibPNp) {
            this.gmzPK = str2;
        }
        HashMap map = vskcqLTQ;
        synchronized (map) {
            map.remove(str2);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return osx7Pl0E().aXYSYCVY(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileAXYSYCVY = osx7Pl0E().aXYSYCVY(uri);
        int iLastIndexOf = fileAXYSYCVY.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileAXYSYCVY.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        return ParcelFileDescriptor.open(osx7Pl0E().aXYSYCVY(uri), rjljd6i(str));
    }

    public final AAnYcst osx7Pl0E() {
        AAnYcst aAnYcst;
        synchronized (this.njNibPNp) {
            try {
                LNd998w.zDWsfFRp(this.gmzPK, "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                if (this.zYD7SXW6 == null) {
                    this.zYD7SXW6 = dUI84(getContext(), this.gmzPK, this.vo5p9AUA);
                }
                aAnYcst = this.zYD7SXW6;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcst;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i10;
        File fileAXYSYCVY = osx7Pl0E().aXYSYCVY(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = xINpNt2d;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i11 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i11] = "_display_name";
                i10 = i11 + 1;
                objArr[i11] = queryParameter == null ? fileAXYSYCVY.getName() : queryParameter;
            } else {
                if ("_size".equals(str3)) {
                    strArr3[i11] = "_size";
                    i10 = i11 + 1;
                    objArr[i11] = Long.valueOf(fileAXYSYCVY.length());
                }
            }
            i11 = i10;
        }
        String[] strArrZDWsfFRp = zDWsfFRp(strArr3, i11);
        Object[] objArrELbhX59K = eLbhX59K(objArr, i11);
        MatrixCursor matrixCursor = new MatrixCursor(strArrZDWsfFRp, 1);
        matrixCursor.addRow(objArrELbhX59K);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    public FileProvider(int i10) {
        this.njNibPNp = new Object();
        this.vo5p9AUA = i10;
    }
}
