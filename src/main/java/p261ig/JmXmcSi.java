package p261ig;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class JmXmcSi<T> {

    @SerializedName("data")
    public T aXYSYCVY;

    @SerializedName("throwable")
    public Throwable eLbhX59K;

    @SerializedName("status")
    public int eszJ2B0a;

    @SerializedName("hasBeenHandled")
    public Boolean ivfTYNl;

    @SerializedName("apiName")
    public String zDWsfFRp;

    /* JADX WARN: Multi-variable type inference failed */
    public JmXmcSi(int i10, Object obj, Throwable th2, String str) {
        Boolean bool = Boolean.FALSE;
        this.eszJ2B0a = i10;
        this.aXYSYCVY = obj;
        this.eLbhX59K = th2;
        this.zDWsfFRp = str;
        this.ivfTYNl = bool;
    }

    public static JmXmcSi aXYSYCVY(Object obj, Throwable th2, String str) {
        return new JmXmcSi(102, obj, th2, str);
    }

    public static JmXmcSi eszJ2B0a(Object obj, Throwable th2) {
        return new JmXmcSi(102, obj, th2, null);
    }

    public static JmXmcSi ivfTYNl(Object obj) {
        return new JmXmcSi(101, obj, null, null);
    }

    public static JmXmcSi osx7Pl0E(Object obj, String str) {
        return new JmXmcSi(101, obj, null, str);
    }

    public static JmXmcSi zDWsfFRp(Object obj, String str) {
        return new JmXmcSi(104, obj, null, str);
    }

    public JmXmcSi eLbhX59K() {
        if (this.ivfTYNl.booleanValue()) {
            return null;
        }
        this.ivfTYNl = Boolean.TRUE;
        return new JmXmcSi(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }
}
