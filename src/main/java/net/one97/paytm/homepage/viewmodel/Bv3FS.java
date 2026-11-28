package net.one97.paytm.homepage.viewmodel;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS extends KpPYc30.LNd998w {
    public final Application aXYSYCVY;
    public final net.one97.paytm.homepage.repository.LNd998w eLbhX59K;
    public final int zDWsfFRp;

    public Bv3FS(Application application, net.one97.paytm.homepage.repository.LNd998w repository, int i10) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.aXYSYCVY = application;
        this.eLbhX59K = repository;
        this.zDWsfFRp = i10;
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(SFHomeVM.class)) {
            return new SFHomeVM(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
