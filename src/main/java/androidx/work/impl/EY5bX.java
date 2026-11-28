package androidx.work.impl;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class EY5bX extends androidx.work.O0DWnU {
    public static final String zPJpxWz = androidx.work.H8UuVVi.rjljd6i("WorkContinuationImpl");
    public final String aXYSYCVY;
    public final List dUI84;
    public final androidx.work.Lx1jI eLbhX59K;
    public final ZQB7k eszJ2B0a;
    public final List ivfTYNl;
    public boolean oZ7qYn;
    public final List osx7Pl0E;
    public androidx.work.PGzD6265 rjljd6i;
    public final List zDWsfFRp;

    public EY5bX(ZQB7k zQB7k, List list) {
        this(zQB7k, null, androidx.work.Lx1jI.KEEP, list, null);
    }

    public static /* synthetic */ Unit ivfTYNl(EY5bX eY5bX) {
        eY5bX.getClass();
        androidx.work.impl.utils.W7Cnq5.aXYSYCVY(eY5bX);
        return Unit.INSTANCE;
    }

    public static Set mTWLV(EY5bX eY5bX) {
        HashSet hashSet = new HashSet();
        List listRjljd6i = eY5bX.rjljd6i();
        if (listRjljd6i != null && !listRjljd6i.isEmpty()) {
            Iterator it2 = listRjljd6i.iterator();
            while (it2.hasNext()) {
                hashSet.addAll(((EY5bX) it2.next()).dUI84());
            }
        }
        return hashSet;
    }

    public static boolean uTIfLNK0(EY5bX eY5bX, Set set) {
        set.addAll(eY5bX.dUI84());
        Set setMTWLV = mTWLV(eY5bX);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (setMTWLV.contains((String) it2.next())) {
                return true;
            }
        }
        List listRjljd6i = eY5bX.rjljd6i();
        if (listRjljd6i != null && !listRjljd6i.isEmpty()) {
            Iterator it3 = listRjljd6i.iterator();
            while (it3.hasNext()) {
                if (uTIfLNK0((EY5bX) it3.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(eY5bX.dUI84());
        return false;
    }

    @Override // androidx.work.O0DWnU
    public kh5243.N1vNRFSd aXYSYCVY() {
        return androidx.work.impl.utils.EY5bX.eszJ2B0a(this.eszJ2B0a.jdF33N(), this.eszJ2B0a.gA0EO(), this.osx7Pl0E);
    }

    public List dUI84() {
        return this.ivfTYNl;
    }

    @Override // androidx.work.O0DWnU
    public androidx.work.PGzD6265 eszJ2B0a() {
        if (this.oZ7qYn) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(zPJpxWz, "Already enqueued work ids (" + TextUtils.join(", ", this.ivfTYNl) + ")");
        } else {
            this.rjljd6i = androidx.work.ZKBAd.eLbhX59K(this.eszJ2B0a.sMxPLer().uYRSwDm(), "EnqueueRunnable_" + osx7Pl0E().name(), this.eszJ2B0a.gA0EO().zDWsfFRp(), new Function0() { // from class: androidx.work.impl.ZKBAd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EY5bX.ivfTYNl(this.njNibPNp);
                }
            });
        }
        return this.rjljd6i;
    }

    public String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public androidx.work.Lx1jI osx7Pl0E() {
        return this.eLbhX59K;
    }

    public boolean q1ORKN() {
        return uTIfLNK0(this, new HashSet());
    }

    public ZQB7k qLLw0g() {
        return this.eszJ2B0a;
    }

    public List rjljd6i() {
        return this.dUI84;
    }

    public boolean uYRSwDm() {
        return this.oZ7qYn;
    }

    public void yxejkub() {
        this.oZ7qYn = true;
    }

    @Override // androidx.work.O0DWnU
    public androidx.work.O0DWnU zDWsfFRp(List list) {
        return list.isEmpty() ? this : new EY5bX(this.eszJ2B0a, this.aXYSYCVY, androidx.work.Lx1jI.KEEP, list, Collections.singletonList(this));
    }

    public List zPJpxWz() {
        return this.zDWsfFRp;
    }

    public EY5bX(ZQB7k zQB7k, String str, androidx.work.Lx1jI lx1jI, List list) {
        this(zQB7k, str, lx1jI, list, null);
    }

    public EY5bX(ZQB7k zQB7k, String str, androidx.work.Lx1jI lx1jI, List list, List list2) {
        this.eszJ2B0a = zQB7k;
        this.aXYSYCVY = str;
        this.eLbhX59K = lx1jI;
        this.zDWsfFRp = list;
        this.dUI84 = list2;
        this.ivfTYNl = new ArrayList(list.size());
        this.osx7Pl0E = new ArrayList();
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                this.osx7Pl0E.addAll(((EY5bX) it2.next()).osx7Pl0E);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (lx1jI == androidx.work.Lx1jI.REPLACE && ((androidx.work.CWlPQz9u) list.get(i10)).zDWsfFRp().dUI84() != LongCompanionObject.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strAXYSYCVY = ((androidx.work.CWlPQz9u) list.get(i10)).aXYSYCVY();
            this.ivfTYNl.add(strAXYSYCVY);
            this.osx7Pl0E.add(strAXYSYCVY);
        }
    }
}
