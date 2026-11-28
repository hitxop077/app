package net.one97.paytm.searchv2.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI extends KpPYc30.MY3jR {
    public final Application aXYSYCVY;
    public final Wm.MY3jR eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Application mApplication, Wm.MY3jR mRepo) {
        super(mApplication);
        Intrinsics.checkNotNullParameter(mApplication, "mApplication");
        Intrinsics.checkNotNullParameter(mRepo, "mRepo");
        this.aXYSYCVY = mApplication;
        this.eLbhX59K = mRepo;
    }

    @Override // androidx.lifecycle.KpPYc30.MY3jR, androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) throws Exception {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!AndroidViewModel.class.isAssignableFrom(modelClass)) {
            return super.create(modelClass);
        }
        if (Intrinsics.areEqual(modelClass, SearchFragmentVM.class)) {
            return new SearchFragmentVM(this.aXYSYCVY, this.eLbhX59K);
        }
        throw new Exception("Unable to create Instance of ViewModel " + modelClass.getSimpleName());
    }
}
