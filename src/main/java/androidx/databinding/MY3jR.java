package androidx.databinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements HicDZW {
    private transient U080F mCallbacks;

    @Override // androidx.databinding.HicDZW
    public void addOnPropertyChangedCallback(HicDZW.MY3jR mY3jR) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    this.mCallbacks = new U080F();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mCallbacks.eszJ2B0a(mY3jR);
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                U080F u080f = this.mCallbacks;
                if (u080f == null) {
                    return;
                }
                u080f.zDWsfFRp(this, 0, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void notifyPropertyChanged(int i10) {
        synchronized (this) {
            try {
                U080F u080f = this.mCallbacks;
                if (u080f == null) {
                    return;
                }
                u080f.zDWsfFRp(this, i10, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.HicDZW
    public void removeOnPropertyChangedCallback(HicDZW.MY3jR mY3jR) {
        synchronized (this) {
            try {
                U080F u080f = this.mCallbacks;
                if (u080f == null) {
                    return;
                }
                u080f.zPJpxWz(mY3jR);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
