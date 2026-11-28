package wjevkne;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements wtq3v5k.LNd998w {
    @Override // wtq3v5k.LNd998w
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean encode(ByteBuffer byteBuffer, File file, wtq3v5k.HicDZW hicDZW) throws Throwable {
        try {
            wjvz9nzo.MY3jR.osx7Pl0E(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
