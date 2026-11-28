package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p123e0.GU39Hcg;
import p154f0.N1vNRFSd;
import p276j0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Trace extends Z.AAnYcst implements Parcelable, p215h0.MY3jR {
    public Timer ca3iT;
    public final Lx1jI dNE3s;
    public final Map fdmP9GD;
    public final GaugeManager gmzPK;
    public final com.google.firebase.perf.util.MY3jR i2VlO;
    public final WeakReference njNibPNp;
    public final List pz7TsV;
    public final Trace vo5p9AUA;
    public final List vskcqLTQ;
    public final Map xINpNt2d;
    public final String zYD7SXW6;
    public Timer zigsCJW;
    public static final p094d0.MY3jR bBHqyf = p094d0.MY3jR.ivfTYNl();
    public static final Map xnFvJEz = new ConcurrentHashMap();
    public static final Parcelable.Creator<Trace> CREATOR = new MY3jR();
    public static final Parcelable.Creator cOkM2 = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i10) {
            return new Trace[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i10) {
            return new Trace[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false, null);
        }
    }

    public /* synthetic */ Trace(Parcel parcel, boolean z10, MY3jR mY3jR) {
        this(parcel, z10);
    }

    public static Trace eLbhX59K(String str) {
        return new Trace(str);
    }

    public final void aXYSYCVY(String str, String str2) {
        if (q1ORKN()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.zYD7SXW6));
        }
        if (!this.fdmP9GD.containsKey(str) && this.fdmP9GD.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        N1vNRFSd.zDWsfFRp(str, str2);
    }

    public List dUI84() {
        List listUnmodifiableList;
        synchronized (this.vskcqLTQ) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.vskcqLTQ) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listUnmodifiableList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p215h0.MY3jR
    public void eszJ2B0a(PerfSession perfSession) {
        if (perfSession == null) {
            bBHqyf.zPJpxWz("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!zPJpxWz() || q1ORKN()) {
                return;
            }
            this.vskcqLTQ.add(perfSession);
        }
    }

    public void finalize() throws Throwable {
        try {
            if (qLLw0g()) {
                bBHqyf.qLLw0g("Trace '%s' is started but not stopped when it is destructed!", this.zYD7SXW6);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    public String getAttribute(String str) {
        return (String) this.fdmP9GD.get(str);
    }

    public Map<String, String> getAttributes() {
        return new HashMap(this.fdmP9GD);
    }

    public long getLongMetric(String str) {
        Counter counter = str != null ? (Counter) this.xINpNt2d.get(str.trim()) : null;
        if (counter == null) {
            return 0L;
        }
        return counter.eszJ2B0a();
    }

    public void incrementMetric(String str, long j10) {
        String strIvfTYNl = N1vNRFSd.ivfTYNl(str);
        if (strIvfTYNl != null) {
            bBHqyf.zDWsfFRp("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strIvfTYNl);
            return;
        }
        if (!zPJpxWz()) {
            bBHqyf.qLLw0g("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.zYD7SXW6);
        } else {
            if (q1ORKN()) {
                bBHqyf.qLLw0g("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.zYD7SXW6);
                return;
            }
            Counter counterUTIfLNK0 = uTIfLNK0(str.trim());
            counterUTIfLNK0.eLbhX59K(j10);
            bBHqyf.aXYSYCVY("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(counterUTIfLNK0.eszJ2B0a()), this.zYD7SXW6);
        }
    }

    public Timer ivfTYNl() {
        return this.ca3iT;
    }

    public Timer oZ7qYn() {
        return this.zigsCJW;
    }

    public String osx7Pl0E() {
        return this.zYD7SXW6;
    }

    public void putAttribute(String str, String str2) {
        boolean z10;
        try {
            str = str.trim();
            str2 = str2.trim();
            aXYSYCVY(str, str2);
            bBHqyf.aXYSYCVY("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.zYD7SXW6);
            z10 = true;
        } catch (Exception e10) {
            bBHqyf.zDWsfFRp("Can not set attribute '%s' with value '%s' (%s)", str, str2, e10.getMessage());
            z10 = false;
        }
        if (z10) {
            this.fdmP9GD.put(str, str2);
        }
    }

    public void putMetric(String str, long j10) {
        String strIvfTYNl = N1vNRFSd.ivfTYNl(str);
        if (strIvfTYNl != null) {
            bBHqyf.zDWsfFRp("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strIvfTYNl);
            return;
        }
        if (!zPJpxWz()) {
            bBHqyf.qLLw0g("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.zYD7SXW6);
        } else if (q1ORKN()) {
            bBHqyf.qLLw0g("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.zYD7SXW6);
        } else {
            uTIfLNK0(str.trim()).zDWsfFRp(j10);
            bBHqyf.aXYSYCVY("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j10), this.zYD7SXW6);
        }
    }

    public boolean q1ORKN() {
        return this.ca3iT != null;
    }

    public boolean qLLw0g() {
        return zPJpxWz() && !q1ORKN();
    }

    public void removeAttribute(String str) {
        if (q1ORKN()) {
            bBHqyf.eLbhX59K("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.fdmP9GD.remove(str);
        }
    }

    public List rjljd6i() {
        return this.pz7TsV;
    }

    public void start() {
        if (!p004a0.MY3jR.dUI84().f4bPf()) {
            bBHqyf.eszJ2B0a("Trace feature is disabled.");
            return;
        }
        String strOsx7Pl0E = N1vNRFSd.osx7Pl0E(this.zYD7SXW6);
        if (strOsx7Pl0E != null) {
            bBHqyf.zDWsfFRp("Cannot start trace '%s'. Trace name is invalid.(%s)", this.zYD7SXW6, strOsx7Pl0E);
            return;
        }
        if (this.zigsCJW != null) {
            bBHqyf.zDWsfFRp("Trace '%s' has already started, should not start again!", this.zYD7SXW6);
            return;
        }
        this.zigsCJW = this.i2VlO.eszJ2B0a();
        registerForAppState();
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.njNibPNp);
        eszJ2B0a(perfSession);
        if (perfSession.ivfTYNl()) {
            this.gmzPK.collectGaugeMetricOnce(perfSession.zDWsfFRp());
        }
    }

    public void stop() {
        if (!zPJpxWz()) {
            bBHqyf.zDWsfFRp("Trace '%s' has not been started so unable to stop!", this.zYD7SXW6);
            return;
        }
        if (q1ORKN()) {
            bBHqyf.zDWsfFRp("Trace '%s' has already stopped, should not stop again!", this.zYD7SXW6);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.njNibPNp);
        unregisterForAppState();
        Timer timerEszJ2B0a = this.i2VlO.eszJ2B0a();
        this.ca3iT = timerEszJ2B0a;
        if (this.vo5p9AUA == null) {
            uYRSwDm(timerEszJ2B0a);
            if (this.zYD7SXW6.isEmpty()) {
                bBHqyf.eLbhX59K("Trace name is empty, no log is sent to server");
                return;
            }
            this.dNE3s.c1pvtY(new GU39Hcg(this).eszJ2B0a(), getAppState());
            if (SessionManager.getInstance().perfSession().ivfTYNl()) {
                this.gmzPK.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().zDWsfFRp());
            }
        }
    }

    public final Counter uTIfLNK0(String str) {
        Counter counter = (Counter) this.xINpNt2d.get(str);
        if (counter != null) {
            return counter;
        }
        Counter counter2 = new Counter(str);
        this.xINpNt2d.put(str, counter2);
        return counter2;
    }

    public final void uYRSwDm(Timer timer) {
        if (this.pz7TsV.isEmpty()) {
            return;
        }
        Trace trace = (Trace) this.pz7TsV.get(this.pz7TsV.size() - 1);
        if (trace.ca3iT == null) {
            trace.ca3iT = timer;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.vo5p9AUA, 0);
        parcel.writeString(this.zYD7SXW6);
        parcel.writeList(this.pz7TsV);
        parcel.writeMap(this.xINpNt2d);
        parcel.writeParcelable(this.zigsCJW, 0);
        parcel.writeParcelable(this.ca3iT, 0);
        synchronized (this.vskcqLTQ) {
            parcel.writeList(this.vskcqLTQ);
        }
    }

    public Map zDWsfFRp() {
        return this.xINpNt2d;
    }

    public boolean zPJpxWz() {
        return this.zigsCJW != null;
    }

    public Trace(String str) {
        this(str, Lx1jI.qLLw0g(), new com.google.firebase.perf.util.MY3jR(), Z.MY3jR.ivfTYNl(), GaugeManager.getInstance());
    }

    public Trace(String str, Lx1jI lx1jI, com.google.firebase.perf.util.MY3jR mY3jR, Z.MY3jR mY3jR2) {
        this(str, lx1jI, mY3jR, mY3jR2, GaugeManager.getInstance());
    }

    public Trace(String str, Lx1jI lx1jI, com.google.firebase.perf.util.MY3jR mY3jR, Z.MY3jR mY3jR2, GaugeManager gaugeManager) {
        super(mY3jR2);
        this.njNibPNp = new WeakReference(this);
        this.vo5p9AUA = null;
        this.zYD7SXW6 = str.trim();
        this.pz7TsV = new ArrayList();
        this.xINpNt2d = new ConcurrentHashMap();
        this.fdmP9GD = new ConcurrentHashMap();
        this.i2VlO = mY3jR;
        this.dNE3s = lx1jI;
        this.vskcqLTQ = Collections.synchronizedList(new ArrayList());
        this.gmzPK = gaugeManager;
    }

    public Trace(Parcel parcel, boolean z10) {
        super(z10 ? null : Z.MY3jR.ivfTYNl());
        this.njNibPNp = new WeakReference(this);
        this.vo5p9AUA = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.zYD7SXW6 = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.pz7TsV = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.xINpNt2d = concurrentHashMap;
        this.fdmP9GD = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, Counter.class.getClassLoader());
        this.zigsCJW = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        this.ca3iT = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.vskcqLTQ = listSynchronizedList;
        parcel.readList(listSynchronizedList, PerfSession.class.getClassLoader());
        if (z10) {
            this.dNE3s = null;
            this.i2VlO = null;
            this.gmzPK = null;
        } else {
            this.dNE3s = Lx1jI.qLLw0g();
            this.i2VlO = new com.google.firebase.perf.util.MY3jR();
            this.gmzPK = GaugeManager.getInstance();
        }
    }
}
