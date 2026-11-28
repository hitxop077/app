package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nuw20tz.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst implements LNd998w {
    public final LNd998w vo5p9AUA;
    public final Object njNibPNp = new Object();
    public final Set gmzPK = new HashSet();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void osx7Pl0E(LNd998w lNd998w);
    }

    public AAnYcst(LNd998w lNd998w) {
        this.vo5p9AUA = lNd998w;
    }

    @Override // androidx.camera.core.LNd998w, java.lang.AutoCloseable
    public void close() {
        this.vo5p9AUA.close();
        ivfTYNl();
    }

    public void eszJ2B0a(MY3jR mY3jR) {
        synchronized (this.njNibPNp) {
            this.gmzPK.add(mY3jR);
        }
    }

    @Override // androidx.camera.core.LNd998w
    public int getFormat() {
        return this.vo5p9AUA.getFormat();
    }

    @Override // androidx.camera.core.LNd998w
    public int getHeight() {
        return this.vo5p9AUA.getHeight();
    }

    @Override // androidx.camera.core.LNd998w
    public int getWidth() {
        return this.vo5p9AUA.getWidth();
    }

    public void ivfTYNl() {
        HashSet hashSet;
        synchronized (this.njNibPNp) {
            hashSet = new HashSet(this.gmzPK);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((MY3jR) it2.next()).osx7Pl0E(this);
        }
    }

    @Override // androidx.camera.core.LNd998w
    public void mO2eijT(Rect rect) {
        this.vo5p9AUA.mO2eijT(rect);
    }

    @Override // androidx.camera.core.LNd998w
    public Q5YIo nCkWf() {
        return this.vo5p9AUA.nCkWf();
    }

    @Override // androidx.camera.core.LNd998w
    public LNd998w.MY3jR[] pv6OM() {
        return this.vo5p9AUA.pv6OM();
    }

    @Override // androidx.camera.core.LNd998w
    public Rect rJZoEBN() {
        return this.vo5p9AUA.rJZoEBN();
    }

    @Override // androidx.camera.core.LNd998w
    public Image sgXstV() {
        return this.vo5p9AUA.sgXstV();
    }
}
