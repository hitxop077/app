package net.one97.paytm.phoenix.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class UvR31Td {
    public static final UvR31Td eszJ2B0a = new UvR31Td();

    public static /* synthetic */ File aXYSYCVY(UvR31Td uvR31Td, Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = ".png";
        }
        return uvR31Td.eszJ2B0a(context, str, str2);
    }

    public static final String dUI84(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return "file:///android_asset/" + fileName;
    }

    public static final boolean eLbhX59K(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        boolean zELbhX59K = true;
        if (!zDWsfFRp(file)) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            Intrinsics.checkNotNullExpressionValue(file2, "get(...)");
            zELbhX59K |= eLbhX59K(file2);
        }
        boolean zDelete = file.delete() | zELbhX59K;
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFileUtil", "deleteFile:" + file.getAbsolutePath() + " result:" + zDelete);
        return zDelete;
    }

    public static final boolean ivfTYNl(String absPath) {
        Intrinsics.checkNotNullParameter(absPath, "absPath");
        if (TextUtils.isEmpty(absPath)) {
            return false;
        }
        return zDWsfFRp(new File(absPath));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public static final String osx7Pl0E(Context context) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                } else {
                    packageInfo = null;
                }
                if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                    return applicationInfo.dataDir;
                }
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eLbhX59K("PhoenixFileUtil", "exception detail", th2);
            }
        } else {
            packageInfo = null;
            if (packageInfo != null) {
                return applicationInfo.dataDir;
            }
        }
        return null;
    }

    public static /* synthetic */ boolean qLLw0g(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return zPJpxWz(str, z10);
    }

    public static final boolean rjljd6i(String absPath) {
        Intrinsics.checkNotNullParameter(absPath, "absPath");
        if (ivfTYNl(absPath)) {
            return new File(absPath).isDirectory();
        }
        return false;
    }

    public static /* synthetic */ Uri uTIfLNK0(UvR31Td uvR31Td, Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = "png";
        }
        return uvR31Td.q1ORKN(context, str, str2);
    }

    public static /* synthetic */ Uri yxejkub(UvR31Td uvR31Td, Context context, Bitmap bitmap, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            str2 = "png";
        }
        return uvR31Td.uYRSwDm(context, bitmap, str, str2);
    }

    public static final boolean zDWsfFRp(File file) {
        return file != null && file.exists();
    }

    public static final boolean zPJpxWz(String absPath, boolean z10) {
        Intrinsics.checkNotNullParameter(absPath, "absPath");
        File file = new File(absPath);
        if (ivfTYNl(absPath) && !rjljd6i(absPath)) {
            if (!z10) {
                return false;
            }
            eLbhX59K(file);
        }
        try {
            file.mkdirs();
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eLbhX59K("PhoenixFileUtil", "exception detail", e10);
        }
        return zDWsfFRp(file);
    }

    public final File eszJ2B0a(Context context, String str, String suffix) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        String str2 = new SimpleDateFormat(p497q7.SFMiYa.CST_ISSUE_DETAIL_DATE_FORMAT, Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir == null) {
            return null;
        }
        if (str == null) {
            str = str2;
        }
        return File.createTempFile("Image_" + str, suffix, externalFilesDir);
    }

    public final FileInputStream oZ7qYn(String str) {
        Object objM429constructorimpl;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            objM429constructorimpl = Result.m429constructorimpl(new FileInputStream(file));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (FileInputStream) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public final Uri q1ORKN(Context context, String str, String mimeType) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("Scoped Storage ", "saveImageLocallyScopedStorage");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        String str2 = new SimpleDateFormat(p497q7.SFMiYa.CST_ISSUE_DETAIL_DATE_FORMAT, Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ContentValues contentValues = new ContentValues();
        if (str == null) {
            str = str2;
        }
        contentValues.put("_display_name", "Image_" + str);
        contentValues.put("mime_type", "image/" + mimeType);
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        OutputStream outputStreamOpenOutputStream = uriInsert != null ? contentResolver.openOutputStream(uriInsert) : null;
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.flush();
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
        ycaGN.eszJ2B0a("Scoped Storage ", "saveImageLocallyScopedStorage and bitmap save status: " + uriInsert + " ");
        return uriInsert;
    }

    public final Uri uYRSwDm(Context context, Bitmap bitmap, String str, String mimeType) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("Scoped Storage ", "saveImageLocallyScopedStorage");
        String str2 = new SimpleDateFormat(p497q7.SFMiYa.CST_ISSUE_DETAIL_DATE_FORMAT, Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        ContentValues contentValues = new ContentValues();
        if (str == null) {
            str = str2;
        }
        contentValues.put("_display_name", "Image_" + str);
        contentValues.put("mime_type", "image/" + mimeType);
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        OutputStream outputStreamOpenOutputStream = uriInsert != null ? contentResolver.openOutputStream(uriInsert) : null;
        Boolean boolValueOf = outputStreamOpenOutputStream != null ? Boolean.valueOf(bitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStreamOpenOutputStream)) : null;
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.flush();
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
        ycaGN.eszJ2B0a("Scoped Storage ", "saveImageLocallyScopedStorage and bitmap save status: " + uriInsert + " " + boolValueOf);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return uriInsert;
        }
        return null;
    }
}
