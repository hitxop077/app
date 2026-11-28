package p591tb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface VI3TfJlk extends GU39Hcg {
    static /* synthetic */ void rjEcYLh(VI3TfJlk vI3TfJlk, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        vI3TfJlk.write(bArr, i10, i11);
    }

    void ax4dV(HicDZW hicDZW, long j10);

    long nMgzJAb(HicDZW hicDZW);

    void oZuW0(byte b10);

    void write(byte[] bArr, int i10, int i11);

    MY3jR zDWsfFRp();
}
