package kotlinx.coroutines;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class EfnyevO {
    public static final p257ib.EY5bX eszJ2B0a = new p257ib.EY5bX("COMPLETING_ALREADY");
    public static final p257ib.EY5bX aXYSYCVY = new p257ib.EY5bX("COMPLETING_WAITING_CHILDREN");
    public static final p257ib.EY5bX eLbhX59K = new p257ib.EY5bX("COMPLETING_RETRY");
    public static final p257ib.EY5bX zDWsfFRp = new p257ib.EY5bX("TOO_LATE_TO_CANCEL");
    public static final p257ib.EY5bX ivfTYNl = new p257ib.EY5bX("SEALED");
    public static final FtRxP0tp osx7Pl0E = new FtRxP0tp(false);
    public static final FtRxP0tp dUI84 = new FtRxP0tp(true);

    public static final Object dUI84(Object obj) {
        return obj instanceof HUwff ? new LzHtV((HUwff) obj) : obj;
    }

    public static final Object oZ7qYn(Object obj) {
        HUwff hUwff;
        LzHtV lzHtV = obj instanceof LzHtV ? (LzHtV) obj : null;
        return (lzHtV == null || (hUwff = lzHtV.eszJ2B0a) == null) ? obj : hUwff;
    }
}
