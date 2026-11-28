package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I implements B7jyquGm {
    public final kotlinx.coroutines.QLaNltKD njNibPNp;

    public AliKj1I(kotlinx.coroutines.QLaNltKD qLaNltKD) {
        this.njNibPNp = qLaNltKD;
    }

    public final kotlinx.coroutines.QLaNltKD eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        kotlinx.coroutines.YcaGN.zDWsfFRp(this.njNibPNp, new CuakH3s9());
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        kotlinx.coroutines.YcaGN.zDWsfFRp(this.njNibPNp, new CuakH3s9());
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
    }
}
