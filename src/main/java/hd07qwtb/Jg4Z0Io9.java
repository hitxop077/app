package hd07qwtb;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Jg4Z0Io9 implements Closeable, AutoCloseable {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        Jg4Z0Io9 build();

        MY3jR eszJ2B0a(Context context);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        eszJ2B0a().close();
    }

    public abstract cjh72uj.LNd998w eszJ2B0a();

    public abstract JmXmcSi ivfTYNl();
}
