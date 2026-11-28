package as0iydu;

import android.graphics.drawable.Drawable;
import wjvz9nzo.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 implements JQAVH {
    private final int height;
    private m4vzy.LNd998w request;
    private final int width;

    public RFQ3AA8() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // as0iydu.JQAVH
    public final m4vzy.LNd998w getRequest() {
        return this.request;
    }

    @Override // as0iydu.JQAVH
    public final void getSize(HicDZW hicDZW) {
        hicDZW.osx7Pl0E(this.width, this.height);
    }

    @Override // as0iydu.JQAVH
    public final void setRequest(m4vzy.LNd998w lNd998w) {
        this.request = lNd998w;
    }

    public RFQ3AA8(int i10, int i11) {
        if (Bv3FS.bsO5Vo(i10, i11)) {
            this.width = i10;
            this.height = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }

    @Override // plbwg9.Bv3FS
    public void onDestroy() {
    }

    @Override // plbwg9.Bv3FS
    public void onStart() {
    }

    @Override // plbwg9.Bv3FS
    public void onStop() {
    }

    @Override // as0iydu.JQAVH
    public void onLoadFailed(Drawable drawable) {
    }

    @Override // as0iydu.JQAVH
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // as0iydu.JQAVH
    public final void removeCallback(HicDZW hicDZW) {
    }
}
