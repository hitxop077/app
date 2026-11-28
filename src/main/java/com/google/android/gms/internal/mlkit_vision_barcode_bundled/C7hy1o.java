package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class C7hy1o extends AL02fFI {
    public final MkXy0K3 njNibPNp;
    public MkXy0K3 vo5p9AUA;

    public C7hy1o(MkXy0K3 mkXy0K3) {
        this.njNibPNp = mkXy0K3;
        if (mkXy0K3.jdF33N()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.vo5p9AUA = mkXy0K3.uTIfLNK0();
    }

    public static void zDWsfFRp(Object obj, Object obj2) {
        JyjRhy.eszJ2B0a().aXYSYCVY(obj.getClass()).osx7Pl0E(obj, obj2);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public final C7hy1o clone() {
        C7hy1o c7hy1o = (C7hy1o) this.njNibPNp.z3luKc(5, null, null);
        c7hy1o.vo5p9AUA = q1ORKN();
        return c7hy1o;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.XVd5q
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public final MkXy0K3 dUI84() {
        MkXy0K3 mkXy0K3Q1ORKN = q1ORKN();
        if (MkXy0K3.wtGiK9b(mkXy0K3Q1ORKN, true)) {
            return mkXy0K3Q1ORKN;
        }
        throw new XyHtCm(mkXy0K3Q1ORKN);
    }

    public final C7hy1o osx7Pl0E(MkXy0K3 mkXy0K3) {
        if (!this.njNibPNp.equals(mkXy0K3)) {
            if (!this.vo5p9AUA.jdF33N()) {
                uTIfLNK0();
            }
            zDWsfFRp(this.vo5p9AUA, mkXy0K3);
        }
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.TEyEX
    public final boolean rJCQt16() {
        return MkXy0K3.wtGiK9b(this.vo5p9AUA, false);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.XVd5q
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public MkXy0K3 q1ORKN() {
        if (!this.vo5p9AUA.jdF33N()) {
            return this.vo5p9AUA;
        }
        this.vo5p9AUA.eImdmIyv();
        return this.vo5p9AUA;
    }

    public void uTIfLNK0() {
        MkXy0K3 mkXy0K3UTIfLNK0 = this.njNibPNp.uTIfLNK0();
        zDWsfFRp(mkXy0K3UTIfLNK0, this.vo5p9AUA);
        this.vo5p9AUA = mkXy0K3UTIfLNK0;
    }

    public final void zPJpxWz() {
        if (this.vo5p9AUA.jdF33N()) {
            return;
        }
        uTIfLNK0();
    }
}
