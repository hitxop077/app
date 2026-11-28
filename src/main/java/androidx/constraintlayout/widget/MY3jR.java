package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public String aXYSYCVY;
    public boolean dUI84;
    public AAnYcst eLbhX59K;
    public boolean eszJ2B0a;
    public float ivfTYNl;
    public int oZ7qYn;
    public String osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public enum AAnYcst {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static /* synthetic */ class C0573MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AAnYcst.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[AAnYcst.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[AAnYcst.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[AAnYcst.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[AAnYcst.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[AAnYcst.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[AAnYcst.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[AAnYcst.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public MY3jR(String str, AAnYcst aAnYcst, Object obj, boolean z10) {
        this.aXYSYCVY = str;
        this.eLbhX59K = aAnYcst;
        this.eszJ2B0a = z10;
        zPJpxWz(obj);
    }

    public static HashMap eszJ2B0a(HashMap map, View view) {
        HashMap map2 = new HashMap();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            MY3jR mY3jR = (MY3jR) map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new MY3jR(mY3jR, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new MY3jR(mY3jR, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
            }
        }
        return map2;
    }

    public static void oZ7qYn(Context context, XmlPullParser xmlPullParser, HashMap map) {
        AAnYcst aAnYcst;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), XbU7b.CustomAttribute);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        AAnYcst aAnYcst2 = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == XbU7b.CustomAttribute_attributeName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == XbU7b.CustomAttribute_methodName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z10 = true;
            } else if (index == XbU7b.CustomAttribute_customBoolean) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                aAnYcst2 = AAnYcst.BOOLEAN_TYPE;
            } else {
                if (index == XbU7b.CustomAttribute_customColorValue) {
                    aAnYcst = AAnYcst.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == XbU7b.CustomAttribute_customColorDrawableValue) {
                    aAnYcst = AAnYcst.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == XbU7b.CustomAttribute_customPixelDimension) {
                    aAnYcst = AAnYcst.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == XbU7b.CustomAttribute_customDimension) {
                    aAnYcst = AAnYcst.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == XbU7b.CustomAttribute_customFloatValue) {
                    aAnYcst = AAnYcst.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == XbU7b.CustomAttribute_customIntegerValue) {
                    aAnYcst = AAnYcst.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == XbU7b.CustomAttribute_customStringValue) {
                    aAnYcst = AAnYcst.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == XbU7b.CustomAttribute_customReference) {
                    aAnYcst = AAnYcst.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                aAnYcst2 = aAnYcst;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new MY3jR(string, aAnYcst2, objValueOf2, z10));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void rjljd6i(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            MY3jR mY3jR = (MY3jR) map.get(str);
            if (!mY3jR.eszJ2B0a) {
                str = CJRConstants.KEY_ACTION_SET + str;
            }
            try {
                int i10 = C0573MY3jR.eszJ2B0a[mY3jR.eLbhX59K.ordinal()];
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (i10) {
                    case 1:
                        cls.getMethod(str, cls3).invoke(view, Integer.valueOf(mY3jR.zDWsfFRp));
                        break;
                    case 2:
                        cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(mY3jR.dUI84));
                        break;
                    case 3:
                        cls.getMethod(str, CharSequence.class).invoke(view, mY3jR.osx7Pl0E);
                        break;
                    case 4:
                        cls.getMethod(str, cls3).invoke(view, Integer.valueOf(mY3jR.oZ7qYn));
                        break;
                    case 5:
                        Method method = cls.getMethod(str, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(mY3jR.oZ7qYn);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(str, cls3).invoke(view, Integer.valueOf(mY3jR.zDWsfFRp));
                        break;
                    case 7:
                        cls.getMethod(str, cls2).invoke(view, Float.valueOf(mY3jR.ivfTYNl));
                        break;
                    case 8:
                        cls.getMethod(str, cls2).invoke(view, Float.valueOf(mY3jR.ivfTYNl));
                        break;
                }
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (NoSuchMethodException e11) {
                e11.getMessage();
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
            }
        }
    }

    public String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public int dUI84() {
        int i10 = C0573MY3jR.eszJ2B0a[this.eLbhX59K.ordinal()];
        return (i10 == 4 || i10 == 5) ? 4 : 1;
    }

    public AAnYcst eLbhX59K() {
        return this.eLbhX59K;
    }

    public void ivfTYNl(float[] fArr) {
        switch (C0573MY3jR.eszJ2B0a[this.eLbhX59K.ordinal()]) {
            case 2:
                fArr[0] = this.dUI84 ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i10 = this.oZ7qYn;
                int i11 = (i10 >> 24) & 255;
                float fPow = (float) Math.pow(((i10 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i10 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i10 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i11 / 255.0f;
                return;
            case 6:
                fArr[0] = this.zDWsfFRp;
                return;
            case 7:
                fArr[0] = this.ivfTYNl;
                return;
            case 8:
                fArr[0] = this.ivfTYNl;
                return;
            default:
                return;
        }
    }

    public boolean osx7Pl0E() {
        int i10 = C0573MY3jR.eszJ2B0a[this.eLbhX59K.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3) ? false : true;
    }

    public float zDWsfFRp() {
        switch (C0573MY3jR.eszJ2B0a[this.eLbhX59K.ordinal()]) {
            case 2:
                return this.dUI84 ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.zDWsfFRp;
            case 7:
                return this.ivfTYNl;
            case 8:
                return this.ivfTYNl;
            default:
                return Float.NaN;
        }
    }

    public void zPJpxWz(Object obj) {
        switch (C0573MY3jR.eszJ2B0a[this.eLbhX59K.ordinal()]) {
            case 1:
            case 6:
                this.zDWsfFRp = ((Integer) obj).intValue();
                break;
            case 2:
                this.dUI84 = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.osx7Pl0E = (String) obj;
                break;
            case 4:
            case 5:
                this.oZ7qYn = ((Integer) obj).intValue();
                break;
            case 7:
                this.ivfTYNl = ((Float) obj).floatValue();
                break;
            case 8:
                this.ivfTYNl = ((Float) obj).floatValue();
                break;
        }
    }

    public MY3jR(MY3jR mY3jR, Object obj) {
        this.eszJ2B0a = false;
        this.aXYSYCVY = mY3jR.aXYSYCVY;
        this.eLbhX59K = mY3jR.eLbhX59K;
        zPJpxWz(obj);
    }
}
