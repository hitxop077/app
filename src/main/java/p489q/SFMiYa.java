package p489q;

import M.LNd998w;
import M.RFQ3AA8;
import androidx.camera.view.H8UuVVi;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa implements LNd998w, H.MY3jR {
    public static final Q.AAnYcst rjljd6i = new Q.AAnYcst() { // from class: q.JQAVH
        @Override // Q.AAnYcst
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };
    public final Map aXYSYCVY;
    public final AtomicReference dUI84;
    public final Map eLbhX59K;
    public final Map eszJ2B0a;
    public Set ivfTYNl;
    public final HicDZW oZ7qYn;
    public final JmXmcSi osx7Pl0E;
    public final List zDWsfFRp;

    public static List rJCQt16(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public static AAnYcst uTIfLNK0(Executor executor) {
        return new AAnYcst(executor);
    }

    public static /* synthetic */ Object zPJpxWz(SFMiYa sFMiYa, RFQ3AA8 rfq3aa8) {
        sFMiYa.getClass();
        return rfq3aa8.oZ7qYn().eszJ2B0a(new ZKBAd(rfq3aa8, sFMiYa));
    }

    @Override // p489q.LNd998w
    public Q.MY3jR aXYSYCVY(GMtmhHQ gMtmhHQ) {
        Q.AAnYcst aAnYcstOZ7qYn = oZ7qYn(gMtmhHQ);
        if (aAnYcstOZ7qYn == null) {
            return AliKj1I.ivfTYNl();
        }
        return aAnYcstOZ7qYn instanceof AliKj1I ? (AliKj1I) aAnYcstOZ7qYn : AliKj1I.osx7Pl0E(aAnYcstOZ7qYn);
    }

    @Override // p489q.LNd998w
    public synchronized Q.AAnYcst eLbhX59K(GMtmhHQ gMtmhHQ) {
        H8UuVVi h8UuVVi = (H8UuVVi) this.eLbhX59K.get(gMtmhHQ);
        if (h8UuVVi != null) {
            return h8UuVVi;
        }
        return rjljd6i;
    }

    public final void jAM6dcNA() {
        Boolean bool = (Boolean) this.dUI84.get();
        if (bool != null) {
            yxejkub(this.eszJ2B0a, bool.booleanValue());
        }
    }

    public void mTWLV(boolean z10) {
        HashMap map;
        if (H8UuVVi.eszJ2B0a(this.dUI84, null, Boolean.valueOf(z10))) {
            synchronized (this) {
                map = new HashMap(this.eszJ2B0a);
            }
            yxejkub(map, z10);
        }
    }

    public final List n84TFkA9() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) entry.getKey();
            if (!rfq3aa8.mTWLV()) {
                Q.AAnYcst aAnYcst = (Q.AAnYcst) entry.getValue();
                for (GMtmhHQ gMtmhHQ : rfq3aa8.zPJpxWz()) {
                    if (!map.containsKey(gMtmhHQ)) {
                        map.put(gMtmhHQ, new HashSet());
                    }
                    ((Set) map.get(gMtmhHQ)).add(aAnYcst);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.eLbhX59K.containsKey(entry2.getKey())) {
                final H8UuVVi h8UuVVi = (H8UuVVi) this.eLbhX59K.get(entry2.getKey());
                for (final Q.AAnYcst aAnYcst2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: q.VVpVRy
                        @Override // java.lang.Runnable
                        public final void run() {
                            h8UuVVi.eszJ2B0a(aAnYcst2);
                        }
                    });
                }
            } else {
                this.eLbhX59K.put((GMtmhHQ) entry2.getKey(), H8UuVVi.aXYSYCVY((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // p489q.LNd998w
    public synchronized Q.AAnYcst oZ7qYn(GMtmhHQ gMtmhHQ) {
        ItX6BnZf.eLbhX59K(gMtmhHQ, "Null interface requested.");
        return (Q.AAnYcst) this.aXYSYCVY.get(gMtmhHQ);
    }

    public final List oyaOvpOs(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) it2.next();
            if (rfq3aa8.mTWLV()) {
                final Q.AAnYcst aAnYcst = (Q.AAnYcst) this.eszJ2B0a.get(rfq3aa8);
                for (GMtmhHQ gMtmhHQ : rfq3aa8.zPJpxWz()) {
                    if (this.aXYSYCVY.containsKey(gMtmhHQ)) {
                        final AliKj1I aliKj1I = (AliKj1I) ((Q.AAnYcst) this.aXYSYCVY.get(gMtmhHQ));
                        arrayList.add(new Runnable() { // from class: q.Bv3FS
                            @Override // java.lang.Runnable
                            public final void run() {
                                aliKj1I.dUI84(aAnYcst);
                            }
                        });
                    } else {
                        this.aXYSYCVY.put(gMtmhHQ, aAnYcst);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void rtsRj() {
        for (RFQ3AA8 rfq3aa8 : this.eszJ2B0a.keySet()) {
            for (Gyx10a gyx10a : rfq3aa8.dUI84()) {
                if (gyx10a.dUI84() && !this.eLbhX59K.containsKey(gyx10a.eLbhX59K())) {
                    this.eLbhX59K.put(gyx10a.eLbhX59K(), H8UuVVi.aXYSYCVY(Collections.EMPTY_SET));
                } else if (this.aXYSYCVY.containsKey(gyx10a.eLbhX59K())) {
                    continue;
                } else {
                    if (gyx10a.osx7Pl0E()) {
                        throw new LksRT6(String.format("Unsatisfied dependency for component %s: %s", rfq3aa8, gyx10a.eLbhX59K()));
                    }
                    if (!gyx10a.dUI84()) {
                        this.aXYSYCVY.put(gyx10a.eLbhX59K(), AliKj1I.ivfTYNl());
                    }
                }
            }
        }
    }

    public final void uYRSwDm(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it2 = this.zDWsfFRp.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((Q.AAnYcst) it2.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.oZ7qYn.eszJ2B0a(componentRegistrar));
                        it2.remove();
                    }
                } catch (Jg4Z0Io9 unused) {
                    it2.remove();
                }
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                for (Object obj : ((RFQ3AA8) it3.next()).zPJpxWz().toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.ivfTYNl.contains(obj.toString())) {
                            it3.remove();
                            break;
                        }
                        this.ivfTYNl.add(obj.toString());
                    }
                }
            }
            if (this.eszJ2B0a.isEmpty()) {
                VI3TfJlk.eszJ2B0a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.eszJ2B0a.keySet());
                arrayList2.addAll(list);
                VI3TfJlk.eszJ2B0a(arrayList2);
            }
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                final RFQ3AA8 rfq3aa8 = (RFQ3AA8) it4.next();
                this.eszJ2B0a.put(rfq3aa8, new XR9Xco(new Q.AAnYcst() { // from class: q.Lx1jI
                    @Override // Q.AAnYcst
                    public final Object get() {
                        return SFMiYa.zPJpxWz(this.eszJ2B0a, rfq3aa8);
                    }
                }));
            }
            arrayList.addAll(oyaOvpOs(list));
            arrayList.addAll(n84TFkA9());
            rtsRj();
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        jAM6dcNA();
    }

    public final void yxejkub(Map map, boolean z10) {
        for (Map.Entry entry : map.entrySet()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) entry.getKey();
            Q.AAnYcst aAnYcst = (Q.AAnYcst) entry.getValue();
            if (rfq3aa8.uYRSwDm() || (rfq3aa8.yxejkub() && z10)) {
                aAnYcst.get();
            }
        }
        this.osx7Pl0E.zDWsfFRp();
    }

    public SFMiYa(Executor executor, Iterable iterable, Collection collection, HicDZW hicDZW) {
        this.eszJ2B0a = new HashMap();
        this.aXYSYCVY = new HashMap();
        this.eLbhX59K = new HashMap();
        this.ivfTYNl = new HashSet();
        this.dUI84 = new AtomicReference();
        JmXmcSi jmXmcSi = new JmXmcSi(executor);
        this.osx7Pl0E = jmXmcSi;
        this.oZ7qYn = hicDZW;
        ArrayList arrayList = new ArrayList();
        arrayList.add(RFQ3AA8.rJCQt16(jmXmcSi, JmXmcSi.class, LNd998w.class, RFQ3AA8.class));
        arrayList.add(RFQ3AA8.rJCQt16(this, H.MY3jR.class, new Class[0]));
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) it2.next();
            if (rfq3aa8 != null) {
                arrayList.add(rfq3aa8);
            }
        }
        this.zDWsfFRp = rJCQt16(iterable);
        uYRSwDm(arrayList);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Executor eszJ2B0a;
        public final List aXYSYCVY = new ArrayList();
        public final List eLbhX59K = new ArrayList();
        public HicDZW zDWsfFRp = HicDZW.eszJ2B0a;

        public AAnYcst(Executor executor) {
            this.eszJ2B0a = executor;
        }

        public AAnYcst aXYSYCVY(RFQ3AA8 rfq3aa8) {
            this.eLbhX59K.add(rfq3aa8);
            return this;
        }

        public AAnYcst eLbhX59K(final ComponentRegistrar componentRegistrar) {
            this.aXYSYCVY.add(new Q.AAnYcst() { // from class: q.U080F
                @Override // Q.AAnYcst
                public final Object get() {
                    return SFMiYa.AAnYcst.eszJ2B0a(componentRegistrar);
                }
            });
            return this;
        }

        public SFMiYa ivfTYNl() {
            return new SFMiYa(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public AAnYcst osx7Pl0E(HicDZW hicDZW) {
            this.zDWsfFRp = hicDZW;
            return this;
        }

        public AAnYcst zDWsfFRp(Collection collection) {
            this.aXYSYCVY.addAll(collection);
            return this;
        }

        public static /* synthetic */ ComponentRegistrar eszJ2B0a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
