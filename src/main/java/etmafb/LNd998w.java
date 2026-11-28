package etmafb;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static int osx7Pl0E = -1;
    public int aXYSYCVY;
    public String eLbhX59K;
    public int eszJ2B0a;
    public HashMap ivfTYNl;
    public int zDWsfFRp;

    public LNd998w() {
        int i10 = osx7Pl0E;
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = null;
    }

    public abstract LNd998w aXYSYCVY();

    public void dUI84(int i10) {
        this.eszJ2B0a = i10;
    }

    public LNd998w eLbhX59K(LNd998w lNd998w) {
        this.eszJ2B0a = lNd998w.eszJ2B0a;
        this.aXYSYCVY = lNd998w.aXYSYCVY;
        this.eLbhX59K = lNd998w.eLbhX59K;
        this.zDWsfFRp = lNd998w.zDWsfFRp;
        this.ivfTYNl = lNd998w.ivfTYNl;
        return this;
    }

    public abstract void eszJ2B0a(HashMap map);

    public abstract void ivfTYNl(Context context, AttributeSet attributeSet);

    public boolean osx7Pl0E(String str) {
        String str2 = this.eLbhX59K;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public int q1ORKN(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    public float qLLw0g(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public LNd998w rjljd6i(int i10) {
        this.aXYSYCVY = i10;
        return this;
    }

    public abstract void zDWsfFRp(HashSet hashSet);

    public boolean zPJpxWz(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    public void oZ7qYn(HashMap map) {
    }
}
