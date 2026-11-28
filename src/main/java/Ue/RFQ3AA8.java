package Ue;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.FsJiNjAN;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sw8h7mi.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 extends androidx.lifecycle.MY3jR {
    public final LNd998w ivfTYNl;
    public final Application osx7Pl0E;

    public /* synthetic */ RFQ3AA8(LNd998w lNd998w, JQAVH jqavh, Application application, Bundle bundle, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, jqavh, application, (i10 & 8) != 0 ? null : bundle);
    }

    @Override // androidx.lifecycle.MY3jR
    public Q5YIo eLbhX59K(String key, Class modelClass, FsJiNjAN handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Q5YIo q5YIoEszJ2B0a = this.ivfTYNl.eszJ2B0a(this.osx7Pl0E, handle);
        Intrinsics.checkNotNull(q5YIoEszJ2B0a, "null cannot be cast to non-null type T of net.one97.paytm.moneytransfer.eas.di.MtViewModelFactory.create");
        return q5YIoEszJ2B0a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(LNd998w viewModelFactory, JQAVH owner, Application application, Bundle bundle) {
        super(owner, bundle);
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(application, "application");
        this.ivfTYNl = viewModelFactory;
        this.osx7Pl0E = application;
    }
}
