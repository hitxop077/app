package olb60wb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements XbU7b {
    public int aXYSYCVY;
    public final Object[] eszJ2B0a;

    public W7Cnq5(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.eszJ2B0a = new Object[i10];
    }

    @Override // olb60wb.XbU7b
    public void aXYSYCVY(Object[] objArr, int i10) {
        if (i10 > objArr.length) {
            i10 = objArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            int i12 = this.aXYSYCVY;
            Object[] objArr2 = this.eszJ2B0a;
            if (i12 < objArr2.length) {
                objArr2[i12] = obj;
                this.aXYSYCVY = i12 + 1;
            }
        }
    }

    @Override // olb60wb.XbU7b
    public Object acquire() {
        int i10 = this.aXYSYCVY;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.eszJ2B0a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.aXYSYCVY = i10 - 1;
        return obj;
    }

    @Override // olb60wb.XbU7b
    public boolean eszJ2B0a(Object obj) {
        int i10 = this.aXYSYCVY;
        Object[] objArr = this.eszJ2B0a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.aXYSYCVY = i10 + 1;
        return true;
    }
}
