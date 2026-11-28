package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.text.Typography;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Kuh1mAB7 {
    public static final char[] eszJ2B0a;

    static {
        char[] cArr = new char[80];
        eszJ2B0a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static boolean aXYSYCVY(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return Float.floatToRawIntBits(((Float) obj).floatValue()) == 0;
        }
        if (obj instanceof Double) {
            return Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof GU39Hcg) {
            return obj.equals(GU39Hcg.EMPTY);
        }
        if (obj instanceof BgOcqi) {
            return obj == ((BgOcqi) obj).eszJ2B0a();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    public static String eLbhX59K(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Character.toLowerCase(str.charAt(0)));
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    public static void eszJ2B0a(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            char[] cArr = eszJ2B0a;
            int length = i10 > cArr.length ? cArr.length : i10;
            sb2.append(cArr, 0, length);
            i10 -= length;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191  */
    /* JADX WARN: Code duplicated, block: B:68:0x0199  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0174, please report this as an issue */
    public static void ivfTYNl(BgOcqi bgOcqi, StringBuilder sb2, int i10) {
        int i11;
        int i12;
        Method method;
        Method method2;
        Object objMK94T;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = bgOcqi.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i11 = 3;
            if (i13 >= length) {
                break;
            }
            Method method5 = declaredMethods[i13];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith(CJRConstants.KEY_ACTION_SET)) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith(CJRConstants.KEY_ACTION_GET)) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i12 = i11;
            } else {
                i12 = i11;
                if (method4.getReturnType().equals(List.class)) {
                    zDWsfFRp(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), H8UuVVi.mK94T(method4, bgOcqi, new Object[0]));
                }
                i11 = i12;
            }
            if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                if (hashSet.contains(CJRConstants.KEY_ACTION_SET + strSubstring)) {
                    if (strSubstring.endsWith("Bytes")) {
                        if (!treeMap.containsKey(CJRConstants.KEY_ACTION_GET + strSubstring.substring(0, strSubstring.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objMK94T = H8UuVVi.mK94T(method, bgOcqi, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) H8UuVVi.mK94T(method2, bgOcqi, new Object[0])).booleanValue();
                                } else if (aXYSYCVY(objMK94T)) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                                if (zBooleanValue) {
                                    zDWsfFRp(sb2, i10, strSubstring, objMK94T);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objMK94T = H8UuVVi.mK94T(method, bgOcqi, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = ((Boolean) H8UuVVi.mK94T(method2, bgOcqi, new Object[0])).booleanValue();
                            } else if (aXYSYCVY(objMK94T)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                zDWsfFRp(sb2, i10, strSubstring, objMK94T);
                            }
                        }
                    }
                }
            } else {
                zDWsfFRp(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), H8UuVVi.mK94T(method3, bgOcqi, new Object[0]));
            }
            i11 = i12;
        }
        AjKBk ajKBk = ((H8UuVVi) bgOcqi).unknownFields;
        if (ajKBk != null) {
            ajKBk.uTIfLNK0(sb2, i10);
        }
    }

    public static String osx7Pl0E(BgOcqi bgOcqi, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        ivfTYNl(bgOcqi, sb2, 0);
        return sb2.toString();
    }

    public static void zDWsfFRp(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                zDWsfFRp(sb2, i10, str, it2.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it3 = ((Map) obj).entrySet().iterator();
            while (it3.hasNext()) {
                zDWsfFRp(sb2, i10, str, (Map.Entry) it3.next());
            }
            return;
        }
        sb2.append('\n');
        eszJ2B0a(i10, sb2);
        sb2.append(eLbhX59K(str));
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(ROakya.eLbhX59K((String) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof GU39Hcg) {
            sb2.append(": \"");
            sb2.append(ROakya.eszJ2B0a((GU39Hcg) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof H8UuVVi) {
            sb2.append(" {");
            ivfTYNl((H8UuVVi) obj, sb2, i10 + 2);
            sb2.append("\n");
            eszJ2B0a(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i11 = i10 + 2;
        zDWsfFRp(sb2, i11, "key", entry.getKey());
        zDWsfFRp(sb2, i11, "value", entry.getValue());
        sb2.append("\n");
        eszJ2B0a(i10, sb2);
        sb2.append("}");
    }
}
