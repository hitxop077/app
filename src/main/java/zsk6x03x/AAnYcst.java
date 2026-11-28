package zsk6x03x;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import dkax3h0.GU39Hcg;
import java.util.ArrayList;
import java.util.List;
import p497q7.SFMiYa;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst implements com.google.android.material.floatingactionbutton.AAnYcst {
    public final ExtendedFloatingActionButton aXYSYCVY;
    public final ArrayList eLbhX59K = new ArrayList();
    public final Context eszJ2B0a;
    public GU39Hcg ivfTYNl;
    public GU39Hcg osx7Pl0E;
    public final zsk6x03x.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Property {
        public MY3jR(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f10) {
            int colorForState = extendedFloatingActionButton.gWHlGdCk.getColorForState(extendedFloatingActionButton.getDrawableState(), AAnYcst.this.aXYSYCVY.gWHlGdCk.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (dkax3h0.MY3jR.eszJ2B0a(0.0f, Color.alpha(colorForState) / 255.0f, f10.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f10.floatValue() == 1.0f) {
                extendedFloatingActionButton.wtGiK9b(extendedFloatingActionButton.gWHlGdCk);
            } else {
                extendedFloatingActionButton.wtGiK9b(colorStateListValueOf);
            }
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(dkax3h0.MY3jR.eszJ2B0a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.gWHlGdCk.getColorForState(extendedFloatingActionButton.getDrawableState(), AAnYcst.this.aXYSYCVY.gWHlGdCk.getDefaultColor()))));
        }
    }

    public AAnYcst(ExtendedFloatingActionButton extendedFloatingActionButton, zsk6x03x.MY3jR mY3jR) {
        this.aXYSYCVY = extendedFloatingActionButton;
        this.eszJ2B0a = extendedFloatingActionButton.getContext();
        this.zDWsfFRp = mY3jR;
    }

    @Override // com.google.android.material.floatingactionbutton.AAnYcst
    public GU39Hcg aXYSYCVY() {
        return this.osx7Pl0E;
    }

    @Override // com.google.android.material.floatingactionbutton.AAnYcst
    public void eszJ2B0a() {
        this.zDWsfFRp.aXYSYCVY();
    }

    @Override // com.google.android.material.floatingactionbutton.AAnYcst
    public AnimatorSet ivfTYNl() {
        return q1ORKN(uTIfLNK0());
    }

    @Override // com.google.android.material.floatingactionbutton.AAnYcst
    public final void oZ7qYn(GU39Hcg gU39Hcg) {
        this.osx7Pl0E = gU39Hcg;
    }

    @Override // com.google.android.material.floatingactionbutton.AAnYcst
    public void onAnimationStart(Animator animator) {
        this.zDWsfFRp.eLbhX59K(animator);
    }

    public AnimatorSet q1ORKN(GU39Hcg gU39Hcg) {
        ArrayList arrayList = new ArrayList();
        if (gU39Hcg.zPJpxWz("opacity")) {
            arrayList.add(gU39Hcg.osx7Pl0E("opacity", this.aXYSYCVY, View.ALPHA));
        }
        if (gU39Hcg.zPJpxWz("scale")) {
            arrayList.add(gU39Hcg.osx7Pl0E("scale", this.aXYSYCVY, View.SCALE_Y));
            arrayList.add(gU39Hcg.osx7Pl0E("scale", this.aXYSYCVY, View.SCALE_X));
        }
        if (gU39Hcg.zPJpxWz(SFMiYa.WIDTH)) {
            arrayList.add(gU39Hcg.osx7Pl0E(SFMiYa.WIDTH, this.aXYSYCVY, ExtendedFloatingActionButton.kTQyJgB));
        }
        if (gU39Hcg.zPJpxWz("height")) {
            arrayList.add(gU39Hcg.osx7Pl0E("height", this.aXYSYCVY, ExtendedFloatingActionButton.qfNLGfG));
        }
        if (gU39Hcg.zPJpxWz("paddingStart")) {
            arrayList.add(gU39Hcg.osx7Pl0E("paddingStart", this.aXYSYCVY, ExtendedFloatingActionButton.iKLSkMU1));
        }
        if (gU39Hcg.zPJpxWz("paddingEnd")) {
            arrayList.add(gU39Hcg.osx7Pl0E("paddingEnd", this.aXYSYCVY, ExtendedFloatingActionButton.pl7gz));
        }
        if (gU39Hcg.zPJpxWz("labelOpacity")) {
            arrayList.add(gU39Hcg.osx7Pl0E("labelOpacity", this.aXYSYCVY, new MY3jR(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        dkax3h0.AAnYcst.eszJ2B0a(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.AAnYcst
    public void rjljd6i() {
        this.zDWsfFRp.aXYSYCVY();
    }

    public final GU39Hcg uTIfLNK0() {
        GU39Hcg gU39Hcg = this.osx7Pl0E;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        if (this.ivfTYNl == null) {
            this.ivfTYNl = GU39Hcg.zDWsfFRp(this.eszJ2B0a, zDWsfFRp());
        }
        return (GU39Hcg) HicDZW.dUI84(this.ivfTYNl);
    }

    @Override // com.google.android.material.floatingactionbutton.AAnYcst
    public final List zPJpxWz() {
        return this.eLbhX59K;
    }
}
