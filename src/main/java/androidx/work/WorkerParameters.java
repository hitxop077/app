package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {
    public XbU7b aXYSYCVY;
    public CoroutineContext dUI84;
    public Set eLbhX59K;
    public UUID eszJ2B0a;
    public int ivfTYNl;
    public k5en3m.AAnYcst oZ7qYn;
    public Executor osx7Pl0E;
    public int q1ORKN;
    public VVpVRy qLLw0g;
    public FsJiNjAN rjljd6i;
    public MY3jR zDWsfFRp;
    public AfGFIA zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public List aXYSYCVY;
        public Network eLbhX59K;
        public List eszJ2B0a;

        public MY3jR() {
            List list = Collections.EMPTY_LIST;
            this.eszJ2B0a = list;
            this.aXYSYCVY = list;
        }
    }

    public WorkerParameters(UUID uuid, XbU7b xbU7b, Collection collection, MY3jR mY3jR, int i10, int i11, Executor executor, CoroutineContext coroutineContext, k5en3m.AAnYcst aAnYcst, FsJiNjAN fsJiNjAN, AfGFIA afGFIA, VVpVRy vVpVRy) {
        this.eszJ2B0a = uuid;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = new HashSet(collection);
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = i10;
        this.q1ORKN = i11;
        this.osx7Pl0E = executor;
        this.dUI84 = coroutineContext;
        this.oZ7qYn = aAnYcst;
        this.rjljd6i = fsJiNjAN;
        this.zPJpxWz = afGFIA;
        this.qLLw0g = vVpVRy;
    }

    public VVpVRy aXYSYCVY() {
        return this.qLLw0g;
    }

    public int dUI84() {
        return this.ivfTYNl;
    }

    public UUID eLbhX59K() {
        return this.eszJ2B0a;
    }

    public Executor eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public Network ivfTYNl() {
        return this.zDWsfFRp.eLbhX59K;
    }

    public Set oZ7qYn() {
        return this.eLbhX59K;
    }

    public AfGFIA osx7Pl0E() {
        return this.zPJpxWz;
    }

    public CoroutineContext q1ORKN() {
        return this.dUI84;
    }

    public List qLLw0g() {
        return this.zDWsfFRp.aXYSYCVY;
    }

    public k5en3m.AAnYcst rjljd6i() {
        return this.oZ7qYn;
    }

    public FsJiNjAN uTIfLNK0() {
        return this.rjljd6i;
    }

    public XbU7b zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public List zPJpxWz() {
        return this.zDWsfFRp.eszJ2B0a;
    }
}
