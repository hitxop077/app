package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.I1KGSb0S;
import androidx.collection.ZQB7k;
import androidx.core.view.B7egvu;
import com.google.android.exoplayer2.WRf.SMGb;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class NUIvmoc {
    public final Object[] eszJ2B0a = new Object[2];
    public static final Class[] aXYSYCVY = {Context.class, AttributeSet.class};
    public static final int[] eLbhX59K = {R.attr.onClick};
    public static final int[] zDWsfFRp = {R.attr.accessibilityHeading};
    public static final int[] ivfTYNl = {R.attr.accessibilityPaneTitle};
    public static final int[] osx7Pl0E = {R.attr.screenReaderFocusable};
    public static final String[] dUI84 = {"android.widget.", "android.view.", "android.webkit."};
    public static final ZQB7k oZ7qYn = new ZQB7k();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR implements View.OnClickListener {
        public Method gmzPK;
        public final View njNibPNp;
        public final String vo5p9AUA;
        public Context zYD7SXW6;

        public MY3jR(View view, String str) {
            this.njNibPNp = view;
            this.vo5p9AUA = str;
        }

        public final void eszJ2B0a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.vo5p9AUA, View.class)) != null) {
                        this.gmzPK = method;
                        this.zYD7SXW6 = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id2 = this.njNibPNp.getId();
            if (id2 == -1) {
                str = "";
            } else {
                str = " with id '" + this.njNibPNp.getContext().getResources().getResourceEntryName(id2) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.vo5p9AUA + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.njNibPNp.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.gmzPK == null) {
                eszJ2B0a(this.njNibPNp.getContext());
            }
            try {
                this.gmzPK.invoke(this.zYD7SXW6, view);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException("Could not execute method for android:onClick", e11);
            }
        }
    }

    public static Context n84TFkA9(Context context, AttributeSet attributeSet, boolean z10, boolean z11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, phbrmr.JQAVH.View, 0, 0);
        int resourceId = z10 ? typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.View_android_theme, 0) : 0;
        if (z11 && resourceId == 0) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.View_theme, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof nozcevf.LNd998w) && ((nozcevf.LNd998w) context).eLbhX59K() == resourceId)) ? context : new nozcevf.LNd998w(context, resourceId);
    }

    public final void aXYSYCVY(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, eLbhX59K);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new MY3jR(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void bsO5Vo(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    public AppCompatEditText dUI84(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    public AppCompatAutoCompleteTextView eLbhX59K(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    public final void eszJ2B0a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zDWsfFRp);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            B7egvu.rCZ0V(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ivfTYNl);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            B7egvu.zgyCN88q(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, osx7Pl0E);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            B7egvu.r5PETn(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    public AppCompatCheckBox ivfTYNl(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    public AppCompatToggleButton mTWLV(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    public AppCompatImageButton oZ7qYn(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    public AppCompatCheckedTextView osx7Pl0E(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    public final View oyaOvpOs(Context context, String str, AttributeSet attributeSet) {
        if (str.equals(SFConstants.VIEW)) {
            str = attributeSet.getAttributeValue(null, Item.KEY_CLASS);
        }
        try {
            Object[] objArr = this.eszJ2B0a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return rtsRj(context, str, null);
            }
            int i10 = 0;
            while (true) {
                String[] strArr = dUI84;
                if (i10 >= strArr.length) {
                    return null;
                }
                View viewRtsRj = rtsRj(context, str, strArr[i10]);
                if (viewRtsRj != null) {
                    return viewRtsRj;
                }
                i10++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.eszJ2B0a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    public AppCompatRatingBar q1ORKN(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    public AppCompatRadioButton qLLw0g(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    public View rJCQt16(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    public AppCompatImageView rjljd6i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    public final View rtsRj(Context context, String str, String str2) {
        String str3;
        ZQB7k zQB7k = oZ7qYn;
        Constructor constructor = (Constructor) zQB7k.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(aXYSYCVY);
            zQB7k.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.eszJ2B0a);
    }

    public AppCompatSeekBar uTIfLNK0(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    public AppCompatSpinner uYRSwDm(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    public AppCompatTextView yxejkub(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    public AppCompatButton zDWsfFRp(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    public AppCompatMultiAutoCompleteTextView zPJpxWz(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    public final View jAM6dcNA(View view, String str, Context context, AttributeSet attributeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        View viewQ1ORKN;
        Context context2 = (!z10 || view == null) ? context : view.getContext();
        if (z11 || z12) {
            context2 = n84TFkA9(context2, attributeSet, z11, z12);
        }
        if (z13) {
            context2 = I1KGSb0S.aXYSYCVY(context2);
        }
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    b10 = 0;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b10 = 1;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b10 = 2;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b10 = 3;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    b10 = 4;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b10 = 5;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b10 = 6;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b10 = 7;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b10 = 8;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b10 = 9;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b10 = 10;
                }
                break;
            case 1601505219:
                if (str.equals(SMGb.UVPsU)) {
                    b10 = 11;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b10 = 12;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b10 = 13;
                }
                break;
        }
        switch (b10) {
            case 0:
                viewQ1ORKN = q1ORKN(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 1:
                viewQ1ORKN = osx7Pl0E(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 2:
                viewQ1ORKN = zPJpxWz(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 3:
                viewQ1ORKN = yxejkub(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 4:
                viewQ1ORKN = oZ7qYn(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 5:
                viewQ1ORKN = uTIfLNK0(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 6:
                viewQ1ORKN = uYRSwDm(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 7:
                viewQ1ORKN = qLLw0g(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 8:
                viewQ1ORKN = mTWLV(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 9:
                viewQ1ORKN = rjljd6i(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 10:
                viewQ1ORKN = eLbhX59K(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 11:
                viewQ1ORKN = ivfTYNl(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 12:
                viewQ1ORKN = dUI84(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            case 13:
                viewQ1ORKN = zDWsfFRp(context2, attributeSet);
                bsO5Vo(viewQ1ORKN, str);
                break;
            default:
                viewQ1ORKN = rJCQt16(context2, str, attributeSet);
                break;
        }
        if (viewQ1ORKN == null && context != context2) {
            viewQ1ORKN = oyaOvpOs(context2, str, attributeSet);
        }
        if (viewQ1ORKN != null) {
            aXYSYCVY(viewQ1ORKN, attributeSet);
            eszJ2B0a(context2, viewQ1ORKN, attributeSet);
        }
        return viewQ1ORKN;
    }
}
