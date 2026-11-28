package plbwg9;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements AAnYcst {
    public final Context njNibPNp;
    public final AAnYcst.MY3jR vo5p9AUA;

    public LNd998w(Context context, AAnYcst.MY3jR mY3jR) {
        this.njNibPNp = context.getApplicationContext();
        this.vo5p9AUA = mY3jR;
    }

    public final void aXYSYCVY() {
        NUIvmoc.eszJ2B0a(this.njNibPNp).ivfTYNl(this.vo5p9AUA);
    }

    public final void eszJ2B0a() {
        NUIvmoc.eszJ2B0a(this.njNibPNp).zDWsfFRp(this.vo5p9AUA);
    }

    @Override // plbwg9.Bv3FS
    public void onStart() {
        eszJ2B0a();
    }

    @Override // plbwg9.Bv3FS
    public void onStop() {
        aXYSYCVY();
    }

    @Override // plbwg9.Bv3FS
    public void onDestroy() {
    }
}
