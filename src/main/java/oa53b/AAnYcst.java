package oa53b;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public final androidx.collection.MY3jR aXYSYCVY;
    public final androidx.collection.MY3jR eLbhX59K;
    public final androidx.collection.MY3jR eszJ2B0a;

    public AAnYcst(androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR mY3jR2, androidx.collection.MY3jR mY3jR3) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR2;
        this.eLbhX59K = mY3jR3;
    }

    public abstract AAnYcst aXYSYCVY();

    public LNd998w bsO5Vo(LNd998w lNd998w, int i10) {
        return !uTIfLNK0(i10) ? lNd998w : n84TFkA9();
    }

    public abstract void ceTXybVl(String str);

    public void d3penA(String str, int i10) {
        sMxPLer(i10);
        ceTXybVl(str);
    }

    public abstract boolean dUI84();

    public abstract void eImdmIyv(boolean z10);

    public final Class eLbhX59K(Class cls) throws ClassNotFoundException {
        Class cls2 = (Class) this.eLbhX59K.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.eLbhX59K.put(cls.getName(), cls3);
        return cls3;
    }

    public abstract void eTQUrp(byte[] bArr);

    public void egsKh(Parcelable parcelable, int i10) {
        sMxPLer(i10);
        z3luKc(parcelable);
    }

    public abstract void eszJ2B0a();

    public void f4bPf(LNd998w lNd998w, AAnYcst aAnYcst) {
        try {
            ivfTYNl(lNd998w.getClass()).invoke(null, lNd998w, aAnYcst);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (!(e13.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
            }
            throw ((RuntimeException) e13.getCause());
        }
    }

    public void fk0tr(int i10, int i11) {
        sMxPLer(i11);
        gA0EO(i10);
    }

    public abstract void gA0EO(int i10);

    public final Method ivfTYNl(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        Method method = (Method) this.aXYSYCVY.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsELbhX59K = eLbhX59K(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsELbhX59K.getDeclaredMethod(SFMiYa.WRITE, cls, AAnYcst.class);
        this.aXYSYCVY.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public Parcelable jAM6dcNA(Parcelable parcelable, int i10) {
        return !uTIfLNK0(i10) ? parcelable : rJCQt16();
    }

    public void jdF33N(CharSequence charSequence, int i10) {
        sMxPLer(i10);
        wtGiK9b(charSequence);
    }

    public void mK94T(boolean z10, int i10) {
        sMxPLer(i10);
        eImdmIyv(z10);
    }

    public int mTWLV(int i10, int i11) {
        return !uTIfLNK0(i11) ? i10 : yxejkub();
    }

    public void myMyVU(LNd998w lNd998w) {
        if (lNd998w == null) {
            ceTXybVl(null);
            return;
        }
        ydGaB1bU(lNd998w);
        AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
        f4bPf(lNd998w, aAnYcstAXYSYCVY);
        aAnYcstAXYSYCVY.eszJ2B0a();
    }

    public LNd998w n84TFkA9() {
        String strRtsRj = rtsRj();
        if (strRtsRj == null) {
            return null;
        }
        return uYRSwDm(strRtsRj, aXYSYCVY());
    }

    public void nyeBEo(byte[] bArr, int i10) {
        sMxPLer(i10);
        eTQUrp(bArr);
    }

    public boolean oZ7qYn(boolean z10, int i10) {
        return !uTIfLNK0(i10) ? z10 : dUI84();
    }

    public boolean osx7Pl0E() {
        return false;
    }

    public String oyaOvpOs(String str, int i10) {
        return !uTIfLNK0(i10) ? str : rtsRj();
    }

    public CharSequence q1ORKN(CharSequence charSequence, int i10) {
        return !uTIfLNK0(i10) ? charSequence : qLLw0g();
    }

    public abstract CharSequence qLLw0g();

    public abstract Parcelable rJCQt16();

    public abstract byte[] rjljd6i();

    public abstract String rtsRj();

    public abstract void sMxPLer(int i10);

    public void sgXstV(LNd998w lNd998w, int i10) {
        sMxPLer(i10);
        myMyVU(lNd998w);
    }

    public abstract boolean uTIfLNK0(int i10);

    public LNd998w uYRSwDm(String str, AAnYcst aAnYcst) {
        try {
            return (LNd998w) zDWsfFRp(str).invoke(null, aAnYcst);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
        }
    }

    public abstract void wtGiK9b(CharSequence charSequence);

    public final void ydGaB1bU(LNd998w lNd998w) {
        try {
            ceTXybVl(eLbhX59K(lNd998w.getClass()).getName());
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(lNd998w.getClass().getSimpleName() + " does not have a Parcelizer", e10);
        }
    }

    public abstract int yxejkub();

    public abstract void z3luKc(Parcelable parcelable);

    public final Method zDWsfFRp(String str) throws NoSuchMethodException {
        Method method = (Method) this.eszJ2B0a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AAnYcst.class.getClassLoader()).getDeclaredMethod(SFMiYa.READ, AAnYcst.class);
        this.eszJ2B0a.put(str, declaredMethod);
        return declaredMethod;
    }

    public byte[] zPJpxWz(byte[] bArr, int i10) {
        return !uTIfLNK0(i10) ? bArr : rjljd6i();
    }

    public void c1pvtY(boolean z10, boolean z11) {
    }
}
