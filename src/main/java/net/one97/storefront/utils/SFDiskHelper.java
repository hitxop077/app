package net.one97.storefront.utils;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0006J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/utils/SFDiskHelper;", "", "<init>", "()V", "fileReadWriteLockMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getFileReadWriteLockMap", "()Ljava/util/HashMap;", "writeObjectToDisk", "", "context", "Landroid/content/Context;", "obj", "filename", "readObjectFromDisk", "deleteAllFilesInCacheDir", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFDiskHelper {
    public static final SFDiskHelper INSTANCE = new SFDiskHelper();
    private static final HashMap<String, Boolean> fileReadWriteLockMap = new HashMap<>();
    public static final int $stable = 8;

    private SFDiskHelper() {
    }

    public final void deleteAllFilesInCacheDir(Context context) {
        File[] fileArrListFiles;
        if (context == null) {
            return;
        }
        File file = new File(context.getCacheDir(), SFConstants.SF_CACHE_DIR);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            Iterator it2 = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it2.hasNext()) {
                File file2 = (File) it2.next();
                if (file2.isFile()) {
                    file2.toString();
                    file2.delete();
                }
            }
        }
    }

    public final HashMap<String, Boolean> getFileReadWriteLockMap() {
        return fileReadWriteLockMap;
    }

    public final Object readObjectFromDisk(Context context, String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        if (context != null) {
            try {
                if (!fileReadWriteLockMap.containsKey(filename)) {
                    File file = new File(context.getCacheDir(), SFConstants.SF_CACHE_DIR);
                    if (!file.exists()) {
                        return null;
                    }
                    File file2 = new File(file, filename);
                    if (file2.exists()) {
                        return FilesKt.readText$default(file2, null, 1, null);
                    }
                    return null;
                }
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }
        fileReadWriteLockMap.containsKey(filename);
        return null;
    }

    public final void writeObjectToDisk(Context context, Object obj, String filename) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(filename, "filename");
        if (context == null) {
            return;
        }
        try {
            File file = new File(context.getCacheDir(), SFConstants.SF_CACHE_DIR);
            if (!file.exists()) {
                file.mkdir();
            }
            fileReadWriteLockMap.put(filename, Boolean.TRUE);
            FilesKt.writeText$default(new File(file, filename), obj.toString(), null, 2, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
        fileReadWriteLockMap.remove(filename);
    }
}
