package dkax3h0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Property;
import androidx.collection.ZQB7k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg {
    public final ZQB7k eszJ2B0a = new ZQB7k();
    public final ZQB7k aXYSYCVY = new ZQB7k();

    public static GU39Hcg eLbhX59K(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return zDWsfFRp(context, resourceId);
    }

    public static void eszJ2B0a(GU39Hcg gU39Hcg, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            gU39Hcg.q1ORKN(objectAnimator.getPropertyName(), objectAnimator.getValues());
            gU39Hcg.uTIfLNK0(objectAnimator.getPropertyName(), HicDZW.aXYSYCVY(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    public static GU39Hcg ivfTYNl(List list) {
        GU39Hcg gU39Hcg = new GU39Hcg();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            eszJ2B0a(gU39Hcg, (Animator) list.get(i10));
        }
        return gU39Hcg;
    }

    public static GU39Hcg zDWsfFRp(Context context, int i10) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return ivfTYNl(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return ivfTYNl(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i10);
            return null;
        }
    }

    public final PropertyValuesHolder[] aXYSYCVY(PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i10 = 0; i10 < propertyValuesHolderArr.length; i10++) {
            propertyValuesHolderArr2[i10] = propertyValuesHolderArr[i10].clone();
        }
        return propertyValuesHolderArr2;
    }

    public PropertyValuesHolder[] dUI84(String str) {
        if (zPJpxWz(str)) {
            return aXYSYCVY((PropertyValuesHolder[]) this.aXYSYCVY.get(str));
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GU39Hcg) {
            return this.eszJ2B0a.equals(((GU39Hcg) obj).eszJ2B0a);
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public HicDZW oZ7qYn(String str) {
        if (qLLw0g(str)) {
            return (HicDZW) this.eszJ2B0a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public ObjectAnimator osx7Pl0E(String str, Object obj, Property property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, dUI84(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        oZ7qYn(str).eszJ2B0a(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public void q1ORKN(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.aXYSYCVY.put(str, propertyValuesHolderArr);
    }

    public boolean qLLw0g(String str) {
        return this.eszJ2B0a.get(str) != null;
    }

    public long rjljd6i() {
        int size = this.eszJ2B0a.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            HicDZW hicDZW = (HicDZW) this.eszJ2B0a.uYRSwDm(i10);
            jMax = Math.max(jMax, hicDZW.eLbhX59K() + hicDZW.zDWsfFRp());
        }
        return jMax;
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.eszJ2B0a + "}\n";
    }

    public void uTIfLNK0(String str, HicDZW hicDZW) {
        this.eszJ2B0a.put(str, hicDZW);
    }

    public boolean zPJpxWz(String str) {
        return this.aXYSYCVY.get(str) != null;
    }
}
