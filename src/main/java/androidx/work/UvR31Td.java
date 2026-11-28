package androidx.work;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UvR31Td {
    public static final Object eszJ2B0a(QChIE25g qChIE25g, String label, Function0 block) {
        Intrinsics.checkNotNullParameter(qChIE25g, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(block, "block");
        boolean zIsEnabled = qChIE25g.isEnabled();
        if (zIsEnabled) {
            try {
                qChIE25g.eszJ2B0a(label);
            } finally {
                InlineMarker.finallyStart(1);
                if (zIsEnabled) {
                    qChIE25g.zDWsfFRp();
                }
                InlineMarker.finallyEnd(1);
            }
        }
        return block.invoke();
    }
}
