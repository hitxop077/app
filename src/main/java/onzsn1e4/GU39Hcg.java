package onzsn1e4;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.JQAVH;
import androidx.window.reflection.Consumer2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements wodoxfe.MY3jR, Consumer2 {
    public final ReentrantLock aXYSYCVY;
    public JQAVH eLbhX59K;
    public final Context eszJ2B0a;
    public final Set zDWsfFRp;

    public GU39Hcg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new ReentrantLock();
        this.zDWsfFRp = new LinkedHashSet();
    }

    public final void aXYSYCVY(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ReentrantLock reentrantLock = this.aXYSYCVY;
        reentrantLock.lock();
        try {
            JQAVH jqavh = this.eLbhX59K;
            if (jqavh != null) {
                listener.accept(jqavh);
            }
            this.zDWsfFRp.add(listener);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp.isEmpty();
    }

    @Override // wodoxfe.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public void accept(WindowLayoutInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ReentrantLock reentrantLock = this.aXYSYCVY;
        reentrantLock.lock();
        try {
            JQAVH jqavhAXYSYCVY = W7Cnq5.eszJ2B0a.aXYSYCVY(this.eszJ2B0a, value);
            this.eLbhX59K = jqavhAXYSYCVY;
            Iterator it2 = this.zDWsfFRp.iterator();
            while (it2.hasNext()) {
                ((wodoxfe.MY3jR) it2.next()).accept(jqavhAXYSYCVY);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void zDWsfFRp(wodoxfe.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ReentrantLock reentrantLock = this.aXYSYCVY;
        reentrantLock.lock();
        try {
            this.zDWsfFRp.remove(listener);
        } finally {
            reentrantLock.unlock();
        }
    }
}
