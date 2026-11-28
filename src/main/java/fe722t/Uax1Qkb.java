package fe722t;

import android.content.Context;
import app.metrics.analytics.NativeCrypto;
import java.io.File;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Uax1Qkb {
    public static final Object aXYSYCVY = new Object();
    public static volatile androidx.datastore.core.HicDZW eszJ2B0a;

    public static final androidx.datastore.core.HicDZW aXYSYCVY(final Context context) {
        androidx.datastore.core.HicDZW hicDZWELbhX59K;
        androidx.datastore.core.HicDZW hicDZW = eszJ2B0a;
        if (hicDZW != null) {
            return hicDZW;
        }
        synchronized (aXYSYCVY) {
            hicDZWELbhX59K = eszJ2B0a;
            if (hicDZWELbhX59K == null) {
                hicDZWELbhX59K = androidx.datastore.preferences.core.N1vNRFSd.eLbhX59K(androidx.datastore.preferences.core.N1vNRFSd.eszJ2B0a, new o13po.AAnYcst(new Function1() { // from class: fe722t.Pjwub
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Uax1Qkb.eLbhX59K((androidx.datastore.core.LNd998w) obj);
                    }
                }), null, null, new Function0() { // from class: fe722t.PUGL0nwi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Uax1Qkb.zDWsfFRp(context);
                    }
                }, 6, null);
                eszJ2B0a = hicDZWELbhX59K;
            }
        }
        return hicDZWELbhX59K;
    }

    public static final androidx.datastore.preferences.core.XbU7b eLbhX59K(androidx.datastore.core.LNd998w lNd998w) {
        JyjRhy.aXYSYCVY = true;
        JyjRhy.ivfTYNl = null;
        JyjRhy.osx7Pl0E = null;
        JyjRhy.eLbhX59K = null;
        JyjRhy.zDWsfFRp = null;
        return androidx.datastore.preferences.core.W7Cnq5.eszJ2B0a();
    }

    public static final File zDWsfFRp(Context context) {
        return eszJ2B0a(context.getApplicationContext());
    }

    public static final File eszJ2B0a(Context context) {
        String str = RMYshdd.wUvyXPgrZ;
        String str2 = NativeCrypto.ivfTYNl() + ".preferences_pb";
        File file = new File(context.getNoBackupFilesDir(), "datastore");
        file.mkdirs();
        File file2 = new File(file, str2);
        if (!file2.exists()) {
            File file3 = new File(new File(context.getFilesDir(), "datastore"), str2);
            try {
                try {
                    if (file3.exists()) {
                        File file4 = new File(file2.getParentFile(), str2 + str);
                        file4.delete();
                        FilesKt.copyTo$default(file3, file4, true, 0, 4, null);
                        if (file4.renameTo(file2)) {
                            file3.delete();
                        } else {
                            file4.delete();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    return file2;
                } catch (Exception unused) {
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Exception unused2) {
                new File(file2.getParentFile(), str2 + str).delete();
                return file2;
            }
        }
        return file2;
    }
}
