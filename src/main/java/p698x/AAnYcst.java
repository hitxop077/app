package p698x;

import a4dh7ol.HicDZW;
import a4dh7ol.Lx1jI;
import a4dh7ol.RFQ3AA8;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import x5f8mmu.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final Executor eszJ2B0a = new VVpVRy();

    public static Task aXYSYCVY(Task task, Task task2) {
        final a4dh7ol.AAnYcst aAnYcst = new a4dh7ol.AAnYcst();
        final HicDZW hicDZW = new HicDZW(aAnYcst.aXYSYCVY());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8() { // from class: x.MY3jR
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task3) {
                return AAnYcst.eszJ2B0a(hicDZW, atomicBoolean, aAnYcst, task3);
            }
        };
        Executor executor = eszJ2B0a;
        task.q1ORKN(executor, rfq3aa8);
        task2.q1ORKN(executor, rfq3aa8);
        return hicDZW.eszJ2B0a();
    }

    public static /* synthetic */ Task eszJ2B0a(HicDZW hicDZW, AtomicBoolean atomicBoolean, a4dh7ol.AAnYcst aAnYcst, Task task) {
        if (task.jAM6dcNA()) {
            hicDZW.ivfTYNl(task.uYRSwDm());
        } else if (task.uTIfLNK0() != null) {
            hicDZW.zDWsfFRp(task.uTIfLNK0());
        } else if (atomicBoolean.getAndSet(true)) {
            aAnYcst.eszJ2B0a();
        }
        return Lx1jI.osx7Pl0E(null);
    }
}
