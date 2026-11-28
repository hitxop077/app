package com.google.crypto.tink.shaded.protobuf;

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
public abstract class CWlPQz9u {
    public static boolean aXYSYCVY(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue() == 0.0f;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() == 0.0d;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof HicDZW) {
            return obj.equals(HicDZW.EMPTY);
        }
        if (obj instanceof QLaNltKD) {
            return obj == ((QLaNltKD) obj).eszJ2B0a();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    public static final void eLbhX59K(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                eLbhX59K(sb2, i10, str, it2.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it3 = ((Map) obj).entrySet().iterator();
            while (it3.hasNext()) {
                eLbhX59K(sb2, i10, str, (Map.Entry) it3.next());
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
            sb2.append(FtRxP0tp.eLbhX59K((String) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof HicDZW) {
            sb2.append(": \"");
            sb2.append(FtRxP0tp.eszJ2B0a((HicDZW) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof LksRT6) {
            sb2.append(" {");
            zDWsfFRp((LksRT6) obj, sb2, i10 + 2);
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
        eLbhX59K(sb2, i13, "key", entry.getKey());
        eLbhX59K(sb2, i13, "value", entry.getValue());
        sb2.append("\n");
        while (i11 < i10) {
            sb2.append(' ');
            i11++;
        }
        sb2.append("}");
    }

    public static final String eszJ2B0a(String str) {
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

    public static String ivfTYNl(QLaNltKD qLaNltKD, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        zDWsfFRp(qLaNltKD, sb2, 0);
        return sb2.toString();
    }

    public static void zDWsfFRp(QLaNltKD qLaNltKD, StringBuilder sb2, int i10) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : qLaNltKD.getClass().getDeclaredMethods()) {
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
            boolean zBooleanValue = true;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String str2 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 4);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    eLbhX59K(sb2, i10, eszJ2B0a(str2), LksRT6.sMxPLer(method2, qLaNltKD, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String str3 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    eLbhX59K(sb2, i10, eszJ2B0a(str3), LksRT6.sMxPLer(method3, qLaNltKD, new Object[0]));
                }
            }
            if (((Method) map2.get(CJRConstants.KEY_ACTION_SET + strSubstring)) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    if (map.containsKey(CJRConstants.KEY_ACTION_GET + strSubstring.substring(0, strSubstring.length() - 5))) {
                    }
                }
                String str4 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1);
                Method method4 = (Method) map.get(CJRConstants.KEY_ACTION_GET + strSubstring);
                Method method5 = (Method) map.get("has" + strSubstring);
                if (method4 != null) {
                    Object objSMxPLer = LksRT6.sMxPLer(method4, qLaNltKD, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) LksRT6.sMxPLer(method5, qLaNltKD, new Object[0])).booleanValue();
                    } else if (aXYSYCVY(objSMxPLer)) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        eLbhX59K(sb2, i10, eszJ2B0a(str4), objSMxPLer);
                    }
                }
            }
        }
        ROakya rOakya = ((LksRT6) qLaNltKD).unknownFields;
        if (rOakya != null) {
            rOakya.uTIfLNK0(sb2, i10);
        }
    }
}
