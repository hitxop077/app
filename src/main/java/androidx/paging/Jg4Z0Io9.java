package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 {
    public final Function0 aXYSYCVY;
    public final ReentrantLock eLbhX59K;
    public final Function1 eszJ2B0a;
    public boolean ivfTYNl;
    public final List zDWsfFRp;

    public Jg4Z0Io9(Function1 callbackInvoker, Function0 function0) {
        Intrinsics.checkNotNullParameter(callbackInvoker, "callbackInvoker");
        this.eszJ2B0a = callbackInvoker;
        this.aXYSYCVY = function0;
        this.eLbhX59K = new ReentrantLock();
        this.zDWsfFRp = new ArrayList();
    }

    public final boolean aXYSYCVY() {
        if (this.ivfTYNl) {
            return false;
        }
        ReentrantLock reentrantLock = this.eLbhX59K;
        reentrantLock.lock();
        try {
            if (this.ivfTYNl) {
                reentrantLock.unlock();
                return false;
            }
            this.ivfTYNl = true;
            List list = CollectionsKt.toList(this.zDWsfFRp);
            this.zDWsfFRp.clear();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            if (list != null) {
                Function1 function1 = this.eszJ2B0a;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    function1.invoke(it2.next());
                }
            }
            return true;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void eLbhX59K(Object obj) {
        Function0 function0 = this.aXYSYCVY;
        boolean z10 = true;
        if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
            aXYSYCVY();
        }
        if (this.ivfTYNl) {
            this.eszJ2B0a.invoke(obj);
            return;
        }
        ReentrantLock reentrantLock = this.eLbhX59K;
        reentrantLock.lock();
        try {
            if (this.ivfTYNl) {
                Unit unit = Unit.INSTANCE;
            } else {
                this.zDWsfFRp.add(obj);
                z10 = false;
            }
            reentrantLock.unlock();
            if (z10) {
                this.eszJ2B0a.invoke(obj);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final void zDWsfFRp(Object obj) {
        ReentrantLock reentrantLock = this.eLbhX59K;
        reentrantLock.lock();
        try {
            this.zDWsfFRp.remove(obj);
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ Jg4Z0Io9(Function1 function1, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i10 & 2) != 0 ? null : function0);
    }
}
