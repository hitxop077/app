package i19vi2zz;

import android.content.Context;
import android.os.IBinder;
import f5zilcb.VVpVRy;
import uchv3v.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public Object aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Exception {
        public MY3jR(String str) {
            super(str);
        }

        public MY3jR(String str, Throwable th2) {
            super(str, th2);
        }
    }

    public N1vNRFSd(String str) {
        this.eszJ2B0a = str;
    }

    public final Object aXYSYCVY(Context context) throws MY3jR {
        if (this.aXYSYCVY == null) {
            VVpVRy.uTIfLNK0(context);
            Context contextIvfTYNl = JQAVH.ivfTYNl(context);
            if (contextIvfTYNl == null) {
                throw new MY3jR("Could not get remote context.");
            }
            try {
                this.aXYSYCVY = eszJ2B0a((IBinder) contextIvfTYNl.getClassLoader().loadClass(this.eszJ2B0a).newInstance());
            } catch (ClassNotFoundException e10) {
                throw new MY3jR("Could not load creator class.", e10);
            } catch (IllegalAccessException e11) {
                throw new MY3jR("Could not access creator.", e11);
            } catch (InstantiationException e12) {
                throw new MY3jR("Could not instantiate creator.", e12);
            }
        }
        return this.aXYSYCVY;
    }

    public abstract Object eszJ2B0a(IBinder iBinder);
}
