package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FsJiNjAN {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public final Object aXYSYCVY;
    public volatile List dUI84;
    public I1KGSb0S eLbhX59K;
    public final Executor eszJ2B0a;
    public Sk4GIh ivfTYNl;
    public final AtomicBoolean oZ7qYn;
    public final AAnYcst osx7Pl0E;
    public final Map qLLw0g;
    public final CopyOnWriteArrayList rjljd6i;
    public AL02fFI zDWsfFRp;
    public final CopyOnWriteArrayList zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Sk4GIh.MY3jR {
        public AAnYcst() {
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(List list) {
            I1KGSb0S i1KGSb0S;
            List listEmptyList;
            if (FsJiNjAN.this.oZ7qYn.get() && (i1KGSb0S = FsJiNjAN.this.eLbhX59K) != null) {
                if (list != null) {
                    List list2 = list;
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        listEmptyList.add(((nuw20tz.O5Z56VT6) it2.next()).eLbhX59K());
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                try {
                    i1KGSb0S.osx7Pl0E(listEmptyList);
                    Set setZDWsfFRp = i1KGSb0S.zDWsfFRp();
                    Intrinsics.checkNotNullExpressionValue(setZDWsfFRp, "getAvailableCameraIds(...)");
                    Set<String> set = setZDWsfFRp;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
                    for (String str : set) {
                        nuw20tz.O5Z56VT6.MY3jR mY3jR = nuw20tz.O5Z56VT6.eLbhX59K;
                        Intrinsics.checkNotNull(str);
                        arrayList.add(nuw20tz.O5Z56VT6.MY3jR.zDWsfFRp(mY3jR, str, null, null, 6, null));
                    }
                    FsJiNjAN.this.mTWLV(arrayList);
                } catch (Exception e10) {
                    nuw20tz.BcXKTU.zDWsfFRp("CameraPresencePrvdr", "CameraFactory failed to update. Triggering refresh.", e10);
                    Sk4GIh sk4GIh = FsJiNjAN.this.ivfTYNl;
                    if (sk4GIh != null) {
                        sk4GIh.aXYSYCVY();
                    }
                }
            }
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        public void onError(Throwable t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            if (FsJiNjAN.this.oZ7qYn.get()) {
                nuw20tz.BcXKTU.zDWsfFRp("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", t10);
                Sk4GIh sk4GIh = FsJiNjAN.this.ivfTYNl;
                if (sk4GIh != null) {
                    sk4GIh.aXYSYCVY();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public FsJiNjAN(Executor backgroundExecutor) {
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        this.eszJ2B0a = backgroundExecutor;
        this.aXYSYCVY = new Object();
        this.osx7Pl0E = new AAnYcst();
        this.dUI84 = CollectionsKt.emptyList();
        this.oZ7qYn = new AtomicBoolean(false);
        this.rjljd6i = new CopyOnWriteArrayList();
        this.zPJpxWz = new CopyOnWriteArrayList();
        this.qLLw0g = new LinkedHashMap();
    }

    public static final void jAM6dcNA(QChIE25g qChIE25g, androidx.lifecycle.RNKsLmd rNKsLmd) {
        qChIE25g.osx7Pl0E().eLbhX59K().removeObserver(rNKsLmd);
    }

    public static final void n84TFkA9(UjGBKKw ujGBKKw, androidx.lifecycle.RNKsLmd rNKsLmd) {
        ujGBKKw.eLbhX59K().observeForever(rNKsLmd);
    }

    public static final void oyaOvpOs(FsJiNjAN fsJiNjAN, String str, nuw20tz.Jg4Z0Io9 jg4Z0Io9) {
        if (!fsJiNjAN.oZ7qYn.get()) {
            nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
            return;
        }
        if ((jg4Z0Io9 != null ? jg4Z0Io9.eLbhX59K() : null) == null) {
            if ((jg4Z0Io9 != null ? jg4Z0Io9.zDWsfFRp() : null) != nuw20tz.Jg4Z0Io9.AAnYcst.CLOSED) {
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Camera ");
        sb2.append(str);
        sb2.append(" state changed to ");
        sb2.append(jg4Z0Io9.zDWsfFRp());
        sb2.append(" with error: ");
        nuw20tz.Jg4Z0Io9.MY3jR mY3jRELbhX59K = jg4Z0Io9.eLbhX59K();
        sb2.append(mY3jRELbhX59K != null ? Integer.valueOf(mY3jRELbhX59K.zDWsfFRp()) : null);
        sb2.append(". Triggering refresh.");
        nuw20tz.BcXKTU.q1ORKN("CameraPresencePrvdr", sb2.toString());
        Sk4GIh sk4GIh = fsJiNjAN.ivfTYNl;
        if (sk4GIh != null) {
            sk4GIh.aXYSYCVY();
        }
    }

    public static final void qLLw0g(List list, androidx.lifecycle.RNKsLmd rNKsLmd, String str) {
        Object next;
        androidx.lifecycle.ZKBAd zKBAdELbhX59K;
        try {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((UjGBKKw) next).ivfTYNl(), str));
            UjGBKKw ujGBKKw = (UjGBKKw) next;
            if (ujGBKKw == null || (zKBAdELbhX59K = ujGBKKw.eLbhX59K()) == null) {
                return;
            }
            zKBAdELbhX59K.removeObserver(rNKsLmd);
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void bsO5Vo() {
        if (!this.oZ7qYn.getAndSet(false)) {
            nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        nuw20tz.BcXKTU.ivfTYNl("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        Sk4GIh sk4GIh = this.ivfTYNl;
        if (sk4GIh != null) {
            sk4GIh.zDWsfFRp(this.osx7Pl0E);
        }
        zPJpxWz();
        this.rjljd6i.clear();
        this.zPJpxWz.clear();
        this.dUI84 = CollectionsKt.emptyList();
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
    }

    public final void mTWLV(List list) {
        List list2 = CollectionsKt.toList(this.dUI84);
        if (Intrinsics.areEqual(list, list2)) {
            return;
        }
        List list3 = list2;
        Set set = CollectionsKt.toSet(list3);
        List list4 = list;
        Set set2 = CollectionsKt.toSet(list4);
        Set setMinus = SetsKt.minus(set2, (Iterable) set);
        Set setMinus2 = SetsKt.minus(set, (Iterable) set2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((nuw20tz.O5Z56VT6) it2.next()).eLbhX59K());
        }
        try {
            Iterator it3 = setMinus2.iterator();
            while (it3.hasNext()) {
                rJCQt16(((nuw20tz.O5Z56VT6) it3.next()).eLbhX59K());
            }
            AL02fFI aL02fFI = this.zDWsfFRp;
            if (aL02fFI != null) {
                nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "Updating CameraRepository...");
                aL02fFI.eLbhX59K(arrayList2);
                arrayList.add(aL02fFI);
                nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "CameraRepository updated successfully.");
            }
            if (!this.rjljd6i.isEmpty()) {
                nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "Updating " + this.rjljd6i.size() + " dependent listeners...");
                for (HUx1xD hUx1xD : this.rjljd6i) {
                    hUx1xD.eLbhX59K(arrayList2);
                    Intrinsics.checkNotNull(hUx1xD);
                    arrayList.add(hUx1xD);
                }
            }
            this.dUI84 = list;
            Iterator it4 = setMinus.iterator();
            while (it4.hasNext()) {
                q1ORKN(((nuw20tz.O5Z56VT6) it4.next()).eLbhX59K());
            }
            yxejkub(setMinus, setMinus2);
        } catch (Exception e10) {
            nuw20tz.BcXKTU.zDWsfFRp("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e10);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((nuw20tz.O5Z56VT6) it5.next()).eLbhX59K());
            }
            for (HUx1xD hUx1xD2 : CollectionsKt.asReversedMutable(arrayList)) {
                try {
                    hUx1xD2.eLbhX59K(arrayList3);
                } catch (Exception e11) {
                    nuw20tz.BcXKTU.zDWsfFRp("CameraPresencePrvdr", "Failed to rollback listener: " + hUx1xD2, e11);
                }
            }
            Iterator it6 = setMinus2.iterator();
            while (it6.hasNext()) {
                q1ORKN(((nuw20tz.O5Z56VT6) it6.next()).eLbhX59K());
            }
            Iterator it7 = setMinus.iterator();
            while (it7.hasNext()) {
                rJCQt16(((nuw20tz.O5Z56VT6) it7.next()).eLbhX59K());
            }
        }
    }

    public final void q1ORKN(String str) {
        AL02fFI aL02fFI = this.zDWsfFRp;
        if (aL02fFI == null) {
            return;
        }
        try {
            QChIE25g qChIE25gQ1ORKN = aL02fFI.q1ORKN(str);
            Intrinsics.checkNotNullExpressionValue(qChIE25gQ1ORKN, "getCamera(...)");
            UjGBKKw ujGBKKwOsx7Pl0E = qChIE25gQ1ORKN.osx7Pl0E();
            Intrinsics.checkNotNullExpressionValue(ujGBKKwOsx7Pl0E, "getCameraInfoInternal(...)");
            rtsRj(ujGBKKwOsx7Pl0E);
        } catch (IllegalArgumentException unused) {
            nuw20tz.BcXKTU.q1ORKN("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void rJCQt16(String str) {
        synchronized (this.aXYSYCVY) {
            final androidx.lifecycle.RNKsLmd rNKsLmd = (androidx.lifecycle.RNKsLmd) this.qLLw0g.remove(str);
            AL02fFI aL02fFI = this.zDWsfFRp;
            if (rNKsLmd != null && aL02fFI != null) {
                try {
                    final QChIE25g qChIE25gQ1ORKN = aL02fFI.q1ORKN(str);
                    Intrinsics.checkNotNullExpressionValue(qChIE25gQ1ORKN, "getCamera(...)");
                    dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: androidx.camera.core.impl.QLaNltKD
                        @Override // java.lang.Runnable
                        public final void run() {
                            FsJiNjAN.jAM6dcNA(qChIE25gQ1ORKN, rNKsLmd);
                        }
                    });
                    nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void rjljd6i(HUx1xD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.rjljd6i.add(listener);
    }

    public final void rtsRj(final UjGBKKw ujGBKKw) {
        final String strIvfTYNl = ujGBKKw.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getCameraId(...)");
        if (this.oZ7qYn.get()) {
            synchronized (this.aXYSYCVY) {
                if (this.qLLw0g.containsKey(strIvfTYNl)) {
                    return;
                }
                final androidx.lifecycle.RNKsLmd rNKsLmd = new androidx.lifecycle.RNKsLmd() { // from class: androidx.camera.core.impl.YcaGN
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        FsJiNjAN.oyaOvpOs(this.njNibPNp, strIvfTYNl, (nuw20tz.Jg4Z0Io9) obj);
                    }
                };
                dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: androidx.camera.core.impl.CWlPQz9u
                    @Override // java.lang.Runnable
                    public final void run() {
                        FsJiNjAN.n84TFkA9(ujGBKKw, rNKsLmd);
                    }
                });
                this.qLLw0g.put(strIvfTYNl, rNKsLmd);
                nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "Registered state observer for camera: " + strIvfTYNl);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void sMxPLer(I1KGSb0S cameraFactory, AL02fFI cameraRepository) {
        Intrinsics.checkNotNullParameter(cameraFactory, "cameraFactory");
        Intrinsics.checkNotNullParameter(cameraRepository, "cameraRepository");
        if (this.oZ7qYn.compareAndSet(false, true)) {
            nuw20tz.BcXKTU.ivfTYNl("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            Set setZDWsfFRp = cameraFactory.zDWsfFRp();
            Intrinsics.checkNotNullExpressionValue(setZDWsfFRp, "getAvailableCameraIds(...)");
            Set<String> set = setZDWsfFRp;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            for (String str : set) {
                nuw20tz.O5Z56VT6.MY3jR mY3jR = nuw20tz.O5Z56VT6.eLbhX59K;
                Intrinsics.checkNotNull(str);
                arrayList.add(nuw20tz.O5Z56VT6.MY3jR.zDWsfFRp(mY3jR, str, null, null, 6, null));
            }
            this.dUI84 = arrayList;
            this.eLbhX59K = cameraFactory;
            this.zDWsfFRp = cameraRepository;
            Sk4GIh sk4GIhELbhX59K = cameraFactory.eLbhX59K();
            this.ivfTYNl = sk4GIhELbhX59K;
            if (sk4GIhELbhX59K != null) {
                sk4GIhELbhX59K.eLbhX59K(this.eszJ2B0a, this.osx7Pl0E);
            }
        }
    }

    public final void uTIfLNK0(Set set) {
        Iterator it2 = this.zPJpxWz.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public final void uYRSwDm(Set set) {
        Iterator it2 = this.zPJpxWz.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public final void yxejkub(Set set, Set set2) {
        if (!set.isEmpty()) {
            nuw20tz.BcXKTU.ivfTYNl("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            uTIfLNK0(set);
        }
        if (set2.isEmpty()) {
            return;
        }
        nuw20tz.BcXKTU.ivfTYNl("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
        uYRSwDm(set2);
    }

    public final void zPJpxWz() {
        synchronized (this.aXYSYCVY) {
            if (this.qLLw0g.isEmpty()) {
                return;
            }
            Map map = MapsKt.toMap(this.qLLw0g);
            this.qLLw0g.clear();
            Unit unit = Unit.INSTANCE;
            AL02fFI aL02fFI = this.zDWsfFRp;
            if (aL02fFI != null) {
                LinkedHashSet linkedHashSetUTIfLNK0 = aL02fFI.uTIfLNK0();
                Intrinsics.checkNotNullExpressionValue(linkedHashSetUTIfLNK0, "getCameras(...)");
                final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSetUTIfLNK0, 10));
                Iterator it2 = linkedHashSetUTIfLNK0.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((QChIE25g) it2.next()).osx7Pl0E());
                }
                nuw20tz.BcXKTU.eszJ2B0a("CameraPresencePrvdr", "Clearing all " + map.size() + " state observers.");
                ArrayList arrayList2 = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    final String str = (String) entry.getKey();
                    final androidx.lifecycle.RNKsLmd rNKsLmd = (androidx.lifecycle.RNKsLmd) entry.getValue();
                    dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: androidx.camera.core.impl.BgOcqi
                        @Override // java.lang.Runnable
                        public final void run() {
                            FsJiNjAN.qLLw0g(arrayList, rNKsLmd, str);
                        }
                    });
                    arrayList2.add(Unit.INSTANCE);
                }
            }
        }
    }
}
