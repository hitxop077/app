package p211gr;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Sk4GIh {
    public static int eszJ2B0a(InputStream inputStream) {
        if (inputStream instanceof B7jyquGm) {
            return ((B7jyquGm) inputStream).eszJ2B0a();
        }
        if (inputStream instanceof U080F) {
            return ((U080F) inputStream).zPJpxWz();
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                long size = channel != null ? channel.size() : 2147483647L;
                if (size < 2147483647L) {
                    return (int) size;
                }
            } catch (IOException unused) {
            }
        }
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        return jMaxMemory > 2147483647L ? IntCompanionObject.MAX_VALUE : (int) jMaxMemory;
    }
}
