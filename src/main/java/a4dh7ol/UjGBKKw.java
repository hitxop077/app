package a4dh7ol;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw extends jcwfs78.HicDZW {
    public final List vo5p9AUA;

    public UjGBKKw(jcwfs78.JQAVH jqavh) {
        super(jqavh);
        this.vo5p9AUA = new ArrayList();
        this.njNibPNp.tsE7SX("TaskOnStopCallback", this);
    }

    public static UjGBKKw q1ORKN(Activity activity) {
        UjGBKKw ujGBKKw;
        jcwfs78.JQAVH jqavhELbhX59K = jcwfs78.HicDZW.eLbhX59K(activity);
        synchronized (jqavhELbhX59K) {
            try {
                ujGBKKw = (UjGBKKw) jqavhELbhX59K.oZuW0("TaskOnStopCallback", UjGBKKw.class);
                if (ujGBKKw == null) {
                    ujGBKKw = new UjGBKKw(jqavhELbhX59K);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ujGBKKw;
    }

    @Override // jcwfs78.HicDZW
    public final void qLLw0g() {
        synchronized (this.vo5p9AUA) {
            try {
                Iterator it2 = this.vo5p9AUA.iterator();
                while (it2.hasNext()) {
                    EY5bX eY5bX = (EY5bX) ((WeakReference) it2.next()).get();
                    if (eY5bX != null) {
                        eY5bX.eszJ2B0a();
                    }
                }
                this.vo5p9AUA.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uTIfLNK0(EY5bX eY5bX) {
        synchronized (this.vo5p9AUA) {
            this.vo5p9AUA.add(new WeakReference(eY5bX));
        }
    }
}
