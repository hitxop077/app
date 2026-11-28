package net.one97.paytm.upi.common.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.StatFs;
import android.view.View;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();

    public static /* synthetic */ Pair osx7Pl0E(VVpVRy vVpVRy, View view, int i10, Bitmap.CompressFormat compressFormat, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        return vVpVRy.ivfTYNl(view, i10, compressFormat);
    }

    public final void aXYSYCVY(Uri uri) {
        if (uri != null) {
            File file = new File(uri.toString());
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public final boolean eLbhX59K(Context context) {
        File file = new File(context.getDir("upi", 0).getAbsolutePath());
        if (!file.exists()) {
            file.mkdir();
        }
        StatFs statFs = new StatFs(file.getAbsolutePath());
        return ((double) ((statFs.getBlockSizeLong() * statFs.getBlockCountLong()) / ((long) 1048576))) > 0.1d;
    }

    public final boolean eszJ2B0a(Context context) {
        File file = new File(context.getDir("upi", 0).getAbsolutePath());
        if (file.isDirectory()) {
            Iterator it2 = ArrayIteratorKt.iterator(file.listFiles());
            while (it2.hasNext()) {
                File file2 = (File) it2.next();
                Intrinsics.checkNotNull(file2);
                FilesKt.deleteRecursively(file2);
            }
        }
        return file.delete();
    }

    public final Pair ivfTYNl(View view, int i10, Bitmap.CompressFormat format) {
        Bitmap bitmapMTWLV;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(format, "format");
        view.setVisibility(0);
        if (view instanceof ScrollView) {
            bitmapMTWLV = ZTkvew3.dhljW((ScrollView) view);
        } else {
            bitmapMTWLV = view.getMeasuredHeight() <= 0 ? ZTkvew3.mTWLV(view) : ZTkvew3.yRhi0ouT(view);
        }
        Bitmap bitmap = bitmapMTWLV;
        if (bitmap == null) {
            return null;
        }
        Context applicationContext = view.getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (!eLbhX59K(applicationContext)) {
            eszJ2B0a(applicationContext);
        }
        if (eLbhX59K(applicationContext)) {
            return zDWsfFRp(view, i10, applicationContext, bitmap, format);
        }
        Toast.makeText(view.getContext(), applicationContext.getString(net.one97.paytm.upi.Gyx10a.upi_insufficient_storage_available), 0).show();
        return null;
    }

    public final Pair zDWsfFRp(View view, int i10, Context context, Bitmap bitmap, Bitmap.CompressFormat compressFormat) throws IOException {
        String str = context.getString(net.one97.paytm.upi.Gyx10a.title) + " - " + System.currentTimeMillis();
        File file = new File(context.getDir("upi", 0).getAbsolutePath() + "/" + str + fhlIYZ.CSF);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(compressFormat, 50, fileOutputStream);
        fileOutputStream.close();
        bitmap.recycle();
        view.setVisibility(i10);
        return new Pair(FileProvider.oZ7qYn(context.getApplicationContext(), context.getApplicationContext().getPackageName() + ".provider", file), Uri.parse(file.getAbsolutePath()));
    }
}
