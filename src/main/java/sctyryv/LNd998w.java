package sctyryv;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import androidx.collection.H8UuVVi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import xg1i86h.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi(2);
    public static final Comparator aXYSYCVY = new Comparator() { // from class: sctyryv.RFQ3AA8
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LNd998w.eszJ2B0a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements MY3jR {
        public final ContentProviderClient eszJ2B0a;

        public AAnYcst(Context context, Uri uri) {
            this.eszJ2B0a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // sctyryv.LNd998w.MY3jR
        public Cursor aXYSYCVY(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.eszJ2B0a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // sctyryv.LNd998w.MY3jR
        public void close() {
            ContentProviderClient contentProviderClient = this.eszJ2B0a;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        static MY3jR eszJ2B0a(Context context, Uri uri) {
            return new AAnYcst(context, uri);
        }

        Cursor aXYSYCVY(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public String aXYSYCVY;
        public List eLbhX59K;
        public String eszJ2B0a;

        public RFQ3AA8(String str, String str2, List list) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Objects.equals(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Objects.equals(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Objects.equals(this.eLbhX59K, rfq3aa8.eLbhX59K);
        }

        public int hashCode() {
            return Objects.hash(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    public static List aXYSYCVY(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [sctyryv.LNd998w$MY3jR] */
    /* JADX WARN: Type inference failed for: r16v7 */
    public static W7Cnq5.AAnYcst[] dUI84(Context context, N1vNRFSd n1vNRFSd, String str, CancellationSignal cancellationSignal) {
        ?? r16;
        MY3jR mY3jR;
        boolean z10;
        zsspz4.MY3jR.eLbhX59K("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            MY3jR mY3jREszJ2B0a = MY3jR.eszJ2B0a(context, uriBuild);
            Cursor cursorAXYSYCVY = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                zsspz4.MY3jR.eLbhX59K("ContentQueryWrapper.query");
                try {
                    try {
                        cursorAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY(uriBuild, strArr, "query = ?", new String[]{n1vNRFSd.dUI84()}, null, cancellationSignal);
                        zsspz4.MY3jR.osx7Pl0E();
                        if (cursorAXYSYCVY == null || cursorAXYSYCVY.getCount() <= 0) {
                            mY3jR = mY3jREszJ2B0a;
                        } else {
                            int columnIndex = cursorAXYSYCVY.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursorAXYSYCVY.getColumnIndex("_id");
                            int columnIndex3 = cursorAXYSYCVY.getColumnIndex("file_id");
                            int columnIndex4 = cursorAXYSYCVY.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursorAXYSYCVY.getColumnIndex("font_weight");
                            int columnIndex6 = cursorAXYSYCVY.getColumnIndex("font_italic");
                            while (cursorAXYSYCVY.moveToNext()) {
                                int i10 = columnIndex != -1 ? cursorAXYSYCVY.getInt(columnIndex) : 0;
                                int i11 = columnIndex4 != -1 ? cursorAXYSYCVY.getInt(columnIndex4) : 0;
                                Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorAXYSYCVY.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorAXYSYCVY.getLong(columnIndex3));
                                int i12 = columnIndex5 != -1 ? cursorAXYSYCVY.getInt(columnIndex5) : 400;
                                if (columnIndex6 != -1) {
                                    z10 = true;
                                    if (cursorAXYSYCVY.getInt(columnIndex6) != 1) {
                                        z10 = false;
                                    }
                                } else {
                                    z10 = false;
                                }
                                arrayList2.add(W7Cnq5.AAnYcst.eszJ2B0a(uriWithAppendedId, i11, i12, z10, i10));
                                mY3jREszJ2B0a = mY3jREszJ2B0a;
                            }
                            mY3jR = mY3jREszJ2B0a;
                            arrayList = arrayList2;
                        }
                        if (cursorAXYSYCVY != null) {
                            cursorAXYSYCVY.close();
                        }
                        mY3jR.close();
                        return (W7Cnq5.AAnYcst[]) arrayList.toArray(new W7Cnq5.AAnYcst[0]);
                    } finally {
                        zsspz4.MY3jR.osx7Pl0E();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r16 = context;
                    if (cursorAXYSYCVY != null) {
                        cursorAXYSYCVY.close();
                    }
                    r16.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r16 = mY3jREszJ2B0a;
            }
        } catch (Throwable th4) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th4;
        }
    }

    public static boolean eLbhX59K(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals((byte[]) list.get(i10), (byte[]) list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int eszJ2B0a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return 0;
    }

    public static W7Cnq5.MY3jR ivfTYNl(Context context, List list, CancellationSignal cancellationSignal) {
        String strOZ7qYn;
        Typeface typefaceOZ7qYn;
        zsspz4.MY3jR.eLbhX59K("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) list.get(i10);
                if (Build.VERSION.SDK_INT < 31 || (typefaceOZ7qYn = Jg4Z0Io9.oZ7qYn((strOZ7qYn = n1vNRFSd.oZ7qYn()))) == null || Jg4Z0Io9.zPJpxWz(typefaceOZ7qYn) == null) {
                    ProviderInfo providerInfoOsx7Pl0E = osx7Pl0E(context.getPackageManager(), n1vNRFSd, context.getResources());
                    if (providerInfoOsx7Pl0E == null) {
                        return W7Cnq5.MY3jR.aXYSYCVY(1, null);
                    }
                    arrayList.add(dUI84(context, n1vNRFSd, providerInfoOsx7Pl0E.authority, cancellationSignal));
                } else {
                    arrayList.add(new W7Cnq5.AAnYcst[]{new W7Cnq5.AAnYcst(strOZ7qYn, n1vNRFSd.rjljd6i())});
                }
            }
            return W7Cnq5.MY3jR.eszJ2B0a(0, arrayList);
        } finally {
            zsspz4.MY3jR.osx7Pl0E();
        }
    }

    public static ProviderInfo osx7Pl0E(PackageManager packageManager, N1vNRFSd n1vNRFSd, Resources resources) {
        zsspz4.MY3jR.eLbhX59K("FontProvider.getProvider");
        try {
            List listZDWsfFRp = zDWsfFRp(n1vNRFSd, resources);
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(n1vNRFSd.ivfTYNl(), n1vNRFSd.osx7Pl0E(), listZDWsfFRp);
            ProviderInfo providerInfo = (ProviderInfo) eszJ2B0a.zDWsfFRp(rfq3aa8);
            if (providerInfo != null) {
                zsspz4.MY3jR.osx7Pl0E();
                return providerInfo;
            }
            String strIvfTYNl = n1vNRFSd.ivfTYNl();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strIvfTYNl, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strIvfTYNl);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(n1vNRFSd.osx7Pl0E())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strIvfTYNl + ", but package was not " + n1vNRFSd.osx7Pl0E());
            }
            List listAXYSYCVY = aXYSYCVY(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listAXYSYCVY, aXYSYCVY);
            for (int i10 = 0; i10 < listZDWsfFRp.size(); i10++) {
                ArrayList arrayList = new ArrayList((Collection) listZDWsfFRp.get(i10));
                Collections.sort(arrayList, aXYSYCVY);
                if (eLbhX59K(listAXYSYCVY, arrayList)) {
                    eszJ2B0a.osx7Pl0E(rfq3aa8, providerInfoResolveContentProvider);
                    zsspz4.MY3jR.osx7Pl0E();
                    return providerInfoResolveContentProvider;
                }
            }
            zsspz4.MY3jR.osx7Pl0E();
            return null;
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }

    public static List zDWsfFRp(N1vNRFSd n1vNRFSd, Resources resources) {
        return n1vNRFSd.aXYSYCVY() != null ? n1vNRFSd.aXYSYCVY() : z6zhp7pd.N1vNRFSd.eLbhX59K(resources, n1vNRFSd.eLbhX59K());
    }
}
