package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Db8eU7XV implements UvR31Td {
    public final String aXYSYCVY;
    public final Object[] eLbhX59K;
    public final QLaNltKD eszJ2B0a;
    public final int zDWsfFRp;

    public Db8eU7XV(QLaNltKD qLaNltKD, String str, Object[] objArr) {
        this.eszJ2B0a = qLaNltKD;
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

    @Override // com.google.crypto.tink.shaded.protobuf.UvR31Td
    public QLaNltKD aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UvR31Td
    public ZnYtB8l eLbhX59K() {
        return (this.zDWsfFRp & 1) == 1 ? ZnYtB8l.PROTO2 : ZnYtB8l.PROTO3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UvR31Td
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
