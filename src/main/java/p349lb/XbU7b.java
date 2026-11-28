package p349lb;

import androidx.concurrent.futures.AAnYcst;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.FsJiNjAN;
import kotlinx.coroutines.NUIvmoc;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.SvaBAkIt;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.selects.Lx1jI;
import p257ib.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b extends JQAVH implements p349lb.MY3jR {
    public static final /* synthetic */ AtomicReferenceFieldUpdater dNE3s = AtomicReferenceFieldUpdater.newUpdater(XbU7b.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;
    public final Function3 pz7TsV;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements SFMiYa, SvaBAkIt {
        public final VI3TfJlk njNibPNp;
        public final Object vo5p9AUA;

        public MY3jR(VI3TfJlk vI3TfJlk, Object obj) {
            this.njNibPNp = vI3TfJlk;
            this.vo5p9AUA = obj;
        }

        public static final Unit dUI84(XbU7b xbU7b, MY3jR mY3jR, Throwable th2) {
            xbU7b.dUI84(mY3jR.vo5p9AUA);
            return Unit.INSTANCE;
        }

        public static final Unit zPJpxWz(XbU7b xbU7b, MY3jR mY3jR, Throwable th2, Unit unit, CoroutineContext coroutineContext) {
            XbU7b.mK94T().set(xbU7b, mY3jR.vo5p9AUA);
            xbU7b.dUI84(mY3jR.vo5p9AUA);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.SFMiYa
        public void eImdmIyv(Object obj) {
            this.njNibPNp.eImdmIyv(obj);
        }

        @Override // kotlinx.coroutines.SFMiYa
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void jAM6dcNA(Unit unit, Function1 function1) {
            this.njNibPNp.jAM6dcNA(unit, function1);
        }

        @Override // kotlinx.coroutines.SFMiYa
        public Object gA0EO(Throwable th2) {
            return this.njNibPNp.gA0EO(th2);
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return this.njNibPNp.get$context();
        }

        @Override // kotlinx.coroutines.SFMiYa
        public boolean isActive() {
            return this.njNibPNp.isActive();
        }

        @Override // kotlinx.coroutines.SvaBAkIt
        public void ivfTYNl(ItX6BnZf itX6BnZf, int i10) {
            this.njNibPNp.ivfTYNl(itX6BnZf, i10);
        }

        @Override // kotlinx.coroutines.SFMiYa
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public void fk0tr(UjGBKKw ujGBKKw, Unit unit) {
            this.njNibPNp.fk0tr(ujGBKKw, unit);
        }

        @Override // kotlinx.coroutines.SFMiYa
        public boolean osx7Pl0E(Throwable th2) {
            return this.njNibPNp.osx7Pl0E(th2);
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            this.njNibPNp.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.SFMiYa
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public Object egsKh(Unit unit, Object obj, Function3 function3) {
            final XbU7b xbU7b = XbU7b.this;
            Object objEgsKh = this.njNibPNp.egsKh(unit, obj, new Function3() { // from class: lb.LNd998w
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return XbU7b.MY3jR.zPJpxWz(xbU7b, this, (Throwable) obj2, (Unit) obj3, (CoroutineContext) obj4);
                }
            });
            if (objEgsKh != null) {
                XbU7b.mK94T().set(XbU7b.this, this.vo5p9AUA);
            }
            return objEgsKh;
        }

        @Override // kotlinx.coroutines.SFMiYa
        public void wtGiK9b(Function1 function1) {
            this.njNibPNp.wtGiK9b(function1);
        }

        @Override // kotlinx.coroutines.SFMiYa
        public boolean yxejkub() {
            return this.njNibPNp.yxejkub();
        }

        @Override // kotlinx.coroutines.SFMiYa
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void oyaOvpOs(Unit unit, Function3 function3) {
            XbU7b.mK94T().set(XbU7b.this, this.vo5p9AUA);
            VI3TfJlk vI3TfJlk = this.njNibPNp;
            final XbU7b xbU7b = XbU7b.this;
            vI3TfJlk.jAM6dcNA(unit, new Function1() { // from class: lb.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return XbU7b.MY3jR.dUI84(xbU7b, this, (Throwable) obj);
                }
            });
        }
    }

    public XbU7b(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : W7Cnq5.eszJ2B0a;
        this.pz7TsV = new Function3() { // from class: lb.AAnYcst
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return XbU7b.jdF33N(this.njNibPNp, (Lx1jI) obj, obj2, obj3);
            }
        };
    }

    public static final Unit gA0EO(XbU7b xbU7b, Object obj, Throwable th2, Object obj2, CoroutineContext coroutineContext) {
        xbU7b.dUI84(obj);
        return Unit.INSTANCE;
    }

    public static final Function3 jdF33N(final XbU7b xbU7b, Lx1jI lx1jI, final Object obj, Object obj2) {
        return new Function3() { // from class: lb.RFQ3AA8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return XbU7b.gA0EO(this.njNibPNp, obj, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater mK94T() {
        return dNE3s;
    }

    public static /* synthetic */ Object nyeBEo(XbU7b xbU7b, Object obj, Continuation continuation) throws Throwable {
        if (xbU7b.eszJ2B0a(obj)) {
            return Unit.INSTANCE;
        }
        Object objWtGiK9b = xbU7b.wtGiK9b(obj, continuation);
        return objWtGiK9b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWtGiK9b : Unit.INSTANCE;
    }

    @Override // p349lb.MY3jR
    public void dUI84(Object obj) {
        while (ivfTYNl()) {
            Object obj2 = dNE3s.get(this);
            if (obj2 != W7Cnq5.eszJ2B0a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (AAnYcst.eszJ2B0a(dNE3s, this, obj2, W7Cnq5.eszJ2B0a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final int eTQUrp(Object obj) {
        while (ivfTYNl()) {
            Object obj2 = dNE3s.get(this);
            if (obj2 != W7Cnq5.eszJ2B0a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    @Override // p349lb.MY3jR
    public boolean eszJ2B0a(Object obj) {
        int iFk0tr = fk0tr(obj);
        if (iFk0tr == 0) {
            return true;
        }
        if (iFk0tr == 1) {
            return false;
        }
        if (iFk0tr != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    public final int fk0tr(Object obj) {
        while (!oyaOvpOs()) {
            if (obj == null) {
                return 1;
            }
            int iETQUrp = eTQUrp(obj);
            if (iETQUrp == 1) {
                return 2;
            }
            if (iETQUrp == 2) {
                return 1;
            }
        }
        dNE3s.set(this, obj);
        return 0;
    }

    @Override // p349lb.MY3jR
    public boolean ivfTYNl() {
        return aXYSYCVY() == 0;
    }

    @Override // p349lb.MY3jR
    public Object osx7Pl0E(Object obj, Continuation continuation) {
        return nyeBEo(this, obj, continuation);
    }

    public String toString() {
        return "Mutex@" + FsJiNjAN.aXYSYCVY(this) + "[isLocked=" + ivfTYNl() + ",owner=" + dNE3s.get(this) + ']';
    }

    public final Object wtGiK9b(Object obj, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlkAXYSYCVY = NUIvmoc.aXYSYCVY(IntrinsicsKt.intercepted(continuation));
        try {
            rjljd6i(new MY3jR(vI3TfJlkAXYSYCVY, obj));
            Object objSMxPLer = vI3TfJlkAXYSYCVY.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
        } catch (Throwable th2) {
            vI3TfJlkAXYSYCVY.fIz14cTt();
            throw th2;
        }
    }
}
