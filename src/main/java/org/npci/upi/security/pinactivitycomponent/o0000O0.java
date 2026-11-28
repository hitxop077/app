package org.npci.upi.security.pinactivitycomponent;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o0000O0 {
    public static String OooO00o(Object obj) {
        StringBuilder sb2 = new StringBuilder();
        OooO00o(obj, sb2);
        return sb2.toString();
    }

    public static void OooO00o(Object obj, StringBuilder sb2) {
        if (obj == null) {
            sb2.append(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            return;
        }
        Class<?> cls = obj.getClass();
        int i10 = 0;
        if (cls.isArray()) {
            sb2.append("[");
            while (i10 < Array.getLength(obj)) {
                OooO00o(Array.get(obj, i10), sb2);
                sb2.append(",");
                i10++;
            }
            sb2.replace(sb2.length() - 1, sb2.length(), "]");
            return;
        }
        if (cls.equals(String.class)) {
            sb2.append("\"");
            sb2.append(obj);
            sb2.append("\"");
            return;
        }
        if (!cls.isPrimitive() && !cls.equals(Integer.class) && !cls.equals(Long.class) && !cls.equals(Short.class) && !cls.equals(Double.class) && !cls.equals(Float.class) && !cls.equals(BigDecimal.class)) {
            try {
                sb2.append("{");
                Field[] declaredFields = cls.getDeclaredFields();
                int length = declaredFields.length;
                while (i10 < length) {
                    Field field = declaredFields[i10];
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        sb2.append("\"");
                        sb2.append(field.getName());
                        sb2.append("\"");
                        sb2.append(SFMiYa.COLON);
                        OooO00o(field.get(obj), sb2);
                        sb2.append(",");
                    }
                    i10++;
                }
                sb2.replace(sb2.length() - 1, sb2.length(), "}");
                return;
            } catch (Exception e10) {
                o000Oo0.OooO0O0("JsonUtilsException :" + e10.getLocalizedMessage());
                return;
            }
        }
        sb2.append(String.valueOf(obj));
    }
}
