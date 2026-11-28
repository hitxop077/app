package hw7y7j;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy implements Lx1jI {
    public static final Bitmap.Config[] dUI84;
    public static final Bitmap.Config[] ivfTYNl;
    public static final Bitmap.Config[] oZ7qYn;
    public static final Bitmap.Config[] osx7Pl0E;
    public static final Bitmap.Config[] zDWsfFRp;
    public final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public final W7Cnq5 aXYSYCVY = new W7Cnq5();
    public final Map eLbhX59K = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Bv3FS {
        public int aXYSYCVY;
        public Bitmap.Config eLbhX59K;
        public final RFQ3AA8 eszJ2B0a;

        public AAnYcst(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        public void aXYSYCVY(int i10, Bitmap.Config config) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof AAnYcst) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (this.aXYSYCVY == aAnYcst.aXYSYCVY && wjvz9nzo.Bv3FS.ivfTYNl(this.eLbhX59K, aAnYcst.eLbhX59K)) {
                    return true;
                }
            }
            return false;
        }

        @Override // hw7y7j.Bv3FS
        public void eszJ2B0a() {
            this.eszJ2B0a.eLbhX59K(this);
        }

        public int hashCode() {
            int i10 = this.aXYSYCVY * 31;
            Bitmap.Config config = this.eLbhX59K;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return VVpVRy.oZ7qYn(this.aXYSYCVY, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends hw7y7j.RFQ3AA8 {
        public AAnYcst ivfTYNl(int i10, Bitmap.Config config) {
            AAnYcst aAnYcst = (AAnYcst) aXYSYCVY();
            aAnYcst.aXYSYCVY(i10, config);
            return aAnYcst;
        }

        @Override // hw7y7j.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public AAnYcst eszJ2B0a() {
            return new AAnYcst(this);
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        zDWsfFRp = configArr;
        ivfTYNl = configArr;
        osx7Pl0E = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        dUI84 = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        oZ7qYn = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String oZ7qYn(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    public static Bitmap.Config[] rjljd6i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return ivfTYNl;
        }
        int i10 = MY3jR.eszJ2B0a[config.ordinal()];
        if (i10 == 1) {
            return zDWsfFRp;
        }
        if (i10 == 2) {
            return osx7Pl0E;
        }
        if (i10 != 3) {
            return i10 != 4 ? new Bitmap.Config[]{config} : oZ7qYn;
        }
        return dUI84;
    }

    @Override // hw7y7j.Lx1jI
    public int aXYSYCVY(Bitmap bitmap) {
        return wjvz9nzo.Bv3FS.rjljd6i(bitmap);
    }

    public final AAnYcst dUI84(int i10, Bitmap.Config config) {
        AAnYcst aAnYcstIvfTYNl = this.eszJ2B0a.ivfTYNl(i10, config);
        for (Bitmap.Config config2 : rjljd6i(config)) {
            Integer num = (Integer) zPJpxWz(config2).ceilingKey(Integer.valueOf(i10));
            if (num != null && num.intValue() <= i10 * 8) {
                if (num.intValue() == i10 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.eszJ2B0a.eLbhX59K(aAnYcstIvfTYNl);
                return this.eszJ2B0a.ivfTYNl(num.intValue(), config2);
            }
        }
        return aAnYcstIvfTYNl;
    }

    @Override // hw7y7j.Lx1jI
    public void eLbhX59K(Bitmap bitmap) {
        AAnYcst aAnYcstIvfTYNl = this.eszJ2B0a.ivfTYNl(wjvz9nzo.Bv3FS.rjljd6i(bitmap), bitmap.getConfig());
        this.aXYSYCVY.zDWsfFRp(aAnYcstIvfTYNl, bitmap);
        NavigableMap navigableMapZPJpxWz = zPJpxWz(bitmap.getConfig());
        Integer num = (Integer) navigableMapZPJpxWz.get(Integer.valueOf(aAnYcstIvfTYNl.aXYSYCVY));
        navigableMapZPJpxWz.put(Integer.valueOf(aAnYcstIvfTYNl.aXYSYCVY), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // hw7y7j.Lx1jI
    public String eszJ2B0a(int i10, int i11, Bitmap.Config config) {
        return oZ7qYn(wjvz9nzo.Bv3FS.oZ7qYn(i10, i11, config), config);
    }

    @Override // hw7y7j.Lx1jI
    public String ivfTYNl(Bitmap bitmap) {
        return oZ7qYn(wjvz9nzo.Bv3FS.rjljd6i(bitmap), bitmap.getConfig());
    }

    public final void osx7Pl0E(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapZPJpxWz = zPJpxWz(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapZPJpxWz.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapZPJpxWz.remove(num);
                return;
            } else {
                navigableMapZPJpxWz.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + ivfTYNl(bitmap) + ", this: " + this);
    }

    @Override // hw7y7j.Lx1jI
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.aXYSYCVY.osx7Pl0E();
        if (bitmap != null) {
            osx7Pl0E(Integer.valueOf(wjvz9nzo.Bv3FS.rjljd6i(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.aXYSYCVY);
        sb2.append(", sortedSizes=(");
        for (Map.Entry entry : this.eLbhX59K.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.eLbhX59K.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }

    @Override // hw7y7j.Lx1jI
    public Bitmap zDWsfFRp(int i10, int i11, Bitmap.Config config) {
        AAnYcst aAnYcstDUI84 = dUI84(wjvz9nzo.Bv3FS.oZ7qYn(i10, i11, config), config);
        Bitmap bitmap = (Bitmap) this.aXYSYCVY.eszJ2B0a(aAnYcstDUI84);
        if (bitmap != null) {
            osx7Pl0E(Integer.valueOf(aAnYcstDUI84.aXYSYCVY), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    public final NavigableMap zPJpxWz(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.eLbhX59K.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.eLbhX59K.put(config, treeMap);
        return treeMap;
    }
}
