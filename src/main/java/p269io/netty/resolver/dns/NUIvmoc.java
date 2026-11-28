package p269io.netty.resolver.dns;

import Ea.AliKj1I;
import p269io.netty.util.internal.PGzD6265;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc extends RuntimeException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long serialVersionUID = 7485145036717494533L;
    private final AliKj1I code;

    private NUIvmoc(String str, AliKj1I aliKj1I) {
        super(str);
        this.code = aliKj1I;
    }

    public static NUIvmoc newStatic(String str, AliKj1I aliKj1I, Class<?> cls, String str2) {
        return (NUIvmoc) PGzD6265.zDWsfFRp(U080F.gbFHS2() >= 7 ? new NUIvmoc(str, aliKj1I, true) : new NUIvmoc(str, aliKj1I), cls, str2);
    }

    public AliKj1I getCode() {
        return this.code;
    }

    private NUIvmoc(String str, AliKj1I aliKj1I, boolean z10) {
        super(str, null, false, true);
        this.code = aliKj1I;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
