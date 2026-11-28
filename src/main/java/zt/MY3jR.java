package zt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements AAnYcst {
    public static final List zDWsfFRp = Collections.unmodifiableList(new ArrayList());
    public List aXYSYCVY;
    public byte[] eLbhX59K;
    public String eszJ2B0a;

    public MY3jR(String str, List list, byte[] bArr) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = Collections.unmodifiableList(list);
        this.eLbhX59K = bArr;
    }

    public List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public byte[] eszJ2B0a() {
        return this.eLbhX59K;
    }

    public MY3jR(String str, byte[] bArr) {
        this(str, zDWsfFRp, bArr);
    }

    @Override // zt.AAnYcst
    public MY3jR generate() {
        return this;
    }
}
