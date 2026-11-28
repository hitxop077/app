package arfdww15;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RNKsLmd {
    public final Field aXYSYCVY;
    public final Class eLbhX59K;
    public final Object eszJ2B0a;

    public RNKsLmd(Object obj, Field field, Class cls) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = field;
        this.eLbhX59K = cls;
    }

    public final Field aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K(Object obj) {
        try {
            this.aXYSYCVY.set(this.eszJ2B0a, obj);
        } catch (Exception e10) {
            throw new UjGBKKw(String.format("Failed to set value of field %s of type %s on object of type %s", this.aXYSYCVY.getName(), this.eszJ2B0a.getClass().getName(), this.eLbhX59K.getName()), e10);
        }
    }

    public final Object eszJ2B0a() {
        try {
            return this.eLbhX59K.cast(this.aXYSYCVY.get(this.eszJ2B0a));
        } catch (Exception e10) {
            throw new UjGBKKw(String.format("Failed to get value of field %s of type %s on object of type %s", this.aXYSYCVY.getName(), this.eszJ2B0a.getClass().getName(), this.eLbhX59K.getName()), e10);
        }
    }
}
