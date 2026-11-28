package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.H8UuVVi;
import androidx.work.impl.constraints.HicDZW;
import java.util.ArrayList;
import java.util.List;
import weea2.JmXmcSi;
import weea2.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst {
    public static final String osx7Pl0E = H8UuVVi.rjljd6i("ConstraintsCmdHandler");
    public final androidx.work.AAnYcst aXYSYCVY;
    public final int eLbhX59K;
    public final Context eszJ2B0a;
    public final HicDZW ivfTYNl;
    public final LNd998w zDWsfFRp;

    public AAnYcst(Context context, androidx.work.AAnYcst aAnYcst, int i10, LNd998w lNd998w) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = i10;
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = new HicDZW(lNd998w.dUI84().wtGiK9b());
    }

    public void eszJ2B0a() {
        List<JmXmcSi> listBsO5Vo = this.zDWsfFRp.dUI84().jdF33N().bsO5Vo().bsO5Vo();
        ConstraintProxy.eszJ2B0a(this.eszJ2B0a, listBsO5Vo);
        ArrayList<JmXmcSi> arrayList = new ArrayList(listBsO5Vo.size());
        long jCurrentTimeMillis = this.aXYSYCVY.currentTimeMillis();
        for (JmXmcSi jmXmcSi : listBsO5Vo) {
            if (jCurrentTimeMillis >= jmXmcSi.eLbhX59K() && (!jmXmcSi.q1ORKN() || this.ivfTYNl.eszJ2B0a(jmXmcSi))) {
                arrayList.add(jmXmcSi);
            }
        }
        for (JmXmcSi jmXmcSi2 : arrayList) {
            String str = jmXmcSi2.eszJ2B0a;
            Intent intentELbhX59K = MY3jR.eLbhX59K(this.eszJ2B0a, RkdvoZ.eszJ2B0a(jmXmcSi2));
            H8UuVVi.ivfTYNl().eszJ2B0a(osx7Pl0E, "Creating a delay_met command for workSpec with id (" + str + ")");
            this.zDWsfFRp.osx7Pl0E().eLbhX59K().execute(new LNd998w.AAnYcst(this.zDWsfFRp, intentELbhX59K, this.eLbhX59K));
        }
    }
}
