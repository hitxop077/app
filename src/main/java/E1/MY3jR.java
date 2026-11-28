package E1;

import C1.SFMiYa;
import android.content.Context;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements LNd998w.MY3jR {
    public static MY3jR osx7Pl0E = new MY3jR(new LNd998w());
    public Date aXYSYCVY;
    public boolean eLbhX59K;
    public H1.XbU7b eszJ2B0a = new H1.XbU7b();
    public boolean ivfTYNl;
    public LNd998w zDWsfFRp;

    public MY3jR(LNd998w lNd998w) {
        this.zDWsfFRp = lNd998w;
    }

    public static MY3jR eszJ2B0a() {
        return osx7Pl0E;
    }

    @Override // E1.LNd998w.MY3jR
    public void a(boolean z10) {
        if (!this.ivfTYNl && z10) {
            ivfTYNl();
        }
        this.ivfTYNl = z10;
    }

    public void aXYSYCVY(Context context) {
        if (this.eLbhX59K) {
            return;
        }
        this.zDWsfFRp.ivfTYNl(context);
        this.zDWsfFRp.zDWsfFRp(this);
        this.zDWsfFRp.q1ORKN();
        this.ivfTYNl = this.zDWsfFRp.zPJpxWz();
        this.eLbhX59K = true;
    }

    public Date eLbhX59K() {
        Date date = this.aXYSYCVY;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void ivfTYNl() {
        Date dateEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        Date date = this.aXYSYCVY;
        if (date == null || dateEszJ2B0a.after(date)) {
            this.aXYSYCVY = dateEszJ2B0a;
            zDWsfFRp();
        }
    }

    public final void zDWsfFRp() {
        if (!this.eLbhX59K || this.aXYSYCVY == null) {
            return;
        }
        Iterator it2 = RFQ3AA8.ivfTYNl().eszJ2B0a().iterator();
        while (it2.hasNext()) {
            ((SFMiYa) it2.next()).n84TFkA9().q1ORKN(eLbhX59K());
        }
    }
}
