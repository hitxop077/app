package androidx.compose.foundation.lazy.layout;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends CancellationException {
    private final int itemOffset;
    private final androidx.compose.animation.core.Lx1jI previousAnimation;

    public XbU7b(int i10, androidx.compose.animation.core.Lx1jI lx1jI) {
        this.itemOffset = i10;
        this.previousAnimation = lx1jI;
    }

    public final int getItemOffset() {
        return this.itemOffset;
    }

    public final androidx.compose.animation.core.Lx1jI getPreviousAnimation() {
        return this.previousAnimation;
    }
}
