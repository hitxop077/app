package net.one97.paytm.utils;

import android.content.Context;
import android.os.AsyncTask;
import com.paytm.network.model.IJRPaytmDataModel;
import java.lang.ref.WeakReference;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class GMtmhHQ extends AsyncTask {
    public WeakReference aXYSYCVY;
    public IJRDataModel eLbhX59K;
    public int eszJ2B0a;
    public net.one97.paytm.LV4CzgpJ ivfTYNl;
    public String zDWsfFRp;

    public GMtmhHQ(Context context, net.one97.paytm.LV4CzgpJ lV4CzgpJ, int i10, IJRDataModel iJRDataModel, String str) {
        this.aXYSYCVY = new WeakReference(context.getApplicationContext());
        this.eszJ2B0a = i10;
        this.eLbhX59K = iJRDataModel;
        this.zDWsfFRp = str;
        this.ivfTYNl = lV4CzgpJ;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Void r10) {
        net.one97.paytm.LV4CzgpJ lV4CzgpJ;
        net.one97.paytm.LV4CzgpJ lV4CzgpJ2;
        if (this.aXYSYCVY != null) {
            int i10 = this.eszJ2B0a;
            if (i10 == 111 && (lV4CzgpJ2 = this.ivfTYNl) != null) {
                lV4CzgpJ2.zYD7SXW6((IJRPaytmDataModel) this.eLbhX59K, this.zDWsfFRp);
            } else {
                if (i10 != 112 || (lV4CzgpJ = this.ivfTYNl) == null) {
                    return;
                }
                lV4CzgpJ.cC1u7(this.zDWsfFRp);
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) throws Throwable {
        int i10 = this.eszJ2B0a;
        if (i10 == 111) {
            this.eLbhX59K = Ac.AAnYcst.osx7Pl0E((Context) this.aXYSYCVY.get(), this.zDWsfFRp);
            return null;
        }
        if (i10 != 112) {
            return null;
        }
        Ac.AAnYcst.dUI84((Context) this.aXYSYCVY.get(), this.eLbhX59K, this.zDWsfFRp);
        return null;
    }
}
