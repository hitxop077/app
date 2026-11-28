package com.paytmbank.contactDiscovery;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import kotlin.jvm.internal.Intrinsics;
import p072c8.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class V extends AndroidViewModel {
    public FsJiNjAN njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.njNibPNp = new FsJiNjAN();
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        this.njNibPNp.eszJ2B0a();
        super.onCleared();
    }
}
