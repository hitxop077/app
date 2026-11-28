package subv8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface LNd998w extends AutoCloseable {
    void c1pvtY(int i10, byte[] bArr);

    @Override // java.lang.AutoCloseable
    void close();

    void eImdmIyv(int i10);

    void fk0tr(int i10, double d10);

    byte[] getBlob(int i10);

    int getColumnCount();

    String getColumnName(int i10);

    double getDouble(int i10);

    default int getInt(int i10) {
        return (int) getLong(i10);
    }

    long getLong(int i10);

    boolean iQJlO();

    boolean isNull(int i10);

    default boolean kYt7w(int i10) {
        return getLong(i10) != 0;
    }

    void mdZSo(int i10, String str);

    void reset();

    void sMxPLer(int i10, long j10);

    String xtQACAHT(int i10);
}
