package com.google.android.gms.internal.time;

import android.content.Context;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F extends com.google.android.gms.common.api.LNd998w implements RkdvoZ {
    public final Object q1ORKN;
    public final UjGBKKw qLLw0g;
    public Task uTIfLNK0;

    public U080F(Context context) {
        super(context, HicDZW.mTWLV, com.google.android.gms.common.api.MY3jR.LNd998w.yxejkub, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
        this.q1ORKN = new Object();
        this.qLLw0g = UjGBKKw.eLbhX59K();
    }

    @Override // com.google.android.gms.internal.time.RkdvoZ
    public final Task eszJ2B0a() {
        Task task;
        synchronized (this.q1ORKN) {
            try {
                if (this.uTIfLNK0 == null) {
                    this.uTIfLNK0 = this.qLLw0g.aXYSYCVY(c1pvtY()).q1ORKN(OQ2mkx.eszJ2B0a(), new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.SFMiYa
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            return task2.jAM6dcNA() ? a4dh7ol.Lx1jI.osx7Pl0E(new VVpVRy((I1KGSb0S) task2.uYRSwDm())) : B7egvu.eszJ2B0a(task2);
                        }
                    });
                }
                task = this.uTIfLNK0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return task;
    }
}
