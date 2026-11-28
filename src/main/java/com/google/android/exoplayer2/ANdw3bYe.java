package com.google.android.exoplayer2;

import android.os.Looper;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ANdw3bYe {
    public final MY3jR aXYSYCVY;
    public Looper dUI84;
    public final t3jmd7k.LNd998w eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public Object osx7Pl0E;
    public boolean q1ORKN;
    public boolean qLLw0g;
    public boolean uTIfLNK0;
    public boolean uYRSwDm;
    public final FgkUs1 zDWsfFRp;
    public long rjljd6i = -9223372036854775807L;
    public boolean zPJpxWz = true;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void q1ORKN(int i10, Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eLbhX59K(ANdw3bYe aNdw3bYe);
    }

    public ANdw3bYe(MY3jR mY3jR, AAnYcst aAnYcst, FgkUs1 fgkUs1, int i10, t3jmd7k.LNd998w lNd998w, Looper looper) {
        this.aXYSYCVY = mY3jR;
        this.eszJ2B0a = aAnYcst;
        this.zDWsfFRp = fgkUs1;
        this.dUI84 = looper;
        this.eLbhX59K = lNd998w;
        this.oZ7qYn = i10;
    }

    public boolean aXYSYCVY() {
        return this.zPJpxWz;
    }

    public AAnYcst dUI84() {
        return this.eszJ2B0a;
    }

    public Looper eLbhX59K() {
        return this.dUI84;
    }

    public synchronized boolean eszJ2B0a(long j10) {
        boolean z10;
        try {
            t3jmd7k.MY3jR.osx7Pl0E(this.qLLw0g);
            t3jmd7k.MY3jR.osx7Pl0E(this.dUI84.getThread() != Thread.currentThread());
            long jEszJ2B0a = this.eLbhX59K.eszJ2B0a() + j10;
            while (true) {
                z10 = this.uTIfLNK0;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.eLbhX59K.eLbhX59K();
                wait(j10);
                j10 = jEszJ2B0a - this.eLbhX59K.eszJ2B0a();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.q1ORKN;
    }

    public Object ivfTYNl() {
        return this.osx7Pl0E;
    }

    public ANdw3bYe mTWLV(long j10) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.qLLw0g);
        this.rjljd6i = j10;
        return this;
    }

    public FgkUs1 oZ7qYn() {
        return this.zDWsfFRp;
    }

    public long osx7Pl0E() {
        return this.rjljd6i;
    }

    public ANdw3bYe q1ORKN() {
        t3jmd7k.MY3jR.osx7Pl0E(!this.qLLw0g);
        if (this.rjljd6i == -9223372036854775807L) {
            t3jmd7k.MY3jR.eszJ2B0a(this.zPJpxWz);
        }
        this.qLLw0g = true;
        this.aXYSYCVY.eLbhX59K(this);
        return this;
    }

    public synchronized void qLLw0g(boolean z10) {
        this.q1ORKN = z10 | this.q1ORKN;
        this.uTIfLNK0 = true;
        notifyAll();
    }

    public ANdw3bYe rJCQt16(int i10) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.qLLw0g);
        this.ivfTYNl = i10;
        return this;
    }

    public int rjljd6i() {
        return this.ivfTYNl;
    }

    public ANdw3bYe uTIfLNK0(boolean z10) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.qLLw0g);
        this.zPJpxWz = z10;
        return this;
    }

    public ANdw3bYe uYRSwDm(Looper looper) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.qLLw0g);
        this.dUI84 = looper;
        return this;
    }

    public ANdw3bYe yxejkub(Object obj) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.qLLw0g);
        this.osx7Pl0E = obj;
        return this;
    }

    public int zDWsfFRp() {
        return this.oZ7qYn;
    }

    public synchronized boolean zPJpxWz() {
        return this.uYRSwDm;
    }
}
