package t113bffj;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LNd998w.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ Context eszJ2B0a;

        public MY3jR(Context context, String str) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = str;
        }

        @Override // t113bffj.LNd998w.MY3jR
        public File eszJ2B0a() {
            File cacheDir = this.eszJ2B0a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.aXYSYCVY != null ? new File(cacheDir, this.aXYSYCVY) : cacheDir;
        }
    }

    public XbU7b(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public XbU7b(Context context, String str, long j10) {
        super(new MY3jR(context, str), j10);
    }
}
