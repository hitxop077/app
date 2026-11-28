package com.paytmbank.ppssdk;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class r extends AndroidViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        new WeakReference(getApplication().getApplicationContext());
    }
}
