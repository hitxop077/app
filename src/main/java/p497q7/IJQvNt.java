package p497q7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class IJQvNt {
    public static boolean aXYSYCVY(String str) {
        return str == null || str.length() == 0;
    }

    public static String eLbhX59K(String str) {
        return (str == null || str.isEmpty()) ? str : str.replaceAll(".(?=.{5})", "X");
    }

    public static String eszJ2B0a(String... strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            sb2.append(str);
        }
        return sb2.toString();
    }
}
