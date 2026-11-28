package androidx.room;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements subv8.LNd998w {
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public final /* synthetic */ subv8.LNd998w njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(subv8.LNd998w delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.njNibPNp = delegate;
    }

    @Override // subv8.LNd998w
    public void c1pvtY(int i10, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.njNibPNp.c1pvtY(i10, value);
    }

    @Override // subv8.LNd998w, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public void eImdmIyv(int i10) {
        this.njNibPNp.eImdmIyv(i10);
    }

    @Override // subv8.LNd998w
    public void fk0tr(int i10, double d10) {
        this.njNibPNp.fk0tr(i10, d10);
    }

    @Override // subv8.LNd998w
    public byte[] getBlob(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public int getColumnCount() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public String getColumnName(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public double getDouble(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public int getInt(int i10) {
        return this.njNibPNp.getInt(i10);
    }

    @Override // subv8.LNd998w
    public long getLong(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public boolean iQJlO() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public boolean isNull(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public boolean kYt7w(int i10) {
        return this.njNibPNp.kYt7w(i10);
    }

    @Override // subv8.LNd998w
    public void mdZSo(int i10, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.njNibPNp.mdZSo(i10, value);
    }

    @Override // subv8.LNd998w
    public void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // subv8.LNd998w
    public void sMxPLer(int i10, long j10) {
        this.njNibPNp.sMxPLer(i10, j10);
    }

    @Override // subv8.LNd998w
    public String xtQACAHT(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}
