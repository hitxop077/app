package com.paytmbank.bankmt;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class m0 extends AndroidViewModel {
    public MY3jR njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.njNibPNp = new MY3jR();
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        this.njNibPNp.eszJ2B0a();
        super.onCleared();
    }
}
