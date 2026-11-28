package j7p73;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import z6zhp7pd.GU39Hcg;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends XbU7b implements Animatable {
    public Animator.AnimatorListener fdmP9GD;
    public Context gmzPK;
    public final Drawable.Callback pz7TsV;
    public C1469RFQ3AA8 vo5p9AUA;
    public ArrayList vskcqLTQ;
    public LNd998w xINpNt2d;
    public ArgbEvaluator zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(RFQ3AA8.this.vskcqLTQ);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((j7p73.AAnYcst) arrayList.get(i10)).aXYSYCVY(RFQ3AA8.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(RFQ3AA8.this.vskcqLTQ);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((j7p73.AAnYcst) arrayList.get(i10)).eLbhX59K(RFQ3AA8.this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Drawable.Callback {
        public MY3jR() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            RFQ3AA8.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            RFQ3AA8.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            RFQ3AA8.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: j7p73.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1469RFQ3AA8 extends Drawable.ConstantState {
        public W7Cnq5 aXYSYCVY;
        public AnimatorSet eLbhX59K;
        public int eszJ2B0a;
        public androidx.collection.MY3jR ivfTYNl;
        public ArrayList zDWsfFRp;

        public C1469RFQ3AA8(Context context, C1469RFQ3AA8 c1469rfq3aa8, Drawable.Callback callback, Resources resources) {
            if (c1469rfq3aa8 != null) {
                this.eszJ2B0a = c1469rfq3aa8.eszJ2B0a;
                W7Cnq5 w7Cnq5 = c1469rfq3aa8.aXYSYCVY;
                if (w7Cnq5 != null) {
                    Drawable.ConstantState constantState = w7Cnq5.getConstantState();
                    if (resources != null) {
                        this.aXYSYCVY = (W7Cnq5) constantState.newDrawable(resources);
                    } else {
                        this.aXYSYCVY = (W7Cnq5) constantState.newDrawable();
                    }
                    W7Cnq5 w7Cnq6 = (W7Cnq5) this.aXYSYCVY.mutate();
                    this.aXYSYCVY = w7Cnq6;
                    w7Cnq6.setCallback(callback);
                    this.aXYSYCVY.setBounds(c1469rfq3aa8.aXYSYCVY.getBounds());
                    this.aXYSYCVY.dUI84(false);
                }
                ArrayList arrayList = c1469rfq3aa8.zDWsfFRp;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.zDWsfFRp = new ArrayList(size);
                    this.ivfTYNl = new androidx.collection.MY3jR(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = (Animator) c1469rfq3aa8.zDWsfFRp.get(i10);
                        Animator animatorClone = animator.clone();
                        String str = (String) c1469rfq3aa8.ivfTYNl.get(animator);
                        animatorClone.setTarget(this.aXYSYCVY.eLbhX59K(str));
                        this.zDWsfFRp.add(animatorClone);
                        this.ivfTYNl.put(animatorClone, str);
                    }
                    eszJ2B0a();
                }
            }
        }

        public void eszJ2B0a() {
            if (this.eLbhX59K == null) {
                this.eLbhX59K = new AnimatorSet();
            }
            this.eLbhX59K.playTogether(this.zDWsfFRp);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.eszJ2B0a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public RFQ3AA8() {
        this(null, null, null);
    }

    public static boolean dUI84(AnimatedVectorDrawable animatedVectorDrawable, j7p73.AAnYcst aAnYcst) {
        return animatedVectorDrawable.unregisterAnimationCallback(aAnYcst.eszJ2B0a());
    }

    public static void eLbhX59K(AnimatedVectorDrawable animatedVectorDrawable, j7p73.AAnYcst aAnYcst) {
        animatedVectorDrawable.registerAnimationCallback(aAnYcst.eszJ2B0a());
    }

    public static RFQ3AA8 eszJ2B0a(Context context, int i10) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(context);
        Drawable drawableIvfTYNl = GU39Hcg.ivfTYNl(context.getResources(), i10, context.getTheme());
        rfq3aa8.njNibPNp = drawableIvfTYNl;
        drawableIvfTYNl.setCallback(rfq3aa8.pz7TsV);
        rfq3aa8.xINpNt2d = new LNd998w(rfq3aa8.njNibPNp.getConstantState());
        return rfq3aa8;
    }

    public void aXYSYCVY(j7p73.AAnYcst aAnYcst) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            eLbhX59K((AnimatedVectorDrawable) drawable, aAnYcst);
            return;
        }
        if (aAnYcst == null) {
            return;
        }
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = new ArrayList();
        }
        if (this.vskcqLTQ.contains(aAnYcst)) {
            return;
        }
        this.vskcqLTQ.add(aAnYcst);
        if (this.fdmP9GD == null) {
            this.fdmP9GD = new AAnYcst();
        }
        this.vo5p9AUA.eLbhX59K.addListener(this.fdmP9GD);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.eszJ2B0a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            return kvnq9ju.MY3jR.aXYSYCVY(drawable);
        }
        return false;
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.vo5p9AUA.aXYSYCVY.draw(canvas);
        if (this.vo5p9AUA.eLbhX59K.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? kvnq9ju.MY3jR.zDWsfFRp(drawable) : this.vo5p9AUA.aXYSYCVY.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.vo5p9AUA.eszJ2B0a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? kvnq9ju.MY3jR.ivfTYNl(drawable) : this.vo5p9AUA.aXYSYCVY.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.njNibPNp != null) {
            return new LNd998w(this.njNibPNp.getConstantState());
        }
        return null;
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.getIntrinsicHeight() : this.vo5p9AUA.aXYSYCVY.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.getIntrinsicWidth() : this.vo5p9AUA.aXYSYCVY.getIntrinsicWidth();
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.getOpacity() : this.vo5p9AUA.aXYSYCVY.getOpacity();
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.dUI84(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, j7p73.MY3jR.ivfTYNl);
                    int resourceId = typedArrayQLLw0g.getResourceId(0, 0);
                    if (resourceId != 0) {
                        W7Cnq5 w7Cnq5AXYSYCVY = W7Cnq5.aXYSYCVY(resources, resourceId, theme);
                        w7Cnq5AXYSYCVY.dUI84(false);
                        w7Cnq5AXYSYCVY.setCallback(this.pz7TsV);
                        W7Cnq5 w7Cnq5 = this.vo5p9AUA.aXYSYCVY;
                        if (w7Cnq5 != null) {
                            w7Cnq5.setCallback(null);
                        }
                        this.vo5p9AUA.aXYSYCVY = w7Cnq5AXYSYCVY;
                    }
                    typedArrayQLLw0g.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, j7p73.MY3jR.osx7Pl0E);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.gmzPK;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        ivfTYNl(string, N1vNRFSd.eszJ2B0a(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.vo5p9AUA.eszJ2B0a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? kvnq9ju.MY3jR.oZ7qYn(drawable) : this.vo5p9AUA.aXYSYCVY.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.vo5p9AUA.eLbhX59K.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.isStateful() : this.vo5p9AUA.aXYSYCVY.isStateful();
    }

    public final void ivfTYNl(String str, Animator animator) {
        animator.setTarget(this.vo5p9AUA.aXYSYCVY.eLbhX59K(str));
        C1469RFQ3AA8 c1469rfq3aa8 = this.vo5p9AUA;
        if (c1469rfq3aa8.zDWsfFRp == null) {
            c1469rfq3aa8.zDWsfFRp = new ArrayList();
            this.vo5p9AUA.ivfTYNl = new androidx.collection.MY3jR();
        }
        this.vo5p9AUA.zDWsfFRp.add(animator);
        this.vo5p9AUA.ivfTYNl.put(animator, str);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.vo5p9AUA.aXYSYCVY.setBounds(rect);
        }
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.setLevel(i10) : this.vo5p9AUA.aXYSYCVY.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.setState(iArr) : this.vo5p9AUA.aXYSYCVY.setState(iArr);
    }

    public boolean osx7Pl0E(j7p73.AAnYcst aAnYcst) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            dUI84((AnimatedVectorDrawable) drawable, aAnYcst);
        }
        ArrayList arrayList = this.vskcqLTQ;
        if (arrayList == null || aAnYcst == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(aAnYcst);
        if (this.vskcqLTQ.size() == 0) {
            zDWsfFRp();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.vo5p9AUA.aXYSYCVY.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.zPJpxWz(drawable, z10);
        } else {
            this.vo5p9AUA.aXYSYCVY.setAutoMirrored(z10);
        }
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.uYRSwDm(drawable, i10);
        } else {
            this.vo5p9AUA.aXYSYCVY.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.yxejkub(drawable, colorStateList);
        } else {
            this.vo5p9AUA.aXYSYCVY.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.mTWLV(drawable, mode);
        } else {
            this.vo5p9AUA.aXYSYCVY.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.vo5p9AUA.aXYSYCVY.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.vo5p9AUA.eLbhX59K.isStarted()) {
                return;
            }
            this.vo5p9AUA.eLbhX59K.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.vo5p9AUA.eLbhX59K.end();
        }
    }

    public final void zDWsfFRp() {
        Animator.AnimatorListener animatorListener = this.fdmP9GD;
        if (animatorListener != null) {
            this.vo5p9AUA.eLbhX59K.removeListener(animatorListener);
            this.fdmP9GD = null;
        }
    }

    public RFQ3AA8(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.vo5p9AUA.aXYSYCVY.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends Drawable.ConstantState {
        public final Drawable.ConstantState eszJ2B0a;

        public LNd998w(Drawable.ConstantState constantState) {
            this.eszJ2B0a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.eszJ2B0a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.eszJ2B0a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Drawable drawableNewDrawable = this.eszJ2B0a.newDrawable();
            rfq3aa8.njNibPNp = drawableNewDrawable;
            drawableNewDrawable.setCallback(rfq3aa8.pz7TsV);
            return rfq3aa8;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Drawable drawableNewDrawable = this.eszJ2B0a.newDrawable(resources);
            rfq3aa8.njNibPNp = drawableNewDrawable;
            drawableNewDrawable.setCallback(rfq3aa8.pz7TsV);
            return rfq3aa8;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Drawable drawableNewDrawable = this.eszJ2B0a.newDrawable(resources, theme);
            rfq3aa8.njNibPNp = drawableNewDrawable;
            drawableNewDrawable.setCallback(rfq3aa8.pz7TsV);
            return rfq3aa8;
        }
    }

    public RFQ3AA8(Context context, C1469RFQ3AA8 c1469rfq3aa8, Resources resources) {
        this.zYD7SXW6 = null;
        this.fdmP9GD = null;
        this.vskcqLTQ = null;
        MY3jR mY3jR = new MY3jR();
        this.pz7TsV = mY3jR;
        this.gmzPK = context;
        if (c1469rfq3aa8 != null) {
            this.vo5p9AUA = c1469rfq3aa8;
        } else {
            this.vo5p9AUA = new C1469RFQ3AA8(context, c1469rfq3aa8, mY3jR, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
