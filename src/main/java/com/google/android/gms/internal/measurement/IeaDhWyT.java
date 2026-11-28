package com.google.android.gms.internal.measurement;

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
/* JADX INFO: loaded from: classes8.dex */
public abstract class IeaDhWyT {
    public static final char[] eszJ2B0a;

    static {
        char[] cArr = new char[80];
        eszJ2B0a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void aXYSYCVY(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            char[] cArr = eszJ2B0a;
            int length = i10 > cArr.length ? cArr.length : i10;
            sb2.append(cArr, 0, length);
            i10 -= length;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0209  */
    /* JADX WARN: Code duplicated, block: B:102:0x020b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0219  */
    /* JADX WARN: Code duplicated, block: B:123:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0168  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:62:0x018a  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0198  */
    /* JADX WARN: Code duplicated, block: B:67:0x019b  */
    /* JADX WARN: Code duplicated, block: B:68:0x019e  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01df  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ea  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x0168, please report this as an issue */
    public static void eLbhX59K(Si68Zh si68Zh, StringBuilder sb2, int i10) {
        int i11;
        int i12;
        Method method;
        Method method2;
        Object objRJCQt16;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = si68Zh.getClass().getDeclaredMethods();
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
                    zDWsfFRp(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), XxnYoM8.rJCQt16(method4, si68Zh, new Object[0]));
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
                                objRJCQt16 = XxnYoM8.rJCQt16(method, si68Zh, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = true;
                                    if (objRJCQt16 instanceof Boolean) {
                                        if (((Boolean) objRJCQt16).booleanValue()) {
                                            zEquals = false;
                                        } else {
                                            zEquals = true;
                                        }
                                    } else if (objRJCQt16 instanceof Integer) {
                                        if (((Integer) objRJCQt16).intValue() == 0) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else if (objRJCQt16 instanceof Float) {
                                        if (Float.floatToRawIntBits(((Float) objRJCQt16).floatValue()) == 0) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else if (objRJCQt16 instanceof Double) {
                                        if (Double.doubleToRawLongBits(((Double) objRJCQt16).doubleValue()) == 0) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } else if (objRJCQt16 instanceof String) {
                                        zEquals = objRJCQt16.equals("");
                                    } else if (objRJCQt16 instanceof QYn9P) {
                                        zEquals = objRJCQt16.equals(QYn9P.zza);
                                    } else if ((objRJCQt16 instanceof Si68Zh) ? !((objRJCQt16 instanceof Enum) && ((Enum) objRJCQt16).ordinal() == 0) : objRJCQt16 != ((Si68Zh) objRJCQt16).zDWsfFRp()) {
                                        zEquals = false;
                                    } else {
                                        zEquals = true;
                                    }
                                    if (zEquals) {
                                        zBooleanValue = false;
                                    }
                                } else {
                                    zBooleanValue = ((Boolean) XxnYoM8.rJCQt16(method2, si68Zh, new Object[0])).booleanValue();
                                }
                                if (zBooleanValue) {
                                    zDWsfFRp(sb2, i10, strSubstring, objRJCQt16);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objRJCQt16 = XxnYoM8.rJCQt16(method, si68Zh, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objRJCQt16 instanceof Boolean) {
                                    if (((Boolean) objRJCQt16).booleanValue()) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objRJCQt16 instanceof Integer) {
                                    if (((Integer) objRJCQt16).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objRJCQt16 instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objRJCQt16).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objRJCQt16 instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objRJCQt16).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objRJCQt16 instanceof String) {
                                    zEquals = objRJCQt16.equals("");
                                } else if (objRJCQt16 instanceof QYn9P) {
                                    zEquals = objRJCQt16.equals(QYn9P.zza);
                                } else if (objRJCQt16 instanceof Si68Zh) {
                                    zEquals = false;
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) XxnYoM8.rJCQt16(method2, si68Zh, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                zDWsfFRp(sb2, i10, strSubstring, objRJCQt16);
                            }
                        }
                    }
                }
            } else {
                zDWsfFRp(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), XxnYoM8.rJCQt16(method3, si68Zh, new Object[0]));
            }
            i11 = i12;
        }
        AuAu3wwL auAu3wwL = ((XxnYoM8) si68Zh).zzb;
        if (auAu3wwL != null) {
            auAu3wwL.oZ7qYn(sb2, i10);
        }
    }

    public static String eszJ2B0a(Si68Zh si68Zh, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        eLbhX59K(si68Zh, sb2, 0);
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
        aXYSYCVY(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(THwNv.eszJ2B0a(QYn9P.zza((String) obj)));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof QYn9P) {
            sb2.append(": \"");
            sb2.append(THwNv.eszJ2B0a((QYn9P) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof XxnYoM8) {
            sb2.append(" {");
            eLbhX59K((XxnYoM8) obj, sb2, i10 + 2);
            sb2.append("\n");
            aXYSYCVY(i10, sb2);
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
        int i12 = i10 + 2;
        zDWsfFRp(sb2, i12, "key", entry.getKey());
        zDWsfFRp(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        aXYSYCVY(i10, sb2);
        sb2.append("}");
    }
}
