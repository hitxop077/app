package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IWF8xU2q {
    public final Map aXYSYCVY = new LinkedHashMap();
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst {
        public final Ncz6mJ aXYSYCVY;
        public final GAJbYy eLbhX59K;
        public final EzDLb eszJ2B0a;
        public boolean ivfTYNl = false;
        public boolean osx7Pl0E = false;
        public final List zDWsfFRp;

        public AAnYcst(EzDLb ezDLb, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, List list) {
            this.eszJ2B0a = ezDLb;
            this.aXYSYCVY = ncz6mJ;
            this.eLbhX59K = gAJbYy;
            this.zDWsfFRp = list;
        }

        public boolean aXYSYCVY() {
            return this.ivfTYNl;
        }

        public void dUI84(boolean z10) {
            this.osx7Pl0E = z10;
        }

        public List eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean eszJ2B0a() {
            return this.osx7Pl0E;
        }

        public GAJbYy ivfTYNl() {
            return this.eLbhX59K;
        }

        public void oZ7qYn(boolean z10) {
            this.ivfTYNl = z10;
        }

        public Ncz6mJ osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.eszJ2B0a + ", mUseCaseConfig=" + this.aXYSYCVY + ", mStreamSpec=" + this.eLbhX59K + ", mCaptureTypes=" + this.zDWsfFRp + ", mAttached=" + this.ivfTYNl + ", mActive=" + this.osx7Pl0E + '}';
        }

        public EzDLb zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        boolean eszJ2B0a(AAnYcst aAnYcst);
    }

    public IWF8xU2q(String str) {
        this.eszJ2B0a = str;
    }

    public static /* synthetic */ boolean eszJ2B0a(AAnYcst aAnYcst) {
        return aAnYcst.eszJ2B0a() && aAnYcst.aXYSYCVY();
    }

    public EzDLb.GU39Hcg dUI84() {
        EzDLb.GU39Hcg gU39Hcg = new EzDLb.GU39Hcg();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            AAnYcst aAnYcst = (AAnYcst) entry.getValue();
            if (aAnYcst.aXYSYCVY()) {
                gU39Hcg.aXYSYCVY(aAnYcst.zDWsfFRp());
                arrayList.add((String) entry.getKey());
            }
        }
        nuw20tz.BcXKTU.eszJ2B0a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.eszJ2B0a);
        return gU39Hcg;
    }

    public EzDLb.GU39Hcg ivfTYNl() {
        EzDLb.GU39Hcg gU39Hcg = new EzDLb.GU39Hcg();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            AAnYcst aAnYcst = (AAnYcst) entry.getValue();
            if (aAnYcst.eszJ2B0a() && aAnYcst.aXYSYCVY()) {
                String str = (String) entry.getKey();
                gU39Hcg.aXYSYCVY(aAnYcst.zDWsfFRp());
                arrayList.add(str);
            }
        }
        nuw20tz.BcXKTU.eszJ2B0a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.eszJ2B0a);
        return gU39Hcg;
    }

    public void jAM6dcNA(String str, EzDLb ezDLb, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, List list) {
        qLLw0g(str, ezDLb, ncz6mJ, gAJbYy, list).oZ7qYn(true);
        n84TFkA9(str, ezDLb, ncz6mJ, gAJbYy, list);
    }

    public void mTWLV(String str) {
        this.aXYSYCVY.remove(str);
    }

    public void n84TFkA9(String str, EzDLb ezDLb, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, List list) {
        if (this.aXYSYCVY.containsKey(str)) {
            AAnYcst aAnYcst = new AAnYcst(ezDLb, ncz6mJ, gAJbYy, list);
            AAnYcst aAnYcst2 = (AAnYcst) this.aXYSYCVY.get(str);
            aAnYcst.oZ7qYn(aAnYcst2.aXYSYCVY());
            aAnYcst.dUI84(aAnYcst2.eszJ2B0a());
            this.aXYSYCVY.put(str, aAnYcst);
        }
    }

    public Collection oZ7qYn() {
        return Collections.unmodifiableCollection(q1ORKN(new MY3jR() { // from class: androidx.camera.core.impl.FgkUs1
            @Override // androidx.camera.core.impl.IWF8xU2q.MY3jR
            public final boolean eszJ2B0a(IWF8xU2q.AAnYcst aAnYcst) {
                return aAnYcst.aXYSYCVY();
            }
        }));
    }

    public Collection osx7Pl0E() {
        return Collections.unmodifiableCollection(q1ORKN(new MY3jR() { // from class: androidx.camera.core.impl.AWBQ0Hz
            @Override // androidx.camera.core.impl.IWF8xU2q.MY3jR
            public final boolean eszJ2B0a(IWF8xU2q.AAnYcst aAnYcst) {
                return IWF8xU2q.eszJ2B0a(aAnYcst);
            }
        }));
    }

    public void oyaOvpOs(String str) {
        if (this.aXYSYCVY.containsKey(str)) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(str);
            aAnYcst.dUI84(false);
            if (aAnYcst.aXYSYCVY()) {
                return;
            }
            this.aXYSYCVY.remove(str);
        }
    }

    public final Collection q1ORKN(MY3jR mY3jR) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            if (mY3jR == null || mY3jR.eszJ2B0a((AAnYcst) entry.getValue())) {
                arrayList.add(((AAnYcst) entry.getValue()).zDWsfFRp());
            }
        }
        return arrayList;
    }

    public final AAnYcst qLLw0g(String str, EzDLb ezDLb, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, List list) {
        AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(str);
        if (aAnYcst != null) {
            return aAnYcst;
        }
        AAnYcst aAnYcst2 = new AAnYcst(ezDLb, ncz6mJ, gAJbYy, list);
        this.aXYSYCVY.put(str, aAnYcst2);
        return aAnYcst2;
    }

    public void rJCQt16(String str, EzDLb ezDLb, Ncz6mJ ncz6mJ, GAJbYy gAJbYy, List list) {
        qLLw0g(str, ezDLb, ncz6mJ, gAJbYy, list).dUI84(true);
    }

    public Collection rjljd6i() {
        return Collections.unmodifiableCollection(uTIfLNK0(new MY3jR() { // from class: androidx.camera.core.impl.TEyEX
            @Override // androidx.camera.core.impl.IWF8xU2q.MY3jR
            public final boolean eszJ2B0a(IWF8xU2q.AAnYcst aAnYcst) {
                return aAnYcst.aXYSYCVY();
            }
        }));
    }

    public void rtsRj(String str) {
        if (this.aXYSYCVY.containsKey(str)) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(str);
            aAnYcst.oZ7qYn(false);
            if (aAnYcst.eszJ2B0a()) {
                return;
            }
            this.aXYSYCVY.remove(str);
        }
    }

    public final Collection uTIfLNK0(MY3jR mY3jR) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            if (mY3jR == null || mY3jR.eszJ2B0a((AAnYcst) entry.getValue())) {
                arrayList.add(((AAnYcst) entry.getValue()).osx7Pl0E());
            }
        }
        return arrayList;
    }

    public final Collection uYRSwDm(MY3jR mY3jR) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            if (mY3jR == null || mY3jR.eszJ2B0a((AAnYcst) entry.getValue())) {
                arrayList.add((AAnYcst) entry.getValue());
            }
        }
        return arrayList;
    }

    public boolean yxejkub(String str) {
        if (this.aXYSYCVY.containsKey(str)) {
            return ((AAnYcst) this.aXYSYCVY.get(str)).aXYSYCVY();
        }
        return false;
    }

    public Collection zPJpxWz() {
        return Collections.unmodifiableCollection(uYRSwDm(new MY3jR() { // from class: androidx.camera.core.impl.XVd5q
            @Override // androidx.camera.core.impl.IWF8xU2q.MY3jR
            public final boolean eszJ2B0a(IWF8xU2q.AAnYcst aAnYcst) {
                return aAnYcst.aXYSYCVY();
            }
        }));
    }
}
