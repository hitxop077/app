package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Sk4GIh implements Runnable {
    public final UjGBKKw njNibPNp;
    public final SFMiYa vo5p9AUA;

    public Sk4GIh(UjGBKKw ujGBKKw, SFMiYa sFMiYa) {
        this.njNibPNp = ujGBKKw;
        this.vo5p9AUA = sFMiYa;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.vo5p9AUA.fk0tr(this.njNibPNp, Unit.INSTANCE);
    }
}
