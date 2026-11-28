package yowbxd6;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import dwu4u.RkdvoZ;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public static Method zDWsfFRp;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final String aXYSYCVY = XbU7b.class.getCanonicalName();
    public static WeakReference eLbhX59K = new WeakReference(null);

    public static final List aXYSYCVY(View view) {
        int childCount;
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if ((view instanceof ViewGroup) && (childCount = ((ViewGroup) view).getChildCount()) > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    arrayList.add(((ViewGroup) view).getChildAt(i10));
                    if (i11 >= childCount) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final View.OnClickListener dUI84(View view) {
        Field declaredField;
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return (View.OnClickListener) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnClickListener");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final int eLbhX59K(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            int i10 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i10 |= 32;
            }
            if (yxejkub(view)) {
                i10 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
            if (view instanceof TextView) {
                int i11 = i10 | CJRConstants.KEY_ENTER_PASSCODE_FOR_SAVING_ACCOUNT;
                if (view instanceof Button) {
                    i11 = i10 | 1029;
                    if (view instanceof Switch) {
                        i11 = i10 | 9221;
                    } else if (view instanceof CheckBox) {
                        i11 = 33797 | i10;
                    }
                }
                return view instanceof EditText ? i11 | EmiUtil.EMI_PLAN_REQUEST_CODE : i11;
            }
            if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                if (view instanceof RatingBar) {
                    return 65536 | i10;
                }
                if (view instanceof RadioGroup) {
                    return i10 | SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                }
                return ((view instanceof ViewGroup) && eszJ2B0a.mTWLV(view, (View) eLbhX59K.get())) ? i10 | 64 : i10;
            }
            return i10 | 4096;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return 0;
        }
    }

    public static final View eszJ2B0a(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        while (view != null) {
            try {
                if (!eszJ2B0a.rJCQt16(view)) {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                } else {
                    return view;
                }
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            }
        }
        return null;
    }

    public static final void jAM6dcNA(View view, View.OnClickListener onClickListener) {
        Field declaredField;
        Field declaredField2;
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Object obj = null;
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                    }
                } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                    declaredField = null;
                }
                if (declaredField == null || declaredField2 == null) {
                    view.setOnClickListener(onClickListener);
                    return;
                }
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                try {
                    declaredField.setAccessible(true);
                    obj = declaredField.get(view);
                } catch (IllegalAccessException unused3) {
                }
                if (obj == null) {
                    view.setOnClickListener(onClickListener);
                } else {
                    declaredField2.set(obj, onClickListener);
                }
            } catch (Exception unused4) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final View.OnTouchListener oZ7qYn(View view) {
        Field declaredField;
        try {
            if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
                return null;
            }
            try {
                try {
                    Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                    Object obj = declaredField2.get(view);
                    if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                        return null;
                    }
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (obj2 != null) {
                        return (View.OnTouchListener) obj2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnTouchListener");
                } catch (ClassNotFoundException e10) {
                    RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                    RkdvoZ.wZvYQ(aXYSYCVY, e10);
                    return null;
                } catch (IllegalAccessException e11) {
                    RkdvoZ rkdvoZ2 = RkdvoZ.eszJ2B0a;
                    RkdvoZ.wZvYQ(aXYSYCVY, e11);
                    return null;
                }
            } catch (NoSuchFieldException e12) {
                RkdvoZ rkdvoZ3 = RkdvoZ.eszJ2B0a;
                RkdvoZ.wZvYQ(aXYSYCVY, e12);
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0106 A[EDGE_INSN: B:47:0x0106->B:48:0x0107 BREAK  A[LOOP:0: B:35:0x00d8->B:42:0x00f5]] */
    public static final String qLLw0g(View view) {
        CharSequence charSequenceValueOf;
        Object selectedItem;
        String string;
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner)) {
                    if (!(view instanceof DatePicker)) {
                        if (!(view instanceof TimePicker)) {
                            if (!(view instanceof RadioGroup)) {
                                if (!(view instanceof RatingBar)) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
                            } else {
                                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                                int childCount = ((RadioGroup) view).getChildCount();
                                if (childCount <= 0) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                int i10 = 0;
                                while (true) {
                                    int i11 = i10 + 1;
                                    View childAt = ((RadioGroup) view).getChildAt(i10);
                                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                                        charSequenceValueOf = ((RadioButton) childAt).getText();
                                        break;
                                    }
                                    if (i11 >= childCount) {
                                        charSequenceValueOf = null;
                                        break;
                                    }
                                    i10 = i11;
                                }
                            }
                        } else {
                            Integer currentHour = ((TimePicker) view).getCurrentHour();
                            Intrinsics.checkNotNullExpressionValue(currentHour, "view.currentHour");
                            int iIntValue = currentHour.intValue();
                            Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                            Intrinsics.checkNotNullExpressionValue(currentMinute, "view.currentMinute");
                            int iIntValue2 = currentMinute.intValue();
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            charSequenceValueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)}, 2));
                            Intrinsics.checkNotNullExpressionValue(charSequenceValueOf, "java.lang.String.format(format, *args)");
                        }
                    } else {
                        int year = ((DatePicker) view).getYear();
                        int month = ((DatePicker) view).getMonth();
                        int dayOfMonth = ((DatePicker) view).getDayOfMonth();
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        charSequenceValueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(dayOfMonth)}, 3));
                        Intrinsics.checkNotNullExpressionValue(charSequenceValueOf, "java.lang.String.format(format, *args)");
                    }
                } else {
                    if (((Spinner) view).getCount() <= 0 || (selectedItem = ((Spinner) view).getSelectedItem()) == null) {
                        charSequenceValueOf = null;
                        break;
                    }
                    charSequenceValueOf = selectedItem.toString();
                }
            } else {
                charSequenceValueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    charSequenceValueOf = ((Switch) view).isChecked() ? "1" : "0";
                }
            }
            return (charSequenceValueOf == null || (string = charSequenceValueOf.toString()) == null) ? "" : string;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final String rjljd6i(View view) {
        CharSequence hint;
        String string;
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            if (view instanceof EditText) {
                hint = ((EditText) view).getHint();
            } else {
                hint = view instanceof TextView ? ((TextView) view).getHint() : null;
            }
            return (hint == null || (string = hint.toString()) == null) ? "" : string;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final void rtsRj(View view, JSONObject json) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                String strQLLw0g = qLLw0g(view);
                String strRjljd6i = rjljd6i(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                json.put("classname", view.getClass().getCanonicalName());
                json.put("classtypebitmask", eLbhX59K(view));
                json.put("id", view.getId());
                if (LNd998w.dUI84(view)) {
                    json.put("text", "");
                    json.put("is_user_input", true);
                } else {
                    json.put("text", RkdvoZ.zPJpxWz(RkdvoZ.rCZ0V(strQLLw0g), ""));
                }
                json.put("hint", RkdvoZ.zPJpxWz(RkdvoZ.rCZ0V(strRjljd6i), ""));
                if (tag != null) {
                    json.put(Item.KEY_TAG, RkdvoZ.zPJpxWz(RkdvoZ.rCZ0V(tag.toString()), ""));
                }
                if (contentDescription != null) {
                    json.put(SFMiYa.UTILITY_KEY_DESCRIPTION, RkdvoZ.zPJpxWz(RkdvoZ.rCZ0V(contentDescription.toString()), ""));
                }
                json.put("dimension", eszJ2B0a.ivfTYNl(view));
            } catch (JSONException e10) {
                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                RkdvoZ.wZvYQ(aXYSYCVY, e10);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final boolean yxejkub(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return false;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof AdapterView) {
                return true;
            }
            XbU7b xbU7b = eszJ2B0a;
            Class clsOsx7Pl0E = xbU7b.osx7Pl0E("android.support.v4.view.NestedScrollingChild");
            if (clsOsx7Pl0E != null && clsOsx7Pl0E.isInstance(parent)) {
                return true;
            }
            Class clsOsx7Pl0E2 = xbU7b.osx7Pl0E("androidx.core.view.NestedScrollingChild");
            return clsOsx7Pl0E2 != null && clsOsx7Pl0E2.isInstance(parent);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return false;
        }
    }

    public static final JSONObject zDWsfFRp(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            if (Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
                eLbhX59K = new WeakReference(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                rtsRj(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                List listAXYSYCVY = aXYSYCVY(view);
                int size = listAXYSYCVY.size() - 1;
                if (size >= 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        jSONArray.put(zDWsfFRp((View) listAXYSYCVY.get(i10)));
                        if (i11 > size) {
                            break;
                        }
                        i10 = i11;
                    }
                }
                jSONObject.put("childviews", jSONArray);
            } catch (JSONException unused) {
            }
            return jSONObject;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final ViewGroup zPJpxWz(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public final JSONObject ivfTYNl(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(SFConstants.TOP, view.getTop());
                jSONObject.put(SFConstants.LEFT, view.getLeft());
                jSONObject.put(SFMiYa.WIDTH, view.getWidth());
                jSONObject.put("height", view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
                return jSONObject;
            } catch (JSONException unused) {
                return jSONObject;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean mTWLV(View view, View view2) {
        View viewQ1ORKN;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            return Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") && (viewQ1ORKN = q1ORKN(uTIfLNK0(view), view2)) != null && viewQ1ORKN.getId() == view.getId();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final Class osx7Pl0E(String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final View q1ORKN(float[] fArr, View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            uYRSwDm();
            Method method = zDWsfFRp;
            if (method != null && view != null) {
                try {
                    if (method == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    Object objInvoke = method.invoke(null, fArr, view);
                    if (objInvoke == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                    View view2 = (View) objInvoke;
                    if (view2.getId() > 0) {
                        Object parent = view2.getParent();
                        if (parent != null) {
                            return (View) parent;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                } catch (IllegalAccessException e10) {
                    RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                    RkdvoZ.wZvYQ(aXYSYCVY, e10);
                } catch (InvocationTargetException e11) {
                    RkdvoZ rkdvoZ2 = RkdvoZ.eszJ2B0a;
                    RkdvoZ.wZvYQ(aXYSYCVY, e11);
                }
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean rJCQt16(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.ReactRootView");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final float[] uTIfLNK0(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return new float[]{iArr[0], iArr[1]};
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void uYRSwDm() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (zDWsfFRp != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                zDWsfFRp = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException e10) {
                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                RkdvoZ.wZvYQ(aXYSYCVY, e10);
            } catch (NoSuchMethodException e11) {
                RkdvoZ rkdvoZ2 = RkdvoZ.eszJ2B0a;
                RkdvoZ.wZvYQ(aXYSYCVY, e11);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
