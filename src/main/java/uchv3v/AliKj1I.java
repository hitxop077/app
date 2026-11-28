package uchv3v;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AliKj1I extends RkdvoZ {
    public static final WeakReference gmzPK = new WeakReference(null);
    public WeakReference vo5p9AUA;

    public AliKj1I(byte[] bArr) {
        super(bArr);
        this.vo5p9AUA = gmzPK;
    }

    @Override // uchv3v.RkdvoZ
    public final byte[] jcL6PiUV() {
        byte[] bArrMnnFu;
        synchronized (this) {
            try {
                bArrMnnFu = (byte[]) this.vo5p9AUA.get();
                if (bArrMnnFu == null) {
                    bArrMnnFu = mnnFu();
                    this.vo5p9AUA = new WeakReference(bArrMnnFu);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrMnnFu;
    }

    public abstract byte[] mnnFu();
}
