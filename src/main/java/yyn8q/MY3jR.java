package yyn8q;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum MY3jR implements com.google.android.gms.fido.fido2.api.common.MY3jR {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ES384(-35),
    ES512(-36);

    private final int zzb;

    MY3jR(int i10) {
        this.zzb = i10;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.MY3jR
    public int getAlgoValue() {
        return this.zzb;
    }
}
