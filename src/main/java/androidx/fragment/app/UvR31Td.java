package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UvR31Td {
    public final ClassLoader aXYSYCVY;
    public int dUI84;
    public ArrayList eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;
    public int ivfTYNl;
    public boolean jAM6dcNA;
    public ArrayList mTWLV;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int q1ORKN;
    public String qLLw0g;
    public ArrayList rJCQt16;
    public boolean rjljd6i;
    public ArrayList rtsRj;
    public CharSequence uTIfLNK0;
    public int uYRSwDm;
    public CharSequence yxejkub;
    public int zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Fragment aXYSYCVY;
        public int dUI84;
        public boolean eLbhX59K;
        public int eszJ2B0a;
        public int ivfTYNl;
        public androidx.lifecycle.VI3TfJlk.AAnYcst oZ7qYn;
        public int osx7Pl0E;
        public androidx.lifecycle.VI3TfJlk.AAnYcst rjljd6i;
        public int zDWsfFRp;

        public MY3jR() {
        }

        public MY3jR(int i10, Fragment fragment) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = fragment;
            this.eLbhX59K = false;
            androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
            this.oZ7qYn = aAnYcst;
            this.rjljd6i = aAnYcst;
        }

        public MY3jR(int i10, Fragment fragment, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = fragment;
            this.eLbhX59K = z10;
            androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
            this.oZ7qYn = aAnYcst;
            this.rjljd6i = aAnYcst;
        }

        public MY3jR(int i10, Fragment fragment, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = fragment;
            this.eLbhX59K = false;
            this.oZ7qYn = fragment.mMaxState;
            this.rjljd6i = aAnYcst;
        }

        public MY3jR(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR.eszJ2B0a;
            this.aXYSYCVY = mY3jR.aXYSYCVY;
            this.eLbhX59K = mY3jR.eLbhX59K;
            this.zDWsfFRp = mY3jR.zDWsfFRp;
            this.ivfTYNl = mY3jR.ivfTYNl;
            this.osx7Pl0E = mY3jR.osx7Pl0E;
            this.dUI84 = mY3jR.dUI84;
            this.oZ7qYn = mY3jR.oZ7qYn;
            this.rjljd6i = mY3jR.rjljd6i;
        }
    }

    public UvR31Td(Jg4Z0Io9 jg4Z0Io9, ClassLoader classLoader) {
        this.eLbhX59K = new ArrayList();
        this.zPJpxWz = true;
        this.jAM6dcNA = false;
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = classLoader;
    }

    public UvR31Td aXYSYCVY(int i10, Fragment fragment) {
        mTWLV(i10, fragment, null, 1);
        return this;
    }

    public UvR31Td bsO5Vo(boolean z10, Runnable runnable) {
        if (!z10) {
            yxejkub();
        }
        if (this.rtsRj == null) {
            this.rtsRj = new ArrayList();
        }
        this.rtsRj.add(runnable);
        return this;
    }

    public UvR31Td c1pvtY(int i10, int i11, int i12, int i13) {
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        this.osx7Pl0E = i12;
        this.dUI84 = i13;
        return this;
    }

    public UvR31Td dUI84(View view, String str) {
        if (!O0DWnU.osx7Pl0E()) {
            return this;
        }
        String strCeTXybVl = B7egvu.ceTXybVl(view);
        if (strCeTXybVl == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.mTWLV == null) {
            this.mTWLV = new ArrayList();
            this.rJCQt16 = new ArrayList();
        } else {
            if (this.rJCQt16.contains(str)) {
                throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
            }
            if (this.mTWLV.contains(strCeTXybVl)) {
                throw new IllegalArgumentException("A shared element with the source name '" + strCeTXybVl + "' has already been added to the transaction.");
            }
        }
        this.mTWLV.add(strCeTXybVl);
        this.rJCQt16.add(str);
        return this;
    }

    public UvR31Td eImdmIyv(Fragment fragment, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        osx7Pl0E(new MY3jR(10, fragment, aAnYcst));
        return this;
    }

    public UvR31Td eLbhX59K(int i10, Fragment fragment, String str) {
        mTWLV(i10, fragment, str, 1);
        return this;
    }

    public UvR31Td eTQUrp(boolean z10) {
        this.jAM6dcNA = z10;
        return this;
    }

    public UvR31Td ivfTYNl(Fragment fragment, String str) {
        mTWLV(0, fragment, str, 1);
        return this;
    }

    public abstract boolean jAM6dcNA();

    public UvR31Td mK94T(Fragment fragment) {
        osx7Pl0E(new MY3jR(8, fragment));
        return this;
    }

    public void mTWLV(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            djvjw.RFQ3AA8.osx7Pl0E(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        osx7Pl0E(new MY3jR(i11, fragment));
    }

    public UvR31Td n84TFkA9(int i10, Fragment fragment, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mTWLV(i10, fragment, str, 2);
        return this;
    }

    public UvR31Td nyeBEo(int i10) {
        this.oZ7qYn = i10;
        return this;
    }

    public UvR31Td oZ7qYn(String str) {
        if (!this.zPJpxWz) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.rjljd6i = true;
        this.qLLw0g = str;
        return this;
    }

    public void osx7Pl0E(MY3jR mY3jR) {
        this.eLbhX59K.add(mY3jR);
        mY3jR.zDWsfFRp = this.zDWsfFRp;
        mY3jR.ivfTYNl = this.ivfTYNl;
        mY3jR.osx7Pl0E = this.osx7Pl0E;
        mY3jR.dUI84 = this.dUI84;
    }

    public UvR31Td oyaOvpOs(int i10, Fragment fragment) {
        return n84TFkA9(i10, fragment, null);
    }

    public abstract void q1ORKN();

    public abstract int qLLw0g();

    public UvR31Td rJCQt16(Fragment fragment) {
        osx7Pl0E(new MY3jR(4, fragment));
        return this;
    }

    public UvR31Td rjljd6i(Fragment fragment) {
        osx7Pl0E(new MY3jR(7, fragment));
        return this;
    }

    public UvR31Td rtsRj(Fragment fragment) {
        osx7Pl0E(new MY3jR(3, fragment));
        return this;
    }

    public UvR31Td sMxPLer(int i10, int i11) {
        return c1pvtY(i10, i11, 0, 0);
    }

    public abstract void uTIfLNK0();

    public UvR31Td uYRSwDm(Fragment fragment) {
        osx7Pl0E(new MY3jR(6, fragment));
        return this;
    }

    public UvR31Td wtGiK9b(Fragment fragment) {
        osx7Pl0E(new MY3jR(5, fragment));
        return this;
    }

    public UvR31Td yxejkub() {
        if (this.rjljd6i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.zPJpxWz = false;
        return this;
    }

    public final UvR31Td zDWsfFRp(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        return eLbhX59K(viewGroup.getId(), fragment, str);
    }

    public abstract int zPJpxWz();

    public UvR31Td(Jg4Z0Io9 jg4Z0Io9, ClassLoader classLoader, UvR31Td uvR31Td) {
        this(jg4Z0Io9, classLoader);
        Iterator it2 = uvR31Td.eLbhX59K.iterator();
        while (it2.hasNext()) {
            this.eLbhX59K.add(new MY3jR((MY3jR) it2.next()));
        }
        this.zDWsfFRp = uvR31Td.zDWsfFRp;
        this.ivfTYNl = uvR31Td.ivfTYNl;
        this.osx7Pl0E = uvR31Td.osx7Pl0E;
        this.dUI84 = uvR31Td.dUI84;
        this.oZ7qYn = uvR31Td.oZ7qYn;
        this.rjljd6i = uvR31Td.rjljd6i;
        this.zPJpxWz = uvR31Td.zPJpxWz;
        this.qLLw0g = uvR31Td.qLLw0g;
        this.uYRSwDm = uvR31Td.uYRSwDm;
        this.yxejkub = uvR31Td.yxejkub;
        this.q1ORKN = uvR31Td.q1ORKN;
        this.uTIfLNK0 = uvR31Td.uTIfLNK0;
        if (uvR31Td.mTWLV != null) {
            ArrayList arrayList = new ArrayList();
            this.mTWLV = arrayList;
            arrayList.addAll(uvR31Td.mTWLV);
        }
        if (uvR31Td.rJCQt16 != null) {
            ArrayList arrayList2 = new ArrayList();
            this.rJCQt16 = arrayList2;
            arrayList2.addAll(uvR31Td.rJCQt16);
        }
        this.jAM6dcNA = uvR31Td.jAM6dcNA;
    }
}
