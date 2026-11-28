package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        wzitIAJ8();
    }

    public final void wzitIAJ8() {
        ixFdeR(1);
        xAepMXB(new Fade(2)).xAepMXB(new ChangeBounds()).xAepMXB(new Fade(1));
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        wzitIAJ8();
    }
}
