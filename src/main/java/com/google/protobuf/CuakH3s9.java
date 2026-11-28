package com.google.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CuakH3s9 implements YcaGN {
    public final String aXYSYCVY;
    public final Object[] eLbhX59K;
    public final BgOcqi eszJ2B0a;
    public final int zDWsfFRp;

    public CuakH3s9(BgOcqi bgOcqi, String str, Object[] objArr) {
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

    @Override // com.google.protobuf.YcaGN
    public BgOcqi aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // com.google.protobuf.YcaGN
    public Db8eU7XV eLbhX59K() {
        return (this.zDWsfFRp & 1) == 1 ? Db8eU7XV.PROTO2 : Db8eU7XV.PROTO3;
    }

    @Override // com.google.protobuf.YcaGN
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
