package p369m0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VVpVRy extends Bv3FS {
    private final long throttleEndTimeMillis;

    public VVpVRy(long j10) {
        this("Fetch was throttled.", j10);
    }

    public long getThrottleEndTimeMillis() {
        return this.throttleEndTimeMillis;
    }

    public VVpVRy(String str, long j10) {
        super(str);
        this.throttleEndTimeMillis = j10;
    }
}
