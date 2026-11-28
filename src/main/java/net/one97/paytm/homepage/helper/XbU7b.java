package net.one97.paytm.homepage.helper;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.PriorityQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public final PriorityQueue aXYSYCVY;
    public boolean dUI84;
    public final HashSet eLbhX59K;
    public final PriorityQueue eszJ2B0a;
    public RkdvoZ ivfTYNl;
    public String oZ7qYn;
    public MY3jR osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function0 {
        public AAnYcst(Object obj) {
            super(0, obj, XbU7b.class, "onAnimationComplete", "onAnimationComplete()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1961invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1961invoke() {
            ((XbU7b) this.receiver).zPJpxWz();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface MY3jR {
        void b1ifR025(RkdvoZ rkdvoZ);

        void ldrPnFf5(RkdvoZ rkdvoZ, PriorityQueue priorityQueue);

        void tEbMphw(RkdvoZ rkdvoZ, Function0 function0, PriorityQueue priorityQueue);
    }

    public XbU7b(Comparator comparator) {
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.eszJ2B0a = new PriorityQueue(comparator);
        this.aXYSYCVY = new PriorityQueue(comparator);
        this.eLbhX59K = new HashSet();
        this.dUI84 = true;
        this.oZ7qYn = XbU7b.class.getSimpleName();
    }

    public final synchronized void aXYSYCVY(RkdvoZ task) {
        Object next;
        Nd.MY3jR mY3jREszJ2B0a;
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            Objects.toString(task.eszJ2B0a());
            String TAG = this.oZ7qYn;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            rjljd6i(TAG, "Attempting to add task of type " + task.eszJ2B0a());
            Iterator it2 = this.eLbhX59K.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((RkdvoZ) next).eszJ2B0a(), task.eszJ2B0a()));
            RkdvoZ rkdvoZ = (RkdvoZ) next;
            Objects.toString(task.eszJ2B0a());
            if (rkdvoZ != null) {
                String TAG2 = this.oZ7qYn;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                rjljd6i(TAG2, "Existing task found. Removing it from queue and set.");
                this.eszJ2B0a.remove(rkdvoZ);
                this.eLbhX59K.remove(rkdvoZ);
                if (this.aXYSYCVY.contains(rkdvoZ)) {
                    this.aXYSYCVY.remove(rkdvoZ);
                }
            } else {
                RkdvoZ rkdvoZ2 = this.ivfTYNl;
                if (Intrinsics.areEqual(rkdvoZ2 != null ? rkdvoZ2.eszJ2B0a() : null, task.eszJ2B0a())) {
                    Nd.MY3jR mY3jREszJ2B0a2 = task.eszJ2B0a();
                    RkdvoZ rkdvoZ3 = this.ivfTYNl;
                    mY3jREszJ2B0a = rkdvoZ3 != null ? rkdvoZ3.eszJ2B0a() : null;
                    Objects.toString(mY3jREszJ2B0a2);
                    Objects.toString(mY3jREszJ2B0a);
                    rjljd6i("anupama", "Current animating task is same as the new task. Not adding it again.");
                    return;
                }
            }
            String TAG3 = this.oZ7qYn;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            rjljd6i(TAG3, "Adding task to queue and set.");
            this.eszJ2B0a.add(task);
            this.eLbhX59K.add(task);
            if (task.eszJ2B0a() instanceof Nd.XbU7b) {
                this.aXYSYCVY.add(task);
            }
            if (oZ7qYn(task, this.ivfTYNl)) {
                String TAG4 = this.oZ7qYn;
                Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                RkdvoZ rkdvoZ4 = this.ivfTYNl;
                Nd.MY3jR mY3jREszJ2B0a3 = rkdvoZ4 != null ? rkdvoZ4.eszJ2B0a() : null;
                rjljd6i(TAG4, "New task is more important than current task. Triggering priority task callback. current task is " + mY3jREszJ2B0a3 + " ,and this new task is " + task.eszJ2B0a());
                MY3jR mY3jR = this.osx7Pl0E;
                if (mY3jR != null) {
                    mY3jR.b1ifR025(task);
                }
            }
            if (!this.dUI84 || this.zDWsfFRp) {
                RkdvoZ rkdvoZ5 = this.ivfTYNl;
                if (((rkdvoZ5 != null ? rkdvoZ5.eszJ2B0a() : null) instanceof Nd.XbU7b) && (task.eszJ2B0a() instanceof Nd.XbU7b)) {
                    String TAG5 = this.oZ7qYn;
                    Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                    rjljd6i(TAG5, "current task is collect request and new task is also collect request, so adding it to collectRequestQueue without waiting for animation to complete");
                    MY3jR mY3jR2 = this.osx7Pl0E;
                    if (mY3jR2 != null) {
                        mY3jR2.ldrPnFf5(task, this.aXYSYCVY);
                    }
                } else {
                    String TAG6 = this.oZ7qYn;
                    Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
                    RkdvoZ rkdvoZ6 = this.ivfTYNl;
                    mY3jREszJ2B0a = rkdvoZ6 != null ? rkdvoZ6.eszJ2B0a() : null;
                    rjljd6i(TAG6, "Animation is disabled or currently animating. Not starting animation and currentTask is  " + mY3jREszJ2B0a + " ,and this new task is " + task.eszJ2B0a());
                }
            } else {
                String TAG7 = this.oZ7qYn;
                Intrinsics.checkNotNullExpressionValue(TAG7, "TAG");
                rjljd6i(TAG7, "Animation is enabled and not currently animating. Starting animation.");
                uTIfLNK0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void dUI84(boolean z10) {
        String TAG = this.oZ7qYn;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        rjljd6i(TAG, "isEnabled is " + z10);
        this.dUI84 = z10;
        if (!z10 || this.zDWsfFRp) {
            return;
        }
        uTIfLNK0();
    }

    public final void eLbhX59K() {
        String TAG = this.oZ7qYn;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        rjljd6i(TAG, "TaskQueue and TaskSet cleared");
        this.eszJ2B0a.clear();
        this.eLbhX59K.clear();
        this.aXYSYCVY.clear();
    }

    public final boolean ivfTYNl() {
        return this.dUI84;
    }

    public final boolean oZ7qYn(RkdvoZ rkdvoZ, RkdvoZ rkdvoZ2) {
        return rkdvoZ2 != null && this.eszJ2B0a.comparator().compare(rkdvoZ, rkdvoZ2) < 0;
    }

    public final int osx7Pl0E() {
        return this.eszJ2B0a.size();
    }

    public final void q1ORKN(MY3jR mY3jR) {
        this.osx7Pl0E = mY3jR;
    }

    public final synchronized boolean qLLw0g(RkdvoZ task) {
        Object next;
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            String TAG = this.oZ7qYn;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            rjljd6i(TAG, "Attempting to remove task of type " + task.eszJ2B0a());
            Iterator it2 = this.eLbhX59K.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((RkdvoZ) next).eszJ2B0a(), task.eszJ2B0a()));
            RkdvoZ rkdvoZ = (RkdvoZ) next;
            if (rkdvoZ == null) {
                String TAG2 = this.oZ7qYn;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                rjljd6i(TAG2, "Task not found. Nothing to remove.");
                return false;
            }
            String TAG3 = this.oZ7qYn;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            rjljd6i(TAG3, "Task found. Removing it from queue and set.");
            this.eszJ2B0a.remove(rkdvoZ);
            this.eLbhX59K.remove(rkdvoZ);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void uTIfLNK0() {
        if (this.eszJ2B0a.isEmpty()) {
            return;
        }
        this.zDWsfFRp = true;
        RkdvoZ rkdvoZ = (RkdvoZ) this.eszJ2B0a.poll();
        if (rkdvoZ != null) {
            this.eLbhX59K.remove(rkdvoZ);
        }
        this.ivfTYNl = rkdvoZ;
        String TAG = this.oZ7qYn;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        Nd.MY3jR mY3jREszJ2B0a = rkdvoZ != null ? rkdvoZ.eszJ2B0a() : null;
        Nd.MY3jR mY3jREszJ2B0a2 = rkdvoZ != null ? rkdvoZ.eszJ2B0a() : null;
        Nd.GU39Hcg gU39Hcg = mY3jREszJ2B0a2 instanceof Nd.GU39Hcg ? (Nd.GU39Hcg) mY3jREszJ2B0a2 : null;
        rjljd6i(TAG, "Starting animation for task: " + mY3jREszJ2B0a + " , " + (gU39Hcg != null ? gU39Hcg.getItem() : null));
        MY3jR mY3jR = this.osx7Pl0E;
        if (mY3jR != null) {
            Intrinsics.checkNotNull(rkdvoZ);
            mY3jR.tEbMphw(rkdvoZ, new AAnYcst(this), this.aXYSYCVY);
        }
    }

    public final RkdvoZ zDWsfFRp() {
        return this.ivfTYNl;
    }

    public final void zPJpxWz() {
        String TAG = this.oZ7qYn;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        rjljd6i(TAG, "onAnimationComplete()");
        this.zDWsfFRp = false;
        this.ivfTYNl = null;
        if (this.dUI84) {
            uTIfLNK0();
        }
    }

    public final void rjljd6i(String str, String str2) {
    }
}
