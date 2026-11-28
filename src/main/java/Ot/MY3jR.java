package Ot;

import java.util.Enumeration;
import java.util.Properties;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static final String eszJ2B0a = Jt.MY3jR.class.getName();
    public static final String aXYSYCVY = System.getProperty("line.separator", "\n");

    public static String aXYSYCVY(String str, int i10, char c10) {
        if (str.length() >= i10) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(i10);
        stringBuffer.append(str);
        int length = i10 - str.length();
        while (true) {
            length--;
            if (length < 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(c10);
        }
    }

    public static String eszJ2B0a(Properties properties, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        String str2 = aXYSYCVY;
        stringBuffer.append(String.valueOf(str2) + "============== " + str + " ==============" + str2);
        while (enumerationPropertyNames.hasMoreElements()) {
            String str3 = (String) enumerationPropertyNames.nextElement();
            stringBuffer.append(String.valueOf(aXYSYCVY(str3, 28, ' ')) + ":  " + properties.get(str3) + aXYSYCVY);
        }
        stringBuffer.append("==========================================" + aXYSYCVY);
        return stringBuffer.toString();
    }
}
