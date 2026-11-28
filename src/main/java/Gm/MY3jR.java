package Gm;

import Z6.LNd998w;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u000e"}, d2 = {"LGm/MY3jR;", "", "", "zoom", "scannerPref", "<init>", "(II)V", "LZ6/LNd998w;", "aXYSYCVY", "()LZ6/LNd998w;", "eszJ2B0a", "I", "eLbhX59K", "()I", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("scannerPref")
    private final int scannerPref;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("zoom")
    private final int zoom;

    /* JADX WARN: Illegal instructions before constructor call */
    public MY3jR() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }

    public final LNd998w aXYSYCVY() {
        int i10 = this.scannerPref;
        if (i10 != 1) {
            return i10 != 2 ? LNd998w.ZXING_AND_MLKIT : LNd998w.MLKIT;
        }
        return LNd998w.ZXING;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final int getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final int getScannerPref() {
        return this.scannerPref;
    }

    public MY3jR(int i10, int i11) {
        this.zoom = i10;
        this.scannerPref = i11;
    }

    public /* synthetic */ MY3jR(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 9 : i10, (i12 & 2) != 0 ? 0 : i11);
    }
}
