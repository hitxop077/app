package p269io.netty.util;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SFMiYa extends IllegalStateException {
    private static final long serialVersionUID = -2507492394288153468L;

    public SFMiYa() {
    }

    public SFMiYa(int i10) {
        this("refCnt: " + i10);
    }

    public SFMiYa(int i10, int i11) {
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("refCnt: ");
        sb3.append(i10);
        sb3.append(", ");
        if (i11 > 0) {
            sb2 = new StringBuilder();
            sb2.append("increment: ");
        } else {
            sb2 = new StringBuilder();
            sb2.append("decrement: ");
            i11 = -i11;
        }
        sb2.append(i11);
        sb3.append(sb2.toString());
        this(sb3.toString());
    }

    public SFMiYa(String str) {
        super(str);
    }

    public SFMiYa(String str, Throwable th2) {
        super(str, th2);
    }

    public SFMiYa(Throwable th2) {
        super(th2);
    }
}
