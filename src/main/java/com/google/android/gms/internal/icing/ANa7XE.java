package com.google.android.gms.internal.icing;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.text.Typography;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ANa7XE {
    public static final void aXYSYCVY(StringBuilder sb2, int i10, String str, Object obj) {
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
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(' ');
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(C7hy1o.eszJ2B0a(UvR31Td.zzj((String) obj)));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof UvR31Td) {
            sb2.append(": \"");
            sb2.append(C7hy1o.eszJ2B0a((UvR31Td) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof VX4rr) {
            sb2.append(" {");
            eLbhX59K((VX4rr) obj, sb2, i10 + 2);
            sb2.append("\n");
            while (i11 < i10) {
                sb2.append(' ');
                i11++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i13 = i10 + 2;
        aXYSYCVY(sb2, i13, "key", entry.getKey());
        aXYSYCVY(sb2, i13, "value", entry.getValue());
        sb2.append("\n");
        while (i11 < i10) {
            sb2.append(' ');
            i11++;
        }
        sb2.append("}");
    }

    public static void eLbhX59K(HUwff hUwff, StringBuilder sb2, int i10) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : hUwff.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith(CJRConstants.KEY_ACTION_GET)) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith(CJRConstants.KEY_ACTION_GET) ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strValueOf = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf2 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 4));
                String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    aXYSYCVY(sb2, i10, zDWsfFRp(strConcat), VX4rr.ivfTYNl(method2, hUwff, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strValueOf3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf4 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 3));
                String strConcat2 = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    aXYSYCVY(sb2, i10, zDWsfFRp(strConcat2), VX4rr.ivfTYNl(method3, hUwff, new Object[0]));
                }
            }
            if (((Method) map2.get(strSubstring.length() != 0 ? CJRConstants.KEY_ACTION_SET.concat(strSubstring) : new String(CJRConstants.KEY_ACTION_SET))) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    String strValueOf5 = String.valueOf(strSubstring.substring(0, strSubstring.length() - 5));
                    if (!map.containsKey(strValueOf5.length() != 0 ? CJRConstants.KEY_ACTION_GET.concat(strValueOf5) : new String(CJRConstants.KEY_ACTION_GET))) {
                    }
                }
                String strValueOf6 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf7 = String.valueOf(strSubstring.substring(1));
                String strConcat3 = strValueOf7.length() != 0 ? strValueOf6.concat(strValueOf7) : new String(strValueOf6);
                Method method4 = (Method) map.get(strSubstring.length() != 0 ? CJRConstants.KEY_ACTION_GET.concat(strSubstring) : new String(CJRConstants.KEY_ACTION_GET));
                Method method5 = (Method) map.get(strSubstring.length() != 0 ? "has".concat(strSubstring) : new String("has"));
                if (method4 != null) {
                    Object objIvfTYNl = VX4rr.ivfTYNl(method4, hUwff, new Object[0]);
                    if (method5 == null) {
                        if (objIvfTYNl instanceof Boolean) {
                            if (((Boolean) objIvfTYNl).booleanValue()) {
                                aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                            }
                        } else if (objIvfTYNl instanceof Integer) {
                            if (((Integer) objIvfTYNl).intValue() != 0) {
                                aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                            }
                        } else if (objIvfTYNl instanceof Float) {
                            if (((Float) objIvfTYNl).floatValue() != 0.0f) {
                                aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                            }
                        } else if (!(objIvfTYNl instanceof Double)) {
                            if (objIvfTYNl instanceof String) {
                                zEquals = objIvfTYNl.equals("");
                            } else if (objIvfTYNl instanceof UvR31Td) {
                                zEquals = objIvfTYNl.equals(UvR31Td.zzb);
                            } else if (objIvfTYNl instanceof HUwff) {
                                if (objIvfTYNl != ((HUwff) objIvfTYNl).osx7Pl0E()) {
                                    aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                                }
                            } else if (!(objIvfTYNl instanceof Enum) || ((Enum) objIvfTYNl).ordinal() != 0) {
                                aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                            }
                            if (!zEquals) {
                                aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                            }
                        } else if (((Double) objIvfTYNl).doubleValue() != 0.0d) {
                            aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                        }
                    } else if (((Boolean) VX4rr.ivfTYNl(method5, hUwff, new Object[0])).booleanValue()) {
                        aXYSYCVY(sb2, i10, zDWsfFRp(strConcat3), objIvfTYNl);
                    }
                }
            }
        }
        XaeRKn xaeRKn = ((VX4rr) hUwff).zzc;
        if (xaeRKn != null) {
            xaeRKn.eLbhX59K(sb2, i10);
        }
    }

    public static String eszJ2B0a(HUwff hUwff, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        eLbhX59K(hUwff, sb2, 0);
        return sb2.toString();
    }

    public static final String zDWsfFRp(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }
}
