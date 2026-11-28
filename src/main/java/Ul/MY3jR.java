package Ul;

import android.animation.Animator;
import android.transition.Slide;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends Slide {
    public final int njNibPNp;
    public final int vo5p9AUA;

    public MY3jR(int i10, int i11) {
        super(i10);
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    @Override // android.transition.Slide, android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        setSlideEdge(this.vo5p9AUA);
        if (viewGroup == null || view == null || transitionValues == null || transitionValues2 == null) {
            return null;
        }
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }
}
