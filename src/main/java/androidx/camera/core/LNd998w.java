package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import nuw20tz.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface LNd998w extends AutoCloseable {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        int ivfTYNl();

        int osx7Pl0E();

        ByteBuffer zDWsfFRp();
    }

    @Override // java.lang.AutoCloseable
    void close();

    int getFormat();

    int getHeight();

    int getWidth();

    void mO2eijT(Rect rect);

    Q5YIo nCkWf();

    MY3jR[] pv6OM();

    Rect rJZoEBN();

    Image sgXstV();
}
