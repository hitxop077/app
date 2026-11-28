package fe6rs;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum ECK8f implements UvR31Td {
    INSTANCE;

    private static final AtomicReference zzb = new AtomicReference(null);

    @Override // fe6rs.UvR31Td
    public final O0DWnU zza() {
        return (O0DWnU) zzb.get();
    }

    public final void zzb(O0DWnU o0DWnU) {
        zzb.set(o0DWnU);
    }
}
