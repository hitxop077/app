package pg42gf77;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface RFQ3AA8 extends Closeable {
    default void cSo0B() {
        ydGaB1bU();
    }

    void dhljW();

    String getPath();

    void i8UtiT();

    boolean isOpen();

    boolean jG8vLKI();

    W7Cnq5 m8rcW6(String str);

    Cursor mnnFu(String str);

    Cursor n40GqHTQ(XbU7b xbU7b);

    int o8XBpFs(String str, int i10, ContentValues contentValues, String str2, Object[] objArr);

    Cursor oFBLnx7(XbU7b xbU7b, CancellationSignal cancellationSignal);

    void pYrsb();

    void qTUhfZ(String str);

    boolean roOlr();

    List sVizei();

    void vZ7b2(String str, Object[] objArr);

    void ydGaB1bU();
}
