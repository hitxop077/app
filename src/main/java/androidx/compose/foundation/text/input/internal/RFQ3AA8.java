package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.ui.platform.TEyEX;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static final void eLbhX59K(IntConsumer intConsumer, int i10) {
        intConsumer.accept(i10);
    }

    public final void aXYSYCVY(androidx.compose.foundation.text.PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, HandwritingGesture handwritingGesture, TEyEX tEyEX, Executor executor, final IntConsumer intConsumer, Function1<? super androidx.compose.ui.text.input.HicDZW, Unit> function1) {
        final int iQ1ORKN = pGzD6265 != null ? IJQvNt.eszJ2B0a.q1ORKN(pGzD6265, handwritingGesture, zKBAd, tEyEX, function1) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: androidx.compose.foundation.text.input.internal.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    RFQ3AA8.eLbhX59K(intConsumer, iQ1ORKN);
                }
            });
        } else {
            intConsumer.accept(iQ1ORKN);
        }
    }

    public final boolean zDWsfFRp(androidx.compose.foundation.text.PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (pGzD6265 != null) {
            return IJQvNt.eszJ2B0a.jdF33N(pGzD6265, previewableHandwritingGesture, zKBAd, cancellationSignal);
        }
        return false;
    }
}
