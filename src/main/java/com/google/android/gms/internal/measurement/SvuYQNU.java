package com.google.android.gms.internal.measurement;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SvuYQNU extends ZbNvtLI {
    public int dUI84;
    public final byte[] eLbhX59K;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int zDWsfFRp;

    @Override // com.google.android.gms.internal.measurement.ZbNvtLI
    public final int eszJ2B0a(int i10) throws TcB7WRNu {
        if (i10 < 0) {
            throw TcB7WRNu.zzf();
        }
        int iZDWsfFRp = i10 + zDWsfFRp();
        if (iZDWsfFRp < 0) {
            throw TcB7WRNu.zzg();
        }
        int i11 = this.oZ7qYn;
        if (iZDWsfFRp > i11) {
            throw TcB7WRNu.zzi();
        }
        this.oZ7qYn = iZDWsfFRp;
        osx7Pl0E();
        return i11;
    }

    public final void osx7Pl0E() {
        int i10 = this.zDWsfFRp + this.ivfTYNl;
        this.zDWsfFRp = i10;
        int i11 = i10 - this.dUI84;
        int i12 = this.oZ7qYn;
        if (i11 <= i12) {
            this.ivfTYNl = 0;
            return;
        }
        int i13 = i11 - i12;
        this.ivfTYNl = i13;
        this.zDWsfFRp = i10 - i13;
    }

    @Override // com.google.android.gms.internal.measurement.ZbNvtLI
    public final int zDWsfFRp() {
        return this.osx7Pl0E - this.dUI84;
    }

    public SvuYQNU(byte[] bArr, int i10, int i11, boolean z10) {
        super();
        this.oZ7qYn = IntCompanionObject.MAX_VALUE;
        this.eLbhX59K = bArr;
        this.zDWsfFRp = i11 + i10;
        this.osx7Pl0E = i10;
        this.dUI84 = i10;
    }
}
