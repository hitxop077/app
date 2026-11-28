package androidx.compose.foundation;

import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.FjjWA4N;
import androidx.compose.ui.platform.MCUSO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FocusableKt {
    public static final FocusableKt$FocusableInNonTouchModeElement$1 aXYSYCVY;
    public static final FjjWA4N eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1] */
    static {
        eszJ2B0a = new FjjWA4N(Ctz0A.aXYSYCVY() ? new MY3jR() : Ctz0A.eszJ2B0a());
        aXYSYCVY = new androidx.compose.ui.node.Kuh1mAB7() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public boolean equals(Object other) {
                return this == other;
            }

            public int hashCode() {
                return AfGFIA.eszJ2B0a(this);
            }

            @Override // androidx.compose.ui.node.Kuh1mAB7
            /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
            public GMtmhHQ zDWsfFRp() {
                return new GMtmhHQ();
            }

            @Override // androidx.compose.ui.node.Kuh1mAB7
            /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
            public void qLLw0g(GMtmhHQ node) {
            }
        };
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        return jqavh.ivfTYNl(z10 ? new FocusableElement(vVpVRy) : androidx.compose.ui.JQAVH.eszJ2B0a);
    }
}
