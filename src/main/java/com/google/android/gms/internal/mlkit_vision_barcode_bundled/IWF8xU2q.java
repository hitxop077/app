package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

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
public abstract class IWF8xU2q {
    public static final char[] eszJ2B0a;

    static {
        char[] cArr = new char[80];
        eszJ2B0a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void aXYSYCVY(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                aXYSYCVY(sb2, i10, str, it2.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it3 = ((Map) obj).entrySet().iterator();
            while (it3.hasNext()) {
                aXYSYCVY(sb2, i10, str, (Map.Entry) it3.next());
            }
            return;
        }
        sb2.append('\n');
        eLbhX59K(i10, sb2);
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
            sb2.append(ZzUok5.eszJ2B0a(new ROakya(((String) obj).getBytes(S104V.eszJ2B0a))));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof CPitRVD) {
            sb2.append(": \"");
            sb2.append(ZzUok5.eszJ2B0a((CPitRVD) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof MkXy0K3) {
            sb2.append(" {");
            zDWsfFRp((MkXy0K3) obj, sb2, i10 + 2);
            sb2.append("\n");
            eLbhX59K(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i12 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        aXYSYCVY(sb2, i12, "key", entry.getKey());
        aXYSYCVY(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        eLbhX59K(i10, sb2);
        sb2.append("}");
    }

    public static void eLbhX59K(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(eszJ2B0a, 0, i11);
            i10 -= i11;
        }
    }

    public static String eszJ2B0a(FgkUs1 fgkUs1, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zDWsfFRp(fgkUs1, sb2, 0);
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    public static void zDWsfFRp(FgkUs1 fgkUs1, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = fgkUs1.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith(CJRConstants.KEY_ACTION_SET)) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith(CJRConstants.KEY_ACTION_GET)) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                aXYSYCVY(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), MkXy0K3.sMxPLer(method2, fgkUs1, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                aXYSYCVY(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), MkXy0K3.sMxPLer(method, fgkUs1, new Object[0]));
            } else if (hashSet.contains(CJRConstants.KEY_ACTION_SET.concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey(CJRConstants.KEY_ACTION_GET.concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objSMxPLer = MkXy0K3.sMxPLer(method4, fgkUs1, new Object[0]);
                    if (method5 == null) {
                        if (objSMxPLer instanceof Boolean) {
                            if (((Boolean) objSMxPLer).booleanValue()) {
                                aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                            }
                        } else if (objSMxPLer instanceof Integer) {
                            if (((Integer) objSMxPLer).intValue() != 0) {
                                aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                            }
                        } else if (objSMxPLer instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objSMxPLer).floatValue()) != 0) {
                                aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                            }
                        } else if (!(objSMxPLer instanceof Double)) {
                            if (objSMxPLer instanceof String) {
                                zEquals = objSMxPLer.equals("");
                            } else if (objSMxPLer instanceof CPitRVD) {
                                zEquals = objSMxPLer.equals(CPitRVD.zzb);
                            } else if (objSMxPLer instanceof FgkUs1) {
                                if (objSMxPLer != ((FgkUs1) objSMxPLer).mTWLV()) {
                                    aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                                }
                            } else if (!(objSMxPLer instanceof Enum) || ((Enum) objSMxPLer).ordinal() != 0) {
                                aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                            }
                            if (!zEquals) {
                                aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objSMxPLer).doubleValue()) != 0) {
                            aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                        }
                    } else if (((Boolean) MkXy0K3.sMxPLer(method5, fgkUs1, new Object[0])).booleanValue()) {
                        aXYSYCVY(sb2, i10, strSubstring, objSMxPLer);
                    }
                }
            }
            i11 = 3;
        }
        if (fgkUs1 instanceof XaeRKn) {
            Iterator itOsx7Pl0E = ((XaeRKn) fgkUs1).zzb.osx7Pl0E();
            while (itOsx7Pl0E.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itOsx7Pl0E.next();
                aXYSYCVY(sb2, i10, "[" + ((F2eIDhA8) entry2.getKey()).njNibPNp + "]", entry2.getValue());
            }
        }
        IWl30kg iWl30kg = ((MkXy0K3) fgkUs1).zzc;
        if (iWl30kg != null) {
            iWl30kg.rjljd6i(sb2, i10);
        }
    }
}
