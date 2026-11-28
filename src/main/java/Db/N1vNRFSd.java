package Db;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public boolean aXYSYCVY;
    public boolean dUI84;
    public boolean eLbhX59K;
    public boolean eszJ2B0a;
    public boolean ivfTYNl;
    public boolean mTWLV;
    public String oZ7qYn;
    public String osx7Pl0E;
    public boolean q1ORKN;
    public boolean qLLw0g;
    public Eb.AAnYcst rJCQt16;
    public MY3jR rjljd6i;
    public boolean uTIfLNK0;
    public boolean uYRSwDm;
    public boolean yxejkub;
    public boolean zDWsfFRp;
    public boolean zPJpxWz;

    public N1vNRFSd(AAnYcst json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.eszJ2B0a = json.osx7Pl0E().rjljd6i();
        this.aXYSYCVY = json.osx7Pl0E().zPJpxWz();
        this.eLbhX59K = json.osx7Pl0E().qLLw0g();
        this.zDWsfFRp = json.osx7Pl0E().rJCQt16();
        this.ivfTYNl = json.osx7Pl0E().uTIfLNK0();
        this.osx7Pl0E = json.osx7Pl0E().uYRSwDm();
        this.dUI84 = json.osx7Pl0E().dUI84();
        this.oZ7qYn = json.osx7Pl0E().ivfTYNl();
        this.rjljd6i = json.osx7Pl0E().osx7Pl0E();
        this.zPJpxWz = json.osx7Pl0E().yxejkub();
        json.osx7Pl0E().q1ORKN();
        this.qLLw0g = json.osx7Pl0E().oZ7qYn();
        this.q1ORKN = json.osx7Pl0E().zDWsfFRp();
        this.uTIfLNK0 = json.osx7Pl0E().eszJ2B0a();
        this.uYRSwDm = json.osx7Pl0E().aXYSYCVY();
        this.yxejkub = json.osx7Pl0E().eLbhX59K();
        this.mTWLV = json.osx7Pl0E().mTWLV();
        this.rJCQt16 = json.eszJ2B0a();
    }

    public final Eb.AAnYcst aXYSYCVY() {
        return this.rJCQt16;
    }

    public final void dUI84(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public final void eLbhX59K(boolean z10) {
        this.dUI84 = z10;
    }

    public final W7Cnq5 eszJ2B0a() {
        if (this.mTWLV) {
            if (!Intrinsics.areEqual(this.oZ7qYn, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (this.rjljd6i != MY3jR.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (this.ivfTYNl) {
            if (!Intrinsics.areEqual(this.osx7Pl0E, "    ")) {
                String str = this.osx7Pl0E;
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.osx7Pl0E).toString());
                    }
                }
            }
        } else if (!Intrinsics.areEqual(this.osx7Pl0E, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        return new W7Cnq5(this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp, this.yxejkub, this.ivfTYNl, this.aXYSYCVY, this.osx7Pl0E, this.dUI84, this.mTWLV, this.oZ7qYn, this.uYRSwDm, this.zPJpxWz, null, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.rjljd6i);
    }

    public final void ivfTYNl(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public final void osx7Pl0E(boolean z10) {
        this.eLbhX59K = z10;
    }

    public final void zDWsfFRp(boolean z10) {
        this.eszJ2B0a = z10;
    }
}
