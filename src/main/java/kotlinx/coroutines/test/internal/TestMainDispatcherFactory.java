package kotlinx.coroutines.test.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.test.internal.TestMainDispatcherFactory;
import p257ib.AXWzg4r;
import p257ib.H8UuVVi;
import p257ib.Jg4Z0Io9;
import p410nb.RFQ3AA8;
import p410nb.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/test/internal/TestMainDispatcherFactory;", "Lib/AXWzg4r;", "<init>", "()V", "", "allFactories", "Lkotlinx/coroutines/MNBnd;", "eLbhX59K", "(Ljava/util/List;)Lkotlinx/coroutines/MNBnd;", "", "eszJ2B0a", "()I", "loadPriority", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TestMainDispatcherFactory implements AXWzg4r {
    public static final UjGBKKw osx7Pl0E(AXWzg4r aXWzg4r, List list, TestMainDispatcherFactory testMainDispatcherFactory) {
        Object objM429constructorimpl;
        try {
            MNBnd mNBndIvfTYNl = Jg4Z0Io9.ivfTYNl(aXWzg4r, list);
            if (!Jg4Z0Io9.eLbhX59K(mNBndIvfTYNl)) {
                return mNBndIvfTYNl;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                mNBndIvfTYNl.jAM6dcNA(mNBndIvfTYNl, new Runnable() { // from class: nb.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        TestMainDispatcherFactory.dUI84();
                    }
                });
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            XbU7b.aXYSYCVY(Result.m432exceptionOrNullimpl(objM429constructorimpl));
            throw new KotlinNothingValueException();
        } catch (Throwable th3) {
            XbU7b.aXYSYCVY(th3);
            throw new KotlinNothingValueException();
        }
    }

    @Override // p257ib.AXWzg4r
    public String aXYSYCVY() {
        return AXWzg4r.MY3jR.eszJ2B0a(this);
    }

    @Override // p257ib.AXWzg4r
    public MNBnd eLbhX59K(List allFactories) {
        Object obj;
        final ArrayList arrayList = new ArrayList();
        for (Object obj2 : allFactories) {
            if (((AXWzg4r) obj2) != this) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                int iEszJ2B0a = ((AXWzg4r) next).eszJ2B0a();
                do {
                    Object next2 = it2.next();
                    int iEszJ2B0a2 = ((AXWzg4r) next2).eszJ2B0a();
                    if (iEszJ2B0a < iEszJ2B0a2) {
                        next = next2;
                        iEszJ2B0a = iEszJ2B0a2;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        final AXWzg4r aXWzg4r = (AXWzg4r) obj;
        if (aXWzg4r == null) {
            aXWzg4r = H8UuVVi.eszJ2B0a;
        }
        return new RFQ3AA8(new Function0() { // from class: nb.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TestMainDispatcherFactory.osx7Pl0E(aXWzg4r, arrayList, this);
            }
        });
    }

    @Override // p257ib.AXWzg4r
    public int eszJ2B0a() {
        return IntCompanionObject.MAX_VALUE;
    }

    public static final void dUI84() {
    }
}
