package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Q5YIo implements YcaGN {
    public final String aXYSYCVY;
    public final Object[] eLbhX59K;
    public final BgOcqi eszJ2B0a;
    public final int zDWsfFRp;

    public Q5YIo(BgOcqi bgOcqi, String str, Object[] objArr) {
        this.eszJ2B0a = bgOcqi;
        this.aXYSYCVY = str;
        this.eLbhX59K = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.zDWsfFRp = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.zDWsfFRp = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.YcaGN
    public BgOcqi aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // androidx.datastore.preferences.protobuf.YcaGN
    public B7egvu eLbhX59K() {
        int i10 = this.zDWsfFRp;
        if ((i10 & 1) != 0) {
            return B7egvu.PROTO2;
        }
        return (i10 & 4) == 4 ? B7egvu.EDITIONS : B7egvu.PROTO3;
    }

    @Override // androidx.datastore.preferences.protobuf.YcaGN
    public boolean eszJ2B0a() {
        return (this.zDWsfFRp & 2) == 2;
    }

    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public Object[] zDWsfFRp() {
        return this.eLbhX59K;
    }
}
