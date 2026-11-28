package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RkdvoZ {
    public static final int[] eszJ2B0a = {R.attr.state_checked};
    public static final int[] aXYSYCVY = new int[0];
    public static final Rect eLbhX59K = new Rect();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static Insets eszJ2B0a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static final Method aXYSYCVY;
        public static final Field eLbhX59K;
        public static final boolean eszJ2B0a;
        public static final Field ivfTYNl;
        public static final Field osx7Pl0E;
        public static final Field zDWsfFRp;

        /* JADX WARN: Code duplicated, block: B:25:0x004a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0057  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z10;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
                try {
                    field = cls.getField(SFConstants.LEFT);
                    try {
                        field2 = cls.getField(SFConstants.TOP);
                        try {
                            field3 = cls.getField(SFConstants.RIGHT);
                            try {
                                field4 = cls.getField("bottom");
                                z10 = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z10 = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            aXYSYCVY = method;
                            eLbhX59K = field;
                            zDWsfFRp = field2;
                            ivfTYNl = field3;
                            osx7Pl0E = field4;
                            eszJ2B0a = true;
                            return;
                        }
                        aXYSYCVY = null;
                        eLbhX59K = null;
                        zDWsfFRp = null;
                        ivfTYNl = null;
                        osx7Pl0E = null;
                        eszJ2B0a = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            aXYSYCVY = method;
                            eLbhX59K = field;
                            zDWsfFRp = field2;
                            ivfTYNl = field3;
                            osx7Pl0E = field4;
                            eszJ2B0a = true;
                            return;
                        }
                        aXYSYCVY = null;
                        eLbhX59K = null;
                        zDWsfFRp = null;
                        ivfTYNl = null;
                        osx7Pl0E = null;
                        eszJ2B0a = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            aXYSYCVY = method;
                            eLbhX59K = field;
                            zDWsfFRp = field2;
                            ivfTYNl = field3;
                            osx7Pl0E = field4;
                            eszJ2B0a = true;
                            return;
                        }
                        aXYSYCVY = null;
                        eLbhX59K = null;
                        zDWsfFRp = null;
                        ivfTYNl = null;
                        osx7Pl0E = null;
                        eszJ2B0a = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        aXYSYCVY = method;
                        eLbhX59K = field;
                        zDWsfFRp = field2;
                        ivfTYNl = field3;
                        osx7Pl0E = field4;
                        eszJ2B0a = true;
                        return;
                    }
                    aXYSYCVY = null;
                    eLbhX59K = null;
                    zDWsfFRp = null;
                    ivfTYNl = null;
                    osx7Pl0E = null;
                    eszJ2B0a = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        aXYSYCVY = method;
                        eLbhX59K = field;
                        zDWsfFRp = field2;
                        ivfTYNl = field3;
                        osx7Pl0E = field4;
                        eszJ2B0a = true;
                        return;
                    }
                    aXYSYCVY = null;
                    eLbhX59K = null;
                    zDWsfFRp = null;
                    ivfTYNl = null;
                    osx7Pl0E = null;
                    eszJ2B0a = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        aXYSYCVY = method;
                        eLbhX59K = field;
                        zDWsfFRp = field2;
                        ivfTYNl = field3;
                        osx7Pl0E = field4;
                        eszJ2B0a = true;
                        return;
                    }
                    aXYSYCVY = null;
                    eLbhX59K = null;
                    zDWsfFRp = null;
                    ivfTYNl = null;
                    osx7Pl0E = null;
                    eszJ2B0a = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z10) {
                aXYSYCVY = method;
                eLbhX59K = field;
                zDWsfFRp = field2;
                ivfTYNl = field3;
                osx7Pl0E = field4;
                eszJ2B0a = true;
                return;
            }
            aXYSYCVY = null;
            eLbhX59K = null;
            zDWsfFRp = null;
            ivfTYNl = null;
            osx7Pl0E = null;
            eszJ2B0a = false;
        }

        public static Rect eszJ2B0a(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && eszJ2B0a) {
                try {
                    Object objInvoke = aXYSYCVY.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(eLbhX59K.getInt(objInvoke), zDWsfFRp.getInt(objInvoke), ivfTYNl.getInt(objInvoke), osx7Pl0E.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return RkdvoZ.eLbhX59K;
        }
    }

    public static void aXYSYCVY(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        eLbhX59K(drawable);
    }

    public static void eLbhX59K(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(eszJ2B0a);
        } else {
            drawable.setState(aXYSYCVY);
        }
        drawable.setState(state);
    }

    public static boolean eszJ2B0a(Drawable drawable) {
        return true;
    }

    public static PorterDuff.Mode ivfTYNl(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static Rect zDWsfFRp(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return MY3jR.eszJ2B0a(kvnq9ju.MY3jR.rJCQt16(drawable));
        }
        Insets insetsEszJ2B0a = AAnYcst.eszJ2B0a(drawable);
        return new Rect(insetsEszJ2B0a.left, insetsEszJ2B0a.top, insetsEszJ2B0a.right, insetsEszJ2B0a.bottom);
    }
}
