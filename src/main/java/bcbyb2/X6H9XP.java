package bcbyb2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class X6H9XP implements Runnable {
    public final /* synthetic */ long njNibPNp;
    public final /* synthetic */ QFe8e vo5p9AUA;

    public X6H9XP(QFe8e qFe8e, long j10) {
        this.njNibPNp = j10;
        this.vo5p9AUA = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.vo5p9AUA.cSo0B(this.njNibPNp);
        this.vo5p9AUA.jAM6dcNA().aNB31q(new AtomicReference());
    }
}
