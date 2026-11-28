package net.one97.paytm;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XDcqeica {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Mck3C6.LNd998w {
        public final /* synthetic */ View eszJ2B0a;

        public MY3jR(View view) {
            this.eszJ2B0a = view;
        }

        @Override // net.one97.paytm.Mck3C6.LNd998w
        public void eszJ2B0a(Mck3C6 mck3C6) {
            this.eszJ2B0a.setTag(null);
        }
    }

    public static Mck3C6 aXYSYCVY(AppCompatActivity appCompatActivity, Nm.MY3jR mY3jR, View view, int i10) {
        return new Mck3C6.RFQ3AA8(appCompatActivity).aXYSYCVY(view).zDWsfFRp(mY3jR).eLbhX59K(i10).eszJ2B0a();
    }

    public static void eLbhX59K(AppCompatActivity appCompatActivity, View view, int i10, CharSequence charSequence, int i11, long j10, boolean z10) {
        if (view.getTag() != null) {
            ((Mck3C6) view.getTag()).aXYSYCVY();
            view.setTag(null);
            return;
        }
        Mck3C6 mck3C6AXYSYCVY = aXYSYCVY(appCompatActivity, eszJ2B0a(appCompatActivity, charSequence, i11, z10), view, i10);
        if (j10 > 0) {
            mck3C6AXYSYCVY.ivfTYNl(j10);
        } else {
            mck3C6AXYSYCVY.zDWsfFRp();
        }
        view.setTag(mck3C6AXYSYCVY);
        mck3C6AXYSYCVY.eLbhX59K(new MY3jR(view));
    }

    public static Nm.MY3jR eszJ2B0a(AppCompatActivity appCompatActivity, CharSequence charSequence, int i10, boolean z10) {
        LinearLayout linearLayout = (LinearLayout) appCompatActivity.getLayoutInflater().inflate(R.layout.web_view_tooltip, (ViewGroup) null);
        Resources resources = appCompatActivity.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dimen_20dp);
        return new Nm.MY3jR.C0128MY3jR().oZ7qYn(charSequence).eLbhX59K(linearLayout).ivfTYNl(100).osx7Pl0E(true).rjljd6i(-1).zPJpxWz(resources.getDimensionPixelSize(R.dimen.cart_12sp)).aXYSYCVY(i10).dUI84(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize).zDWsfFRp(resources.getDimensionPixelSize(2131168470)).eszJ2B0a();
    }
}
