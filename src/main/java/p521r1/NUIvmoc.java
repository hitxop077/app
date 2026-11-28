package p521r1;

import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.zxing.Bv3FS;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc {
    public static final Object[][] aXYSYCVY;
    public static final Object[][] eLbhX59K;
    public static final Object eszJ2B0a;
    public static final Object[][] ivfTYNl;
    public static final Object[][] zDWsfFRp;

    public static String aXYSYCVY(int i10, int i11, String str) throws Bv3FS {
        if (str.length() < i10) {
            throw Bv3FS.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, i10);
        int i12 = i11 + i10;
        if (str.length() < i12) {
            throw Bv3FS.getNotFoundInstance();
        }
        String strSubstring2 = str.substring(i10, i12);
        String str2 = "(" + strSubstring + ')' + strSubstring2;
        String strEszJ2B0a = eszJ2B0a(str.substring(i12));
        if (strEszJ2B0a == null) {
            return str2;
        }
        return str2 + strEszJ2B0a;
    }

    public static String eLbhX59K(int i10, int i11, String str) throws Bv3FS {
        String strSubstring = str.substring(0, i10);
        int length = i11 + i10;
        if (str.length() < length) {
            length = str.length();
        }
        String strSubstring2 = str.substring(i10, length);
        String str2 = "(" + strSubstring + ')' + strSubstring2;
        String strEszJ2B0a = eszJ2B0a(str.substring(length));
        if (strEszJ2B0a == null) {
            return str2;
        }
        return str2 + strEszJ2B0a;
    }

    public static String eszJ2B0a(String str) throws Bv3FS {
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() < 2) {
            throw Bv3FS.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, 2);
        for (Object[] objArr : aXYSYCVY) {
            if (objArr[0].equals(strSubstring)) {
                Object obj = objArr[1];
                return obj == eszJ2B0a ? eLbhX59K(2, ((Integer) objArr[2]).intValue(), str) : aXYSYCVY(2, ((Integer) obj).intValue(), str);
            }
        }
        if (str.length() < 3) {
            throw Bv3FS.getNotFoundInstance();
        }
        String strSubstring2 = str.substring(0, 3);
        for (Object[] objArr2 : eLbhX59K) {
            if (objArr2[0].equals(strSubstring2)) {
                Object obj2 = objArr2[1];
                return obj2 == eszJ2B0a ? eLbhX59K(3, ((Integer) objArr2[2]).intValue(), str) : aXYSYCVY(3, ((Integer) obj2).intValue(), str);
            }
        }
        for (Object[] objArr3 : zDWsfFRp) {
            if (objArr3[0].equals(strSubstring2)) {
                Object obj3 = objArr3[1];
                return obj3 == eszJ2B0a ? eLbhX59K(4, ((Integer) objArr3[2]).intValue(), str) : aXYSYCVY(4, ((Integer) obj3).intValue(), str);
            }
        }
        if (str.length() < 4) {
            throw Bv3FS.getNotFoundInstance();
        }
        String strSubstring3 = str.substring(0, 4);
        for (Object[] objArr4 : ivfTYNl) {
            if (objArr4[0].equals(strSubstring3)) {
                Object obj4 = objArr4[1];
                return obj4 == eszJ2B0a ? eLbhX59K(4, ((Integer) objArr4[2]).intValue(), str) : aXYSYCVY(4, ((Integer) obj4).intValue(), str);
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    static {
        Object obj = new Object();
        eszJ2B0a = obj;
        aXYSYCVY = new Object[][]{new Object[]{"00", 18}, new Object[]{WebLogin.RESPONSE_CODE_SUCCESS, 14}, new Object[]{"02", 14}, new Object[]{"10", obj, 20}, new Object[]{"11", 6}, new Object[]{SFConstants.DEFAULT_RADIUS_YOUTUBE_WIDGET, 6}, new Object[]{"13", 6}, new Object[]{"15", 6}, new Object[]{"17", 6}, new Object[]{SMGb.NTTzYaN, 2}, new Object[]{"21", obj, 20}, new Object[]{"22", obj, 29}, new Object[]{"30", obj, 8}, new Object[]{"37", obj, 8}, new Object[]{SFMiYa.WEB_LOGIN_SUB_STR, obj, 30}, new Object[]{"91", obj, 30}, new Object[]{"92", obj, 30}, new Object[]{"93", obj, 30}, new Object[]{"94", obj, 30}, new Object[]{"95", obj, 30}, new Object[]{"96", obj, 30}, new Object[]{"97", obj, 30}, new Object[]{"98", obj, 30}, new Object[]{"99", obj, 30}};
        eLbhX59K = new Object[][]{new Object[]{"240", obj, 30}, new Object[]{"241", obj, 30}, new Object[]{"242", obj, 6}, new Object[]{"250", obj, 30}, new Object[]{"251", obj, 30}, new Object[]{"253", obj, 17}, new Object[]{"254", obj, 20}, new Object[]{"400", obj, 30}, new Object[]{"401", obj, 30}, new Object[]{"402", 17}, new Object[]{"403", obj, 30}, new Object[]{"410", 13}, new Object[]{"411", 13}, new Object[]{"412", 13}, new Object[]{"413", 13}, new Object[]{"414", 13}, new Object[]{"420", obj, 20}, new Object[]{"421", obj, 15}, new Object[]{"422", 3}, new Object[]{"423", obj, 15}, new Object[]{"424", 3}, new Object[]{"425", 3}, new Object[]{"426", 3}};
        zDWsfFRp = new Object[][]{new Object[]{"310", 6}, new Object[]{"311", 6}, new Object[]{"312", 6}, new Object[]{"313", 6}, new Object[]{"314", 6}, new Object[]{"315", 6}, new Object[]{"316", 6}, new Object[]{"320", 6}, new Object[]{"321", 6}, new Object[]{"322", 6}, new Object[]{YXAkFhvmrjl.hRwZlNauVjY, 6}, new Object[]{"324", 6}, new Object[]{"325", 6}, new Object[]{"326", 6}, new Object[]{"327", 6}, new Object[]{"328", 6}, new Object[]{"329", 6}, new Object[]{"330", 6}, new Object[]{"331", 6}, new Object[]{"332", 6}, new Object[]{"333", 6}, new Object[]{"334", 6}, new Object[]{"335", 6}, new Object[]{"336", 6}, new Object[]{"340", 6}, new Object[]{"341", 6}, new Object[]{"342", 6}, new Object[]{"343", 6}, new Object[]{"344", 6}, new Object[]{"345", 6}, new Object[]{"346", 6}, new Object[]{"347", 6}, new Object[]{"348", 6}, new Object[]{"349", 6}, new Object[]{"350", 6}, new Object[]{"351", 6}, new Object[]{"352", 6}, new Object[]{"353", 6}, new Object[]{"354", 6}, new Object[]{"355", 6}, new Object[]{"356", 6}, new Object[]{"357", 6}, new Object[]{"360", 6}, new Object[]{"361", 6}, new Object[]{"362", 6}, new Object[]{"363", 6}, new Object[]{"364", 6}, new Object[]{"365", 6}, new Object[]{"366", 6}, new Object[]{"367", 6}, new Object[]{"368", 6}, new Object[]{"369", 6}, new Object[]{"390", obj, 15}, new Object[]{"391", obj, 18}, new Object[]{"392", obj, 15}, new Object[]{"393", obj, 18}, new Object[]{"703", obj, 30}};
        ivfTYNl = new Object[][]{new Object[]{"7001", 13}, new Object[]{"7002", obj, 30}, new Object[]{"7003", 10}, new Object[]{"8001", 14}, new Object[]{"8002", obj, 20}, new Object[]{"8003", obj, 30}, new Object[]{"8004", obj, 30}, new Object[]{"8005", 6}, new Object[]{"8006", 18}, new Object[]{"8007", obj, 30}, new Object[]{"8008", obj, 12}, new Object[]{"8018", 18}, new Object[]{"8020", obj, 25}, new Object[]{"8100", 6}, new Object[]{"8101", 10}, new Object[]{"8102", 2}, new Object[]{"8110", obj, 70}, new Object[]{"8200", obj, 70}};
    }
}
