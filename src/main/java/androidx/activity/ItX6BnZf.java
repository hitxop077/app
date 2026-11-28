package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf {
    public final Function0 aXYSYCVY;
    public final List dUI84;
    public final Object eLbhX59K;
    public final Executor eszJ2B0a;
    public boolean ivfTYNl;
    public final Runnable oZ7qYn;
    public boolean osx7Pl0E;
    public int zDWsfFRp;

    public ItX6BnZf(Executor executor, Function0 reportFullyDrawn) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.eszJ2B0a = executor;
        this.aXYSYCVY = reportFullyDrawn;
        this.eLbhX59K = new Object();
        this.dUI84 = new ArrayList();
        this.oZ7qYn = new Runnable() { // from class: androidx.activity.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                ItX6BnZf.zDWsfFRp(this.njNibPNp);
            }
        };
    }

    public static final void zDWsfFRp(ItX6BnZf itX6BnZf) {
        synchronized (itX6BnZf.eLbhX59K) {
            try {
                itX6BnZf.ivfTYNl = false;
                if (itX6BnZf.zDWsfFRp == 0 && !itX6BnZf.osx7Pl0E) {
                    itX6BnZf.aXYSYCVY.invoke();
                    itX6BnZf.aXYSYCVY();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void aXYSYCVY() {
        synchronized (this.eLbhX59K) {
            try {
                this.osx7Pl0E = true;
                Iterator it2 = this.dUI84.iterator();
                while (it2.hasNext()) {
                    ((Function0) it2.next()).invoke();
                }
                this.dUI84.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean eLbhX59K() {
        boolean z10;
        synchronized (this.eLbhX59K) {
            z10 = this.osx7Pl0E;
        }
        return z10;
    }
}
