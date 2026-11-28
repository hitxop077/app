package net.one97.paytm.flyout.viewmodel;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends KpPYc30.LNd998w {
    public final net.one97.paytm.flyout.repository.MY3jR aXYSYCVY;

    public MY3jR(net.one97.paytm.flyout.repository.MY3jR repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.aXYSYCVY = repository;
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new LeftFlyoutChildViewModel(this.aXYSYCVY);
    }
}
