package androidx.compose.ui.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Pjwub implements JyjRhy {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final androidx.compose.runtime.FjjWA4N eLbhX59K = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(androidx.compose.ui.input.pointer.UvR31Td.eszJ2B0a(androidx.compose.ui.input.pointer.AXWzg4r.eszJ2B0a()), null, 2, null);
    public final androidx.compose.runtime.FjjWA4N eszJ2B0a = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public void aXYSYCVY(int i10) {
        eLbhX59K.setValue(androidx.compose.ui.input.pointer.UvR31Td.eszJ2B0a(i10));
    }

    public void eLbhX59K(boolean z10) {
        this.eszJ2B0a.setValue(Boolean.valueOf(z10));
    }

    @Override // androidx.compose.ui.platform.JyjRhy
    public boolean eszJ2B0a() {
        return ((Boolean) this.eszJ2B0a.getValue()).booleanValue();
    }
}
