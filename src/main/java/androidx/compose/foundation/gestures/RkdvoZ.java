package androidx.compose.foundation.gestures;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ extends CancellationException {
    public static final int $stable = 0;

    public RkdvoZ() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public RkdvoZ(String str) {
        super(str);
    }

    public /* synthetic */ RkdvoZ(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
