package androidx.room.support;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements pg42gf77.LNd998w, androidx.room.W7Cnq5 {
    public final pg42gf77.LNd998w fdmP9GD;
    public final File gmzPK;
    public final Context njNibPNp;
    public boolean pz7TsV;
    public final String vo5p9AUA;
    public androidx.room.XbU7b vskcqLTQ;
    public final int xINpNt2d;
    public final Callable zYD7SXW6;

    public VVpVRy(Context context, String str, File file, Callable callable, int i10, pg42gf77.LNd998w delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.njNibPNp = context;
        this.vo5p9AUA = str;
        this.gmzPK = file;
        this.zYD7SXW6 = callable;
        this.xINpNt2d = i10;
        this.fdmP9GD = delegate;
    }

    @Override // pg42gf77.LNd998w, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        getDelegate().close();
        this.pz7TsV = false;
    }

    public final void dUI84(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.njNibPNp.getDatabasePath(databaseName);
        androidx.room.XbU7b xbU7b = this.vskcqLTQ;
        androidx.room.XbU7b xbU7b2 = null;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
            xbU7b = null;
        }
        wksovz6.MY3jR mY3jR = new wksovz6.MY3jR(databaseName, this.njNibPNp.getFilesDir(), xbU7b.bsO5Vo);
        try {
            wksovz6.MY3jR.eLbhX59K(mY3jR, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    Intrinsics.checkNotNull(databasePath);
                    eszJ2B0a(databasePath, z10);
                    mY3jR.zDWsfFRp();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            try {
                Intrinsics.checkNotNull(databasePath);
                int iOZ7qYn = androidx.room.util.AAnYcst.oZ7qYn(databasePath);
                if (iOZ7qYn == this.xINpNt2d) {
                    mY3jR.zDWsfFRp();
                    return;
                }
                androidx.room.XbU7b xbU7b3 = this.vskcqLTQ;
                if (xbU7b3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
                } else {
                    xbU7b2 = xbU7b3;
                }
                if (xbU7b2.ivfTYNl(iOZ7qYn, this.xINpNt2d)) {
                    mY3jR.zDWsfFRp();
                    return;
                }
                if (this.njNibPNp.deleteDatabase(databaseName)) {
                    try {
                        eszJ2B0a(databasePath, z10);
                        Unit unit = Unit.INSTANCE;
                    } catch (IOException unused) {
                    }
                }
                mY3jR.zDWsfFRp();
            } catch (IOException unused2) {
                mY3jR.zDWsfFRp();
            }
        } catch (Throwable th2) {
            mY3jR.zDWsfFRp();
            throw th2;
        }
    }

    @Override // pg42gf77.LNd998w
    public pg42gf77.RFQ3AA8 elpzZmY() {
        if (!this.pz7TsV) {
            dUI84(true);
            this.pz7TsV = true;
        }
        return getDelegate().elpzZmY();
    }

    public final void eszJ2B0a(File file, boolean z10) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.vo5p9AUA != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.njNibPNp.getAssets().open(this.vo5p9AUA));
        } else if (this.gmzPK != null) {
            readableByteChannelNewChannel = new FileInputStream(this.gmzPK).getChannel();
        } else {
            Callable callable = this.zYD7SXW6;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
            } catch (Exception e10) {
                throw new IOException("inputStreamCallable exception on call", e10);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.njNibPNp.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        Intrinsics.checkNotNull(channel);
        androidx.room.util.N1vNRFSd.eszJ2B0a(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        Intrinsics.checkNotNull(fileCreateTempFile);
        ivfTYNl(fileCreateTempFile, z10);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    @Override // pg42gf77.LNd998w
    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    @Override // androidx.room.W7Cnq5
    public pg42gf77.LNd998w getDelegate() {
        return this.fdmP9GD;
    }

    public final void ivfTYNl(File file, boolean z10) {
        androidx.room.XbU7b xbU7b = this.vskcqLTQ;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
            xbU7b = null;
        }
        xbU7b.getClass();
    }

    public final void osx7Pl0E(androidx.room.XbU7b databaseConfiguration) {
        Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
        this.vskcqLTQ = databaseConfiguration;
    }

    @Override // pg42gf77.LNd998w
    public void setWriteAheadLoggingEnabled(boolean z10) {
        getDelegate().setWriteAheadLoggingEnabled(z10);
    }
}
