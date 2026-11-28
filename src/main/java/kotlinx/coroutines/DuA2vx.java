package kotlinx.coroutines;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class DuA2vx {
    public static final DuA2vx eszJ2B0a = new DuA2vx();
    public static final ThreadLocal aXYSYCVY = p257ib.YcaGN.eszJ2B0a(new p257ib.EY5bX("ThreadLocalEventLoop"));

    public final PNhZ1c aXYSYCVY() {
        ThreadLocal threadLocal = aXYSYCVY;
        PNhZ1c pNhZ1c = (PNhZ1c) threadLocal.get();
        if (pNhZ1c != null) {
            return pNhZ1c;
        }
        PNhZ1c pNhZ1cEszJ2B0a = CPitRVD.eszJ2B0a();
        threadLocal.set(pNhZ1cEszJ2B0a);
        return pNhZ1cEszJ2B0a;
    }

    public final void eLbhX59K() {
        aXYSYCVY.set(null);
    }

    public final PNhZ1c eszJ2B0a() {
        return (PNhZ1c) aXYSYCVY.get();
    }

    public final void zDWsfFRp(PNhZ1c pNhZ1c) {
        aXYSYCVY.set(pNhZ1c);
    }
}
