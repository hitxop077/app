package dagger.hilt.android.internal.managers;

import android.os.Bundle;
import androidx.lifecycle.FsJiNjAN;
import androidx.lifecycle.ZTkvew3;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.internal.Preconditions;
import giothpj5.LNd998w;
import giothpj5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SavedStateHandleHolder {
    private MY3jR extras;
    private FsJiNjAN handle;
    private final boolean nonComponentActivity;

    public SavedStateHandleHolder(MY3jR mY3jR) {
        this.nonComponentActivity = mY3jR == null;
        this.extras = mY3jR;
    }

    public void clear() {
        this.extras = null;
    }

    public FsJiNjAN getSavedStateHandle() {
        ThreadUtil.ensureMainThread();
        Preconditions.checkState(!this.nonComponentActivity, "Activity that does not extend ComponentActivity cannot use SavedStateHandle", new Object[0]);
        FsJiNjAN fsJiNjAN = this.handle;
        if (fsJiNjAN != null) {
            return fsJiNjAN;
        }
        Preconditions.checkNotNull(this.extras, "The first access to SavedStateHandle should happen between super.onCreate() and super.onDestroy()");
        LNd998w lNd998w = new LNd998w(this.extras);
        lNd998w.eLbhX59K(ZTkvew3.eLbhX59K, Bundle.EMPTY);
        this.extras = lNd998w;
        FsJiNjAN fsJiNjANEszJ2B0a = ZTkvew3.eszJ2B0a(lNd998w);
        this.handle = fsJiNjANEszJ2B0a;
        this.extras = null;
        return fsJiNjANEszJ2B0a;
    }

    public boolean isInvalid() {
        return this.handle == null && this.extras == null;
    }

    public void setExtras(MY3jR mY3jR) {
        if (this.handle != null) {
            return;
        }
        this.extras = mY3jR;
    }
}
