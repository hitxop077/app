package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 extends SFMiYa {
    public final Db.AAnYcst eLbhX59K;
    public int zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(XR9Xco writer, Db.AAnYcst json) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.eLbhX59K = json;
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void aXYSYCVY() {
        yxejkub(true);
        this.zDWsfFRp++;
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void eLbhX59K() {
        yxejkub(false);
        qLLw0g("\n");
        int i10 = this.zDWsfFRp;
        for (int i11 = 0; i11 < i10; i11++) {
            qLLw0g(this.eLbhX59K.osx7Pl0E().uYRSwDm());
        }
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void mTWLV() {
        osx7Pl0E(' ');
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void rJCQt16() {
        this.zDWsfFRp--;
    }

    @Override // kotlinx.serialization.json.internal.SFMiYa
    public void zDWsfFRp() {
        if (eszJ2B0a()) {
            yxejkub(false);
        } else {
            eLbhX59K();
        }
    }
}
