package p611u0;

import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import com.google.gsonhtcfix.internal.GU39Hcg;
import com.google.gsonhtcfix.internal.LNd998w;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements VI3TfJlk {
    public final LNd998w gmzPK;
    public final com.google.gsonhtcfix.internal.RFQ3AA8 njNibPNp;
    public final com.google.gsonhtcfix.RFQ3AA8 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends U080F {
        public final Map aXYSYCVY;
        public final com.google.gsonhtcfix.internal.W7Cnq5 eszJ2B0a;

        public /* synthetic */ AAnYcst(com.google.gsonhtcfix.internal.W7Cnq5 w7Cnq5, Map map, MY3jR mY3jR) {
            this(w7Cnq5, map);
        }

        @Override // com.google.gsonhtcfix.U080F
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Object obj) throws IOException {
            if (obj == null) {
                mY3jR.rJCQt16();
                return;
            }
            mY3jR.dUI84();
            try {
                for (RFQ3AA8 rfq3aa8 : this.aXYSYCVY.values()) {
                    if (rfq3aa8.aXYSYCVY) {
                        mY3jR.uYRSwDm(rfq3aa8.eszJ2B0a);
                        rfq3aa8.eszJ2B0a(mY3jR, obj);
                    }
                }
                mY3jR.zPJpxWz();
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        public AAnYcst(com.google.gsonhtcfix.internal.W7Cnq5 w7Cnq5, Map map) {
            this.eszJ2B0a = w7Cnq5;
            this.aXYSYCVY = map;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RFQ3AA8 {
        public final /* synthetic */ Field dUI84;
        public final /* synthetic */ com.google.gsonhtcfix.LNd998w ivfTYNl;
        public final /* synthetic */ boolean oZ7qYn;
        public final /* synthetic */ p641v0.MY3jR osx7Pl0E;
        public final U080F zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, boolean z10, boolean z11, com.google.gsonhtcfix.LNd998w lNd998w, p641v0.MY3jR mY3jR, Field field, boolean z12) {
            super(str, z10, z11);
            this.ivfTYNl = lNd998w;
            this.osx7Pl0E = mY3jR;
            this.dUI84 = field;
            this.oZ7qYn = z12;
            this.zDWsfFRp = lNd998w.osx7Pl0E(mY3jR);
        }

        @Override // u0.W7Cnq5.RFQ3AA8
        public void eszJ2B0a(p670w0.MY3jR mY3jR, Object obj) throws IllegalAccessException {
            new JQAVH(this.ivfTYNl, this.zDWsfFRp, this.osx7Pl0E.zDWsfFRp()).aXYSYCVY(mY3jR, this.dUI84.get(obj));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public RFQ3AA8(String str, boolean z10, boolean z11) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
        }

        public abstract void eszJ2B0a(p670w0.MY3jR mY3jR, Object obj);
    }

    public W7Cnq5(com.google.gsonhtcfix.internal.RFQ3AA8 rfq3aa8, com.google.gsonhtcfix.RFQ3AA8 rfq3aa9, LNd998w lNd998w) {
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = rfq3aa9;
        this.gmzPK = lNd998w;
    }

    public final RFQ3AA8 aXYSYCVY(com.google.gsonhtcfix.LNd998w lNd998w, Field field, String str, p641v0.MY3jR mY3jR, boolean z10, boolean z11) {
        return new MY3jR(str, z10, z11, lNd998w, mY3jR, field, GU39Hcg.aXYSYCVY(mY3jR.eLbhX59K()));
    }

    public boolean eLbhX59K(Field field, boolean z10) {
        return (this.gmzPK.eLbhX59K(field.getType(), z10) || this.gmzPK.zDWsfFRp(field, z10)) ? false : true;
    }

    @Override // com.google.gsonhtcfix.VI3TfJlk
    public U080F eszJ2B0a(com.google.gsonhtcfix.LNd998w lNd998w, p641v0.MY3jR mY3jR) {
        Class clsELbhX59K = mY3jR.eLbhX59K();
        MY3jR mY3jR2 = null;
        if (Object.class.isAssignableFrom(clsELbhX59K)) {
            return new AAnYcst(this.njNibPNp.eszJ2B0a(mY3jR), zDWsfFRp(lNd998w, mY3jR, clsELbhX59K), mY3jR2);
        }
        return null;
    }

    public final String ivfTYNl(Field field) {
        p580t0.AAnYcst aAnYcst = (p580t0.AAnYcst) field.getAnnotation(p580t0.AAnYcst.class);
        return aAnYcst == null ? this.vo5p9AUA.translateName(field) : aAnYcst.value();
    }

    public final Map zDWsfFRp(com.google.gsonhtcfix.LNd998w lNd998w, p641v0.MY3jR mY3jR, Class cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type typeZDWsfFRp = mY3jR.zDWsfFRp();
            p641v0.MY3jR mY3jRAXYSYCVY = mY3jR;
            Class clsELbhX59K = cls;
            while (clsELbhX59K != Object.class) {
                for (Field field : clsELbhX59K.getDeclaredFields()) {
                    boolean zELbhX59K = eLbhX59K(field, true);
                    boolean zELbhX59K2 = eLbhX59K(field, false);
                    if (zELbhX59K || zELbhX59K2) {
                        field.setAccessible(true);
                        RFQ3AA8 rfq3aa8AXYSYCVY = aXYSYCVY(lNd998w, field, ivfTYNl(field), p641v0.MY3jR.aXYSYCVY(com.google.gsonhtcfix.internal.AAnYcst.jAM6dcNA(mY3jRAXYSYCVY.zDWsfFRp(), clsELbhX59K, field.getGenericType())), zELbhX59K, zELbhX59K2);
                        RFQ3AA8 rfq3aa8 = (RFQ3AA8) linkedHashMap.put(rfq3aa8AXYSYCVY.eszJ2B0a, rfq3aa8AXYSYCVY);
                        if (rfq3aa8 != null) {
                            throw new IllegalArgumentException(typeZDWsfFRp + " declares multiple JSON fields named " + rfq3aa8.eszJ2B0a);
                        }
                    }
                }
                mY3jRAXYSYCVY = p641v0.MY3jR.aXYSYCVY(com.google.gsonhtcfix.internal.AAnYcst.jAM6dcNA(mY3jRAXYSYCVY.zDWsfFRp(), clsELbhX59K, clsELbhX59K.getGenericSuperclass()));
                clsELbhX59K = mY3jRAXYSYCVY.eLbhX59K();
            }
        }
        return linkedHashMap;
    }
}
