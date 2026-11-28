package p220h5;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public String aXYSYCVY;
    public List dUI84;
    public String eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public boolean oZ7qYn;
    public String osx7Pl0E;
    public int q1ORKN;
    public String qLLw0g;
    public String rjljd6i;
    public boolean uTIfLNK0;
    public int uYRSwDm;
    public int yxejkub;
    public boolean zDWsfFRp;
    public String zPJpxWz;

    /* JADX INFO: renamed from: h5.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1392MY3jR {
        public String aXYSYCVY;
        public List dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public String ivfTYNl;
        public boolean oZ7qYn;
        public String osx7Pl0E;
        public int q1ORKN;
        public String qLLw0g;
        public String rjljd6i;
        public boolean uTIfLNK0;
        public long uYRSwDm;
        public int yxejkub;
        public boolean zDWsfFRp;
        public String zPJpxWz;

        public C1392MY3jR bsO5Vo(String str) {
            this.rjljd6i = str;
            return this;
        }

        public C1392MY3jR c1pvtY(String str) {
            this.aXYSYCVY = str;
            return this;
        }

        public C1392MY3jR eImdmIyv(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        public C1392MY3jR eTQUrp(boolean z10) {
            this.zDWsfFRp = z10;
            return this;
        }

        public C1392MY3jR jAM6dcNA(String str) {
            this.eLbhX59K = str;
            return this;
        }

        public C1392MY3jR jdF33N(boolean z10) {
            this.uTIfLNK0 = z10;
            return this;
        }

        public C1392MY3jR mK94T(int i10) {
            this.q1ORKN = i10;
            return this;
        }

        public C1392MY3jR mTWLV(boolean z10) {
            this.oZ7qYn = z10;
            return this;
        }

        public C1392MY3jR n84TFkA9(long j10) {
            this.uYRSwDm = j10;
            return this;
        }

        public C1392MY3jR nyeBEo(int i10) {
            this.yxejkub = i10;
            return this;
        }

        public C1392MY3jR oyaOvpOs(List list) {
            this.dUI84 = list;
            return this;
        }

        public C1392MY3jR rJCQt16(String str) {
            this.zPJpxWz = str;
            return this;
        }

        public C1392MY3jR rtsRj(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        public C1392MY3jR sMxPLer(String str) {
            this.qLLw0g = str;
            return this;
        }

        public C1392MY3jR wtGiK9b(String str) {
            this.ivfTYNl = str;
            return this;
        }

        public MY3jR yxejkub() {
            return new MY3jR(this);
        }
    }

    public static List zDWsfFRp(String str) {
        try {
            return TextUtils.isEmpty(str) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(str, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public String dUI84() {
        return this.rjljd6i;
    }

    public String eLbhX59K() {
        return this.osx7Pl0E;
    }

    public String eszJ2B0a() {
        return this.zPJpxWz;
    }

    public List ivfTYNl() {
        return this.dUI84;
    }

    public String oZ7qYn() {
        return this.qLLw0g;
    }

    public int osx7Pl0E() {
        return Math.max(this.uYRSwDm, 10);
    }

    public String q1ORKN() {
        return this.ivfTYNl;
    }

    public int qLLw0g() {
        return this.q1ORKN;
    }

    public String rjljd6i() {
        return this.aXYSYCVY;
    }

    public int uTIfLNK0() {
        return this.yxejkub;
    }

    public boolean uYRSwDm() {
        return this.oZ7qYn;
    }

    public boolean yxejkub() {
        return this.zDWsfFRp;
    }

    public String zPJpxWz() {
        return this.eszJ2B0a;
    }

    public MY3jR(C1392MY3jR c1392MY3jR) {
        this.eszJ2B0a = c1392MY3jR.eszJ2B0a;
        this.aXYSYCVY = c1392MY3jR.aXYSYCVY;
        this.eLbhX59K = c1392MY3jR.eLbhX59K;
        this.zDWsfFRp = c1392MY3jR.zDWsfFRp;
        this.ivfTYNl = c1392MY3jR.ivfTYNl;
        this.osx7Pl0E = c1392MY3jR.osx7Pl0E;
        this.dUI84 = c1392MY3jR.dUI84;
        this.oZ7qYn = c1392MY3jR.oZ7qYn;
        this.rjljd6i = c1392MY3jR.rjljd6i;
        this.zPJpxWz = c1392MY3jR.zPJpxWz;
        this.qLLw0g = c1392MY3jR.qLLw0g;
        this.q1ORKN = c1392MY3jR.q1ORKN;
        this.uTIfLNK0 = c1392MY3jR.uTIfLNK0;
        this.uYRSwDm = (int) c1392MY3jR.uYRSwDm;
        this.yxejkub = c1392MY3jR.yxejkub;
    }
}
