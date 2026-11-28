package ssvz6b3;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.StrictMode;
import arfdww15.I1KGSb0S;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final XbU7b eszJ2B0a;

    public AAnYcst(XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
    }

    public static final int eLbhX59K(AssetManager assetManager, File file) {
        return ((Integer) I1KGSb0S.zDWsfFRp(assetManager, "addAssetPath", Integer.class, String.class, file.getPath())).intValue();
    }

    public final synchronized boolean aXYSYCVY(Context context, Set set) {
        StrictMode.ThreadPolicy threadPolicy;
        try {
            threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.allowThreadDiskReads();
                StrictMode.allowThreadDiskWrites();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            threadPolicy = null;
        }
        try {
            try {
                HashSet hashSet = new HashSet();
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    hashSet.add(this.eszJ2B0a.dUI84((String) it2.next()));
                }
                eszJ2B0a(context, hashSet);
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            } catch (Throwable th2) {
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th2;
            }
        } catch (Exception unused3) {
            if (threadPolicy == null) {
                return false;
            }
            StrictMode.setThreadPolicy(threadPolicy);
            return false;
        }
        return true;
    }

    public final synchronized void eszJ2B0a(Context context, Set set) {
        AssetManager assets = context.getAssets();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            eLbhX59K(assets, (File) it2.next());
        }
    }
}
