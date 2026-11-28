package M8;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.StatFs;
import android.view.View;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class OTtpwH {
    public static Pair aXYSYCVY(View view, Context context, Bitmap bitmap) throws IOException {
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        String str = "Title - " + System.currentTimeMillis();
        File file = new File(context.getDir("bankmtpostpayment", 0).getAbsolutePath() + "/" + str + ".jpeg");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(compressFormat, 50, fileOutputStream);
        fileOutputStream.close();
        bitmap.recycle();
        view.setVisibility(8);
        return new Pair(FileProvider.oZ7qYn(context.getApplicationContext(), context.getApplicationContext().getPackageName() + ".provider", file), Uri.parse(file.getAbsolutePath()));
    }

    public static Pair eszJ2B0a(View view) {
        Bitmap bitmapViewToBitmap;
        Bitmap.CompressFormat format = Bitmap.CompressFormat.PNG;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(format, "format");
        view.setVisibility(0);
        if (view instanceof ScrollView) {
            ScrollView scrollView = (ScrollView) view;
            long height = scrollView.getChildAt(0).getHeight() * scrollView.getChildAt(0).getWidth() * 4;
            Runtime runtime = Runtime.getRuntime();
            if (runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory()) >= height) {
                bitmapViewToBitmap = BankMTPpsUtils.INSTANCE.scrollViewToBitmap(scrollView);
            } else {
                Toast.makeText(view.getContext(), view.getContext().getString(DfHk7.bank_pps_insufficient_storage_available), 0).show();
                bitmapViewToBitmap = null;
            }
        } else if (view.getMeasuredHeight() <= 0) {
            bitmapViewToBitmap = BankMTPpsUtils.INSTANCE.getBitmapFromView(view);
        } else {
            long height2 = view.getHeight() * view.getWidth() * 4;
            Runtime runtime2 = Runtime.getRuntime();
            if (runtime2.maxMemory() - (runtime2.totalMemory() - runtime2.freeMemory()) >= height2) {
                bitmapViewToBitmap = BankMTPpsUtils.INSTANCE.viewToBitmap(view);
            } else {
                Toast.makeText(view.getContext(), view.getContext().getString(DfHk7.bank_pps_insufficient_storage_available), 0).show();
                bitmapViewToBitmap = null;
            }
        }
        if (bitmapViewToBitmap == null) {
            return null;
        }
        Context applicationContext = view.getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        File file = new File(applicationContext.getDir("bankmtpostpayment", 0).getAbsolutePath());
        if (!file.exists()) {
            file.mkdir();
        }
        StatFs statFs = new StatFs(file.getAbsolutePath());
        long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        long j10 = 1048576;
        if (blockCountLong / j10 <= 0.1d) {
            File file2 = new File(applicationContext.getDir("bankmtpostpayment", 0).getAbsolutePath());
            if (file2.isDirectory()) {
                Iterator it2 = ArrayIteratorKt.iterator(file2.listFiles());
                while (it2.hasNext()) {
                    File file3 = (File) it2.next();
                    Intrinsics.checkNotNull(file3);
                    FilesKt.deleteRecursively(file3);
                }
            }
            file2.delete();
        }
        File file4 = new File(applicationContext.getDir("bankmtpostpayment", 0).getAbsolutePath());
        if (!file4.exists()) {
            file4.mkdir();
        }
        StatFs statFs2 = new StatFs(file4.getAbsolutePath());
        if ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / j10 > 0.1d) {
            bitmapViewToBitmap.getByteCount();
            return aXYSYCVY(view, applicationContext, bitmapViewToBitmap);
        }
        Toast.makeText(view.getContext(), view.getContext().getString(DfHk7.bank_pps_insufficient_storage_available), 0).show();
        return null;
    }
}
