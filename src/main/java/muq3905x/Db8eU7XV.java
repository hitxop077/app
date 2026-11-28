package muq3905x;

import android.os.Bundle;
import com.google.common.collect.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Db8eU7XV implements com.google.android.exoplayer2.NUIvmoc {
    public int gmzPK;
    public final int njNibPNp;
    public final UhFXwfhx vo5p9AUA;
    public static final Db8eU7XV zYD7SXW6 = new Db8eU7XV(new DrXCNOo9[0]);
    public static final com.google.android.exoplayer2.NUIvmoc.MY3jR xINpNt2d = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: muq3905x.B7egvu
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
            return Db8eU7XV.eszJ2B0a(bundle);
        }
    };

    public Db8eU7XV(DrXCNOo9... drXCNOo9Arr) {
        this.vo5p9AUA = UhFXwfhx.copyOf(drXCNOo9Arr);
        this.njNibPNp = drXCNOo9Arr.length;
        ivfTYNl();
    }

    public static /* synthetic */ Db8eU7XV eszJ2B0a(Bundle bundle) {
        return new Db8eU7XV((DrXCNOo9[]) t3jmd7k.RFQ3AA8.eLbhX59K(DrXCNOo9.xINpNt2d, bundle.getParcelableArrayList(zDWsfFRp(0)), UhFXwfhx.of()).toArray(new DrXCNOo9[0]));
    }

    private void ivfTYNl() {
        int i10 = 0;
        while (i10 < this.vo5p9AUA.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.vo5p9AUA.size(); i12++) {
                if (((DrXCNOo9) this.vo5p9AUA.get(i10)).equals(this.vo5p9AUA.get(i12))) {
                    t3jmd7k.O5Z56VT6.zDWsfFRp("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    private static String zDWsfFRp(int i10) {
        return Integer.toString(i10, 36);
    }

    public DrXCNOo9 aXYSYCVY(int i10) {
        return (DrXCNOo9) this.vo5p9AUA.get(i10);
    }

    public int eLbhX59K(DrXCNOo9 drXCNOo9) {
        int iIndexOf = this.vo5p9AUA.indexOf(drXCNOo9);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Db8eU7XV.class == obj.getClass()) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) obj;
            if (this.njNibPNp == db8eU7XV.njNibPNp && this.vo5p9AUA.equals(db8eU7XV.vo5p9AUA)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.gmzPK == 0) {
            this.gmzPK = this.vo5p9AUA.hashCode();
        }
        return this.gmzPK;
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(zDWsfFRp(0), t3jmd7k.RFQ3AA8.dUI84(this.vo5p9AUA));
        return bundle;
    }
}
