package v1rhqhyl;

import android.content.Context;
import androidx.work.H8UuVVi;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public final Context aXYSYCVY;
    public final Object eLbhX59K;
    public final k5en3m.AAnYcst eszJ2B0a;
    public Object ivfTYNl;
    public final LinkedHashSet zDWsfFRp;

    public W7Cnq5(Context context, k5en3m.AAnYcst taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.eszJ2B0a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.aXYSYCVY = applicationContext;
        this.eLbhX59K = new Object();
        this.zDWsfFRp = new LinkedHashSet();
    }

    public static final void aXYSYCVY(List list, W7Cnq5 w7Cnq5) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((androidx.work.impl.constraints.MY3jR) it2.next()).eszJ2B0a(w7Cnq5.ivfTYNl);
        }
    }

    public final void dUI84(Object obj) {
        synchronized (this.eLbhX59K) {
            Object obj2 = this.ivfTYNl;
            if (obj2 == null || !Intrinsics.areEqual(obj2, obj)) {
                this.ivfTYNl = obj;
                final List list = CollectionsKt.toList(this.zDWsfFRp);
                this.eszJ2B0a.eLbhX59K().execute(new Runnable() { // from class: v1rhqhyl.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.aXYSYCVY(list, this);
                    }
                });
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void eLbhX59K(androidx.work.impl.constraints.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.eLbhX59K) {
            try {
                if (this.zDWsfFRp.add(listener)) {
                    if (this.zDWsfFRp.size() == 1) {
                        this.ivfTYNl = ivfTYNl();
                        H8UuVVi.ivfTYNl().eszJ2B0a(GU39Hcg.eszJ2B0a, getClass().getSimpleName() + ": initial state = " + this.ivfTYNl);
                        oZ7qYn();
                    }
                    listener.eszJ2B0a(this.ivfTYNl);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Object ivfTYNl();

    public abstract void oZ7qYn();

    public final void osx7Pl0E(androidx.work.impl.constraints.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.eLbhX59K) {
            try {
                if (this.zDWsfFRp.remove(listener) && this.zDWsfFRp.isEmpty()) {
                    rjljd6i();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void rjljd6i();

    public final Context zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
