package com.google.firebase.remoteconfig.internal;

import R.GU39Hcg;
import R.VVpVRy;
import a4dh7ol.Lx1jI;
import android.text.format.DateUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.RFQ3AA8;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p369m0.Bv3FS;
import p369m0.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public final Q.AAnYcst aXYSYCVY;
    public final ConfigFetchHttpClient dUI84;
    public final Executor eLbhX59K;
    public final GU39Hcg eszJ2B0a;
    public final Random ivfTYNl;
    public final LNd998w oZ7qYn;
    public final p400n0.N1vNRFSd osx7Pl0E;
    public final Map rjljd6i;
    public final an89d.XbU7b zDWsfFRp;
    public static final long zPJpxWz = TimeUnit.HOURS.toSeconds(12);
    public static final int[] qLLw0g = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        BASE("BASE"),
        REALTIME("REALTIME");

        private final String value;

        AAnYcst(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final int aXYSYCVY;
        public final com.google.firebase.remoteconfig.internal.AAnYcst eLbhX59K;
        public final Date eszJ2B0a;
        public final String zDWsfFRp;

        public MY3jR(Date date, int i10, com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst, String str) {
            this.eszJ2B0a = date;
            this.aXYSYCVY = i10;
            this.eLbhX59K = aAnYcst;
            this.zDWsfFRp = str;
        }

        public static MY3jR aXYSYCVY(com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst, String str) {
            return new MY3jR(aAnYcst.oZ7qYn(), 0, aAnYcst, str);
        }

        public static MY3jR eLbhX59K(Date date) {
            return new MY3jR(date, 2, null, null);
        }

        public static MY3jR eszJ2B0a(Date date, com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst) {
            return new MY3jR(date, 1, aAnYcst, null);
        }

        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public int osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public com.google.firebase.remoteconfig.internal.AAnYcst zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    public RFQ3AA8(GU39Hcg gU39Hcg, Q.AAnYcst aAnYcst, Executor executor, an89d.XbU7b xbU7b, Random random, p400n0.N1vNRFSd n1vNRFSd, ConfigFetchHttpClient configFetchHttpClient, LNd998w lNd998w, Map map) {
        this.eszJ2B0a = gU39Hcg;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = executor;
        this.zDWsfFRp = xbU7b;
        this.ivfTYNl = random;
        this.osx7Pl0E = n1vNRFSd;
        this.dUI84 = configFetchHttpClient;
        this.oZ7qYn = lNd998w;
        this.rjljd6i = map;
    }

    public static /* synthetic */ Task eLbhX59K(RFQ3AA8 rfq3aa8, Date date, Task task) {
        rfq3aa8.c1pvtY(task, date);
        return task;
    }

    public static /* synthetic */ Task eszJ2B0a(RFQ3AA8 rfq3aa8, Task task, Task task2, Date date, Map map, Task task3) {
        rfq3aa8.getClass();
        if (task.jAM6dcNA()) {
            return !task2.jAM6dcNA() ? Lx1jI.ivfTYNl(new p369m0.Lx1jI("Firebase Installations failed to get installation auth token for fetch.", task2.uTIfLNK0())) : rfq3aa8.q1ORKN((String) task.uYRSwDm(), ((VVpVRy) task2.uYRSwDm()).aXYSYCVY(), date, map);
        }
        return Lx1jI.ivfTYNl(new p369m0.Lx1jI("Firebase Installations failed to get installation ID for fetch.", task.uTIfLNK0()));
    }

    public final LNd998w.MY3jR bsO5Vo(int i10, Date date) {
        if (oyaOvpOs(i10)) {
            sMxPLer(date);
        }
        return this.oZ7qYn.eszJ2B0a();
    }

    public final void c1pvtY(Task task, Date date) {
        if (task.jAM6dcNA()) {
            this.oZ7qYn.rJCQt16(date);
            return;
        }
        Exception excUTIfLNK0 = task.uTIfLNK0();
        if (excUTIfLNK0 == null) {
            return;
        }
        if (excUTIfLNK0 instanceof p369m0.VVpVRy) {
            this.oZ7qYn.jAM6dcNA();
        } else {
            this.oZ7qYn.mTWLV();
        }
    }

    public final U080F dUI84(U080F u080f) throws p369m0.Lx1jI {
        String str;
        int httpStatusCode = u080f.getHttpStatusCode();
        if (httpStatusCode == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (httpStatusCode == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (httpStatusCode == 429) {
                throw new p369m0.Lx1jI("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (httpStatusCode != 500) {
                switch (httpStatusCode) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new U080F(u080f.getHttpStatusCode(), "Fetch failed: " + str, u080f);
    }

    public long jAM6dcNA() {
        return this.oZ7qYn.osx7Pl0E();
    }

    public final Long mTWLV() {
        p306k.MY3jR mY3jR = (p306k.MY3jR) this.aXYSYCVY.get();
        if (mY3jR == null) {
            return null;
        }
        return (Long) mY3jR.dUI84(true).get("_fot");
    }

    public final boolean n84TFkA9(LNd998w.MY3jR mY3jR, int i10) {
        return mY3jR.aXYSYCVY() > 1 || i10 == 429;
    }

    public final String oZ7qYn(long j10) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j10)));
    }

    public final boolean osx7Pl0E(long j10, Date date) {
        Date dateIvfTYNl = this.oZ7qYn.ivfTYNl();
        if (dateIvfTYNl.equals(LNd998w.ivfTYNl)) {
            return false;
        }
        return date.before(new Date(dateIvfTYNl.getTime() + TimeUnit.SECONDS.toMillis(j10)));
    }

    public final boolean oyaOvpOs(int i10) {
        return i10 == 429 || i10 == 502 || i10 == 503 || i10 == 504;
    }

    public final Task q1ORKN(String str, String str2, Date date, Map map) {
        try {
            final MY3jR mY3jRQLLw0g = qLLw0g(str, str2, date, map);
            return mY3jRQLLw0g.osx7Pl0E() != 0 ? Lx1jI.osx7Pl0E(mY3jRQLLw0g) : this.osx7Pl0E.rjljd6i(mY3jRQLLw0g.zDWsfFRp()).oyaOvpOs(this.eLbhX59K, new a4dh7ol.GU39Hcg() { // from class: n0.JQAVH
                @Override // a4dh7ol.GU39Hcg
                public final Task eszJ2B0a(Object obj) {
                    return Lx1jI.osx7Pl0E(mY3jRQLLw0g);
                }
            });
        } catch (Bv3FS e10) {
            return Lx1jI.ivfTYNl(e10);
        }
    }

    public final MY3jR qLLw0g(String str, String str2, Date date, Map map) throws Bv3FS {
        Date date2;
        try {
            date2 = date;
            try {
                MY3jR mY3jRFetch = this.dUI84.fetch(this.dUI84.zDWsfFRp(), str, str2, rtsRj(), this.oZ7qYn.zDWsfFRp(), map, mTWLV(), date2);
                if (mY3jRFetch.zDWsfFRp() != null) {
                    this.oZ7qYn.uYRSwDm(mY3jRFetch.zDWsfFRp().qLLw0g());
                }
                if (mY3jRFetch.ivfTYNl() != null) {
                    this.oZ7qYn.uTIfLNK0(mY3jRFetch.ivfTYNl());
                }
                this.oZ7qYn.rjljd6i();
                return mY3jRFetch;
            } catch (U080F e10) {
                e = e10;
                U080F u080f = e;
                LNd998w.MY3jR mY3jRBsO5Vo = bsO5Vo(u080f.getHttpStatusCode(), date2);
                if (n84TFkA9(mY3jRBsO5Vo, u080f.getHttpStatusCode())) {
                    throw new p369m0.VVpVRy(mY3jRBsO5Vo.eszJ2B0a().getTime());
                }
                throw dUI84(u080f);
            }
        } catch (U080F e11) {
            e = e11;
            date2 = date;
        }
    }

    public final long rJCQt16(int i10) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = qLLw0g;
        long millis = timeUnit.toMillis(iArr[Math.min(i10, iArr.length) - 1]);
        return (millis / 2) + ((long) this.ivfTYNl.nextInt((int) millis));
    }

    public Task rjljd6i() {
        return zPJpxWz(this.oZ7qYn.dUI84());
    }

    public final Map rtsRj() {
        HashMap map = new HashMap();
        p306k.MY3jR mY3jR = (p306k.MY3jR) this.aXYSYCVY.get();
        if (mY3jR != null) {
            for (Map.Entry entry : mY3jR.dUI84(false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    public final void sMxPLer(Date date) {
        int iAXYSYCVY = this.oZ7qYn.eszJ2B0a().aXYSYCVY() + 1;
        this.oZ7qYn.qLLw0g(iAXYSYCVY, new Date(date.getTime() + rJCQt16(iAXYSYCVY)));
    }

    public final Task uTIfLNK0(Task task, long j10, final Map map) {
        final RFQ3AA8 rfq3aa8;
        Task taskQ1ORKN;
        final Date date = new Date(this.zDWsfFRp.currentTimeMillis());
        if (task.jAM6dcNA() && osx7Pl0E(j10, date)) {
            return Lx1jI.osx7Pl0E(MY3jR.eLbhX59K(date));
        }
        Date dateYxejkub = yxejkub(date);
        if (dateYxejkub != null) {
            taskQ1ORKN = Lx1jI.ivfTYNl(new p369m0.VVpVRy(oZ7qYn(dateYxejkub.getTime() - date.getTime()), dateYxejkub.getTime()));
            rfq3aa8 = this;
        } else {
            final Task id2 = this.eszJ2B0a.getId();
            final Task taskEszJ2B0a = this.eszJ2B0a.eszJ2B0a(false);
            rfq3aa8 = this;
            taskQ1ORKN = Lx1jI.qLLw0g(id2, taskEszJ2B0a).q1ORKN(this.eLbhX59K, new a4dh7ol.RFQ3AA8() { // from class: n0.W7Cnq5
                @Override // a4dh7ol.RFQ3AA8
                public final Object eszJ2B0a(Task task2) {
                    return RFQ3AA8.eszJ2B0a(this.eszJ2B0a, id2, taskEszJ2B0a, date, map, task2);
                }
            });
        }
        return taskQ1ORKN.q1ORKN(rfq3aa8.eLbhX59K, new a4dh7ol.RFQ3AA8() { // from class: n0.GU39Hcg
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task2) {
                return RFQ3AA8.eLbhX59K(this.eszJ2B0a, date, task2);
            }
        });
    }

    public Task uYRSwDm(AAnYcst aAnYcst, int i10) {
        final HashMap map = new HashMap(this.rjljd6i);
        map.put("X-Firebase-RC-Fetch-Type", aAnYcst.getValue() + "/" + i10);
        return this.osx7Pl0E.ivfTYNl().q1ORKN(this.eLbhX59K, new a4dh7ol.RFQ3AA8() { // from class: n0.HicDZW
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) {
                return this.eszJ2B0a.uTIfLNK0(task, 0L, map);
            }
        });
    }

    public final Date yxejkub(Date date) {
        Date dateEszJ2B0a = this.oZ7qYn.eszJ2B0a().eszJ2B0a();
        if (date.before(dateEszJ2B0a)) {
            return dateEszJ2B0a;
        }
        return null;
    }

    public Task zPJpxWz(final long j10) {
        final HashMap map = new HashMap(this.rjljd6i);
        map.put("X-Firebase-RC-Fetch-Type", AAnYcst.BASE.getValue() + "/1");
        return this.osx7Pl0E.ivfTYNl().q1ORKN(this.eLbhX59K, new a4dh7ol.RFQ3AA8() { // from class: n0.XbU7b
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) {
                return this.eszJ2B0a.uTIfLNK0(task, j10, map);
            }
        });
    }
}
