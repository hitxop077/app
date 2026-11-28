package xpdab8y;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import t3jmd7k.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface AfGFIA {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final List eLbhX59K;
        public final int eszJ2B0a;
        public final byte[] zDWsfFRp;

        public AAnYcst(int i10, String str, List list, byte[] bArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.zDWsfFRp = bArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public String ivfTYNl;
        public int zDWsfFRp;

        public LNd998w(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        public String aXYSYCVY() {
            zDWsfFRp();
            return this.ivfTYNl;
        }

        public int eLbhX59K() {
            zDWsfFRp();
            return this.zDWsfFRp;
        }

        public void eszJ2B0a() {
            int i10 = this.zDWsfFRp;
            int i11 = i10 == Integer.MIN_VALUE ? this.aXYSYCVY : i10 + this.eLbhX59K;
            this.zDWsfFRp = i11;
            String str = this.eszJ2B0a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 11);
            sb2.append(str);
            sb2.append(i11);
            this.ivfTYNl = sb2.toString();
        }

        public final void zDWsfFRp() {
            if (this.zDWsfFRp == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public LNd998w(int i10, int i11, int i12) {
            String string;
            if (i10 != Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(12);
                sb2.append(i10);
                sb2.append("/");
                string = sb2.toString();
            } else {
                string = "";
            }
            this.eszJ2B0a = string;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = Integer.MIN_VALUE;
            this.ivfTYNl = "";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final byte[] eLbhX59K;
        public final String eszJ2B0a;

        public MY3jR(String str, int i10, byte[] bArr) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = bArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        SparseArray aXYSYCVY();

        AfGFIA eszJ2B0a(int i10, AAnYcst aAnYcst);
    }

    void aXYSYCVY(QChIE25g qChIE25g, l1vhbl.JQAVH jqavh, LNd998w lNd998w);

    void eLbhX59K();

    void eszJ2B0a(t3jmd7k.ZKBAd zKBAd, int i10);
}
