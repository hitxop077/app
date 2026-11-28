package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QChIE25g {
    public FragmentManagerViewModel zDWsfFRp;
    public final ArrayList eszJ2B0a = new ArrayList();
    public final HashMap aXYSYCVY = new HashMap();
    public final HashMap eLbhX59K = new HashMap();

    public void aXYSYCVY() {
        this.aXYSYCVY.values().removeAll(Collections.singleton(null));
    }

    public void bsO5Vo() {
        this.aXYSYCVY.clear();
    }

    public void c1pvtY(HashMap map) {
        this.eLbhX59K.clear();
        this.eLbhX59K.putAll(map);
    }

    public Fragment dUI84(int i10) {
        for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.eszJ2B0a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
            if (i1KGSb0S != null) {
                Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
                if (fragmentQLLw0g.mFragmentId == i10) {
                    return fragmentQLLw0g;
                }
            }
        }
        return null;
    }

    public ArrayList eImdmIyv() {
        ArrayList arrayList = new ArrayList(this.aXYSYCVY.size());
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
            if (i1KGSb0S != null) {
                Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
                nyeBEo(fragmentQLLw0g.mWho, i1KGSb0S.jAM6dcNA());
                arrayList.add(fragmentQLLw0g.mWho);
                if (FragmentManager.sxIF4R1(2)) {
                    fragmentQLLw0g.toString();
                    Objects.toString(fragmentQLLw0g.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    public boolean eLbhX59K(String str) {
        return this.aXYSYCVY.get(str) != null;
    }

    public void eTQUrp(FragmentManagerViewModel fragmentManagerViewModel) {
        this.zDWsfFRp = fragmentManagerViewModel;
    }

    public void eszJ2B0a(Fragment fragment) {
        if (this.eszJ2B0a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.eszJ2B0a) {
            this.eszJ2B0a.add(fragment);
        }
        fragment.mAdded = true;
    }

    public void ivfTYNl(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.aXYSYCVY.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
                printWriter.print(str);
                if (i1KGSb0S != null) {
                    Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
                    printWriter.println(fragmentQLLw0g);
                    fragmentQLLw0g.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
                }
            }
        }
        int size = this.eszJ2B0a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) this.eszJ2B0a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    public void jAM6dcNA(I1KGSb0S i1KGSb0S) {
        Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
        if (eLbhX59K(fragmentQLLw0g.mWho)) {
            return;
        }
        this.aXYSYCVY.put(fragmentQLLw0g.mWho, i1KGSb0S);
        if (fragmentQLLw0g.mRetainInstanceChangedWhileDetached) {
            if (fragmentQLLw0g.mRetainInstance) {
                this.zDWsfFRp.hdY4U1I(fragmentQLLw0g);
            } else {
                this.zDWsfFRp.hk3cm(fragmentQLLw0g);
            }
            fragmentQLLw0g.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.sxIF4R1(2)) {
            fragmentQLLw0g.toString();
        }
    }

    public ArrayList mK94T() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eszJ2B0a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.eszJ2B0a.size());
                for (Fragment fragment : this.eszJ2B0a) {
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.sxIF4R1(2)) {
                        fragment.toString();
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public FragmentManagerViewModel mTWLV() {
        return this.zDWsfFRp;
    }

    public void n84TFkA9(Fragment fragment) {
        synchronized (this.eszJ2B0a) {
            this.eszJ2B0a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    public Bundle nyeBEo(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.eLbhX59K.put(str, bundle) : (Bundle) this.eLbhX59K.remove(str);
    }

    public Fragment oZ7qYn(String str) {
        if (str != null) {
            for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.eszJ2B0a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
            if (i1KGSb0S != null) {
                Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
                if (str.equals(fragmentQLLw0g.mTag)) {
                    return fragmentQLLw0g;
                }
            }
        }
        return null;
    }

    public Fragment osx7Pl0E(String str) {
        I1KGSb0S i1KGSb0S = (I1KGSb0S) this.aXYSYCVY.get(str);
        if (i1KGSb0S != null) {
            return i1KGSb0S.qLLw0g();
        }
        return null;
    }

    public void oyaOvpOs() {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            I1KGSb0S i1KGSb0S = (I1KGSb0S) this.aXYSYCVY.get(((Fragment) it2.next()).mWho);
            if (i1KGSb0S != null) {
                i1KGSb0S.uTIfLNK0();
            }
        }
        for (I1KGSb0S i1KGSb0S2 : this.aXYSYCVY.values()) {
            if (i1KGSb0S2 != null) {
                i1KGSb0S2.uTIfLNK0();
                Fragment fragmentQLLw0g = i1KGSb0S2.qLLw0g();
                if (fragmentQLLw0g.mRemoving && !fragmentQLLw0g.isInBackStack()) {
                    if (fragmentQLLw0g.mBeingSaved && !this.eLbhX59K.containsKey(fragmentQLLw0g.mWho)) {
                        nyeBEo(fragmentQLLw0g.mWho, i1KGSb0S2.jAM6dcNA());
                    }
                    rtsRj(i1KGSb0S2);
                }
            }
        }
    }

    public List q1ORKN() {
        ArrayList arrayList = new ArrayList();
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
            if (i1KGSb0S != null) {
                arrayList.add(i1KGSb0S.qLLw0g());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List qLLw0g() {
        ArrayList arrayList = new ArrayList();
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
            if (i1KGSb0S != null) {
                arrayList.add(i1KGSb0S);
            }
        }
        return arrayList;
    }

    public Bundle rJCQt16(String str) {
        return (Bundle) this.eLbhX59K.get(str);
    }

    public Fragment rjljd6i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
            if (i1KGSb0S != null && (fragmentFindFragmentByWho = i1KGSb0S.qLLw0g().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public void rtsRj(I1KGSb0S i1KGSb0S) {
        Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
        if (fragmentQLLw0g.mRetainInstance) {
            this.zDWsfFRp.hk3cm(fragmentQLLw0g);
        }
        if (this.aXYSYCVY.get(fragmentQLLw0g.mWho) == i1KGSb0S && ((I1KGSb0S) this.aXYSYCVY.put(fragmentQLLw0g.mWho, null)) != null && FragmentManager.sxIF4R1(2)) {
            fragmentQLLw0g.toString();
        }
    }

    public void sMxPLer(List list) {
        this.eszJ2B0a.clear();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                Fragment fragmentOsx7Pl0E = osx7Pl0E(str);
                if (fragmentOsx7Pl0E == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.sxIF4R1(2)) {
                    fragmentOsx7Pl0E.toString();
                }
                eszJ2B0a(fragmentOsx7Pl0E);
            }
        }
    }

    public HashMap uTIfLNK0() {
        return this.eLbhX59K;
    }

    public I1KGSb0S uYRSwDm(String str) {
        return (I1KGSb0S) this.aXYSYCVY.get(str);
    }

    public List yxejkub() {
        ArrayList arrayList;
        if (this.eszJ2B0a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.eszJ2B0a) {
            arrayList = new ArrayList(this.eszJ2B0a);
        }
        return arrayList;
    }

    public void zDWsfFRp(int i10) {
        for (I1KGSb0S i1KGSb0S : this.aXYSYCVY.values()) {
            if (i1KGSb0S != null) {
                i1KGSb0S.oyaOvpOs(i10);
            }
        }
    }

    public int zPJpxWz(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.eszJ2B0a.indexOf(fragment);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = (Fragment) this.eszJ2B0a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.eszJ2B0a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.eszJ2B0a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }
}
