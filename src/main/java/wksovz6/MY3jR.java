package wksovz6;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C2322MY3jR ivfTYNl = new C2322MY3jR(null);
    public static final Map osx7Pl0E = new HashMap();
    public final File aXYSYCVY;
    public final Lock eLbhX59K;
    public final boolean eszJ2B0a;
    public FileChannel zDWsfFRp;

    /* JADX INFO: renamed from: wksovz6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2322MY3jR {
        public /* synthetic */ C2322MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lock aXYSYCVY(String str) {
            Lock lock;
            synchronized (MY3jR.osx7Pl0E) {
                try {
                    Map map = MY3jR.osx7Pl0E;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lock;
        }

        public C2322MY3jR() {
        }
    }

    public MY3jR(String name, File file, boolean z10) {
        File file2;
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = z10;
        if (file != null) {
            file2 = new File(file, name + ".lck");
        } else {
            file2 = null;
        }
        this.aXYSYCVY = file2;
        this.eLbhX59K = ivfTYNl.aXYSYCVY(name);
    }

    public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = mY3jR.eszJ2B0a;
        }
        mY3jR.aXYSYCVY(z10);
    }

    public final void aXYSYCVY(boolean z10) {
        this.eLbhX59K.lock();
        if (z10) {
            try {
                File file = this.aXYSYCVY;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.aXYSYCVY).getChannel();
                channel.lock();
                this.zDWsfFRp = channel;
            } catch (IOException unused) {
                this.zDWsfFRp = null;
            }
        }
    }

    public final void zDWsfFRp() {
        try {
            FileChannel fileChannel = this.zDWsfFRp;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.eLbhX59K.unlock();
    }
}
