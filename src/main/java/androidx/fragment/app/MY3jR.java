package androidx.fragment.app;

import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR extends UvR31Td implements FragmentManager.U080F {
    public int bsO5Vo;
    public boolean n84TFkA9;
    public final FragmentManager oyaOvpOs;
    public boolean sMxPLer;

    public MY3jR(FragmentManager fragmentManager) {
        super(fragmentManager.nZaGFW(), fragmentManager.gGesuy64() != null ? fragmentManager.gGesuy64().osx7Pl0E().getClassLoader() : null);
        this.bsO5Vo = -1;
        this.sMxPLer = false;
        this.oyaOvpOs = fragmentManager;
    }

    public void ceTXybVl() {
        int size = this.eLbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            UvR31Td.MY3jR mY3jR = (UvR31Td.MY3jR) this.eLbhX59K.get(i10);
            Fragment fragment = mY3jR.aXYSYCVY;
            if (fragment != null) {
                fragment.mBeingSaved = this.sMxPLer;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.oZ7qYn);
                fragment.setSharedElementNames(this.mTWLV, this.rJCQt16);
            }
            switch (mY3jR.eszJ2B0a) {
                case 1:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.mdZSo(fragment, false);
                    this.oyaOvpOs.q1ORKN(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + mY3jR.eszJ2B0a);
                case 3:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.eS7gMnr(fragment);
                    break;
                case 4:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.h50zL1N(fragment);
                    break;
                case 5:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.mdZSo(fragment, false);
                    this.oyaOvpOs.hk3cm(fragment);
                    break;
                case 6:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.jdF33N(fragment);
                    break;
                case 7:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.mdZSo(fragment, false);
                    this.oyaOvpOs.jAM6dcNA(fragment);
                    break;
                case 8:
                    this.oyaOvpOs.i8UtiT(fragment);
                    break;
                case 9:
                    this.oyaOvpOs.i8UtiT(null);
                    break;
                case 10:
                    this.oyaOvpOs.vY04b(fragment, mY3jR.rjljd6i);
                    break;
            }
        }
    }

    public void d3penA() {
        for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
            UvR31Td.MY3jR mY3jR = (UvR31Td.MY3jR) this.eLbhX59K.get(size);
            Fragment fragment = mY3jR.aXYSYCVY;
            if (fragment != null) {
                fragment.mBeingSaved = this.sMxPLer;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.hykDcAq(this.oZ7qYn));
                fragment.setSharedElementNames(this.rJCQt16, this.mTWLV);
            }
            switch (mY3jR.eszJ2B0a) {
                case 1:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.mdZSo(fragment, true);
                    this.oyaOvpOs.eS7gMnr(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + mY3jR.eszJ2B0a);
                case 3:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.q1ORKN(fragment);
                    break;
                case 4:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.hk3cm(fragment);
                    break;
                case 5:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.mdZSo(fragment, true);
                    this.oyaOvpOs.h50zL1N(fragment);
                    break;
                case 6:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.jAM6dcNA(fragment);
                    break;
                case 7:
                    fragment.setAnimations(mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84);
                    this.oyaOvpOs.mdZSo(fragment, true);
                    this.oyaOvpOs.jdF33N(fragment);
                    break;
                case 8:
                    this.oyaOvpOs.i8UtiT(null);
                    break;
                case 9:
                    this.oyaOvpOs.i8UtiT(fragment);
                    break;
                case 10:
                    this.oyaOvpOs.vY04b(fragment, mY3jR.oZ7qYn);
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.UvR31Td
    public UvR31Td eImdmIyv(Fragment fragment, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        if (fragment.mFragmentManager != this.oyaOvpOs) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.oyaOvpOs);
        }
        if (aAnYcst == androidx.lifecycle.VI3TfJlk.AAnYcst.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + aAnYcst + " after the Fragment has been created");
        }
        if (aAnYcst != androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            return super.eImdmIyv(fragment, aAnYcst);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + aAnYcst + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.FragmentManager.U080F
    public boolean eszJ2B0a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.sxIF4R1(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.rjljd6i) {
            return true;
        }
        this.oyaOvpOs.qLLw0g(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    public Fragment f4bPf(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.eLbhX59K.size()) {
            UvR31Td.MY3jR mY3jR = (UvR31Td.MY3jR) this.eLbhX59K.get(i10);
            int i11 = mY3jR.eszJ2B0a;
            if (i11 == 1) {
                arrayList.add(mY3jR.aXYSYCVY);
            } else if (i11 == 2) {
                Fragment fragment3 = mY3jR.aXYSYCVY;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.eLbhX59K.add(i10, new UvR31Td.MY3jR(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            UvR31Td.MY3jR mY3jR2 = new UvR31Td.MY3jR(3, fragment4, true);
                            mY3jR2.zDWsfFRp = mY3jR.zDWsfFRp;
                            mY3jR2.osx7Pl0E = mY3jR.osx7Pl0E;
                            mY3jR2.ivfTYNl = mY3jR.ivfTYNl;
                            mY3jR2.dUI84 = mY3jR.dUI84;
                            this.eLbhX59K.add(i10, mY3jR2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.eLbhX59K.remove(i10);
                    i10--;
                } else {
                    mY3jR.eszJ2B0a = 1;
                    mY3jR.eLbhX59K = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(mY3jR.aXYSYCVY);
                Fragment fragment5 = mY3jR.aXYSYCVY;
                if (fragment5 == fragment2) {
                    this.eLbhX59K.add(i10, new UvR31Td.MY3jR(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(mY3jR.aXYSYCVY);
            } else if (i11 == 8) {
                this.eLbhX59K.add(i10, new UvR31Td.MY3jR(9, fragment2, true));
                mY3jR.eLbhX59K = true;
                i10++;
                fragment2 = mY3jR.aXYSYCVY;
            }
            i10++;
        }
        return fragment2;
    }

    public int fk0tr(boolean z10, boolean z11) {
        if (this.n84TFkA9) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.sxIF4R1(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new FsJiNjAN("FragmentManager"));
            z3luKc("  ", printWriter);
            printWriter.close();
        }
        this.n84TFkA9 = true;
        if (this.rjljd6i) {
            this.bsO5Vo = this.oyaOvpOs.mTWLV();
        } else {
            this.bsO5Vo = -1;
        }
        if (z11) {
            this.oyaOvpOs.baBvqf(this, z10);
        }
        return this.bsO5Vo;
    }

    public void gA0EO() {
        int size = this.eLbhX59K.size() - 1;
        while (size >= 0) {
            UvR31Td.MY3jR mY3jR = (UvR31Td.MY3jR) this.eLbhX59K.get(size);
            if (mY3jR.eLbhX59K) {
                if (mY3jR.eszJ2B0a == 8) {
                    mY3jR.eLbhX59K = false;
                    this.eLbhX59K.remove(size - 1);
                    size--;
                } else {
                    int i10 = mY3jR.aXYSYCVY.mContainerId;
                    mY3jR.eszJ2B0a = 2;
                    mY3jR.eLbhX59K = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        UvR31Td.MY3jR mY3jR2 = (UvR31Td.MY3jR) this.eLbhX59K.get(i11);
                        if (mY3jR2.eLbhX59K && mY3jR2.aXYSYCVY.mContainerId == i10) {
                            this.eLbhX59K.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    @Override // androidx.fragment.app.UvR31Td
    public boolean jAM6dcNA() {
        return this.eLbhX59K.isEmpty();
    }

    public void jdF33N(int i10) {
        if (this.rjljd6i) {
            if (FragmentManager.sxIF4R1(2)) {
                toString();
            }
            int size = this.eLbhX59K.size();
            for (int i11 = 0; i11 < size; i11++) {
                UvR31Td.MY3jR mY3jR = (UvR31Td.MY3jR) this.eLbhX59K.get(i11);
                Fragment fragment = mY3jR.aXYSYCVY;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.sxIF4R1(2)) {
                        Objects.toString(mY3jR.aXYSYCVY);
                        int i12 = mY3jR.aXYSYCVY.mBackStackNesting;
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.UvR31Td
    public UvR31Td mK94T(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.oyaOvpOs) {
            return super.mK94T(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.UvR31Td
    public void mTWLV(int i10, Fragment fragment, String str, int i11) {
        super.mTWLV(i10, fragment, str, i11);
        fragment.mFragmentManager = this.oyaOvpOs;
    }

    public String myMyVU() {
        return this.qLLw0g;
    }

    @Override // androidx.fragment.app.UvR31Td
    public void q1ORKN() {
        yxejkub();
        this.oyaOvpOs.gbFHS2(this, false);
    }

    @Override // androidx.fragment.app.UvR31Td
    public int qLLw0g() {
        return fk0tr(true, true);
    }

    @Override // androidx.fragment.app.UvR31Td
    public UvR31Td rJCQt16(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.oyaOvpOs) {
            return super.rJCQt16(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.UvR31Td
    public UvR31Td rtsRj(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.oyaOvpOs) {
            return super.rtsRj(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public void sgXstV() {
        if (this.rtsRj != null) {
            for (int i10 = 0; i10 < this.rtsRj.size(); i10++) {
                ((Runnable) this.rtsRj.get(i10)).run();
            }
            this.rtsRj = null;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.bsO5Vo >= 0) {
            sb2.append(" #");
            sb2.append(this.bsO5Vo);
        }
        if (this.qLLw0g != null) {
            sb2.append(" ");
            sb2.append(this.qLLw0g);
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // androidx.fragment.app.UvR31Td
    public void uTIfLNK0() {
        yxejkub();
        this.oyaOvpOs.gbFHS2(this, true);
    }

    @Override // androidx.fragment.app.UvR31Td
    public UvR31Td uYRSwDm(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.oyaOvpOs) {
            return super.uYRSwDm(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.UvR31Td
    public UvR31Td wtGiK9b(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.oyaOvpOs) {
            return super.wtGiK9b(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public Fragment ydGaB1bU(ArrayList arrayList, Fragment fragment) {
        for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
            UvR31Td.MY3jR mY3jR = (UvR31Td.MY3jR) this.eLbhX59K.get(size);
            int i10 = mY3jR.eszJ2B0a;
            if (i10 == 1) {
                arrayList.remove(mY3jR.aXYSYCVY);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(mY3jR.aXYSYCVY);
                        break;
                    case 7:
                        arrayList.remove(mY3jR.aXYSYCVY);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = mY3jR.aXYSYCVY;
                        break;
                    case 10:
                        mY3jR.rjljd6i = mY3jR.oZ7qYn;
                        break;
                }
            } else {
                arrayList.add(mY3jR.aXYSYCVY);
            }
        }
        return fragment;
    }

    public void z3luKc(String str, PrintWriter printWriter) {
        egsKh(str, printWriter, true);
    }

    @Override // androidx.fragment.app.UvR31Td
    public int zPJpxWz() {
        return fk0tr(false, true);
    }

    public void egsKh(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.qLLw0g);
            printWriter.print(" mIndex=");
            printWriter.print(this.bsO5Vo);
            printWriter.print(" mCommitted=");
            printWriter.println(this.n84TFkA9);
            if (this.oZ7qYn != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.oZ7qYn));
            }
            if (this.zDWsfFRp != 0 || this.ivfTYNl != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.zDWsfFRp));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.ivfTYNl));
            }
            if (this.osx7Pl0E != 0 || this.dUI84 != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.osx7Pl0E));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.dUI84));
            }
            if (this.q1ORKN != 0 || this.uTIfLNK0 != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.q1ORKN));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.uTIfLNK0);
            }
            if (this.uYRSwDm != 0 || this.yxejkub != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.uYRSwDm));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.yxejkub);
            }
        }
        if (this.eLbhX59K.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.eLbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            UvR31Td.MY3jR mY3jR = (UvR31Td.MY3jR) this.eLbhX59K.get(i10);
            switch (mY3jR.eszJ2B0a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = YXAkFhvmrjl.ZBoOlyYHqy;
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + mY3jR.eszJ2B0a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(mY3jR.aXYSYCVY);
            if (z10) {
                if (mY3jR.zDWsfFRp != 0 || mY3jR.ivfTYNl != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(mY3jR.zDWsfFRp));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(mY3jR.ivfTYNl));
                }
                if (mY3jR.osx7Pl0E != 0 || mY3jR.dUI84 != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(mY3jR.osx7Pl0E));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(mY3jR.dUI84));
                }
            }
        }
    }

    public MY3jR(MY3jR mY3jR) {
        super(mY3jR.oyaOvpOs.nZaGFW(), mY3jR.oyaOvpOs.gGesuy64() != null ? mY3jR.oyaOvpOs.gGesuy64().osx7Pl0E().getClassLoader() : null, mY3jR);
        this.bsO5Vo = -1;
        this.sMxPLer = false;
        this.oyaOvpOs = mY3jR.oyaOvpOs;
        this.n84TFkA9 = mY3jR.n84TFkA9;
        this.bsO5Vo = mY3jR.bsO5Vo;
        this.sMxPLer = mY3jR.sMxPLer;
    }
}
