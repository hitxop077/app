package p269io.ktor.utils.io;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Gyx10a extends IOException {
    public Gyx10a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Gyx10a(Throwable th2) {
        super(th2 != null ? th2.getMessage() : null, th2);
    }

    public /* synthetic */ Gyx10a(Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : th2);
    }
}
