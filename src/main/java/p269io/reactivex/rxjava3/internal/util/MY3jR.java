package p269io.reactivex.rxjava3.internal.util;

import Qa.VI3TfJlk;
import Ta.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR {
    public final Object[] aXYSYCVY;
    public Object[] eLbhX59K;
    public final int eszJ2B0a;
    public int zDWsfFRp;

    /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.util.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1454MY3jR extends W7Cnq5 {
        @Override // Ta.W7Cnq5
        boolean test(Object obj);
    }

    public MY3jR(int i10) {
        this.eszJ2B0a = i10;
        Object[] objArr = new Object[i10 + 1];
        this.aXYSYCVY = objArr;
        this.eLbhX59K = objArr;
    }

    public void aXYSYCVY(Object obj) {
        int i10 = this.eszJ2B0a;
        int i11 = this.zDWsfFRp;
        if (i11 == i10) {
            Object[] objArr = new Object[i10 + 1];
            this.eLbhX59K[i10] = objArr;
            this.eLbhX59K = objArr;
            i11 = 0;
        }
        this.eLbhX59K[i11] = obj;
        this.zDWsfFRp = i11 + 1;
    }

    public void eLbhX59K(InterfaceC1454MY3jR interfaceC1454MY3jR) {
        int i10 = this.eszJ2B0a;
        for (Object[] objArr = this.aXYSYCVY; objArr != null; objArr = objArr[i10]) {
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                if (obj == null) {
                    break;
                } else {
                    if (interfaceC1454MY3jR.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    public boolean eszJ2B0a(VI3TfJlk vI3TfJlk) {
        Object[] objArr = this.aXYSYCVY;
        int i10 = this.eszJ2B0a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i11 = 0; i11 < i10; i11++) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    break;
                }
                if (W7Cnq5.acceptFull(objArr2, vI3TfJlk)) {
                    return true;
                }
            }
            objArr = objArr[i10];
        }
    }

    public void zDWsfFRp(Object obj) {
        this.aXYSYCVY[0] = obj;
    }
}
