package xaz9o;

import androidx.camera.core.impl.OhhnIqrf;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.io.ConstantsKt;
import nuw20tz.AfGFIA;
import p497q7.SFMiYa;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final Map aXYSYCVY;
    public static final Map eLbhX59K;
    public static final Map eszJ2B0a;
    public static final Map ivfTYNl;
    public static final Map zDWsfFRp;

    static {
        HashMap map = new HashMap();
        eszJ2B0a = map;
        HashMap map2 = new HashMap();
        aXYSYCVY = map2;
        HashMap map3 = new HashMap();
        eLbhX59K = map3;
        HashMap map4 = new HashMap();
        zDWsfFRp = map4;
        HashMap map5 = new HashMap();
        ivfTYNl = map5;
        map.put(8, new HashSet(Collections.singletonList(8)));
        map.put(10, new HashSet(Collections.singletonList(10)));
        map.put(0, new HashSet(Arrays.asList(8, 10)));
        map2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        map2.put(1, new HashSet(Collections.singletonList(0)));
        map2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        map2.put(3, new HashSet(Collections.singletonList(1)));
        map2.put(4, new HashSet(Collections.singletonList(2)));
        map2.put(5, new HashSet(Collections.singletonList(3)));
        map2.put(6, new HashSet(Collections.singletonList(4)));
        map3.put(8, 8);
        map3.put(10, 10);
        map4.put(0, 1);
        map4.put(1, 3);
        map4.put(2, 4);
        map4.put(3, 5);
        map4.put(4, 6);
        HashMap map6 = new HashMap();
        AfGFIA afGFIA = AfGFIA.zDWsfFRp;
        map6.put(afGFIA, 1);
        AfGFIA afGFIA2 = AfGFIA.osx7Pl0E;
        map6.put(afGFIA2, 2);
        AfGFIA afGFIA3 = AfGFIA.dUI84;
        map6.put(afGFIA3, 4096);
        AfGFIA afGFIA4 = AfGFIA.oZ7qYn;
        map6.put(afGFIA4, 8192);
        HashMap map7 = new HashMap();
        map7.put(afGFIA, 1);
        map7.put(afGFIA2, 2);
        map7.put(afGFIA3, 4096);
        map7.put(afGFIA4, 8192);
        HashMap map8 = new HashMap();
        map8.put(afGFIA, 1);
        map8.put(afGFIA2, 4);
        map8.put(afGFIA3, 4096);
        map8.put(afGFIA4, Integer.valueOf(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE));
        HashMap map9 = new HashMap();
        map9.put(AfGFIA.rjljd6i, 256);
        map9.put(AfGFIA.zPJpxWz, Integer.valueOf(ConstantsKt.MINIMUM_BLOCK_SIZE));
        map5.put("video/hevc", map6);
        map5.put("video/av01", map7);
        map5.put("video/x-vnd.on2.vp9", map8);
        map5.put("video/dolby-vision", map9);
    }

    public static Set aXYSYCVY(AfGFIA afGFIA) {
        Set set = (Set) eszJ2B0a.get(Integer.valueOf(afGFIA.eszJ2B0a()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    public static int dUI84(int i10) {
        Map map = eLbhX59K;
        HicDZW.eszJ2B0a(map.containsKey(Integer.valueOf(i10)));
        Integer num = (Integer) map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public static Set eLbhX59K(AfGFIA afGFIA) {
        Set set = (Set) aXYSYCVY.get(Integer.valueOf(afGFIA.aXYSYCVY()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    public static int eszJ2B0a(String str, AfGFIA afGFIA) {
        Integer num;
        Map map = (Map) ivfTYNl.get(str);
        if (map == null || (num = (Integer) map.get(afGFIA)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public static boolean ivfTYNl(int i10, AfGFIA afGFIA) {
        Set set = (Set) aXYSYCVY.get(Integer.valueOf(afGFIA.aXYSYCVY()));
        return set != null && set.contains(Integer.valueOf(i10));
    }

    public static int oZ7qYn(int i10) {
        Map map = zDWsfFRp;
        HicDZW.eszJ2B0a(map.containsKey(Integer.valueOf(i10)));
        Integer num = (Integer) map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public static boolean osx7Pl0E(OhhnIqrf.RFQ3AA8 rfq3aa8, AfGFIA afGFIA) {
        return zDWsfFRp(rfq3aa8.aXYSYCVY(), afGFIA) && ivfTYNl(rfq3aa8.dUI84(), afGFIA);
    }

    public static boolean zDWsfFRp(int i10, AfGFIA afGFIA) {
        Set set = (Set) eszJ2B0a.get(Integer.valueOf(afGFIA.eszJ2B0a()));
        return set != null && set.contains(Integer.valueOf(i10));
    }
}
