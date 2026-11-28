package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IJQvNt extends Binder {
    public final MY3jR njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        Task eszJ2B0a(Intent intent);
    }

    public IJQvNt(MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
    }

    public void aXYSYCVY(final FtRxP0tp.MY3jR mY3jR) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Log.isLoggable("FirebaseMessaging", 3);
        this.njNibPNp.eszJ2B0a(mY3jR.eszJ2B0a).eLbhX59K(new x5f8mmu.VVpVRy(), new OnCompleteListener() { // from class: com.google.firebase.messaging.CuakH3s9
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                mY3jR.zDWsfFRp();
            }
        });
    }
}
