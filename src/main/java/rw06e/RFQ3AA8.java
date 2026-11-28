package rw06e;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public FileChannel aXYSYCVY;
    public final String eszJ2B0a;

    public RFQ3AA8(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        this.eszJ2B0a = filename + ".lck";
    }

    public final void aXYSYCVY() {
        FileChannel fileChannel = this.aXYSYCVY;
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } finally {
            this.aXYSYCVY = null;
        }
    }

    public final void eszJ2B0a() throws IOException {
        if (this.aXYSYCVY != null) {
            return;
        }
        try {
            File file = new File(this.eszJ2B0a);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.aXYSYCVY = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = this.aXYSYCVY;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.aXYSYCVY = null;
            throw new IllegalStateException("Unable to lock file: '" + this.eszJ2B0a + "'.", th2);
        }
    }
}
