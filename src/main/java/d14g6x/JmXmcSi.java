package d14g6x;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi implements Jg4Z0Io9, ujcld.MY3jR.XbU7b {
    public static final wodoxfe.XbU7b xINpNt2d = ujcld.MY3jR.zDWsfFRp(20, new MY3jR());
    public boolean gmzPK;
    public final ujcld.RFQ3AA8 njNibPNp = ujcld.RFQ3AA8.eszJ2B0a();
    public Jg4Z0Io9 vo5p9AUA;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ujcld.MY3jR.LNd998w {
        @Override // ujcld.MY3jR.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public JmXmcSi create() {
            return new JmXmcSi();
        }
    }

    private void dUI84() {
        this.vo5p9AUA = null;
        xINpNt2d.eszJ2B0a(this);
    }

    public static JmXmcSi ivfTYNl(Jg4Z0Io9 jg4Z0Io9) {
        JmXmcSi jmXmcSi = (JmXmcSi) wjvz9nzo.Lx1jI.zDWsfFRp((JmXmcSi) xINpNt2d.acquire());
        jmXmcSi.zDWsfFRp(jg4Z0Io9);
        return jmXmcSi;
    }

    @Override // d14g6x.Jg4Z0Io9
    public int aXYSYCVY() {
        return this.vo5p9AUA.aXYSYCVY();
    }

    @Override // d14g6x.Jg4Z0Io9
    public Class eLbhX59K() {
        return this.vo5p9AUA.eLbhX59K();
    }

    @Override // d14g6x.Jg4Z0Io9
    public synchronized void eszJ2B0a() {
        this.njNibPNp.eLbhX59K();
        this.zYD7SXW6 = true;
        if (!this.gmzPK) {
            this.vo5p9AUA.eszJ2B0a();
            dUI84();
        }
    }

    @Override // d14g6x.Jg4Z0Io9
    public Object get() {
        return this.vo5p9AUA.get();
    }

    public synchronized void oZ7qYn() {
        this.njNibPNp.eLbhX59K();
        if (!this.gmzPK) {
            throw new IllegalStateException("Already unlocked");
        }
        this.gmzPK = false;
        if (this.zYD7SXW6) {
            eszJ2B0a();
        }
    }

    @Override // ujcld.MY3jR.XbU7b
    public ujcld.RFQ3AA8 osx7Pl0E() {
        return this.njNibPNp;
    }

    public final void zDWsfFRp(Jg4Z0Io9 jg4Z0Io9) {
        this.zYD7SXW6 = false;
        this.gmzPK = true;
        this.vo5p9AUA = jg4Z0Io9;
    }
}
