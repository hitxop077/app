package p282j6;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p466p6.LNd998w;
import p466p6.Lx1jI;
import p466p6.SignalEventDb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements p282j6.MY3jR {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final RFQ3AA8 aXYSYCVY;
    public final LNd998w.MY3jR eLbhX59K;
    public final LNd998w eszJ2B0a;
    public long ivfTYNl;
    public final Gson zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(LNd998w eventDao, RFQ3AA8 configPreferenceStore, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(eventDao, "eventDao");
        Intrinsics.checkNotNullParameter(configPreferenceStore, "configPreferenceStore");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = eventDao;
        this.aXYSYCVY = configPreferenceStore;
        this.eLbhX59K = sdkType;
        this.zDWsfFRp = new Gson();
    }

    @Override // p282j6.MY3jR
    public synchronized void aXYSYCVY(List list) {
        if (list != null) {
            this.eszJ2B0a.aXYSYCVY(list);
        }
    }

    public final SignalEventDb dUI84(Lx1jI lx1jI) {
        SignalEventDb signalEventDb = new SignalEventDb(0L, null, null, null, 15, null);
        signalEventDb.dUI84(this.zDWsfFRp.toJson(lx1jI));
        signalEventDb.osx7Pl0E(lx1jI.getPriority());
        signalEventDb.ivfTYNl(Long.valueOf(lx1jI.getDeviceDateTime()));
        return signalEventDb;
    }

    @Override // p282j6.MY3jR
    public synchronized void eLbhX59K(Lx1jI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eszJ2B0a.zDWsfFRp(dUI84(event));
        ivfTYNl();
    }

    @Override // p282j6.MY3jR
    public synchronized List eszJ2B0a(int i10) {
        List listEszJ2B0a = this.eszJ2B0a.eszJ2B0a(i10);
        if (listEszJ2B0a == null) {
            return null;
        }
        return osx7Pl0E(listEszJ2B0a);
    }

    public final void ivfTYNl() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.ivfTYNl == 0) {
                this.ivfTYNl = this.aXYSYCVY.eszJ2B0a();
            }
            if (jCurrentTimeMillis - this.ivfTYNl > 480000) {
                this.ivfTYNl = jCurrentTimeMillis;
                this.aXYSYCVY.uYRSwDm(jCurrentTimeMillis);
                oZ7qYn();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void oZ7qYn() {
        try {
            int count = this.eszJ2B0a.getCount();
            int i10 = count - 1200;
            if (i10 < 0) {
                return;
            }
            if (i10 <= 100) {
                i10 = 100;
            }
            List listELbhX59K = this.eszJ2B0a.eLbhX59K(i10);
            if (listELbhX59K != null) {
                this.eszJ2B0a.aXYSYCVY(listELbhX59K);
            }
            Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).aXYSYCVY("(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ")(Not an error) DB reached 1200 max. Total db count: " + count + ", Deleting " + i10 + " items.", new Object[0]);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ")", new Object[0]);
        }
    }

    public final List osx7Pl0E(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                Lx1jI lx1jI = (Lx1jI) this.zDWsfFRp.fromJson(((SignalEventDb) list.get(i10)).getSignalEvent(), Lx1jI.class);
                lx1jI.m7KrVcu(Long.valueOf(((SignalEventDb) list.get(i10)).getId()));
                arrayList.add(lx1jI);
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(this.eLbhX59K).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(this.eLbhX59K) + ")", new Object[0]);
                arrayList2.add(Long.valueOf(((SignalEventDb) list.get(i10)).getId()));
            }
        }
        if (!arrayList2.isEmpty()) {
            this.eszJ2B0a.aXYSYCVY(arrayList2);
        }
        return arrayList;
    }

    @Override // p282j6.MY3jR
    public synchronized List zDWsfFRp(int i10) {
        List listIvfTYNl = this.eszJ2B0a.ivfTYNl(i10, 100);
        if (listIvfTYNl == null) {
            return null;
        }
        return osx7Pl0E(listIvfTYNl);
    }
}
